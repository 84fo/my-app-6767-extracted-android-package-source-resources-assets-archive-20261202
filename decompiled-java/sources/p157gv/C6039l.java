package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C1013n0;
import p019av.C1045v0;
import p019av.InterfaceC0989i1;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1057y0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: gv.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00014B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fH\u0017¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ,\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010,\u001a\f\u0012\b\u0012\u00060\u000ej\u0002`\u000f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0018\u00101\u001a\u00060-j\u0002`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u000b\u00103\u001a\u0002028\u0002X\u0082\u0004¨\u00065"}, m29992d2 = {"Lgv/l;", "Lav/l0;", "Lav/y0;", "dispatcher", BuildConfig.FLAVOR, "parallelism", BuildConfig.FLAVOR, "name", "<init>", "(Lav/l0;ILjava/lang/String;)V", "Q", "(ILjava/lang/String;)Lav/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", BuildConfig.FLAVOR, "I", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "L", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "timeMillis", "Lav/n;", "continuation", "A", "(JLav/n;)V", "Lav/i1;", "g", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lav/i1;", BuildConfig.FLAVOR, "h0", "()Z", "f0", "()Ljava/lang/Runnable;", "d", "Lav/l0;", "e", "f", "Ljava/lang/String;", "Lgv/q;", "Lgv/q;", "queue", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/SynchronizedObject;", "h", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "a", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6039l extends AbstractC1003l0 implements InterfaceC1057y0 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f23295i = AtomicIntegerFieldUpdater.newUpdater(C6039l.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC1057y0 f23296c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int parallelism;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final String name;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C6049q<Runnable> queue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Object workerAllocationLock;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: gv.l$a */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lgv/l$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lgv/l;Ljava/lang/Runnable;)V", BuildConfig.FLAVOR, "run", "()V", "a", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Runnable currentTask;

        public a(Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th2) {
                    C1013n0.m5846a(C7242e.f28124a, th2);
                }
                try {
                    Runnable runnableM26448f0 = C6039l.this.m26448f0();
                    if (runnableM26448f0 == null) {
                        return;
                    }
                    this.currentTask = runnableM26448f0;
                    i10++;
                    if (i10 >= 16 && C6035j.m26438d(C6039l.this.dispatcher, C6039l.this)) {
                        C6035j.m26437c(C6039l.this.dispatcher, C6039l.this, this);
                        return;
                    }
                } catch (Throwable th3) {
                    Object obj = C6039l.this.workerAllocationLock;
                    C6039l c6039l = C6039l.this;
                    synchronized (obj) {
                        C6039l.m26447e0().decrementAndGet(c6039l);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6039l(@NotNull AbstractC1003l0 abstractC1003l0, int i10, @Nullable String str) {
        InterfaceC1057y0 interfaceC1057y0 = abstractC1003l0 instanceof InterfaceC1057y0 ? (InterfaceC1057y0) abstractC1003l0 : null;
        this.f23296c = interfaceC1057y0 == null ? C1045v0.m5948a() : interfaceC1057y0;
        this.dispatcher = abstractC1003l0;
        this.parallelism = i10;
        this.name = str;
        this.queue = new C6049q<>(false);
        this.workerAllocationLock = new Object();
    }

    /* JADX INFO: renamed from: e0 */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m26447e0() {
        return f23295i;
    }

    @Override // p019av.InterfaceC1057y0
    /* JADX INFO: renamed from: A */
    public void mo5853A(long timeMillis, @NotNull InterfaceC1012n<? super Unit> continuation) {
        this.f23296c.mo5853A(timeMillis, continuation);
    }

    @Override // p019av.AbstractC1003l0
    /* JADX INFO: renamed from: I */
    public void mo4963I(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Runnable runnableM26448f0;
        this.queue.m26494a(block);
        if (f23295i.get(this) >= this.parallelism || !m26449h0() || (runnableM26448f0 = m26448f0()) == null) {
            return;
        }
        try {
            C6035j.m26437c(this.dispatcher, this, new a(runnableM26448f0));
        } catch (Throwable th2) {
            f23295i.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // p019av.AbstractC1003l0
    /* JADX INFO: renamed from: L */
    public void mo5817L(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Runnable runnableM26448f0;
        this.queue.m26494a(block);
        if (f23295i.get(this) >= this.parallelism || !m26449h0() || (runnableM26448f0 = m26448f0()) == null) {
            return;
        }
        try {
            this.dispatcher.mo5817L(this, new a(runnableM26448f0));
        } catch (Throwable th2) {
            f23295i.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: Q */
    public AbstractC1003l0 mo5700Q(int parallelism, @Nullable String name) {
        C6041m.m26459a(parallelism);
        return parallelism >= this.parallelism ? C6041m.m26460b(this, name) : super.mo5700Q(parallelism, name);
    }

    /* JADX INFO: renamed from: f0 */
    public final Runnable m26448f0() {
        while (true) {
            Runnable runnableM26497e = this.queue.m26497e();
            if (runnableM26497e != null) {
                return runnableM26497e;
            }
            synchronized (this.workerAllocationLock) {
                f23295i.decrementAndGet(this);
                if (this.queue.m26496c() == 0) {
                    return null;
                }
                f23295i.incrementAndGet(this);
            }
        }
    }

    @Override // p019av.InterfaceC1057y0
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC0989i1 mo5867g(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        return this.f23296c.mo5867g(timeMillis, block, context);
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m26449h0() {
        synchronized (this.workerAllocationLock) {
            if (f23295i.get(this) >= this.parallelism) {
                return false;
            }
            f23295i.incrementAndGet(this);
            return true;
        }
    }

    @Override // p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return this.dispatcher + ".limitedParallelism(" + this.parallelism + ')';
    }
}
