package pf;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: pf.b */
/* JADX INFO: loaded from: classes2.dex */
public class ThreadFactoryC10022b implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    public static final ThreadFactory f37726e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a */
    public final AtomicLong f37727a = new AtomicLong();

    /* JADX INFO: renamed from: b */
    public final String f37728b;

    /* JADX INFO: renamed from: c */
    public final int f37729c;

    /* JADX INFO: renamed from: d */
    public final StrictMode.ThreadPolicy f37730d;

    public ThreadFactoryC10022b(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.f37728b = str;
        this.f37729c = i10;
        this.f37730d = threadPolicy;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m40083a(ThreadFactoryC10022b threadFactoryC10022b, Runnable runnable) {
        Process.setThreadPriority(threadFactoryC10022b.f37729c);
        StrictMode.ThreadPolicy threadPolicy = threadFactoryC10022b.f37730d;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f37726e.newThread(new Runnable() { // from class: pf.a
            @Override // java.lang.Runnable
            public final void run() {
                ThreadFactoryC10022b.m40083a(this.f37721a, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f37728b, Long.valueOf(this.f37727a.getAndIncrement())));
        return threadNewThread;
    }
}
