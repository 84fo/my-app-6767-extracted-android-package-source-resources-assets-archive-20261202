package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import p438s5.InterfaceC10880a;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C0884h implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f4141a;

    public C0884h(@NonNull ConstraintLayout constraintLayout) {
        this.f4141a = constraintLayout;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0884h m5339a(@NonNull View view) {
        if (view != null) {
            return new C0884h((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0884h m5340c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44892h, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5339a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f4141a;
    }
}
