package com.pepezaoo.rogtogether;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView textView = new TextView(this);
        textView.setText(
                "ROG Together Emulator\n" +
                "by pepezaoo\n\n" +
                "1. Enable NFC on both phones.\n" +
                "2. Open ROG Together on the receiving phone.\n" +
                "3. Select Receive on that phone.\n" +
                "4. Hold both phones back-to-back.\n\n" +
                "The emulator phone responds automatically over NFC."
        );
        textView.setTextSize(20);
        textView.setPadding(48, 48, 48, 48);

        setContentView(textView);
    }
}