package ewubd.edu.fall2025.mess_management_system;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class MealsActivity extends AppCompatActivity {

    private TextView tvBack;
    private Spinner spinnerMember;
    private EditText etBreakfast, etLunch, etDinner;
    private TextView tvSelectedDate;
    private Button btnSave;
    private RecyclerView rvMeals;

    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    private List<Meal> mealList;
    private MealAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meals);

        initViews();
        setupSpinner();
        setupDate();
        setupRecyclerView();
        setupClickListeners();
        loadSampleData();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        spinnerMember = findViewById(R.id.spinner_member);
        etBreakfast = findViewById(R.id.et_breakfast);
        etLunch = findViewById(R.id.et_lunch);
        etDinner = findViewById(R.id.et_dinner);
        tvSelectedDate = findViewById(R.id.tv_selected_date);
        btnSave = findViewById(R.id.btn_save);
        rvMeals = findViewById(R.id.rv_meals);
    }

    private void setupSpinner() {
        String[] members = {"Jonathan", "Will", "Vecna", "Eleven", "Mike"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, members);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMember.setAdapter(adapter);
    }

    private void setupDate() {
        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("MM.dd.yy", Locale.getDefault());
        tvSelectedDate.setText(dateFormat.format(calendar.getTime()));

        findViewById(R.id.layout_date).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });
    }

    private void showDatePicker() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        calendar.set(year, month, dayOfMonth);
                        tvSelectedDate.setText(dateFormat.format(calendar.getTime()));
                    }
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void setupRecyclerView() {
        mealList = new ArrayList<>();
        adapter = new MealAdapter(mealList);
        rvMeals.setLayoutManager(new LinearLayoutManager(this));
        rvMeals.setAdapter(adapter);
    }

    private void setupClickListeners() {
        tvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveMeal();
            }
        });

        // Breakfast counter buttons
        findViewById(R.id.btn_breakfast_up).setOnClickListener(v -> incrementCounter(etBreakfast));
        findViewById(R.id.btn_breakfast_down).setOnClickListener(v -> decrementCounter(etBreakfast));

        // Lunch counter buttons
        findViewById(R.id.btn_lunch_up).setOnClickListener(v -> incrementCounter(etLunch));
        findViewById(R.id.btn_lunch_down).setOnClickListener(v -> decrementCounter(etLunch));

        // Dinner counter buttons
        findViewById(R.id.btn_dinner_up).setOnClickListener(v -> incrementCounter(etDinner));
        findViewById(R.id.btn_dinner_down).setOnClickListener(v -> decrementCounter(etDinner));
    }

    private void incrementCounter(EditText editText) {
        int value = Integer.parseInt(editText.getText().toString());
        editText.setText(String.valueOf(value + 1));
    }

    private void decrementCounter(EditText editText) {
        int value = Integer.parseInt(editText.getText().toString());
        if (value > 0) {
            editText.setText(String.valueOf(value - 1));
        }
    }

    private void loadSampleData() {
        mealList.add(new Meal("11/28/25", "Jonathan", 1));
        mealList.add(new Meal("11/28/25", "Will", 1));
        mealList.add(new Meal("11/28/25", "Vecna", 1));
        adapter.notifyDataSetChanged();
    }

    private void saveMeal() {
        String member = spinnerMember.getSelectedItem().toString();
        int breakfast = Integer.parseInt(etBreakfast.getText().toString());
        int lunch = Integer.parseInt(etLunch.getText().toString());
        int dinner = Integer.parseInt(etDinner.getText().toString());
        int totalMeals = breakfast + lunch + dinner;

        if (totalMeals == 0) {
            Toast.makeText(this, "Please add at least one meal", Toast.LENGTH_SHORT).show();
            return;
        }

        SimpleDateFormat listDateFormat = new SimpleDateFormat("MM/dd/yy", Locale.getDefault());
        String date = listDateFormat.format(calendar.getTime());

        mealList.add(0, new Meal(date, member, totalMeals));
        adapter.notifyItemInserted(0);
        
        // Reset counters
        etBreakfast.setText("1");
        etLunch.setText("1");
        etDinner.setText("1");
        
        Toast.makeText(this, "Meal saved successfully", Toast.LENGTH_SHORT).show();
    }

    // Meal data class
    public static class Meal {
        String date;
        String member;
        int mealCount;

        Meal(String date, String member, int mealCount) {
            this.date = date;
            this.member = member;
            this.mealCount = mealCount;
        }
    }

    // Meal Adapter
    private class MealAdapter extends RecyclerView.Adapter<MealAdapter.ViewHolder> {
        private List<Meal> meals;

        MealAdapter(List<Meal> meals) {
            this.meals = meals;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_meal, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Meal meal = meals.get(position);
            holder.tvDate.setText(meal.date);
            holder.tvMember.setText(meal.member);
            holder.tvMealCount.setText(String.valueOf(meal.mealCount));
        }

        @Override
        public int getItemCount() {
            return meals.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvDate, tvMember, tvMealCount;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvDate = itemView.findViewById(R.id.tv_date);
                tvMember = itemView.findViewById(R.id.tv_member);
                tvMealCount = itemView.findViewById(R.id.tv_meal_count);
            }
        }
    }
}
