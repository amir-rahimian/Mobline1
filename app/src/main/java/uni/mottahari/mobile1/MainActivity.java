package uni.mottahari.mobile1;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView txtContextTarget;
    private ActionMode actionMode;

    private final String[] languages = {
            "Java", "Kotlin", "Python", "Dart"
    };

    private final boolean[] selectedLanguages = {
            false, true, false, false
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        txtContextTarget = findViewById(R.id.txtContextTarget);

        registerForContextMenu(txtContextTarget);

        setupMenuButtons();
        setupDialogButtons();
    }

    private void setupMenuButtons() {

        findViewById(R.id.btnPopup).setOnClickListener(this::showPopupMenu);

        findViewById(R.id.btnContext).setOnClickListener(v ->
                Toast.makeText(this, "Long press the text below", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnActionMode).setOnClickListener(v -> startActionMode());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_search) {
            showToast("Search clicked");
            return true;
        }

        if (id == R.id.menu_save) {
            showToast("Save clicked");
            return true;
        }

        if (id == R.id.menu_settings) {
            showToast("Settings clicked");
            return true;
        }

        if (id == R.id.menu_profile) {
            showToast("Profile clicked");
            return true;
        }

        if (id == R.id.menu_share) {
            showToast("Share clicked");
            return true;
        }

        if (id == R.id.menu_option1) {
            showToast("Option 1 clicked");
            return true;
        }

        if (id == R.id.menu_option2) {
            showToast("Option 2 clicked");
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showPopupMenu(View anchor) {

        PopupMenu popup = new PopupMenu(this, anchor);

        Menu m = popup.getMenu();
        m.add("Edit").setIcon(android.R.drawable.ic_menu_edit);
        m.add("Delete").setIcon(android.R.drawable.ic_menu_delete);
        m.add("Share").setIcon(android.R.drawable.ic_menu_share);

        SubMenu sm1 = m.addSubMenu("More options");
        sm1.add("Details");
        sm1.add("Details2");

        MenuItem java = m.add(1, 101, 0, "Java").setChecked(true);
        MenuItem kotlin = m.add(1, 102, 1, "Kotlin");
        MenuItem dart = m.add(1, 103, 2, "Dart");

        m.setGroupCheckable(1, true, true);

//        java.setChecked(true);

        popup.setOnMenuItemClickListener(item -> {

            showToast(item.getTitle().toString());

            if (item.getGroupId() == 1) {
                showToast("Selected: " + item.getTitle());
            }

            return true;
        });

        popup.setOnDismissListener(menu ->
                showToast("Popup dismissed")
        );

        popup.setGravity(Gravity.END);
        popup.show();
    }

    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo
    ) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Text Options");
        menu.setHeaderIcon(android.R.drawable.ic_menu_edit);

        menu.add(0, 201, 0, "Copy");
        menu.add(0, 202, 1, "Edit");
        menu.add(1, 203, 2, "Delete");
        menu.add(0, 204, 3, "Share");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId()) {

            case 201:
                showToast("Copy");
                return true;

            case 202:
                showToast("Edit");
                return true;

            case 203:
                showToast("Delete");
                return true;

            case 204:
                showToast("Share");
                return true;

            default:
                return super.onContextItemSelected(item);
        }
    }

    private void startActionMode() {

        if (actionMode != null) {
            return;
        }
        actionMode = startSupportActionMode(new androidx.appcompat.view.ActionMode.Callback() {
            @Override
            public boolean onCreateActionMode(androidx.appcompat.view.ActionMode mode, Menu menu) {
                mode.setTitle("1 Selected");
                mode.setSubtitle("Choose an action");

                menu.add(0, 301, 0, "Edit")
                        .setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);

                menu.add(0, 302, 1, "Share")
                        .setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);

                menu.add(0, 303, 2, "Delete")
                        .setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);

                return true;
            }

            @Override
            public boolean onPrepareActionMode(androidx.appcompat.view.ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public boolean onActionItemClicked(androidx.appcompat.view.ActionMode mode, MenuItem item) {
                if (item.getItemId() == 301) {
                    showToast("Edit selected");
                } else if (item.getItemId() == 302) {
                    showToast("Share selected");
                } else if (item.getItemId() == 303) {
                    showToast("Delete selected");
                } else {
                    return false;
                }

                mode.finish();
                return true;
            }

            @Override
            public void onDestroyActionMode(androidx.appcompat.view.ActionMode mode) {
                actionMode = null;
            }
        });
    }

    private void setupDialogButtons() {

        findViewById(R.id.btnBasic).setOnClickListener(v -> showBasicDialog());

        findViewById(R.id.btnConfirm).setOnClickListener(v -> showConfirmationDialog());

        findViewById(R.id.btnSingle).setOnClickListener(v -> showSingleChoiceDialog());

        findViewById(R.id.btnMulti).setOnClickListener(v -> showMultiChoiceDialog());

        findViewById(R.id.btnInput).setOnClickListener(v -> showInputDialog());

        findViewById(R.id.btnCustom).setOnClickListener(v -> showCustomDialog());

        findViewById(R.id.btnDate).setOnClickListener(v -> showDatePicker());

        findViewById(R.id.btnTime).setOnClickListener(v -> showTimePicker());

        findViewById(R.id.btnProgress).setOnClickListener(v -> showProgressDialog());
    }

    private void showBasicDialog() {

        new MaterialAlertDialogBuilder(this)
                .setIcon(android.R.drawable.ic_dialog_info)
                .setTitle("Information")
                .setMessage("This is a Material Design dialog.")
                .setPositiveButton("OK", (dialog, which) -> {
                    showToast("OK clicked");
                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    dialog.dismiss();
                })
                .setNeutralButton("More", (dialog, which) -> {
                    showToast("More clicked");
                })
                .setCancelable(true)
                .show();
    }

    private void showConfirmationDialog() {

        new MaterialAlertDialogBuilder(this)
                .setTitle("Delete item?")
                .setMessage("Are you sure you want to delete this item?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Delete", (dialog, which) -> {
                    showToast("Item deleted");
                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    dialog.dismiss();
                })
                .setCancelable(false)
                .show();
    }

    private void showSingleChoiceDialog() {

        final int[] selected = {1};

        new MaterialAlertDialogBuilder(this)
                .setTitle("Select a language")
                .setSingleChoiceItems(languages, selected[0], (dialog, which) -> {
                    selected[0] = which;
                })
                .setPositiveButton("Select", (dialog, which) -> {
                    showToast("Selected: " + languages[selected[0]]);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showMultiChoiceDialog() {

        new MaterialAlertDialogBuilder(this)
                .setTitle("Select languages")
                .setMultiChoiceItems(languages, selectedLanguages, (dialog, which, checked) -> {
                    selectedLanguages[which] = checked;
                })
                .setPositiveButton("Done", (dialog, which) -> {

                    StringBuilder result = new StringBuilder();

                    for (int i = 0; i < languages.length; i++) {
                        if (selectedLanguages[i]) {
                            result.append(languages[i]).append(" ");
                        }
                    }

                    showToast(result.length() == 0 ? "Nothing selected" : result.toString());
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showInputDialog() {

        TextInputLayout inputLayout = new TextInputLayout(this);
        inputLayout.setHint("Your name");
        inputLayout.setBoxBackgroundMode(TextInputLayout.BOX_BACKGROUND_OUTLINE);

        TextInputEditText editText = new TextInputEditText(inputLayout.getContext());
        editText.setSingleLine(true);

        inputLayout.addView(editText);

        int padding = dp(24);

        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(padding, dp(8), padding, 0);
        container.addView(inputLayout);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Enter your name")
                .setView(container)
                .setPositiveButton("Submit", (dialog, which) -> {

                    String name = editText.getText() == null
                            ? ""
                            : editText.getText().toString().trim();

                    if (name.isEmpty()) {
                        showToast("Name is required");
                    } else {
                        showToast("Hello " + name);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showCustomDialog() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(dp(24), dp(24), dp(24), dp(24));

        TextView title = new TextView(this);
        title.setText("Custom Dialog");
        title.setTextSize(22);
        title.setTypeface(null, Typeface.BOLD);

        TextView message = new TextView(this);
        message.setText("This dialog contains custom UI components.");
        message.setTextSize(15);
        message.setPadding(0, dp(12), 0, dp(16));

        MaterialButton button = new MaterialButton(this);
        button.setText("Custom Action");

        layout.addView(title);
        layout.addView(message);
        layout.addView(button);

        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setView(layout)
                .setNegativeButton("Close", null)
                .create();

        button.setOnClickListener(v -> {
            showToast("Custom button clicked");
            dialog.dismiss();
        });

        dialog.show();

    }

    private void showDatePicker() {

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog picker = new DatePickerDialog(
                this,
                (view, year, month, day) -> {
                    showToast(day + "/" + (month + 1) + "/" + year);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        picker.setTitle("Select a date");
        picker.getDatePicker().setMaxDate(System.currentTimeMillis());

        picker.show();
    }

    private void showTimePicker() {

        Calendar calendar = Calendar.getInstance();

        TimePickerDialog picker = new TimePickerDialog(
                this,
                (view, hour, minute) -> {
                    showToast(String.format("%02d:%02d", hour, minute));
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false
        );

        picker.setTitle("Select time");
        picker.show();
    }

    private void showProgressDialog() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setGravity(Gravity.CENTER_VERTICAL);
        layout.setPadding(dp(24), dp(20), dp(24), dp(20));

        ProgressBar progressBar = new ProgressBar(this);

        TextView message = new TextView(this);
        message.setText("Please wait...");
        message.setTextSize(16);
        message.setPadding(dp(20), 0, 0, 0);

        layout.addView(progressBar);
        layout.addView(message);

        new MaterialAlertDialogBuilder(this)
                .setTitle("Processing")
                .setView(layout)
                .setNegativeButton("Cancel", null)
                .setCancelable(false)
                .show();
    }

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}