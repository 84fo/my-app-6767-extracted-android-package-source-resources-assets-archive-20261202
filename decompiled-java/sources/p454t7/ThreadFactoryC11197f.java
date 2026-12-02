package p454t7;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: t7.f */
/* JADX INFO: loaded from: classes3.dex */
public class ThreadFactoryC11197f implements ThreadFactory {

    /* JADX INFO: renamed from: d */
    public static final AtomicInteger f41482d = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    public final ThreadGroup f41483a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f41484b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    public final String f41485c;

    public ThreadFactoryC11197f() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f41483a = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f41485c = "lottie-" + f41482d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f41483a, runnable, this.f41485c + this.f41484b.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
