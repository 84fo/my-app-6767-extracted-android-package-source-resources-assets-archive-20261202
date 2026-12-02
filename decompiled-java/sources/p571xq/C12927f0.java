package p571xq;

import p227jr.C6913a;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: xq.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C12927f0 implements InterfaceC12697d<C6913a> {

    /* JADX INFO: renamed from: a */
    public final C12921c0 f47473a;

    public C12927f0(C12921c0 c12921c0) {
        this.f47473a = c12921c0;
    }

    /* JADX INFO: renamed from: a */
    public static C12927f0 m49493a(C12921c0 c12921c0) {
        return new C12927f0(c12921c0);
    }

    /* JADX INFO: renamed from: c */
    public static C6913a m49494c(C12921c0 c12921c0) {
        return (C6913a) C12701h.m48415e(c12921c0.m49454c());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6913a get() {
        return m49494c(this.f47473a);
    }
}
