package ye;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import p530we.C12572b;
import re.InterfaceC10698m;

/* JADX INFO: renamed from: ye.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C13221l {

    /* JADX INFO: renamed from: c */
    public static final Logger f48451c = Logger.getLogger(C13221l.class.getName());

    /* JADX INFO: renamed from: d */
    public static final C13221l f48452d = new C13221l();

    /* JADX INFO: renamed from: a */
    public ConcurrentMap<String, InterfaceC10698m<?>> f48453a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public ConcurrentMap<String, Boolean> f48454b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public static C13221l m50561d() {
        return f48452d;
    }

    /* JADX INFO: renamed from: a */
    public <P> InterfaceC10698m<P> m50562a(String str, Class<P> cls) throws GeneralSecurityException {
        InterfaceC10698m<P> interfaceC10698m = (InterfaceC10698m<P>) m50563b(str);
        if (interfaceC10698m.mo42127a().equals(cls)) {
            return interfaceC10698m;
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + interfaceC10698m.getClass() + ", which only supports: " + interfaceC10698m.mo42127a());
    }

    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC10698m<?> m50563b(String str) {
        if (!this.f48453a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return this.f48453a.get(str);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC10698m<?> m50564c(String str) {
        return m50563b(str);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m50565e(InterfaceC10698m<?> interfaceC10698m, boolean z10, boolean z11) {
        try {
            String strMo42129c = interfaceC10698m.mo42129c();
            if (z11 && this.f48454b.containsKey(strMo42129c) && !this.f48454b.get(strMo42129c).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + strMo42129c);
            }
            InterfaceC10698m<?> interfaceC10698m2 = this.f48453a.get(strMo42129c);
            if (interfaceC10698m2 != null && !interfaceC10698m2.getClass().equals(interfaceC10698m.getClass())) {
                f48451c.warning("Attempted overwrite of a registered key manager for key type " + strMo42129c);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strMo42129c, interfaceC10698m2.getClass().getName(), interfaceC10698m.getClass().getName()));
            }
            if (z10) {
                this.f48453a.put(strMo42129c, interfaceC10698m);
            } else {
                this.f48453a.putIfAbsent(strMo42129c, interfaceC10698m);
            }
            this.f48454b.put(strMo42129c, Boolean.valueOf(z11));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m50566f(String str) {
        return this.f48454b.get(str).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public synchronized <P> void m50567g(InterfaceC10698m<P> interfaceC10698m, boolean z10) {
        m50568h(interfaceC10698m, C12572b.b.f45920a, z10);
    }

    /* JADX INFO: renamed from: h */
    public synchronized <P> void m50568h(InterfaceC10698m<P> interfaceC10698m, C12572b.b bVar, boolean z10) {
        if (!bVar.mo48126a()) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        m50565e(interfaceC10698m, false, z10);
    }
}
