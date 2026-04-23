package com.example.onlineautohaus;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlineautohaus.model.Car;
import com.example.onlineautohaus.repository.CarRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SearchActivity extends AppCompatActivity
{
    private AutoCompleteTextView brandView, modelView;
    private Spinner yearFromSpinner, yearToSpinner;
    private EditText costFromEdit, costToEdit;
    private Button searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        brandView = findViewById(R.id.brandView);
        modelView = findViewById(R.id.modelView);
        yearFromSpinner = findViewById(R.id.yearFromSpinner);
        yearToSpinner = findViewById(R.id.yearToSpinner);
        costFromEdit = findViewById(R.id.costFromEdit);
        costToEdit = findViewById(R.id.costToEdit);
        searchButton = findViewById(R.id.searchButton);

        List<Car> cars = CarRepository.getCars();
        Set<String> brands = new HashSet<>();
        Set<String> models = new HashSet<>();
        Set<Integer> years = new HashSet<>();

        for (Car car : cars) {
            brands.add(car.getBrand());
            models.add(car.getModel());
            years.add(car.getYear());
        }

        ArrayAdapter<String> brandAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, new ArrayList<>(brands));
        brandView.setAdapter(brandAdapter);

        ArrayAdapter<String> modelAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, new ArrayList<>(models));
        modelView.setAdapter(modelAdapter);

        List<String> yearOptions = new ArrayList<>();
        yearOptions.add("Любой");
        for (Integer y : years) {
            yearOptions.add(String.valueOf(y));
        }

        ArrayAdapter<String> yearAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, yearOptions);
        yearAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        yearFromSpinner.setAdapter(yearAdapter);
        yearToSpinner.setAdapter(yearAdapter);

        searchButton.setOnClickListener(v -> {
            String brand = brandView.getText().toString().trim();
            String model = modelView.getText().toString().trim();
            String costFromStr = costFromEdit.getText().toString();
            String costToStr = costToEdit.getText().toString();

            String yearFromStr = (String) yearFromSpinner.getSelectedItem();
            String yearToStr = (String) yearToSpinner.getSelectedItem();

            Integer yearFrom = yearFromStr.equals("Любой") ? null : Integer.parseInt(yearFromStr);
            Integer yearTo = yearToStr.equals("Любой") ? null : Integer.parseInt(yearToStr);

            Double costFrom = costFromStr.isEmpty() ? null : Double.parseDouble(costFromStr);
            Double costTo = costToStr.isEmpty() ? null : Double.parseDouble(costToStr);

            ArrayList<Car> result = new ArrayList<>();

            boolean noCriteria = brand.isEmpty() && model.isEmpty()
                    && yearFrom == null && yearTo == null
                    && costFrom == null && costTo == null;

            if (noCriteria) {
                result.addAll(cars);
            } else {
                for (Car car : cars) {
                    if (!brand.isEmpty() && !car.getBrand().toLowerCase().contains(brand.toLowerCase())) continue;
                    if (!model.isEmpty() && !car.getModel().toLowerCase().contains(model.toLowerCase())) continue;
                    if (yearFrom != null && car.getYear() < yearFrom) continue;
                    if (yearTo != null && car.getYear() > yearTo) continue;
                    if (costFrom != null && car.getCost() < costFrom) continue;
                    if (costTo != null && car.getCost() > costTo) continue;
                    result.add(car);
                }
            }

            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("searchResult", result);
            setResult(RESULT_OK, intent);
            finish();
        });
    }
}
