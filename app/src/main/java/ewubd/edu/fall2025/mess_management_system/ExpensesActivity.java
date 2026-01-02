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

public class ExpensesActivity extends AppCompatActivity {

    private TextView tvBack;
    private EditText etAmount;
    private Spinner spinnerCategory;
    private TextView tvSelectedDate;
    private Button btnSave;
    private RecyclerView rvExpenses;

    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    private List<Expense> expenseList;
    private ExpenseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expenses);

        initViews();
        setupSpinner();
        setupDate();
        setupRecyclerView();
        setupClickListeners();
        loadSampleData();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        etAmount = findViewById(R.id.et_amount);
        spinnerCategory = findViewById(R.id.spinner_category);
        tvSelectedDate = findViewById(R.id.tv_selected_date);
        btnSave = findViewById(R.id.btn_save);
        rvExpenses = findViewById(R.id.rv_expenses);
    }

    private void setupSpinner() {
        String[] categories = {"Chef", "Electricity bill", "Service charge", "Gas bill", "Grocery", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);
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
        expenseList = new ArrayList<>();
        adapter = new ExpenseAdapter(expenseList);
        rvExpenses.setLayoutManager(new LinearLayoutManager(this));
        rvExpenses.setAdapter(adapter);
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
                saveExpense();
            }
        });
    }

    private void loadSampleData() {
        expenseList.add(new Expense("11/28/25", "1000tk", "Chef"));
        expenseList.add(new Expense("11/28/25", "1000tk", "Electricity bill"));
        expenseList.add(new Expense("11/28/25", "1000tk", "Service charge"));
        adapter.notifyDataSetChanged();
    }

    private void saveExpense() {
        String amount = etAmount.getText().toString().trim();
        if (amount.isEmpty()) {
            Toast.makeText(this, "Please enter the amount", Toast.LENGTH_SHORT).show();
            return;
        }

        String category = spinnerCategory.getSelectedItem().toString();
        SimpleDateFormat listDateFormat = new SimpleDateFormat("MM/dd/yy", Locale.getDefault());
        String date = listDateFormat.format(calendar.getTime());

        expenseList.add(0, new Expense(date, amount + "tk", category));
        adapter.notifyItemInserted(0);
        etAmount.setText("");
        
        Toast.makeText(this, "Expense saved successfully", Toast.LENGTH_SHORT).show();
    }

    // Expense data class
    public static class Expense {
        String date;
        String amount;
        String category;

        Expense(String date, String amount, String category) {
            this.date = date;
            this.amount = amount;
            this.category = category;
        }
    }

    // Expense Adapter
    private class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {
        private List<Expense> expenses;

        ExpenseAdapter(List<Expense> expenses) {
            this.expenses = expenses;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_expense, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Expense expense = expenses.get(position);
            holder.tvDate.setText(expense.date);
            holder.tvAmount.setText(expense.amount);
            holder.tvCategory.setText(expense.category);
        }

        @Override
        public int getItemCount() {
            return expenses.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvDate, tvAmount, tvCategory;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvDate = itemView.findViewById(R.id.tv_date);
                tvAmount = itemView.findViewById(R.id.tv_amount);
                tvCategory = itemView.findViewById(R.id.tv_category);
            }
        }
    }
}
