package bo;

import java.util.Set;
import jo.C6902d;
import p111eo.C4358b0;
import p111eo.C4361d;
import p156go.C5973h;
import p156go.C5974i;
import p156go.InterfaceC5966a;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5968c;
import p156go.InterfaceC5972g;

/* JADX INFO: renamed from: bo.f */
/* JADX INFO: loaded from: classes3.dex */
public class C1372f implements InterfaceC5966a {

    /* JADX INFO: renamed from: bo.f$a */
    public static class a implements InterfaceC5967b {
        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: a */
        public InterfaceC5966a mo7559a() {
            return new C1372f();
        }

        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: b */
        public Set<Character> mo7560b() {
            return C1369c.m7557a(new Object[]{'`'});
        }
    }

    @Override // p156go.InterfaceC5966a
    /* JADX INFO: renamed from: a */
    public InterfaceC5972g mo7558a(InterfaceC5968c interfaceC5968c) {
        C5974i c5974iMo5269a = interfaceC5968c.mo5269a();
        C5973h c5973hM26269o = c5974iMo5269a.m26269o();
        int iM26262g = c5974iMo5269a.m26262g('`');
        C5973h c5973hM26269o2 = c5974iMo5269a.m26269o();
        while (c5974iMo5269a.m26257b('`') > 0) {
            C5973h c5973hM26269o3 = c5974iMo5269a.m26269o();
            if (c5974iMo5269a.m26262g('`') == iM26262g) {
                C4361d c4361d = new C4361d();
                String strReplace = c5974iMo5269a.m26259d(c5973hM26269o2, c5973hM26269o3).m24419c().replace('\n', ' ');
                if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && C6902d.m29004c(strReplace)) {
                    strReplace = strReplace.substring(1, strReplace.length() - 1);
                }
                c4361d.m21294p(strReplace);
                return InterfaceC5972g.m26254b(c4361d, c5974iMo5269a.m26269o());
            }
        }
        return InterfaceC5972g.m26254b(new C4358b0(c5974iMo5269a.m26259d(c5973hM26269o, c5973hM26269o2).m24419c()), c5973hM26269o2);
    }
}
