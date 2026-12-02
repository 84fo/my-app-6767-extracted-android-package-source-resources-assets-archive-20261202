package p019av;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: av.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aN\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "block", "a", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class C0992j {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: a */
    public static final <T> T m5716a(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2) {
        AbstractC1009m1 abstractC1009m1M5604a;
        CoroutineContext coroutineContextM5727j;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC7241d interfaceC7241d = (InterfaceC7241d) coroutineContext.get(InterfaceC7241d.INSTANCE);
        if (interfaceC7241d == null) {
            abstractC1009m1M5604a = C0961c3.f4322a.m5605b();
            coroutineContextM5727j = C0993j0.m5727j(C1050w1.f4445a, coroutineContext.plus(abstractC1009m1M5604a));
        } else {
            AbstractC1009m1 abstractC1009m1 = interfaceC7241d instanceof AbstractC1009m1 ? (AbstractC1009m1) interfaceC7241d : null;
            if (abstractC1009m1 == null) {
                abstractC1009m1M5604a = C0961c3.f4322a.m5604a();
            } else {
                AbstractC1009m1 abstractC1009m2 = abstractC1009m1.m5833w0() ? abstractC1009m1 : null;
                if (abstractC1009m2 == null) {
                    abstractC1009m1M5604a = C0961c3.f4322a.m5604a();
                } else {
                    abstractC1009m1M5604a = abstractC1009m2;
                }
            }
            coroutineContextM5727j = C0993j0.m5727j(C1050w1.f4445a, coroutineContext);
        }
        C0977g c0977g = new C0977g(coroutineContextM5727j, threadCurrentThread, abstractC1009m1M5604a);
        c0977g.m5572W0(EnumC1029r0.DEFAULT, c0977g, function2);
        return (T) c0977g.m5659X0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m5717b(CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7242e.f28124a;
        }
        return C0987i.m5705e(coroutineContext, function2);
    }
}
