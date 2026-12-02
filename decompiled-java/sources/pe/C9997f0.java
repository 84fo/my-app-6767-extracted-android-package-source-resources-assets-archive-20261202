package pe;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import je.C6866n;

/* JADX INFO: renamed from: pe.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9997f0 {

    /* JADX INFO: renamed from: a */
    public String f37673a = null;

    /* JADX INFO: renamed from: b */
    public Boolean f37674b = null;

    /* JADX INFO: renamed from: c */
    public Integer f37675c = null;

    /* JADX INFO: renamed from: d */
    public Thread.UncaughtExceptionHandler f37676d = null;

    /* JADX INFO: renamed from: e */
    public ThreadFactory f37677e = null;

    /* JADX INFO: renamed from: pe.f0$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ThreadFactory f37678a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f37679b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AtomicLong f37680c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Boolean f37681d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Integer f37682e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f37683f;

        public a(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool, Integer num, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f37678a = threadFactory;
            this.f37679b = str;
            this.f37680c = atomicLong;
            this.f37681d = bool;
            this.f37682e = num;
            this.f37683f = uncaughtExceptionHandler;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f37678a.newThread(runnable);
            String str = this.f37679b;
            if (str != null) {
                AtomicLong atomicLong = this.f37680c;
                Objects.requireNonNull(atomicLong);
                threadNewThread.setName(C9997f0.m40013d(str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.f37681d;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.f37682e;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f37683f;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ThreadFactory m40012c(C9997f0 c9997f0) {
        String str = c9997f0.f37673a;
        Boolean bool = c9997f0.f37674b;
        Integer num = c9997f0.f37675c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = c9997f0.f37676d;
        ThreadFactory threadFactoryDefaultThreadFactory = c9997f0.f37677e;
        if (threadFactoryDefaultThreadFactory == null) {
            threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        }
        return new a(threadFactoryDefaultThreadFactory, str, str != null ? new AtomicLong(0L) : null, bool, num, uncaughtExceptionHandler);
    }

    /* JADX INFO: renamed from: d */
    public static String m40013d(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    /* JADX INFO: renamed from: b */
    public ThreadFactory m40014b() {
        return m40012c(this);
    }

    /* JADX INFO: renamed from: e */
    public C9997f0 m40015e(boolean z10) {
        this.f37674b = Boolean.valueOf(z10);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C9997f0 m40016f(String str) {
        m40013d(str, 0);
        this.f37673a = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C9997f0 m40017g(int i10) {
        C6866n.m28861g(i10 >= 1, "Thread priority (%s) must be >= %s", i10, 1);
        C6866n.m28861g(i10 <= 10, "Thread priority (%s) must be <= %s", i10, 10);
        this.f37675c = Integer.valueOf(i10);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C9997f0 m40018h(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f37676d = (Thread.UncaughtExceptionHandler) C6866n.m28866l(uncaughtExceptionHandler);
        return this;
    }
}
