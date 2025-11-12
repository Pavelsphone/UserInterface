package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private MessageAdapter adapter;
    private List<MessageItem> messageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        loadSampleData();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recycler_view);
    }

    private void setupRecyclerView() {
        messageList = new ArrayList<>();
        adapter = new MessageAdapter(messageList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void loadSampleData() {
        // Обычные сообщения без контента поста
        messageList.add(new MessageItem("John Doe", "Hey, how are you doing today?", "12:45", true, 0, 0, null, 0, 0, 0, false));
        messageList.add(new MessageItem("Jane Smith", "Don't forget about our meeting tomorrow", "11:30", false, 0, 0, null, 0, 0, 0, false));

        // Сообщения с контентом поста
        messageList.add(new MessageItem("Bob Johnson", "Check out this amazing sunset!", "10:15", true, 0,
                R.drawable.sample_image, "#sunset #nature #photography", 24, 5, 3, true));
        messageList.add(new MessageItem("Alice Brown", "The documents are ready for review", "Yesterday", false, 0, 0, null, 0, 0, 0, false));
        messageList.add(new MessageItem("Charlie Wilson", "Beautiful mountain view from my hike today", "Yesterday", false, 0,
                R.drawable.sample_image2, "#mountains #hiking #adventure", 42, 8, 12, true));

        adapter.notifyDataSetChanged();
    }
}

