package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.material.textfield.TextInputLayout;
import p346or.C9771g;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C11899v implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final TextInputLayout f43624a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextInputLayout f43625b;

    public C11899v(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        this.f43624a = textInputLayout;
        this.f43625b = textInputLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11899v m46053a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextInputLayout textInputLayout = (TextInputLayout) view;
        return new C11899v(textInputLayout, textInputLayout);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11899v m46054c(@NonNull LayoutInflater layoutInflater) {
        return m46055d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11899v m46055d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36837w, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46053a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextInputLayout getRoot() {
        return this.f43624a;
    }
}
