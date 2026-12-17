package dsa.upc.edu.listapp;

import dsa.upc.edu.listapp.github.*;


import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.List;

public class MediaAdapter extends RecyclerView.Adapter<MediaAdapter.ViewHolder> {

    private List<Media> videos;

    public MediaAdapter(List<Media> videos) {
        this.videos = videos;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_media, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Media video = videos.get(position);

        holder.txtDescripcion.setText(video.description);
        holder.txtEnlace.setText(video.video);
    }

    @Override
    public int getItemCount() {
        return videos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtDescripcion;
        TextView txtEnlace;

        public ViewHolder(View itemView) {
            super(itemView);

            txtDescripcion = itemView.findViewById(R.id.txtDescripcion);
            txtEnlace = itemView.findViewById(R.id.txtEnlace);
        }
    }
}

