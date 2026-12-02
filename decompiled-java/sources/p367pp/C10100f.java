package p367pp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import np.C8943h0;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: pp.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C10100f implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CoordinatorLayout f37924a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final CoordinatorLayout f37925b;

    public C10100f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull CoordinatorLayout coordinatorLayout2) {
        this.f37924a = coordinatorLayout;
        this.f37925b = coordinatorLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10100f m40291a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
        return new C10100f(coordinatorLayout, coordinatorLayout);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C10100f m40292c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8943h0.f34120f, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m40291a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.f37924a;
    }
}
