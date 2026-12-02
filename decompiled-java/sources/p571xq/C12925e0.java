package p571xq;

import fr.C5421c;
import fr.InterfaceC5419a;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: xq.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C12925e0 implements InterfaceC12697d<InterfaceC5419a> {

    /* JADX INFO: renamed from: a */
    public final C12921c0 f47465a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C5421c> f47466b;

    public C12925e0(C12921c0 c12921c0, InterfaceC12702i<C5421c> interfaceC12702i) {
        this.f47465a = c12921c0;
        this.f47466b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C12925e0 m49484a(C12921c0 c12921c0, InterfaceC12702i<C5421c> interfaceC12702i) {
        return new C12925e0(c12921c0, interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5419a m49485c(C12921c0 c12921c0, C5421c c5421c) {
        return (InterfaceC5419a) C12701h.m48415e(c12921c0.m49453b(c5421c));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC5419a get() {
        return m49485c(this.f47465a, this.f47466b.get());
    }
}
