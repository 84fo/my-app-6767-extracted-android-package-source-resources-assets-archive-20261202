package re;

import bf.InterfaceC1227a;
import cf.C1602f0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import ye.C13200a0;
import ye.C13218j0;
import ye.C13221l;

/* JADX INFO: renamed from: re.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10680b0 {

    /* JADX INFO: renamed from: a */
    public static final Logger f39696a = Logger.getLogger(C10680b0.class.getName());

    /* JADX INFO: renamed from: b */
    public static final ConcurrentMap<String, Object> f39697b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    public static final Set<Class<?>> f39698c = Collections.unmodifiableSet(m42090a());

    /* JADX INFO: renamed from: a */
    public static Set<Class<?>> m42090a() {
        HashSet hashSet = new HashSet();
        hashSet.add(InterfaceC10677a.class);
        hashSet.add(InterfaceC10689g.class);
        hashSet.add(InterfaceC10686e0.class);
        hashSet.add(InterfaceC10693i.class);
        hashSet.add(InterfaceC10691h.class);
        hashSet.add(InterfaceC10708w.class);
        hashSet.add(InterfaceC1227a.class);
        hashSet.add(InterfaceC10711z.class);
        hashSet.add(InterfaceC10678a0.class);
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public static Class<?> m42091b(Class<?> cls) {
        try {
            return C13200a0.m50400c().m50401a(cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static <P> P m42092c(C1602f0 c1602f0, Class<P> cls) {
        return (P) m42093d(c1602f0.m8509f0(), c1602f0.m8510g0(), cls);
    }

    /* JADX INFO: renamed from: d */
    public static <P> P m42093d(String str, AbstractC2785h abstractC2785h, Class<P> cls) {
        return C13221l.m50561d().m50562a(str, cls).mo42130d(abstractC2785h);
    }

    /* JADX INFO: renamed from: e */
    public static <B, P> P m42094e(C13218j0<B> c13218j0, Class<P> cls) {
        return (P) C13200a0.m50400c().m50405f(c13218j0, cls);
    }
}
