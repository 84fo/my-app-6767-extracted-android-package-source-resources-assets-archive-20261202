package p581y3;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: y3.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005J\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, m29992d2 = {"Ly3/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialValue", "<init>", "(Z)V", "value", BuildConfig.FLAVOR, "b", "a", "()Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "delegate", "datastore-preferences-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C13043b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean delegate;

    public C13043b(boolean z10) {
        this.delegate = new AtomicBoolean(z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m49831a() {
        return this.delegate.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m49832b(boolean value) {
        this.delegate.set(value);
    }
}
