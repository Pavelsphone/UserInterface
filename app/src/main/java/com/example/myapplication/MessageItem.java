package com.example.myapplication;

public class MessageItem {
    private String userName;
    private String messageText;
    private String time;
    private boolean isUnread;
    private int avatarResource;
    private int postImageResource;
    private String hashtags;
    private int likeCount;
    private int repostCount;
    private int downloadCount;
    private boolean hasPostContent;

    public MessageItem(String userName, String messageText, String time, boolean isUnread,
                       int avatarResource, int postImageResource, String hashtags,
                       int likeCount, int repostCount, int downloadCount, boolean hasPostContent) {
        this.userName = userName;
        this.messageText = messageText;
        this.time = time;
        this.isUnread = isUnread;
        this.avatarResource = avatarResource;
        this.postImageResource = postImageResource;
        this.hashtags = hashtags;
        this.likeCount = likeCount;
        this.repostCount = repostCount;
        this.downloadCount = downloadCount;
        this.hasPostContent = hasPostContent;
    }

    // Геттеры
    public String getUserName() { return userName; }
    public String getMessageText() { return messageText; }
    public String getTime() { return time; }
    public boolean isUnread() { return isUnread; }
    public int getAvatarResource() { return avatarResource; }
    public int getPostImageResource() { return postImageResource; }
    public String getHashtags() { return hashtags; }
    public int getLikeCount() { return likeCount; }
    public int getRepostCount() { return repostCount; }
    public int getDownloadCount() { return downloadCount; }
    public boolean hasPostContent() { return hasPostContent; }

    // Сеттеры
    public void setUserName(String userName) { this.userName = userName; }
    public void setMessageText(String messageText) { this.messageText = messageText; }
    public void setTime(String time) { this.time = time; }
    public void setUnread(boolean unread) { isUnread = unread; }
    public void setAvatarResource(int avatarResource) { this.avatarResource = avatarResource; }
    public void setPostImageResource(int postImageResource) { this.postImageResource = postImageResource; }
    public void setHashtags(String hashtags) { this.hashtags = hashtags; }
    public void setLikeCount(int likeCount) { this.likeCount = likeCount; }
    public void setRepostCount(int repostCount) { this.repostCount = repostCount; }
    public void setDownloadCount(int downloadCount) { this.downloadCount = downloadCount; }
    public void setHasPostContent(boolean hasPostContent) { this.hasPostContent = hasPostContent; }
}


