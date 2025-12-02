package com.tools.sensores;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.TextView;

public class Sensores extends BroadcastReceiver {

    TextView tv;
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();

        if (action.equals(Intent.ACTION_BATTERY_LOW)) {
            Log.d("Sensores", "Batería baja");

        }

        if (action.equals(Intent.ACTION_BATTERY_OKAY)) {
            Log.d("Sensores", "Batería recuperada");
        }
    }


}