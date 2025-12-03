package com.example.androidpersistence;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private List<Contact> contacts;
    private int[] avatarResIds;

    public ContactAdapter(List<Contact> contacts, int[] avatarResIds) {
        this.contacts = contacts;
        this.avatarResIds = avatarResIds;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_contact, parent, false);
        return new ContactViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact c = contacts.get(position);
        holder.tvName.setText(c.getName());
        holder.tvDob.setText(c.getDob());
        holder.tvEmail.setText(c.getEmail());

        int index = c.getAvatarIndex();
        if (index >= 0 && index < avatarResIds.length) {
            holder.imgAvatar.setImageResource(avatarResIds[index]);
        } else {
            holder.imgAvatar.setImageResource(avatarResIds[0]);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), MainActivity.class);
            intent.putExtra("mode", "edit");
            intent.putExtra("id", c.getId());
            intent.putExtra("name", c.getName());
            intent.putExtra("dob", c.getDob());
            intent.putExtra("email", c.getEmail());
            intent.putExtra("avatarIndex", c.getAvatarIndex());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }

    static class ContactViewHolder extends RecyclerView.ViewHolder {

        ImageView imgAvatar;
        TextView tvName, tvDob, tvEmail;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            imgAvatar = itemView.findViewById(R.id.imgAvatarRow);
            tvName = itemView.findViewById(R.id.tvNameRow);
            tvDob = itemView.findViewById(R.id.tvDobRow);
            tvEmail = itemView.findViewById(R.id.tvEmailRow);
        }
    }
}
