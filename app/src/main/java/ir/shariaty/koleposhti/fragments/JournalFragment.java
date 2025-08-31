package ir.shariaty.koleposhti.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import ir.shariaty.koleposhti.NoteActivity;
import ir.shariaty.koleposhti.R;

public class JournalFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_journal, container, false);

        FloatingActionButton fabAddNote = view.findViewById(R.id.fabAddNote);
        fabAddNote.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), NoteActivity.class));
        });

        return view;
    }
}
