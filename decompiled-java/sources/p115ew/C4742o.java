package p115ew;

import com.github.luben.zstd.BuildConfig;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0002\u001a\u00020\u00018\u0007@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0004¨\u0006\u001e"}, m29992d2 = {"Lew/o;", "Lew/m0;", "delegate", "<init>", "(Lew/m0;)V", "j", "(Lew/m0;)Lew/o;", BuildConfig.FLAVOR, "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "g", "(JLjava/util/concurrent/TimeUnit;)Lew/m0;", BuildConfig.FLAVOR, "e", "()Z", "c", "()J", "deadlineNanoTime", "d", "(J)Lew/m0;", "b", "()Lew/m0;", "a", BuildConfig.FLAVOR, "f", "()V", "Lew/m0;", "i", "setDelegate", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C4742o extends C4739m0 {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public C4739m0 delegate;

    public C4742o(@NotNull C4739m0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // p115ew.C4739m0
    @NotNull
    /* JADX INFO: renamed from: a */
    public C4739m0 mo22524a() {
        return this.delegate.mo22524a();
    }

    @Override // p115ew.C4739m0
    @NotNull
    /* JADX INFO: renamed from: b */
    public C4739m0 mo22525b() {
        return this.delegate.mo22525b();
    }

    @Override // p115ew.C4739m0
    /* JADX INFO: renamed from: c */
    public long mo22526c() {
        return this.delegate.mo22526c();
    }

    @Override // p115ew.C4739m0
    @NotNull
    /* JADX INFO: renamed from: d */
    public C4739m0 mo22527d(long deadlineNanoTime) {
        return this.delegate.mo22527d(deadlineNanoTime);
    }

    @Override // p115ew.C4739m0
    /* JADX INFO: renamed from: e */
    public boolean getHasDeadline() {
        return this.delegate.getHasDeadline();
    }

    @Override // p115ew.C4739m0
    /* JADX INFO: renamed from: f */
    public void mo22529f() throws InterruptedIOException {
        this.delegate.mo22529f();
    }

    @Override // p115ew.C4739m0
    @NotNull
    /* JADX INFO: renamed from: g */
    public C4739m0 mo22530g(long timeout, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.delegate.mo22530g(timeout, unit);
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final C4739m0 getDelegate() {
        return this.delegate;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C4742o m22536j(@NotNull C4739m0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        return this;
    }
}
