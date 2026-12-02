package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0642q1 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f2658a = m3199A();

    /* JADX INFO: renamed from: b */
    public static final Class<?> f2659b = C0601d.m2608b();

    /* JADX INFO: renamed from: c */
    public static final boolean f2660c = m3228m(Long.TYPE);

    /* JADX INFO: renamed from: d */
    public static final boolean f2661d = m3228m(Integer.TYPE);

    /* JADX INFO: renamed from: e */
    public static final e f2662e = m3240y();

    /* JADX INFO: renamed from: f */
    public static final boolean f2663f = m3215Q();

    /* JADX INFO: renamed from: g */
    public static final boolean f2664g = m3214P();

    /* JADX INFO: renamed from: h */
    public static final long f2665h;

    /* JADX INFO: renamed from: i */
    public static final long f2666i;

    /* JADX INFO: renamed from: j */
    public static final long f2667j;

    /* JADX INFO: renamed from: k */
    public static final long f2668k;

    /* JADX INFO: renamed from: l */
    public static final long f2669l;

    /* JADX INFO: renamed from: m */
    public static final long f2670m;

    /* JADX INFO: renamed from: n */
    public static final long f2671n;

    /* JADX INFO: renamed from: o */
    public static final long f2672o;

    /* JADX INFO: renamed from: p */
    public static final long f2673p;

    /* JADX INFO: renamed from: q */
    public static final long f2674q;

    /* JADX INFO: renamed from: r */
    public static final long f2675r;

    /* JADX INFO: renamed from: s */
    public static final long f2676s;

    /* JADX INFO: renamed from: t */
    public static final long f2677t;

    /* JADX INFO: renamed from: u */
    public static final long f2678u;

    /* JADX INFO: renamed from: v */
    public static final int f2679v;

    /* JADX INFO: renamed from: w */
    public static final boolean f2680w;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q1$a */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q1$b */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: c */
        public boolean mo3243c(Object obj, long j10) {
            return C0642q1.f2680w ? C0642q1.m3232q(obj, j10) : C0642q1.m3233r(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: d */
        public double mo3244d(Object obj, long j10) {
            return Double.longBitsToDouble(m3255g(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: e */
        public float mo3245e(Object obj, long j10) {
            return Float.intBitsToFloat(m3254f(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: j */
        public void mo3246j(Object obj, long j10, boolean z10) {
            if (C0642q1.f2680w) {
                C0642q1.m3204F(obj, j10, z10);
            } else {
                C0642q1.m3205G(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: k */
        public void mo3247k(Object obj, long j10, byte b) {
            if (C0642q1.f2680w) {
                C0642q1.m3207I(obj, j10, b);
            } else {
                C0642q1.m3208J(obj, j10, b);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: l */
        public void mo3248l(Object obj, long j10, double d10) {
            m3259o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: m */
        public void mo3249m(Object obj, long j10, float f10) {
            m3258n(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: r */
        public boolean mo3250r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q1$c */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: c */
        public boolean mo3243c(Object obj, long j10) {
            return C0642q1.f2680w ? C0642q1.m3232q(obj, j10) : C0642q1.m3233r(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: d */
        public double mo3244d(Object obj, long j10) {
            return Double.longBitsToDouble(m3255g(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: e */
        public float mo3245e(Object obj, long j10) {
            return Float.intBitsToFloat(m3254f(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: j */
        public void mo3246j(Object obj, long j10, boolean z10) {
            if (C0642q1.f2680w) {
                C0642q1.m3204F(obj, j10, z10);
            } else {
                C0642q1.m3205G(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: k */
        public void mo3247k(Object obj, long j10, byte b) {
            if (C0642q1.f2680w) {
                C0642q1.m3207I(obj, j10, b);
            } else {
                C0642q1.m3208J(obj, j10, b);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: l */
        public void mo3248l(Object obj, long j10, double d10) {
            m3259o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: m */
        public void mo3249m(Object obj, long j10, float f10) {
            m3258n(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: r */
        public boolean mo3250r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q1$d */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: c */
        public boolean mo3243c(Object obj, long j10) {
            return this.f2681a.getBoolean(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: d */
        public double mo3244d(Object obj, long j10) {
            return this.f2681a.getDouble(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: e */
        public float mo3245e(Object obj, long j10) {
            return this.f2681a.getFloat(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: j */
        public void mo3246j(Object obj, long j10, boolean z10) {
            this.f2681a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: k */
        public void mo3247k(Object obj, long j10, byte b) {
            this.f2681a.putByte(obj, j10, b);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: l */
        public void mo3248l(Object obj, long j10, double d10) {
            this.f2681a.putDouble(obj, j10, d10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: m */
        public void mo3249m(Object obj, long j10, float f10) {
            this.f2681a.putFloat(obj, j10, f10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: q */
        public boolean mo3251q() {
            if (!super.mo3251q()) {
                return false;
            }
            try {
                Class<?> cls = this.f2681a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th2) {
                C0642q1.m3202D(th2);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C0642q1.e
        /* JADX INFO: renamed from: r */
        public boolean mo3250r() {
            if (!super.mo3250r()) {
                return false;
            }
            try {
                Class<?> cls = this.f2681a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th2) {
                C0642q1.m3202D(th2);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q1$e */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public Unsafe f2681a;

        public e(Unsafe unsafe) {
            this.f2681a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m3252a(Class<?> cls) {
            return this.f2681a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m3253b(Class<?> cls) {
            return this.f2681a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo3243c(Object obj, long j10);

        /* JADX INFO: renamed from: d */
        public abstract double mo3244d(Object obj, long j10);

        /* JADX INFO: renamed from: e */
        public abstract float mo3245e(Object obj, long j10);

        /* JADX INFO: renamed from: f */
        public final int m3254f(Object obj, long j10) {
            return this.f2681a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: g */
        public final long m3255g(Object obj, long j10) {
            return this.f2681a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: h */
        public final Object m3256h(Object obj, long j10) {
            return this.f2681a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: i */
        public final long m3257i(Field field) {
            return this.f2681a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo3246j(Object obj, long j10, boolean z10);

        /* JADX INFO: renamed from: k */
        public abstract void mo3247k(Object obj, long j10, byte b);

        /* JADX INFO: renamed from: l */
        public abstract void mo3248l(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: m */
        public abstract void mo3249m(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: n */
        public final void m3258n(Object obj, long j10, int i10) {
            this.f2681a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: o */
        public final void m3259o(Object obj, long j10, long j11) {
            this.f2681a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: p */
        public final void m3260p(Object obj, long j10, Object obj2) {
            this.f2681a.putObject(obj, j10, obj2);
        }

        /* JADX INFO: renamed from: q */
        public boolean mo3251q() {
            Unsafe unsafe = this.f2681a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th2) {
                C0642q1.m3202D(th2);
                return false;
            }
        }

        /* JADX INFO: renamed from: r */
        public boolean mo3250r() {
            Unsafe unsafe = this.f2681a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return C0642q1.m3227l() != null;
            } catch (Throwable th2) {
                C0642q1.m3202D(th2);
                return false;
            }
        }
    }

    static {
        long jM3225j = m3225j(byte[].class);
        f2665h = jM3225j;
        f2666i = m3225j(boolean[].class);
        f2667j = m3226k(boolean[].class);
        f2668k = m3225j(int[].class);
        f2669l = m3226k(int[].class);
        f2670m = m3225j(long[].class);
        f2671n = m3226k(long[].class);
        f2672o = m3225j(float[].class);
        f2673p = m3226k(float[].class);
        f2674q = m3225j(double[].class);
        f2675r = m3226k(double[].class);
        f2676s = m3225j(Object[].class);
        f2677t = m3226k(Object[].class);
        f2678u = m3230o(m3227l());
        f2679v = (int) (jM3225j & 7);
        f2680w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    public static Unsafe m3199A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    public static boolean m3200B() {
        return f2664g;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m3201C() {
        return f2663f;
    }

    /* JADX INFO: renamed from: D */
    public static void m3202D(Throwable th2) {
        Logger.getLogger(C0642q1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* JADX INFO: renamed from: E */
    public static void m3203E(Object obj, long j10, boolean z10) {
        f2662e.mo3246j(obj, j10, z10);
    }

    /* JADX INFO: renamed from: F */
    public static void m3204F(Object obj, long j10, boolean z10) {
        m3207I(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: G */
    public static void m3205G(Object obj, long j10, boolean z10) {
        m3208J(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: H */
    public static void m3206H(byte[] bArr, long j10, byte b10) {
        f2662e.mo3247k(bArr, f2665h + j10, b10);
    }

    /* JADX INFO: renamed from: I */
    public static void m3207I(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM3238w = m3238w(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        m3211M(obj, j11, ((255 & b10) << i10) | (iM3238w & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: J */
    public static void m3208J(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m3211M(obj, j11, ((255 & b10) << i10) | (m3238w(obj, j11) & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: K */
    public static void m3209K(Object obj, long j10, double d10) {
        f2662e.mo3248l(obj, j10, d10);
    }

    /* JADX INFO: renamed from: L */
    public static void m3210L(Object obj, long j10, float f10) {
        f2662e.mo3249m(obj, j10, f10);
    }

    /* JADX INFO: renamed from: M */
    public static void m3211M(Object obj, long j10, int i10) {
        f2662e.m3258n(obj, j10, i10);
    }

    /* JADX INFO: renamed from: N */
    public static void m3212N(Object obj, long j10, long j11) {
        f2662e.m3259o(obj, j10, j11);
    }

    /* JADX INFO: renamed from: O */
    public static void m3213O(Object obj, long j10, Object obj2) {
        f2662e.m3260p(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: P */
    public static boolean m3214P() {
        e eVar = f2662e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo3251q();
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m3215Q() {
        e eVar = f2662e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo3250r();
    }

    /* JADX INFO: renamed from: i */
    public static <T> T m3224i(Class<T> cls) {
        try {
            return (T) f2658a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m3225j(Class<?> cls) {
        if (f2664g) {
            return f2662e.m3252a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public static int m3226k(Class<?> cls) {
        if (f2664g) {
            return f2662e.m3253b(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    public static Field m3227l() {
        Field fieldM3229n;
        if (C0601d.m2609c() && (fieldM3229n = m3229n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM3229n;
        }
        Field fieldM3229n2 = m3229n(Buffer.class, "address");
        if (fieldM3229n2 == null || fieldM3229n2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM3229n2;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m3228m(Class<?> cls) {
        if (!C0601d.m2609c()) {
            return false;
        }
        try {
            Class<?> cls2 = f2659b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    public static Field m3229n(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public static long m3230o(Field field) {
        e eVar;
        if (field == null || (eVar = f2662e) == null) {
            return -1L;
        }
        return eVar.m3257i(field);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m3231p(Object obj, long j10) {
        return f2662e.mo3243c(obj, j10);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m3232q(Object obj, long j10) {
        return m3234s(obj, j10) != 0;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m3233r(Object obj, long j10) {
        return m3235t(obj, j10) != 0;
    }

    /* JADX INFO: renamed from: s */
    public static byte m3234s(Object obj, long j10) {
        return (byte) ((m3238w(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: t */
    public static byte m3235t(Object obj, long j10) {
        return (byte) ((m3238w(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: u */
    public static double m3236u(Object obj, long j10) {
        return f2662e.mo3244d(obj, j10);
    }

    /* JADX INFO: renamed from: v */
    public static float m3237v(Object obj, long j10) {
        return f2662e.mo3245e(obj, j10);
    }

    /* JADX INFO: renamed from: w */
    public static int m3238w(Object obj, long j10) {
        return f2662e.m3254f(obj, j10);
    }

    /* JADX INFO: renamed from: x */
    public static long m3239x(Object obj, long j10) {
        return f2662e.m3255g(obj, j10);
    }

    /* JADX INFO: renamed from: y */
    public static e m3240y() {
        Unsafe unsafe = f2658a;
        if (unsafe == null) {
            return null;
        }
        if (!C0601d.m2609c()) {
            return new d(unsafe);
        }
        if (f2660c) {
            return new c(unsafe);
        }
        if (f2661d) {
            return new b(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static Object m3241z(Object obj, long j10) {
        return f2662e.m3256h(obj, j10);
    }
}
