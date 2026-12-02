package p157gv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC0951a3;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gv.l0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"*\u0010\u0014\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"2\u0010\u0017\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013\"&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00180\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, m29992d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "g", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "countOrElement", "i", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;", "oldState", BuildConfig.FLAVOR, "f", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "Lgv/e0;", "a", "Lgv/e0;", "NO_THREAD_ELEMENTS", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "b", "Lkotlin/jvm/functions/Function2;", "countAll", "Lav/a3;", "c", "findOne", "Lgv/r0;", "d", "updateState", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6040l0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C6026e0 f23304a = new C6026e0("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Function2<Object, CoroutineContext.Element, Object> f23305b = new Function2() { // from class: gv.i0
        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C6040l0.m26453d(obj, (CoroutineContext.Element) obj2);
        }
    };

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final Function2<InterfaceC0951a3<?>, CoroutineContext.Element, InterfaceC0951a3<?>> f23306c = new Function2() { // from class: gv.j0
        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C6040l0.m26454e((InterfaceC0951a3) obj, (CoroutineContext.Element) obj2);
        }
    };

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final Function2<C6052r0, CoroutineContext.Element, C6052r0> f23307d = new Function2() { // from class: gv.k0
        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C6040l0.m26457h((C6052r0) obj, (CoroutineContext.Element) obj2);
        }
    };

    /* JADX INFO: renamed from: d */
    public static final Object m26453d(Object obj, CoroutineContext.Element element) {
        if (!(element instanceof InterfaceC0951a3)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC0951a3<?> m26454e(InterfaceC0951a3<?> interfaceC0951a3, CoroutineContext.Element element) {
        if (interfaceC0951a3 != null) {
            return interfaceC0951a3;
        }
        if (element instanceof InterfaceC0951a3) {
            return (InterfaceC0951a3) element;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final void m26455f(@NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        if (obj == f23304a) {
            return;
        }
        if (obj instanceof C6052r0) {
            ((C6052r0) obj).m26517b(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, f23306c);
        Intrinsics.m30302d(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((InterfaceC0951a3) objFold).restoreThreadContext(coroutineContext, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final Object m26456g(@NotNull CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, f23305b);
        Intrinsics.checkNotNull(objFold);
        return objFold;
    }

    /* JADX INFO: renamed from: h */
    public static final C6052r0 m26457h(C6052r0 c6052r0, CoroutineContext.Element element) {
        if (element instanceof InterfaceC0951a3) {
            InterfaceC0951a3<?> interfaceC0951a3 = (InterfaceC0951a3) element;
            c6052r0.m26516a(interfaceC0951a3, interfaceC0951a3.updateThreadContext(c6052r0.context));
        }
        return c6052r0;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public static final Object m26458i(@NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        if (obj == null) {
            obj = m26456g(coroutineContext);
        }
        if (obj == 0) {
            return f23304a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new C6052r0(coroutineContext, ((Number) obj).intValue()), f23307d);
        }
        Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((InterfaceC0951a3) obj).updateThreadContext(coroutineContext);
    }
}
