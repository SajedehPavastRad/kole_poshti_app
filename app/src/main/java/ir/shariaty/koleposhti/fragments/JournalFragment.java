package ir.shariaty.koleposhti.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import ir.shariaty.koleposhti.NoteActivity;
import ir.shariaty.koleposhti.NoteAdapter;
import ir.shariaty.koleposhti.R;
import ir.shariaty.koleposhti.model.Note;

public class JournalFragment extends Fragment {

    private RecyclerView recyclerView;
    private NoteAdapter adapter;
    private List<Note> notes;
    private FloatingActionButton fabAddNote;
    private static final int REQUEST_CODE_ADD = 1;
    private static final int REQUEST_CODE_EDIT = 2;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_journal, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewNotes);
        fabAddNote = view.findViewById(R.id.fabAddNote);

        notes = new ArrayList<>();
        adapter = new NoteAdapter(requireContext(), notes, new NoteAdapter.OnNoteInteractionListener() {
            @Override
            public void onEdit(Note note, int position) {
                Intent intent = new Intent(requireContext(), NoteActivity.class);
                intent.putExtra("noteText", note.getText());
                intent.putExtra("position", position);
                startActivityForResult(intent, REQUEST_CODE_EDIT);
            }

            @Override
            public void onDelete(int position) {
                notes.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(requireContext(), "یادداشت حذف شد", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        fabAddNote.setOnClickListener(v ->
                startActivityForResult(new Intent(requireContext(), NoteActivity.class), REQUEST_CODE_ADD)
        );

        return view;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != Activity.RESULT_OK || data == null) return;

        String noteText = data.getStringExtra("noteText");
        String noteDate = data.getStringExtra("noteDate");
        int position = data.getIntExtra("position", -1);

        if (requestCode == REQUEST_CODE_ADD) {
            notes.add(new Note(noteText, noteDate));
            adapter.notifyItemInserted(notes.size() - 1);
        } else if (requestCode == REQUEST_CODE_EDIT && position != -1) {
            notes.set(position, new Note(noteText, noteDate));
            adapter.notifyItemChanged(position);
        }
    }
}
