package p579y1;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.ExecutionException;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC1012n;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: y1.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Ly1/g;", "T", "Ljava/lang/Runnable;", "Lpe/x;", "futureToObserve", "Lav/n;", "continuation", "<init>", "(Lpe/x;Lav/n;)V", BuildConfig.FLAVOR, "run", "()V", "a", "Lpe/x;", "getFutureToObserve", "()Lpe/x;", "b", "Lav/n;", "getContinuation", "()Lav/n;", "concurrent-futures-ktx"}, m29993k = 1, m29994mv = {1, 4, 0})
public final class RunnableC13022g<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceFutureC10017x<T> futureToObserve;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1012n<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC13022g(@NotNull InterfaceFutureC10017x<T> futureToObserve, @NotNull InterfaceC1012n<? super T> continuation) {
        Intrinsics.m30303e(futureToObserve, "futureToObserve");
        Intrinsics.m30303e(continuation, "continuation");
        this.futureToObserve = futureToObserve;
        this.continuation = continuation;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.futureToObserve.isCancelled()) {
            InterfaceC1012n.a.m5845a(this.continuation, null, 1, null);
            return;
        }
        try {
            InterfaceC1012n<T> interfaceC1012n = this.continuation;
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012n.resumeWith(C13946n.m52691b(AbstractC13016a.m49659r(this.futureToObserve)));
        } catch (ExecutionException e10) {
            InterfaceC1012n<T> interfaceC1012n2 = this.continuation;
            Throwable thM49689c = C13020e.m49689c(e10);
            C13946n.Companion companion2 = C13946n.INSTANCE;
            interfaceC1012n2.resumeWith(C13946n.m52691b(C13947o.m52700a(thM49689c)));
        }
    }
}
