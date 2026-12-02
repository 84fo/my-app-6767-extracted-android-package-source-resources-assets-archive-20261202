package se;

import cf.C1595c1;
import cf.C1602f0;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p131ff.C5190b0;
import p458te.C11353r0;
import p458te.C11363w0;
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
import ye.C13241x;
import ye.C13243z;

/* JADX INFO: renamed from: se.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10974s1 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C10965p1, InterfaceC10677a> f40576a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.q1
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C10974s1.m43228b((C10965p1) abstractC10697l);
        }
    }, C10965p1.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC10698m<InterfaceC10677a> f40577b = C13227o.m50592e(m43230d(), InterfaceC10677a.class, C1602f0.c.SYMMETRIC, C1595c1.m8433f0());

    /* JADX INFO: renamed from: c */
    public static final C13241x.a<C10977t1> f40578c = new C10939h();

    /* JADX INFO: renamed from: d */
    public static final C13240w.a<C10977t1> f40579d = new C13240w.a() { // from class: se.r1
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10974s1.m43229c((C10977t1) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: b */
    public static InterfaceC10677a m43228b(C10965p1 c10965p1) {
        return C11353r0.m44412e() ? C11353r0.m44410c(c10965p1) : C5190b0.m24137c(c10965p1);
    }

    /* JADX INFO: renamed from: c */
    public static C10965p1 m43229c(C10977t1 c10977t1, Integer num) {
        return C10965p1.m43201b(c10977t1.m43243c(), C5929c.m26159b(32), num);
    }

    /* JADX INFO: renamed from: d */
    public static String m43230d() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    /* JADX INFO: renamed from: e */
    public static Map<String, AbstractC10709x> m43231e() {
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", C10977t1.m43242b(C10977t1.a.f40589b));
        map.put("XCHACHA20_POLY1305_RAW", C10977t1.m43242b(C10977t1.a.f40591d));
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: f */
    public static void m43232f(boolean z10) throws GeneralSecurityException {
        if (!C12572b.b.f45920a.mo48126a()) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        C11363w0.m44437g();
        C13200a0.m50400c().m50403d(f40576a);
        C13243z.m50655a().m50657c(m43231e());
        C13240w.m50646f().m50648b(f40579d, C10977t1.class);
        C13241x.m50651b().m50652a(f40578c, C10977t1.class);
        C13221l.m50561d().m50567g(f40577b, z10);
    }
}
