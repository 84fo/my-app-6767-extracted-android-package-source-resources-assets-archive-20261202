package bo;

import co.C1681d;
import java.util.Set;
import jo.C6899a;
import p111eo.C4358b0;
import p156go.C5973h;
import p156go.C5974i;
import p156go.InterfaceC5966a;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5968c;
import p156go.InterfaceC5972g;

/* JADX INFO: renamed from: bo.i */
/* JADX INFO: loaded from: classes3.dex */
public class C1375i implements InterfaceC5966a {

    /* JADX INFO: renamed from: a */
    public static final C6899a f5807a = C6899a.m28995b().m29001d('0', '9').m29001d('A', 'F').m29001d('a', 'f').m28999b();

    /* JADX INFO: renamed from: b */
    public static final C6899a f5808b = C6899a.m28995b().m29001d('0', '9').m28999b();

    /* JADX INFO: renamed from: c */
    public static final C6899a f5809c;

    /* JADX INFO: renamed from: d */
    public static final C6899a f5810d;

    /* JADX INFO: renamed from: bo.i$a */
    public static class a implements InterfaceC5967b {
        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: a */
        public InterfaceC5966a mo7559a() {
            return new C1375i();
        }

        @Override // p156go.InterfaceC5967b
        /* JADX INFO: renamed from: b */
        public Set<Character> mo7560b() {
            return C1369c.m7557a(new Object[]{'&'});
        }
    }

    static {
        C6899a c6899aM28999b = C6899a.m28995b().m29001d('A', 'Z').m29001d('a', 'z').m28999b();
        f5809c = c6899aM28999b;
        f5810d = c6899aM28999b.m28997c().m29001d('0', '9').m28999b();
    }

    @Override // p156go.InterfaceC5966a
    /* JADX INFO: renamed from: a */
    public InterfaceC5972g mo7558a(InterfaceC5968c interfaceC5968c) {
        C5974i c5974iMo5269a = interfaceC5968c.mo5269a();
        C5973h c5973hM26269o = c5974iMo5269a.m26269o();
        c5974iMo5269a.m26263h();
        char cM26266l = c5974iMo5269a.m26266l();
        if (cM26266l == '#') {
            c5974iMo5269a.m26263h();
            if (c5974iMo5269a.m26264i('x') || c5974iMo5269a.m26264i('X')) {
                int iM26261f = c5974iMo5269a.m26261f(f5807a);
                if (1 <= iM26261f && iM26261f <= 6 && c5974iMo5269a.m26264i(';')) {
                    return m7563b(c5974iMo5269a, c5973hM26269o);
                }
            } else {
                int iM26261f2 = c5974iMo5269a.m26261f(f5808b);
                if (1 <= iM26261f2 && iM26261f2 <= 7 && c5974iMo5269a.m26264i(';')) {
                    return m7563b(c5974iMo5269a, c5973hM26269o);
                }
            }
        } else if (f5809c.mo28996a(cM26266l)) {
            c5974iMo5269a.m26261f(f5810d);
            if (c5974iMo5269a.m26264i(';')) {
                return m7563b(c5974iMo5269a, c5973hM26269o);
            }
        }
        return InterfaceC5972g.m26253a();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC5972g m7563b(C5974i c5974i, C5973h c5973h) {
        return InterfaceC5972g.m26254b(new C4358b0(C1681d.m9124a(c5974i.m26259d(c5973h, c5974i.m26269o()).m24419c())), c5974i.m26269o());
    }
}
