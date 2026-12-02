package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2314a7 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f9085a;

    /* JADX INFO: renamed from: b */
    public static final Class f9086b;

    /* JADX INFO: renamed from: c */
    public static final boolean f9087c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC2588z6 f9088d;

    /* JADX INFO: renamed from: e */
    public static final boolean f9089e;

    /* JADX INFO: renamed from: f */
    public static final long f9090f;

    /* JADX INFO: renamed from: g */
    public static final boolean f9091g;

    static {
        boolean z10;
        AbstractC2588z6 abstractC2588z6;
        Unsafe unsafeM11626k = m11626k();
        f9085a = unsafeM11626k;
        int i10 = C2354e3.f9126a;
        f9086b = Memory.class;
        Class cls = Long.TYPE;
        boolean zM11641z = m11641z(cls);
        f9087c = zM11641z;
        Class cls2 = Integer.TYPE;
        boolean zM11641z2 = m11641z(cls2);
        AbstractC2588z6 c2566x6 = null;
        if (unsafeM11626k != null) {
            if (zM11641z) {
                c2566x6 = new C2577y6(unsafeM11626k);
            } else if (zM11641z2) {
                c2566x6 = new C2566x6(unsafeM11626k);
            }
        }
        f9088d = c2566x6;
        if (c2566x6 != null) {
            try {
                Class<?> cls3 = c2566x6.f9604a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                m11616a();
            } catch (Throwable th2) {
                m11627l(th2);
            }
        }
        AbstractC2588z6 abstractC2588z7 = f9088d;
        if (abstractC2588z7 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = abstractC2588z7.f9604a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z10 = true;
            } catch (Throwable th3) {
                m11627l(th3);
                z10 = false;
            }
        }
        f9089e = z10;
        f9090f = m11614C(byte[].class);
        m11614C(boolean[].class);
        m11615D(boolean[].class);
        m11614C(int[].class);
        m11615D(int[].class);
        m11614C(long[].class);
        m11615D(long[].class);
        m11614C(float[].class);
        m11615D(float[].class);
        m11614C(double[].class);
        m11615D(double[].class);
        m11614C(Object[].class);
        m11615D(Object[].class);
        Field fieldM11616a = m11616a();
        if (fieldM11616a != null && (abstractC2588z6 = f9088d) != null) {
            abstractC2588z6.f9604a.objectFieldOffset(fieldM11616a);
        }
        f9091g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m11612A(Object obj, long j10) {
        return f9088d.mo12211g(obj, j10);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m11613B() {
        return f9089e;
    }

    /* JADX INFO: renamed from: C */
    public static int m11614C(Class cls) {
        if (f9089e) {
            return f9088d.f9604a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: D */
    public static int m11615D(Class cls) {
        if (f9089e) {
            return f9088d.f9604a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static Field m11616a() {
        int i10 = C2354e3.f9126a;
        Field fieldM11617b = m11617b(Buffer.class, "effectiveDirectAddress");
        if (fieldM11617b != null) {
            return fieldM11617b;
        }
        Field fieldM11617b2 = m11617b(Buffer.class, "address");
        if (fieldM11617b2 == null || fieldM11617b2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM11617b2;
    }

    /* JADX INFO: renamed from: b */
    public static Field m11617b(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m11618c(Object obj, long j10, byte b) {
        Unsafe unsafe = f9088d.f9604a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b) << i11) | (i10 & (~(255 << i11))));
    }

    /* JADX INFO: renamed from: d */
    public static void m11619d(Object obj, long j10, byte b) {
        Unsafe unsafe = f9088d.f9604a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b) << i10) | (unsafe.getInt(obj, j11) & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: e */
    public static double m11620e(Object obj, long j10) {
        return f9088d.mo12205a(obj, j10);
    }

    /* JADX INFO: renamed from: f */
    public static float m11621f(Object obj, long j10) {
        return f9088d.mo12206b(obj, j10);
    }

    /* JADX INFO: renamed from: g */
    public static int m11622g(Object obj, long j10) {
        return f9088d.f9604a.getInt(obj, j10);
    }

    /* JADX INFO: renamed from: h */
    public static long m11623h(Object obj, long j10) {
        return f9088d.f9604a.getLong(obj, j10);
    }

    /* JADX INFO: renamed from: i */
    public static Object m11624i(Class cls) {
        try {
            return f9085a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object m11625j(Object obj, long j10) {
        return f9088d.f9604a.getObject(obj, j10);
    }

    /* JADX INFO: renamed from: k */
    public static Unsafe m11626k() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new C2555w6());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(C2314a7.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* bridge */ /* synthetic */ void m11627l(Throwable th2) {
        Logger.getLogger(C2314a7.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    /* JADX INFO: renamed from: q */
    public static void m11632q(Object obj, long j10, boolean z10) {
        f9088d.mo12207c(obj, j10, z10);
    }

    /* JADX INFO: renamed from: r */
    public static void m11633r(byte[] bArr, long j10, byte b) {
        f9088d.mo12208d(bArr, f9090f + j10, b);
    }

    /* JADX INFO: renamed from: s */
    public static void m11634s(Object obj, long j10, double d10) {
        f9088d.mo12209e(obj, j10, d10);
    }

    /* JADX INFO: renamed from: t */
    public static void m11635t(Object obj, long j10, float f10) {
        f9088d.mo12210f(obj, j10, f10);
    }

    /* JADX INFO: renamed from: u */
    public static void m11636u(Object obj, long j10, int i10) {
        f9088d.f9604a.putInt(obj, j10, i10);
    }

    /* JADX INFO: renamed from: v */
    public static void m11637v(Object obj, long j10, long j11) {
        f9088d.f9604a.putLong(obj, j10, j11);
    }

    /* JADX INFO: renamed from: w */
    public static void m11638w(Object obj, long j10, Object obj2) {
        f9088d.f9604a.putObject(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: x */
    public static /* bridge */ /* synthetic */ boolean m11639x(Object obj, long j10) {
        return ((byte) ((f9088d.f9604a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: y */
    public static /* bridge */ /* synthetic */ boolean m11640y(Object obj, long j10) {
        return ((byte) ((f9088d.f9604a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m11641z(Class cls) {
        int i10 = C2354e3.f9126a;
        try {
            Class cls2 = f9086b;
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
}
