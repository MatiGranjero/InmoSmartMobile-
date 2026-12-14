package com.ispc.inmosmartmobile;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

class UltimasAdapter extends RecyclerView.Adapter<UltimasAdapter.ViewHolder> {

    private final List<Inmueble> propiedades;

    UltimasAdapter(List<Inmueble> propiedades) {
        this.propiedades = propiedades;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_favorito, parent, false);
        // ViewPager2 exige que cada página ocupe todo su espacio
        view.getLayoutParams().height = ViewGroup.LayoutParams.MATCH_PARENT;
        // La estrella sirve para quitar favoritos: acá no corresponde
        view.findViewById(R.id.btnQuitarFavorito).setVisibility(View.GONE);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Inmueble propiedad = propiedades.get(position);
        holder.titulo.setText(propiedad.getTitulo());
        holder.precio.setText("$ " + propiedad.getPrecio());

        Glide.with(holder.imagen.getContext())
                .load(propiedad.getImagen())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(holder.imagen);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetallePropiedadActivity.class);
            intent.putExtra("propiedad_id", Integer.parseInt(propiedad.getId()));
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return propiedades.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView imagen;
        final TextView titulo, precio;

        ViewHolder(View view) {
            super(view);
            imagen = view.findViewById(R.id.imgFavorito);
            titulo = view.findViewById(R.id.tvTituloFavorito);
            precio = view.findViewById(R.id.tvPrecioFavorito);
        }
    }
}
