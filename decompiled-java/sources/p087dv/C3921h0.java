package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.util.Arrays;
import kotlin.AbstractC4687b;
import kotlin.AbstractC4691d;
import kotlin.C4689c;
import kotlin.InterfaceC4704q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0980g2;
import p019av.C1020p;
import p019av.C1028r;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC0989i1;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.C6026e0;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dv.h0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001CB\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001e2\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J/\u0010.\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u0015J\u0019\u00102\u001a\u0004\u0018\u00010\u001a2\u0006\u00101\u001a\u00020\u0003H\u0002¢\u0006\u0004\b2\u00103J\u0017\u0010\u0001\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0001\u00104J\u0019\u00106\u001a\u0004\u0018\u00010\u001a2\u0006\u00105\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b8\u00109J3\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001e2\u0014\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001eH\u0002¢\u0006\u0004\b<\u0010=J\u001e\u0010A\u001a\u00020@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0096@¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\bC\u0010\u0011J\u0018\u0010D\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@¢\u0006\u0004\bD\u0010%J\u000f\u0010E\u001a\u00020\u0016H\u0000¢\u0006\u0004\bE\u0010FJ%\u0010H\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001e2\u0006\u0010G\u001a\u00020\u0016H\u0000¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0003H\u0014¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e2\u0006\u0010L\u001a\u00020\u0007H\u0014¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0013H\u0016¢\u0006\u0004\bO\u0010\u0015J-\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000S2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010UR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010<R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010XR \u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010^\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010<R\u0016\u0010c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010<R\u0014\u0010e\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010FR\u0014\u0010h\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010j\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010gR\u0014\u0010k\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010FR\u0014\u0010m\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010FR\u001a\u0010q\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\bp\u0010\u0015\u001a\u0004\bn\u0010o¨\u0006r"}, m29992d2 = {"Ldv/h0;", "T", "Lev/b;", "Ldv/j0;", "Ldv/b0;", "Ldv/c;", "Lev/q;", BuildConfig.FLAVOR, "replay", "bufferCapacity", "Lcv/a;", "onBufferOverflow", "<init>", "(IILcv/a;)V", "value", BuildConfig.FLAVOR, "R", "(Ljava/lang/Object;)Z", "S", BuildConfig.FLAVOR, "E", "()V", BuildConfig.FLAVOR, "newHead", "B", "(J)V", BuildConfig.FLAVOR, "item", "H", "(Ljava/lang/Object;)V", BuildConfig.FLAVOR, "curBuffer", "curSize", "newSize", "Q", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "G", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "Ldv/h0$a;", "emitter", "y", "(Ldv/h0$a;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "V", "(JJJJ)V", "z", "slot", "U", "(Ldv/j0;)Ljava/lang/Object;", "(Ldv/j0;)J", "index", "M", "(J)Ljava/lang/Object;", "x", "(Ldv/j0;Leu/b;)Ljava/lang/Object;", "Leu/b;", "resumesIn", "I", "([Leu/b;)[Leu/b;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "a", "emit", "X", "()J", "oldIndex", "W", "(J)[Leu/b;", "C", "()Ldv/j0;", "size", "D", "(I)[Ldv/j0;", "k", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Ldv/h;", "g", "(Lkotlin/coroutines/CoroutineContext;ILcv/a;)Ldv/h;", "e", "f", "Lcv/a;", "h", "[Ljava/lang/Object;", "buffer", "i", "J", "replayIndex", "j", "minCollectorIndex", "bufferSize", "l", "queueSize", "K", "head", "O", "()I", "replaySize", "P", "totalSize", "bufferEndIndex", "N", "queueEndIndex", "L", "()Ljava/lang/Object;", "getLastReplayedLocked$annotations", "lastReplayedLocked", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C3921h0<T> extends AbstractC4687b<C3925j0> implements InterfaceC3909b0<T>, InterfaceC3910c<T>, InterfaceC4704q<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int replay;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int bufferCapacity;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EnumC3461a onBufferOverflow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Object[] buffer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long replayIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public long minCollectorIndex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int bufferSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int queueSize;

    /* JADX INFO: renamed from: dv.h0$a */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Ldv/h0$a;", "Lav/i1;", "Ldv/h0;", "flow", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "value", "Leu/b;", BuildConfig.FLAVOR, "cont", "<init>", "(Ldv/h0;JLjava/lang/Object;Leu/b;)V", "a", "()V", "Ldv/h0;", "b", "J", "c", "Ljava/lang/Object;", "d", "Leu/b;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements InterfaceC0989i1 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C3921h0<?> flow;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public long index;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final Object value;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4681b<Unit> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull C3921h0<?> c3921h0, long j10, @Nullable Object obj, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
            this.flow = c3921h0;
            this.index = j10;
            this.value = obj;
            this.cont = interfaceC4681b;
        }

        @Override // p019av.InterfaceC0989i1
        /* JADX INFO: renamed from: a */
        public void mo5685a() {
            this.flow.m19970y(this);
        }
    }

    /* JADX INFO: renamed from: dv.h0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16548a;

        static {
            int[] iArr = new int[EnumC3461a.values().length];
            try {
                iArr[EnumC3461a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3461a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3461a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16548a = iArr;
        }
    }

    /* JADX INFO: renamed from: dv.h0$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.SharedFlowImpl", m26366f = "SharedFlow.kt", m26367l = {387, 394, 397}, m26368m = "collect$suspendImpl")
    public static final class c<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16549t;

        /* JADX INFO: renamed from: u */
        public Object f16550u;

        /* JADX INFO: renamed from: v */
        public Object f16551v;

        /* JADX INFO: renamed from: w */
        public Object f16552w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f16553x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C3921h0<T> f16554y;

        /* JADX INFO: renamed from: z */
        public int f16555z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3921h0<T> c3921h0, InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
            this.f16554y = c3921h0;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16553x = obj;
            this.f16555z |= Integer.MIN_VALUE;
            return C3921h0.m19933A(this.f16554y, null, this);
        }
    }

    public C3921h0(int i10, int i11, @NotNull EnumC3461a enumC3461a) {
        this.replay = i10;
        this.bufferCapacity = i11;
        this.onBufferOverflow = enumC3461a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (((p087dv.C3945t0) r9).m20091b(r0) == r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ <T> Object m19933A(C3921h0<T> c3921h0, InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<?> interfaceC4681b) throws Throwable {
        c cVar;
        C3921h0<T> c3921h1;
        Throwable th2;
        C3925j0 c3925j0;
        InterfaceC3922i<? super T> interfaceC3922i2;
        InterfaceC0965d2 interfaceC0965d2;
        InterfaceC3922i interfaceC3922i3;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f16555z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f16555z = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(c3921h0, interfaceC4681b);
            }
        } else {
            cVar = new c(c3921h0, interfaceC4681b);
        }
        Object obj = cVar.f16553x;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f16555z;
        if (i11 != 0) {
            if (i11 == 1) {
                c3925j0 = (C3925j0) cVar.f16551v;
                InterfaceC3922i<? super T> interfaceC3922i4 = (InterfaceC3922i) cVar.f16550u;
                C3921h0<T> c3921h2 = (C3921h0) cVar.f16549t;
                try {
                    C13947o.m52701b(obj);
                    interfaceC3922i2 = interfaceC3922i4;
                    c3921h0 = c3921h2;
                    try {
                        interfaceC0965d2 = (InterfaceC0965d2) cVar.getContext().get(InterfaceC0965d2.INSTANCE);
                        interfaceC3922i3 = interfaceC3922i2;
                    } catch (Throwable th3) {
                        c3921h1 = c3921h0;
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    c3921h1 = c3921h2;
                }
            } else {
                if (i11 != 2 && i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC0965d2 interfaceC0965d3 = (InterfaceC0965d2) cVar.f16552w;
                c3925j0 = (C3925j0) cVar.f16551v;
                InterfaceC3922i interfaceC3922i5 = (InterfaceC3922i) cVar.f16550u;
                c3921h1 = (C3921h0) cVar.f16549t;
                try {
                    C13947o.m52701b(obj);
                    interfaceC3922i3 = interfaceC3922i5;
                    interfaceC0965d2 = interfaceC0965d3;
                    c3921h0 = c3921h1;
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
            c3921h1.m22254j(c3925j0);
            throw th2;
        }
        C13947o.m52701b(obj);
        C3925j0 c3925j0M22252d = c3921h0.m22252d();
        try {
            if (interfaceC3922i instanceof C3945t0) {
                cVar.f16549t = c3921h0;
                cVar.f16550u = interfaceC3922i;
                cVar.f16551v = c3925j0M22252d;
                cVar.f16555z = 1;
            }
            interfaceC3922i2 = interfaceC3922i;
            c3925j0 = c3925j0M22252d;
            interfaceC0965d2 = (InterfaceC0965d2) cVar.getContext().get(InterfaceC0965d2.INSTANCE);
            interfaceC3922i3 = interfaceC3922i2;
        } catch (Throwable th6) {
            c3921h1 = c3921h0;
            th2 = th6;
            c3925j0 = c3925j0M22252d;
        }
        while (true) {
            Object objM19963U = c3921h0.m19963U(c3925j0);
            if (objM19963U == C3923i0.f16556a) {
                cVar.f16549t = c3921h0;
                cVar.f16550u = interfaceC3922i3;
                cVar.f16551v = c3925j0;
                cVar.f16552w = interfaceC0965d2;
                cVar.f16555z = 2;
                if (c3921h0.m19969x(c3925j0, cVar) == objM24843e) {
                    break;
                }
            } else {
                if (interfaceC0965d2 != null) {
                    C0980g2.m5672h(interfaceC0965d2);
                }
                cVar.f16549t = c3921h0;
                cVar.f16550u = interfaceC3922i3;
                cVar.f16551v = c3925j0;
                cVar.f16552w = interfaceC0965d2;
                cVar.f16555z = 3;
                if (interfaceC3922i3.emit(objM19963U, cVar) == objM24843e) {
                    break;
                }
            }
        }
        return objM24843e;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ <T> Object m19934F(C3921h0<T> c3921h0, T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM19949G;
        return (!c3921h0.mo19922a(t8) && (objM19949G = c3921h0.m19949G(t8, interfaceC4681b)) == C5447c.m24843e()) ? objM19949G : Unit.f28062a;
    }

    /* JADX INFO: renamed from: B */
    public final void m19945B(long newHead) {
        AbstractC4691d[] abstractC4691dArr;
        if (this.nCollectors != 0 && (abstractC4691dArr = this.slots) != null) {
            for (AbstractC4691d abstractC4691d : abstractC4691dArr) {
                if (abstractC4691d != null) {
                    C3925j0 c3925j0 = (C3925j0) abstractC4691d;
                    long j10 = c3925j0.index;
                    if (j10 >= 0 && j10 < newHead) {
                        c3925j0.index = newHead;
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }

    @Override // kotlin.AbstractC4687b
    @NotNull
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C3925j0 mo19967e() {
        return new C3925j0();
    }

    @Override // kotlin.AbstractC4687b
    @NotNull
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public C3925j0[] mo19968i(int size) {
        return new C3925j0[size];
    }

    /* JADX INFO: renamed from: E */
    public final void m19948E() {
        Object[] objArr = this.buffer;
        Intrinsics.checkNotNull(objArr);
        C3923i0.m19978g(objArr, m19953K(), null);
        this.bufferSize--;
        long jM19953K = m19953K() + 1;
        if (this.replayIndex < jM19953K) {
            this.replayIndex = jM19953K;
        }
        if (this.minCollectorIndex < jM19953K) {
            m19945B(jM19953K);
        }
    }

    /* JADX INFO: renamed from: G */
    public final Object m19949G(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        Throwable th2;
        InterfaceC4681b<Unit>[] interfaceC4681bArrM19951I;
        a aVar;
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        InterfaceC4681b<Unit>[] interfaceC4681bArrM19951I2 = C4689c.f18891a;
        synchronized (this) {
            try {
                if (m19960R(t8)) {
                    try {
                        C13946n.Companion companion = C13946n.INSTANCE;
                        c1020p.resumeWith(C13946n.m52691b(Unit.f28062a));
                        interfaceC4681bArrM19951I = m19951I(interfaceC4681bArrM19951I2);
                        aVar = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    try {
                        aVar = new a(this, m19953K() + ((long) m19958P()), t8, c1020p);
                        m19950H(aVar);
                        this.queueSize++;
                        if (this.bufferCapacity == 0) {
                            interfaceC4681bArrM19951I2 = m19951I(interfaceC4681bArrM19951I2);
                        }
                        interfaceC4681bArrM19951I = interfaceC4681bArrM19951I2;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                }
                if (aVar != null) {
                    C1028r.m5925a(c1020p, aVar);
                }
                for (InterfaceC4681b<Unit> interfaceC4681b2 : interfaceC4681bArrM19951I) {
                    if (interfaceC4681b2 != null) {
                        C13946n.Companion companion2 = C13946n.INSTANCE;
                        interfaceC4681b2.resumeWith(C13946n.m52691b(Unit.f28062a));
                    }
                }
                Object objM5908y = c1020p.m5908y();
                if (objM5908y == C5447c.m24843e()) {
                    C6011h.m26375c(interfaceC4681b);
                }
                return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m19950H(Object item) {
        int iM19958P = m19958P();
        Object[] objArrM19959Q = this.buffer;
        if (objArrM19959Q == null) {
            objArrM19959Q = m19959Q(null, 0, 2);
        } else if (iM19958P >= objArrM19959Q.length) {
            objArrM19959Q = m19959Q(objArrM19959Q, iM19958P, objArrM19959Q.length * 2);
        }
        C3923i0.m19978g(objArrM19959Q, m19953K() + ((long) iM19958P), item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [eu.b<kotlin.Unit>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: I */
    public final InterfaceC4681b<Unit>[] m19951I(InterfaceC4681b<Unit>[] resumesIn) {
        AbstractC4691d[] abstractC4691dArr;
        C3925j0 c3925j0;
        InterfaceC4681b<? super Unit> interfaceC4681b;
        int length = resumesIn.length;
        if (this.nCollectors != 0 && (abstractC4691dArr = this.slots) != null) {
            int length2 = abstractC4691dArr.length;
            int i10 = 0;
            resumesIn = resumesIn;
            while (i10 < length2) {
                AbstractC4691d abstractC4691d = abstractC4691dArr[i10];
                if (abstractC4691d != null && (interfaceC4681b = (c3925j0 = (C3925j0) abstractC4691d).cont) != null && m19962T(c3925j0) >= 0) {
                    int length3 = resumesIn.length;
                    resumesIn = resumesIn;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) resumesIn, Math.max(2, resumesIn.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                        resumesIn = objArrCopyOf;
                    }
                    ((InterfaceC4681b[]) resumesIn)[length] = interfaceC4681b;
                    c3925j0.cont = null;
                    length++;
                }
                i10++;
                resumesIn = resumesIn;
            }
        }
        return (InterfaceC4681b[]) resumesIn;
    }

    /* JADX INFO: renamed from: J */
    public final long m19952J() {
        return m19953K() + ((long) this.bufferSize);
    }

    /* JADX INFO: renamed from: K */
    public final long m19953K() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    /* JADX INFO: renamed from: L */
    public final T m19954L() {
        Object[] objArr = this.buffer;
        Intrinsics.checkNotNull(objArr);
        return (T) C3923i0.m19977f(objArr, (this.replayIndex + ((long) m19957O())) - 1);
    }

    /* JADX INFO: renamed from: M */
    public final Object m19955M(long index) {
        Object[] objArr = this.buffer;
        Intrinsics.checkNotNull(objArr);
        Object objM19977f = C3923i0.m19977f(objArr, index);
        return objM19977f instanceof a ? ((a) objM19977f).value : objM19977f;
    }

    /* JADX INFO: renamed from: N */
    public final long m19956N() {
        return m19953K() + ((long) this.bufferSize) + ((long) this.queueSize);
    }

    /* JADX INFO: renamed from: O */
    public final int m19957O() {
        return (int) ((m19953K() + ((long) this.bufferSize)) - this.replayIndex);
    }

    /* JADX INFO: renamed from: P */
    public final int m19958P() {
        return this.bufferSize + this.queueSize;
    }

    /* JADX INFO: renamed from: Q */
    public final Object[] m19959Q(Object[] curBuffer, int curSize, int newSize) {
        if (newSize <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr = new Object[newSize];
        this.buffer = objArr;
        if (curBuffer != null) {
            long jM19953K = m19953K();
            for (int i10 = 0; i10 < curSize; i10++) {
                long j10 = ((long) i10) + jM19953K;
                C3923i0.m19978g(objArr, j10, C3923i0.m19977f(curBuffer, j10));
            }
        }
        return objArr;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m19960R(T value) {
        if (getNCollectors() == 0) {
            return m19961S(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i10 = b.f16548a[this.onBufferOverflow.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                throw new C13944l();
            }
        }
        m19950H(value);
        int i11 = this.bufferSize + 1;
        this.bufferSize = i11;
        if (i11 > this.bufferCapacity) {
            m19948E();
        }
        if (m19957O() > this.replay) {
            m19964V(this.replayIndex + 1, this.minCollectorIndex, m19952J(), m19956N());
        }
        return true;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m19961S(T value) {
        if (this.replay == 0) {
            return true;
        }
        m19950H(value);
        int i10 = this.bufferSize + 1;
        this.bufferSize = i10;
        if (i10 > this.replay) {
            m19948E();
        }
        this.minCollectorIndex = m19953K() + ((long) this.bufferSize);
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final long m19962T(C3925j0 slot) {
        long j10 = slot.index;
        if (j10 >= m19952J() && (this.bufferCapacity > 0 || j10 > m19953K() || this.queueSize == 0)) {
            return -1L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: U */
    public final Object m19963U(C3925j0 slot) {
        Object obj;
        InterfaceC4681b<Unit>[] interfaceC4681bArrM19965W = C4689c.f18891a;
        synchronized (this) {
            try {
                long jM19962T = m19962T(slot);
                if (jM19962T < 0) {
                    obj = C3923i0.f16556a;
                } else {
                    long j10 = slot.index;
                    Object objM19955M = m19955M(jM19962T);
                    slot.index = jM19962T + 1;
                    interfaceC4681bArrM19965W = m19965W(j10);
                    obj = objM19955M;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (InterfaceC4681b<Unit> interfaceC4681b : interfaceC4681bArrM19965W) {
            if (interfaceC4681b != null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC4681b.resumeWith(C13946n.m52691b(Unit.f28062a));
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: V */
    public final void m19964V(long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) {
        long jMin = Math.min(newMinCollectorIndex, newReplayIndex);
        for (long jM19953K = m19953K(); jM19953K < jMin; jM19953K++) {
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            C3923i0.m19978g(objArr, jM19953K, null);
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int) (newBufferEndIndex - jMin);
        this.queueSize = (int) (newQueueEndIndex - newBufferEndIndex);
    }

    @NotNull
    /* JADX INFO: renamed from: W */
    public final InterfaceC4681b<Unit>[] m19965W(long oldIndex) {
        long j10;
        long j11;
        long j12;
        AbstractC4691d[] abstractC4691dArr;
        if (oldIndex > this.minCollectorIndex) {
            return C4689c.f18891a;
        }
        long jM19953K = m19953K();
        long j13 = ((long) this.bufferSize) + jM19953K;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j13++;
        }
        if (this.nCollectors != 0 && (abstractC4691dArr = this.slots) != null) {
            for (AbstractC4691d abstractC4691d : abstractC4691dArr) {
                if (abstractC4691d != null) {
                    long j14 = ((C3925j0) abstractC4691d).index;
                    if (j14 >= 0 && j14 < j13) {
                        j13 = j14;
                    }
                }
            }
        }
        if (j13 <= this.minCollectorIndex) {
            return C4689c.f18891a;
        }
        long jM19952J = m19952J();
        int iMin = getNCollectors() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (jM19952J - j13))) : this.queueSize;
        InterfaceC4681b<Unit>[] interfaceC4681bArr = C4689c.f18891a;
        long j15 = ((long) this.queueSize) + jM19952J;
        if (iMin > 0) {
            interfaceC4681bArr = new InterfaceC4681b[iMin];
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            j12 = 1;
            long j16 = jM19952J;
            int i10 = 0;
            while (true) {
                if (jM19952J >= j15) {
                    j10 = jM19953K;
                    j11 = j13;
                    jM19952J = j16;
                    break;
                }
                Object objM19977f = C3923i0.m19977f(objArr, jM19952J);
                j10 = jM19953K;
                C6026e0 c6026e0 = C3923i0.f16556a;
                if (objM19977f != c6026e0) {
                    Intrinsics.m30302d(objM19977f, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objM19977f;
                    int i11 = i10 + 1;
                    j11 = j13;
                    interfaceC4681bArr[i10] = aVar.cont;
                    C3923i0.m19978g(objArr, jM19952J, c6026e0);
                    C3923i0.m19978g(objArr, j16, aVar.value);
                    long j17 = j16 + 1;
                    if (i11 >= iMin) {
                        jM19952J = j17;
                        break;
                    }
                    i10 = i11;
                    j16 = j17;
                } else {
                    j11 = j13;
                }
                jM19952J++;
                jM19953K = j10;
                j13 = j11;
            }
        } else {
            j10 = jM19953K;
            j11 = j13;
            j12 = 1;
        }
        InterfaceC4681b<Unit>[] interfaceC4681bArr2 = interfaceC4681bArr;
        int i12 = (int) (jM19952J - j10);
        long j18 = getNCollectors() == 0 ? jM19952J : j11;
        long jMax = Math.max(this.replayIndex, jM19952J - ((long) Math.min(this.replay, i12)));
        if (this.bufferCapacity == 0 && jMax < j15) {
            Object[] objArr2 = this.buffer;
            Intrinsics.checkNotNull(objArr2);
            if (Intrinsics.m30301c(C3923i0.m19977f(objArr2, jMax), C3923i0.f16556a)) {
                jM19952J += j12;
                jMax += j12;
            }
        }
        m19964V(jMax, j18, jM19952J, j15);
        m19971z();
        return !(interfaceC4681bArr2.length == 0) ? m19951I(interfaceC4681bArr2) : interfaceC4681bArr2;
    }

    /* JADX INFO: renamed from: X */
    public final long m19966X() {
        long j10 = this.replayIndex;
        if (j10 < this.minCollectorIndex) {
            this.minCollectorIndex = j10;
        }
        return j10;
    }

    @Override // p087dv.InterfaceC3909b0
    /* JADX INFO: renamed from: a */
    public boolean mo19922a(T value) {
        int i10;
        boolean z10;
        InterfaceC4681b<Unit>[] interfaceC4681bArrM19951I = C4689c.f18891a;
        synchronized (this) {
            if (m19960R(value)) {
                interfaceC4681bArrM19951I = m19951I(interfaceC4681bArrM19951I);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (InterfaceC4681b<Unit> interfaceC4681b : interfaceC4681bArrM19951I) {
            if (interfaceC4681b != null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC4681b.resumeWith(C13946n.m52691b(Unit.f28062a));
            }
        }
        return z10;
    }

    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        return m19933A(this, interfaceC3922i, interfaceC4681b);
    }

    @Override // p087dv.InterfaceC3909b0, p087dv.InterfaceC3922i
    @Nullable
    public Object emit(T t8, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m19934F(this, t8, interfaceC4681b);
    }

    @Override // kotlin.InterfaceC4704q
    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC3920h<T> mo19926g(@NotNull CoroutineContext context, int capacity, @NotNull EnumC3461a onBufferOverflow) {
        return C3923i0.m19976e(this, context, capacity, onBufferOverflow);
    }

    @Override // p087dv.InterfaceC3909b0
    /* JADX INFO: renamed from: k */
    public void mo19924k() throws Throwable {
        synchronized (this) {
            try {
                try {
                    m19964V(m19952J(), this.minCollectorIndex, m19952J(), m19956N());
                    Unit unit = Unit.f28062a;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final Object m19969x(C3925j0 c3925j0, InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        synchronized (this) {
            try {
                if (m19962T(c3925j0) < 0) {
                    c3925j0.cont = c1020p;
                } else {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    c1020p.resumeWith(C13946n.m52691b(Unit.f28062a));
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }

    /* JADX INFO: renamed from: y */
    public final void m19970y(a emitter) {
        synchronized (this) {
            if (emitter.index < m19953K()) {
                return;
            }
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            if (C3923i0.m19977f(objArr, emitter.index) != emitter) {
                return;
            }
            C3923i0.m19978g(objArr, emitter.index, C3923i0.f16556a);
            m19971z();
            Unit unit = Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m19971z() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            Intrinsics.checkNotNull(objArr);
            while (this.queueSize > 0 && C3923i0.m19977f(objArr, (m19953K() + ((long) m19958P())) - 1) == C3923i0.f16556a) {
                this.queueSize--;
                C3923i0.m19978g(objArr, m19953K() + ((long) m19958P()), null);
            }
        }
    }
}
