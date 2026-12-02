package p427rp;

import androidx.p637lifecycle.C0703l0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: rp.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C10793g implements InterfaceC12697d<C0703l0> {

    /* JADX INFO: renamed from: a */
    public final C10789c f39910a;

    public C10793g(C10789c c10789c) {
        this.f39910a = c10789c;
    }

    /* JADX INFO: renamed from: a */
    public static C10793g m42448a(C10789c c10789c) {
        return new C10793g(c10789c);
    }

    /* JADX INFO: renamed from: c */
    public static C0703l0 m42449c(C10789c c10789c) {
        return (C0703l0) C12701h.m48415e(c10789c.getSavedStateHandle());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0703l0 get() {
        return m42449c(this.f39910a);
    }
}
