package com.example.languagelearningapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.languagelearningapp.R;
import com.example.languagelearningapp.models.Word;
import java.util.List;

public class WordAdapter extends RecyclerView.Adapter<WordAdapter.WordViewHolder> {
    private List<Word> words;
    private boolean isLearnedTab;
    private OnWordActionListener listener;

    public interface OnWordActionListener {
        void onAction(Word word);
    }

    public WordAdapter(List<Word> words, boolean isLearnedTab, OnWordActionListener listener) {
        this.words = words;
        this.isLearnedTab = isLearnedTab;
        this.listener = listener;
    }

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_word, parent, false);
        return new WordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WordViewHolder holder, int position) {
        Word word = words.get(position);
        holder.engText.setText(word.getOriginal());
        holder.uaText.setText(word.getTranslation());

        // Якщо вкладка "Вивчено" — показуємо видалення, інакше — додавання
        if (isLearnedTab) {
            holder.btnAction.setImageResource(android.R.drawable.ic_menu_delete);
        } else {
            holder.btnAction.setImageResource(android.R.drawable.ic_input_add);
        }

        holder.btnAction.setOnClickListener(v -> listener.onAction(word));
    }

    @Override
    public int getItemCount() { return words.size(); }

    static class WordViewHolder extends RecyclerView.ViewHolder {
        TextView engText, uaText;
        ImageButton btnAction;
        public WordViewHolder(@NonNull View itemView) {
            super(itemView);
            engText = itemView.findViewById(R.id.text_english);
            uaText = itemView.findViewById(R.id.text_ukrainian);
            btnAction = itemView.findViewById(R.id.btn_word_action);
        }
    }
}