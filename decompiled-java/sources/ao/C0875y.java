package ao;

import p111eo.AbstractC4355a;
import p111eo.AbstractC4375q;
import p111eo.C4376r;
import p111eo.C4381w;
import p178ho.AbstractC6253a;
import p178ho.C6255c;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.y */
/* JADX INFO: loaded from: classes3.dex */
public class C0875y extends AbstractC6253a {

    /* JADX INFO: renamed from: a */
    public final C4376r f4049a;

    /* JADX INFO: renamed from: b */
    public int f4050b;

    /* JADX INFO: renamed from: c */
    public boolean f4051c;

    public C0875y(int i10, int i11) {
        C4376r c4376r = new C4376r();
        this.f4049a = c4376r;
        this.f4050b = i11;
        c4376r.m21346q(Integer.valueOf(i10));
        c4376r.m21345p(Integer.valueOf(i11));
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        if (!interfaceC6260h.mo5198a()) {
            return interfaceC6260h.mo5201d() >= this.f4050b ? C6255c.m27107a(interfaceC6260h.mo5200c() + this.f4050b) : C6255c.m27110d();
        }
        if (this.f4049a.m21348d() == null) {
            return C6255c.m27110d();
        }
        AbstractC4355a abstractC4355aMo5162f = interfaceC6260h.mo5203f().mo5162f();
        this.f4051c = (abstractC4355aMo5162f instanceof C4381w) || (abstractC4355aMo5162f instanceof C4376r);
        return C6255c.m27108b(interfaceC6260h.mo5202e());
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: b */
    public boolean mo5166b() {
        return true;
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: f */
    public AbstractC4355a mo5162f() {
        return this.f4049a;
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: g */
    public boolean mo5167g(AbstractC4355a abstractC4355a) {
        if (!this.f4051c) {
            return true;
        }
        AbstractC4355a abstractC4355aMo21283g = this.f4049a.mo21283g();
        if (!(abstractC4355aMo21283g instanceof AbstractC4375q)) {
            return true;
        }
        ((AbstractC4375q) abstractC4355aMo21283g).m21343q(false);
        return true;
    }
}
