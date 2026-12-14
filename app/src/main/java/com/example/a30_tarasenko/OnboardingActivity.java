package com.example.a30_tarasenko;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.button.MaterialButton;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TextView tvSkip;
    private MaterialButton btnAction;
    private View dot1, dot2, dot3;

    private final int[] images = {
            R.drawable.image_p2,
            R.drawable.image_p3,
            R.drawable.image_p4
    };

    private final String[] titles = {
            "Get Paid! Playing Video Game",
            "Schedule Games With Friends",
            "Text, Audio and Video Chat"
    };

    private final String[] descriptions = {
            "Earn points and real cash when you win a battle with no delay in cashing out",
            "Easily create an upcoming event and get ready for battle. Yeah! real combat fella.",
            "Intuitive real life experience on mobile. Chat with fellow gamers before and after combat for free!"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        tvSkip = findViewById(R.id.tvSkip);
        btnAction = findViewById(R.id.btnAction);
        dot1 = findViewById(R.id.dot1);
        dot2 = findViewById(R.id.dot2);
        dot3 = findViewById(R.id.dot3);

        OnboardingAdapter adapter = new OnboardingAdapter();
        viewPager.setAdapter(adapter);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateIndicators(position);
                if (position == 2) {
                    tvSkip.setVisibility(View.GONE);
                    btnAction.setVisibility(View.VISIBLE);
                } else {
                    tvSkip.setVisibility(View.VISIBLE);
                    btnAction.setVisibility(View.GONE);
                }
            }
        });

        tvSkip.setOnClickListener(v -> navigateToLogin());
        btnAction.setOnClickListener(v -> navigateToLogin());
    }

    private void updateIndicators(int position) {
        dot1.setBackgroundResource(position == 0 ? R.drawable.indicator_active : R.drawable.indicator_inactive);
        dot2.setBackgroundResource(position == 1 ? R.drawable.indicator_active : R.drawable.indicator_inactive);
        dot3.setBackgroundResource(position == 2 ? R.drawable.indicator_active : R.drawable.indicator_inactive);
    }

    private void navigateToLogin() {
        Intent intent = new Intent(OnboardingActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }

    private class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder> {

        @NonNull
        @Override
        public OnboardingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_onboarding_page, parent, false);
            return new OnboardingViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull OnboardingViewHolder holder, int position) {
            holder.ivOnboarding.setImageResource(images[position]);
            holder.tvTitle.setText(titles[position]);
            holder.tvDescription.setText(descriptions[position]);
        }

        @Override
        public int getItemCount() {
            return images.length;
        }

        class OnboardingViewHolder extends RecyclerView.ViewHolder {
            ImageView ivOnboarding;
            TextView tvTitle, tvDescription;

            public OnboardingViewHolder(@NonNull View itemView) {
                super(itemView);
                ivOnboarding = itemView.findViewById(R.id.ivOnboarding);
                tvTitle = itemView.findViewById(R.id.tvTitle);
                tvDescription = itemView.findViewById(R.id.tvDescription);
            }
        }
    }
}
