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

/* JADX INFO: renamed from: ur.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C11883f implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43561a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final TextView f43562b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextInputLayout f43563c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextInputEditText f43564d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f43565e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final TextInputLayout f43566f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final AutoCompleteTextView f43567g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TextInputLayout f43568h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextInputEditText f43569i;

    public C11883f(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextInputLayout textInputLayout, @NonNull TextInputEditText textInputEditText, @NonNull TextView textView2, @NonNull TextInputLayout textInputLayout2, @NonNull AutoCompleteTextView autoCompleteTextView, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputEditText textInputEditText2) {
        this.f43561a = constraintLayout;
        this.f43562b = textView;
        this.f43563c = textInputLayout;
        this.f43564d = textInputEditText;
        this.f43565e = textView2;
        this.f43566f = textInputLayout2;
        this.f43567g = autoCompleteTextView;
        this.f43568h = textInputLayout3;
        this.f43569i = textInputEditText2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11883f m45990a(@NonNull View view) {
        int i10 = C9770f.f36808x;
        TextView textView = (TextView) C10881b.m43000a(view, i10);
        if (textView != null) {
            i10 = C9770f.f36810y;
            TextInputLayout textInputLayout = (TextInputLayout) C10881b.m43000a(view, i10);
            if (textInputLayout != null) {
                i10 = C9770f.f36812z;
                TextInputEditText textInputEditText = (TextInputEditText) C10881b.m43000a(view, i10);
                if (textInputEditText != null) {
                    i10 = C9770f.f36735H;
                    TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                    if (textView2 != null) {
                        i10 = C9770f.f36767c0;
                        TextInputLayout textInputLayout2 = (TextInputLayout) C10881b.m43000a(view, i10);
                        if (textInputLayout2 != null) {
                            i10 = C9770f.f36769d0;
                            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) C10881b.m43000a(view, i10);
                            if (autoCompleteTextView != null) {
                                i10 = C9770f.f36748N0;
                                TextInputLayout textInputLayout3 = (TextInputLayout) C10881b.m43000a(view, i10);
                                if (textInputLayout3 != null) {
                                    i10 = C9770f.f36750O0;
                                    TextInputEditText textInputEditText2 = (TextInputEditText) C10881b.m43000a(view, i10);
                                    if (textInputEditText2 != null) {
                                        return new C11883f((ConstraintLayout) view, textView, textInputLayout, textInputEditText, textView2, textInputLayout2, autoCompleteTextView, textInputLayout3, textInputEditText2);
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
    public static C11883f m45991c(@NonNull LayoutInflater layoutInflater) {
        return m45992d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11883f m45992d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36820f, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m45990a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43561a;
    }
}
