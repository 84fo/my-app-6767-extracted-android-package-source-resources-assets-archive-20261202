package p607z;

import android.util.Size;
import p062d0.C3505o;
import p297n0.C8455c3;
import p297n0.C8473f3;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8516n1;
import p577y.C12985a;

/* JADX INFO: renamed from: z.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C13579s2 implements C8523o3.e {

    /* JADX INFO: renamed from: a */
    public static final C13579s2 f49476a = new C13579s2();

    @Override // p297n0.C8523o3.e
    /* JADX INFO: renamed from: a */
    public void mo35056a(Size size, InterfaceC8492i4<?> interfaceC8492i4, C8523o3.b bVar) {
        C8523o3 c8523o3M34924j = interfaceC8492i4.m34924j(null);
        InterfaceC8516n1 interfaceC8516n1M34735i0 = C8455c3.m34735i0();
        int iM35025q = C8523o3.m35010b().m35025q();
        if (c8523o3M34924j != null) {
            iM35025q = c8523o3M34924j.m35025q();
            bVar.m35031b(c8523o3M34924j.m35012c());
            bVar.m35033d(c8523o3M34924j.m35021m());
            bVar.m35032c(c8523o3M34924j.m35019k());
            interfaceC8516n1M34735i0 = c8523o3M34924j.m35015g();
        }
        bVar.m35051w(interfaceC8516n1M34735i0);
        if (interfaceC8492i4 instanceof C8473f3) {
            C3505o.m18587b(size, bVar);
        }
        C12985a c12985a = new C12985a(interfaceC8492i4);
        bVar.m35028B(c12985a.m49578j0(iM35025q));
        bVar.m35035f(c12985a.m49579k0(C13607w2.m51739b()));
        bVar.m35040k(c12985a.m49582n0(C13600v2.m51737b()));
        bVar.m35034e(C13455c3.m51193e(c12985a.m49581m0(C13437a1.m51173c())));
        bVar.m35029C(interfaceC8492i4.m34928x());
        bVar.m35054z(interfaceC8492i4.m34914E());
        C8567x2 c8567x2M35219k0 = C8567x2.m35219k0();
        c8567x2M35219k0.mo35187G(C12985a.f47613W, c12985a.m49580l0(null));
        c8567x2M35219k0.mo35187G(C12985a.f47608R, Long.valueOf(c12985a.m49583o0(-1L)));
        bVar.m35036g(c8567x2M35219k0);
        bVar.m35036g(c12985a.m49577i0());
    }
}
