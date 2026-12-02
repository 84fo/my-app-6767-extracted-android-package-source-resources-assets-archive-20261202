package com.google.android.gms.internal.play_billing;

import com.github.luben.zstd.BuildConfig;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2506s1<V> extends AbstractC2463o2 implements InterfaceFutureC2397i2<V> {

    /* JADX INFO: renamed from: d */
    public static final Object f9390d = new Object();

    /* JADX INFO: renamed from: e */
    public static final C2386h2 f9391e = new C2386h2(AbstractC2440m1.class);

    /* JADX INFO: renamed from: f */
    public static final boolean f9392f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC2451n1 f9393g;

    /* JADX INFO: renamed from: a */
    public volatile Object f9394a;

    /* JADX INFO: renamed from: b */
    public volatile C2418k1 f9395b;

    /* JADX INFO: renamed from: c */
    public volatile C2495r1 f9396c;

    static {
        boolean z10;
        Throwable th2;
        Throwable th3;
        AbstractC2451n1 c2473p1;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f9392f = z10;
        String property = System.getProperty("java.runtime.name", BuildConfig.FLAVOR);
        C2550w1 c2550w1 = null;
        if (property == null || property.contains("Android")) {
            try {
                c2473p1 = new C2484q1(c2550w1);
            } catch (Error | Exception e10) {
                try {
                    c2473p1 = new C2462o1(c2550w1);
                    th2 = null;
                    th3 = e10;
                } catch (Error | Exception e11) {
                    th2 = e11;
                    th3 = e10;
                    c2473p1 = new C2473p1(c2550w1);
                }
            }
        } else {
            try {
                c2473p1 = new C2462o1(c2550w1);
            } catch (NoClassDefFoundError unused2) {
                c2473p1 = new C2473p1(c2550w1);
            }
        }
        th2 = null;
        th3 = null;
        f9393g = c2473p1;
        if (th2 != null) {
            C2386h2 c2386h2 = f9391e;
            Logger loggerM11822a = c2386h2.m11822a();
            Level level = Level.SEVERE;
            loggerM11822a.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th3);
            c2386h2.m11822a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m12089k(AbstractC2506s1 abstractC2506s1, Object obj, Object obj2) {
        return f9393g.mo11987f(abstractC2506s1, obj, obj2);
    }

    /* JADX INFO: renamed from: d */
    public final void m12090d(C2495r1 c2495r1) {
        c2495r1.f9381a = null;
        while (true) {
            C2495r1 c2495r2 = this.f9396c;
            if (c2495r2 != C2495r1.f9380c) {
                C2495r1 c2495r3 = null;
                while (c2495r2 != null) {
                    C2495r1 c2495r4 = c2495r2.f9382b;
                    if (c2495r2.f9381a != null) {
                        c2495r3 = c2495r2;
                    } else if (c2495r3 != null) {
                        c2495r3.f9382b = c2495r4;
                        if (c2495r3.f9381a == null) {
                        }
                    } else if (!f9393g.mo11988g(this, c2495r2, c2495r4)) {
                    }
                    c2495r2 = c2495r4;
                }
                return;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: e */
    public final C2418k1 m12091e(C2418k1 c2418k1) {
        return f9393g.mo11982a(this, c2418k1);
    }

    /* JADX INFO: renamed from: f */
    public final Object m12092f() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f9394a;
        if ((obj2 != null) && AbstractC2440m1.m11951q(obj2)) {
            return AbstractC2440m1.m11949m(obj2);
        }
        C2495r1 c2495r1 = this.f9396c;
        if (c2495r1 != C2495r1.f9380c) {
            C2495r1 c2495r2 = new C2495r1();
            do {
                AbstractC2451n1 abstractC2451n1 = f9393g;
                abstractC2451n1.mo11984c(c2495r2, c2495r1);
                if (abstractC2451n1.mo11988g(this, c2495r1, c2495r2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m12090d(c2495r2);
                            throw new InterruptedException();
                        }
                        obj = this.f9394a;
                    } while (!((obj != null) & AbstractC2440m1.m11951q(obj)));
                    return AbstractC2440m1.m11949m(obj);
                }
                c2495r1 = this.f9396c;
            } while (c2495r1 != C2495r1.f9380c);
        }
        Object obj3 = this.f9394a;
        Objects.requireNonNull(obj3);
        return AbstractC2440m1.m11949m(obj3);
    }

    /* JADX INFO: renamed from: g */
    public final Object m12093g(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f9394a;
        boolean z10 = true;
        if ((obj != null) && AbstractC2440m1.m11951q(obj)) {
            return AbstractC2440m1.m11949m(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C2495r1 c2495r1 = this.f9396c;
            if (c2495r1 != C2495r1.f9380c) {
                C2495r1 c2495r2 = new C2495r1();
                while (true) {
                    AbstractC2451n1 abstractC2451n1 = f9393g;
                    abstractC2451n1.mo11984c(c2495r2, c2495r1);
                    if (abstractC2451n1.mo11988g(this, c2495r1, c2495r2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m12090d(c2495r2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f9394a;
                            if ((obj2 != null) && AbstractC2440m1.m11951q(obj2)) {
                                return AbstractC2440m1.m11949m(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m12090d(c2495r2);
                        break;
                    }
                    c2495r1 = this.f9396c;
                    if (c2495r1 == C2495r1.f9380c) {
                    }
                }
            }
            Object obj3 = this.f9394a;
            Objects.requireNonNull(obj3);
            return AbstractC2440m1.m11949m(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f9394a;
            if ((obj4 != null) && AbstractC2440m1.m11951q(obj4)) {
                return AbstractC2440m1.m11949m(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            if (jConvert != 0 && nanos2 <= 1000) {
                z10 = false;
            }
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z10) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z10) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(strConcat + " for " + string);
    }

    /* JADX INFO: renamed from: i */
    public final void m12094i() {
        for (C2495r1 c2495r1Mo11983b = f9393g.mo11983b(this, C2495r1.f9380c); c2495r1Mo11983b != null; c2495r1Mo11983b = c2495r1Mo11983b.f9382b) {
            Thread thread = c2495r1Mo11983b.f9381a;
            if (thread != null) {
                c2495r1Mo11983b.f9381a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12095j(C2418k1 c2418k1, C2418k1 c2418k2) {
        return f9393g.mo11986e(this, c2418k1, c2418k2);
    }
}
