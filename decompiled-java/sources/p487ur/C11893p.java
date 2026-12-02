package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C11893p implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final TextInputLayout f43601a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextInputEditText f43602b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextInputLayout f43603c;

    public C11893p(@NonNull TextInputLayout textInputLayout, @NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout2) {
        this.f43601a = textInputLayout;
        this.f43602b = textInputEditText;
        this.f43603c = textInputLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11893p m46030a(@NonNull View view) {
        int i10 = C9770f.f36723B;
        TextInputEditText textInputEditText = (TextInputEditText) C10881b.m43000a(view, i10);
        if (textInputEditText == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        TextInputLayout textInputLayout = (TextInputLayout) view;
        return new C11893p(textInputLayout, textInputEditText, textInputLayout);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11893p m46031c(@NonNull LayoutInflater layoutInflater) {
        return m46032d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11893p m46032d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36830p, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46030a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextInputLayout getRoot() {
        return this.f43601a;
    }
}
