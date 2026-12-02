package p115ew;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.c0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m29992d2 = {"Lew/c0;", "Lew/l0;", "Lew/g;", "upstream", "<init>", "(Lew/g;)V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", "Lew/m0;", "t", "()Lew/m0;", BuildConfig.FLAVOR, "close", "()V", "a", "Lew/g;", "b", "Lew/e;", "buffer", "Lew/g0;", "c", "Lew/g0;", "expectedSegment", BuildConfig.FLAVOR, "d", "I", "expectedPos", BuildConfig.FLAVOR, "e", "Z", "closed", "f", "J", "pos", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4719c0 implements InterfaceC4737l0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4726g upstream;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4722e buffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public C4727g0 expectedSegment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int expectedPos;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long pos;

    public C4719c0(@NotNull InterfaceC4726g upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.upstream = upstream;
        C4722e c4722eMo22404l = upstream.mo22404l();
        this.buffer = c4722eMo22404l;
        C4727g0 c4727g0 = c4722eMo22404l.head;
        this.expectedSegment = c4727g0;
        this.expectedPos = c4727g0 != null ? c4727g0.pos : -1;
    }

    @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: f3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo22351f3(@NotNull C4722e sink, long byteCount) {
        C4727g0 c4727g0;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        C4727g0 c4727g1 = this.expectedSegment;
        if (c4727g1 != null) {
            C4727g0 c4727g2 = this.buffer.head;
            if (c4727g1 == c4727g2) {
                int i10 = this.expectedPos;
                Intrinsics.checkNotNull(c4727g2);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (!this.upstream.request(this.pos + 1)) {
            return -1L;
        }
        if (this.expectedSegment == null && (c4727g0 = this.buffer.head) != null) {
            this.expectedSegment = c4727g0;
            Intrinsics.checkNotNull(c4727g0);
            this.expectedPos = c4727g0.pos;
        }
        long jMin = Math.min(byteCount, this.buffer.getSize() - this.pos);
        this.buffer.m22395f(sink, this.pos, jMin);
        this.pos += jMin;
        return jMin;
    }

    @Override // p115ew.InterfaceC4737l0
    @NotNull
    /* JADX INFO: renamed from: t */
    public C4739m0 mo22352t() {
        return this.upstream.mo22352t();
    }
}
