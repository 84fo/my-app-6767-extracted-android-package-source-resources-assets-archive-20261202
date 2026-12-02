package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import p346or.C9771g;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C11897t implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43621a;

    public C11897t(@NonNull ConstraintLayout constraintLayout) {
        this.f43621a = constraintLayout;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11897t m46045a(@NonNull View view) {
        if (view != null) {
            return new C11897t((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11897t m46046c(@NonNull LayoutInflater layoutInflater) {
        return m46047d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11897t m46047d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36835u, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m46045a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43621a;
    }
}
