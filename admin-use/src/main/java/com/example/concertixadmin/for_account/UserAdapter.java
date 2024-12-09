package com.example.concertixadmin.for_account;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.concertixadmin.R;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.ViewHolder> {

    private ArrayList<UserReference> user_accounts;
    private final Context context;

    // constructor for the filter and user account
    public UserAdapter(ArrayList<UserReference> user_accounts, Context context) {
        this.user_accounts = user_accounts;
        this.context = context;
    }

    public void setFilteredSearch(ArrayList user_accounts){
        this.user_accounts = user_accounts;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context).inflate(R.layout.cardview_users, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull UserAdapter.ViewHolder holder, int position) {
        UserReference user_ref = user_accounts.get(position);
        holder.fullname.setText(TextUtils.concat(user_ref.getFirstName(), " ", user_ref.getLastName()));

        // add button action to the preview button
        holder.prev.setOnClickListener(v -> {
            UserReference userReference = user_accounts.get(holder.getAdapterPosition());
            Intent intent = new Intent(context, UpdateDeleteUser.class);
            intent.putExtra("users", userReference);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return user_accounts.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView fullname;
        private Button prev;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // to hold the id of fullname
            fullname = itemView.findViewById(R.id.fullname);
            // to hold the id of preview_button
            prev = itemView.findViewById(R.id.button_preview);
        }
    }
}
