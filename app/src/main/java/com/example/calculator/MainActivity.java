package com.example.calculator;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calculator.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private StringBuilder input = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbarTB);
        getSupportActionBar().setTitle("Калькулятор");

        buttons();

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.exit) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
    private void buttons() {
        binding.resetBTN.setOnClickListener(v -> {
            binding.inputET.setText("");
            binding.resultTV.setText("");
            binding.resultTV.setHint("Результат");
            input.setLength(0);
        });

        binding.oneBTN.setOnClickListener(v -> {
            input.append("1");
            binding.inputET.setText(input);
        });

        binding.twoBTN.setOnClickListener(v -> {
            input.append("2");
            binding.inputET.setText(input);
        });

        binding.threeBTN.setOnClickListener(v -> {
            input.append("3");
            binding.inputET.setText(input);
        });

        binding.fourBTN.setOnClickListener(v -> {
            input.append("4");
            binding.inputET.setText(input);
        });

        binding.fiveBTN.setOnClickListener(v -> {
            input.append("5");
            binding.inputET.setText(input);
        });

        binding.sixBTN.setOnClickListener(v -> {
            input.append("6");
            binding.inputET.setText(input);
        });

        binding.sevenBTN.setOnClickListener(v -> {
            input.append("7");
            binding.inputET.setText(input);
        });

        binding.eightBTN.setOnClickListener(v -> {
            input.append("8");
            binding.inputET.setText(input);
        });

        binding.nineBTN.setOnClickListener(v -> {
            input.append("9");
            binding.inputET.setText(input);
        });

        binding.zeroBTN.setOnClickListener(v -> {
            input.append("0");
            binding.inputET.setText(input);
        });

        binding.plusBTN.setOnClickListener(v -> {
            input.append("+");
            binding.inputET.setText(input);
        });

        binding.minusBTN.setOnClickListener(v -> {
            input.append("-");
            binding.inputET.setText(input);
        });

        binding.divideBTN.setOnClickListener(v -> {
            input.append("/");
            binding.inputET.setText(input);
        });

        binding.multBTN.setOnClickListener(v -> {
            input.append("*");
            binding.inputET.setText(input);
        });

        binding.openParenthesisBTN.setOnClickListener(v -> {
            input.append("(");
            binding.inputET.setText(input);
        });

        binding.closeParenthesisBTN.setOnClickListener(v -> {
            input.append(")");
            binding.inputET.setText(input);
        });

        binding.equalBTN.setOnClickListener(v -> {
            if (Operation.inputCheck(input.toString())) {
                binding.resultTV.setText(Operation.getCalculate(input.toString()));
            } else {
                Toast.makeText(this, "Введите корректно два операнда и вычислительное действие", Toast.LENGTH_SHORT).show();
            }
        });
    }

}