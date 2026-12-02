package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.InterfaceC6008e;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p157gv.AbstractC6020b0;
import p157gv.C6026e0;
import p157gv.C6033i;
import p369pu.InterfaceC10125n;
import p579y1.C13017b;
import p634zt.C13933d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.p */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J[\u0010/\u001a\u0004\u0018\u00010\u001e\"\u0004\b\u0001\u0010(2\u0006\u0010\"\u001a\u00020)2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b/\u00100JK\u00102\u001a\u0004\u0018\u000101\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0002042\b\u0010*\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0016H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0016H\u0016¢\u0006\u0004\b9\u00108J\u000f\u0010(\u001a\u00020\rH\u0001¢\u0006\u0004\b(\u0010\u000fJ\u0011\u0010:\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\u00162\b\u0010<\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b?\u0010\u0013J\u0017\u0010@\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020B2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bC\u0010DJC\u0010F\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00160+2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010E\u001a\u00028\u0001¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00102\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0011\u0010L\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\bL\u0010;J\u000f\u0010M\u001a\u00020\u0016H\u0000¢\u0006\u0004\bM\u00108J\u001d\u0010P\u001a\u00020\u00162\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0016¢\u0006\u0004\bP\u0010!J-\u0010R\u001a\u00020\u00162\u0006\u0010E\u001a\u00028\u00002\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010QH\u0016¢\u0006\u0004\bR\u0010SJC\u0010T\u001a\u00020\u0016\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010E\u001a\u00028\u00012 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\bT\u0010UJ#\u0010W\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010V\u001a\u00020\tH\u0016¢\u0006\u0004\bW\u0010XJ)\u0010Z\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160Qj\u0002`YH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020BH\u0000¢\u0006\u0004\b\\\u0010]JI\u0010^\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2\"\b\u0002\u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0000¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0016H\u0000¢\u0006\u0004\b`\u00108JO\u0010a\u001a\u0004\u0018\u00010\u001e\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010E\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\ba\u0010bJ\u0019\u0010d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010c\u001a\u00020\u0010H\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020\u00162\u0006\u0010f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bg\u0010!J\u001b\u0010i\u001a\u00020\u0016*\u00020h2\u0006\u0010E\u001a\u00028\u0000H\u0016¢\u0006\u0004\bi\u0010jJ\u001b\u0010k\u001a\u00020\u0016*\u00020h2\u0006\u0010c\u001a\u00020\u0010H\u0016¢\u0006\u0004\bk\u0010lJ\u001f\u0010m\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bm\u0010nJ\u001b\u0010o\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020qH\u0014¢\u0006\u0004\bt\u0010sR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001a\u0010|\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bw\u0010y\u001a\u0004\bz\u0010{R\u0016\u0010~\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010\u001dR\u0015\u0010\u0080\u0001\u001a\u00020q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010sR\u0017\u0010\"\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010;R\u0016\u0010\u0083\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u000fR\u0015\u0010\u0084\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\u000fR\u001f\u0010\u0087\u0001\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\r\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004R\u0015\u0010\u008b\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u008a\u00018\u0002X\u0082\u0004R\u0015\u0010\u008c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u008a\u00018\u0002X\u0082\u0004¨\u0006\u008d\u0001"}, m29992d2 = {"Lav/p;", "T", "Lav/d1;", "Lav/n;", "Lgu/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lav/k3;", "Leu/b;", "delegate", BuildConfig.FLAVOR, "resumeMode", "<init>", "(Leu/b;I)V", BuildConfig.FLAVOR, "M", "()Z", BuildConfig.FLAVOR, "cause", "r", "(Ljava/lang/Throwable;)Z", "Lgv/b0;", "segment", BuildConfig.FLAVOR, "q", "(Lgv/b0;Ljava/lang/Throwable;)V", "Z", "X", "Lav/i1;", "H", "()Lav/i1;", BuildConfig.FLAVOR, "handler", "I", "(Ljava/lang/Object;)V", "state", "N", "(Ljava/lang/Object;Ljava/lang/Object;)V", "mode", "v", "(I)V", "R", "Lav/r2;", "proposedUpdate", "Lkotlin/Function3;", "Lkotlin/coroutines/CoroutineContext;", "onCancellation", "idempotent", "W", "(Lav/r2;Ljava/lang/Object;ILpu/n;Ljava/lang/Object;)Ljava/lang/Object;", "Lgv/e0;", "Y", "(Ljava/lang/Object;Ljava/lang/Object;Lpu/n;)Lgv/e0;", BuildConfig.FLAVOR, "n", "(Ljava/lang/Object;)Ljava/lang/Void;", "u", "()V", "G", "k", "()Ljava/lang/Object;", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "t", "P", "(Ljava/lang/Throwable;)V", "Lav/m;", "o", "(Lav/m;Ljava/lang/Throwable;)V", "value", "p", "(Lpu/n;Ljava/lang/Throwable;Ljava/lang/Object;)V", "Lav/d2;", "parent", "w", "(Lav/d2;)Ljava/lang/Throwable;", "y", "Q", "Lzt/n;", "result", "resumeWith", "Lkotlin/Function1;", "S", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "C", "(Ljava/lang/Object;Lpu/n;)V", "index", "c", "(Lgv/b0;I)V", "Lkotlinx/coroutines/CompletionHandler;", "j", "(Lkotlin/jvm/functions/Function1;)V", "K", "(Lav/m;)V", "U", "(Ljava/lang/Object;ILpu/n;)V", "s", "J", "(Ljava/lang/Object;Ljava/lang/Object;Lpu/n;)Ljava/lang/Object;", "exception", "l", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "L", "Lav/l0;", "D", "(Lav/l0;Ljava/lang/Object;)V", "i", "(Lav/l0;Ljava/lang/Throwable;)V", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "O", "d", "Leu/b;", "e", "()Leu/b;", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "x", "parentHandle", "A", "stateDebugRepresentation", "z", "b", "isActive", "isCompleted", "getCallerFrame", "()Lgu/e;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C1020p<T> extends AbstractC0964d1<T> implements InterfaceC1012n<T>, InterfaceC6008e, InterfaceC1001k3 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4415f = AtomicIntegerFieldUpdater.newUpdater(C1020p.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4416g = AtomicReferenceFieldUpdater.newUpdater(C1020p.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4417h = AtomicReferenceFieldUpdater.newUpdater(C1020p.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4681b<T> delegate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    /* JADX WARN: Multi-variable type inference failed */
    public C1020p(@NotNull InterfaceC4681b<? super T> interfaceC4681b, int i10) {
        super(i10);
        this.delegate = interfaceC4681b;
        this.context = interfaceC4681b.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0962d.f4324a;
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m5880T(Function1 function1, Throwable th2, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th2);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V */
    public static /* synthetic */ void m5881V(C1020p c1020p, Object obj, int i10, InterfaceC10125n interfaceC10125n, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            interfaceC10125n = null;
        }
        c1020p.m5894U(obj, i10, interfaceC10125n);
    }

    /* JADX INFO: renamed from: A */
    public final String m5883A() {
        Object objM5909z = m5909z();
        if (objM5909z instanceof InterfaceC1031r2) {
            return "Active";
        }
        return objM5909z instanceof C1032s ? "Cancelled" : "Completed";
    }

    @Override // p019av.InterfaceC1012n
    /* JADX INFO: renamed from: C */
    public <R extends T> void mo5835C(R value, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        m5894U(value, this.resumeMode, onCancellation);
    }

    @Override // p019av.InterfaceC1012n
    /* JADX INFO: renamed from: D */
    public void mo5836D(@NotNull AbstractC1003l0 abstractC1003l0, T t8) {
        InterfaceC4681b<T> interfaceC4681b = this.delegate;
        C6033i c6033i = interfaceC4681b instanceof C6033i ? (C6033i) interfaceC4681b : null;
        m5881V(this, t8, (c6033i != null ? c6033i.dispatcher : null) == abstractC1003l0 ? 4 : this.resumeMode, null, 4, null);
    }

    /* JADX INFO: renamed from: G */
    public void m5884G() {
        InterfaceC0989i1 interfaceC0989i1M5885H = m5885H();
        if (interfaceC0989i1M5885H != null && mo5840d()) {
            interfaceC0989i1M5885H.mo5685a();
            f4417h.set(this, C1027q2.f4424a);
        }
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceC0989i1 m5885H() {
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) getContext().get(InterfaceC0965d2.INSTANCE);
        if (interfaceC0965d2 == null) {
            return null;
        }
        InterfaceC0989i1 interfaceC0989i1M5697l = C0985h2.m5697l(interfaceC0965d2, false, new C1036t(this), 1, null);
        C13017b.m49676a(f4417h, this, null, interfaceC0989i1M5697l);
        return interfaceC0989i1M5697l;
    }

    /* JADX INFO: renamed from: I */
    public final void m5886I(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4416g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0962d) {
                if (C13017b.m49676a(f4416g, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof InterfaceC1007m) || (obj instanceof AbstractC6020b0)) {
                m5889N(handler, obj);
            } else {
                if (obj instanceof C0958c0) {
                    C0958c0 c0958c0 = (C0958c0) obj;
                    if (!c0958c0.m5598c()) {
                        m5889N(handler, obj);
                    }
                    if (obj instanceof C1032s) {
                        Throwable th2 = c0958c0.cause;
                        if (handler instanceof InterfaceC1007m) {
                            m5900o((InterfaceC1007m) handler, th2);
                            return;
                        } else {
                            Intrinsics.m30302d(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m5902q((AbstractC6020b0) handler, th2);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        m5889N(handler, obj);
                    }
                    if (handler instanceof AbstractC6020b0) {
                        return;
                    }
                    Intrinsics.m30302d(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC1007m interfaceC1007m = (InterfaceC1007m) handler;
                    if (completedContinuation.m5589c()) {
                        m5900o(interfaceC1007m, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (C13017b.m49676a(f4416g, this, obj, CompletedContinuation.m5587b(completedContinuation, null, interfaceC1007m, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof AbstractC6020b0) {
                        return;
                    }
                    Intrinsics.m30302d(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (C13017b.m49676a(f4416g, this, obj, new CompletedContinuation(obj, (InterfaceC1007m) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    @Override // p019av.InterfaceC1012n
    @Nullable
    /* JADX INFO: renamed from: J */
    public <R extends T> Object mo5837J(R value, @Nullable Object idempotent, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        return m5897Y(value, idempotent, onCancellation);
    }

    /* JADX INFO: renamed from: K */
    public final void m5887K(@NotNull InterfaceC1007m handler) {
        m5886I(handler);
    }

    @Override // p019av.InterfaceC1012n
    /* JADX INFO: renamed from: L */
    public void mo5838L(@NotNull Object token) {
        m5906v(this.resumeMode);
    }

    /* JADX INFO: renamed from: M */
    public final boolean m5888M() {
        if (!C0969e1.m5646c(this.resumeMode)) {
            return false;
        }
        InterfaceC4681b<T> interfaceC4681b = this.delegate;
        Intrinsics.m30302d(interfaceC4681b, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C6033i) interfaceC4681b).m26431r();
    }

    /* JADX INFO: renamed from: N */
    public final void m5889N(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: O */
    public String mo5784O() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: P */
    public final void m5890P(@NotNull Throwable cause) {
        if (m5903r(cause)) {
            return;
        }
        mo5844t(cause);
        m5905u();
    }

    /* JADX INFO: renamed from: Q */
    public final void m5891Q() {
        Throwable thM26434v;
        InterfaceC4681b<T> interfaceC4681b = this.delegate;
        C6033i c6033i = interfaceC4681b instanceof C6033i ? (C6033i) interfaceC4681b : null;
        if (c6033i == null || (thM26434v = c6033i.m26434v(this)) == null) {
            return;
        }
        m5904s();
        mo5844t(thM26434v);
    }

    /* JADX INFO: renamed from: R */
    public final boolean m5892R() {
        Object obj = f4416g.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            m5904s();
            return false;
        }
        f4415f.set(this, 536870911);
        f4416g.set(this, C0962d.f4324a);
        return true;
    }

    /* JADX INFO: renamed from: S */
    public void m5893S(T value, @Nullable final Function1<? super Throwable, Unit> onCancellation) {
        m5894U(value, this.resumeMode, onCancellation != null ? new InterfaceC10125n() { // from class: av.o
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C1020p.m5880T(onCancellation, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        } : null);
    }

    /* JADX INFO: renamed from: U */
    public final <R> void m5894U(R proposedUpdate, int resumeMode, @Nullable InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4416g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC1031r2)) {
                R r10 = proposedUpdate;
                InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> interfaceC10125n = onCancellation;
                if (obj instanceof C1032s) {
                    C1032s c1032s = (C1032s) obj;
                    if (c1032s.m5933e()) {
                        if (interfaceC10125n != null) {
                            m5901p(interfaceC10125n, c1032s.cause, r10);
                            return;
                        }
                        return;
                    }
                }
                m5899n(r10);
                throw new C13933d();
            }
            R r11 = proposedUpdate;
            int i10 = resumeMode;
            InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> interfaceC10125n2 = onCancellation;
            if (C13017b.m49676a(f4416g, this, obj, m5895W((InterfaceC1031r2) obj, r11, i10, interfaceC10125n2, null))) {
                m5905u();
                m5906v(i10);
                return;
            } else {
                proposedUpdate = r11;
                resumeMode = i10;
                onCancellation = interfaceC10125n2;
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public final <R> Object m5895W(InterfaceC1031r2 state, R proposedUpdate, int resumeMode, InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof C0958c0) {
            return proposedUpdate;
        }
        if ((C0969e1.m5645b(resumeMode) || idempotent != null) && !(onCancellation == null && !(state instanceof InterfaceC1007m) && idempotent == null)) {
            return new CompletedContinuation(proposedUpdate, state instanceof InterfaceC1007m ? (InterfaceC1007m) state : null, onCancellation, idempotent, null, 16, null);
        }
        return proposedUpdate;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m5896X() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4415f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f4415f.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    /* JADX INFO: renamed from: Y */
    public final <R> C6026e0 m5897Y(R proposedUpdate, Object idempotent, InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4416g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC1031r2)) {
                Object obj2 = idempotent;
                if ((obj instanceof CompletedContinuation) && obj2 != null && ((CompletedContinuation) obj).idempotentResume == obj2) {
                    return C1024q.f4421a;
                }
                return null;
            }
            R r10 = proposedUpdate;
            Object obj3 = idempotent;
            InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> interfaceC10125n = onCancellation;
            if (C13017b.m49676a(f4416g, this, obj, m5895W((InterfaceC1031r2) obj, r10, this.resumeMode, interfaceC10125n, obj3))) {
                m5905u();
                return C1024q.f4421a;
            }
            proposedUpdate = r10;
            onCancellation = interfaceC10125n;
            idempotent = obj3;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m5898Z() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4415f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f4415f.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    @Override // p019av.AbstractC0964d1
    /* JADX INFO: renamed from: a */
    public void mo5608a(@Nullable Object takenState, @NotNull Throwable cause) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4416g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof InterfaceC1031r2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C0958c0) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.m5589c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = cause;
                th2 = th3;
                if (C13017b.m49676a(f4416g, this, obj, CompletedContinuation.m5587b(completedContinuation, null, null, null, null, th3, 15, null))) {
                    completedContinuation.m5590d(this, th2);
                    return;
                }
            } else {
                th2 = cause;
                if (C13017b.m49676a(f4416g, this, obj, new CompletedContinuation(obj, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            cause = th2;
        }
    }

    @Override // p019av.InterfaceC1012n
    /* JADX INFO: renamed from: b */
    public boolean mo5839b() {
        return m5909z() instanceof InterfaceC1031r2;
    }

    @Override // p019av.InterfaceC1001k3
    /* JADX INFO: renamed from: c */
    public void mo5814c(@NotNull AbstractC6020b0<?> segment, int index) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4415f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if ((i10 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ((i10 >> 29) << 29) + index));
        m5886I(segment);
    }

    @Override // p019av.InterfaceC1012n
    /* JADX INFO: renamed from: d */
    public boolean mo5840d() {
        return !(m5909z() instanceof InterfaceC1031r2);
    }

    @Override // p019av.AbstractC0964d1
    @NotNull
    /* JADX INFO: renamed from: e */
    public final InterfaceC4681b<T> mo5609e() {
        return this.delegate;
    }

    @Override // p019av.AbstractC0964d1
    @Nullable
    /* JADX INFO: renamed from: f */
    public Throwable mo5610f(@Nullable Object state) {
        Throwable thMo5610f = super.mo5610f(state);
        if (thMo5610f != null) {
            return thMo5610f;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p019av.AbstractC0964d1
    /* JADX INFO: renamed from: g */
    public <T> T mo5611g(@Nullable Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // gu.InterfaceC6008e
    @Nullable
    public InterfaceC6008e getCallerFrame() {
        InterfaceC4681b<T> interfaceC4681b = this.delegate;
        if (interfaceC4681b instanceof InterfaceC6008e) {
            return (InterfaceC6008e) interfaceC4681b;
        }
        return null;
    }

    @Override // eu.InterfaceC4681b
    @NotNull
    public CoroutineContext getContext() {
        return this.context;
    }

    @Override // p019av.InterfaceC1012n
    /* JADX INFO: renamed from: i */
    public void mo5841i(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull Throwable th2) {
        InterfaceC4681b<T> interfaceC4681b = this.delegate;
        C6033i c6033i = interfaceC4681b instanceof C6033i ? (C6033i) interfaceC4681b : null;
        m5881V(this, new C0958c0(th2, false, 2, null), (c6033i != null ? c6033i.dispatcher : null) == abstractC1003l0 ? 4 : this.resumeMode, null, 4, null);
    }

    @Override // p019av.InterfaceC1012n
    /* JADX INFO: renamed from: j */
    public void mo5842j(@NotNull Function1<? super Throwable, Unit> handler) {
        C1028r.m5927c(this, new InterfaceC1007m.a(handler));
    }

    @Override // p019av.AbstractC0964d1
    @Nullable
    /* JADX INFO: renamed from: k */
    public Object mo5613k() {
        return m5909z();
    }

    @Override // p019av.InterfaceC1012n
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo5843l(@NotNull Throwable exception) {
        return m5897Y(new C0958c0(exception, false, 2, null), null, null);
    }

    /* JADX INFO: renamed from: n */
    public final Void m5899n(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    /* JADX INFO: renamed from: o */
    public final void m5900o(@NotNull InterfaceC1007m handler, @Nullable Throwable cause) {
        try {
            handler.mo5640d(cause);
        } catch (Throwable th2) {
            C1013n0.m5846a(getContext(), new C0963d0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final <R> void m5901p(@NotNull InterfaceC10125n<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation, @NotNull Throwable cause, R value) {
        try {
            onCancellation.invoke(cause, value, getContext());
        } catch (Throwable th2) {
            C1013n0.m5846a(getContext(), new C0963d0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5902q(AbstractC6020b0<?> segment, Throwable cause) {
        int i10 = f4415f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.mo18524s(i10, cause, getContext());
        } catch (Throwable th2) {
            C1013n0.m5846a(getContext(), new C0963d0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m5903r(Throwable cause) {
        if (!m5888M()) {
            return false;
        }
        InterfaceC4681b<T> interfaceC4681b = this.delegate;
        Intrinsics.m30302d(interfaceC4681b, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C6033i) interfaceC4681b).m26432s(cause);
    }

    @Override // eu.InterfaceC4681b
    public void resumeWith(@NotNull Object result) {
        m5881V(this, C0968e0.m5643c(result, this), this.resumeMode, null, 4, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m5904s() {
        InterfaceC0989i1 interfaceC0989i1M5907x = m5907x();
        if (interfaceC0989i1M5907x == null) {
            return;
        }
        interfaceC0989i1M5907x.mo5685a();
        f4417h.set(this, C1027q2.f4424a);
    }

    @Override // p019av.InterfaceC1012n
    /* JADX INFO: renamed from: t */
    public boolean mo5844t(@Nullable Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4416g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC1031r2)) {
                return false;
            }
        } while (!C13017b.m49676a(f4416g, this, obj, new C1032s(this, cause, (obj instanceof InterfaceC1007m) || (obj instanceof AbstractC6020b0))));
        InterfaceC1031r2 interfaceC1031r2 = (InterfaceC1031r2) obj;
        if (interfaceC1031r2 instanceof InterfaceC1007m) {
            m5900o((InterfaceC1007m) obj, cause);
        } else if (interfaceC1031r2 instanceof AbstractC6020b0) {
            m5902q((AbstractC6020b0) obj, cause);
        }
        m5905u();
        m5906v(this.resumeMode);
        return true;
    }

    @NotNull
    public String toString() {
        return mo5784O() + '(' + C1037t0.m5936c(this.delegate) + "){" + m5883A() + "}@" + C1037t0.m5935b(this);
    }

    /* JADX INFO: renamed from: u */
    public final void m5905u() {
        if (m5888M()) {
            return;
        }
        m5904s();
    }

    /* JADX INFO: renamed from: v */
    public final void m5906v(int mode) {
        if (m5896X()) {
            return;
        }
        C0969e1.m5644a(this, mode);
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    public Throwable mo5785w(@NotNull InterfaceC0965d2 parent) {
        return parent.mo5618k();
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC0989i1 m5907x() {
        return (InterfaceC0989i1) f4417h.get(this);
    }

    @Nullable
    /* JADX INFO: renamed from: y */
    public final Object m5908y() {
        InterfaceC0965d2 interfaceC0965d2;
        boolean zM5888M = m5888M();
        if (m5898Z()) {
            if (m5907x() == null) {
                m5885H();
            }
            if (zM5888M) {
                m5891Q();
            }
            return C5447c.m24843e();
        }
        if (zM5888M) {
            m5891Q();
        }
        Object objM5909z = m5909z();
        if (objM5909z instanceof C0958c0) {
            throw ((C0958c0) objM5909z).cause;
        }
        if (!C0969e1.m5645b(this.resumeMode) || (interfaceC0965d2 = (InterfaceC0965d2) getContext().get(InterfaceC0965d2.INSTANCE)) == null || interfaceC0965d2.mo5574b()) {
            return mo5611g(objM5909z);
        }
        CancellationException cancellationExceptionMo5618k = interfaceC0965d2.mo5618k();
        mo5608a(objM5909z, cancellationExceptionMo5618k);
        throw cancellationExceptionMo5618k;
    }

    @Nullable
    /* JADX INFO: renamed from: z */
    public final Object m5909z() {
        return f4416g.get(this);
    }
}
