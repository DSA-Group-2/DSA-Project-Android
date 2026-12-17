package dsa.upc.edu.listapp;

import java.util.ArrayList;
import java.util.List;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import dsa.upc.edu.listapp.github.Product;
import dsa.upc.edu.listapp.github.ProductApi;
import android.widget.Button;
import android.widget.Toast;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {
    private List<Product> values;

    // Provide a reference to the views for each data item
    // Complex data items may need more than one view per item, and
    // you provide access to all the views for a data item in a view holder
    public class ViewHolder extends RecyclerView.ViewHolder {
        // each data item is just a string in this case
        public TextView txtHeader;
        public TextView txtFooter;
        public ImageView icon;
        public Button btnComprar;
        public View layout;

        public ViewHolder(View v) {
            super(v);
            layout = v;
            txtHeader = (TextView) v.findViewById(R.id.firstLine);
            txtFooter = (TextView) v.findViewById(R.id.secondLine);
            icon = (ImageView) v.findViewById(R.id.icon);
            btnComprar = (Button) v.findViewById(R.id.btnComprar);
        }
    }

    public void setData(List<Product> myDataset) {
        values = myDataset;
        notifyDataSetChanged();
    }

    public void add(int position, Product item) {
        values.add(position, item);
        notifyItemInserted(position);
    }

    public void remove(int position) {
        values.remove(position);
        notifyItemRemoved(position);
    }

    public MyAdapter() {
        values = new ArrayList<>();
    }

    // Provide a suitable constructor (depends on the kind of dataset)
    public MyAdapter(List<Product> myDataset) {
        values = myDataset;
    }

    // Create new views (invoked by the layout manager)
    @Override
    public MyAdapter.ViewHolder onCreateViewHolder(ViewGroup parent,
                                                   int viewType) {
        // create a new view
        LayoutInflater inflater = LayoutInflater.from(
                parent.getContext());
        View v =
                inflater.inflate(R.layout.row_layout, parent, false);
        // set the view's size, margins, paddings and layout parameters
        ViewHolder vh = new ViewHolder(v);
        return vh;
    }

    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        // - get element from your dataset at this position
        // - replace the contents of the view with that element
        final Product c = values.get(position);
        final String name = c.name;
        holder.txtHeader.setText(name);

        holder.txtFooter.setText("Precio: " + c.price + " monedas");

        //Acción al pusar el botón comprar.
        holder.btnComprar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MainActivity activity = (MainActivity) v.getContext(); //referencia a MainActivity, para poder usar el metodo creado
                activity.comprarProducto(c); //envia producto c al metodo comprar
            }
        });



        String url = c.image_url;
        if (url != null && !url.trim().isEmpty())
        {
            url = url.trim();

            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                if (url.startsWith("/"))
                {
                    url = url.substring(1);
                }

                //url = "https://dsa2.upc.edu/" + url;
                url = "http://10.0.2.2:8080/" + url;
            }
        }

        else
        {
            url = null;
        }


        GlideApp.with(holder.icon.getContext())
                .load(url)
                //.placeholder(R.drawable.portadajuego)
                .placeholder(android.R.drawable.ic_popup_sync)
                .into(holder.icon);
    }

    // Return the size of your dataset (invoked by the layout manager)
    @Override
    public int getItemCount() {
        return values.size();
    }

}