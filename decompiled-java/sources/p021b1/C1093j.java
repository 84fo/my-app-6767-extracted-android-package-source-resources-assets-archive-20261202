package p021b1;

import java.util.Collection;
import p144g0.AbstractC5576w2;
import p297n0.InterfaceC8443a3;
import p297n0.InterfaceC8505l0;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p353p0.C9844z;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: b1.j */
/* JADX INFO: loaded from: classes.dex */
public class C1093j implements InterfaceC8525p0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8525p0 f4530a;

    /* JADX INFO: renamed from: b */
    public final C1099p f4531b;

    /* JADX INFO: renamed from: c */
    public final C1100q f4532c;

    /* JADX INFO: renamed from: d */
    public final AbstractC5576w2.c f4533d;

    public C1093j(InterfaceC8525p0 interfaceC8525p0, AbstractC5576w2.c cVar, C1090g.a aVar) {
        this.f4530a = interfaceC8525p0;
        this.f4533d = cVar;
        this.f4531b = new C1099p(interfaceC8525p0.mo6146e(), aVar);
        this.f4532c = new C1100q(interfaceC8525p0.mo6150k());
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> mo6144a() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: b */
    public InterfaceC8443a3<InterfaceC8525p0.a> mo6145b() {
        return this.f4530a.mo6145b();
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: e */
    public InterfaceC8505l0 mo6146e() {
        return this.f4531b;
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: g */
    public void mo6147g(AbstractC5576w2 abstractC5576w2) {
        C9844z.m39373b();
        this.f4533d.mo6147g(abstractC5576w2);
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: i */
    public void mo6148i(Collection<AbstractC5576w2> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: j */
    public void mo6149j(Collection<AbstractC5576w2> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: k */
    public InterfaceC8520o0 mo6150k() {
        return this.f4532c;
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: m */
    public void mo6151m(AbstractC5576w2 abstractC5576w2) {
        C9844z.m39373b();
        this.f4533d.mo6151m(abstractC5576w2);
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: n */
    public void mo6152n(AbstractC5576w2 abstractC5576w2) {
        C9844z.m39373b();
        this.f4533d.mo6152n(abstractC5576w2);
    }

    @Override // p297n0.InterfaceC8525p0
    /* JADX INFO: renamed from: q */
    public boolean mo6153q() {
        return false;
    }

    @Override // p144g0.AbstractC5576w2.c
    /* JADX INFO: renamed from: s */
    public void mo6154s(AbstractC5576w2 abstractC5576w2) {
        C9844z.m39373b();
        this.f4533d.mo6154s(abstractC5576w2);
    }

    /* JADX INFO: renamed from: t */
    public void m6155t(int i10) {
        this.f4532c.m6200B(i10);
    }
}
