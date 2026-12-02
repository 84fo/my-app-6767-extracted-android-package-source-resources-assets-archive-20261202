package p487ur;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import p346or.C9771g;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: ur.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C11885h implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f43574a;

    public C11885h(@NonNull ConstraintLayout constraintLayout) {
        this.f43574a = constraintLayout;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C11885h m45998a(@NonNull View view) {
        if (view != null) {
            return new C11885h((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C11885h m45999c(@NonNull LayoutInflater layoutInflater) {
        return m46000d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11885h m46000d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C9771g.f36823i, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m45998a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f43574a;
    }
}
