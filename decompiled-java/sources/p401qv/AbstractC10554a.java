package p401qv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u000fR\"\u0010\u001f\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m29992d2 = {"Lqv/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "cancelable", "<init>", "(Ljava/lang/String;Z)V", BuildConfig.FLAVOR, "f", "()J", "Lqv/c;", "queue", BuildConfig.FLAVOR, "e", "(Lqv/c;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "Z", "()Z", "c", "Lqv/c;", "d", "()Lqv/c;", "setQueue$okhttp", "J", "g", "(J)V", "nextExecuteNanoTime", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC10554a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean cancelable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public C10556c queue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long nextExecuteNanoTime;

    public AbstractC10554a(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.cancelable = z10;
        this.nextExecuteNanoTime = -1L;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getCancelable() {
        return this.cancelable;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getNextExecuteNanoTime() {
        return this.nextExecuteNanoTime;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final C10556c getQueue() {
        return this.queue;
    }

    /* JADX INFO: renamed from: e */
    public final void m41751e(@NotNull C10556c queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        C10556c c10556c = this.queue;
        if (c10556c == queue) {
            return;
        }
        if (c10556c != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.queue = queue;
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo40428f();

    /* JADX INFO: renamed from: g */
    public final void m41752g(long j10) {
        this.nextExecuteNanoTime = j10;
    }

    @NotNull
    public String toString() {
        return this.name;
    }

    public /* synthetic */ AbstractC10554a(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
