package ir.shariaty.koleposhti;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvWelcome = view.findViewById(R.id.tvWelcome);
        TextView tvDate = view.findViewById(R.id.tvDate);

        // متن خوش آمدگویی
        tvWelcome.setText("سلام سارا!\nامروز چه کاری میخوای انجام بدی؟ :)");

        // تاریخ ثابت
        tvDate.setText(getJalaliDateWithWeekDay());

        return view;
    }

    private String getJalaliDateWithWeekDay() {
        return "یکشنبه، ۹ شهریور ۱۴۰۴";
    }
}
