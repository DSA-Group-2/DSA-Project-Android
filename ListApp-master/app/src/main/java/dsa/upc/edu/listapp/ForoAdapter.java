package dsa.upc.edu.listapp;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import dsa.upc.edu.listapp.github.ForoMensaje;

public class ForoAdapter extends RecyclerView.Adapter<ForoAdapter.ViewHolder> {
    private List<ForoMensaje> values = new ArrayList<>();
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtAutor, txtTexto, txtFecha;

        public ViewHolder(View v) {
            super(v);
            txtAutor = v.findViewById(R.id.txtAutor);
            txtTexto = v.findViewById(R.id.txtTexto);
            txtFecha = v.findViewById(R.id.txtFecha);
        }
    }

    public void setData(List<ForoMensaje> lista) {
        values = (lista != null) ? lista : new ArrayList<ForoMensaje>();
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_foro, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ForoMensaje m = values.get(position);
        holder.txtAutor.setText(m.username);
        holder.txtTexto.setText(m.texto);
        holder.txtFecha.setText(m.fecha);
    }

    @Override
    public int getItemCount() {
        return values.size();
    }
}