package com.example.volumeslider;

import android.app.Activity;
import android.media.AudioManager;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends Activity {
    private AudioManager audioManager;
    private int maxVolume;
    private TextView volumeLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        audioManager = (AudioManager) getSystemService(AUDIO_SERVICE);
        maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
        int current = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (24 * getResources().getDisplayMetrics().density);
        layout.setPadding(pad, pad, pad, pad);

        TextView title = new TextView(this);
        title.setText("Media volume");
        title.setTextSize(24);
        layout.addView(title);

        volumeLabel = new TextView(this);
        volumeLabel.setTextSize(18);
        layout.addView(volumeLabel);

        SeekBar slider = new SeekBar(this);
        slider.setMax(maxVolume);
        slider.setProgress(current);
        layout.addView(slider);

        updateLabel(current);
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, progress, 0);
                updateLabel(progress);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        setContentView(layout);
    }

    private void updateLabel(int value) {
        int percent = maxVolume == 0 ? 0 : Math.round(value * 100f / maxVolume);
        volumeLabel.setText(percent + "%");
    }
}
