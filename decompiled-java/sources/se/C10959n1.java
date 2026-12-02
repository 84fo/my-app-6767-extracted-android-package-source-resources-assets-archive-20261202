package se;

import gf.C5929c;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p458te.C11341l0;
import p458te.C11351q0;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.InterfaceC10677a;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13240w;
import ye.C13243z;

/* JADX INFO: renamed from: se.n1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10959n1 {

    /* JADX INFO: renamed from: a */
    public static final C13240w.a<C10962o1> f40537a = new C13240w.a() { // from class: se.l1
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10959n1.m43179b((C10962o1) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C10950k1, InterfaceC10677a> f40538b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.m1
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C11341l0.m44383c((C10950k1) abstractC10697l);
        }
    }, C10950k1.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: b */
    public static C10950k1 m43179b(C10962o1 c10962o1, Integer num) {
        return C10950k1.m43152b(c10962o1, C5929c.m26159b(32), num);
    }

    /* JADX INFO: renamed from: c */
    public static Map<String, AbstractC10709x> m43180c() {
        HashMap map = new HashMap();
        map.put("XAES_256_GCM_192_BIT_NONCE", C10947j1.f40489i);
        map.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", C10947j1.f40490j);
        map.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", C10947j1.f40491k);
        map.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", C10947j1.f40492l);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: d */
    public static void m43181d(boolean z10) {
        C11351q0.m44404g();
        C13243z.m50655a().m50657c(m43180c());
        C13200a0.m50400c().m50403d(f40538b);
        C13240w.m50646f().m50648b(f40537a, C10962o1.class);
    }
}
