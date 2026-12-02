package p524w7;

import com.android.billingclient.api.C1690b;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: w7.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC12457i0 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final ThreadFactory f45749a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f45750b;

    public ThreadFactoryC12457i0(C1690b c1690b) {
        Objects.requireNonNull(c1690b);
        this.f45749a = Executors.defaultThreadFactory();
        this.f45750b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger = this.f45750b;
        Thread threadNewThread = this.f45749a.newThread(runnable);
        threadNewThread.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
        return threadNewThread;
    }
}
