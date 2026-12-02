package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.wd */
/* JADX INFO: loaded from: classes.dex */
public final class C2245wd {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f8978a;

    /* JADX INFO: renamed from: b */
    public static final Class f8979b;

    /* JADX INFO: renamed from: c */
    public static final boolean f8980c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC2227vd f8981d;

    /* JADX INFO: renamed from: e */
    public static final boolean f8982e;

    /* JADX INFO: renamed from: f */
    public static final boolean f8983f;

    /* JADX INFO: renamed from: g */
    public static final long f8984g;

    /* JADX INFO: renamed from: h */
    public static final boolean f8985h;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z10;
        boolean z11;
        AbstractC2227vd abstractC2227vd;
        Unsafe unsafeM11408v = m11408v();
        f8978a = unsafeM11408v;
        int i10 = C2277y9.f9027a;
        f8979b = Memory.class;
        Class cls = Long.TYPE;
        boolean zM11409w = m11409w(cls);
        f8980c = zM11409w;
        Class cls2 = Integer.TYPE;
        boolean zM11409w2 = m11409w(cls2);
        AbstractC2227vd c2191td = null;
        if (unsafeM11408v != null) {
            if (zM11409w) {
                c2191td = new C2209ud(unsafeM11408v);
            } else if (zM11409w2) {
                c2191td = new C2191td(unsafeM11408v);
            }
        }
        f8981d = c2191td;
        if (c2191td == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = c2191td.f8960a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (m11388b() == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th2) {
                m11385D(th2);
            }
        }
        f8982e = z10;
        AbstractC2227vd abstractC2227vd2 = f8981d;
        if (abstractC2227vd2 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = abstractC2227vd2.f8960a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z11 = true;
            } catch (Throwable th3) {
                m11385D(th3);
                z11 = false;
            }
        }
        f8983f = z11;
        f8984g = m11386E(byte[].class);
        m11386E(boolean[].class);
        m11387a(boolean[].class);
        m11386E(int[].class);
        m11387a(int[].class);
        m11386E(long[].class);
        m11387a(long[].class);
        m11386E(float[].class);
        m11387a(float[].class);
        m11386E(double[].class);
        m11387a(double[].class);
        m11386E(Object[].class);
        m11387a(Object[].class);
        Field fieldM11388b = m11388b();
        if (fieldM11388b != null && (abstractC2227vd = f8981d) != null) {
            abstractC2227vd.f8960a.objectFieldOffset(fieldM11388b);
        }
        f8985h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ boolean m11382A(Object obj, long j10) {
        return ((byte) ((f8981d.f8960a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m11385D(Throwable th2) {
        Logger.getLogger(C2245wd.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
    }

    /* JADX INFO: renamed from: E */
    public static int m11386E(Class cls) {
        if (f8983f) {
            return f8981d.f8960a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static int m11387a(Class cls) {
        if (f8983f) {
            return f8981d.f8960a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static Field m11388b() {
        int i10 = C2277y9.f9027a;
        Field fieldM11389c = m11389c(Buffer.class, "effectiveDirectAddress");
        if (fieldM11389c != null) {
            return fieldM11389c;
        }
        Field fieldM11389c2 = m11389c(Buffer.class, "address");
        if (fieldM11389c2 == null || fieldM11389c2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM11389c2;
    }

    /* JADX INFO: renamed from: c */
    public static Field m11389c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m11390d(Object obj, long j10, byte b) {
        Unsafe unsafe = f8981d.f8960a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b) << i11) | (i10 & (~(255 << i11))));
    }

    /* JADX INFO: renamed from: e */
    public static void m11391e(Object obj, long j10, byte b) {
        Unsafe unsafe = f8981d.f8960a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b) << i10) | (unsafe.getInt(obj, j11) & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m11392f() {
        return f8983f;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m11393g() {
        return f8982e;
    }

    /* JADX INFO: renamed from: h */
    public static Object m11394h(Class cls) {
        try {
            return f8978a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m11395i(Object obj, long j10) {
        return f8981d.f8960a.getInt(obj, j10);
    }

    /* JADX INFO: renamed from: j */
    public static void m11396j(Object obj, long j10, int i10) {
        f8981d.f8960a.putInt(obj, j10, i10);
    }

    /* JADX INFO: renamed from: k */
    public static long m11397k(Object obj, long j10) {
        return f8981d.f8960a.getLong(obj, j10);
    }

    /* JADX INFO: renamed from: l */
    public static void m11398l(Object obj, long j10, long j11) {
        f8981d.f8960a.putLong(obj, j10, j11);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m11399m(Object obj, long j10) {
        return f8981d.mo11216b(obj, j10);
    }

    /* JADX INFO: renamed from: n */
    public static void m11400n(Object obj, long j10, boolean z10) {
        f8981d.mo11217c(obj, j10, z10);
    }

    /* JADX INFO: renamed from: o */
    public static float m11401o(Object obj, long j10) {
        return f8981d.mo11218d(obj, j10);
    }

    /* JADX INFO: renamed from: p */
    public static void m11402p(Object obj, long j10, float f10) {
        f8981d.mo11219e(obj, j10, f10);
    }

    /* JADX INFO: renamed from: q */
    public static double m11403q(Object obj, long j10) {
        return f8981d.mo11220f(obj, j10);
    }

    /* JADX INFO: renamed from: r */
    public static void m11404r(Object obj, long j10, double d10) {
        f8981d.mo11221g(obj, j10, d10);
    }

    /* JADX INFO: renamed from: s */
    public static Object m11405s(Object obj, long j10) {
        return f8981d.f8960a.getObject(obj, j10);
    }

    /* JADX INFO: renamed from: t */
    public static void m11406t(Object obj, long j10, Object obj2) {
        f8981d.f8960a.putObject(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: u */
    public static void m11407u(byte[] bArr, long j10, byte b) {
        f8981d.mo11215a(bArr, f8984g + j10, b);
    }

    /* JADX INFO: renamed from: v */
    public static Unsafe m11408v() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C2173sd());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static boolean m11409w(Class cls) {
        int i10 = C2277y9.f9027a;
        try {
            Class cls2 = f8979b;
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

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ boolean m11412z(Object obj, long j10) {
        return ((byte) ((f8981d.f8960a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }
}
