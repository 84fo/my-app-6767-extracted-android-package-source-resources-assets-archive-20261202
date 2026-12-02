package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.InterfaceC6008e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;

/* JADX INFO: renamed from: av.j0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u00020\u0016H\u0080\u0010¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lav/p0;", "Lkotlin/coroutines/CoroutineContext;", "context", "j", "(Lav/p0;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "addedContext", "k", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", BuildConfig.FLAVOR, "h", "(Lkotlin/coroutines/CoroutineContext;)Z", "originalContext", "appendContext", "isNewCoroutine", "d", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Z)Lkotlin/coroutines/CoroutineContext;", "Leu/b;", BuildConfig.FLAVOR, "oldValue", "Lav/i3;", "m", "(Leu/b;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Lav/i3;", "Lgu/e;", "l", "(Lgu/e;)Lav/i3;", BuildConfig.FLAVOR, "g", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0993j0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public static final CoroutineContext m5721d(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z10) {
        boolean zM5725h = m5725h(coroutineContext);
        boolean zM5725h2 = m5725h(coroutineContext2);
        if (!zM5725h && !zM5725h2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final C7250c0 c7250c0 = new C7250c0();
        c7250c0.f28156a = coroutineContext2;
        C7242e c7242e = C7242e.f28124a;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(c7242e, new Function2() { // from class: av.h0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C0993j0.m5722e(c7250c0, z10, (CoroutineContext) obj, (CoroutineContext.Element) obj2);
            }
        });
        if (zM5725h2) {
            c7250c0.f28156a = ((CoroutineContext) c7250c0.f28156a).fold(c7242e, new Function2() { // from class: av.i0
                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0993j0.m5723f((CoroutineContext) obj, (CoroutineContext.Element) obj2);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) c7250c0.f28156a);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, kotlin.coroutines.CoroutineContext] */
    /* JADX INFO: renamed from: e */
    public static final CoroutineContext m5722e(C7250c0 c7250c0, boolean z10, CoroutineContext coroutineContext, CoroutineContext.Element element) {
        if (!(element instanceof InterfaceC0973f0)) {
            return coroutineContext.plus(element);
        }
        CoroutineContext.Element element2 = ((CoroutineContext) c7250c0.f28156a).get(element.getKey());
        if (element2 == null) {
            return coroutineContext.plus(z10 ? ((InterfaceC0973f0) element).copyForChild() : (InterfaceC0973f0) element);
        }
        c7250c0.f28156a = ((CoroutineContext) c7250c0.f28156a).minusKey(element.getKey());
        return coroutineContext.plus(((InterfaceC0973f0) element).mergeForChild(element2));
    }

    /* JADX INFO: renamed from: f */
    public static final CoroutineContext m5723f(CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return element instanceof InterfaceC0973f0 ? coroutineContext.plus(((InterfaceC0973f0) element).copyForChild()) : coroutineContext.plus(element);
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static final String m5724g(@NotNull CoroutineContext coroutineContext) {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m5725h(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new Function2() { // from class: av.g0
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C0993j0.m5726i(((Boolean) obj).booleanValue(), (CoroutineContext.Element) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m5726i(boolean z10, CoroutineContext.Element element) {
        return z10 || (element instanceof InterfaceC0973f0);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final CoroutineContext m5727j(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextM5721d = m5721d(interfaceC1021p0.getCoroutineContext(), coroutineContext, true);
        return (coroutineContextM5721d == C0979g1.m5661a() || coroutineContextM5721d.get(InterfaceC7241d.INSTANCE) != null) ? coroutineContextM5721d : coroutineContextM5721d.plus(C0979g1.m5661a());
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final CoroutineContext m5728k(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2) {
        return !m5725h(coroutineContext2) ? coroutineContext.plus(coroutineContext2) : m5721d(coroutineContext, coroutineContext2, false);
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public static final C0991i3<?> m5729l(@NotNull InterfaceC6008e interfaceC6008e) {
        while (!(interfaceC6008e instanceof C0959c1) && (interfaceC6008e = interfaceC6008e.getCallerFrame()) != null) {
            if (interfaceC6008e instanceof C0991i3) {
                return (C0991i3) interfaceC6008e;
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public static final C0991i3<?> m5730m(@NotNull InterfaceC4681b<?> interfaceC4681b, @NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        if (!(interfaceC4681b instanceof InterfaceC6008e) || coroutineContext.get(C0996j3.f4381a) == null) {
            return null;
        }
        C0991i3<?> c0991i3M5729l = m5729l((InterfaceC6008e) interfaceC4681b);
        if (c0991i3M5729l != null) {
            c0991i3M5729l.m5715a1(coroutineContext, obj);
        }
        return c0991i3M5729l;
    }
}
