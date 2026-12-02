package p019av;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import p157gv.C6029g;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: av.n0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "exception", BuildConfig.FLAVOR, "a", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "originalException", "thrownException", "b", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C1013n0 {
    /* JADX INFO: renamed from: a */
    public static final void m5846a(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
        if (th2 instanceof C0954b1) {
            th2 = ((C0954b1) th2).getCause();
        }
        try {
            InterfaceC1008m0 interfaceC1008m0 = (InterfaceC1008m0) coroutineContext.get(InterfaceC1008m0.INSTANCE);
            if (interfaceC1008m0 != null) {
                interfaceC1008m0.handleException(coroutineContext, th2);
            } else {
                C6029g.m26417a(coroutineContext, th2);
            }
        } catch (Throwable th3) {
            C6029g.m26417a(coroutineContext, m5847b(th2, th3));
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Throwable m5847b(@NotNull Throwable th2, @NotNull Throwable th3) throws IllegalAccessException, InvocationTargetException {
        if (th2 == th3) {
            return th2;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
        C13927a.m52660a(runtimeException, th2);
        return runtimeException;
    }
}
