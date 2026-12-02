package p297n0;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p002a1.C0054c;
import p353p0.C9841w;

/* JADX INFO: renamed from: n0.n1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8516n1 {

    /* JADX INFO: renamed from: n0.n1$a */
    public static abstract class a<T> {
        /* JADX INFO: renamed from: a */
        public static <T> a<T> m35005a(String str, Class<?> cls) {
            return m35006b(str, cls, null);
        }

        /* JADX INFO: renamed from: b */
        public static <T> a<T> m35006b(String str, Class<?> cls, Object obj) {
            return new C8493j(str, cls, obj);
        }

        /* JADX INFO: renamed from: c */
        public abstract String mo34930c();

        /* JADX INFO: renamed from: d */
        public abstract Object mo34931d();

        /* JADX INFO: renamed from: e */
        public abstract Class<T> mo34932e();
    }

    /* JADX INFO: renamed from: n0.n1$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo22612a(a<?> aVar);
    }

    /* JADX INFO: renamed from: n0.n1$c */
    public enum c {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    /* JADX INFO: renamed from: L */
    static InterfaceC8516n1 m35002L(InterfaceC8516n1 interfaceC8516n1, InterfaceC8516n1 interfaceC8516n2) {
        if (interfaceC8516n1 == null && interfaceC8516n2 == null) {
            return C8455c3.m34735i0();
        }
        C8567x2 c8567x2M35220l0 = interfaceC8516n2 != null ? C8567x2.m35220l0(interfaceC8516n2) : C8567x2.m35219k0();
        if (interfaceC8516n1 != null) {
            Iterator<a<?>> it = interfaceC8516n1.mo34738b().iterator();
            while (it.hasNext()) {
                m35003P(c8567x2M35220l0, interfaceC8516n2, interfaceC8516n1, it.next());
            }
        }
        return C8455c3.m34736j0(c8567x2M35220l0);
    }

    /* JADX INFO: renamed from: P */
    static void m35003P(C8567x2 c8567x2, InterfaceC8516n1 interfaceC8516n1, InterfaceC8516n1 interfaceC8516n2, a<?> aVar) {
        if (!Objects.equals(aVar, InterfaceC8490i2.f32452u)) {
            c8567x2.mo35186D(aVar, interfaceC8516n2.mo34743g(aVar), interfaceC8516n2.mo34741e(aVar));
            return;
        }
        C0054c c0054c = (C0054c) interfaceC8516n2.mo34744h(aVar, null);
        c8567x2.mo35186D(aVar, interfaceC8516n2.mo34743g(aVar), C9841w.m39369a((C0054c) interfaceC8516n1.mo34744h(aVar, null), c0054c));
    }

    /* JADX INFO: renamed from: y */
    static boolean m35004y(c cVar, c cVar2) {
        c cVar3 = c.REQUIRED;
        return cVar == cVar3 && cVar2 == cVar3;
    }

    /* JADX INFO: renamed from: a */
    boolean mo34737a(a<?> aVar);

    /* JADX INFO: renamed from: b */
    Set<a<?>> mo34738b();

    /* JADX INFO: renamed from: c */
    <ValueT> ValueT mo34739c(a<ValueT> aVar, c cVar);

    /* JADX INFO: renamed from: d */
    void mo34740d(String str, b bVar);

    /* JADX INFO: renamed from: e */
    <ValueT> ValueT mo34741e(a<ValueT> aVar);

    /* JADX INFO: renamed from: f */
    Set<c> mo34742f(a<?> aVar);

    /* JADX INFO: renamed from: g */
    c mo34743g(a<?> aVar);

    /* JADX INFO: renamed from: h */
    <ValueT> ValueT mo34744h(a<ValueT> aVar, ValueT valuet);
}
