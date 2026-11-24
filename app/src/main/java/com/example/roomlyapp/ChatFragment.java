package com.example.roomlyapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class ChatFragment extends Fragment {
    private static final int MAX_LENGTH = 500;

    private final List<String> messages = new ArrayList<>();
    private MessageAdapter adapter;

    public ChatFragment() {
        super(R.layout.chat_messaging_activity_main);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText messageInput = view.findViewById(R.id.etMessage);
        ImageButton sendButton = view.findViewById(R.id.btnSend);
        ImageButton backButton = view.findViewById(R.id.btnBack);
        RecyclerView rvMessages = view.findViewById(R.id.rvMessages);
        View profileSection = view.findViewById(R.id.profileSection);

        adapter = new MessageAdapter(messages);
        rvMessages.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvMessages.setAdapter(adapter);

        // Restore list after rotation
        updateVisibility(rvMessages, profileSection);

        sendButton.setOnClickListener(v -> {
            String text = messageInput.getText().toString().trim();

            if (text.isEmpty()) {
                Snackbar.make(view, "Type a message first", Snackbar.LENGTH_SHORT).show();
                return;
            }

            if (text.length() > MAX_LENGTH) {
                messageInput.setError("Message is too long (max " + MAX_LENGTH + " characters)");
                return;
            }

            messages.add(text);
            adapter.notifyItemInserted(messages.size() - 1);
            rvMessages.scrollToPosition(messages.size() - 1);
            updateVisibility(rvMessages, profileSection);
            messageInput.setText("");

            Snackbar.make(view, "Message sent", Snackbar.LENGTH_LONG)
                    .setAction("UNDO", undoView -> {
                        int last = messages.size() - 1;
                        if (last >= 0) {
                            messages.remove(last);
                            adapter.notifyItemRemoved(last);
                            updateVisibility(rvMessages, profileSection);
                        }
                        messageInput.setText(text);
                        messageInput.setSelection(text.length());
                        Toast.makeText(requireContext(), "Message restored", Toast.LENGTH_SHORT).show();
                    })
                    .show();
        });

        backButton.setOnClickListener(v -> new AlertDialog.Builder(requireContext())
                .setTitle("Leave chat?")
                .setMessage("Are you sure you want to go back?")
                .setPositiveButton("Leave", (dialog, which) ->
                        requireActivity().getOnBackPressedDispatcher().onBackPressed())
                .setNegativeButton("Stay", null)
                .show());
    }

    // Show the message list once there are messages, otherwise show the profile
    private void updateVisibility(RecyclerView rv, View profileSection) {
        boolean hasMessages = !messages.isEmpty();
        rv.setVisibility(hasMessages ? View.VISIBLE : View.GONE);
        profileSection.setVisibility(hasMessages ? View.GONE : View.VISIBLE);
    }
}