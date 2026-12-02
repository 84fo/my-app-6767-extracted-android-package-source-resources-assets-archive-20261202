package se;

import cf.C1602f0;
import cf.C1618n0;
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

/* JADX INFO: renamed from: se.l0 */
/* JADX INFO: loaded from: classes2.dex */
public class C10952l0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC10698m<InterfaceC10677a> f40526a = C13227o.m50592e(m43169d(), InterfaceC10677a.class, C1602f0.c.SYMMETRIC, C1618n0.m8693f0());

    /* JADX INFO: renamed from: b */
    public static final C13240w.a<C10979u0> f40527b = new C13240w.a() { // from class: se.j0
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10952l0.m43170e((C10979u0) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final AbstractC13214h0<C10976t0, InterfaceC10677a> f40528c = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.k0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C10952l0.m43168c((C10976t0) abstractC10697l);
        }
    }, C10976t0.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m43168c(C10976t0 c10976t0) {
        String strM43256d = c10976t0.m43241d().m43256d();
        return C11337j0.m44370c(C10943i0.m43118d(c10976t0.m43241d().m43255c(), C10706u.m42191a(strM43256d).mo42190b(strM43256d)), c10976t0.m43240c());
    }

    /* JADX INFO: renamed from: d */
    public static String m43169d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    /* JADX INFO: renamed from: e */
    public static C10976t0 m43170e(C10979u0 c10979u0, Integer num) {
        return C10976t0.m43239b(c10979u0, num);
    }

    /* JADX INFO: renamed from: f */
    public static void m43171f(boolean z10) throws GeneralSecurityException {
        if (!C12572b.b.f45920a.mo48126a()) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        C10989z0.m43291h();
        C13240w.m50646f().m50648b(f40527b, C10979u0.class);
        C13200a0.m50400c().m50403d(f40528c);
        C13221l.m50561d().m50567g(f40526a, z10);
    }
}
