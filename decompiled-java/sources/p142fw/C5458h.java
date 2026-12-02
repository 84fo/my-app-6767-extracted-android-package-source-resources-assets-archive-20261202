package p142fw;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import p115ew.C4716b;
import p115ew.C4722e;
import p115ew.C4727g0;
import p115ew.C4729h0;
import p115ew.InterfaceC4733j0;
import p115ew.InterfaceC4735k0;
import p115ew.InterfaceC4737l0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fw.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002\f\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\f\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lfw/h;", "Lew/k0;", "Ljava/net/Socket;", "socket", "<init>", "(Ljava/net/Socket;)V", BuildConfig.FLAVOR, "cancel", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "Ljava/net/Socket;", "d", "()Ljava/net/Socket;", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "closeBits", "Lew/l0;", "c", "Lew/l0;", "()Lew/l0;", Payload.SOURCE, "Lew/j0;", "Lew/j0;", "()Lew/j0;", "sink", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5458h implements InterfaceC4735k0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Socket socket;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public AtomicInteger closeBits;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4737l0 source;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4733j0 sink;

    /* JADX INFO: renamed from: fw.h$a, reason: from toString */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m29992d2 = {"Lfw/h$a;", "Lew/j0;", "<init>", "(Lfw/h;)V", "Lew/e;", Payload.SOURCE, BuildConfig.FLAVOR, "byteCount", BuildConfig.FLAVOR, "R2", "(Lew/e;J)V", "flush", "()V", "close", "Lfw/n;", "a", "()Lfw/n;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Ljava/io/OutputStream;", "kotlin.jvm.PlatformType", "Ljava/io/OutputStream;", "outputStream", "b", "Lfw/n;", "timeout", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class sink implements InterfaceC4733j0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final OutputStream outputStream;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C5464n timeout;

        public sink() {
            this.outputStream = C5458h.this.getSocket().getOutputStream();
            this.timeout = new C5464n(C5458h.this.getSocket());
        }

        @Override // p115ew.InterfaceC4733j0
        /* JADX INFO: renamed from: R2 */
        public void mo22294R2(@NotNull C4722e source, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            C4716b.m22297b(source.getSize(), 0L, byteCount);
            while (byteCount > 0) {
                this.timeout.mo22529f();
                C4727g0 c4727g0 = source.head;
                Intrinsics.checkNotNull(c4727g0);
                int iMin = (int) Math.min(byteCount, c4727g0.limit - c4727g0.pos);
                C5464n c5464n = this.timeout;
                c5464n.m22336s();
                try {
                    try {
                        this.outputStream.write(c4727g0.data, c4727g0.pos, iMin);
                        Unit unit = Unit.f28062a;
                        if (c5464n.m22337t()) {
                            throw c5464n.m22335p(null);
                        }
                        c4727g0.pos += iMin;
                        long j10 = iMin;
                        byteCount -= j10;
                        source.m22390c0(source.getSize() - j10);
                        if (c4727g0.pos == c4727g0.limit) {
                            source.head = c4727g0.m22433b();
                            C4729h0.m22481b(c4727g0);
                        }
                    } catch (IOException e10) {
                        if (!c5464n.m22337t()) {
                            throw e10;
                        }
                        throw c5464n.m22335p(e10);
                    }
                } catch (Throwable th2) {
                    c5464n.m22337t();
                    throw th2;
                }
            }
        }

        @Override // p115ew.InterfaceC4733j0
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public C5464n getTimeout() {
            return this.timeout;
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C5464n c5464n = this.timeout;
            C5458h c5458h = C5458h.this;
            c5464n.m22336s();
            try {
                try {
                    int iM24948a = C5471u.m24948a(c5458h.closeBits, 1);
                    if (iM24948a == 0) {
                        c5464n.m22337t();
                        return;
                    }
                    if (iM24948a != 3) {
                        if (!c5458h.getSocket().isClosed() && !c5458h.getSocket().isOutputShutdown()) {
                            this.outputStream.flush();
                            try {
                                c5458h.getSocket().shutdownOutput();
                            } catch (UnsupportedOperationException unused) {
                                this.outputStream.close();
                            }
                        }
                        c5464n.m22337t();
                        return;
                    }
                    c5458h.getSocket().close();
                    Unit unit = Unit.f28062a;
                    if (c5464n.m22337t()) {
                        throw c5464n.m22335p(null);
                    }
                    return;
                } catch (IOException e10) {
                    if (!c5464n.m22337t()) {
                        throw e10;
                    }
                    throw c5464n.m22335p(e10);
                }
            } catch (Throwable th2) {
                c5464n.m22337t();
                throw th2;
            }
            c5464n.m22337t();
            throw th2;
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Flushable
        public void flush() throws IOException {
            C5464n c5464n = this.timeout;
            c5464n.m22336s();
            try {
                try {
                    this.outputStream.flush();
                    Unit unit = Unit.f28062a;
                    if (c5464n.m22337t()) {
                        throw c5464n.m22335p(null);
                    }
                } catch (IOException e10) {
                    if (!c5464n.m22337t()) {
                        throw e10;
                    }
                    throw c5464n.m22335p(e10);
                }
            } catch (Throwable th2) {
                c5464n.m22337t();
                throw th2;
            }
        }

        @NotNull
        public String toString() {
            return "sink(" + C5458h.this.getSocket() + ')';
        }
    }

    /* JADX INFO: renamed from: fw.h$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Lfw/h$b;", "Lew/l0;", "<init>", "(Lfw/h;)V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", BuildConfig.FLAVOR, "close", "()V", "Lfw/n;", "a", "()Lfw/n;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Ljava/io/InputStream;", "kotlin.jvm.PlatformType", "Ljava/io/InputStream;", "inputStream", "b", "Lfw/n;", "timeout", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class source implements InterfaceC4737l0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InputStream inputStream;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C5464n timeout;

        public source() {
            this.inputStream = C5458h.this.getSocket().getInputStream();
            this.timeout = new C5464n(C5458h.this.getSocket());
        }

        @Override // p115ew.InterfaceC4737l0
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public C5464n getTimeout() {
            return this.timeout;
        }

        @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C5464n c5464n = this.timeout;
            C5458h c5458h = C5458h.this;
            c5464n.m22336s();
            try {
                try {
                    int iM24948a = C5471u.m24948a(c5458h.closeBits, 2);
                    if (iM24948a == 0) {
                        c5464n.m22337t();
                        return;
                    }
                    if (iM24948a == 3) {
                        c5458h.getSocket().close();
                    } else if (c5458h.getSocket().isClosed() || c5458h.getSocket().isInputShutdown()) {
                        c5464n.m22337t();
                        return;
                    } else {
                        try {
                            c5458h.getSocket().shutdownInput();
                        } catch (UnsupportedOperationException unused) {
                            this.inputStream.close();
                        }
                    }
                    Unit unit = Unit.f28062a;
                    if (c5464n.m22337t()) {
                        throw c5464n.m22335p(null);
                    }
                } catch (Throwable th2) {
                    c5464n.m22337t();
                    throw th2;
                }
            } catch (IOException e10) {
                if (!c5464n.m22337t()) {
                    throw e10;
                }
                throw c5464n.m22335p(e10);
            }
        }

        @Override // p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount == 0) {
                return 0L;
            }
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            this.timeout.mo22529f();
            C4727g0 c4727g0M22396f0 = sink.m22396f0(1);
            int iMin = (int) Math.min(byteCount, 8192 - c4727g0M22396f0.limit);
            try {
                C5464n c5464n = this.timeout;
                c5464n.m22336s();
                try {
                    try {
                        int i10 = this.inputStream.read(c4727g0M22396f0.data, c4727g0M22396f0.limit, iMin);
                        if (c5464n.m22337t()) {
                            throw c5464n.m22335p(null);
                        }
                        if (i10 != -1) {
                            c4727g0M22396f0.limit += i10;
                            long j10 = i10;
                            sink.m22390c0(sink.getSize() + j10);
                            return j10;
                        }
                        if (c4727g0M22396f0.pos != c4727g0M22396f0.limit) {
                            return -1L;
                        }
                        sink.head = c4727g0M22396f0.m22433b();
                        C4729h0.m22481b(c4727g0M22396f0);
                        return -1L;
                    } catch (IOException e10) {
                        if (c5464n.m22337t()) {
                            throw c5464n.m22335p(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    c5464n.m22337t();
                    throw th2;
                }
            } catch (AssertionError e11) {
                if (C5472v.m24950b(e11)) {
                    throw new IOException(e11);
                }
                throw e11;
            }
        }

        @NotNull
        public String toString() {
            return "source(" + C5458h.this.getSocket() + ')';
        }
    }

    public C5458h(@NotNull Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.socket = socket;
        this.closeBits = new AtomicInteger();
        this.source = new source();
        this.sink = new sink();
    }

    @Override // p115ew.InterfaceC4735k0
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public InterfaceC4737l0 getSource() {
        return this.source;
    }

    @Override // p115ew.InterfaceC4735k0
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public InterfaceC4733j0 getSink() {
        return this.sink;
    }

    @Override // p115ew.InterfaceC4735k0
    public void cancel() throws IOException {
        this.socket.close();
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Socket getSocket() {
        return this.socket;
    }

    @NotNull
    public String toString() {
        String string = this.socket.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
