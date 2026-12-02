package p115ew;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ew.q */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0016\u0010!\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m29992d2 = {"Lew/q;", "Lew/l0;", "Lew/g;", Payload.SOURCE, "Ljava/util/zip/Inflater;", "inflater", "<init>", "(Lew/g;Ljava/util/zip/Inflater;)V", "(Lew/l0;Ljava/util/zip/Inflater;)V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", "a", BuildConfig.FLAVOR, "b", "()Z", "Lew/m0;", "t", "()Lew/m0;", BuildConfig.FLAVOR, "close", "()V", "c", "Lew/g;", "Ljava/util/zip/Inflater;", BuildConfig.FLAVOR, "I", "bufferBytesHeldByInflater", "d", "Z", "closed", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4746q implements InterfaceC4737l0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4726g source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Inflater inflater;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int bufferBytesHeldByInflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean closed;

    public C4746q(@NotNull InterfaceC4726g source, @NotNull Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.source = source;
        this.inflater = inflater;
    }

    /* JADX INFO: renamed from: a */
    public final long m22546a(@NotNull C4722e sink, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (byteCount == 0) {
            return 0L;
        }
        try {
            C4727g0 c4727g0M22396f0 = sink.m22396f0(1);
            int iMin = (int) Math.min(byteCount, 8192 - c4727g0M22396f0.limit);
            m22547b();
            int iInflate = this.inflater.inflate(c4727g0M22396f0.data, c4727g0M22396f0.limit, iMin);
            m22548c();
            if (iInflate > 0) {
                c4727g0M22396f0.limit += iInflate;
                long j10 = iInflate;
                sink.m22390c0(sink.getSize() + j10);
                return j10;
            }
            if (c4727g0M22396f0.pos == c4727g0M22396f0.limit) {
                sink.head = c4727g0M22396f0.m22433b();
                C4729h0.m22481b(c4727g0M22396f0);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m22547b() {
        if (!this.inflater.needsInput()) {
            return false;
        }
        if (this.source.mo22391c2()) {
            return true;
        }
        C4727g0 c4727g0 = this.source.getBufferField().head;
        Intrinsics.checkNotNull(c4727g0);
        int i10 = c4727g0.limit;
        int i11 = c4727g0.pos;
        int i12 = i10 - i11;
        this.bufferBytesHeldByInflater = i12;
        this.inflater.setInput(c4727g0.data, i11, i12);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m22548c() {
        int i10 = this.bufferBytesHeldByInflater;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.inflater.getRemaining();
        this.bufferBytesHeldByInflater -= remaining;
        this.source.skip(remaining);
    }

    @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.inflater.end();
        this.closed = true;
        this.source.close();
    }

    @Override // p115ew.InterfaceC4737l0
    /* JADX INFO: renamed from: f3 */
    public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            long jM22546a = m22546a(sink, byteCount);
            if (jM22546a > 0) {
                return jM22546a;
            }
            if (this.inflater.finished() || this.inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.source.mo22391c2());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p115ew.InterfaceC4737l0
    @NotNull
    /* JADX INFO: renamed from: t */
    public C4739m0 getTimeout() {
        return this.source.getTimeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4746q(@NotNull InterfaceC4737l0 source, @NotNull Inflater inflater) {
        this(C4751v.m22556c(source), inflater);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
