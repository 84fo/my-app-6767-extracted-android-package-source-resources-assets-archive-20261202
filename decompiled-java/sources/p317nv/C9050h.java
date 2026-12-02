package p317nv;

import com.github.luben.zstd.BuildConfig;
import mv.AbstractC8403i0;
import mv.C8389b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4739m0;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nv.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001d¨\u0006\u001e"}, m29992d2 = {"Lnv/h;", "Lmv/i0;", "Lew/l0;", "Lmv/b0;", "mediaType", BuildConfig.FLAVOR, "contentLength", "<init>", "(Lmv/b0;J)V", "f", "()Lmv/b0;", "e", "()J", "Lew/g;", "l3", "()Lew/g;", "Lew/e;", "sink", "byteCount", "f3", "(Lew/e;J)J", "Lew/m0;", "t", "()Lew/m0;", BuildConfig.FLAVOR, "close", "()V", "d", "Lmv/b0;", "J", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9050h extends AbstractC8403i0 implements InterfaceC4737l0 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final C8389b0 mediaType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long contentLength;

    public C9050h(@Nullable C8389b0 c8389b0, long j10) {
        this.mediaType = c8389b0;
        this.contentLength = j10;
    }

    @Override // mv.AbstractC8403i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // mv.AbstractC8403i0
    /* JADX INFO: renamed from: e, reason: from getter */
    public long getContentLength() {
        return this.contentLength;
    }

    @Override // mv.AbstractC8403i0
    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public C8389b0 getMediaType() {
        return this.mediaType;
    }

    @Override // p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: f3 */
    public long mo22351f3(@NotNull C4722e sink, long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // mv.AbstractC8403i0
    @NotNull
    /* JADX INFO: renamed from: l3 */
    public InterfaceC4726g getSource() {
        return C4751v.m22556c(this);
    }

    @Override // p115ew.InterfaceC4737l0
    @NotNull
    /* JADX INFO: renamed from: t */
    public C4739m0 getTimeout() {
        return C4739m0.f19064e;
    }
}
