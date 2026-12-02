package p203iv;

import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0957c;
import p019av.C1037t0;
import p157gv.C6026e0;
import p157gv.C6061z;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: iv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0003A\u000f B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00032\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0003H\u0002¢\u0006\u0004\b \u0010!J+\u0010#\u001a\u0004\u0018\u00010\f*\b\u0018\u00010\u0011R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010\u0013J)\u0010(\u001a\u00020\u00182\n\u0010\u0014\u001a\u00060\u0011R\u00020\u00002\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u000e2\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000¢\u0006\u0004\b*\u0010+J\u001b\u0010/\u001a\u00020\u00182\n\u0010.\u001a\u00060,j\u0002`-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u001aJ1\u00108\u001a\u00020\u00182\n\u00105\u001a\u00060,j\u0002`-2\f\b\u0002\u00107\u001a\u00060\u000ej\u0002`62\b\b\u0002\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\f2\n\u00105\u001a\u00060,j\u0002`-2\n\u00107\u001a\u00060\u000ej\u0002`6¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0018¢\u0006\u0004\b<\u00102J\u000f\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010DR\u0014\u0010G\u001a\u00020E8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010FR\u0014\u0010H\u001a\u00020E8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010FR\u001e\u0010K\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00000I8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010JR\u0011\u0010L\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bL\u0010\u001fR\u000b\u0010N\u001a\u00020M8\u0002X\u0082\u0004R\u000b\u0010O\u001a\u00020M8\u0002X\u0082\u0004R\u000b\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¨\u0006S"}, m29992d2 = {"Liv/a;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", BuildConfig.FLAVOR, "corePoolSize", "maxPoolSize", BuildConfig.FLAVOR, "idleWorkerKeepAliveNs", BuildConfig.FLAVOR, "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Liv/h;", "task", BuildConfig.FLAVOR, "c", "(Liv/h;)Z", "Liv/a$c;", "r", "()Liv/a$c;", "worker", "p", "(Liv/a$c;)I", "stateSnapshot", BuildConfig.FLAVOR, "z", "(J)V", "state", "I", "(J)Z", "L", "()Z", "d", "()I", "fair", "E", "(Liv/a$c;Liv/h;Z)Liv/h;", "f", "oldIndex", "newIndex", "u", "(Liv/a$c;II)V", "s", "(Liv/a$c;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "command", "execute", "(Ljava/lang/Runnable;)V", "close", "()V", "timeout", "y", "block", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "g", "(Ljava/lang/Runnable;ZZ)V", "e", "(Ljava/lang/Runnable;Z)Liv/h;", "A", "toString", "()Ljava/lang/String;", "w", "(Liv/h;)V", "a", "b", "J", "Ljava/lang/String;", "Liv/d;", "Liv/d;", "globalCpuQueue", "globalBlockingQueue", "Lgv/z;", "Lgv/z;", "workers", "isTerminated", "Lkotlinx/atomicfu/AtomicLong;", "parkedWorkersStack", "controlState", "Lkotlinx/atomicfu/AtomicBoolean;", "_isTerminated", "h", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class ExecutorC6677a implements Executor, Closeable {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicLongFieldUpdater f25634i = AtomicLongFieldUpdater.newUpdater(ExecutorC6677a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicLongFieldUpdater f25635j = AtomicLongFieldUpdater.newUpdater(ExecutorC6677a.class, "controlState$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25636k = AtomicIntegerFieldUpdater.newUpdater(ExecutorC6677a.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: l */
    @NotNull
    public static final C6026e0 f25637l = new C6026e0("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int corePoolSize;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int maxPoolSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long idleWorkerKeepAliveNs;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String schedulerName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C6680d globalCpuQueue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C6680d globalBlockingQueue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C6061z<c> workers;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: iv.a$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25645a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f25645a = iArr;
        }
    }

    /* JADX INFO: renamed from: iv.a$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m29992d2 = {"Liv/a$d;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC6361a f25661g = C6362b.m27375a(m28251a());
    }

    public ExecutorC6677a(int i10, int i11, long j10, @NotNull String str) {
        this.corePoolSize = i10;
        this.maxPoolSize = i11;
        this.idleWorkerKeepAliveNs = j10;
        this.schedulerName = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 > 0) {
            this.globalCpuQueue = new C6680d();
            this.globalBlockingQueue = new C6680d();
            this.workers = new C6061z<>((i10 + 1) * 2);
            this.controlState$volatile = ((long) i10) << 42;
            return;
        }
        throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ boolean m28209K(ExecutorC6677a executorC6677a, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f25635j.get(executorC6677a);
        }
        return executorC6677a.m28217I(j10);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m28211h(ExecutorC6677a executorC6677a, Runnable runnable, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        executorC6677a.m28223g(runnable, z10, z11);
    }

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicLongFieldUpdater m28212k() {
        return f25635j;
    }

    /* JADX INFO: renamed from: A */
    public final void m28215A() {
        if (m28218L() || m28209K(this, 0L, 1, null)) {
            return;
        }
        m28218L();
    }

    /* JADX INFO: renamed from: E */
    public final AbstractRunnableC6684h m28216E(c cVar, AbstractRunnableC6684h abstractRunnableC6684h, boolean z10) {
        d dVar;
        if (cVar == null || (dVar = cVar.state) == d.TERMINATED) {
            return abstractRunnableC6684h;
        }
        if (!abstractRunnableC6684h.taskContext && dVar == d.BLOCKING) {
            return abstractRunnableC6684h;
        }
        cVar.mayHaveLocalTasks = true;
        return cVar.localQueue.m28262a(abstractRunnableC6684h, z10);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m28217I(long state) {
        if (C7285d.m30408c(((int) (2097151 & state)) - ((int) ((state & 4398044413952L) >> 21)), 0) < this.corePoolSize) {
            int iM28220d = m28220d();
            if (iM28220d == 1 && this.corePoolSize > 1) {
                m28220d();
            }
            if (iM28220d > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m28218L() {
        c cVarM28225r;
        do {
            cVarM28225r = m28225r();
            if (cVarM28225r == null) {
                return false;
            }
        } while (!c.f25646i.compareAndSet(cVarM28225r, -1, 0));
        LockSupport.unpark(cVarM28225r);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m28219c(AbstractRunnableC6684h task) {
        return task.taskContext ? this.globalBlockingQueue.m26494a(task) : this.globalCpuQueue.m26494a(task);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m28229y(10000L);
    }

    /* JADX INFO: renamed from: d */
    public final int m28220d() {
        synchronized (this.workers) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j10 = f25635j.get(this);
                int i10 = (int) (j10 & 2097151);
                int iM30408c = C7285d.m30408c(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iM30408c >= this.corePoolSize) {
                    return 0;
                }
                if (i10 >= this.maxPoolSize) {
                    return 0;
                }
                int i11 = ((int) (m28212k().get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.workers.m26528b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i11);
                this.workers.m26529c(i11, cVar);
                if (i11 != ((int) (2097151 & f25635j.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iM30408c + 1;
                cVar.start();
                return i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final AbstractRunnableC6684h m28221e(@NotNull Runnable block, boolean taskContext) {
        long jMo28252a = C6686j.f25679f.mo28252a();
        if (!(block instanceof AbstractRunnableC6684h)) {
            return C6686j.m28256b(block, jMo28252a, taskContext);
        }
        AbstractRunnableC6684h abstractRunnableC6684h = (AbstractRunnableC6684h) block;
        abstractRunnableC6684h.submissionTime = jMo28252a;
        abstractRunnableC6684h.taskContext = taskContext;
        return abstractRunnableC6684h;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable command) {
        m28211h(this, command, false, false, 6, null);
    }

    /* JADX INFO: renamed from: f */
    public final c m28222f() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !Intrinsics.m30301c(ExecutorC6677a.this, this)) {
            return null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: g */
    public final void m28223g(@NotNull Runnable block, boolean taskContext, boolean fair) {
        C0957c.m5595a();
        AbstractRunnableC6684h abstractRunnableC6684hM28221e = m28221e(block, taskContext);
        boolean z10 = abstractRunnableC6684hM28221e.taskContext;
        long jAddAndGet = z10 ? f25635j.addAndGet(this, 2097152L) : 0L;
        AbstractRunnableC6684h abstractRunnableC6684hM28216E = m28216E(m28222f(), abstractRunnableC6684hM28221e, fair);
        if (abstractRunnableC6684hM28216E != null && !m28219c(abstractRunnableC6684hM28216E)) {
            throw new RejectedExecutionException(this.schedulerName + " was terminated");
        }
        if (z10) {
            m28230z(jAddAndGet);
        } else {
            m28215A();
        }
    }

    public final boolean isTerminated() {
        return f25636k.get(this) == 1;
    }

    /* JADX INFO: renamed from: p */
    public final int m28224p(c worker) {
        Object nextParkedWorker = worker.getNextParkedWorker();
        while (nextParkedWorker != f25637l) {
            if (nextParkedWorker == null) {
                return 0;
            }
            c cVar = (c) nextParkedWorker;
            int indexInArray = cVar.getIndexInArray();
            if (indexInArray != 0) {
                return indexInArray;
            }
            nextParkedWorker = cVar.getNextParkedWorker();
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public final c m28225r() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f25634i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVarM26528b = this.workers.m26528b((int) (2097151 & j10));
            if (cVarM26528b == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iM28224p = m28224p(cVarM26528b);
            if (iM28224p >= 0 && f25634i.compareAndSet(this, j10, ((long) iM28224p) | j11)) {
                cVarM26528b.m28245o(f25637l);
                return cVarM26528b;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m28226s(@NotNull c worker) {
        long j10;
        int indexInArray;
        if (worker.getNextParkedWorker() != f25637l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f25634i;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            indexInArray = worker.getIndexInArray();
            worker.m28245o(this.workers.m26528b((int) (2097151 & j10)));
        } while (!f25634i.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | ((long) indexInArray)));
        return true;
    }

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM26527a = this.workers.m26527a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iM26527a; i15++) {
            c cVarM26528b = this.workers.m26528b(i15);
            if (cVarM26528b != null) {
                int iM28266i = cVarM26528b.localQueue.m28266i();
                int i16 = b.f25645a[cVarM26528b.state.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM28266i);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(iM28266i);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (iM28266i > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iM28266i);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i16 != 5) {
                        throw new C13944l();
                    }
                    i14++;
                }
            }
        }
        long j10 = f25635j.get(this);
        return this.schedulerName + '@' + C1037t0.m5935b(this) + "[Pool Size {core = " + this.corePoolSize + ", max = " + this.maxPoolSize + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.globalCpuQueue.m26496c() + ", global blocking queue size = " + this.globalBlockingQueue.m26496c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.corePoolSize - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    /* JADX INFO: renamed from: u */
    public final void m28227u(@NotNull c worker, int oldIndex, int newIndex) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f25634i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iM28224p = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iM28224p == oldIndex) {
                iM28224p = newIndex == 0 ? m28224p(worker) : newIndex;
            }
            if (iM28224p >= 0) {
                if (f25634i.compareAndSet(this, j10, j11 | ((long) iM28224p))) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m28228w(@NotNull AbstractRunnableC6684h task) {
        try {
            task.run();
            C0957c.m5595a();
        } catch (Throwable th2) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            } finally {
                C0957c.m5595a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX INFO: renamed from: y */
    public final void m28229y(long timeout) throws InterruptedException {
        int i10;
        AbstractRunnableC6684h abstractRunnableC6684hM26497e;
        if (f25636k.compareAndSet(this, 0, 1)) {
            c cVarM28222f = m28222f();
            synchronized (this.workers) {
                i10 = (int) (m28212k().get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    c cVarM26528b = this.workers.m26528b(i11);
                    Intrinsics.checkNotNull(cVarM26528b);
                    c cVar = cVarM26528b;
                    if (cVar != cVarM28222f) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(timeout);
                        }
                        cVar.localQueue.m28267j(this.globalBlockingQueue);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.globalBlockingQueue.m26495b();
            this.globalCpuQueue.m26495b();
            while (true) {
                if (cVarM28222f == null) {
                    abstractRunnableC6684hM26497e = this.globalCpuQueue.m26497e();
                    if (abstractRunnableC6684hM26497e == null && (abstractRunnableC6684hM26497e = this.globalBlockingQueue.m26497e()) == null) {
                        break;
                    }
                } else {
                    abstractRunnableC6684hM26497e = cVarM28222f.m28236e(true);
                    if (abstractRunnableC6684hM26497e == null) {
                        abstractRunnableC6684hM26497e = this.globalCpuQueue.m26497e();
                        if (abstractRunnableC6684hM26497e == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                m28228w(abstractRunnableC6684hM26497e);
            }
            if (cVarM28222f != null) {
                cVarM28222f.m28248r(d.TERMINATED);
            }
            f25634i.set(this, 0L);
            f25635j.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m28230z(long stateSnapshot) {
        if (m28218L() || m28217I(stateSnapshot)) {
            return;
        }
        m28218L();
    }

    /* JADX INFO: renamed from: iv.a$c */
    @Metadata(m29991d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u0015J\u0011\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b$\u0010!J\u001d\u0010'\u001a\u0004\u0018\u00010\u00132\n\u0010&\u001a\u00060\u0004j\u0002`%H\u0002¢\u0006\u0004\b'\u0010(R*\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00104R\u0016\u00107\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b#\u00106R\u0016\u0010:\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00109R$\u0010<\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010B\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00109R\u0016\u0010C\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010*R\u0016\u0010\u0012\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b>\u0010DR\b\u0010F\u001a\u00020E8\u0006¨\u0006G"}, m29992d2 = {"Liv/a$c;", "Ljava/lang/Thread;", "<init>", "(Liv/a;)V", BuildConfig.FLAVOR, "index", "(Liv/a;I)V", "Liv/a$d;", "newState", BuildConfig.FLAVOR, "r", "(Liv/a$d;)Z", BuildConfig.FLAVOR, "run", "()V", "upperBound", "j", "(I)I", "mayHaveLocalTasks", "Liv/h;", "e", "(Z)Liv/h;", "p", "()Z", "m", "q", "i", "task", "b", "(Liv/h;)V", "k", "t", "d", "()Liv/h;", "scanLocalQueue", "c", "l", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "s", "(I)Liv/h;", "indexInArray", "I", "f", "()I", "n", "(I)V", "Liv/l;", "a", "Liv/l;", "localQueue", "Lkotlin/jvm/internal/c0;", "Lkotlin/jvm/internal/c0;", "stolenTask", "Liv/a$d;", "state", BuildConfig.FLAVOR, "J", "terminationDeadline", BuildConfig.FLAVOR, "nextParkedWorker", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "minDelayUntilStealableTaskNs", "rngState", "Z", "Lkotlinx/atomicfu/AtomicInt;", "workerCtl", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class c extends Thread {

        /* JADX INFO: renamed from: i */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f25646i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C6688l localQueue;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C7250c0<AbstractRunnableC6684h> stolenTask;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public d state;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public long terminationDeadline;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public long minDelayUntilStealableTaskNs;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int rngState;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public boolean mayHaveLocalTasks;
        private volatile int indexInArray;

        @Nullable
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public c() {
            setDaemon(true);
            setContextClassLoader(ExecutorC6677a.this.getClass().getClassLoader());
            this.localQueue = new C6688l();
            this.stolenTask = new C7250c0<>();
            this.state = d.DORMANT;
            this.nextParkedWorker = ExecutorC6677a.f25637l;
            int iNanoTime = (int) System.nanoTime();
            this.rngState = iNanoTime == 0 ? 42 : iNanoTime;
        }

        /* JADX INFO: renamed from: b */
        public final void m28233b(AbstractRunnableC6684h task) {
            this.terminationDeadline = 0L;
            if (this.state == d.PARKING) {
                this.state = d.BLOCKING;
            }
            if (!task.taskContext) {
                ExecutorC6677a.this.m28228w(task);
                return;
            }
            if (m28248r(d.BLOCKING)) {
                ExecutorC6677a.this.m28215A();
            }
            ExecutorC6677a.this.m28228w(task);
            ExecutorC6677a.m28212k().addAndGet(ExecutorC6677a.this, -2097152L);
            if (this.state != d.TERMINATED) {
                this.state = d.DORMANT;
            }
        }

        /* JADX INFO: renamed from: c */
        public final AbstractRunnableC6684h m28234c(boolean scanLocalQueue) {
            AbstractRunnableC6684h abstractRunnableC6684hM28242l;
            AbstractRunnableC6684h abstractRunnableC6684hM28242l2;
            if (scanLocalQueue) {
                boolean z10 = m28240j(ExecutorC6677a.this.corePoolSize * 2) == 0;
                if (z10 && (abstractRunnableC6684hM28242l2 = m28242l()) != null) {
                    return abstractRunnableC6684hM28242l2;
                }
                AbstractRunnableC6684h abstractRunnableC6684hM28268k = this.localQueue.m28268k();
                if (abstractRunnableC6684hM28268k != null) {
                    return abstractRunnableC6684hM28268k;
                }
                if (!z10 && (abstractRunnableC6684hM28242l = m28242l()) != null) {
                    return abstractRunnableC6684hM28242l;
                }
            } else {
                AbstractRunnableC6684h abstractRunnableC6684hM28242l3 = m28242l();
                if (abstractRunnableC6684hM28242l3 != null) {
                    return abstractRunnableC6684hM28242l3;
                }
            }
            return m28249s(3);
        }

        /* JADX INFO: renamed from: d */
        public final AbstractRunnableC6684h m28235d() {
            AbstractRunnableC6684h abstractRunnableC6684hM28269l = this.localQueue.m28269l();
            if (abstractRunnableC6684hM28269l != null) {
                return abstractRunnableC6684hM28269l;
            }
            AbstractRunnableC6684h abstractRunnableC6684hM26497e = ExecutorC6677a.this.globalBlockingQueue.m26497e();
            return abstractRunnableC6684hM26497e == null ? m28249s(1) : abstractRunnableC6684hM26497e;
        }

        @Nullable
        /* JADX INFO: renamed from: e */
        public final AbstractRunnableC6684h m28236e(boolean mayHaveLocalTasks) {
            return m28246p() ? m28234c(mayHaveLocalTasks) : m28235d();
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getIndexInArray() {
            return this.indexInArray;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m28239i() {
            return this.nextParkedWorker != ExecutorC6677a.f25637l;
        }

        /* JADX INFO: renamed from: j */
        public final int m28240j(int upperBound) {
            int i10 = this.rngState;
            int i11 = i10 ^ (i10 << 13);
            int i12 = i11 ^ (i11 >> 17);
            int i13 = i12 ^ (i12 << 5);
            this.rngState = i13;
            int i14 = upperBound - 1;
            return (i14 & upperBound) == 0 ? i13 & i14 : (i13 & Integer.MAX_VALUE) % upperBound;
        }

        /* JADX INFO: renamed from: k */
        public final void m28241k() {
            if (this.terminationDeadline == 0) {
                this.terminationDeadline = System.nanoTime() + ExecutorC6677a.this.idleWorkerKeepAliveNs;
            }
            LockSupport.parkNanos(ExecutorC6677a.this.idleWorkerKeepAliveNs);
            if (System.nanoTime() - this.terminationDeadline >= 0) {
                this.terminationDeadline = 0L;
                m28250t();
            }
        }

        /* JADX INFO: renamed from: l */
        public final AbstractRunnableC6684h m28242l() {
            if (m28240j(2) == 0) {
                AbstractRunnableC6684h abstractRunnableC6684hM26497e = ExecutorC6677a.this.globalCpuQueue.m26497e();
                return abstractRunnableC6684hM26497e != null ? abstractRunnableC6684hM26497e : ExecutorC6677a.this.globalBlockingQueue.m26497e();
            }
            AbstractRunnableC6684h abstractRunnableC6684hM26497e2 = ExecutorC6677a.this.globalBlockingQueue.m26497e();
            return abstractRunnableC6684hM26497e2 != null ? abstractRunnableC6684hM26497e2 : ExecutorC6677a.this.globalCpuQueue.m26497e();
        }

        /* JADX INFO: renamed from: m */
        public final void m28243m() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (ExecutorC6677a.this.isTerminated() || this.state == d.TERMINATED) {
                        break loop0;
                    }
                    AbstractRunnableC6684h abstractRunnableC6684hM28236e = m28236e(this.mayHaveLocalTasks);
                    if (abstractRunnableC6684hM28236e != null) {
                        this.minDelayUntilStealableTaskNs = 0L;
                        m28233b(abstractRunnableC6684hM28236e);
                        break;
                    }
                    this.mayHaveLocalTasks = false;
                    if (this.minDelayUntilStealableTaskNs == 0) {
                        m28247q();
                    } else {
                        if (z10) {
                            m28248r(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0L;
                            break;
                        }
                        z10 = true;
                    }
                }
            }
            m28248r(d.TERMINATED);
        }

        /* JADX INFO: renamed from: n */
        public final void m28244n(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ExecutorC6677a.this.schedulerName);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        /* JADX INFO: renamed from: o */
        public final void m28245o(@Nullable Object obj) {
            this.nextParkedWorker = obj;
        }

        /* JADX INFO: renamed from: p */
        public final boolean m28246p() {
            long j10;
            if (this.state == d.CPU_ACQUIRED) {
                return true;
            }
            ExecutorC6677a executorC6677a = ExecutorC6677a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterM28212k = ExecutorC6677a.m28212k();
            do {
                j10 = atomicLongFieldUpdaterM28212k.get(executorC6677a);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!ExecutorC6677a.m28212k().compareAndSet(executorC6677a, j10, j10 - 4398046511104L));
            this.state = d.CPU_ACQUIRED;
            return true;
        }

        /* JADX INFO: renamed from: q */
        public final void m28247q() {
            if (!m28239i()) {
                ExecutorC6677a.this.m28226s(this);
                return;
            }
            f25646i.set(this, -1);
            while (m28239i() && f25646i.get(this) == -1 && !ExecutorC6677a.this.isTerminated() && this.state != d.TERMINATED) {
                m28248r(d.PARKING);
                Thread.interrupted();
                m28241k();
            }
        }

        /* JADX INFO: renamed from: r */
        public final boolean m28248r(@NotNull d newState) {
            d dVar = this.state;
            boolean z10 = dVar == d.CPU_ACQUIRED;
            if (z10) {
                ExecutorC6677a.m28212k().addAndGet(ExecutorC6677a.this, 4398046511104L);
            }
            if (dVar != newState) {
                this.state = newState;
            }
            return z10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m28243m();
        }

        /* JADX INFO: renamed from: s */
        public final AbstractRunnableC6684h m28249s(int stealingMode) {
            int i10 = (int) (ExecutorC6677a.m28212k().get(ExecutorC6677a.this) & 2097151);
            if (i10 < 2) {
                return null;
            }
            int iM28240j = m28240j(i10);
            ExecutorC6677a executorC6677a = ExecutorC6677a.this;
            long jMin = Long.MAX_VALUE;
            for (int i11 = 0; i11 < i10; i11++) {
                iM28240j++;
                if (iM28240j > i10) {
                    iM28240j = 1;
                }
                c cVarM26528b = executorC6677a.workers.m26528b(iM28240j);
                if (cVarM26528b != null && cVarM26528b != this) {
                    long jM28275r = cVarM26528b.localQueue.m28275r(stealingMode, this.stolenTask);
                    if (jM28275r == -1) {
                        C7250c0<AbstractRunnableC6684h> c7250c0 = this.stolenTask;
                        AbstractRunnableC6684h abstractRunnableC6684h = c7250c0.f28156a;
                        c7250c0.f28156a = null;
                        return abstractRunnableC6684h;
                    }
                    if (jM28275r > 0) {
                        jMin = Math.min(jMin, jM28275r);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.minDelayUntilStealableTaskNs = jMin;
            return null;
        }

        /* JADX INFO: renamed from: t */
        public final void m28250t() {
            ExecutorC6677a executorC6677a = ExecutorC6677a.this;
            synchronized (executorC6677a.workers) {
                try {
                    if (executorC6677a.isTerminated()) {
                        return;
                    }
                    if (((int) (ExecutorC6677a.m28212k().get(executorC6677a) & 2097151)) <= executorC6677a.corePoolSize) {
                        return;
                    }
                    if (f25646i.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        m28244n(0);
                        executorC6677a.m28227u(this, i10, 0);
                        int andDecrement = (int) (ExecutorC6677a.m28212k().getAndDecrement(executorC6677a) & 2097151);
                        if (andDecrement != i10) {
                            c cVarM26528b = executorC6677a.workers.m26528b(andDecrement);
                            Intrinsics.checkNotNull(cVarM26528b);
                            c cVar = cVarM26528b;
                            executorC6677a.workers.m26529c(i10, cVar);
                            cVar.m28244n(i10);
                            executorC6677a.m28227u(cVar, andDecrement, i10);
                        }
                        executorC6677a.workers.m26529c(andDecrement, null);
                        Unit unit = Unit.f28062a;
                        this.state = d.TERMINATED;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public c(ExecutorC6677a executorC6677a, int i10) {
            this();
            m28244n(i10);
        }
    }
}
