package p019av;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: av.y0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lav/y0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "timeMillis", "Lav/n;", BuildConfig.FLAVOR, "continuation", "A", "(JLav/n;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lav/i1;", "g", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lav/i1;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC1057y0 {

    /* JADX INFO: renamed from: av.y0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static InterfaceC0989i1 m5958a(@NotNull InterfaceC1057y0 interfaceC1057y0, long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
            return C1045v0.m5948a().mo5867g(j10, runnable, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: A */
    void mo5853A(long timeMillis, @NotNull InterfaceC1012n<? super Unit> continuation);

    @NotNull
    /* JADX INFO: renamed from: g */
    InterfaceC0989i1 mo5867g(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context);
}
