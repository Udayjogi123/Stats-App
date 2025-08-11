package com.ws.staticapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.RadarData;
import com.github.mikephil.charting.data.RadarDataSet;
import com.github.mikephil.charting.data.RadarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    BarChart barChart;
    PieChart pieChart;
    RadarChart radarChart;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        barChart = findViewById(R.id.barChart);
        pieChart = findViewById(R.id.pieChart);
        radarChart = findViewById(R.id.radarChart);

        setupBarChart();
        setupPiechart();
        setupRadarChart();
    }

    private void setupRadarChart() {
        ArrayList<RadarEntry> entries = new ArrayList<>();
        entries.add(new RadarEntry(1f));
        entries.add(new RadarEntry(2f));
        entries.add(new RadarEntry(3f));
        entries.add(new RadarEntry(4f));

        RadarDataSet dataSet = new RadarDataSet(entries,"Assessment Weightage");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);

        RadarData data = new RadarData(dataSet);

        radarChart.setData(data);
        radarChart.animateY(1000);
        radarChart.getDescription().setText("Assessment Distribution");
        radarChart.invalidate();

    }

    private void setupPiechart() {
        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(30f,"HomeWork"));
        entries.add(new PieEntry(40f,"ClassWork"));
        entries.add(new PieEntry(30f,"Attendance"));

        PieDataSet dataSet = new PieDataSet(entries,"Assessment Weightage");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);
        PieData data = new PieData(dataSet);

        pieChart.setData(data);
        pieChart.animateY(1000);
        pieChart.getDescription().setText("Assessment Distribution");
        pieChart.invalidate();
    }

    private void setupBarChart() {
        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0,85));
        entries.add(new BarEntry(1,75));
        entries.add(new BarEntry(2,90));
        entries.add(new BarEntry(3,80));

        BarDataSet dataSet = new BarDataSet(entries,"Marks in subject");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);

        BarData data = new BarData(dataSet);

        String[] labels = {"OOP","DSU","JPR","MAD"};
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);

        barChart.setData(data);
        barChart.animateY(1000);
        barChart.getDescription().setText("subject-wise Marks");
        barChart.invalidate();

    }
}