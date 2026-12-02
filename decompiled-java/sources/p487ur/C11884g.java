package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import p346or.C9770f;
import p346or.C9771g;
import p438s5.C10881b;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C11884g implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LinearLayout f43570a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final LinearLayout f43571b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ConstraintLayout f43572c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final View f43573d;

    public C11884g(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ConstraintLayout constraintLayout, @NonNull View view) {
        this.f43570a = linearLayout;
        this.f43571b = linearLayout2;
        this.f43572c = constraintLayout;
        this.f43573d = view;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11884g m45994a(@NonNull View view) {
        View viewM43000a;
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = C9770f.f36743L;
        ConstraintLayout constraintLayout = (ConstraintLayout) C10881b.m43000a(view, i10);
        if (constraintLayout == null || (viewM43000a = C10881b.m43000a(view, (i10 = C9770f.f36747N))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        return new C11884g(linearLayout, linearLayout, constraintLayout, viewM43000a);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11884g m45995c(@NonNull LayoutInflater layoutInflater) {
        return m45996d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11884g m45996d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36822h, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m45994a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f43570a;
    }
}
