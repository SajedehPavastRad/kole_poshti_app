package ir.shariaty.koleposhti.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import ir.shariaty.koleposhti.R;

public class ChecklistFragment extends Fragment {

    private EditText etNewItem;
    private Button btnAddItem;
    private Spinner spinnerCategory;

    private LinearLayout category1Items, category2Items, category3Items, category4Items;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_checklist, container, false);

        etNewItem = view.findViewById(R.id.etNewItem);
        btnAddItem = view.findViewById(R.id.btnAddItem);
        spinnerCategory = view.findViewById(R.id.spinnerCategory);

        category1Items = view.findViewById(R.id.category1Items);
        category2Items = view.findViewById(R.id.category2Items);
        category3Items = view.findViewById(R.id.category3Items);
        category4Items = view.findViewById(R.id.category4Items);

        String[] categories = {"وسایل سفر", "خرید", "کارهای شخصی", "مدارک"};
        spinnerCategory.setAdapter(new android.widget.ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, categories));

        btnAddItem.setOnClickListener(v -> {
            String itemText = etNewItem.getText().toString().trim();
            if (!itemText.isEmpty()) {
                int selectedCategory = spinnerCategory.getSelectedItemPosition();
                addItemToCategory(itemText, selectedCategory);
                etNewItem.setText("");
            }
        });

        return view;
    }

    private void addItemToCategory(String itemText, int categoryIndex) {
        LinearLayout itemLayout = new LinearLayout(requireContext());
        itemLayout.setOrientation(LinearLayout.HORIZONTAL);
        itemLayout.setPadding(8, 8, 8, 8);
        itemLayout.setGravity(Gravity.CENTER_VERTICAL);

        CheckBox checkBox = new CheckBox(requireContext());
        checkBox.setText(itemText);
        checkBox.setLayoutParams(new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        itemLayout.addView(checkBox);


        switch (categoryIndex) {
            case 0: category1Items.addView(itemLayout); break;
            case 1: category2Items.addView(itemLayout); break;
            case 2: category3Items.addView(itemLayout); break;
            case 3: category4Items.addView(itemLayout); break;
        }
    }
}
