package com.example.lucrareindivisuala;

import android.app.Dialog;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class StudentDetailFragment extends DialogFragment {

    private static final String ARG_STUDENT = "student_obj";
    private static final String ARG_ROLE = "user_role";

    public static StudentDetailFragment newInstance(Student s, String role) {
        StudentDetailFragment fragment = new StudentDetailFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_STUDENT, s);
        args.putString(ARG_ROLE, role);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.dialog_student_info, container, false);

        if (getArguments() == null) {
            dismiss();
            return v;
        }

        Student s;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            s = getArguments().getSerializable(ARG_STUDENT, Student.class);
        } else {
            s = (Student) getArguments().getSerializable(ARG_STUDENT);
        }

        String role = getArguments().getString(ARG_ROLE);

        ImageView img = v.findViewById(R.id.imgDialog);
        TextView tvName = v.findViewById(R.id.tvDialogName);
        TextView tvDetails = v.findViewById(R.id.tvDialogDetails);
        Button btnOk = v.findViewById(R.id.btnCloseDialog);
        Button btnEdit = v.findViewById(R.id.btnEditStudent);

        if (s != null) {
            tvName.setText(s.getName());

            String status = s.isActive() ? "Prezent (Activ)" : "Absent (Inactiv)";
            String bursa = s.isScholar() ? "Are reducere la taxă" : "Taxă întreagă";

            String info = "Grupa: " + s.getFaculty() + "\n" +
                    "Vârstă: " + s.getCourse() + " ani\n" +
                    "Născut la: " + s.getBirthDate() + "\n" +
                    "Ora sosire: " + s.getCourseTime() + "\n" +
                    "Status: " + status + "\n" +
                    bursa;

            tvDetails.setText(info);

            if (s.getImagePath() != null && !s.getImagePath().isEmpty()) {
                try {
                    img.setImageURI(Uri.parse(s.getImagePath()));
                } catch (Exception e) {
                    img.setImageResource(android.R.drawable.ic_menu_gallery);
                }
            } else {
                img.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        }

        if (btnEdit != null) {
            btnEdit.setVisibility("Administrator".equalsIgnoreCase(role) ? View.VISIBLE : View.GONE);
            btnEdit.setOnClickListener(view -> {
                dismiss();
            });
        }

        if (btnOk != null) {
            btnOk.setOnClickListener(view -> dismiss());
        }

        return v;
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            int width = (int)(getResources().getDisplayMetrics().widthPixels * 0.90);
            dialog.getWindow().setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT);

            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
    }
}