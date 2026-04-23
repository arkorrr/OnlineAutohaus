package com.example.onlineautohaus;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.onlineautohaus.adapter.CarAdapter;
import com.example.onlineautohaus.model.Car;
import java.util.ArrayList;
import java.util.List;
import android.content.Intent;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    private List<Car> carList;
    private CarAdapter adapter;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        Button searchButton = findViewById(R.id.searchButton);

        carList = new ArrayList<>();
        carList.add(new Car("Toyota", "Camry", 2020, "Отличное состояние", 15000, R.drawable.ic_launcher_background));
        carList.add(new Car("BMW", "X5", 2018, "Полный привод", 25000, R.drawable.ic_launcher_foreground));
        carList.add(new Car("Audi", "A6", 2019, "Бизнес-класс", 22000, R.drawable.ic_launcher_background));
        carList.add(new Car("Mercedes", "C-Class", 2021, "Новый салон", 28000, R.drawable.ic_launcher_background));

        adapter = new CarAdapter(this, carList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Car selectedCar = adapter.getItem(position);
            Toast.makeText(this,
                    "Вы выбрали: " + selectedCar.getBrand() + " " + selectedCar.getModel() +
                            " (" + selectedCar.getYear() + ")",
                    Toast.LENGTH_SHORT).show();
        });

        // Важно: запускаем с ожиданием результата
        searchButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SearchActivity.class);
            startActivityForResult(intent, 100);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == RESULT_OK) {
            ArrayList<Car> result = data.getParcelableArrayListExtra("searchResult");
            if (result != null) {
                adapter = new CarAdapter(this, result);
                listView.setAdapter(adapter);
            }
        }
    }
}
