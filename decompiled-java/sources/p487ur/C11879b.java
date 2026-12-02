package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.radiobutton.MaterialRadioButton;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C11879b implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43528a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final MaterialRadioButton f43529b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f43530c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f43531d;

    public C11879b(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialRadioButton materialRadioButton, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f43528a = constraintLayout;
        this.f43529b = materialRadioButton;
        this.f43530c = textView;
        this.f43531d = textView2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11879b m45975a(@NonNull View view) {
        int i10 = C9770f.f36801t0;
        MaterialRadioButton materialRadioButton = (MaterialRadioButton) C10881b.m43000a(view, i10);
        if (materialRadioButton != null) {
            i10 = C9770f.f36805v0;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C9770f.f36807w0;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    return new C11879b((ConstraintLayout) view, materialRadioButton, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11879b m45976c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36816b, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m45975a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43528a;
    }
}
