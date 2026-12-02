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

/* JADX INFO: renamed from: ur.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C11892o implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final TextInputLayout f43598a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextInputEditText f43599b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextInputLayout f43600c;

    public C11892o(@NonNull TextInputLayout textInputLayout, @NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout2) {
        this.f43598a = textInputLayout;
        this.f43599b = textInputEditText;
        this.f43600c = textInputLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11892o m46026a(@NonNull View view) {
        int i10 = C9770f.f36723B;
        TextInputEditText textInputEditText = (TextInputEditText) C10881b.m43000a(view, i10);
        if (textInputEditText == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        TextInputLayout textInputLayout = (TextInputLayout) view;
        return new C11892o(textInputLayout, textInputEditText, textInputLayout);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11892o m46027c(@NonNull LayoutInflater layoutInflater) {
        return m46028d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11892o m46028d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36831q, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46026a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextInputLayout getRoot() {
        return this.f43598a;
    }
}
