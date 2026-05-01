package com.xz.bt.mcu.android.ControlViews;

import android.app.Activity;
import android.os.Bundle;

import android.view.View;
import android.widget.ImageView;

import com.xz.bt.mcu.android.R;

public class DataPackHelpActivity extends Activity {

    ImageView exit;

    @Override
    protected void onCreate( Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.data_pack_help_layout);

        exit = findViewById(R.id.data_pack_help_back_button);

        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


    }
}
