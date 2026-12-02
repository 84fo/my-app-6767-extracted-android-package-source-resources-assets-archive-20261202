package p019av;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p157gv.C6048p0;
import p157gv.C6051r;
import p157gv.InterfaceC6050q0;
import p579y1.C13017b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: av.n1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0004@AB0B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\n\u0010 \u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\n\u0010 \u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0004¢\u0006\u0004\b.\u0010\u0004R$\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00106\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0014\u00108\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b7\u0010%R\u0013\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098\u0002X\u0082\u0004R\u0013\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<098\u0002X\u0082\u0004R\u000b\u0010?\u001a\u00020>8\u0002X\u0082\u0004¨\u0006C"}, m29992d2 = {"Lav/n1;", "Lav/o1;", "Lav/y0;", "<init>", "()V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", BuildConfig.FLAVOR, "M0", "(Ljava/lang/Runnable;)Z", "G0", "()Ljava/lang/Runnable;", BuildConfig.FLAVOR, "K0", "F0", "Lav/n1$c;", "Y0", "(Lav/n1$c;)Z", BuildConfig.FLAVOR, "now", "delayedTask", BuildConfig.FLAVOR, "V0", "(JLav/n1$c;)I", "S0", "shutdown", "timeMillis", "Lav/n;", "continuation", "A", "(JLav/n;)V", "block", "Lav/i1;", "W0", "(JLjava/lang/Runnable;)Lav/i1;", "n0", "()J", "Lkotlin/coroutines/CoroutineContext;", "context", "I", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "I0", "(Ljava/lang/Runnable;)V", "U0", "(JLav/n1$c;)V", "T0", "value", "d", "()Z", "X0", "(Z)V", "isCompleted", "R0", "isEmpty", "e0", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", BuildConfig.FLAVOR, "_queue", "Lav/n1$d;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "c", "a", "b", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC1014n1 extends AbstractC1018o1 implements InterfaceC1057y0 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4403f = AtomicReferenceFieldUpdater.newUpdater(AbstractC1014n1.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4404g = AtomicReferenceFieldUpdater.newUpdater(AbstractC1014n1.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4405h = AtomicIntegerFieldUpdater.newUpdater(AbstractC1014n1.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: av.n1$a */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lav/n1$a;", "Lav/n1$c;", BuildConfig.FLAVOR, "nanoTime", "Lav/n;", BuildConfig.FLAVOR, "cont", "<init>", "(Lav/n1;JLav/n;)V", "run", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "c", "Lav/n;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class a extends c {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC1012n<Unit> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull long j10, InterfaceC1012n<? super Unit> interfaceC1012n) {
            super(j10);
            this.cont = interfaceC1012n;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.mo5836D(AbstractC1014n1.this, Unit.f28062a);
        }

        @Override // p019av.AbstractC1014n1.c
        @NotNull
        public String toString() {
            return super.toString() + this.cont;
        }
    }

    /* JADX INFO: renamed from: av.n1$b */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lav/n1$b;", "Lav/n1$c;", BuildConfig.FLAVOR, "nanoTime", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "<init>", "(JLjava/lang/Runnable;)V", BuildConfig.FLAVOR, "run", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "c", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b extends c {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Runnable block;

        public b(long j10, @NotNull Runnable runnable) {
            super(j10);
            this.block = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.block.run();
        }

        @Override // p019av.AbstractC1014n1.c
        @NotNull
        public String toString() {
            return super.toString() + this.block;
        }
    }

    /* JADX INFO: renamed from: av.n1$c */
    @Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010)\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010*2\f\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010*8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010,\"\u0004\b-\u0010.¨\u00060"}, m29992d2 = {"Lav/n1$c;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", BuildConfig.FLAVOR, "Lav/i1;", "Lgv/q0;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/SynchronizedObject;", BuildConfig.FLAVOR, "nanoTime", "<init>", "(J)V", "other", BuildConfig.FLAVOR, "e", "(Lav/n1$c;)I", "now", BuildConfig.FLAVOR, "k", "(J)Z", "Lav/n1$d;", "delayed", "Lav/n1;", "eventLoop", "h", "(JLav/n1$d;Lav/n1;)I", BuildConfig.FLAVOR, "a", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "J", "_heap", "Ljava/lang/Object;", "b", "I", "getIndex", "()I", "setIndex", "(I)V", "index", "Lgv/p0;", "value", "()Lgv/p0;", "d", "(Lgv/p0;)V", "heap", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static abstract class c implements Runnable, Comparable<c>, InterfaceC0989i1, InterfaceC6050q0 {

        @Nullable
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int index = -1;

        public c(long j10) {
            this.nanoTime = j10;
        }

        @Override // p019av.InterfaceC0989i1
        /* JADX INFO: renamed from: a */
        public final void mo5685a() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == C1026q1.f4422a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.m26486h(this);
                    }
                    this._heap = C1026q1.f4422a;
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p157gv.InterfaceC6050q0
        @Nullable
        /* JADX INFO: renamed from: b */
        public C6048p0<?> mo5868b() {
            Object obj = this._heap;
            if (obj instanceof C6048p0) {
                return (C6048p0) obj;
            }
            return null;
        }

        @Override // p157gv.InterfaceC6050q0
        /* JADX INFO: renamed from: d */
        public void mo5869d(@Nullable C6048p0<?> c6048p0) {
            if (this._heap == C1026q1.f4422a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = c6048p0;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NotNull c other) {
            long j10 = this.nanoTime - other.nanoTime;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // p157gv.InterfaceC6050q0
        public int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: h */
        public final int m5871h(long now, @NotNull d delayed, @NotNull AbstractC1014n1 eventLoop) {
            synchronized (this) {
                if (this._heap == C1026q1.f4422a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        c cVarM26481b = delayed.m26481b();
                        if (eventLoop.m5852d()) {
                            return 1;
                        }
                        if (cVarM26481b == null) {
                            delayed.timeNow = now;
                        } else {
                            long j10 = cVarM26481b.nanoTime;
                            if (j10 - now < 0) {
                                now = j10;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j11 = this.nanoTime;
                        long j12 = delayed.timeNow;
                        if (j11 - j12 < 0) {
                            this.nanoTime = j12;
                        }
                        delayed.m26480a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: k */
        public final boolean m5872k(long now) {
            return now - this.nanoTime >= 0;
        }

        @Override // p157gv.InterfaceC6050q0
        public void setIndex(int i10) {
            this.index = i10;
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* JADX INFO: renamed from: av.n1$d */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lav/n1$d;", "Lgv/p0;", "Lav/n1$c;", BuildConfig.FLAVOR, "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class d extends C6048p0<c> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long timeNow;

        public d(long j10) {
            this.timeNow = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final boolean m5852d() {
        return f4405h.get(this) == 1;
    }

    @Override // p019av.InterfaceC1057y0
    /* JADX INFO: renamed from: A */
    public void mo5853A(long timeMillis, @NotNull InterfaceC1012n<? super Unit> continuation) {
        long jM5923c = C1026q1.m5923c(timeMillis);
        if (jM5923c < 4611686018427387903L) {
            C0957c.m5595a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jM5923c + jNanoTime, continuation);
            m5862U0(jNanoTime, aVar);
            C1028r.m5925a(continuation, aVar);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m5854F0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4403f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (C13017b.m49676a(f4403f, this, null, C1026q1.f4423b)) {
                    return;
                }
            } else if (obj instanceof C6051r) {
                ((C6051r) obj).m26503d();
                return;
            } else {
                if (obj == C1026q1.f4423b) {
                    return;
                }
                C6051r c6051r = new C6051r(8, true);
                Intrinsics.m30302d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c6051r.m26500a((Runnable) obj);
                if (C13017b.m49676a(f4403f, this, obj, c6051r)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final Runnable m5855G0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4403f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof C6051r) {
                Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C6051r c6051r = (C6051r) obj;
                Object objM26510m = c6051r.m26510m();
                if (objM26510m != C6051r.f23322h) {
                    return (Runnable) objM26510m;
                }
                C13017b.m49676a(f4403f, this, obj, c6051r.m26509l());
            } else {
                if (obj == C1026q1.f4423b) {
                    return null;
                }
                if (C13017b.m49676a(f4403f, this, obj, null)) {
                    Intrinsics.m30302d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    @Override // p019av.AbstractC1003l0
    /* JADX INFO: renamed from: I */
    public final void mo4963I(@NotNull CoroutineContext context, @NotNull Runnable block) {
        mo5856I0(block);
    }

    /* JADX INFO: renamed from: I0 */
    public void mo5856I0(@NotNull Runnable task) {
        m5857K0();
        if (m5858M0(task)) {
            m5875A0();
        } else {
            RunnableC1041u0.f4436i.mo5856I0(task);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final void m5857K0() {
        c cVarM26487i;
        d dVar = (d) f4404g.get(this);
        if (dVar == null || dVar.m26483e()) {
            return;
        }
        C0957c.m5595a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    c cVarM26481b = dVar.m26481b();
                    cVarM26487i = null;
                    if (cVarM26481b != null) {
                        c cVar = cVarM26481b;
                        cVarM26487i = cVar.m5872k(jNanoTime) ? m5858M0(cVar) : false ? dVar.m26487i(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (cVarM26487i != null);
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m5858M0(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4403f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m5852d()) {
                return false;
            }
            if (obj == null) {
                if (C13017b.m49676a(f4403f, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof C6051r) {
                Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C6051r c6051r = (C6051r) obj;
                int iM26500a = c6051r.m26500a(task);
                if (iM26500a == 0) {
                    return true;
                }
                if (iM26500a == 1) {
                    C13017b.m49676a(f4403f, this, obj, c6051r.m26509l());
                } else if (iM26500a == 2) {
                    return false;
                }
            } else {
                if (obj == C1026q1.f4423b) {
                    return false;
                }
                C6051r c6051r2 = new C6051r(8, true);
                Intrinsics.m30302d(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c6051r2.m26500a((Runnable) obj);
                c6051r2.m26500a(task);
                if (C13017b.m49676a(f4403f, this, obj, c6051r2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m5859R0() {
        if (!m5830k0()) {
            return false;
        }
        d dVar = (d) f4404g.get(this);
        if (dVar != null && !dVar.m26483e()) {
            return false;
        }
        Object obj = f4403f.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C6051r) {
            return ((C6051r) obj).m26507j();
        }
        return obj == C1026q1.f4423b;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m5860S0() {
        c cVarM26488j;
        C0957c.m5595a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f4404g.get(this);
            if (dVar == null || (cVarM26488j = dVar.m26488j()) == null) {
                return;
            } else {
                mo5876z0(jNanoTime, cVarM26488j);
            }
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final void m5861T0() {
        f4403f.set(this, null);
        f4404g.set(this, null);
    }

    /* JADX INFO: renamed from: U0 */
    public final void m5862U0(long now, @NotNull c delayedTask) {
        int iM5863V0 = m5863V0(now, delayedTask);
        if (iM5863V0 == 0) {
            if (m5866Y0(delayedTask)) {
                m5875A0();
            }
        } else if (iM5863V0 == 1) {
            mo5876z0(now, delayedTask);
        } else if (iM5863V0 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final int m5863V0(long now, c delayedTask) {
        if (m5852d()) {
            return 1;
        }
        d dVar = (d) f4404g.get(this);
        if (dVar == null) {
            C13017b.m49676a(f4404g, this, null, new d(now));
            Object obj = f4404g.get(this);
            Intrinsics.checkNotNull(obj);
            dVar = (d) obj;
        }
        return delayedTask.m5871h(now, dVar, this);
    }

    @NotNull
    /* JADX INFO: renamed from: W0 */
    public final InterfaceC0989i1 m5864W0(long timeMillis, @NotNull Runnable block) {
        long jM5923c = C1026q1.m5923c(timeMillis);
        if (jM5923c >= 4611686018427387903L) {
            return C1027q2.f4424a;
        }
        C0957c.m5595a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jM5923c + jNanoTime, block);
        m5862U0(jNanoTime, bVar);
        return bVar;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m5865X0(boolean z10) {
        f4405h.set(this, z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m5866Y0(c task) {
        d dVar = (d) f4404g.get(this);
        return (dVar != null ? dVar.m26484f() : null) == task;
    }

    @Override // p019av.AbstractC1009m1
    /* JADX INFO: renamed from: e0 */
    public long mo5827e0() {
        c cVarM26484f;
        if (super.mo5827e0() == 0) {
            return 0L;
        }
        Object obj = f4403f.get(this);
        if (obj != null) {
            if (!(obj instanceof C6051r)) {
                return obj == C1026q1.f4423b ? Long.MAX_VALUE : 0L;
            }
            if (!((C6051r) obj).m26507j()) {
                return 0L;
            }
        }
        d dVar = (d) f4404g.get(this);
        if (dVar == null || (cVarM26484f = dVar.m26484f()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVarM26484f.nanoTime;
        C0957c.m5595a();
        return C7285d.m30409d(j10 - System.nanoTime(), 0L);
    }

    @Override // p019av.InterfaceC1057y0
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC0989i1 mo5867g(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return InterfaceC1057y0.a.m5958a(this, j10, runnable, coroutineContext);
    }

    @Override // p019av.AbstractC1009m1
    /* JADX INFO: renamed from: n0 */
    public long mo5831n0() {
        if (m5832s0()) {
            return 0L;
        }
        m5857K0();
        Runnable runnableM5855G0 = m5855G0();
        if (runnableM5855G0 == null) {
            return mo5827e0();
        }
        runnableM5855G0.run();
        return 0L;
    }

    @Override // p019av.AbstractC1009m1
    public void shutdown() {
        C0961c3.f4322a.m5606c();
        m5865X0(true);
        m5854F0();
        while (mo5831n0() <= 0) {
        }
        m5860S0();
    }
}
