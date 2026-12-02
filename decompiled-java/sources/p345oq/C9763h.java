package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import mq.C8351y;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C9763h implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f36699a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f36700b;

    public C9763h(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2) {
        this.f36699a = frameLayout;
        this.f36700b = frameLayout2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9763h m39114a(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new C9763h(frameLayout, frameLayout);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C9763h m39115c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8351y.f31441h, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39114a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f36699a;
    }
}
