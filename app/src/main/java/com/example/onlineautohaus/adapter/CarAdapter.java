package com.example.onlineautohaus.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.onlineautohaus.R;
import com.example.onlineautohaus.model.Car;

import java.util.List;

public class CarAdapter extends ArrayAdapter<Car> {
    private Context context;
    private List<Car> cars;

    public CarAdapter(Context context, List<Car> cars) {
        super(context, 0, cars);
        this.context = context;
        this.cars = cars;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_car, parent, false);
        }

        Car car = cars.get(position);

        ImageView imageView = convertView.findViewById(R.id.carImageView);
        TextView brand = convertView.findViewById(R.id.brandTextView);
        TextView model = convertView.findViewById(R.id.modelTextView);
        TextView year = convertView.findViewById(R.id.yearTextView);
        TextView description = convertView.findViewById(R.id.descriptionTextView);
        TextView cost = convertView.findViewById(R.id.costTextView);

        imageView.setImageResource(car.getPhotoResId());
        brand.setText(car.getBrand());
        model.setText(car.getModel());
        year.setText(String.valueOf(car.getYear()));
        description.setText(car.getDescription());
        cost.setText(car.getCost() + " $");

        return convertView;
    }
}

