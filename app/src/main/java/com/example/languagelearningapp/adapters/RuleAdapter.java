package com.example.languagelearningapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.R;
import com.example.languagelearningapp.models.GrammarRule;
import java.util.List;

public class RuleAdapter extends RecyclerView.Adapter<RuleAdapter.RuleViewHolder> {

    private final List<GrammarRule> rules;
    private final boolean isLearnedTab;
    private final OnRuleActionListener listener;

    public interface OnRuleActionListener {
        void onToggleLearned(GrammarRule rule);
        void onTakeQuiz(GrammarRule rule);
    }

    public RuleAdapter(List<GrammarRule> rules, boolean isLearnedTab, OnRuleActionListener listener) {
        this.rules = rules;
        this.isLearnedTab = isLearnedTab;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RuleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rule, parent, false);
        return new RuleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RuleViewHolder holder, int position) {
        GrammarRule rule = rules.get(position);
        holder.titleText.setText(rule.getTitle());
        holder.contentText.setText(rule.getContent());
        holder.examplesText.setText(rule.getExamples());

        if (isLearnedTab) {
            holder.btnAction.setImageResource(android.R.drawable.ic_menu_delete);
        } else {
            holder.btnAction.setImageResource(android.R.drawable.ic_input_add);
        }

        holder.itemView.setOnClickListener(v -> {
            boolean isVisible = holder.expandableLayout.getVisibility() == View.VISIBLE;
            holder.expandableLayout.setVisibility(isVisible ? View.GONE : View.VISIBLE);
        });

        holder.btnAction.setOnClickListener(v -> listener.onToggleLearned(rule));
        holder.btnQuiz.setOnClickListener(v -> listener.onTakeQuiz(rule));
    }

    @Override
    public int getItemCount() {
        return rules != null ? rules.size() : 0;
    }

    static class RuleViewHolder extends RecyclerView.ViewHolder {
        TextView titleText, contentText, examplesText;
        LinearLayout expandableLayout;
        ImageButton btnAction;
        Button btnQuiz;

        public RuleViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.text_rule_title);
            contentText = itemView.findViewById(R.id.text_rule_content);
            examplesText = itemView.findViewById(R.id.text_rule_examples);
            expandableLayout = itemView.findViewById(R.id.layout_expandable);
            btnAction = itemView.findViewById(R.id.btn_rule_action);
            btnQuiz = itemView.findViewById(R.id.btn_take_quiz);
        }
    }
}