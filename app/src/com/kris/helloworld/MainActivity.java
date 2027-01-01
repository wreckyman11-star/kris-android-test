package com.kris.helloworld;
import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;
public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        TextView t = new TextView(this);
        t.setText("Hello World");
        t.setTextSize(36);
        t.setGravity(Gravity.CENTER);
        setContentView(t);
    }
}
