package p191i7;

import java.util.ArrayList;
import java.util.List;
import p212j7.AbstractC6735a;
import p212j7.C6738d;
import p327o7.C9120t;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: i7.u */
/* JADX INFO: loaded from: classes3.dex */
public class C6448u implements InterfaceC6430c, AbstractC6735a.b {

    /* JADX INFO: renamed from: a */
    public final String f25020a;

    /* JADX INFO: renamed from: b */
    public final boolean f25021b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC6735a.b> f25022c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final C9120t.a f25023d;

    /* JADX INFO: renamed from: e */
    public final AbstractC6735a<?, Float> f25024e;

    /* JADX INFO: renamed from: f */
    public final AbstractC6735a<?, Float> f25025f;

    /* JADX INFO: renamed from: g */
    public final AbstractC6735a<?, Float> f25026g;

    public C6448u(AbstractC9967b abstractC9967b, C9120t c9120t) {
        this.f25020a = c9120t.m37385c();
        this.f25021b = c9120t.m37389g();
        this.f25023d = c9120t.m37388f();
        C6738d c6738dMo35562a = c9120t.m37387e().mo35562a();
        this.f25024e = c6738dMo35562a;
        C6738d c6738dMo35562a2 = c9120t.m37384b().mo35562a();
        this.f25025f = c6738dMo35562a2;
        C6738d c6738dMo35562a3 = c9120t.m37386d().mo35562a();
        this.f25026g = c6738dMo35562a3;
        abstractC9967b.m39809j(c6738dMo35562a);
        abstractC9967b.m39809j(c6738dMo35562a2);
        abstractC9967b.m39809j(c6738dMo35562a3);
        c6738dMo35562a.m28603a(this);
        c6738dMo35562a2.m28603a(this);
        c6738dMo35562a3.m28603a(this);
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        for (int i10 = 0; i10 < this.f25022c.size(); i10++) {
            this.f25022c.get(i10).mo27546a();
        }
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
    }

    /* JADX INFO: renamed from: c */
    public void m27588c(AbstractC6735a.b bVar) {
        this.f25022c.add(bVar);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC6735a<?, Float> m27589e() {
        return this.f25025f;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC6735a<?, Float> m27590h() {
        return this.f25026g;
    }

    /* JADX INFO: renamed from: j */
    public AbstractC6735a<?, Float> m27591j() {
        return this.f25024e;
    }

    /* JADX INFO: renamed from: k */
    public C9120t.a m27592k() {
        return this.f25023d;
    }

    /* JADX INFO: renamed from: l */
    public boolean m27593l() {
        return this.f25021b;
    }
}
