package kotlin;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC0965d2;
import p157gv.C6018a0;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ev.y */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080\u0010¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lev/v;", "Lkotlin/coroutines/CoroutineContext;", "currentContext", BuildConfig.FLAVOR, "b", "(Lev/v;Lkotlin/coroutines/CoroutineContext;)V", "Lav/d2;", "collectJob", "d", "(Lav/d2;Lav/d2;)Lav/d2;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4712y {
    /* JADX INFO: renamed from: b */
    public static final void m22288b(@NotNull final C4709v<?> c4709v, @NotNull CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new Function2() { // from class: ev.x
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C4712y.m22289c(c4709v, ((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue() == c4709v.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + c4709v.collectContext + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: renamed from: c */
    public static final int m22289c(C4709v c4709v, int i10, CoroutineContext.Element element) {
        CoroutineContext.InterfaceC7237b<?> key = element.getKey();
        CoroutineContext.Element element2 = c4709v.collectContext.get(key);
        if (key != InterfaceC0965d2.INSTANCE) {
            if (element != element2) {
                return Integer.MIN_VALUE;
            }
            return i10 + 1;
        }
        InterfaceC0965d2 interfaceC0965d2 = (InterfaceC0965d2) element2;
        Intrinsics.m30302d(element, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC0965d2 interfaceC0965d2M22290d = m22290d((InterfaceC0965d2) element, interfaceC0965d2);
        if (interfaceC0965d2M22290d == interfaceC0965d2) {
            return interfaceC0965d2 == null ? i10 : i10 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC0965d2M22290d + ", expected child of " + interfaceC0965d2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final InterfaceC0965d2 m22290d(@Nullable InterfaceC0965d2 interfaceC0965d2, @Nullable InterfaceC0965d2 interfaceC0965d3) {
        while (interfaceC0965d2 != null) {
            if (interfaceC0965d2 == interfaceC0965d3 || !(interfaceC0965d2 instanceof C6018a0)) {
                return interfaceC0965d2;
            }
            interfaceC0965d2 = ((C6018a0) interfaceC0965d2).m5770j0();
        }
        return null;
    }
}
