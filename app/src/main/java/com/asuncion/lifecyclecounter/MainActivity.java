package com.asuncion.lifecyclecounter;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Asuncion";

    public static final String EXTRA_NAME = "com.asuncion.lifecyclecounter.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.asuncion.lifecyclecounter.EXTRA_EMAIL";

    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_STATUS = "status";
    private static final String KEY_RELATIVE = "relative";

    private boolean useRelative = false;
    private EditText name_txt;
    private EditText edit_txt;
    private TextView status_msg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
        WindowCompat.enableEdgeToEdge(getWindow());

        String name = "";
        String email = "";
        String status = "Click Register to see status";
        if (savedInstanceState != null) {
            useRelative = savedInstanceState.getBoolean(KEY_RELATIVE, false);
            name = savedInstanceState.getString(KEY_NAME, "");
            email = savedInstanceState.getString(KEY_EMAIL, "");
            status = savedInstanceState.getString(KEY_STATUS, "Click Register to see status");
        }
        setContentView(useRelative
                ? R.layout.activity_event_relative
                : R.layout.activity_main);

        name_txt = findViewById(R.id.name_txt);
        edit_txt = findViewById(R.id.edit_txt);
        status_msg = findViewById(R.id.status_msg);
        Button reg_btn = findViewById(R.id.reg_btn);
        TextView switch_layout = findViewById(R.id.switch_layout);

        name_txt.setText(name);
        edit_txt.setText(email);
        status_msg.setText(status);

        reg_btn.setOnClickListener(v -> {
            String nameTyped = name_txt.getText().toString().trim();
            String emailTyped = edit_txt.getText().toString().trim();

            if (nameTyped.isEmpty()) {
                status_msg.setText("Enter your full name first.");
                return;
            }
            if (emailTyped.isEmpty()) {
                status_msg.setText("Enter your student email first.");
                return;
            }

            status_msg.setText("Registered: " + nameTyped + "  Email: " + emailTyped);

            Intent intent = new Intent(MainActivity.this, RegistrationDetailsActivity.class);
            intent.putExtra(EXTRA_NAME, nameTyped);
            intent.putExtra(EXTRA_EMAIL, emailTyped);
            startActivity(intent);
        });

        switch_layout.setText(useRelative
                ? "Switch to LinearLayout"
                : "Switch to RelativeLayout");

        switch_layout.setOnClickListener(v -> {
            useRelative = !useRelative;
            recreate();
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_RELATIVE, useRelative);
        outState.putString(KEY_NAME, name_txt.getText().toString());
        outState.putString(KEY_EMAIL, edit_txt.getText().toString());
        outState.putString(KEY_STATUS, status_msg.getText().toString());
    }

    @Override protected void onStart() {
        super.onStart(); Log.d(TAG, "onStart");
    }
    @Override protected void onResume() {
        super.onResume(); Log.d(TAG, "onResume");
    }
    @Override protected void onPause() {
        super.onPause(); Log.d(TAG, "onPause");
    }
    @Override protected void onStop() {
        super.onStop(); Log.d(TAG, "onStop");
    }
    @Override protected void onDestroy() {
        super.onDestroy(); Log.d(TAG, "onDestroy");
    }
    @Override protected void onRestart() {
        super.onRestart(); Log.d(TAG, "onRestart");
    }
}