package com.example.vishatask;

import static android.widget.Toast.makeText;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
GridView mGridView;
ArrayList<String> text;
ArrayList<Integer> image;
    private int activityMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        text = new ArrayList<>();
        image = new ArrayList<>();
        mGridView =findViewById(R.id.gridView);
        fillArray();
gridAdapter adapter = new gridAdapter(this, image, text) {
    @Override
    public int getCount() {
        return 0;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return null;
    }
};
mGridView.setAdapter((ListAdapter) adapter);
mGridView.setOnItemClickListener(this::onItemClick);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void setContentView(int ActivityMain){
        activityMain = ActivityMain;

    }
    public void fillArray(){
        text.add("Dice1");
        text.add("Dice2");
        text.add("Dice3");
        text.add("Dice4");
        text.add("Dice5");
        text.add("Dice6");

        image.add(R.drawable.dice1);
        image.add(R.drawable.dice2);
        image.add(R.drawable.dice3);
        image.add(R.drawable.dice4);
        image.add(R.drawable.dice5);
        image.add(R.drawable.dice6);

    }

    private void onItemClick(AdapterView<?> parent, View view, int position, long id) {

    }

    private java.awt.Component makeText(String s, int i) {
    }

}

