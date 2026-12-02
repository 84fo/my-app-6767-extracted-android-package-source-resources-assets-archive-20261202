package p075df;

import cf.C1602f0;
import cf.C1637x;
import cf.C1639y;
import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p103ef.C4211n;
import p131ff.C5197i;
import p131ff.C5198j;
import p530we.C12572b;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10695j;
import re.InterfaceC10678a0;
import re.InterfaceC10698m;
import re.InterfaceC10710y;
import re.InterfaceC10711z;
import se.C10939h;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13221l;
import ye.C13227o;
import ye.C13240w;
import ye.C13241x;
import ye.C13243z;

/* JADX INFO: renamed from: df.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C3811n {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C3803j, InterfaceC10711z> f16003a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.k
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5197i.m24160b((C3803j) abstractC10697l);
        }
    }, C3803j.class, InterfaceC10711z.class);

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C3813o, InterfaceC10678a0> f16004b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.l
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5198j.m24166b((C3813o) abstractC10697l);
        }
    }, C3813o.class, InterfaceC10678a0.class);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10710y<InterfaceC10711z> f16005c = C13227o.m50593f(m19492b(), InterfaceC10711z.class, C1637x.m8904h0());

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10698m<InterfaceC10678a0> f16006d = C13227o.m50592e(C3815p.m19499a(), InterfaceC10678a0.class, C1602f0.c.ASYMMETRIC_PUBLIC, C1639y.m8953g0());

    /* JADX INFO: renamed from: e */
    public static final C13241x.a<C3801i> f16007e = new C10939h();

    /* JADX INFO: renamed from: f */
    public static final C13240w.a<C3801i> f16008f = new C13240w.a() { // from class: df.m
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C3811n.m19491a((C3801i) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: a */
    public static C3803j m19491a(C3801i c3801i, Integer num) {
        C5197i.a aVarM24162c = C5197i.a.m24162c();
        return C3803j.m19453d(C3813o.m19495c(c3801i.m19449c(), C5927a.m26152a(aVarM24162c.m24165b()), num), C5929c.m26158a(aVarM24162c.m24164a(), C10695j.m42114a()));
    }

    /* JADX INFO: renamed from: b */
    public static String m19492b() {
        return "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey";
    }

    /* JADX INFO: renamed from: c */
    public static Map<String, AbstractC10709x> m19493c() {
        HashMap map = new HashMap();
        map.put("ED25519", C3801i.m19448b(C3801i.a.f15951b));
        C3801i.a aVar = C3801i.a.f15954e;
        map.put("ED25519_RAW", C3801i.m19448b(aVar));
        map.put("ED25519WithRawOutput", C3801i.m19448b(aVar));
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: d */
    public static void m19494d(boolean z10) throws GeneralSecurityException {
        if (!C12572b.b.f45920a.mo48126a()) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        C4211n.m20724k();
        C13243z.m50655a().m50657c(m19493c());
        C13240w.m50646f().m50648b(f16008f, C3801i.class);
        C13241x.m50651b().m50652a(f16007e, C3801i.class);
        C13200a0.m50400c().m50403d(f16003a);
        C13200a0.m50400c().m50403d(f16004b);
        C13221l.m50561d().m50567g(f16005c, z10);
        C13221l.m50561d().m50567g(f16006d, false);
    }
}
