package p019av;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.locks.LockSupport;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: av.o1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Lav/o1;", "Lav/m1;", "<init>", "()V", BuildConfig.FLAVOR, "A0", BuildConfig.FLAVOR, "now", "Lav/n1$c;", "delayedTask", "z0", "(JLav/n1$c;)V", "Ljava/lang/Thread;", "x0", "()Ljava/lang/Thread;", "thread", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC1018o1 extends AbstractC1009m1 {
    /* JADX INFO: renamed from: A0 */
    public final void m5875A0() {
        Thread thread = getThread();
        if (Thread.currentThread() != thread) {
            C0957c.m5595a();
            LockSupport.unpark(thread);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: x0 */
    public abstract Thread getThread();

    /* JADX INFO: renamed from: z0 */
    public void mo5876z0(long now, @NotNull AbstractC1014n1.c delayedTask) {
        RunnableC1041u0.f4436i.m5862U0(now, delayedTask);
    }
}
