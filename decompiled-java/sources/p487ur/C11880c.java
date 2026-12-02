package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C11880c implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43532a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextInputLayout f43533b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextInputEditText f43534c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextInputLayout f43535d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextInputLayout f43536e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final TextInputEditText f43537f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final TextInputLayout f43538g;

    public C11880c(@NonNull ConstraintLayout constraintLayout, @NonNull TextInputLayout textInputLayout, @NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputEditText textInputEditText2, @NonNull TextInputLayout textInputLayout4) {
        this.f43532a = constraintLayout;
        this.f43533b = textInputLayout;
        this.f43534c = textInputEditText;
        this.f43535d = textInputLayout2;
        this.f43536e = textInputLayout3;
        this.f43537f = textInputEditText2;
        this.f43538g = textInputLayout4;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11880c m45978a(@NonNull View view) {
        int i10 = C9770f.f36739J;
        TextInputLayout textInputLayout = (TextInputLayout) C10881b.m43000a(view, i10);
        if (textInputLayout != null) {
            i10 = C9770f.f36741K;
            TextInputEditText textInputEditText = (TextInputEditText) C10881b.m43000a(view, i10);
            if (textInputEditText != null) {
                i10 = C9770f.f36745M;
                TextInputLayout textInputLayout2 = (TextInputLayout) C10881b.m43000a(view, i10);
                if (textInputLayout2 != null) {
                    i10 = C9770f.f36726C0;
                    TextInputLayout textInputLayout3 = (TextInputLayout) C10881b.m43000a(view, i10);
                    if (textInputLayout3 != null) {
                        i10 = C9770f.f36728D0;
                        TextInputEditText textInputEditText2 = (TextInputEditText) C10881b.m43000a(view, i10);
                        if (textInputEditText2 != null) {
                            i10 = C9770f.f36744L0;
                            TextInputLayout textInputLayout4 = (TextInputLayout) C10881b.m43000a(view, i10);
                            if (textInputLayout4 != null) {
                                return new C11880c((ConstraintLayout) view, textInputLayout, textInputEditText, textInputLayout2, textInputLayout3, textInputEditText2, textInputLayout4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11880c m45979c(@NonNull LayoutInflater layoutInflater) {
        return m45980d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11880c m45980d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36817c, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m45978a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43532a;
    }
}
