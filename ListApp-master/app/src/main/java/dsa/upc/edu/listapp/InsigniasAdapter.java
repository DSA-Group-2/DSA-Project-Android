package dsa.upc.edu.listapp;

import java.util.ArrayList;
import java.util.List;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import dsa.upc.edu.listapp.github.Insignia;

public class InsigniasAdapter extends RecyclerView.Adapter<InsigniasAdapter.ViewHolder> {
    private List<Insignia> values;

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView txtHeader;
        public ImageView icon;
        public View layout;

        public ViewHolder(View v) {
            super(v);
            layout = v;
            txtHeader = (TextView) v.findViewById(R.id.firstLine);
            icon = (ImageView) v.findViewById(R.id.icon);
        }
    }

    public void setData(List<Insignia> myDataset) {
        values = myDataset;
        notifyDataSetChanged();
    }

    public InsigniasAdapter() {
        values = new ArrayList<>();
    }

    public InsigniasAdapter(List<Insignia> myDataset) {
        values = myDataset;
    }

    @Override
    public InsigniasAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View v = inflater.inflate(R.layout.row_insignia, parent, false);
        ViewHolder vh = new ViewHolder(v);
        return vh;
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {

        final Insignia c = values.get(position);
        holder.txtHeader.setText(c.name);

        GlideApp.with(holder.icon.getContext())
                .load(c.avatar)
                .placeholder(android.R.drawable.ic_popup_sync)
                .into(holder.icon);
    }

    @Override
    public int getItemCount() {
        return values.size();
    }

}