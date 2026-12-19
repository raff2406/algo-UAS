package com.uas.algo;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Layar bergaya terminal: output di atas, baris input + tombol Enter di bawah. */
public class MainActivity extends Activity {
    private final Shell shell = new Shell();
    private TextView out;
    private ScrollView scroll;
    private EditText input;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#0C0C0C"));
        root.setPadding(24, 48, 24, 24);

        scroll = new ScrollView(this);
        out = new TextView(this);
        out.setTypeface(Typeface.MONOSPACE);
        out.setTextColor(Color.parseColor("#33FF66"));
        out.setTextSize(12);
        out.setTextIsSelectable(true);
        scroll.addView(out);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1f));

        LinearLayout bar = new LinearLayout(this);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        input = new EditText(this);
        input.setTypeface(Typeface.MONOSPACE);
        input.setTextColor(Color.WHITE);
        input.setHint("ketik di sini...");
        input.setHintTextColor(Color.GRAY);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setImeOptions(EditorInfo.IME_ACTION_SEND);
        input.setOnEditorActionListener((v, id, e) -> { submit(); return true; });
        Button go = new Button(this);
        go.setText("Enter");
        go.setOnClickListener((View v) -> submit());
        bar.addView(input, new LinearLayout.LayoutParams(0, -2, 1f));
        bar.addView(go);
        root.addView(bar);
        setContentView(root);

        out.setText(shell.start());
    }

    private void submit() {
        String s = input.getText().toString();
        input.setText("");
        if (shell.isQuit()) { finish(); return; }
        out.append(s + "\n");
        out.append(shell.handle(s));
        if (shell.isQuit()) { input.setEnabled(false); }
        scroll.post(() -> scroll.fullScroll(View.FOCUS_DOWN));
    }
}
