package p203iv;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import cv.C3472l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p579y1.C13017b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7250c0;

/* JADX INFO: renamed from: iv.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\u001eJ!\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\u001eJ\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010,R\u0014\u00100\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004038\u0002X\u0082\u0004R\u000b\u00106\u001a\u0002058\u0002X\u0082\u0004R\u000b\u00107\u001a\u0002058\u0002X\u0082\u0004R\u000b\u00108\u001a\u0002058\u0002X\u0082\u0004¨\u00069"}, m29992d2 = {"Liv/l;", BuildConfig.FLAVOR, "<init>", "()V", "Liv/h;", "task", "b", "(Liv/h;)Liv/h;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "p", "(I)Liv/h;", BuildConfig.FLAVOR, "onlyBlocking", "o", "(Z)Liv/h;", "index", "q", "(IZ)Liv/h;", "Lkotlin/jvm/internal/c0;", "stolenTaskRef", BuildConfig.FLAVOR, "s", "(ILkotlin/jvm/internal/c0;)J", "Liv/d;", "queue", "n", "(Liv/d;)Z", "m", "()Liv/h;", BuildConfig.FLAVOR, "c", "(Liv/h;)V", "k", "fair", "a", "(Liv/h;Z)Liv/h;", "r", "l", "globalQueue", "j", "(Liv/d;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "e", "()I", "bufferSize", "i", "size", "Lkotlinx/atomicfu/AtomicRef;", "lastScheduledTask", "Lkotlinx/atomicfu/AtomicInt;", "producerIndex", "consumerIndex", "blockingTasksInBuffer", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6688l {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f25681b = AtomicReferenceFieldUpdater.newUpdater(C6688l.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25682c = AtomicIntegerFieldUpdater.newUpdater(C6688l.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25683d = AtomicIntegerFieldUpdater.newUpdater(C6688l.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25684e = AtomicIntegerFieldUpdater.newUpdater(C6688l.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReferenceArray<AbstractRunnableC6684h> buffer = new AtomicReferenceArray<>(Barcode.FORMAT_ITF);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC6684h m28262a(@NotNull AbstractRunnableC6684h task, boolean fair) {
        if (fair) {
            return m28263b(task);
        }
        AbstractRunnableC6684h abstractRunnableC6684h = (AbstractRunnableC6684h) f25681b.getAndSet(this, task);
        if (abstractRunnableC6684h == null) {
            return null;
        }
        return m28263b(abstractRunnableC6684h);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractRunnableC6684h m28263b(AbstractRunnableC6684h task) {
        if (m28265e() == 127) {
            return task;
        }
        if (task.taskContext) {
            f25684e.incrementAndGet(this);
        }
        int i10 = f25682c.get(this) & 127;
        while (this.buffer.get(i10) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(i10, task);
        f25682c.incrementAndGet(this);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m28264c(AbstractRunnableC6684h abstractRunnableC6684h) {
        if (abstractRunnableC6684h == null || !abstractRunnableC6684h.taskContext) {
            return;
        }
        f25684e.decrementAndGet(this);
    }

    /* JADX INFO: renamed from: e */
    public final int m28265e() {
        return f25682c.get(this) - f25683d.get(this);
    }

    /* JADX INFO: renamed from: i */
    public final int m28266i() {
        return f25681b.get(this) != null ? m28265e() + 1 : m28265e();
    }

    /* JADX INFO: renamed from: j */
    public final void m28267j(@NotNull C6680d globalQueue) {
        AbstractRunnableC6684h abstractRunnableC6684h = (AbstractRunnableC6684h) f25681b.getAndSet(this, null);
        if (abstractRunnableC6684h != null) {
            globalQueue.m26494a(abstractRunnableC6684h);
        }
        while (m28271n(globalQueue)) {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final AbstractRunnableC6684h m28268k() {
        AbstractRunnableC6684h abstractRunnableC6684h = (AbstractRunnableC6684h) f25681b.getAndSet(this, null);
        return abstractRunnableC6684h == null ? m28270m() : abstractRunnableC6684h;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final AbstractRunnableC6684h m28269l() {
        return m28272o(true);
    }

    /* JADX INFO: renamed from: m */
    public final AbstractRunnableC6684h m28270m() {
        AbstractRunnableC6684h andSet;
        while (true) {
            int i10 = f25683d.get(this);
            if (i10 - f25682c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f25683d.compareAndSet(this, i10, i10 + 1) && (andSet = this.buffer.getAndSet(i11, null)) != null) {
                m28264c(andSet);
                return andSet;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m28271n(C6680d queue) {
        AbstractRunnableC6684h abstractRunnableC6684hM28270m = m28270m();
        if (abstractRunnableC6684hM28270m == null) {
            return false;
        }
        queue.m26494a(abstractRunnableC6684hM28270m);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final AbstractRunnableC6684h m28272o(boolean onlyBlocking) {
        AbstractRunnableC6684h abstractRunnableC6684h;
        do {
            abstractRunnableC6684h = (AbstractRunnableC6684h) f25681b.get(this);
            if (abstractRunnableC6684h == null || abstractRunnableC6684h.taskContext != onlyBlocking) {
                int i10 = f25683d.get(this);
                int i11 = f25682c.get(this);
                while (i10 != i11) {
                    if (onlyBlocking && f25684e.get(this) == 0) {
                        return null;
                    }
                    i11--;
                    AbstractRunnableC6684h abstractRunnableC6684hM28274q = m28274q(i11, onlyBlocking);
                    if (abstractRunnableC6684hM28274q != null) {
                        return abstractRunnableC6684hM28274q;
                    }
                }
                return null;
            }
        } while (!C13017b.m49676a(f25681b, this, abstractRunnableC6684h, null));
        return abstractRunnableC6684h;
    }

    /* JADX INFO: renamed from: p */
    public final AbstractRunnableC6684h m28273p(int stealingMode) {
        int i10 = f25683d.get(this);
        int i11 = f25682c.get(this);
        boolean z10 = stealingMode == 1;
        while (i10 != i11) {
            if (z10 && f25684e.get(this) == 0) {
                return null;
            }
            int i12 = i10 + 1;
            AbstractRunnableC6684h abstractRunnableC6684hM28274q = m28274q(i10, z10);
            if (abstractRunnableC6684hM28274q != null) {
                return abstractRunnableC6684hM28274q;
            }
            i10 = i12;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractRunnableC6684h m28274q(int index, boolean onlyBlocking) {
        int i10 = index & 127;
        AbstractRunnableC6684h abstractRunnableC6684h = this.buffer.get(i10);
        if (abstractRunnableC6684h == null || abstractRunnableC6684h.taskContext != onlyBlocking || !C3472l.m18515a(this.buffer, i10, abstractRunnableC6684h, null)) {
            return null;
        }
        if (onlyBlocking) {
            f25684e.decrementAndGet(this);
        }
        return abstractRunnableC6684h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final long m28275r(int stealingMode, @NotNull C7250c0<AbstractRunnableC6684h> stolenTaskRef) {
        T tM28270m = stealingMode == 3 ? m28270m() : m28273p(stealingMode);
        if (tM28270m == 0) {
            return m28276s(stealingMode, stolenTaskRef);
        }
        stolenTaskRef.f28156a = tM28270m;
        return -1L;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, iv.h, java.lang.Object] */
    /* JADX INFO: renamed from: s */
    public final long m28276s(int stealingMode, C7250c0<AbstractRunnableC6684h> stolenTaskRef) {
        ?? r10;
        do {
            r10 = (AbstractRunnableC6684h) f25681b.get(this);
            if (r10 == 0) {
                return -2L;
            }
            if (((r10.taskContext ? 1 : 2) & stealingMode) == 0) {
                return -2L;
            }
            long jMo28252a = C6686j.f25679f.mo28252a() - r10.submissionTime;
            long j10 = C6686j.f25675b;
            if (jMo28252a < j10) {
                return j10 - jMo28252a;
            }
        } while (!C13017b.m49676a(f25681b, this, r10, null));
        stolenTaskRef.f28156a = r10;
        return -1L;
    }
}
