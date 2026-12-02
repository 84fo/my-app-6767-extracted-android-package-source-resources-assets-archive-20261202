package ao;

import fo.C5275i;
import fo.C5276j;
import fo.InterfaceC5268b;
import java.util.Iterator;
import java.util.List;
import p111eo.AbstractC4355a;
import p111eo.C4363e;
import p111eo.C4374p;
import p111eo.C4381w;
import p111eo.C4383y;
import p178ho.AbstractC6253a;
import p178ho.C6255c;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.z */
/* JADX INFO: loaded from: classes3.dex */
public class C0876z extends AbstractC6253a {

    /* JADX INFO: renamed from: a */
    public final C4381w f4052a = new C4381w();

    /* JADX INFO: renamed from: b */
    public final C0873w f4053b = new C0873w();

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        return !interfaceC6260h.mo5198a() ? C6255c.m27108b(interfaceC6260h.getIndex()) : C6255c.m27110d();
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: c */
    public void mo5229c(C5275i c5275i) {
        this.f4053b.m5299h(c5275i);
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: d */
    public void mo5312d(C4383y c4383y) {
        this.f4053b.m5292a(c4383y);
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: e */
    public boolean mo5313e() {
        return true;
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: f */
    public AbstractC4355a mo5162f() {
        return this.f4052a;
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: h */
    public void mo5230h() {
        Iterator<C4374p> it = this.f4053b.m5295d().iterator();
        while (it.hasNext()) {
            this.f4052a.m21353j(it.next());
        }
        if (this.f4053b.m5296e().m24422f()) {
            this.f4052a.m21355n();
        } else {
            this.f4052a.m21354l(this.f4053b.m5297f());
        }
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: i */
    public List<C4363e<?>> mo5314i() {
        C4363e c4363e = new C4363e(C4374p.class);
        for (C4374p c4374p : this.f4053b.m5295d()) {
            c4363e.m21319d(c4374p.m21340q(), c4374p);
        }
        return C0860j.m5191a(new Object[]{c4363e});
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: j */
    public void mo5237j(InterfaceC5268b interfaceC5268b) {
        C5276j c5276jM5296e = this.f4053b.m5296e();
        if (c5276jM5296e.m24422f()) {
            return;
        }
        interfaceC5268b.mo5270b(c5276jM5296e, this.f4052a);
    }

    /* JADX INFO: renamed from: k */
    public C5276j m5315k() {
        return this.f4053b.m5296e();
    }

    /* JADX INFO: renamed from: l */
    public List<C4383y> m5316l(int i10) {
        return this.f4053b.m5300j(i10);
    }
}
