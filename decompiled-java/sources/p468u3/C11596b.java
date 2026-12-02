package p468u3;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: u3.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u0007J\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0007R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u000e"}, m29992d2 = {"Lu3/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialValue", "<init>", "(I)V", "c", "()I", "a", "b", "d", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "delegate", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11596b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger delegate;

    public C11596b(int i10) {
        this.delegate = new AtomicInteger(i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m45009a() {
        return this.delegate.decrementAndGet();
    }

    /* JADX INFO: renamed from: b */
    public final int m45010b() {
        return this.delegate.get();
    }

    /* JADX INFO: renamed from: c */
    public final int m45011c() {
        return this.delegate.getAndIncrement();
    }

    /* JADX INFO: renamed from: d */
    public final int m45012d() {
        return this.delegate.incrementAndGet();
    }
}
