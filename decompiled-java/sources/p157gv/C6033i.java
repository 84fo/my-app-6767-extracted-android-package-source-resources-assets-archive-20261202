package p157gv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.InterfaceC6008e;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC0964d1;
import p019av.AbstractC1003l0;
import p019av.AbstractC1009m1;
import p019av.C0954b1;
import p019av.C0961c3;
import p019av.C0968e0;
import p019av.C1020p;
import p019av.C1037t0;
import p019av.InterfaceC1012n;
import p579y1.C13017b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gv.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00028\u0000H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001e\u00102\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b/\u00100\u0012\u0004\b1\u0010\u0010R\u0014\u00104\u001a\u00020\u001c8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u001c\u00107\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b-\u00108R\u0014\u0010$\u001a\u00020#8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010;R\u001a\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0014R\u0013\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0>8\u0002X\u0082\u0004¨\u0006@"}, m29992d2 = {"Lgv/i;", "T", "Lav/d1;", "Lgu/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Leu/b;", "Lav/l0;", "dispatcher", "continuation", "<init>", "(Lav/l0;Leu/b;)V", BuildConfig.FLAVOR, "r", "()Z", BuildConfig.FLAVOR, "m", "()V", "u", "Lav/p;", "n", "()Lav/p;", "Lav/n;", BuildConfig.FLAVOR, "v", "(Lav/n;)Ljava/lang/Throwable;", "cause", "s", "(Ljava/lang/Throwable;)Z", BuildConfig.FLAVOR, "k", "()Ljava/lang/Object;", "Lzt/n;", "result", "resumeWith", "(Ljava/lang/Object;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "value", "o", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "d", "Lav/l0;", "e", "Leu/b;", "f", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "g", "countOrElement", "getCallerFrame", "()Lgu/e;", "callerFrame", "()Leu/b;", "delegate", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "p", "reusableCancellableContinuation", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6033i<T> extends AbstractC0964d1<T> implements InterfaceC6008e, InterfaceC4681b<T> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f23288h = AtomicReferenceFieldUpdater.newUpdater(C6033i.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 dispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4681b<T> continuation;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Object _state;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Object countOrElement;

    /* JADX WARN: Multi-variable type inference failed */
    public C6033i(@NotNull AbstractC1003l0 abstractC1003l0, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        super(-1);
        this.dispatcher = abstractC1003l0;
        this.continuation = interfaceC4681b;
        this._state = C6035j.f23293a;
        this.countOrElement = C6040l0.m26456g(getContext());
    }

    @Override // p019av.AbstractC0964d1
    @NotNull
    /* JADX INFO: renamed from: e */
    public InterfaceC4681b<T> mo5609e() {
        return this;
    }

    @Override // gu.InterfaceC6008e
    @Nullable
    public InterfaceC6008e getCallerFrame() {
        InterfaceC4681b<T> interfaceC4681b = this.continuation;
        if (interfaceC4681b instanceof InterfaceC6008e) {
            return (InterfaceC6008e) interfaceC4681b;
        }
        return null;
    }

    @Override // eu.InterfaceC4681b
    @NotNull
    public CoroutineContext getContext() {
        return this.continuation.getContext();
    }

    @Override // p019av.AbstractC0964d1
    @Nullable
    /* JADX INFO: renamed from: k */
    public Object mo5613k() {
        Object obj = this._state;
        this._state = C6035j.f23293a;
        return obj;
    }

    /* JADX INFO: renamed from: m */
    public final void m26427m() {
        while (f23288h.get(this) == C6035j.f23294b) {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final C1020p<T> m26428n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23288h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f23288h.set(this, C6035j.f23294b);
                return null;
            }
            if (obj instanceof C1020p) {
                if (C13017b.m49676a(f23288h, this, obj, C6035j.f23294b)) {
                    return (C1020p) obj;
                }
            } else if (obj != C6035j.f23294b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m26429o(@NotNull CoroutineContext context, T value) {
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.mo5817L(context, this);
    }

    /* JADX INFO: renamed from: p */
    public final C1020p<?> m26430p() {
        Object obj = f23288h.get(this);
        if (obj instanceof C1020p) {
            return (C1020p) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m26431r() {
        return f23288h.get(this) != null;
    }

    @Override // eu.InterfaceC4681b
    public void resumeWith(@NotNull Object result) throws C0954b1 {
        Object objM5642b = C0968e0.m5642b(result);
        if (C6035j.m26438d(this.dispatcher, getContext())) {
            this._state = objM5642b;
            this.resumeMode = 0;
            C6035j.m26437c(this.dispatcher, getContext(), this);
            return;
        }
        AbstractC1009m1 abstractC1009m1M5605b = C0961c3.f4322a.m5605b();
        if (abstractC1009m1M5605b.m5829i0()) {
            this._state = objM5642b;
            this.resumeMode = 0;
            abstractC1009m1M5605b.m5826d0(this);
            return;
        }
        abstractC1009m1M5605b.m5828f0(true);
        try {
            CoroutineContext context = getContext();
            Object objM26458i = C6040l0.m26458i(context, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                Unit unit = Unit.f28062a;
                C6040l0.m26455f(context, objM26458i);
                while (abstractC1009m1M5605b.m5832s0()) {
                }
            } catch (Throwable th2) {
                C6040l0.m26455f(context, objM26458i);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                m5612h(th3);
            } finally {
                abstractC1009m1M5605b.m5824Y(true);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m26432s(@NotNull Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23288h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C6026e0 c6026e0 = C6035j.f23294b;
            if (Intrinsics.m30301c(obj, c6026e0)) {
                if (C13017b.m49676a(f23288h, this, c6026e0, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (C13017b.m49676a(f23288h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    @NotNull
    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + C1037t0.m5936c(this.continuation) + ']';
    }

    /* JADX INFO: renamed from: u */
    public final void m26433u() {
        m26427m();
        C1020p<?> c1020pM26430p = m26430p();
        if (c1020pM26430p != null) {
            c1020pM26430p.m5904s();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: v */
    public final Throwable m26434v(@NotNull InterfaceC1012n<?> continuation) {
        C6026e0 c6026e0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23288h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c6026e0 = C6035j.f23294b;
            if (obj != c6026e0) {
                if (obj instanceof Throwable) {
                    if (C13017b.m49676a(f23288h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!C13017b.m49676a(f23288h, this, c6026e0, continuation));
        return null;
    }
}
