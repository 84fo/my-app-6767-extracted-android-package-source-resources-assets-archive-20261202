package ye;

import cf.C1602f0;
import cf.C1606h0;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10695j;
import re.InterfaceC10698m;

/* JADX INFO: renamed from: ye.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C13240w {

    /* JADX INFO: renamed from: b */
    public static final a<C13231q> f48508b = new a() { // from class: ye.v
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C13240w.m50645e((C13231q) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final C13240w f48509c = m50647g();

    /* JADX INFO: renamed from: a */
    public final Map<Class<? extends AbstractC10709x>, a<? extends AbstractC10709x>> f48510a = new HashMap();

    /* JADX INFO: renamed from: ye.w$a */
    public interface a<ParametersT extends AbstractC10709x> {
        /* JADX INFO: renamed from: a */
        AbstractC10697l mo19435a(ParametersT parameterst, Integer num);
    }

    /* JADX INFO: renamed from: e */
    public static C13229p m50645e(C13231q c13231q, Integer num) throws GeneralSecurityException {
        C1606h0 c1606h0M50582d = c13231q.m50599b().m50582d();
        InterfaceC10698m<?> interfaceC10698mM50564c = C13221l.m50561d().m50564c(c1606h0M50582d.m8550f0());
        if (!C13221l.m50561d().m50566f(c1606h0M50582d.m8550f0())) {
            throw new GeneralSecurityException("Creating new keys is not allowed.");
        }
        C1602f0 c1602f0Mo42128b = interfaceC10698mM50564c.mo42128b(c1606h0M50582d.m8551g0());
        return new C13229p(C13222l0.m50569b(c1602f0Mo42128b.m8509f0(), c1602f0Mo42128b.m8510g0(), c1602f0Mo42128b.m8508e0(), c1606h0M50582d.m8549e0(), num), C10695j.m42114a());
    }

    /* JADX INFO: renamed from: f */
    public static C13240w m50646f() {
        return f48509c;
    }

    /* JADX INFO: renamed from: g */
    public static C13240w m50647g() {
        C13240w c13240w = new C13240w();
        try {
            c13240w.m50648b(f48508b, C13231q.class);
            return c13240w;
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException("unexpected error.", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized <ParametersT extends AbstractC10709x> void m50648b(a<ParametersT> aVar, Class<ParametersT> cls) {
        try {
            a<? extends AbstractC10709x> aVar2 = this.f48510a.get(cls);
            if (aVar2 != null && !aVar2.equals(aVar)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + cls + " already inserted");
            }
            this.f48510a.put(cls, aVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public AbstractC10697l m50649c(AbstractC10709x abstractC10709x, Integer num) {
        return m50650d(abstractC10709x, num);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized <ParametersT extends AbstractC10709x> AbstractC10697l m50650d(ParametersT parameterst, Integer num) {
        a<? extends AbstractC10709x> aVar;
        aVar = this.f48510a.get(parameterst.getClass());
        if (aVar == null) {
            throw new GeneralSecurityException("Cannot create a new key for parameters " + parameterst + ": no key creator for this class was registered.");
        }
        return aVar.mo19435a(parameterst, num);
    }
}
