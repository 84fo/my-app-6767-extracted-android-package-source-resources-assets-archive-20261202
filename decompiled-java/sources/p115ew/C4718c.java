package p115ew;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\b\u0016\u0018\u0000 !2\u00020\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R$\u0010 \u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006$"}, m29992d2 = {"Lew/c;", "Lew/m0;", "<init>", "()V", BuildConfig.FLAVOR, "s", BuildConfig.FLAVOR, "t", "()Z", BuildConfig.FLAVOR, "now", "w", "(J)J", "x", "(J)V", "z", "Ljava/io/IOException;", "cause", "p", "(Ljava/io/IOException;)Ljava/io/IOException;", "v", BuildConfig.FLAVOR, "f", "I", "state", "g", "index", "value", "h", "J", "u", "()J", "timeoutAt", "i", "b", "a", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C4718c extends C4739m0 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    @NotNull
    public static final C4721d0 f18987j = new C4721d0();

    /* JADX INFO: renamed from: k */
    @Nullable
    public static C4718c f18988k;

    /* JADX INFO: renamed from: l */
    @NotNull
    public static final ReentrantLock f18989l;

    /* JADX INFO: renamed from: m */
    @NotNull
    public static final Condition f18990m;

    /* JADX INFO: renamed from: n */
    public static final long f18991n;

    /* JADX INFO: renamed from: o */
    public static final long f18992o;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int state;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int index = -1;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long timeoutAt;

    /* JADX INFO: renamed from: ew.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\nR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010'\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010(\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010 ¨\u0006)"}, m29992d2 = {"Lew/c$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lew/c;", "b", "()Lew/c;", "node", BuildConfig.FLAVOR, "g", "(Lew/c;)V", "Lew/d0;", "queue", "Lew/d0;", "f", "()Lew/d0;", "idleSentinel", "Lew/c;", "d", "h", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "e", "()Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/util/concurrent/locks/Condition;", "c", "()Ljava/util/concurrent/locks/Condition;", BuildConfig.FLAVOR, "TIMEOUT_WRITE_SIZE", "I", BuildConfig.FLAVOR, "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "STATE_IDLE", "STATE_IN_QUEUE", "STATE_TIMED_OUT", "STATE_CANCELED", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final C4718c m22344b() throws InterruptedException {
            C4718c c4718cM22354b = m22348f().m22354b();
            if (c4718cM22354b == null) {
                long jNanoTime = System.nanoTime();
                m22345c().await(C4718c.f18991n, TimeUnit.MILLISECONDS);
                if (m22348f().m22354b() != null || System.nanoTime() - jNanoTime < C4718c.f18992o) {
                    return null;
                }
                return m22346d();
            }
            long jM22340w = c4718cM22354b.m22340w(System.nanoTime());
            if (jM22340w > 0) {
                m22345c().await(jM22340w, TimeUnit.NANOSECONDS);
                return null;
            }
            m22348f().m22357e(c4718cM22354b);
            c4718cM22354b.state = 2;
            return c4718cM22354b;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final Condition m22345c() {
            return C4718c.f18990m;
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final C4718c m22346d() {
            return C4718c.f18988k;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final ReentrantLock m22347e() {
            return C4718c.f18989l;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C4721d0 m22348f() {
            return C4718c.f18987j;
        }

        /* JADX INFO: renamed from: g */
        public final void m22349g(C4718c node) {
            if (m22346d() == null) {
                m22350h(new C4718c());
                new b().start();
            }
            C4718c.m22334y(node, 0L, 1, null);
            m22348f().m22353a(node);
            if (node.index == 1) {
                m22345c().signal();
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m22350h(@Nullable C4718c c4718c) {
            C4718c.f18988k = c4718c;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: ew.c$b */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m29992d2 = {"Lew/c$b;", "Ljava/lang/Thread;", "<init>", "()V", BuildConfig.FLAVOR, "run", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockM22347e = C4718c.INSTANCE.m22347e();
                    reentrantLockM22347e.lock();
                    try {
                        C4718c c4718cM22344b = C4718c.INSTANCE.m22344b();
                        if (c4718cM22344b == C4718c.INSTANCE.m22346d()) {
                            C4718c.INSTANCE.m22350h(null);
                            reentrantLockM22347e.unlock();
                            return;
                        } else {
                            Unit unit = Unit.f28062a;
                            reentrantLockM22347e.unlock();
                            if (c4718cM22344b != null) {
                                c4718cM22344b.mo22342z();
                            }
                        }
                    } catch (Throwable th2) {
                        reentrantLockM22347e.unlock();
                        throw th2;
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f18989l = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        f18990m = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f18991n = millis;
        f18992o = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m22334y(C4718c c4718c, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTimeoutAt");
        }
        if ((i10 & 1) != 0) {
            j10 = System.nanoTime();
        }
        c4718c.m22341x(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public final IOException m22335p(@Nullable IOException cause) {
        return mo22339v(cause);
    }

    /* JADX INFO: renamed from: s */
    public final void m22336s() {
        long timeoutNanos = getTimeoutNanos();
        boolean hasDeadline = getHasDeadline();
        if (timeoutNanos != 0 || hasDeadline) {
            ReentrantLock reentrantLock = f18989l;
            reentrantLock.lock();
            try {
                if (this.state != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.state = 1;
                INSTANCE.m22349g(this);
                Unit unit = Unit.f28062a;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m22337t() {
        ReentrantLock reentrantLock = f18989l;
        reentrantLock.lock();
        try {
            int i10 = this.state;
            this.state = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            f18987j.m22357e(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final long getTimeoutAt() {
        return this.timeoutAt;
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public IOException mo22339v(@Nullable IOException cause) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: w */
    public final long m22340w(long now) {
        return this.timeoutAt - now;
    }

    /* JADX INFO: renamed from: x */
    public final void m22341x(long now) {
        long timeoutNanos = getTimeoutNanos();
        boolean hasDeadline = getHasDeadline();
        if (getTimeoutNanos() != 0 && getHasDeadline()) {
            this.timeoutAt = now + Math.min(timeoutNanos, mo22526c() - now);
        } else if (timeoutNanos != 0) {
            this.timeoutAt = now + timeoutNanos;
        } else {
            if (!hasDeadline) {
                throw new AssertionError();
            }
            this.timeoutAt = mo22526c();
        }
    }

    /* JADX INFO: renamed from: z */
    public void mo22342z() {
    }
}
