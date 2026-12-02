package ao;

import co.C1683f;
import jo.C6902d;
import p111eo.AbstractC4355a;
import p111eo.C4357b;
import p178ho.AbstractC6253a;
import p178ho.AbstractC6254b;
import p178ho.AbstractC6258f;
import p178ho.C6255c;
import p178ho.InterfaceC6259g;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.c */
/* JADX INFO: loaded from: classes3.dex */
public class C0853c extends AbstractC6253a {

    /* JADX INFO: renamed from: a */
    public final C4357b f3931a = new C4357b();

    /* JADX INFO: renamed from: ao.c$a */
    public static class a extends AbstractC6254b {
        @Override // p178ho.InterfaceC6257e
        /* JADX INFO: renamed from: a */
        public AbstractC6258f mo5163a(InterfaceC6260h interfaceC6260h, InterfaceC6259g interfaceC6259g) {
            int iMo5202e = interfaceC6260h.mo5202e();
            if (!C0853c.m5165m(interfaceC6260h, iMo5202e)) {
                return AbstractC6258f.m27111c();
            }
            int iMo5200c = interfaceC6260h.mo5200c() + interfaceC6260h.mo5201d();
            int i10 = iMo5200c + 1;
            if (C6902d.m29008g(interfaceC6260h.mo5199b().m24412a(), iMo5202e + 1)) {
                i10 = iMo5200c + 2;
            }
            return AbstractC6258f.m27112d(new C0853c()).mo5169a(i10);
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m5165m(InterfaceC6260h interfaceC6260h, int i10) {
        CharSequence charSequenceM24412a = interfaceC6260h.mo5199b().m24412a();
        return interfaceC6260h.mo5201d() < C1683f.f7270a && i10 < charSequenceM24412a.length() && charSequenceM24412a.charAt(i10) == '>';
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        int iMo5202e = interfaceC6260h.mo5202e();
        if (!m5165m(interfaceC6260h, iMo5202e)) {
            return C6255c.m27110d();
        }
        int iMo5200c = interfaceC6260h.mo5200c() + interfaceC6260h.mo5201d();
        int i10 = iMo5200c + 1;
        if (C6902d.m29008g(interfaceC6260h.mo5199b().m24412a(), iMo5202e + 1)) {
            i10 = iMo5200c + 2;
        }
        return C6255c.m27107a(i10);
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: b */
    public boolean mo5166b() {
        return true;
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: g */
    public boolean mo5167g(AbstractC4355a abstractC4355a) {
        return true;
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C4357b mo5162f() {
        return this.f3931a;
    }
}
