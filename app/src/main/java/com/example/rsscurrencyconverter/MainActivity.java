package com.example.rsscurrencyconverter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.AsyncTaskLoader;
import androidx.loader.content.Loader;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;

import com.example.rsscurrencyconverter.adapters.CurrencyAdapter;
import com.example.rsscurrencyconverter.data.Currency;
import com.example.rsscurrencyconverter.databinding.ActivityMainBinding;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;

import java.io.InputStreamReader;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity implements
        LoaderManager.LoaderCallbacks<List<Currency>>,
        Loader.OnLoadCanceledListener<List<Currency>> {

    private ActivityMainBinding binding;
    private static final String ADR = "https://bank.gov.ua/NBUStatService/v1/statdirectory/exchange?json";
    public static final int LOADER_ID = 1;
    public static final String ADR_KEY = "adr_key";
    private Loader<List<Currency>> loader;
    public static final String TAG = "FF";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(R.layout.activity_main);
        //1
/*
        loader = LoaderManager.getInstance(this).initLoader(LOADER_ID, null, this);
*/
        //2
        Bundle bundle = new Bundle();
        bundle.putString(ADR_KEY, ADR);
        loader = LoaderManager.getInstance(this).initLoader(LOADER_ID, bundle, this);
        //3
        loader.registerOnLoadCanceledListener(this); //какой клас с методоами будет обрабатывать
        //
        loader.forceLoad();
    }

    @SuppressLint("StaticFieldLeak")
    @NonNull
    @Override
    public Loader<List<Currency>> onCreateLoader(int id, @Nullable Bundle args) {
        if (id == LOADER_ID) {
            Log.d(TAG, "onCreateLoader: ");
            return new AsyncTaskLoader<List<Currency>>(MainActivity.this) {
                @Nullable
                @Override
                public List<Currency> loadInBackground() {
                    //load
                    try {
                        URL url = new URL(args.getString(ADR_KEY));
                        return new Gson().fromJson(new JsonReader(new InputStreamReader(url.openStream())),
                                new TypeToken<ArrayList<Currency>>() {
                                });
                    } catch (Exception e) {
                        Log.d(TAG, "loadInBackground: " + e.getMessage());
                    }
                    return null;
                }
            };
        }
        throw new RuntimeException("wrong loader id");
    }

    @Override
    public void onLoadFinished(@NonNull Loader<List<Currency>> loader, List<Currency> data) {
        Log.d(TAG, "onLoadFinished: " + data.toString());
       /* ArrayAdapter<Currency> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_currency,
                data) {

        };*/
        //listview
        /*CurrencyAdapter adapter = new CurrencyAdapter(this, data);
        ListView listView = findViewById(R.id.listViewCurrency);
        listView.setAdapter(adapter);*/
        //binding.listViewCurrency.setAdapter(adapter); // ненавиджу!!!!!! потратив уйму часу...
    }

    @Override
    public void onLoaderReset(@NonNull Loader<List<Currency>> loader) {

    }

    @Override
    public void onLoadCanceled(@NonNull Loader<List<Currency>> loader) {

    }
}