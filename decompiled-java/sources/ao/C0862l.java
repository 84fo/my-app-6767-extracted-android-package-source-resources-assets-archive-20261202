package ao;

import co.C1680c;
import co.C1683f;
import fo.C5275i;
import jo.C6902d;
import p111eo.AbstractC4355a;
import p111eo.C4366h;
import p178ho.AbstractC6253a;
import p178ho.AbstractC6254b;
import p178ho.AbstractC6258f;
import p178ho.C6255c;
import p178ho.InterfaceC6259g;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.l */
/* JADX INFO: loaded from: classes3.dex */
public class C0862l extends AbstractC6253a {

    /* JADX INFO: renamed from: a */
    public final C4366h f3981a;

    /* JADX INFO: renamed from: b */
    public final char f3982b;

    /* JADX INFO: renamed from: c */
    public final int f3983c;

    /* JADX INFO: renamed from: d */
    public String f3984d;

    /* JADX INFO: renamed from: e */
    public StringBuilder f3985e;

    /* JADX INFO: renamed from: ao.l$a */
    public static class a extends AbstractC6254b {
        @Override // p178ho.InterfaceC6257e
        /* JADX INFO: renamed from: a */
        public AbstractC6258f mo5163a(InterfaceC6260h interfaceC6260h, InterfaceC6259g interfaceC6259g) {
            int iMo5201d = interfaceC6260h.mo5201d();
            if (iMo5201d >= C1683f.f7270a) {
                return AbstractC6258f.m27111c();
            }
            int iMo5202e = interfaceC6260h.mo5202e();
            C0862l c0862lM5228m = C0862l.m5228m(interfaceC6260h.mo5199b().m24412a(), iMo5202e, iMo5201d);
            return c0862lM5228m != null ? AbstractC6258f.m27112d(c0862lM5228m).mo5170b(iMo5202e + c0862lM5228m.f3981a.m21324t().intValue()) : AbstractC6258f.m27111c();
        }
    }

    public C0862l(char c10, int i10, int i11) {
        C4366h c4366h = new C4366h();
        this.f3981a = c4366h;
        this.f3985e = new StringBuilder();
        this.f3982b = c10;
        this.f3983c = i10;
        c4366h.m21326v(String.valueOf(c10));
        c4366h.m21330z(Integer.valueOf(i10));
        c4366h.m21327w(i11);
    }

    /* JADX INFO: renamed from: m */
    public static C0862l m5228m(CharSequence charSequence, int i10, int i11) {
        int length = charSequence.length();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i10; i14 < length; i14++) {
            char cCharAt = charSequence.charAt(i14);
            if (cCharAt == '`') {
                i12++;
            } else {
                if (cCharAt != '~') {
                    break;
                }
                i13++;
            }
        }
        if (i12 >= 3 && i13 == 0) {
            if (C6902d.m29002a('`', charSequence, i10 + i12) != -1) {
                return null;
            }
            return new C0862l('`', i12, i11);
        }
        if (i13 < 3 || i12 != 0) {
            return null;
        }
        return new C0862l('~', i13, i11);
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        int iMo5202e = interfaceC6260h.mo5202e();
        int index = interfaceC6260h.getIndex();
        CharSequence charSequenceM24412a = interfaceC6260h.mo5199b().m24412a();
        if (interfaceC6260h.mo5201d() < C1683f.f7270a && iMo5202e < charSequenceM24412a.length() && m5231n(charSequenceM24412a, iMo5202e)) {
            return C6255c.m27109c();
        }
        int length = charSequenceM24412a.length();
        for (int iM21321q = this.f3981a.m21321q(); iM21321q > 0 && index < length && charSequenceM24412a.charAt(index) == ' '; iM21321q--) {
            index++;
        }
        return C6255c.m27108b(index);
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: c */
    public void mo5229c(C5275i c5275i) {
        if (this.f3984d == null) {
            this.f3984d = c5275i.m24412a().toString();
        } else {
            this.f3985e.append(c5275i.m24412a());
            this.f3985e.append('\n');
        }
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: f */
    public AbstractC4355a mo5162f() {
        return this.f3981a;
    }

    @Override // p178ho.AbstractC6253a, p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: h */
    public void mo5230h() {
        this.f3981a.m21328x(C1680c.m9123e(this.f3984d.trim()));
        this.f3981a.m21329y(this.f3985e.toString());
    }

    /* JADX INFO: renamed from: n */
    public final boolean m5231n(CharSequence charSequence, int i10) {
        int iM29010i = C6902d.m29010i(this.f3982b, charSequence, i10, charSequence.length()) - i10;
        if (iM29010i < this.f3983c || C6902d.m29012k(charSequence, i10 + iM29010i, charSequence.length()) != charSequence.length()) {
            return false;
        }
        this.f3981a.m21325u(Integer.valueOf(iM29010i));
        return true;
    }
}
