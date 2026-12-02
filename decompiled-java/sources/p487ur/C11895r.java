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

/* JADX INFO: renamed from: ur.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C11895r implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43614a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final MaterialCheckBox f43615b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final TextView f43616c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final ConstraintLayout f43617d;

    public C11895r(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCheckBox materialCheckBox, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2) {
        this.f43614a = constraintLayout;
        this.f43615b = materialCheckBox;
        this.f43616c = textView;
        this.f43617d = constraintLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11895r m46038a(@NonNull View view) {
        int i10 = C9770f.f36790o;
        MaterialCheckBox materialCheckBox = (MaterialCheckBox) C10881b.m43000a(view, i10);
        if (materialCheckBox != null) {
            i10 = C9770f.f36759X;
            TextView textView = (TextView) C10881b.m43000a(view, i10);
            if (textView != null) {
                i10 = C9770f.f36761Z;
                ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
                if (constraintLayout != null) {
                    return new C11895r((ConstraintLayout) view, materialCheckBox, textView, constraintLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11895r m46039c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36833s, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46038a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43614a;
    }
}
