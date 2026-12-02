package p019av;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p157gv.C6035j;
import p638kotlin.Metadata;
import p638kotlin.coroutines.C7242e;

/* JADX INFO: renamed from: av.f1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lav/f1;", "Ljava/util/concurrent/Executor;", "Lav/l0;", "dispatcher", "<init>", "(Lav/l0;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", BuildConfig.FLAVOR, "execute", "(Ljava/lang/Runnable;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "Lav/l0;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class ExecutorC0974f1 implements Executor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 dispatcher;

    public ExecutorC0974f1(@NotNull AbstractC1003l0 abstractC1003l0) {
        this.dispatcher = abstractC1003l0;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable block) throws C0954b1 {
        AbstractC1003l0 abstractC1003l0 = this.dispatcher;
        C7242e c7242e = C7242e.f28124a;
        if (C6035j.m26438d(abstractC1003l0, c7242e)) {
            C6035j.m26437c(this.dispatcher, c7242e, block);
        } else {
            block.run();
        }
    }

    @NotNull
    public String toString() {
        return this.dispatcher.getName();
    }
}
