package p241k8;

import p098e8.InterfaceC4097b;
import p290m8.InterfaceC7899a;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: k8.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7016n0 implements InterfaceC4097b<C7014m0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<InterfaceC7899a> f27660a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<InterfaceC7899a> f27661b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406a<AbstractC6997e> f27662c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13406a<C7028t0> f27663d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13406a<String> f27664e;

    public C7016n0(InterfaceC13406a<InterfaceC7899a> interfaceC13406a, InterfaceC13406a<InterfaceC7899a> interfaceC13406a2, InterfaceC13406a<AbstractC6997e> interfaceC13406a3, InterfaceC13406a<C7028t0> interfaceC13406a4, InterfaceC13406a<String> interfaceC13406a5) {
        this.f27660a = interfaceC13406a;
        this.f27661b = interfaceC13406a2;
        this.f27662c = interfaceC13406a3;
        this.f27663d = interfaceC13406a4;
        this.f27664e = interfaceC13406a5;
    }

    /* JADX INFO: renamed from: a */
    public static C7016n0 m29507a(InterfaceC13406a<InterfaceC7899a> interfaceC13406a, InterfaceC13406a<InterfaceC7899a> interfaceC13406a2, InterfaceC13406a<AbstractC6997e> interfaceC13406a3, InterfaceC13406a<C7028t0> interfaceC13406a4, InterfaceC13406a<String> interfaceC13406a5) {
        return new C7016n0(interfaceC13406a, interfaceC13406a2, interfaceC13406a3, interfaceC13406a4, interfaceC13406a5);
    }

    /* JADX INFO: renamed from: c */
    public static C7014m0 m29508c(InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2, Object obj, Object obj2, InterfaceC13406a<String> interfaceC13406a) {
        return new C7014m0(interfaceC7899a, interfaceC7899a2, (AbstractC6997e) obj, (C7028t0) obj2, interfaceC13406a);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C7014m0 get() {
        return m29508c(this.f27660a.get(), this.f27661b.get(), this.f27662c.get(), this.f27663d.get(), this.f27664e);
    }
}
