package com.rubenm.listadeelementosrecyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rubenm.listadeelementosrecyclerview.model.Element;

import java.util.List;


public class ElementAdapter extends RecyclerView.Adapter<ElementAdapter.ViewHolder> {

    // Esta lista ahora será un RealmResults<Element>
    private List<Element> elements;
    private Context context;
    private boolean isHorizontal = false;
    private OnItemClickListener listener;

    public ElementAdapter(Context context, List<Element> elements, OnItemClickListener listener) {
        this.context = context;
        this.elements = elements;
        this.listener = listener;
    }

    public void setHorizontal(boolean horizontal) {
        this.isHorizontal = horizontal;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutRes = isHorizontal ? R.layout.item_horizontal : R.layout.item_vertical;
        View view = LayoutInflater.from(context).inflate(layoutRes, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Element element = elements.get(position);
        holder.textView.setText(element.getName());
        // Usamos el getter
        holder.imageView.setImageResource(element.getImageResId());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(element);
            }
        });
    }


    //saber cunto items tiene que imprimir
    @Override
    public int getItemCount() {
        return elements.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
            textView = itemView.findViewById(R.id.textView);
        }
    }

    public interface OnItemClickListener {
        void onItemClick(Element element);
    }
}