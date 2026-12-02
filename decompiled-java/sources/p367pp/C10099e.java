package p367pp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import np.C8943h0;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: pp.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C10099e implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f37922a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f37923b;

    public C10099e(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f37922a = frameLayout;
        this.f37923b = frameLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10099e m40287a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C10099e(frameLayout, frameLayout);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C10099e m40288c(@NonNull LayoutInflater layoutInflater) {
        return m40289d(layoutInflater, null, false);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C10099e m40289d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8943h0.f34119e, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m40287a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f37922a;
    }
}
