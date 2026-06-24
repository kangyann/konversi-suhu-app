package com.v1.konversisuhu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.view.animation.AnimationSet;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private ImageView logoIcon;
    private TextView tvAppTitle;
    private TextView tvSubtitle;
    private LinearLayout infoCard;
    private Button btnMulaiKonversi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize views
        logoIcon = findViewById(R.id.logo_icon);
        tvAppTitle = findViewById(R.id.tv_app_title);
        tvSubtitle = findViewById(R.id.tv_subtitle);
        infoCard = findViewById(R.id.info_card);
        btnMulaiKonversi = findViewById(R.id.btn_mulai_konversi);

        // Start entrance animations
        startEntranceAnimations();

        // Button click with animation
        btnMulaiKonversi.setOnClickListener(v -> {
            // Scale animation on button press
            ScaleAnimation scaleAnim = new ScaleAnimation(
                    1f, 0.95f, 1f, 0.95f,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f
            );
            scaleAnim.setDuration(100);
            scaleAnim.setRepeatMode(Animation.REVERSE);
            scaleAnim.setRepeatCount(1);
            scaleAnim.setAnimationListener(new Animation.AnimationListener() {
                @Override
                public void onAnimationStart(Animation animation) {}

                @Override
                public void onAnimationEnd(Animation animation) {
                    // Navigate to KonversiActivity
                    Intent intent = new Intent(HomeActivity.this, KonversiActivity.class);
                    startActivity(intent);
                    overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right);
                }

                @Override
                public void onAnimationRepeat(Animation animation) {}
            });
            v.startAnimation(scaleAnim);
        });

        // Pulse animation on logo
        startLogoPulseAnimation();
    }

    private void startEntranceAnimations() {
        // Logo: scale + fade in
        logoIcon.setVisibility(View.INVISIBLE);
        tvAppTitle.setVisibility(View.INVISIBLE);
        tvSubtitle.setVisibility(View.INVISIBLE);
        infoCard.setVisibility(View.INVISIBLE);
        btnMulaiKonversi.setVisibility(View.INVISIBLE);

        // Logo animation
        logoIcon.postDelayed(() -> {
            logoIcon.setVisibility(View.VISIBLE);
            ScaleAnimation scaleAnim = new ScaleAnimation(
                    0f, 1f, 0f, 1f,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f
            );
            AlphaAnimation alphaAnim = new AlphaAnimation(0f, 1f);
            AnimationSet set = new AnimationSet(true);
            set.addAnimation(scaleAnim);
            set.addAnimation(alphaAnim);
            set.setDuration(500);
            set.setFillAfter(true);
            logoIcon.startAnimation(set);
        }, 100);

        // Title animation
        tvAppTitle.postDelayed(() -> {
            tvAppTitle.setVisibility(View.VISIBLE);
            AlphaAnimation anim = new AlphaAnimation(0f, 1f);
            TranslateAnimation translate = new TranslateAnimation(0, 0, 30f, 0);
            AnimationSet set = new AnimationSet(true);
            set.addAnimation(anim);
            set.addAnimation(translate);
            set.setDuration(400);
            set.setFillAfter(true);
            tvAppTitle.startAnimation(set);
        }, 400);

        // Subtitle animation
        tvSubtitle.postDelayed(() -> {
            tvSubtitle.setVisibility(View.VISIBLE);
            AlphaAnimation anim = new AlphaAnimation(0f, 1f);
            anim.setDuration(400);
            anim.setFillAfter(true);
            tvSubtitle.startAnimation(anim);
        }, 550);

        // Info card animation
        infoCard.postDelayed(() -> {
            infoCard.setVisibility(View.VISIBLE);
            AlphaAnimation anim = new AlphaAnimation(0f, 1f);
            TranslateAnimation translate = new TranslateAnimation(0, 0, 40f, 0);
            AnimationSet set = new AnimationSet(true);
            set.addAnimation(anim);
            set.addAnimation(translate);
            set.setDuration(450);
            set.setFillAfter(true);
            infoCard.startAnimation(set);
        }, 700);

        // Button animation
        btnMulaiKonversi.postDelayed(() -> {
            btnMulaiKonversi.setVisibility(View.VISIBLE);
            AlphaAnimation anim = new AlphaAnimation(0f, 1f);
            TranslateAnimation translate = new TranslateAnimation(0, 0, 30f, 0);
            AnimationSet set = new AnimationSet(true);
            set.addAnimation(anim);
            set.addAnimation(translate);
            set.setDuration(400);
            set.setFillAfter(true);
            btnMulaiKonversi.startAnimation(set);
        }, 900);
    }

    private void startLogoPulseAnimation() {
        logoIcon.postDelayed(() -> {
            ScaleAnimation pulse = new ScaleAnimation(
                    1f, 1.08f, 1f, 1.08f,
                    Animation.RELATIVE_TO_SELF, 0.5f,
                    Animation.RELATIVE_TO_SELF, 0.5f
            );
            pulse.setDuration(1000);
            pulse.setRepeatMode(Animation.REVERSE);
            pulse.setRepeatCount(Animation.INFINITE);
            logoIcon.startAnimation(pulse);
        }, 1200);
    }

    @Override
    protected void onResume() {
        super.onResume();
    }
}
