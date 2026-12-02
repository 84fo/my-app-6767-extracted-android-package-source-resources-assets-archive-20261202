package p345oq;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import mq.C8351y;
import p438s5.InterfaceC10880a;

/* JADX INFO: renamed from: oq.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C9759d implements InterfaceC10880a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ConstraintLayout f36672a;

    public C9759d(@NonNull ConstraintLayout constraintLayout) {
        this.f36672a = constraintLayout;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C9759d m39102a(@NonNull View view) {
        if (view != null) {
            return new C9759d((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C9759d m39103c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(C8351y.f31437d, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return m39102a(viewInflate);
    }

    @Override // p438s5.InterfaceC10880a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f36672a;
    }
}
