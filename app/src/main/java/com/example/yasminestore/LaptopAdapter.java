package com.example.yasminestore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class LaptopAdapter extends BaseAdapter implements Filterable {

    private List<Laptop> originalList;
    private List<Laptop> filteredList;
    private LayoutInflater inflater;

    public LaptopAdapter(Context context, List<Laptop> laptops) {
        this.originalList = laptops;
        this.filteredList = new ArrayList<>(laptops);
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return filteredList.size();
    }

    @Override
    public Object getItem(int position) {
        return filteredList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = inflater.inflate(R.layout.laptop_item, parent, false);

        Laptop laptop = filteredList.get(position);

        ImageView image = (ImageView) view.findViewById(R.id.image);
        TextView brand = (TextView) view.findViewById(R.id.brand);
        TextView price = (TextView) view.findViewById(R.id.price);
        TextView description = (TextView) view.findViewById(R.id.description);

        image.setImageResource(laptop.getImageResId());
        brand.setText(laptop.getBrand());
        price.setText("$" + laptop.getPrice());
        description.setText(laptop.getDescription());

        return view;
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                List<Laptop> filtered = new ArrayList<>();

                if (constraint == null || constraint.length() == 0) {
                    filtered.addAll(originalList);
                } else {
                    for (Laptop laptop : originalList) {
                        if (laptop.getBrand().toLowerCase().contains(constraint.toString().toLowerCase())) {
                            filtered.add(laptop);
                        }
                    }
                }

                FilterResults results = new FilterResults();
                results.values = filtered;
                return results;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                filteredList = (List<Laptop>) results.values;
                notifyDataSetChanged();
            }
        };
    }
}
