package com.example.vishatask;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;

import java.util.ArrayList;
public abstract class gridAdapter extends BaseAdapter {

private Context context;
private ArrayList<String> text;
private ArrayList<Integer> image;
private LayoutInflater Inflater;

    public gridAdapter(MainActivity mainActivity, ArrayList<Integer> image, ArrayList<String> text) {
    }

    public gridadapter getgridadapter() {
        return new gridadapter();
    }

    public class gridadapter {


        private final LayoutInflater Inflator;
        private Context  context;
        private final ArrayList<Integer> Image;
        private final ArrayList<String> Text;


        private gridadapter() {

            this.context = context;
            this.Image = image;
            this.Text = text;
            this.Inflator=LayoutInflater.from(context);
        }

    }
}
