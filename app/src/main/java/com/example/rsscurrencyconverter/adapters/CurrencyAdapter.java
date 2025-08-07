package com.example.rsscurrencyconverter.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.rsscurrencyconverter.R;
import com.example.rsscurrencyconverter.data.Currency;

import java.util.List;

public class CurrencyAdapter extends ArrayAdapter<Currency> {

    public CurrencyAdapter(@NonNull Context context, @NonNull List<Currency> data) {
        super(context, 0, data);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_currency, parent, false);
        CurrencyHolder holder = new CurrencyHolder(convertView);
        Currency currency = getItem(position);
        holder.ccTextView.setText(currency.getCc() + " (" + currency.getTxt() + ")");
        holder.rateTextView.setText(getContext().getString(R.string.buy_text)+": " + currency.getRate() + " UAH");
        return convertView;
    }

    private static class CurrencyHolder {
        TextView ccTextView;
        TextView rateTextView;

        public CurrencyHolder(@NonNull View itemView) {
            ccTextView = itemView.findViewById(R.id.ccTextView);
            rateTextView = itemView.findViewById(R.id.rateTextView);
        }
    }
}
