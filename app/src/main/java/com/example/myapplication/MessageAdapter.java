package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {
    private List<MessageItem> messageList;

    public MessageAdapter(List<MessageItem> messageList) {
        this.messageList = messageList;
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_message, parent, false);
        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        MessageItem item = messageList.get(position);

        holder.userName.setText(item.getUserName());
        holder.messageText.setText(item.getMessageText());
        holder.time.setText(item.getTime());

        if (item.getAvatarResource() != 0) {
            holder.avatar.setImageResource(item.getAvatarResource());
        }

        if (item.isUnread()) {
            holder.unreadIndicator.setVisibility(View.VISIBLE);
        } else {
            holder.unreadIndicator.setVisibility(View.GONE);
        }

        // Отображение контента поста, если он есть
        if (item.hasPostContent()) {
            holder.actionsLayout.setVisibility(View.VISIBLE);

            if (item.getPostImageResource() != 0) {
                holder.postImage.setVisibility(View.VISIBLE);
                holder.postImage.setImageResource(item.getPostImageResource());
            } else {
                holder.postImage.setVisibility(View.GONE);
            }

            if (item.getHashtags() != null && !item.getHashtags().isEmpty()) {
                holder.hashtags.setVisibility(View.VISIBLE);
                holder.hashtags.setText(item.getHashtags());
            } else {
                holder.hashtags.setVisibility(View.GONE);
            }

            holder.likeCount.setText(String.valueOf(item.getLikeCount()));
            holder.repostCount.setText(String.valueOf(item.getRepostCount()));
            holder.downloadCount.setText(String.valueOf(item.getDownloadCount()));
        } else {
            holder.actionsLayout.setVisibility(View.GONE);
            holder.postImage.setVisibility(View.GONE);
            holder.hashtags.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    static class MessageViewHolder extends RecyclerView.ViewHolder {
        ImageView avatar;
        TextView userName;
        TextView time;
        TextView messageText;
        ImageView unreadIndicator;
        ImageView postImage;
        TextView hashtags;
        LinearLayout actionsLayout;
        TextView likeCount;
        TextView repostCount;
        TextView downloadCount;

        public MessageViewHolder(@NonNull View itemView) {
            super(itemView);
            avatar = itemView.findViewById(R.id.avatar);
            userName = itemView.findViewById(R.id.user_name);
            time = itemView.findViewById(R.id.time);
            messageText = itemView.findViewById(R.id.message_text);
            unreadIndicator = itemView.findViewById(R.id.unread_indicator);
            postImage = itemView.findViewById(R.id.post_image);
            hashtags = itemView.findViewById(R.id.hashtags);
            actionsLayout = itemView.findViewById(R.id.actions_layout);
            likeCount = itemView.findViewById(R.id.like_count);
            repostCount = itemView.findViewById(R.id.repost_count);
            downloadCount = itemView.findViewById(R.id.download_count);
        }
    }
}
