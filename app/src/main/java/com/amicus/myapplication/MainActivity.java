package com.amicus.myapplication;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.format.DateUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    TextView textView;
    ArrayList<State> states = new ArrayList<>();
    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setInitialDate();
        recyclerView = findViewById(R.id.list);
        StateAdapter.OnStateClickListener stateClickListener = new StateAdapter.OnStateClickListener() {
            @Override
            public void onStateClick(State state, int position) {
                Toast.makeText(getApplicationContext(), "Был выбран пункт "+state.getName(), Toast.LENGTH_SHORT).show();
            }
        };
        StateAdapter adapter = new StateAdapter(this,states,stateClickListener);
        recyclerView.setAdapter(adapter);
    }

    public void setInitialDate(){
        states.add(new State("Brzil","Brazilia",R.drawable.ic_launcher_background));
        states.add(new State("Russia","Msk",R.drawable.ic_launcher_background));
        states.add(new State("USa","NY",R.drawable.ic_launcher_background));
        states.add(new State("Turkey","Kemer",R.drawable.ic_launcher_background));
        states.add(new State("Japan","Osaka",R.drawable.ic_launcher_background));
        states.add(new State("China","Pekin",R.drawable.ic_launcher_background));
        states.add(new State("Norway","Oslo",R.drawable.ic_launcher_background));
        states.add(new State("Spain","Madrid",R.drawable.ic_launcher_background));
        states.add(new State("Belarus","Minsk",R.drawable.ic_launcher_background));
        states.add(new State("France","Paris",R.drawable.ic_launcher_background));
        states.add(new State("Ukraine","Kiev",R.drawable.ic_launcher_background));
        states.add(new State("Uzbekistan","Tashkent",R.drawable.ic_launcher_background));
        states.add(new State("Germany","Berlin",R.drawable.ic_launcher_background));
        states.add(new State("UK","London",R.drawable.ic_launcher_background));
    }

}