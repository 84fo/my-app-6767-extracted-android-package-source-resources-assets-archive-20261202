package p018ap;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import p438s5.InterfaceC10880a;
import p509vo.C12217o3;

/* JADX INFO: renamed from: ap.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C0881e implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f4121a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f4122b;

    public C0881e(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f4121a = frameLayout;
        this.f4122b = frameLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C0881e m5330a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C0881e(frameLayout, frameLayout);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0881e m5331c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C12217o3.f44889e, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m5330a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f4121a;
    }
}
