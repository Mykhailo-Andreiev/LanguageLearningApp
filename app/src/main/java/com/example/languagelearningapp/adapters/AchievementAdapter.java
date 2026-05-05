package com.example.languagelearningapp.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.R;
import com.example.languagelearningapp.models.Achievement;
import java.util.List;

public class AchievementAdapter extends RecyclerView.Adapter<AchievementAdapter.AchievementViewHolder> {

    private final List<Achievement> achievements;
    private final List<Integer> unlockedIds;

    public AchievementAdapter(List<Achievement> achievements, List<Integer> unlockedIds) {
        this.achievements = achievements;
        this.unlockedIds = unlockedIds;
    }

    @NonNull
    @Override
    public AchievementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_achievement, parent, false);
        return new AchievementViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AchievementViewHolder holder, int position) {
        Achievement achievement = achievements.get(position);
        holder.name.setText(achievement.getTitle());
        holder.desc.setText(achievement.getDescription());

        boolean isUnlocked = unlockedIds.contains(achievement.getId());

        if (isUnlocked) {
            holder.icon.setAlpha(1.0f);
            holder.lock.setVisibility(View.GONE);
            holder.icon.setColorFilter(null);
        } else {
            holder.icon.setAlpha(0.3f);
            holder.lock.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() { return achievements.size(); }

    static class AchievementViewHolder extends RecyclerView.ViewHolder {
        TextView name, desc;
        ImageView icon, lock;

        public AchievementViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.text_achievement_name);
            desc = itemView.findViewById(R.id.text_achievement_desc);
            icon = itemView.findViewById(R.id.img_achievement);
            lock = itemView.findViewById(R.id.img_lock_status);
        }
    }
}