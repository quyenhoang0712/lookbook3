package com.example.androidpersistence;

public class Contact {
    private long id;
    private String name;
    private String dob;
    private String email;
    private int avatarIndex; // 0..3

    public Contact(long id, String name, String dob, String email, int avatarIndex) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.avatarIndex = avatarIndex;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getDob() { return dob; }
    public String getEmail() { return email; }
    public int getAvatarIndex() { return avatarIndex; }
}
