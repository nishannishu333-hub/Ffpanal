package com.mahdi.hologram;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindSeek(R.id.generalSeek, R.id.generalValue, "General");
        bindSeek(R.id.redDotSeek, R.id.redDotValue, "Red Dot");
        bindSeek(R.id.scopeSeek, R.id.scopeValue, "2x Scope");

        Button demo = findViewById(R.id.demoButton);
        TextView status = findViewById(R.id.demoStatus);
        demo.setOnClickListener(v -> status.setText(
            "SAMPLE PING: Enemy marker detected (illustration only)."
        ));
    }

    private void bindSeek(int seekId, int textId, String label) {
        SeekBar seek = findViewById(seekId);
        TextView value = findViewById(textId);
        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar bar, int progress, boolean user) {
                value.setText(label + ": " + progress);
            }
            @Override public void onStartTrackingTouch(SeekBar bar) {}
            @Override public void onStopTrackingTouch(SeekBar bar) {}
        });
    }
}
