package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2814q1 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f11036a = m14426D();

    /* JADX INFO: renamed from: b */
    public static final Class<?> f11037b = C2773d.m13774b();

    /* JADX INFO: renamed from: c */
    public static final boolean f11038c = m14457o(Long.TYPE);

    /* JADX INFO: renamed from: d */
    public static final boolean f11039d = m14457o(Integer.TYPE);

    /* JADX INFO: renamed from: e */
    public static final e f11040e = m14424B();

    /* JADX INFO: renamed from: f */
    public static final boolean f11041f = m14442T();

    /* JADX INFO: renamed from: g */
    public static final boolean f11042g = m14441S();

    /* JADX INFO: renamed from: h */
    public static final long f11043h;

    /* JADX INFO: renamed from: i */
    public static final long f11044i;

    /* JADX INFO: renamed from: j */
    public static final long f11045j;

    /* JADX INFO: renamed from: k */
    public static final long f11046k;

    /* JADX INFO: renamed from: l */
    public static final long f11047l;

    /* JADX INFO: renamed from: m */
    public static final long f11048m;

    /* JADX INFO: renamed from: n */
    public static final long f11049n;

    /* JADX INFO: renamed from: o */
    public static final long f11050o;

    /* JADX INFO: renamed from: p */
    public static final long f11051p;

    /* JADX INFO: renamed from: q */
    public static final long f11052q;

    /* JADX INFO: renamed from: r */
    public static final long f11053r;

    /* JADX INFO: renamed from: s */
    public static final long f11054s;

    /* JADX INFO: renamed from: t */
    public static final long f11055t;

    /* JADX INFO: renamed from: u */
    public static final long f11056u;

    /* JADX INFO: renamed from: v */
    public static final int f11057v;

    /* JADX INFO: renamed from: w */
    public static final boolean f11058w;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q1$a */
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

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q1$b */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: c */
        public boolean mo14470c(Object obj, long j10) {
            return C2814q1.f11058w ? C2814q1.m14461s(obj, j10) : C2814q1.m14462t(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: d */
        public byte mo14471d(Object obj, long j10) {
            return C2814q1.f11058w ? C2814q1.m14464v(obj, j10) : C2814q1.m14465w(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: e */
        public double mo14472e(Object obj, long j10) {
            return Double.longBitsToDouble(m14483h(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: f */
        public float mo14473f(Object obj, long j10) {
            return Float.intBitsToFloat(m14482g(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: k */
        public void mo14474k(Object obj, long j10, boolean z10) {
            if (C2814q1.f11058w) {
                C2814q1.m14431I(obj, j10, z10);
            } else {
                C2814q1.m14432J(obj, j10, z10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: l */
        public void mo14475l(Object obj, long j10, byte b) {
            if (C2814q1.f11058w) {
                C2814q1.m14434L(obj, j10, b);
            } else {
                C2814q1.m14435M(obj, j10, b);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: m */
        public void mo14476m(Object obj, long j10, double d10) {
            m14487p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: n */
        public void mo14477n(Object obj, long j10, float f10) {
            m14486o(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: s */
        public boolean mo14478s() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q1$c */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: c */
        public boolean mo14470c(Object obj, long j10) {
            return C2814q1.f11058w ? C2814q1.m14461s(obj, j10) : C2814q1.m14462t(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: d */
        public byte mo14471d(Object obj, long j10) {
            return C2814q1.f11058w ? C2814q1.m14464v(obj, j10) : C2814q1.m14465w(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: e */
        public double mo14472e(Object obj, long j10) {
            return Double.longBitsToDouble(m14483h(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: f */
        public float mo14473f(Object obj, long j10) {
            return Float.intBitsToFloat(m14482g(obj, j10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: k */
        public void mo14474k(Object obj, long j10, boolean z10) {
            if (C2814q1.f11058w) {
                C2814q1.m14431I(obj, j10, z10);
            } else {
                C2814q1.m14432J(obj, j10, z10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: l */
        public void mo14475l(Object obj, long j10, byte b) {
            if (C2814q1.f11058w) {
                C2814q1.m14434L(obj, j10, b);
            } else {
                C2814q1.m14435M(obj, j10, b);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: m */
        public void mo14476m(Object obj, long j10, double d10) {
            m14487p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: n */
        public void mo14477n(Object obj, long j10, float f10) {
            m14486o(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: s */
        public boolean mo14478s() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q1$d */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: c */
        public boolean mo14470c(Object obj, long j10) {
            return this.f11059a.getBoolean(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: d */
        public byte mo14471d(Object obj, long j10) {
            return this.f11059a.getByte(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: e */
        public double mo14472e(Object obj, long j10) {
            return this.f11059a.getDouble(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: f */
        public float mo14473f(Object obj, long j10) {
            return this.f11059a.getFloat(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: k */
        public void mo14474k(Object obj, long j10, boolean z10) {
            this.f11059a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: l */
        public void mo14475l(Object obj, long j10, byte b) {
            this.f11059a.putByte(obj, j10, b);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: m */
        public void mo14476m(Object obj, long j10, double d10) {
            this.f11059a.putDouble(obj, j10, d10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: n */
        public void mo14477n(Object obj, long j10, float f10) {
            this.f11059a.putFloat(obj, j10, f10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: r */
        public boolean mo14479r() {
            if (!super.mo14479r()) {
                return false;
            }
            try {
                Class<?> cls = this.f11059a.getClass();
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
                C2814q1.m14429G(th2);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2814q1.e
        /* JADX INFO: renamed from: s */
        public boolean mo14478s() {
            if (!super.mo14478s()) {
                return false;
            }
            try {
                Class<?> cls = this.f11059a.getClass();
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
                C2814q1.m14429G(th2);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q1$e */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public Unsafe f11059a;

        public e(Unsafe unsafe) {
            this.f11059a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m14480a(Class<?> cls) {
            return this.f11059a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m14481b(Class<?> cls) {
            return this.f11059a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo14470c(Object obj, long j10);

        /* JADX INFO: renamed from: d */
        public abstract byte mo14471d(Object obj, long j10);

        /* JADX INFO: renamed from: e */
        public abstract double mo14472e(Object obj, long j10);

        /* JADX INFO: renamed from: f */
        public abstract float mo14473f(Object obj, long j10);

        /* JADX INFO: renamed from: g */
        public final int m14482g(Object obj, long j10) {
            return this.f11059a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: h */
        public final long m14483h(Object obj, long j10) {
            return this.f11059a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: i */
        public final Object m14484i(Object obj, long j10) {
            return this.f11059a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: j */
        public final long m14485j(Field field) {
            return this.f11059a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: k */
        public abstract void mo14474k(Object obj, long j10, boolean z10);

        /* JADX INFO: renamed from: l */
        public abstract void mo14475l(Object obj, long j10, byte b);

        /* JADX INFO: renamed from: m */
        public abstract void mo14476m(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: n */
        public abstract void mo14477n(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: o */
        public final void m14486o(Object obj, long j10, int i10) {
            this.f11059a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: p */
        public final void m14487p(Object obj, long j10, long j11) {
            this.f11059a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: q */
        public final void m14488q(Object obj, long j10, Object obj2) {
            this.f11059a.putObject(obj, j10, obj2);
        }

        /* JADX INFO: renamed from: r */
        public boolean mo14479r() {
            Unsafe unsafe = this.f11059a;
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
                C2814q1.m14429G(th2);
                return false;
            }
        }

        /* JADX INFO: renamed from: s */
        public boolean mo14478s() {
            Unsafe unsafe = this.f11059a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return C2814q1.m14456n() != null;
            } catch (Throwable th2) {
                C2814q1.m14429G(th2);
                return false;
            }
        }
    }

    static {
        long jM14454l = m14454l(byte[].class);
        f11043h = jM14454l;
        f11044i = m14454l(boolean[].class);
        f11045j = m14455m(boolean[].class);
        f11046k = m14454l(int[].class);
        f11047l = m14455m(int[].class);
        f11048m = m14454l(long[].class);
        f11049n = m14455m(long[].class);
        f11050o = m14454l(float[].class);
        f11051p = m14455m(float[].class);
        f11052q = m14454l(double[].class);
        f11053r = m14455m(double[].class);
        f11054s = m14454l(Object[].class);
        f11055t = m14455m(Object[].class);
        f11056u = m14459q(m14456n());
        f11057v = (int) (jM14454l & 7);
        f11058w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    public static long m14423A(Object obj, long j10) {
        return f11040e.m14483h(obj, j10);
    }

    /* JADX INFO: renamed from: B */
    public static e m14424B() {
        Unsafe unsafe = f11036a;
        if (unsafe == null) {
            return null;
        }
        if (!C2773d.m13775c()) {
            return new d(unsafe);
        }
        if (f11038c) {
            return new c(unsafe);
        }
        if (f11039d) {
            return new b(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public static Object m14425C(Object obj, long j10) {
        return f11040e.m14484i(obj, j10);
    }

    /* JADX INFO: renamed from: D */
    public static Unsafe m14426D() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m14427E() {
        return f11042g;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m14428F() {
        return f11041f;
    }

    /* JADX INFO: renamed from: G */
    public static void m14429G(Throwable th2) {
        Logger.getLogger(C2814q1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* JADX INFO: renamed from: H */
    public static void m14430H(Object obj, long j10, boolean z10) {
        f11040e.mo14474k(obj, j10, z10);
    }

    /* JADX INFO: renamed from: I */
    public static void m14431I(Object obj, long j10, boolean z10) {
        m14434L(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: J */
    public static void m14432J(Object obj, long j10, boolean z10) {
        m14435M(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: K */
    public static void m14433K(byte[] bArr, long j10, byte b10) {
        f11040e.mo14475l(bArr, f11043h + j10, b10);
    }

    /* JADX INFO: renamed from: L */
    public static void m14434L(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM14468z = m14468z(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        m14438P(obj, j11, ((255 & b10) << i10) | (iM14468z & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: M */
    public static void m14435M(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m14438P(obj, j11, ((255 & b10) << i10) | (m14468z(obj, j11) & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: N */
    public static void m14436N(Object obj, long j10, double d10) {
        f11040e.mo14476m(obj, j10, d10);
    }

    /* JADX INFO: renamed from: O */
    public static void m14437O(Object obj, long j10, float f10) {
        f11040e.mo14477n(obj, j10, f10);
    }

    /* JADX INFO: renamed from: P */
    public static void m14438P(Object obj, long j10, int i10) {
        f11040e.m14486o(obj, j10, i10);
    }

    /* JADX INFO: renamed from: Q */
    public static void m14439Q(Object obj, long j10, long j11) {
        f11040e.m14487p(obj, j10, j11);
    }

    /* JADX INFO: renamed from: R */
    public static void m14440R(Object obj, long j10, Object obj2) {
        f11040e.m14488q(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: S */
    public static boolean m14441S() {
        e eVar = f11040e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo14479r();
    }

    /* JADX INFO: renamed from: T */
    public static boolean m14442T() {
        e eVar = f11040e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo14478s();
    }

    /* JADX INFO: renamed from: k */
    public static <T> T m14453k(Class<T> cls) {
        try {
            return (T) f11036a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m14454l(Class<?> cls) {
        if (f11042g) {
            return f11040e.m14480a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public static int m14455m(Class<?> cls) {
        if (f11042g) {
            return f11040e.m14481b(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public static Field m14456n() {
        Field fieldM14458p;
        if (C2773d.m13775c() && (fieldM14458p = m14458p(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM14458p;
        }
        Field fieldM14458p2 = m14458p(Buffer.class, "address");
        if (fieldM14458p2 == null || fieldM14458p2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM14458p2;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m14457o(Class<?> cls) {
        if (!C2773d.m13775c()) {
            return false;
        }
        try {
            Class<?> cls2 = f11037b;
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

    /* JADX INFO: renamed from: p */
    public static Field m14458p(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static long m14459q(Field field) {
        e eVar;
        if (field == null || (eVar = f11040e) == null) {
            return -1L;
        }
        return eVar.m14485j(field);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m14460r(Object obj, long j10) {
        return f11040e.mo14470c(obj, j10);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m14461s(Object obj, long j10) {
        return m14464v(obj, j10) != 0;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m14462t(Object obj, long j10) {
        return m14465w(obj, j10) != 0;
    }

    /* JADX INFO: renamed from: u */
    public static byte m14463u(byte[] bArr, long j10) {
        return f11040e.mo14471d(bArr, f11043h + j10);
    }

    /* JADX INFO: renamed from: v */
    public static byte m14464v(Object obj, long j10) {
        return (byte) ((m14468z(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: w */
    public static byte m14465w(Object obj, long j10) {
        return (byte) ((m14468z(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: x */
    public static double m14466x(Object obj, long j10) {
        return f11040e.mo14472e(obj, j10);
    }

    /* JADX INFO: renamed from: y */
    public static float m14467y(Object obj, long j10) {
        return f11040e.mo14473f(obj, j10);
    }

    /* JADX INFO: renamed from: z */
    public static int m14468z(Object obj, long j10) {
        return f11040e.m14482g(obj, j10);
    }
}
