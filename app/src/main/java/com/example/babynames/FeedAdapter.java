package com.example.babynames;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FeedAdapter extends RecyclerView.Adapter<FeedAdapter.FeedViewHolder> {

    private List<FeedItem> list;
    private OnItemClickListener listener;

    // ✅ pass favourite state to activity
    public interface OnItemClickListener {
        void onIconClick(String name, boolean isFavourite,String action);
    }

    public FeedAdapter(List<FeedItem> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FeedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_feed, parent, false);
        return new FeedViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedViewHolder holder, int position) {
        FeedItem item = list.get(position);

        holder.tvName.setText(item.getName());
        holder.tvAction.setText(item.getAction());

        // ⭐ set icon based on favourite state
        holder.imgIcon.setImageResource(
                item.isFavourite()
                        ? R.drawable.ic_baseline_star_24
                        : R.drawable.ic_baseline_star_border_24
        );

        // toggle icon when clicked
        holder.imgIcon.setOnClickListener(v -> {
            item.setFavourite(!item.isFavourite()); // toggle state

            // update icon
            holder.imgIcon.setImageResource(
                    item.isFavourite()
                            ? R.drawable.ic_baseline_star_24
                            : R.drawable.ic_baseline_star_border_24
            );

            // notify activity with name + favourite state
            listener.onIconClick(item.getName(), item.isFavourite(),item.getAction());
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class FeedViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvAction;
        ImageView imgIcon;

        public FeedViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvAction = itemView.findViewById(R.id.tvAction);
            imgIcon = itemView.findViewById(R.id.imgIcon);
        }
    }
}
