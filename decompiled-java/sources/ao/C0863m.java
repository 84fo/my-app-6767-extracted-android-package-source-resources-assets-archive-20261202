package ao;

import co.C1683f;
import fo.C5275i;
import fo.C5276j;
import fo.InterfaceC5268b;
import jo.C6902d;
import p111eo.AbstractC4355a;
import p111eo.C4368j;
import p156go.C5973h;
import p156go.C5974i;
import p178ho.AbstractC6253a;
import p178ho.AbstractC6254b;
import p178ho.AbstractC6258f;
import p178ho.C6255c;
import p178ho.InterfaceC6259g;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.m */
/* JADX INFO: loaded from: classes3.dex */
public class C0863m extends AbstractC6253a {

    /* JADX INFO: renamed from: a */
    public final C4368j f3986a;

    /* JADX INFO: renamed from: b */
    public final C5276j f3987b;

    /* JADX INFO: renamed from: ao.m$a */
    public static class a extends AbstractC6254b {
        @Override // p178ho.InterfaceC6257e
        /* JADX INFO: renamed from: a */
        public AbstractC6258f mo5163a(InterfaceC6260h interfaceC6260h, InterfaceC6259g interfaceC6259g) {
            C0863m c0863mM5234m;
            if (interfaceC6260h.mo5201d() >= C1683f.f7270a) {
                return AbstractC6258f.m27111c();
            }
            C5275i c5275iMo5199b = interfaceC6260h.mo5199b();
            int iMo5202e = interfaceC6260h.mo5202e();
            if (c5275iMo5199b.m24412a().charAt(iMo5202e) == '#' && (c0863mM5234m = C0863m.m5234m(c5275iMo5199b.m24414d(iMo5202e, c5275iMo5199b.m24412a().length()))) != null) {
                return AbstractC6258f.m27112d(c0863mM5234m).mo5170b(c5275iMo5199b.m24412a().length());
            }
            int iM5235n = C0863m.m5235n(c5275iMo5199b.m24412a(), iMo5202e);
            if (iM5235n > 0) {
                C5276j c5276jMo5222b = interfaceC6259g.mo5222b();
                if (!c5276jMo5222b.m24422f()) {
                    return AbstractC6258f.m27112d(new C0863m(iM5235n, c5276jMo5222b)).mo5170b(c5275iMo5199b.m24412a().length()).mo5171e(c5276jMo5222b.m24420d().size());
                }
            }
            return AbstractC6258f.m27111c();
        }
    }

    public C0863m(int i10, C5276j c5276j) {
        C4368j c4368j = new C4368j();
        this.f3986a = c4368j;
        c4368j.m21332q(i10);
        this.f3987b = c5276j;
    }

    /* JADX INFO: renamed from: m */
    public static C0863m m5234m(C5275i c5275i) {
        C5974i c5974iM26255k = C5974i.m26255k(C5276j.m24416g(c5275i));
        int iM26262g = c5974iM26255k.m26262g('#');
        if (iM26262g == 0 || iM26262g > 6) {
            return null;
        }
        if (!c5974iM26255k.m26260e()) {
            return new C0863m(iM26262g, C5276j.m24415b());
        }
        char cM26266l = c5974iM26255k.m26266l();
        if (cM26266l != ' ' && cM26266l != '\t') {
            return null;
        }
        c5974iM26255k.m26272r();
        C5973h c5973hM26269o = c5974iM26255k.m26269o();
        C5973h c5973hM26269o2 = c5973hM26269o;
        loop0: while (true) {
            boolean z10 = true;
            while (true) {
                if (!c5974iM26255k.m26260e()) {
                    break loop0;
                }
                char cM26266l2 = c5974iM26255k.m26266l();
                if (cM26266l2 == '\t' || cM26266l2 == ' ') {
                    c5974iM26255k.m26263h();
                    break;
                }
                if (cM26266l2 != '#') {
                    c5974iM26255k.m26263h();
                    c5973hM26269o2 = c5974iM26255k.m26269o();
                } else if (z10) {
                    c5974iM26255k.m26262g('#');
                    int iM26272r = c5974iM26255k.m26272r();
                    if (c5974iM26255k.m26260e()) {
                        c5973hM26269o2 = c5974iM26255k.m26269o();
                    }
                    if (iM26272r > 0) {
                        break;
                    }
                } else {
                    c5974iM26255k.m26263h();
                    c5973hM26269o2 = c5974iM26255k.m26269o();
                }
                z10 = false;
            }
        }
        C5276j c5276jM26259d = c5974iM26255k.m26259d(c5973hM26269o, c5973hM26269o2);
        return c5276jM26259d.m24419c().isEmpty() ? new C0863m(iM26262g, C5276j.m24415b()) : new C0863m(iM26262g, c5276jM26259d);
    }

    /* JADX INFO: renamed from: n */
    public static int m5235n(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt != '-') {
            return (cCharAt == '=' && m5236o(charSequence, i10 + 1, '=')) ? 1 : 0;
        }
        return m5236o(charSequence, i10 + 1, '-') ? 2 : 0;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m5236o(CharSequence charSequence, int i10, char c10) {
        return C6902d.m29012k(charSequence, C6902d.m29010i(c10, charSequence, i10, charSequence.length()), charSequence.length()) >= charSequence.length();
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        return C6255c.m27110d();
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: f */
    public AbstractC4355a mo5162f() {
        return this.f3986a;
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: j */
    public void mo5237j(InterfaceC5268b interfaceC5268b) {
        interfaceC5268b.mo5270b(this.f3987b, this.f3986a);
    }
}
