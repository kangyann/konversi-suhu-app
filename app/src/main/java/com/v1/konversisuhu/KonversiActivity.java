package com.v1.konversisuhu;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class KonversiActivity extends AppCompatActivity {

    private EditText etCelcius;
    private TextView tvKelvin;
    private TextView tvFahrenheit;
    private TextView tvReamur;
    private Button btnKonversi;
    private Button btnReset;
    private LinearLayout rowKelvin;
    private LinearLayout rowFahrenheit;
    private LinearLayout rowReamur;
    private View inputUnderline;

    private final DecimalFormat df = new DecimalFormat("#.##");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_konversi);

        // Initialize views
        etCelcius = findViewById(R.id.et_celcius);
        tvKelvin = findViewById(R.id.tv_kelvin);
        tvFahrenheit = findViewById(R.id.tv_fahrenheit);
        tvReamur = findViewById(R.id.tv_reamur);
        btnKonversi = findViewById(R.id.btn_konversi);
        btnReset = findViewById(R.id.btn_reset);
        rowKelvin = findViewById(R.id.row_kelvin);
        rowFahrenheit = findViewById(R.id.row_fahrenheit);
        rowReamur = findViewById(R.id.row_reamur);
        inputUnderline = findViewById(R.id.input_underline);

        // Back button
        ImageButton btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> {
            finish();
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
        });

        // Input focus animations
        etCelcius.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                inputUnderline.setBackgroundColor(Color.parseColor("#E91E8C"));
                animateViewScale(inputUnderline, 0.8f, 1f);
            } else {
                inputUnderline.setBackgroundColor(Color.parseColor("#E91E8C"));
            }
        });

        // Real-time text change feedback
        etCelcius.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Auto-convert as user types if field is not empty
                if (s.length() > 0) {
                    String input = s.toString();
                    if (!input.equals("-") && !input.equals(".") && !input.equals("-.")) {
                        try {
                            double celsius = Double.parseDouble(input);
                            performConversion(celsius, false);
                        } catch (NumberFormatException ignored) {}
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // IME action done
        etCelcius.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                performKonversi();
                return true;
            }
            return false;
        });

        // Konversi button click
        btnKonversi.setOnClickListener(v -> {
            animateButtonPress(v);
            performKonversi();
        });

        // Reset button click
        btnReset.setOnClickListener(v -> {
            animateButtonPress(v);
            resetFields();
        });

        // Entry animations for result rows
        animateResultRowsIn();
    }

    private void performKonversi() {
        String input = etCelcius.getText().toString().trim();

        if (input.isEmpty()) {
            shakeView(etCelcius);
            Toast.makeText(this, getString(R.string.error_empty), Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double celsius = Double.parseDouble(input);
            performConversion(celsius, true);

            // Hide keyboard
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(etCelcius.getWindowToken(), 0);
            }
        } catch (NumberFormatException e) {
            shakeView(etCelcius);
            Toast.makeText(this, getString(R.string.error_invalid), Toast.LENGTH_SHORT).show();
        }
    }

    private void performConversion(double celsius, boolean animate) {
        // Temperature formulas
        double kelvin = celsius + 273.15;
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        double reamur = celsius * 4.0 / 5.0;

        String kelvinStr = df.format(kelvin) + " K";
        String fahrenheitStr = df.format(fahrenheit) + " °F";
        String reamurStr = df.format(reamur) + " °R";

        if (animate) {
            // Animate result updates
            animateTextChange(tvKelvin, kelvinStr);
            animateTextChange(tvFahrenheit, fahrenheitStr);
            animateTextChange(tvReamur, reamurStr);

            // Row highlight animations
            animateRowHighlight(rowKelvin, 0);
            animateRowHighlight(rowFahrenheit, 100);
            animateRowHighlight(rowReamur, 200);
        } else {
            tvKelvin.setText(kelvinStr);
            tvFahrenheit.setText(fahrenheitStr);
            tvReamur.setText(reamurStr);
        }
    }

    private void animateTextChange(final TextView textView, final String newText) {
        AlphaAnimation fadeOut = new AlphaAnimation(1f, 0f);
        fadeOut.setDuration(100);
        fadeOut.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {}

            @Override
            public void onAnimationEnd(Animation animation) {
                textView.setText(newText);
                AlphaAnimation fadeIn = new AlphaAnimation(0f, 1f);
                fadeIn.setDuration(200);
                textView.startAnimation(fadeIn);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {}
        });
        textView.startAnimation(fadeOut);
    }

    private void animateRowHighlight(View row, long delay) {
        row.postDelayed(() -> {
            ScaleAnimation scale = new ScaleAnimation(
                    1f, 1.02f, 1f, 1.02f,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f
            );
            scale.setDuration(200);
            scale.setRepeatMode(Animation.REVERSE);
            scale.setRepeatCount(1);
            row.startAnimation(scale);
        }, delay);
    }

    private void animateButtonPress(View button) {
        ScaleAnimation scaleAnim = new ScaleAnimation(
                1f, 0.96f, 1f, 0.96f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        scaleAnim.setDuration(80);
        scaleAnim.setRepeatMode(Animation.REVERSE);
        scaleAnim.setRepeatCount(1);
        button.startAnimation(scaleAnim);
    }

    private void animateViewScale(View view, float from, float to) {
        ScaleAnimation anim = new ScaleAnimation(from, to, 1f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setDuration(200);
        anim.setFillAfter(true);
        view.startAnimation(anim);
    }

    private void shakeView(View view) {
        TranslateAnimation shake = new TranslateAnimation(0, 15, 0, 0);
        shake.setDuration(60);
        shake.setRepeatMode(Animation.REVERSE);
        shake.setRepeatCount(5);
        view.startAnimation(shake);
    }

    private void animateResultRowsIn() {
        View[] rows = {rowKelvin, rowFahrenheit, rowReamur};
        for (int i = 0; i < rows.length; i++) {
            final View row = rows[i];
            final long delay = i * 100L;
            row.postDelayed(() -> {
                AlphaAnimation anim = new AlphaAnimation(0f, 1f);
                TranslateAnimation translate = new TranslateAnimation(0, 0, 20f, 0);
                AnimationSet set = new AnimationSet(true);
                set.addAnimation(anim);
                set.addAnimation(translate);
                set.setDuration(300);
                set.setFillAfter(true);
                row.startAnimation(set);
            }, delay + 200);
        }
    }

    private void resetFields() {
        // Animate clear
        AlphaAnimation fadeOut = new AlphaAnimation(1f, 0.5f);
        fadeOut.setDuration(150);
        fadeOut.setRepeatMode(Animation.REVERSE);
        fadeOut.setRepeatCount(1);
        fadeOut.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {}

            @Override
            public void onAnimationEnd(Animation animation) {
                etCelcius.setText("");
                tvKelvin.setText(R.string.result_kelvin);
                tvFahrenheit.setText(R.string.result_fahrenheit);
                tvReamur.setText(R.string.result_reamur);
                etCelcius.requestFocus();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {}
        });
        rowKelvin.startAnimation(fadeOut);
        rowFahrenheit.startAnimation(fadeOut);
        rowReamur.startAnimation(fadeOut);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
    }
}
