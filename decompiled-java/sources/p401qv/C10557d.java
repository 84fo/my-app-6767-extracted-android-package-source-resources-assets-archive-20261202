package p401qv;

import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317nv.C9056n;
import p317nv.C9059q;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qv.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0003\u001e'\"B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0016\u0010-\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0016\u0010.\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0016\u0010/\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010(R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\b008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\b008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00101R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105¨\u00067"}, m29992d2 = {"Lqv/d;", BuildConfig.FLAVOR, "Lqv/d$a;", "backend", "Ljava/util/logging/Logger;", "logger", "<init>", "(Lqv/d$a;Ljava/util/logging/Logger;)V", "Lqv/c;", "taskQueue", BuildConfig.FLAVOR, "j", "(Lqv/c;)V", "Lqv/a;", "e", "()Lqv/a;", "k", "()Lqv/c;", "g", "()V", "task", "f", "(Lqv/a;)V", BuildConfig.FLAVOR, "delayNanos", BuildConfig.FLAVOR, "completedNormally", "d", "(Lqv/a;JZ)V", "l", "a", "Lqv/d$a;", "h", "()Lqv/d$a;", "b", "Ljava/util/logging/Logger;", "i", "()Ljava/util/logging/Logger;", BuildConfig.FLAVOR, "c", "I", "nextQueueName", "Z", "coordinatorWaiting", "J", "coordinatorWakeUpAt", "executeCallCount", "runCallCount", BuildConfig.FLAVOR, "Ljava/util/List;", "busyQueues", "readyQueues", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "runnable", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10557d {

    /* JADX INFO: renamed from: l */
    @NotNull
    public static final Logger f39459l;

    /* JADX INFO: renamed from: m */
    @NotNull
    public static final C10557d f39460m;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final a backend;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Logger logger;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int nextQueueName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean coordinatorWaiting;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long coordinatorWakeUpAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int executeCallCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int runCallCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<C10556c> busyQueues;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<C10556c> readyQueues;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Runnable runnable;

    /* JADX INFO: renamed from: qv.d$a */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, m29992d2 = {"Lqv/d$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "c", "()J", "Lqv/d;", "taskRunner", BuildConfig.FLAVOR, "d", "(Lqv/d;)V", "nanos", "f", "(Lqv/d;J)V", "T", "Ljava/util/concurrent/BlockingQueue;", "queue", "e", "(Ljava/util/concurrent/BlockingQueue;)Ljava/util/concurrent/BlockingQueue;", "Ljava/lang/Runnable;", "runnable", "g", "(Lqv/d;Ljava/lang/Runnable;)V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        /* JADX INFO: renamed from: c */
        long mo41785c();

        /* JADX INFO: renamed from: d */
        void mo41786d(@NotNull C10557d taskRunner);

        @NotNull
        /* JADX INFO: renamed from: e */
        <T> BlockingQueue<T> mo41787e(@NotNull BlockingQueue<T> queue);

        /* JADX INFO: renamed from: f */
        void mo41788f(@NotNull C10557d taskRunner, long nanos);

        /* JADX INFO: renamed from: g */
        void mo41789g(@NotNull C10557d taskRunner, @NotNull Runnable runnable);
    }

    /* JADX INFO: renamed from: qv.d$c */
    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m29992d2 = {"Lqv/d$c;", "Lqv/d$a;", "Ljava/util/concurrent/ThreadFactory;", "threadFactory", "<init>", "(Ljava/util/concurrent/ThreadFactory;)V", BuildConfig.FLAVOR, "c", "()J", "Lqv/d;", "taskRunner", BuildConfig.FLAVOR, "d", "(Lqv/d;)V", "nanos", "f", "(Lqv/d;J)V", "T", "Ljava/util/concurrent/BlockingQueue;", "queue", "e", "(Ljava/util/concurrent/BlockingQueue;)Ljava/util/concurrent/BlockingQueue;", "Ljava/lang/Runnable;", "runnable", "g", "(Lqv/d;Ljava/lang/Runnable;)V", "Ljava/util/concurrent/ThreadPoolExecutor;", "a", "Ljava/util/concurrent/ThreadPoolExecutor;", "getExecutor", "()Ljava/util/concurrent/ThreadPoolExecutor;", "executor", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ThreadPoolExecutor executor;

        public c(@NotNull ThreadFactory threadFactory) {
            Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
            this.executor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // p401qv.C10557d.a
        /* JADX INFO: renamed from: c */
        public long mo41785c() {
            return System.nanoTime();
        }

        @Override // p401qv.C10557d.a
        /* JADX INFO: renamed from: d */
        public void mo41786d(@NotNull C10557d taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // p401qv.C10557d.a
        @NotNull
        /* JADX INFO: renamed from: e */
        public <T> BlockingQueue<T> mo41787e(@NotNull BlockingQueue<T> queue) {
            Intrinsics.checkNotNullParameter(queue, "queue");
            return queue;
        }

        @Override // p401qv.C10557d.a
        /* JADX INFO: renamed from: f */
        public void mo41788f(@NotNull C10557d taskRunner, long nanos) throws InterruptedException {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            if (C9059q.f34475b && !Thread.holdsLock(taskRunner)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + taskRunner);
            }
            if (nanos > 0) {
                long j10 = nanos / 1000000;
                long j11 = nanos - (1000000 * j10);
                if (j10 > 0 || nanos > 0) {
                    taskRunner.wait(j10, (int) j11);
                }
            }
        }

        @Override // p401qv.C10557d.a
        /* JADX INFO: renamed from: g */
        public void mo41789g(@NotNull C10557d taskRunner, @NotNull Runnable runnable) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.executor.execute(runnable);
        }
    }

    /* JADX INFO: renamed from: qv.d$d */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"qv/d$d", "Ljava/lang/Runnable;", BuildConfig.FLAVOR, "run", "()V", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC10554a abstractC10554aM41777e;
            long jMo41785c;
            AbstractC10554a abstractC10554aM41777e2;
            C10557d c10557d = C10557d.this;
            synchronized (c10557d) {
                c10557d.runCallCount++;
                abstractC10554aM41777e = c10557d.m41777e();
            }
            if (abstractC10554aM41777e == null) {
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            while (true) {
                try {
                    threadCurrentThread.setName(abstractC10554aM41777e.getName());
                    Logger logger = C10557d.this.getLogger();
                    C10556c queue = abstractC10554aM41777e.getQueue();
                    Intrinsics.checkNotNull(queue);
                    boolean zIsLoggable = logger.isLoggable(Level.FINE);
                    if (zIsLoggable) {
                        jMo41785c = queue.getTaskRunner().getBackend().mo41785c();
                        C10555b.m41755c(logger, abstractC10554aM41777e, queue, "starting");
                    } else {
                        jMo41785c = -1;
                    }
                    try {
                        long jMo40428f = abstractC10554aM41777e.mo40428f();
                        if (zIsLoggable) {
                            C10555b.m41755c(logger, abstractC10554aM41777e, queue, "finished run in " + C10555b.m41754b(queue.getTaskRunner().getBackend().mo41785c() - jMo41785c));
                        }
                        C10557d c10557d2 = C10557d.this;
                        synchronized (c10557d2) {
                            c10557d2.m41776d(abstractC10554aM41777e, jMo40428f, true);
                            abstractC10554aM41777e2 = c10557d2.m41777e();
                        }
                        if (abstractC10554aM41777e2 == null) {
                            threadCurrentThread.setName(name);
                            return;
                        }
                        abstractC10554aM41777e = abstractC10554aM41777e2;
                    } catch (Throwable th2) {
                        if (zIsLoggable) {
                            C10555b.m41755c(logger, abstractC10554aM41777e, queue, "failed a run in " + C10555b.m41754b(queue.getTaskRunner().getBackend().mo41785c() - jMo41785c));
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        C10557d c10557d3 = C10557d.this;
                        synchronized (c10557d3) {
                            c10557d3.m41776d(abstractC10554aM41777e, -1L, false);
                            Unit unit = Unit.f28062a;
                            if (!(th3 instanceof InterruptedException)) {
                                throw th3;
                            }
                            Thread.currentThread().interrupt();
                            threadCurrentThread.setName(name);
                            return;
                        }
                    } catch (Throwable th4) {
                        threadCurrentThread.setName(name);
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Logger logger = Logger.getLogger(C10557d.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
        f39459l = logger;
        f39460m = new C10557d(new c(C9059q.m37034p(C9059q.f34476c + " TaskRunner", true)), 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    }

    public C10557d(@NotNull a backend, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.backend = backend;
        this.logger = logger;
        this.nextQueueName = BacktraceMetrics.defaultTimeBetweenRetriesMs;
        this.busyQueues = new ArrayList();
        this.readyQueues = new ArrayList();
        this.runnable = new d();
    }

    /* JADX INFO: renamed from: d */
    public final void m41776d(AbstractC10554a task, long delayNanos, boolean completedNormally) {
        if (C9059q.f34475b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        C10556c queue = task.getQueue();
        Intrinsics.checkNotNull(queue);
        if (queue.getActiveTask() != task) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zM41762f = queue.getCancelActiveTask();
        queue.m41771p(false);
        queue.m41770o(null);
        this.busyQueues.remove(queue);
        if (delayNanos != -1 && !zM41762f && !queue.getShutdown()) {
            queue.m41769n(task, delayNanos, true);
        }
        if (queue.m41763g().isEmpty()) {
            return;
        }
        this.readyQueues.add(queue);
        if (completedNormally) {
            return;
        }
        m41784l();
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final AbstractC10554a m41777e() {
        boolean z10;
        if (C9059q.f34475b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.readyQueues.isEmpty()) {
            long jMo41785c = this.backend.mo41785c();
            Iterator<C10556c> it = this.readyQueues.iterator();
            long jMin = Long.MAX_VALUE;
            AbstractC10554a abstractC10554a = null;
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                AbstractC10554a abstractC10554a2 = it.next().m41763g().get(0);
                long jMax = Math.max(0L, abstractC10554a2.getNextExecuteNanoTime() - jMo41785c);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (abstractC10554a != null) {
                        z10 = true;
                        break;
                    }
                    abstractC10554a = abstractC10554a2;
                }
            }
            if (abstractC10554a != null) {
                m41778f(abstractC10554a);
                if (z10 || (!this.coordinatorWaiting && !this.readyQueues.isEmpty())) {
                    m41784l();
                }
                return abstractC10554a;
            }
            if (this.coordinatorWaiting) {
                if (jMin < this.coordinatorWakeUpAt - jMo41785c) {
                    this.backend.mo41786d(this);
                }
                return null;
            }
            this.coordinatorWaiting = true;
            this.coordinatorWakeUpAt = jMo41785c + jMin;
            try {
                try {
                    this.backend.mo41788f(this, jMin);
                } catch (InterruptedException unused) {
                    m41779g();
                }
                this.coordinatorWaiting = false;
            } catch (Throwable th2) {
                this.coordinatorWaiting = false;
                throw th2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m41778f(AbstractC10554a task) {
        if (C9059q.f34475b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        task.m41752g(-1L);
        C10556c queue = task.getQueue();
        Intrinsics.checkNotNull(queue);
        queue.m41763g().remove(task);
        this.readyQueues.remove(queue);
        queue.m41770o(task);
        this.busyQueues.add(queue);
    }

    /* JADX INFO: renamed from: g */
    public final void m41779g() {
        if (C9059q.f34475b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        int size = this.busyQueues.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                this.busyQueues.get(size).m41759b();
            }
        }
        for (int size2 = this.readyQueues.size() - 1; -1 < size2; size2--) {
            C10556c c10556c = this.readyQueues.get(size2);
            c10556c.m41759b();
            if (c10556c.m41763g().isEmpty()) {
                this.readyQueues.remove(size2);
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final a getBackend() {
        return this.backend;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Logger getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: j */
    public final void m41782j(@NotNull C10556c taskQueue) {
        Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
        if (C9059q.f34475b && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.getActiveTask() == null) {
            if (taskQueue.m41763g().isEmpty()) {
                this.readyQueues.remove(taskQueue);
            } else {
                C9056n.m36993a(this.readyQueues, taskQueue);
            }
        }
        if (this.coordinatorWaiting) {
            this.backend.mo41786d(this);
        } else {
            m41784l();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final C10556c m41783k() {
        int i10;
        synchronized (this) {
            i10 = this.nextQueueName;
            this.nextQueueName = i10 + 1;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('Q');
        sb2.append(i10);
        return new C10556c(this, sb2.toString());
    }

    /* JADX INFO: renamed from: l */
    public final void m41784l() {
        if (!C9059q.f34475b || Thread.holdsLock(this)) {
            int i10 = this.executeCallCount;
            if (i10 > this.runCallCount) {
                return;
            }
            this.executeCallCount = i10 + 1;
            this.backend.mo41789g(this, this.runnable);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    public /* synthetic */ C10557d(a aVar, Logger logger, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i10 & 2) != 0 ? f39459l : logger);
    }
}
