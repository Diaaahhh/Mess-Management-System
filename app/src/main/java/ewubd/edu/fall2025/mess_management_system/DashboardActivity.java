package ewubd.edu.fall2025.mess_management_system;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvBack;
    private TextView tvTodayMeal;
    private TextView tvTotalMeals;
    private TextView tvTodayExpense;
    private TextView tvTotalExpense;
    private TextView tvMealRate;
    private TextView tvAddMeal;
    private TextView tvAddPayment;
    private TextView tvAddExpense;
    private TextView tvTotalBalance;
    private TextView tvDueBalance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        initViews();
        loadDashboardData();
        setupClickListeners();
    }

    private void initViews() {
        tvBack = findViewById(R.id.tv_back);
        tvTodayMeal = findViewById(R.id.tv_today_meal);
        tvTotalMeals = findViewById(R.id.tv_total_meals);
        tvTodayExpense = findViewById(R.id.tv_today_expense);
        tvTotalExpense = findViewById(R.id.tv_total_expense);
        tvMealRate = findViewById(R.id.tv_meal_rate);
        tvAddMeal = findViewById(R.id.tv_add_meal);
        tvAddPayment = findViewById(R.id.tv_add_payment);
        tvAddExpense = findViewById(R.id.tv_add_expense);
        tvTotalBalance = findViewById(R.id.tv_total_balance);
        tvDueBalance = findViewById(R.id.tv_due_balance);
    }

    private void loadDashboardData() {
        // TODO: Load from database
        tvTodayMeal.setText("10");
        tvTotalMeals.setText("200");
        tvTodayExpense.setText("50 tk");
        tvTotalExpense.setText("1000 tk");
        tvMealRate.setText("5 tk/meal");
        tvTotalBalance.setText("200 tk");
        tvDueBalance.setText("0");
    }

    private void setupClickListeners() {
        tvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        tvAddMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, MealsActivity.class);
                startActivity(intent);
            }
        });

        tvAddPayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Navigate to payment activity
                Toast.makeText(DashboardActivity.this, "Add Payment", Toast.LENGTH_SHORT).show();
            }
        });

        tvAddExpense.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, ExpensesActivity.class);
                startActivity(intent);
            }
        });
    }
}
