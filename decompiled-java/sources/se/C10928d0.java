package se;

import cf.C1602f0;
import cf.C1621p;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p131ff.C5194f;
import p458te.C11319a0;
import p458te.C11360v;
import p530we.C12572b;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.InterfaceC10677a;
import re.InterfaceC10698m;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13221l;
import ye.C13227o;
import ye.C13240w;
import ye.C13243z;

/* JADX INFO: renamed from: se.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10928d0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C10919a0, InterfaceC10677a> f40446a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.b0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C10928d0.m43092b((C10919a0) abstractC10697l);
        }
    }, C10919a0.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: b */
    public static final C13240w.a<C10931e0> f40447b = new C13240w.a() { // from class: se.c0
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10928d0.m43093c((C10931e0) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10698m<InterfaceC10677a> f40448c = C13227o.m50592e(m43094d(), InterfaceC10677a.class, C1602f0.c.SYMMETRIC, C1621p.m8722f0());

    /* JADX INFO: renamed from: b */
    public static InterfaceC10677a m43092b(C10919a0 c10919a0) {
        return C11360v.m44428f() ? C11360v.m44426d(c10919a0) : C5194f.m24152c(c10919a0);
    }

    /* JADX INFO: renamed from: c */
    public static C10919a0 m43093c(C10931e0 c10931e0, Integer num) {
        return C10919a0.m43086b(c10931e0.m43100c(), C5929c.m26159b(32), num);
    }

    /* JADX INFO: renamed from: d */
    public static String m43094d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    /* JADX INFO: renamed from: e */
    public static Map<String, AbstractC10709x> m43095e() {
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", C10931e0.m43099b(C10931e0.a.f40455b));
        map.put("CHACHA20_POLY1305_RAW", C10931e0.m43099b(C10931e0.a.f40457d));
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: f */
    public static void m43096f(boolean z10) throws GeneralSecurityException {
        if (!C12572b.b.f45920a.mo48126a()) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        C11319a0.m44315g();
        C13200a0.m50400c().m50403d(f40446a);
        C13240w.m50646f().m50648b(f40447b, C10931e0.class);
        C13243z.m50655a().m50657c(m43095e());
        C13221l.m50561d().m50567g(f40448c, z10);
    }
}
