package ye;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import re.AbstractC10709x;

/* JADX INFO: renamed from: ye.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C13241x {

    /* JADX INFO: renamed from: b */
    public static final C13241x f48511b = new C13241x();

    /* JADX INFO: renamed from: a */
    public final Map<Class<? extends AbstractC10709x>, a<? extends AbstractC10709x>> f48512a = new HashMap();

    /* JADX INFO: renamed from: ye.x$a */
    public interface a<ParametersT extends AbstractC10709x> {
    }

    /* JADX INFO: renamed from: b */
    public static C13241x m50651b() {
        return f48511b;
    }

    /* JADX INFO: renamed from: a */
    public synchronized <ParametersT extends AbstractC10709x> void m50652a(a<ParametersT> aVar, Class<ParametersT> cls) {
        try {
            a<? extends AbstractC10709x> aVar2 = this.f48512a.get(cls);
            if (aVar2 != null && !aVar2.equals(aVar)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.f48512a.put(cls, aVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
