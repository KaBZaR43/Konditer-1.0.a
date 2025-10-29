package com.example.konditer.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.konditer.R;
import com.example.konditer.adapters.NotificationsAdapter;
import com.example.konditer.db.NotificationStorageHelper;
import com.example.konditer.models.NotificationModel;

import java.util.List;

public class NotificationsFragment extends Fragment {

    private RecyclerView rvNotifications;
    private NotificationStorageHelper storageHelper;

    // Конструктор с передачей экземпляра NotificationStorageHelper
    public NotificationsFragment(NotificationStorageHelper storageHelper) {
        this.storageHelper = storageHelper;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_notifications, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Получаем ссылку на RecyclerView
        rvNotifications = view.findViewById(R.id.rvNotifications);
        rvNotifications.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvNotifications.setAdapter(new NotificationsAdapter());
        rvNotifications.addItemDecoration(new DividerItemDecoration(requireContext(), DividerItemDecoration.VERTICAL));

        // Загрузка уведомлений из хранилища
        List<NotificationModel> notifications = storageHelper.loadNotifications(requireContext());
        ((NotificationsAdapter) rvNotifications.getAdapter()).submitList(notifications);
    }

    // Дополнительный метод очистки старого фрагмента
    public void clearOldFragments(Fragment currentFragment) {
        if (currentFragment != null) {
            getParentFragmentManager().beginTransaction()
                    .remove(currentFragment)
                    .commit();
        }
    }
}