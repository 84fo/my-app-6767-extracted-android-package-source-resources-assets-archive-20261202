package se;

import cf.C1602f0;
import cf.C1614l0;
import java.security.GeneralSecurityException;
import p458te.C11337j0;
import p530we.C12572b;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10706u;
import re.InterfaceC10677a;
import re.InterfaceC10698m;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13221l;
import ye.C13227o;
import ye.C13240w;

/* JADX INFO: renamed from: se.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10940h0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C10955m0, InterfaceC10677a> f40468a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.f0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C10940h0.m43114c((C10955m0) abstractC10697l);
        }
    }, C10955m0.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC10698m<InterfaceC10677a> f40469b = C13227o.m50592e(m43115d(), InterfaceC10677a.class, C1602f0.c.REMOTE, C1614l0.m8659f0());

    /* JADX INFO: renamed from: c */
    public static final C13240w.a<C10958n0> f40470c = new C13240w.a() { // from class: se.g0
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10940h0.m43116e((C10958n0) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m43114c(C10955m0 c10955m0) {
        return C11337j0.m44370c(C10706u.m42191a(c10955m0.m43174d().m43176c()).mo42190b(c10955m0.m43174d().m43176c()), c10955m0.m43173c());
    }

    /* JADX INFO: renamed from: d */
    public static String m43115d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    /* JADX INFO: renamed from: e */
    public static C10955m0 m43116e(C10958n0 c10958n0, Integer num) {
        return C10955m0.m43172b(c10958n0, num);
    }

    /* JADX INFO: renamed from: f */
    public static void m43117f(boolean z10) throws GeneralSecurityException {
        if (!C12572b.b.f45920a.mo48126a()) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        C10973s0.m43221g();
        C13200a0.m50400c().m50403d(f40468a);
        C13240w.m50646f().m50648b(f40470c, C10958n0.class);
        C13221l.m50561d().m50567g(f40469b, z10);
    }
}
