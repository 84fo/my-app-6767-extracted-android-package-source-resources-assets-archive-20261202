package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p157gv.C6018a0;
import p157gv.C6040l0;
import p182hv.C6364a;
import p182hv.C6365b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: av.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000b\u0010\f\u001aU\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\r*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000f\u0010\u0010\u001aO\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lav/p0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lav/r0;", "start", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "Lav/d2;", "c", "(Lav/p0;Lkotlin/coroutines/CoroutineContext;Lav/r0;Lkotlin/jvm/functions/Function2;)Lav/d2;", "T", "Lav/w0;", "a", "(Lav/p0;Lkotlin/coroutines/CoroutineContext;Lav/r0;Lkotlin/jvm/functions/Function2;)Lav/w0;", "e", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class C0997k {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC1049w0<T> m5801a(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull CoroutineContext coroutineContext, @NotNull EnumC1029r0 enumC1029r0, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2) {
        CoroutineContext coroutineContextM5727j = C0993j0.m5727j(interfaceC1021p0, coroutineContext);
        C1053x0 c1005l2 = enumC1029r0.m5930c() ? new C1005l2(coroutineContextM5727j, function2) : new C1053x0(coroutineContextM5727j, true);
        ((AbstractC0947a) c1005l2).m5572W0(enumC1029r0, c1005l2, function2);
        return (InterfaceC1049w0<T>) c1005l2;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC1049w0 m5802b(InterfaceC1021p0 interfaceC1021p0, CoroutineContext coroutineContext, EnumC1029r0 enumC1029r0, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7242e.f28124a;
        }
        if ((i10 & 2) != 0) {
            enumC1029r0 = EnumC1029r0.DEFAULT;
        }
        return C0987i.m5701a(interfaceC1021p0, coroutineContext, enumC1029r0, function2);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final InterfaceC0965d2 m5803c(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull CoroutineContext coroutineContext, @NotNull EnumC1029r0 enumC1029r0, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        CoroutineContext coroutineContextM5727j = C0993j0.m5727j(interfaceC1021p0, coroutineContext);
        AbstractC0947a c1010m2 = enumC1029r0.m5930c() ? new C1010m2(coroutineContextM5727j, function2) : new C1051w2(coroutineContextM5727j, true);
        c1010m2.m5572W0(enumC1029r0, c1010m2, function2);
        return c1010m2;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC0965d2 m5804d(InterfaceC1021p0 interfaceC1021p0, CoroutineContext coroutineContext, EnumC1029r0 enumC1029r0, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7242e.f28124a;
        }
        if ((i10 & 2) != 0) {
            enumC1029r0 = EnumC1029r0.DEFAULT;
        }
        return C0987i.m5703c(interfaceC1021p0, coroutineContext, enumC1029r0, function2);
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static final <T> Object m5805e(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        Object objM5603Y0;
        CoroutineContext context = interfaceC4681b.getContext();
        CoroutineContext coroutineContextM5728k = C0993j0.m5728k(context, coroutineContext);
        C0980g2.m5673i(coroutineContextM5728k);
        if (coroutineContextM5728k == context) {
            C6018a0 c6018a0 = new C6018a0(coroutineContextM5728k, interfaceC4681b);
            objM5603Y0 = C6365b.m27386d(c6018a0, c6018a0, function2);
        } else {
            InterfaceC7241d.Companion bVar = InterfaceC7241d.INSTANCE;
            if (Intrinsics.m30301c(coroutineContextM5728k.get(bVar), context.get(bVar))) {
                C0991i3 c0991i3 = new C0991i3(coroutineContextM5728k, interfaceC4681b);
                CoroutineContext context2 = c0991i3.getContext();
                Object objM26458i = C6040l0.m26458i(context2, null);
                try {
                    Object objM27386d = C6365b.m27386d(c0991i3, c0991i3, function2);
                    C6040l0.m26455f(context2, objM26458i);
                    objM5603Y0 = objM27386d;
                } catch (Throwable th2) {
                    C6040l0.m26455f(context2, objM26458i);
                    throw th2;
                }
            } else {
                C0959c1 c0959c1 = new C0959c1(coroutineContextM5728k, interfaceC4681b);
                C6364a.m27382c(function2, c0959c1, c0959c1);
                objM5603Y0 = c0959c1.m5603Y0();
            }
        }
        if (objM5603Y0 == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5603Y0;
    }
}
