package lv;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: lv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Llv/a;", "Ljava/util/concurrent/Executor;", "<init>", "()V", "Ljava/lang/Runnable;", "r", BuildConfig.FLAVOR, "execute", "(Ljava/lang/Runnable;)V", "kotlinx-coroutines-play-services"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class ExecutorC7725a implements Executor {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final ExecutorC7725a f29377a = new ExecutorC7725a();

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable r10) {
        r10.run();
    }
}
