package p019av;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: av.u0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\n2\n\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0005R\u0014\u0010&\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010'\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\u0005R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u001d8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u001fR\u0014\u00100\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\"R\u0014\u00102\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\"¨\u00063"}, m29992d2 = {"Lav/u0;", "Lav/n1;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "task", BuildConfig.FLAVOR, "I0", "(Ljava/lang/Runnable;)V", BuildConfig.FLAVOR, "now", "Lav/n1$c;", "delayedTask", "z0", "(JLav/n1$c;)V", "shutdown", "timeMillis", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lav/i1;", "g", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lav/i1;", "run", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "g1", "Ljava/lang/Thread;", "a1", "()Ljava/lang/Thread;", BuildConfig.FLAVOR, "f1", "()Z", "Z0", "j", "J", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", BuildConfig.FLAVOR, "debugStatus", "I", "x0", "thread", "c1", "isShutDown", "e1", "isShutdownRequested", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class RunnableC1041u0 extends AbstractC1014n1 implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final RunnableC1041u0 f4436i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final long KEEP_ALIVE_NANOS;

    static {
        Long l10;
        RunnableC1041u0 runnableC1041u0 = new RunnableC1041u0();
        f4436i = runnableC1041u0;
        AbstractC1009m1.m5823h0(runnableC1041u0, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l10.longValue());
    }

    @Override // p019av.AbstractC1014n1
    /* JADX INFO: renamed from: I0 */
    public void mo5856I0(@NotNull Runnable task) {
        if (m5942c1()) {
            m5945g1();
        }
        super.mo5856I0(task);
    }

    /* JADX INFO: renamed from: Z0 */
    public final synchronized void m5940Z0() {
        if (m5943e1()) {
            debugStatus = 3;
            m5861T0();
            Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final synchronized Thread m5941a1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f4436i.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m5942c1() {
        return debugStatus == 4;
    }

    /* JADX INFO: renamed from: e1 */
    public final boolean m5943e1() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: f1 */
    public final synchronized boolean m5944f1() {
        if (m5943e1()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    @Override // p019av.AbstractC1014n1, p019av.InterfaceC1057y0
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC0989i1 mo5867g(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        return m5864W0(timeMillis, block);
    }

    /* JADX INFO: renamed from: g1 */
    public final void m5945g1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM5859R0;
        C0961c3.f4322a.m5607d(this);
        C0957c.m5595a();
        try {
            if (!m5944f1()) {
                if (zM5859R0) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo5831n0 = mo5831n0();
                if (jMo5831n0 == Long.MAX_VALUE) {
                    C0957c.m5595a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = KEEP_ALIVE_NANOS + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        if (zM5859R0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jMo5831n0 = C7285d.m30412g(jMo5831n0, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jMo5831n0 > 0) {
                    if (m5943e1()) {
                        if (zM5859R0) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        C0957c.m5595a();
                        LockSupport.parkNanos(this, jMo5831n0);
                    }
                }
            }
        } finally {
            _thread = null;
            m5940Z0();
            C0957c.m5595a();
            if (!m5859R0()) {
                getThread();
            }
        }
    }

    @Override // p019av.AbstractC1014n1, p019av.AbstractC1009m1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "DefaultExecutor";
    }

    @Override // p019av.AbstractC1018o1
    @NotNull
    /* JADX INFO: renamed from: x0 */
    public Thread getThread() {
        Thread thread = _thread;
        return thread == null ? m5941a1() : thread;
    }

    @Override // p019av.AbstractC1018o1
    /* JADX INFO: renamed from: z0 */
    public void mo5876z0(long now, @NotNull AbstractC1014n1.c delayedTask) {
        m5945g1();
    }
}
