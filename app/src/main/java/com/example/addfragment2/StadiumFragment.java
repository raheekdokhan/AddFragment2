package com.example.addfragment2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.google.firebase.firestore.FirebaseFirestore;

public class StadiumFragment extends Fragment {

    private EditText editTextTeamName, editTextStadiumName, editTextStadiumLocation, editTextStadiumCapacity;
    private Button buttonSubmit;
    private FirebaseFirestore db;

    public StadiumFragment() {
        // Required empty public constructor
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // ربط الواجهة بالـ XML
        View view = inflater.inflate(R.layout.fragment_stadium, container, false);

        // تعريف العناصر
        editTextTeamName = view.findViewById(R.id.editTextTeamName);
        editTextStadiumName = view.findViewById(R.id.editTextStadiumName);
        editTextStadiumLocation = view.findViewById(R.id.editTextStadiumLocation);
        editTextStadiumCapacity = view.findViewById(R.id.editTextStadiumCapacity);
        buttonSubmit = view.findViewById(R.id.buttonSubmit);

        // تهيئة Firestore
        db = FirebaseFirestore.getInstance();

        // عند الضغط على الزر
        buttonSubmit.setOnClickListener(v -> {
            String teamName = editTextTeamName.getText().toString().trim();
            String stadiumName = editTextStadiumName.getText().toString().trim();
            String stadiumLocation = editTextStadiumLocation.getText().toString().trim();
            String capacityStr = editTextStadiumCapacity.getText().toString().trim();

            // التحقق من أن كل الحقول ممتلئة
            if (teamName.isEmpty() || stadiumName.isEmpty() || stadiumLocation.isEmpty() || capacityStr.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int stadiumCapacity;
            try {
                stadiumCapacity = Integer.parseInt(capacityStr);
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Capacity must be a number", Toast.LENGTH_SHORT).show();
                return;
            }

            // إنشاء الكائن Stadium
            Stadium stadium = new Stadium(teamName, stadiumName, stadiumLocation, stadiumCapacity);

            // رفع البيانات إلى Firestore
            db.collection("stadiums")
                    .add(stadium)
                    .addOnSuccessListener(documentReference ->
                            Toast.makeText(getContext(), "Stadium added successfully!", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });

        return view;
    }
}
