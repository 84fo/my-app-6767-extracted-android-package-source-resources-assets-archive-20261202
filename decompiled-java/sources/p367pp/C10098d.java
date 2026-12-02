package p367pp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import np.C8943h0;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: pp.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C10098d implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f37921a;

    public C10098d(@NonNull FrameLayout frameLayout) {
        this.f37921a = frameLayout;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C10098d m40284a(@NonNull View view) {
        if (view != null) {
            return new C10098d((FrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C10098d m40285c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8943h0.f34118d, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m40284a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f37921a;
    }
}
