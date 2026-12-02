package kotlin;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6011h;
import gu.InterfaceC6008e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0980g2;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13946n;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7312r;

/* JADX INFO: renamed from: ev.v */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, m29992d2 = {"Lev/v;", "T", "Ldv/i;", "Lgu/d;", "Lgu/e;", "collector", "Lkotlin/coroutines/CoroutineContext;", "collectContext", "<init>", "(Ldv/i;Lkotlin/coroutines/CoroutineContext;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lzt/n;", BuildConfig.FLAVOR, "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "releaseIntercepted", "()V", "value", "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "Leu/b;", "uCont", "r", "(Leu/b;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", "p", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "Lev/m;", "exception", "s", "(Lev/m;Ljava/lang/Object;)V", "t", "Ldv/i;", "u", "Lkotlin/coroutines/CoroutineContext;", BuildConfig.FLAVOR, "v", "I", "collectContextSize", "w", "lastEmissionContext", "x", "Leu/b;", "completion_", "getCallerFrame", "()Lgu/e;", "callerFrame", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4709v<T> extends AbstractC6007d implements InterfaceC3922i<T>, InterfaceC6008e {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3922i<T> collector;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext collectContext;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final int collectContextSize;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public CoroutineContext lastEmissionContext;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4681b<? super p638kotlin.Unit> completion_;

    /* JADX WARN: Multi-variable type inference failed */
    public C4709v(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull CoroutineContext coroutineContext) {
        super(C4705r.f18962a, C7242e.f28124a);
        this.collector = interfaceC3922i;
        this.collectContext = coroutineContext;
        this.collectContextSize = ((Number) coroutineContext.fold(0, new Function2() { // from class: ev.u
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C4709v.m22281q(((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue();
    }

    /* JADX INFO: renamed from: q */
    public static final int m22281q(int i10, CoroutineContext.Element element) {
        return i10 + 1;
    }

    @Override // p087dv.InterfaceC3922i
    @Nullable
    public Object emit(T t8, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        try {
            Object objM22283r = m22283r(interfaceC4681b, t8);
            if (objM22283r == C5447c.m24843e()) {
                C6011h.m26375c(interfaceC4681b);
            }
            return objM22283r == C5447c.m24843e() ? objM22283r : p638kotlin.Unit.f28062a;
        } catch (Throwable th2) {
            this.lastEmissionContext = new C4700m(th2, interfaceC4681b.getContext());
            throw th2;
        }
    }

    @Override // gu.AbstractC6004a, gu.InterfaceC6008e
    @Nullable
    public InterfaceC6008e getCallerFrame() {
        InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b = this.completion_;
        if (interfaceC4681b instanceof InterfaceC6008e) {
            return (InterfaceC6008e) interfaceC4681b;
        }
        return null;
    }

    @Override // gu.AbstractC6007d, eu.InterfaceC4681b
    @NotNull
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.lastEmissionContext;
        return coroutineContext == null ? C7242e.f28124a : coroutineContext;
    }

    @Override // gu.AbstractC6004a
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // gu.AbstractC6004a
    @NotNull
    public Object invokeSuspend(@NotNull Object result) {
        Throwable thM52694e = C13946n.m52694e(result);
        if (thM52694e != null) {
            this.lastEmissionContext = new C4700m(thM52694e, getContext());
        }
        InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b = this.completion_;
        if (interfaceC4681b != null) {
            interfaceC4681b.resumeWith(result);
        }
        return C5447c.m24843e();
    }

    /* JADX INFO: renamed from: p */
    public final void m22282p(CoroutineContext currentContext, CoroutineContext previousContext, T value) {
        if (previousContext instanceof C4700m) {
            m22284s((C4700m) previousContext, value);
        }
        C4712y.m22288b(this, currentContext);
    }

    /* JADX INFO: renamed from: r */
    public final Object m22283r(InterfaceC4681b<? super p638kotlin.Unit> uCont, T value) {
        CoroutineContext context = uCont.getContext();
        C0980g2.m5673i(context);
        CoroutineContext coroutineContext = this.lastEmissionContext;
        if (coroutineContext != context) {
            m22282p(context, coroutineContext, value);
            this.lastEmissionContext = context;
        }
        this.completion_ = uCont;
        InterfaceC10125n interfaceC10125n = Function3.f18973a;
        InterfaceC3922i<T> interfaceC3922i = this.collector;
        Intrinsics.m30302d(interfaceC3922i, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Intrinsics.m30302d(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = interfaceC10125n.invoke(interfaceC3922i, value, this);
        if (!Intrinsics.m30301c(objInvoke, C5447c.m24843e())) {
            this.completion_ = null;
        }
        return objInvoke;
    }

    @Override // gu.AbstractC6007d, gu.AbstractC6004a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }

    /* JADX INFO: renamed from: s */
    public final void m22284s(C4700m exception, Object value) {
        throw new IllegalStateException(C7312r.m30613n("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.e + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }
}
