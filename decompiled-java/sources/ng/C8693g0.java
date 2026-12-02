package ng;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import p272lg.InterfaceC7565w;

/* JADX INFO: renamed from: ng.g0 */
/* JADX INFO: loaded from: classes2.dex */
public class C8693g0 {

    /* JADX INFO: renamed from: ng.g0$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public static final b f33157a;

        /* JADX INFO: renamed from: ng.g0$b$a */
        public class a extends b {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Method f33158b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method) {
                super();
                this.f33158b = method;
            }

            @Override // ng.C8693g0.b
            /* JADX INFO: renamed from: a */
            public boolean mo35640a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f33158b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e10) {
                    throw new RuntimeException("Failed invoking canAccess", e10);
                }
            }
        }

        /* JADX INFO: renamed from: ng.g0$b$b, reason: collision with other inner class name */
        public class C14172b extends b {
            public C14172b() {
                super();
            }

            @Override // ng.C8693g0.b
            /* JADX INFO: renamed from: a */
            public boolean mo35640a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            b aVar;
            if (C8714y.m35712c()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C14172b();
            }
            f33157a = aVar;
        }

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo35640a(AccessibleObject accessibleObject, Object obj);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m35638a(AccessibleObject accessibleObject, Object obj) {
        return b.f33157a.mo35640a(accessibleObject, obj);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC7565w.a m35639b(List<InterfaceC7565w> list, Class<?> cls) {
        Iterator<InterfaceC7565w> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC7565w.a aVarM31380a = it.next().m31380a(cls);
            if (aVarM31380a != InterfaceC7565w.a.INDECISIVE) {
                return aVarM31380a;
            }
        }
        return InterfaceC7565w.a.ALLOW;
    }
}
