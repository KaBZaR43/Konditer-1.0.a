package com.example.konditer.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.konditer.R;
import com.example.konditer.models.NotificationModel;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NotificationsAdapter extends ListAdapter<NotificationModel, NotificationsAdapter.NotificationHolder> {

    public NotificationsAdapter() {
        super(NOTIFICATION_COMPARATOR);
    }

    static class NotificationHolder extends RecyclerView.ViewHolder {
        private final TextView tvTitle;
        private final TextView tvBody;
        private final TextView tvTimestamp;
        private final CheckBox cbRead;

        NotificationHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvBody = itemView.findViewById(R.id.tvBody);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            cbRead = itemView.findViewById(R.id.cbRead);
        }

        void bind(@NonNull NotificationModel item) {
            tvTitle.setText(item.getTitle());
            tvBody.setText(item.getBody());
            tvTimestamp.setText(formatTimestamp(item.getTimestamp()));
            cbRead.setChecked(item.isRead());
        }

        private String formatTimestamp(LocalDateTime timestamp) {
            return timestamp.format(DateTimeFormatter.ofPattern("HH:mm dd-MM-yyyy"));
        }
    }

    @NonNull
    @Override
    public NotificationHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notification, parent, false);
        return new NotificationHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationHolder holder, int position) {
        holder.bind(getItem(position));
    }

    private static final DiffUtil.ItemCallback<NotificationModel> NOTIFICATION_COMPARATOR = new DiffUtil.ItemCallback<NotificationModel>() {
        @Override
        public boolean areItemsTheSame(@NonNull NotificationModel oldItem, @NonNull NotificationModel newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override
        public boolean areContentsTheSame(@NonNull NotificationModel oldItem, @NonNull NotificationModel newItem) {
            return oldItem.equals(newItem); // Или сравнивайте конкретные поля вручную
        }
    };
}