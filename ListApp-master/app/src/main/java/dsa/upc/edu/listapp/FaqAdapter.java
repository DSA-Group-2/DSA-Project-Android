package dsa.upc.edu.listapp;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import dsa.upc.edu.listapp.github.Faq;

public class FaqAdapter extends RecyclerView.Adapter<FaqAdapter.ViewHolder> {

    private List<Faq> values = new ArrayList<Faq>();

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView txtPregunta;
        public TextView txtRespuesta;
        public TextView txtInfo;

        public ViewHolder(View v) {
            super(v);
            txtPregunta = v.findViewById(R.id.txtPregunta);
            txtRespuesta = v.findViewById(R.id.txtRespuesta);
            txtInfo = v.findViewById(R.id.txtInfo);
        }
    }

    public void setData(List<Faq> lista) {
        values = lista;
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_faq, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Faq f = values.get(position);
        holder.txtPregunta.setText(f.getQuestion());
        holder.txtRespuesta.setText(f.getAnswer());
        holder.txtInfo.setText(f.getSender() + " · " + f.getDate());
    }

    @Override
    public int getItemCount() {
        return values.size();
    }
}
