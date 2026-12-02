package p157gv;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p019av.C1013n0;
import p019av.InterfaceC1008m0;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: gv.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "exception", BuildConfig.FLAVOR, "a", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6029g {
    /* JADX INFO: renamed from: a */
    public static final void m26417a(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
        Iterator<InterfaceC1008m0> it = C6027f.m26407a().iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(coroutineContext, th2);
            } catch (Throwable th3) {
                C6027f.m26408b(C1013n0.m5847b(th2, th3));
            }
        }
        try {
            C13927a.m52660a(th2, new C6031h(coroutineContext));
        } catch (Throwable unused) {
        }
        C6027f.m26408b(th2);
    }
}
