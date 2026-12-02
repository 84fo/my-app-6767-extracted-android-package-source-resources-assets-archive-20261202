package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2484q1 extends AbstractC2451n1 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f9366a;

    /* JADX INFO: renamed from: b */
    public static final long f9367b;

    /* JADX INFO: renamed from: c */
    public static final long f9368c;

    /* JADX INFO: renamed from: d */
    public static final long f9369d;

    /* JADX INFO: renamed from: e */
    public static final long f9370e;

    /* JADX INFO: renamed from: f */
    public static final long f9371f;

    static {
        Unsafe unsafeM12061h;
        try {
            try {
                unsafeM12061h = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeM12061h = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.v1
                        @Override // java.security.PrivilegedExceptionAction
                        public final Object run() {
                            return C2484q1.m12061h();
                        }
                    });
                } catch (Exception unused2) {
                    unsafeM12061h = m12061h();
                    Unsafe unsafe = unsafeM12061h;
                }
            }
            try {
                f9368c = unsafeM12061h.objectFieldOffset(AbstractC2506s1.class.getDeclaredField("c"));
                f9367b = unsafeM12061h.objectFieldOffset(AbstractC2506s1.class.getDeclaredField("b"));
                f9369d = unsafeM12061h.objectFieldOffset(AbstractC2506s1.class.getDeclaredField("a"));
                f9370e = unsafeM12061h.objectFieldOffset(C2495r1.class.getDeclaredField("a"));
                f9371f = unsafeM12061h.objectFieldOffset(C2495r1.class.getDeclaredField("b"));
                f9366a = unsafeM12061h;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11);
        }
    }

    public /* synthetic */ C2484q1(C2550w1 c2550w1) {
        super(null);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Unsafe m12061h() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: a */
    public final C2418k1 mo11982a(AbstractC2506s1 abstractC2506s1, C2418k1 c2418k1) {
        C2418k1 c2418k2;
        do {
            c2418k2 = abstractC2506s1.f9395b;
            if (c2418k1 == c2418k2) {
                break;
            }
        } while (!mo11986e(abstractC2506s1, c2418k2, c2418k1));
        return c2418k2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: b */
    public final C2495r1 mo11983b(AbstractC2506s1 abstractC2506s1, C2495r1 c2495r1) {
        C2495r1 c2495r2;
        do {
            c2495r2 = abstractC2506s1.f9396c;
            if (c2495r1 == c2495r2) {
                break;
            }
        } while (!mo11988g(abstractC2506s1, c2495r2, c2495r1));
        return c2495r2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: c */
    public final void mo11984c(C2495r1 c2495r1, C2495r1 c2495r2) {
        f9366a.putObject(c2495r1, f9371f, c2495r2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: d */
    public final void mo11985d(C2495r1 c2495r1, Thread thread) {
        f9366a.putObject(c2495r1, f9370e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: e */
    public final boolean mo11986e(AbstractC2506s1 abstractC2506s1, C2418k1 c2418k1, C2418k1 c2418k2) {
        return C2528u1.m12143a(f9366a, abstractC2506s1, f9367b, c2418k1, c2418k2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: f */
    public final boolean mo11987f(AbstractC2506s1 abstractC2506s1, Object obj, Object obj2) {
        return C2528u1.m12143a(f9366a, abstractC2506s1, f9369d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2451n1
    /* JADX INFO: renamed from: g */
    public final boolean mo11988g(AbstractC2506s1 abstractC2506s1, C2495r1 c2495r1, C2495r1 c2495r2) {
        return C2528u1.m12143a(f9366a, abstractC2506s1, f9368c, c2495r1, c2495r2);
    }
}
