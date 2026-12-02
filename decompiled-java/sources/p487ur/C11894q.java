package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C11894q implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43604a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final ConstraintLayout f43605b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextInputLayout f43606c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final AutoCompleteTextView f43607d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f43608e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final TextInputLayout f43609f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final AutoCompleteTextView f43610g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TextView f43611h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextInputLayout f43612i;

    /* JADX INFO: renamed from: j */
    @NonNull
    public final TextInputEditText f43613j;

    public C11894q(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextInputLayout textInputLayout, @NonNull AutoCompleteTextView autoCompleteTextView, @NonNull TextView textView, @NonNull TextInputLayout textInputLayout2, @NonNull AutoCompleteTextView autoCompleteTextView2, @NonNull TextView textView2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputEditText textInputEditText) {
        this.f43604a = constraintLayout;
        this.f43605b = constraintLayout2;
        this.f43606c = textInputLayout;
        this.f43607d = autoCompleteTextView;
        this.f43608e = textView;
        this.f43609f = textInputLayout2;
        this.f43610g = autoCompleteTextView2;
        this.f43611h = textView2;
        this.f43612i = textInputLayout3;
        this.f43613j = textInputEditText;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11894q m46034a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = C9770f.f36751P;
        TextInputLayout textInputLayout = (TextInputLayout) C10881b.m43000a(view, i10);
        if (textInputLayout != null) {
            i10 = C9770f.f36752Q;
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) C10881b.m43000a(view, i10);
            if (autoCompleteTextView != null) {
                i10 = C9770f.f36753R;
                TextView textView = (TextView) C10881b.m43000a(view, i10);
                if (textView != null) {
                    i10 = C9770f.f36754S;
                    TextInputLayout textInputLayout2 = (TextInputLayout) C10881b.m43000a(view, i10);
                    if (textInputLayout2 != null) {
                        i10 = C9770f.f36755T;
                        AutoCompleteTextView autoCompleteTextView2 = (AutoCompleteTextView) C10881b.m43000a(view, i10);
                        if (autoCompleteTextView2 != null) {
                            i10 = C9770f.f36756U;
                            TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                            if (textView2 != null) {
                                i10 = C9770f.f36757V;
                                TextInputLayout textInputLayout3 = (TextInputLayout) C10881b.m43000a(view, i10);
                                if (textInputLayout3 != null) {
                                    i10 = C9770f.f36758W;
                                    TextInputEditText textInputEditText = (TextInputEditText) C10881b.m43000a(view, i10);
                                    if (textInputEditText != null) {
                                        return new C11894q(constraintLayout, constraintLayout, textInputLayout, autoCompleteTextView, textView, textInputLayout2, autoCompleteTextView2, textView2, textInputLayout3, textInputEditText);
                                    }
                                }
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
    public static C11894q m46035c(@NonNull LayoutInflater layoutInflater) {
        return m46036d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11894q m46036d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36832r, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46034a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43604a;
    }
}
