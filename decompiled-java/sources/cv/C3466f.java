package cv;

import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC1012n;
import p157gv.C6026e0;
import p157gv.C6032h0;
import p369pu.InterfaceC10125n;
import p575xu.InterfaceC12973g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;

/* JADX INFO: renamed from: cv.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b$\u001a3\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001aK\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\f\u001a\u00028\u00002\"\b\u0002\u0010\u0011\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010&\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010(\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%\"\u0014\u0010,\u001a\u00020)8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b*\u0010+\"\u0014\u0010.\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+\"\u0014\u00100\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+\"\u0014\u00102\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010+\"\u0014\u00104\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010+\"\u0014\u00106\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010+\"\u0014\u00108\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010+\"\u0014\u0010:\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010+\"\u001a\u0010>\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010+\u001a\u0004\b<\u0010=\"\u0014\u0010@\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010+\"\u0014\u0010B\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010+\"\u0014\u0010D\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010+\"\u0014\u0010F\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010+\"\u0014\u0010H\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010+\"\u0014\u0010J\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010+\"\u0014\u0010L\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010+¨\u0006M"}, m29992d2 = {"E", "Lkotlin/reflect/KFunction2;", BuildConfig.FLAVOR, "Lcv/m;", "y", "()Lxu/g;", "id", "prev", "x", "(JLcv/m;)Lcv/m;", "T", "Lav/n;", "value", "Lkotlin/Function3;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", BuildConfig.FLAVOR, "onCancellation", BuildConfig.FLAVOR, "B", "(Lav/n;Ljava/lang/Object;Lpu/n;)Z", BuildConfig.FLAVOR, "capacity", "A", "(I)J", "counter", "closeStatus", "w", "(JI)J", "pauseEB", "v", "(JZ)J", BuildConfig.FLAVOR, "a", "Lcv/m;", "NULL_SEGMENT", "b", "I", "SEGMENT_SIZE", "c", "EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS", "Lgv/e0;", "d", "Lgv/e0;", "BUFFERED", "e", "IN_BUFFER", "f", "RESUMING_BY_RCV", "g", "RESUMING_BY_EB", "h", "POISONED", "i", "DONE_RCV", "j", "INTERRUPTED_SEND", "k", "INTERRUPTED_RCV", "l", "z", "()Lgv/e0;", "CHANNEL_CLOSED", "m", "SUSPEND", "n", "SUSPEND_NO_WAITER", "o", "FAILED", "p", "NO_RECEIVE_RESULT", "q", "CLOSE_HANDLER_CLOSED", "r", "CLOSE_HANDLER_INVOKED", "s", "NO_CLOSE_CAUSE", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3466f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C3473m<Object> f15088a = new C3473m<>(-1, null, null, 0);

    /* JADX INFO: renamed from: b */
    public static final int f15089b = C6032h0.m26424e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c */
    public static final int f15090c = C6032h0.m26424e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", BacktraceMetrics.defaultTimeBetweenRetriesMs, 0, 0, 12, null);

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final C6026e0 f15091d = new C6026e0("BUFFERED");

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C6026e0 f15092e = new C6026e0("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final C6026e0 f15093f = new C6026e0("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final C6026e0 f15094g = new C6026e0("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final C6026e0 f15095h = new C6026e0("POISONED");

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final C6026e0 f15096i = new C6026e0("DONE_RCV");

    /* JADX INFO: renamed from: j */
    @NotNull
    public static final C6026e0 f15097j = new C6026e0("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k */
    @NotNull
    public static final C6026e0 f15098k = new C6026e0("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l */
    @NotNull
    public static final C6026e0 f15099l = new C6026e0("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m */
    @NotNull
    public static final C6026e0 f15100m = new C6026e0("SUSPEND");

    /* JADX INFO: renamed from: n */
    @NotNull
    public static final C6026e0 f15101n = new C6026e0("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o */
    @NotNull
    public static final C6026e0 f15102o = new C6026e0("FAILED");

    /* JADX INFO: renamed from: p */
    @NotNull
    public static final C6026e0 f15103p = new C6026e0("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q */
    @NotNull
    public static final C6026e0 f15104q = new C6026e0("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r */
    @NotNull
    public static final C6026e0 f15105r = new C6026e0("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s */
    @NotNull
    public static final C6026e0 f15106s = new C6026e0("NO_CLOSE_CAUSE");

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: cv.f$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class a<E> extends C7265k implements Function2<Long, C3473m<E>, C3473m<E>> {

        /* JADX INFO: renamed from: a */
        public static final a f15107a = new a();

        public a() {
            super(2, C3466f.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        /* JADX INFO: renamed from: d */
        public final C3473m<E> m18494d(long j10, C3473m<E> c3473m) {
            return C3466f.m18491x(j10, c3473m);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l10, Object obj) {
            return m18494d(l10.longValue(), (C3473m) obj);
        }
    }

    /* JADX INFO: renamed from: A */
    public static final long m18465A(int i10) {
        if (i10 == 0) {
            return 0L;
        }
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    public static final <T> boolean m18466B(InterfaceC1012n<? super T> interfaceC1012n, T t8, InterfaceC10125n<? super Throwable, ? super T, ? super CoroutineContext, Unit> interfaceC10125n) {
        Object objMo5837J = interfaceC1012n.mo5837J(t8, null, interfaceC10125n);
        if (objMo5837J == null) {
            return false;
        }
        interfaceC1012n.mo5838L(objMo5837J);
        return true;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ boolean m18467C(InterfaceC1012n interfaceC1012n, Object obj, InterfaceC10125n interfaceC10125n, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            interfaceC10125n = null;
        }
        return m18466B(interfaceC1012n, obj, interfaceC10125n);
    }

    /* JADX INFO: renamed from: v */
    public static final long m18489v(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: renamed from: w */
    public static final long m18490w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: renamed from: x */
    public static final <E> C3473m<E> m18491x(long j10, C3473m<E> c3473m) {
        return new C3473m<>(j10, c3473m, c3473m.m18528y(), 0);
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public static final <E> InterfaceC12973g<C3473m<E>> m18492y() {
        return a.f15107a;
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public static final C6026e0 m18493z() {
        return f15099l;
    }
}
