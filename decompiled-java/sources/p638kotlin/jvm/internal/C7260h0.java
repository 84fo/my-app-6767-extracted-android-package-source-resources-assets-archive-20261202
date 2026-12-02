package p638kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import p369pu.InterfaceC10112a;
import p369pu.InterfaceC10113b;
import p369pu.InterfaceC10114c;
import p369pu.InterfaceC10115d;
import p369pu.InterfaceC10116e;
import p369pu.InterfaceC10117f;
import p369pu.InterfaceC10118g;
import p369pu.InterfaceC10119h;
import p369pu.InterfaceC10120i;
import p369pu.InterfaceC10121j;
import p369pu.InterfaceC10122k;
import p369pu.InterfaceC10123l;
import p369pu.InterfaceC10124m;
import p369pu.InterfaceC10125n;
import p369pu.InterfaceC10126o;
import p369pu.InterfaceC10127p;
import p369pu.InterfaceC10128q;
import p369pu.InterfaceC10129r;
import p369pu.InterfaceC10130s;
import p369pu.InterfaceC10131t;
import p400qu.InterfaceC10549a;
import p400qu.InterfaceC10550b;
import p400qu.InterfaceC10551c;
import p400qu.InterfaceC10552d;
import p400qu.InterfaceC10553e;
import p634zt.InterfaceC13929b;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: kotlin.jvm.internal.h0 */
/* JADX INFO: loaded from: classes2.dex */
public class C7260h0 {
    /* JADX INFO: renamed from: a */
    public static Collection m30360a(Object obj) {
        if ((obj instanceof InterfaceC10549a) && !(obj instanceof InterfaceC10550b)) {
            m30374o(obj, "kotlin.collections.MutableCollection");
        }
        return m30365f(obj);
    }

    /* JADX INFO: renamed from: b */
    public static Iterable m30361b(Object obj) {
        if ((obj instanceof InterfaceC10549a) && !(obj instanceof InterfaceC10551c)) {
            m30374o(obj, "kotlin.collections.MutableIterable");
        }
        return m30366g(obj);
    }

    /* JADX INFO: renamed from: c */
    public static List m30362c(Object obj) {
        if ((obj instanceof InterfaceC10549a) && !(obj instanceof InterfaceC10552d)) {
            m30374o(obj, "kotlin.collections.MutableList");
        }
        return m30367h(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Map m30363d(Object obj) {
        if ((obj instanceof InterfaceC10549a) && !(obj instanceof InterfaceC10553e)) {
            m30374o(obj, "kotlin.collections.MutableMap");
        }
        return m30368i(obj);
    }

    /* JADX INFO: renamed from: e */
    public static Object m30364e(Object obj, int i10) {
        if (obj != null && !m30370k(obj, i10)) {
            m30374o(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static Collection m30365f(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw m30373n(e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Iterable m30366g(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            throw m30373n(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static List m30367h(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw m30373n(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Map m30368i(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw m30373n(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m30369j(Object obj) {
        if (obj instanceof InterfaceC7261i) {
            return ((InterfaceC7261i) obj).getArity();
        }
        if (obj instanceof Function0) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof InterfaceC10125n) {
            return 3;
        }
        if (obj instanceof InterfaceC10126o) {
            return 4;
        }
        if (obj instanceof InterfaceC10127p) {
            return 5;
        }
        if (obj instanceof InterfaceC10128q) {
            return 6;
        }
        if (obj instanceof InterfaceC10129r) {
            return 7;
        }
        if (obj instanceof InterfaceC10130s) {
            return 8;
        }
        if (obj instanceof InterfaceC10131t) {
            return 9;
        }
        if (obj instanceof InterfaceC10112a) {
            return 10;
        }
        if (obj instanceof InterfaceC10113b) {
            return 11;
        }
        if (obj instanceof InterfaceC10114c) {
            return 12;
        }
        if (obj instanceof InterfaceC10115d) {
            return 13;
        }
        if (obj instanceof InterfaceC10116e) {
            return 14;
        }
        if (obj instanceof InterfaceC10117f) {
            return 15;
        }
        if (obj instanceof InterfaceC10118g) {
            return 16;
        }
        if (obj instanceof InterfaceC10119h) {
            return 17;
        }
        if (obj instanceof InterfaceC10120i) {
            return 18;
        }
        if (obj instanceof InterfaceC10121j) {
            return 19;
        }
        if (obj instanceof InterfaceC10122k) {
            return 20;
        }
        if (obj instanceof InterfaceC10123l) {
            return 21;
        }
        return obj instanceof InterfaceC10124m ? 22 : -1;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m30370k(Object obj, int i10) {
        return (obj instanceof InterfaceC13929b) && m30369j(obj) == i10;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m30371l(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof InterfaceC10549a) || (obj instanceof InterfaceC10553e);
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static <T extends Throwable> T m30372m(T t8) {
        return (T) Intrinsics.m30309k(t8, C7260h0.class.getName());
    }

    /* JADX INFO: renamed from: n */
    public static ClassCastException m30373n(ClassCastException classCastException) {
        throw ((ClassCastException) m30372m(classCastException));
    }

    /* JADX INFO: renamed from: o */
    public static void m30374o(Object obj, String str) {
        m30375p((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* JADX INFO: renamed from: p */
    public static void m30375p(String str) {
        throw m30373n(new ClassCastException(str));
    }
}
