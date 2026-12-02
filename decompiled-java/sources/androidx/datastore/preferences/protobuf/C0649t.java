package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C0649t.b;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0649t<T extends b<T>> {

    /* JADX INFO: renamed from: d */
    public static final C0649t<?> f2721d = new C0649t<>(true);

    /* JADX INFO: renamed from: a */
    public final C0621j1<T, Object> f2722a;

    /* JADX INFO: renamed from: b */
    public boolean f2723b;

    /* JADX INFO: renamed from: c */
    public boolean f2724c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2725a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f2726b;

        static {
            int[] iArr = new int[C0648s1.b.values().length];
            f2726b = iArr;
            try {
                iArr[C0648s1.b.f2689c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2726b[C0648s1.b.f2690d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2726b[C0648s1.b.f2691e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2726b[C0648s1.b.f2692f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2726b[C0648s1.b.f2693g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2726b[C0648s1.b.f2694h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2726b[C0648s1.b.f2695i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2726b[C0648s1.b.f2696j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2726b[C0648s1.b.f2698l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2726b[C0648s1.b.f2699m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2726b[C0648s1.b.f2697k.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2726b[C0648s1.b.f2700n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2726b[C0648s1.b.f2701o.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f2726b[C0648s1.b.f2703q.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f2726b[C0648s1.b.f2704r.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f2726b[C0648s1.b.f2705s.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f2726b[C0648s1.b.f2706t.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f2726b[C0648s1.b.f2702p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[C0648s1.c.values().length];
            f2725a = iArr2;
            try {
                iArr2[C0648s1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f2725a[C0648s1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f2725a[C0648s1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f2725a[C0648s1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f2725a[C0648s1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f2725a[C0648s1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f2725a[C0648s1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f2725a[C0648s1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f2725a[C0648s1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$b */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* JADX INFO: renamed from: f */
        boolean mo3330f();

        /* JADX INFO: renamed from: g */
        C0648s1.b mo3331g();

        int getNumber();

        /* JADX INFO: renamed from: j */
        C0648s1.c mo3332j();

        /* JADX INFO: renamed from: l */
        boolean mo3333l();

        /* JADX INFO: renamed from: n */
        InterfaceC0644r0.a mo3334n(InterfaceC0644r0.a aVar, InterfaceC0644r0 interfaceC0644r0);
    }

    public C0649t() {
        this.f2722a = C0621j1.m2994r();
    }

    /* JADX INFO: renamed from: A */
    public static void m3302A(AbstractC0619j abstractC0619j, C0648s1.b bVar, int i10, Object obj) {
        if (bVar == C0648s1.b.f2698l) {
            abstractC0619j.m2967z0(i10, (InterfaceC0644r0) obj);
        } else {
            abstractC0619j.mo2940V0(i10, m3309m(bVar, false));
            m3303B(abstractC0619j, bVar, obj);
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m3303B(AbstractC0619j abstractC0619j, C0648s1.b bVar, Object obj) {
        switch (a.f2726b[bVar.ordinal()]) {
            case 1:
                abstractC0619j.m2958q0(((Double) obj).doubleValue());
                break;
            case 2:
                abstractC0619j.m2966y0(((Float) obj).floatValue());
                break;
            case 3:
                abstractC0619j.m2925G0(((Long) obj).longValue());
                break;
            case 4:
                abstractC0619j.mo2944Z0(((Long) obj).longValue());
                break;
            case 5:
                abstractC0619j.mo2923E0(((Integer) obj).intValue());
                break;
            case 6:
                abstractC0619j.mo2964w0(((Long) obj).longValue());
                break;
            case 7:
                abstractC0619j.mo2962u0(((Integer) obj).intValue());
                break;
            case 8:
                abstractC0619j.m2952k0(((Boolean) obj).booleanValue());
                break;
            case 9:
                abstractC0619j.m2920B0((InterfaceC0644r0) obj);
                break;
            case 10:
                abstractC0619j.mo2927I0((InterfaceC0644r0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC0610g)) {
                    abstractC0619j.mo2939U0((String) obj);
                } else {
                    abstractC0619j.mo2956o0((AbstractC0610g) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC0610g)) {
                    abstractC0619j.m2953l0((byte[]) obj);
                } else {
                    abstractC0619j.mo2956o0((AbstractC0610g) obj);
                }
                break;
            case 13:
                abstractC0619j.mo2942X0(((Integer) obj).intValue());
                break;
            case 14:
                abstractC0619j.m2931M0(((Integer) obj).intValue());
                break;
            case 15:
                abstractC0619j.m2933O0(((Long) obj).longValue());
                break;
            case 16:
                abstractC0619j.m2935Q0(((Integer) obj).intValue());
                break;
            case 17:
                abstractC0619j.m2937S0(((Long) obj).longValue());
                break;
            case MlKitException.UNSUPPORTED /* 18 */:
                if (!(obj instanceof C0662z.a)) {
                    abstractC0619j.m2960s0(((Integer) obj).intValue());
                } else {
                    abstractC0619j.m2960s0(((C0662z.a) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Object m3304c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public static int m3305d(C0648s1.b bVar, int i10, Object obj) {
        int iM2885U = AbstractC0619j.m2885U(i10);
        if (bVar == C0648s1.b.f2698l) {
            iM2885U *= 2;
        }
        return iM2885U + m3306e(bVar, obj);
    }

    /* JADX INFO: renamed from: e */
    public static int m3306e(C0648s1.b bVar, Object obj) {
        switch (a.f2726b[bVar.ordinal()]) {
            case 1:
                return AbstractC0619j.m2902j(((Double) obj).doubleValue());
            case 2:
                return AbstractC0619j.m2910r(((Float) obj).floatValue());
            case 3:
                return AbstractC0619j.m2917y(((Long) obj).longValue());
            case 4:
                return AbstractC0619j.m2889Y(((Long) obj).longValue());
            case 5:
                return AbstractC0619j.m2915w(((Integer) obj).intValue());
            case 6:
                return AbstractC0619j.m2908p(((Long) obj).longValue());
            case 7:
                return AbstractC0619j.m2906n(((Integer) obj).intValue());
            case 8:
                return AbstractC0619j.m2894e(((Boolean) obj).booleanValue());
            case 9:
                return AbstractC0619j.m2912t((InterfaceC0644r0) obj);
            case 10:
                return obj instanceof C0599c0 ? AbstractC0619j.m2866B((C0599c0) obj) : AbstractC0619j.m2871G((InterfaceC0644r0) obj);
            case 11:
                return obj instanceof AbstractC0610g ? AbstractC0619j.m2900h((AbstractC0610g) obj) : AbstractC0619j.m2884T((String) obj);
            case 12:
                return obj instanceof AbstractC0610g ? AbstractC0619j.m2900h((AbstractC0610g) obj) : AbstractC0619j.m2896f((byte[]) obj);
            case 13:
                return AbstractC0619j.m2887W(((Integer) obj).intValue());
            case 14:
                return AbstractC0619j.m2876L(((Integer) obj).intValue());
            case 15:
                return AbstractC0619j.m2878N(((Long) obj).longValue());
            case 16:
                return AbstractC0619j.m2880P(((Integer) obj).intValue());
            case 17:
                return AbstractC0619j.m2882R(((Long) obj).longValue());
            case MlKitException.UNSUPPORTED /* 18 */:
                return obj instanceof C0662z.a ? AbstractC0619j.m2904l(((C0662z.a) obj).getNumber()) : AbstractC0619j.m2904l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m3307f(b<?> bVar, Object obj) {
        C0648s1.b bVarMo3331g = bVar.mo3331g();
        int number = bVar.getNumber();
        if (!bVar.mo3330f()) {
            return m3305d(bVarMo3331g, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!bVar.mo3333l()) {
            int iM3305d = 0;
            while (i10 < size) {
                iM3305d += m3305d(bVarMo3331g, number, list.get(i10));
                i10++;
            }
            return iM3305d;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM3306e = 0;
        while (i10 < size) {
            iM3306e += m3306e(bVarMo3331g, list.get(i10));
            i10++;
        }
        return AbstractC0619j.m2885U(number) + iM3306e + AbstractC0619j.m2887W(iM3306e);
    }

    /* JADX INFO: renamed from: h */
    public static <T extends b<T>> C0649t<T> m3308h() {
        return (C0649t<T>) f2721d;
    }

    /* JADX INFO: renamed from: m */
    public static int m3309m(C0648s1.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.m3301b();
    }

    /* JADX INFO: renamed from: q */
    public static <T extends b<T>> boolean m3310q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo3332j() != C0648s1.c.MESSAGE) {
            return true;
        }
        if (!key.mo3330f()) {
            return m3311r(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!m3311r(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m3311r(Object obj) {
        if (obj instanceof InterfaceC0647s0) {
            return ((InterfaceC0647s0) obj).isInitialized();
        }
        if (obj instanceof C0599c0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m3312s(C0648s1.b bVar, Object obj) {
        C0662z.m3475a(obj);
        switch (a.f2725a[bVar.m3300a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof AbstractC0610g) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof C0662z.a);
            case 9:
                return (obj instanceof InterfaceC0644r0) || (obj instanceof C0599c0);
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: x */
    public static <T extends b<T>> C0649t<T> m3313x() {
        return new C0649t<>();
    }

    /* JADX INFO: renamed from: a */
    public void m3314a(T t8, Object obj) {
        List arrayList;
        if (!t8.mo3330f()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m3329z(t8, obj);
        Object objM3317i = m3317i(t8);
        if (objM3317i == null) {
            arrayList = new ArrayList();
            this.f2722a.m3006s(t8, arrayList);
        } else {
            arrayList = (List) objM3317i;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0649t<T> clone() {
        C0649t<T> c0649tM3313x = m3313x();
        int iM3000k = this.f2722a.m3000k();
        for (int i10 = 0; i10 < iM3000k; i10++) {
            Map.Entry<K, Object> entryM2999j = this.f2722a.m2999j(i10);
            c0649tM3313x.m3328y((b) entryM2999j.getKey(), entryM2999j.getValue());
        }
        Iterator it = this.f2722a.m3002m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c0649tM3313x.m3328y((b) entry.getKey(), entry.getValue());
        }
        c0649tM3313x.f2724c = this.f2724c;
        return c0649tM3313x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0649t) {
            return this.f2722a.equals(((C0649t) obj).f2722a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public Iterator<Map.Entry<T, Object>> m3316g() {
        if (m3321n()) {
            return Collections.emptyIterator();
        }
        return this.f2724c ? new C0599c0.c(this.f2722a.m2997h().iterator()) : this.f2722a.m2997h().iterator();
    }

    public int hashCode() {
        return this.f2722a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Object m3317i(T t8) {
        Object obj = this.f2722a.get(t8);
        return obj instanceof C0599c0 ? ((C0599c0) obj).m2600f() : obj;
    }

    /* JADX INFO: renamed from: j */
    public int m3318j() {
        int iM3000k = this.f2722a.m3000k();
        int iM3319k = 0;
        for (int i10 = 0; i10 < iM3000k; i10++) {
            iM3319k += m3319k(this.f2722a.m2999j(i10));
        }
        Iterator it = this.f2722a.m3002m().iterator();
        while (it.hasNext()) {
            iM3319k += m3319k((Map.Entry) it.next());
        }
        return iM3319k;
    }

    /* JADX INFO: renamed from: k */
    public final int m3319k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.mo3332j() != C0648s1.c.MESSAGE || key.mo3330f() || key.mo3333l()) {
            return m3307f(key, value);
        }
        return value instanceof C0599c0 ? AbstractC0619j.m2918z(entry.getKey().getNumber(), (C0599c0) value) : AbstractC0619j.m2868D(entry.getKey().getNumber(), (InterfaceC0644r0) value);
    }

    /* JADX INFO: renamed from: l */
    public int m3320l() {
        int iM3000k = this.f2722a.m3000k();
        int iM3307f = 0;
        for (int i10 = 0; i10 < iM3000k; i10++) {
            Map.Entry<K, Object> entryM2999j = this.f2722a.m2999j(i10);
            iM3307f += m3307f((b) entryM2999j.getKey(), entryM2999j.getValue());
        }
        Iterator it = this.f2722a.m3002m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM3307f += m3307f((b) entry.getKey(), entry.getValue());
        }
        return iM3307f;
    }

    /* JADX INFO: renamed from: n */
    public boolean m3321n() {
        return this.f2722a.isEmpty();
    }

    /* JADX INFO: renamed from: o */
    public boolean m3322o() {
        return this.f2723b;
    }

    /* JADX INFO: renamed from: p */
    public boolean m3323p() {
        int iM3000k = this.f2722a.m3000k();
        for (int i10 = 0; i10 < iM3000k; i10++) {
            if (!m3310q(this.f2722a.m2999j(i10))) {
                return false;
            }
        }
        Iterator it = this.f2722a.m3002m().iterator();
        while (it.hasNext()) {
            if (!m3310q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public Iterator<Map.Entry<T, Object>> m3324t() {
        if (m3321n()) {
            return Collections.emptyIterator();
        }
        return this.f2724c ? new C0599c0.c(this.f2722a.entrySet().iterator()) : this.f2722a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: u */
    public void m3325u() {
        if (this.f2723b) {
            return;
        }
        int iM3000k = this.f2722a.m3000k();
        for (int i10 = 0; i10 < iM3000k; i10++) {
            Map.Entry<K, Object> entryM2999j = this.f2722a.m2999j(i10);
            if (entryM2999j.getValue() instanceof AbstractC0658x) {
                ((AbstractC0658x) entryM2999j.getValue()).m3425J();
            }
        }
        this.f2722a.mo3005p();
        this.f2723b = true;
    }

    /* JADX INFO: renamed from: v */
    public void m3326v(C0649t<T> c0649t) {
        int iM3000k = c0649t.f2722a.m3000k();
        for (int i10 = 0; i10 < iM3000k; i10++) {
            m3327w(c0649t.f2722a.m2999j(i10));
        }
        Iterator it = c0649t.f2722a.m3002m().iterator();
        while (it.hasNext()) {
            m3327w((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m3327w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof C0599c0;
        if (key.mo3330f()) {
            if (z10) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objM3317i = m3317i(key);
            if (objM3317i == null) {
                objM3317i = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM3317i).add(m3304c(it.next()));
            }
            this.f2722a.m3006s(key, objM3317i);
            return;
        }
        if (key.mo3332j() != C0648s1.c.MESSAGE) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f2722a.m3006s(key, m3304c(value));
            return;
        }
        Object objM3317i2 = m3317i(key);
        if (objM3317i2 == null) {
            this.f2722a.m3006s(key, m3304c(value));
            if (z10) {
                this.f2724c = true;
                return;
            }
            return;
        }
        if (z10) {
            value = ((C0599c0) value).m2600f();
        }
        this.f2722a.m3006s(key, key.mo3334n(((InterfaceC0644r0) objM3317i2).mo3264a(), (InterfaceC0644r0) value).build());
    }

    /* JADX INFO: renamed from: y */
    public void m3328y(T t8, Object obj) {
        if (!t8.mo3330f()) {
            m3329z(t8, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                m3329z(t8, obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof C0599c0) {
            this.f2724c = true;
        }
        this.f2722a.m3006s(t8, obj);
    }

    /* JADX INFO: renamed from: z */
    public final void m3329z(T t8, Object obj) {
        if (!m3312s(t8.mo3331g(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t8.getNumber()), t8.mo3331g().m3300a(), obj.getClass().getName()));
        }
    }

    public C0649t(boolean z10) {
        this(C0621j1.m2994r());
        m3325u();
    }

    public C0649t(C0621j1<T, Object> c0621j1) {
        this.f2722a = c0621j1;
        m3325u();
    }
}
