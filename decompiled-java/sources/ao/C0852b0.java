package ao;

import p111eo.AbstractC4355a;
import p111eo.C4360c0;
import p178ho.AbstractC6253a;
import p178ho.AbstractC6254b;
import p178ho.AbstractC6258f;
import p178ho.C6255c;
import p178ho.InterfaceC6259g;
import p178ho.InterfaceC6260h;

/* JADX INFO: renamed from: ao.b0 */
/* JADX INFO: loaded from: classes3.dex */
public class C0852b0 extends AbstractC6253a {

    /* JADX INFO: renamed from: a */
    public final C4360c0 f3930a;

    /* JADX INFO: renamed from: ao.b0$a */
    public static class a extends AbstractC6254b {
        @Override // p178ho.InterfaceC6257e
        /* JADX INFO: renamed from: a */
        public AbstractC6258f mo5163a(InterfaceC6260h interfaceC6260h, InterfaceC6259g interfaceC6259g) {
            if (interfaceC6260h.mo5201d() >= 4) {
                return AbstractC6258f.m27111c();
            }
            int iMo5202e = interfaceC6260h.mo5202e();
            CharSequence charSequenceM24412a = interfaceC6260h.mo5199b().m24412a();
            return C0852b0.m5160l(charSequenceM24412a, iMo5202e) ? AbstractC6258f.m27112d(new C0852b0(String.valueOf(charSequenceM24412a.subSequence(interfaceC6260h.getIndex(), charSequenceM24412a.length())))).mo5170b(charSequenceM24412a.length()) : AbstractC6258f.m27111c();
        }
    }

    public C0852b0(String str) {
        C4360c0 c4360c0 = new C4360c0();
        this.f3930a = c4360c0;
        c4360c0.m21292p(str);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m5160l(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    i13++;
                } else if (cCharAt == '-') {
                    i11++;
                } else {
                    if (cCharAt != '_') {
                        return false;
                    }
                    i12++;
                }
            }
            i10++;
        }
        if (i11 >= 3 && i12 == 0 && i13 == 0) {
            return true;
        }
        if (i12 >= 3 && i11 == 0 && i13 == 0) {
            return true;
        }
        return i13 >= 3 && i11 == 0 && i12 == 0;
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: a */
    public C6255c mo5161a(InterfaceC6260h interfaceC6260h) {
        return C6255c.m27110d();
    }

    @Override // p178ho.InterfaceC6256d
    /* JADX INFO: renamed from: f */
    public AbstractC4355a mo5162f() {
        return this.f3930a;
    }
}
