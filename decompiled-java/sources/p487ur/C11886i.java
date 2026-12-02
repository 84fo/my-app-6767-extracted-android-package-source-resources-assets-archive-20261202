package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.checkbox.MaterialCheckBox;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C11886i implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43575a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final MaterialCheckBox f43576b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f43577c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TextView f43578d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TextView f43579e;

    public C11886i(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCheckBox materialCheckBox, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f43575a = constraintLayout;
        this.f43576b = materialCheckBox;
        this.f43577c = textView;
        this.f43578d = textView2;
        this.f43579e = textView3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11886i m46002a(@NonNull View view) {
        int i10 = C9770f.f36790o;
        MaterialCheckBox materialCheckBox = (MaterialCheckBox) C10881b.m43000a(view, i10);
        if (materialCheckBox != null) {
            i10 = C9770f.f36792p;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C9770f.f36794q;
                TextView textView2 = (TextView) C10881b.m43000a(view, i10);
                if (textView2 != null) {
                    i10 = C9770f.f36802u;
                    TextView textView3 = (TextView) C10881b.m43000a(view, i10);
                    if (textView3 != null) {
                        return new C11886i((ConstraintLayout) view, materialCheckBox, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11886i m46003c(@NonNull LayoutInflater layoutInflater) {
        return m46004d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11886i m46004d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36824j, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46002a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43575a;
    }
}
