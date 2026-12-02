package p490uv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import mv.C8422y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4718c;
import p115ew.C4722e;
import p115ew.C4739m0;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4733j0;
import p115ew.InterfaceC4735k0;
import p115ew.InterfaceC4737l0;
import p317nv.C9059q;
import p515vv.WindowCounter;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uv.v */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 62\u00020\u00012\u00020\u0002:\u0004=840B3\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0003¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b,\u0010$J\u000f\u0010-\u001a\u00020\u001eH\u0000¢\u0006\u0004\b-\u0010\"J\u0015\u00100\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001eH\u0000¢\u0006\u0004\b2\u0010\"J\u000f\u00103\u001a\u00020\u001eH\u0000¢\u0006\u0004\b3\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010A\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R*\u0010G\u001a\u00020.2\u0006\u0010B\u001a\u00020.8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u00101R*\u0010J\u001a\u00020.2\u0006\u0010B\u001a\u00020.8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010C\u001a\u0004\bH\u0010E\"\u0004\bI\u00101R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\n0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010LR\u0016\u0010O\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010NR\u001e\u0010&\u001a\u00060PR\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010Q\u001a\u0004\bR\u0010SR\u001e\u0010X\u001a\u00060TR\u00020\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010U\u001a\u0004\bV\u0010WR\u001e\u0010]\u001a\u00060YR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010Z\u001a\u0004\b[\u0010\\R\u001e\u0010_\u001a\u00060YR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010Z\u001a\u0004\b^\u0010\\R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8@@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\b`\u0010b\"\u0004\bc\u0010$R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bd\u0010f\"\u0004\bg\u0010hR\u0011\u0010j\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bi\u0010\u0015R\u0011\u0010l\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bk\u0010\u0015R\u0011\u0010n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bm\u0010\u0015¨\u0006o"}, m29992d2 = {"Luv/v;", BuildConfig.FLAVOR, "Lew/k0;", BuildConfig.FLAVOR, "id", "Luv/o;", "connection", BuildConfig.FLAVOR, "outFinished", "inFinished", "Lmv/y;", "headers", "<init>", "(ILuv/o;ZZLmv/y;)V", "Luv/b;", "errorCode", "Ljava/io/IOException;", "errorException", "h", "(Luv/b;Ljava/io/IOException;)Z", "j", "()Z", "callerIsIdle", "D", "(Z)Lmv/y;", "Lew/m0;", "y", "()Lew/m0;", "F", "rstStatusCode", BuildConfig.FLAVOR, "g", "(Luv/b;Ljava/io/IOException;)V", "cancel", "()V", "i", "(Luv/b;)V", "Lew/g;", Payload.SOURCE, "length", "z", "(Lew/g;I)V", "A", "(Lmv/y;Z)V", "B", "e", BuildConfig.FLAVOR, "delta", "d", "(J)V", "f", "E", "a", "I", "n", "()I", "b", "Luv/o;", "k", "()Luv/o;", "Lvv/a;", "c", "Lvv/a;", "o", "()Lvv/a;", "readBytes", "value", "J", "t", "()J", "C", "writeBytesTotal", "s", "setWriteBytesMaximum$okhttp", "writeBytesMaximum", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "headersQueue", "Z", "hasResponseHeaders", "Luv/v$c;", "Luv/v$c;", "r", "()Luv/v$c;", "Luv/v$b;", "Luv/v$b;", "q", "()Luv/v$b;", "sink", "Luv/v$d;", "Luv/v$d;", "p", "()Luv/v$d;", "readTimeout", "u", "writeTimeout", "l", "Luv/b;", "()Luv/b;", "setErrorCode$okhttp", "m", "Ljava/io/IOException;", "()Ljava/io/IOException;", "setErrorException$okhttp", "(Ljava/io/IOException;)V", "w", "isOpen", "v", "isLocallyInitiated", "x", "isSourceComplete", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11941v implements InterfaceC4735k0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11934o connection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final WindowCounter readBytes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long writeBytesTotal;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long writeBytesMaximum;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<C8422y> headersQueue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean hasResponseHeaders;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final c source;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final b sink;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final d readTimeout;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final d writeTimeout;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public EnumC11921b errorCode;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public IOException errorException;

    /* JADX INFO: renamed from: uv.v$b */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010&\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018\"\u0004\b%\u0010\u0015¨\u0006'"}, m29992d2 = {"Luv/v$b;", "Lew/j0;", BuildConfig.FLAVOR, "finished", "<init>", "(Luv/v;Z)V", "Lew/e;", Payload.SOURCE, BuildConfig.FLAVOR, "byteCount", BuildConfig.FLAVOR, "R2", "(Lew/e;J)V", "flush", "()V", "Lew/m0;", "t", "()Lew/m0;", "close", "outFinishedOnLastFrame", "a", "(Z)V", "Z", "c", "()Z", "setFinished", "b", "Lew/e;", "sendBuffer", "Lmv/y;", "Lmv/y;", "getTrailers", "()Lmv/y;", "setTrailers", "(Lmv/y;)V", "trailers", "d", "setClosed", "closed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class b implements InterfaceC4733j0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean finished;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C4722e sendBuffer = new C4722e();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public C8422y trailers;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public boolean closed;

        public b(boolean z10) {
            this.finished = z10;
        }

        @Override // p115ew.InterfaceC4733j0
        /* JADX INFO: renamed from: R2 */
        public void mo22294R2(@NotNull C4722e source, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            C11941v c11941v = C11941v.this;
            if (!C9059q.f34475b || !Thread.holdsLock(c11941v)) {
                this.sendBuffer.mo22294R2(source, byteCount);
                while (this.sendBuffer.getSize() >= 16384) {
                    m46302a(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c11941v);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m46302a(boolean outFinishedOnLastFrame) throws IOException {
            long jMin;
            boolean z10;
            C11941v c11941v = C11941v.this;
            synchronized (c11941v) {
                try {
                    c11941v.getWriteTimeout().m22336s();
                    while (c11941v.getWriteBytesTotal() >= c11941v.getWriteBytesMaximum() && !this.finished && !this.closed && c11941v.m46287l() == null) {
                        try {
                            c11941v.m46277E();
                        } catch (Throwable th2) {
                            c11941v.getWriteTimeout().m46312A();
                            throw th2;
                        }
                    }
                    c11941v.getWriteTimeout().m46312A();
                    c11941v.m46281f();
                    jMin = Math.min(c11941v.getWriteBytesMaximum() - c11941v.getWriteBytesTotal(), this.sendBuffer.getSize());
                    c11941v.m46275C(c11941v.getWriteBytesTotal() + jMin);
                    z10 = outFinishedOnLastFrame && jMin == this.sendBuffer.getSize();
                    Unit unit = Unit.f28062a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            C11941v.this.getWriteTimeout().m22336s();
            try {
                C11941v.this.getConnection().m46190X0(C11941v.this.getId(), z10, this.sendBuffer, jMin);
            } finally {
                C11941v.this.getWriteTimeout().m46312A();
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C11941v c11941v = C11941v.this;
            if (C9059q.f34475b && Thread.holdsLock(c11941v)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c11941v);
            }
            C11941v c11941v2 = C11941v.this;
            synchronized (c11941v2) {
                if (this.closed) {
                    return;
                }
                boolean z10 = c11941v2.m46287l() == null;
                Unit unit = Unit.f28062a;
                if (!C11941v.this.mo22521b().finished) {
                    boolean z11 = this.sendBuffer.getSize() > 0;
                    if (this.trailers != null) {
                        while (this.sendBuffer.getSize() > 0) {
                            m46302a(false);
                        }
                        C11934o connection = C11941v.this.getConnection();
                        int id2 = C11941v.this.getId();
                        C8422y c8422y = this.trailers;
                        Intrinsics.checkNotNull(c8422y);
                        connection.m46192Y0(id2, z10, C9059q.m37036r(c8422y));
                    } else if (z11) {
                        while (this.sendBuffer.getSize() > 0) {
                            m46302a(true);
                        }
                    } else if (z10) {
                        C11941v.this.getConnection().m46190X0(C11941v.this.getId(), true, null, 0L);
                    }
                }
                C11941v c11941v3 = C11941v.this;
                synchronized (c11941v3) {
                    this.closed = true;
                    Intrinsics.m30302d(c11941v3, "null cannot be cast to non-null type java.lang.Object");
                    c11941v3.notifyAll();
                    Unit unit2 = Unit.f28062a;
                }
                C11941v.this.getConnection().flush();
                C11941v.this.m46280e();
            }
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Flushable
        public void flush() throws IOException {
            C11941v c11941v = C11941v.this;
            if (C9059q.f34475b && Thread.holdsLock(c11941v)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c11941v);
            }
            C11941v c11941v2 = C11941v.this;
            synchronized (c11941v2) {
                c11941v2.m46281f();
                Unit unit = Unit.f28062a;
            }
            while (this.sendBuffer.getSize() > 0) {
                m46302a(false);
                C11941v.this.getConnection().flush();
            }
        }

        @Override // p115ew.InterfaceC4733j0
        @NotNull
        /* JADX INFO: renamed from: t */
        public C4739m0 getTimeout() {
            return C11941v.this.getWriteTimeout();
        }
    }

    /* JADX INFO: renamed from: uv.v$c */
    @Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010%\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010&\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b!\u0010$R$\u0010-\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010/\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b\u001a\u0010\u001e\"\u0004\b.\u0010 ¨\u00060"}, m29992d2 = {"Luv/v$c;", "Lew/l0;", BuildConfig.FLAVOR, "maxByteCount", BuildConfig.FLAVOR, "finished", "<init>", "(Luv/v;JZ)V", "Lew/e;", "sink", "byteCount", "f3", "(Lew/e;J)J", "Lew/g;", Payload.SOURCE, BuildConfig.FLAVOR, "d", "(Lew/g;J)V", "Lew/m0;", "t", "()Lew/m0;", "close", "()V", "read", "g", "(J)V", "a", "J", "b", "Z", "()Z", "e", "(Z)V", "c", "Lew/e;", "getReceiveBuffer", "()Lew/e;", "receiveBuffer", "readBuffer", "Lmv/y;", "Lmv/y;", "getTrailers", "()Lmv/y;", "f", "(Lmv/y;)V", "trailers", "setClosed$okhttp", "closed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class c implements InterfaceC4737l0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long maxByteCount;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean finished;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final C4722e receiveBuffer = new C4722e();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C4722e readBuffer = new C4722e();

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        public C8422y trailers;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean closed;

        public c(long j10, boolean z10) {
            this.maxByteCount = j10;
            this.finished = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final C4722e getReadBuffer() {
            return this.readBuffer;
        }

        @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            C11941v c11941v = C11941v.this;
            synchronized (c11941v) {
                this.closed = true;
                size = this.readBuffer.getSize();
                this.readBuffer.m22384a();
                Intrinsics.m30302d(c11941v, "null cannot be cast to non-null type java.lang.Object");
                c11941v.notifyAll();
                Unit unit = Unit.f28062a;
            }
            if (size > 0) {
                m46311g(size);
            }
            C11941v.this.m46280e();
        }

        /* JADX INFO: renamed from: d */
        public final void m46308d(@NotNull InterfaceC4726g source, long byteCount) throws EOFException {
            boolean z10;
            boolean z11;
            Intrinsics.checkNotNullParameter(source, "source");
            C11941v c11941v = C11941v.this;
            if (C9059q.f34475b && Thread.holdsLock(c11941v)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c11941v);
            }
            long j10 = byteCount;
            while (j10 > 0) {
                synchronized (C11941v.this) {
                    z10 = this.finished;
                    z11 = this.readBuffer.getSize() + j10 > this.maxByteCount;
                    Unit unit = Unit.f28062a;
                }
                if (z11) {
                    source.skip(j10);
                    C11941v.this.m46284i(EnumC11921b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    source.skip(j10);
                    return;
                }
                long jMo22351f3 = source.mo22351f3(this.receiveBuffer, j10);
                if (jMo22351f3 == -1) {
                    throw new EOFException();
                }
                j10 -= jMo22351f3;
                C11941v c11941v2 = C11941v.this;
                synchronized (c11941v2) {
                    try {
                        if (this.closed) {
                            this.receiveBuffer.m22384a();
                        } else {
                            boolean z12 = this.readBuffer.getSize() == 0;
                            this.readBuffer.mo22398h3(this.receiveBuffer);
                            if (z12) {
                                Intrinsics.m30302d(c11941v2, "null cannot be cast to non-null type java.lang.Object");
                                c11941v2.notifyAll();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            m46311g(byteCount);
            C11941v.this.getConnection().getFlowControlListener().mo46106a(C11941v.this.getId(), C11941v.this.getReadBytes(), this.readBuffer.getSize());
        }

        /* JADX INFO: renamed from: e */
        public final void m46309e(boolean z10) {
            this.finished = z10;
        }

        /* JADX INFO: renamed from: f */
        public final void m46310f(@Nullable C8422y c8422y) {
            this.trailers = c8422y;
        }

        @Override // p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
            IOException errorException;
            boolean z10;
            long jMo22351f3;
            Intrinsics.checkNotNullParameter(sink, "sink");
            long j10 = 0;
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            while (true) {
                C11941v c11941v = C11941v.this;
                synchronized (c11941v) {
                    boolean zM46285j = c11941v.m46285j();
                    if (zM46285j) {
                        c11941v.getReadTimeout().m22336s();
                    }
                    try {
                        if (c11941v.m46287l() == null || this.finished) {
                            errorException = null;
                        } else {
                            errorException = c11941v.getErrorException();
                            if (errorException == null) {
                                EnumC11921b enumC11921bM46287l = c11941v.m46287l();
                                Intrinsics.checkNotNull(enumC11921bM46287l);
                                errorException = new C11920a0(enumC11921bM46287l);
                            }
                        }
                        if (this.closed) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (this.readBuffer.getSize() > j10) {
                            C4722e c4722e = this.readBuffer;
                            jMo22351f3 = c4722e.mo22351f3(sink, Math.min(byteCount, c4722e.getSize()));
                            WindowCounter.m47792c(c11941v.getReadBytes(), jMo22351f3, 0L, 2, null);
                            long jM47793a = c11941v.getReadBytes().m47793a();
                            if (errorException == null && jM47793a >= c11941v.getConnection().getOkHttpSettings().m46340c() / 2) {
                                c11941v.getConnection().m46201g1(c11941v.getId(), jM47793a);
                                WindowCounter.m47792c(c11941v.getReadBytes(), 0L, jM47793a, 1, null);
                            }
                        } else {
                            if (!this.finished && errorException == null) {
                                c11941v.m46277E();
                                z10 = true;
                            }
                            jMo22351f3 = -1;
                        }
                        if (zM46285j) {
                            c11941v.getReadTimeout().m46312A();
                        }
                        Unit unit = Unit.f28062a;
                    } catch (Throwable th2) {
                        if (zM46285j) {
                            c11941v.getReadTimeout().m46312A();
                        }
                        throw th2;
                    }
                    throw th;
                }
                C11941v.this.getConnection().getFlowControlListener().mo46106a(C11941v.this.getId(), C11941v.this.getReadBytes(), this.readBuffer.getSize());
                if (!z10) {
                    if (jMo22351f3 != -1) {
                        return jMo22351f3;
                    }
                    if (errorException == null) {
                        return -1L;
                    }
                    throw errorException;
                }
                j10 = 0;
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m46311g(long read) {
            C11941v c11941v = C11941v.this;
            if (!C9059q.f34475b || !Thread.holdsLock(c11941v)) {
                C11941v.this.getConnection().m46189W0(read);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c11941v);
        }

        @Override // p115ew.InterfaceC4737l0
        @NotNull
        /* JADX INFO: renamed from: t */
        public C4739m0 getTimeout() {
            return C11941v.this.getReadTimeout();
        }
    }

    /* JADX INFO: renamed from: uv.v$d */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, m29992d2 = {"Luv/v$d;", "Lew/c;", "<init>", "(Luv/v;)V", BuildConfig.FLAVOR, "z", "()V", "Ljava/io/IOException;", "cause", "v", "(Ljava/io/IOException;)Ljava/io/IOException;", "A", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class d extends C4718c {
        public d() {
        }

        /* JADX INFO: renamed from: A */
        public final void m46312A() throws IOException {
            if (m22337t()) {
                throw mo22339v(null);
            }
        }

        @Override // p115ew.C4718c
        @NotNull
        /* JADX INFO: renamed from: v */
        public IOException mo22339v(@Nullable IOException cause) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (cause != null) {
                socketTimeoutException.initCause(cause);
            }
            return socketTimeoutException;
        }

        @Override // p115ew.C4718c
        /* JADX INFO: renamed from: z */
        public void mo22342z() {
            C11941v.this.m46284i(EnumC11921b.CANCEL);
            C11941v.this.getConnection().m46183Q0();
        }
    }

    public C11941v(int i10, @NotNull C11934o connection, boolean z10, boolean z11, @Nullable C8422y c8422y) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.id = i10;
        this.connection = connection;
        this.readBytes = new WindowCounter(i10);
        this.writeBytesMaximum = connection.getPeerSettings().m46340c();
        ArrayDeque<C8422y> arrayDeque = new ArrayDeque<>();
        this.headersQueue = arrayDeque;
        this.source = new c(connection.getOkHttpSettings().m46340c(), z11);
        this.sink = new b(z10);
        this.readTimeout = new d();
        this.writeTimeout = new d();
        if (c8422y == null) {
            if (!m46297v()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (m46297v()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(c8422y);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m46273A(@NotNull C8422y headers, boolean inFinished) {
        boolean zM46298w;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (C9059q.f34475b && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.hasResponseHeaders && headers.m34572a(":status") == null && headers.m34572a(":method") == null) {
                    mo22520a().m46310f(headers);
                } else {
                    this.hasResponseHeaders = true;
                    this.headersQueue.add(headers);
                }
                if (inFinished) {
                    mo22520a().m46309e(true);
                }
                zM46298w = m46298w();
                Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zM46298w) {
            return;
        }
        this.connection.m46181O0(this.id);
    }

    /* JADX INFO: renamed from: B */
    public final void m46274B(@NotNull EnumC11921b errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        synchronized (this) {
            try {
                if (m46287l() == null) {
                    this.errorCode = errorCode;
                    Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
                    notifyAll();
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m46275C(long j10) {
        this.writeBytesTotal = j10;
    }

    @NotNull
    /* JADX INFO: renamed from: D */
    public final C8422y m46276D(boolean callerIsIdle) {
        C8422y c8422y;
        synchronized (this) {
            while (this.headersQueue.isEmpty() && m46287l() == null) {
                try {
                    boolean z10 = callerIsIdle || m46285j();
                    if (z10) {
                        this.readTimeout.m22336s();
                    }
                    try {
                        m46277E();
                        if (z10) {
                            this.readTimeout.m46312A();
                        }
                    } catch (Throwable th2) {
                        if (z10) {
                            this.readTimeout.m46312A();
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (this.headersQueue.isEmpty()) {
                IOException iOException = this.errorException;
                if (iOException != null) {
                    throw iOException;
                }
                EnumC11921b enumC11921bM46287l = m46287l();
                Intrinsics.checkNotNull(enumC11921bM46287l);
                throw new C11920a0(enumC11921bM46287l);
            }
            C8422y c8422yRemoveFirst = this.headersQueue.removeFirst();
            Intrinsics.checkNotNullExpressionValue(c8422yRemoveFirst, "removeFirst(...)");
            c8422y = c8422yRemoveFirst;
        }
        return c8422y;
    }

    /* JADX INFO: renamed from: E */
    public final void m46277E() throws InterruptedIOException {
        try {
            Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: F */
    public final C4739m0 m46278F() {
        return this.writeTimeout;
    }

    @Override // p115ew.InterfaceC4735k0
    public void cancel() {
        m46284i(EnumC11921b.CANCEL);
    }

    /* JADX INFO: renamed from: d */
    public final void m46279d(long delta) {
        this.writeBytesMaximum += delta;
        if (delta > 0) {
            Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m46280e() {
        boolean z10;
        boolean zM46298w;
        if (C9059q.f34475b && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !mo22520a().getFinished() && mo22520a().getClosed() && (mo22521b().getFinished() || mo22521b().getClosed());
                zM46298w = m46298w();
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            m46282g(EnumC11921b.CANCEL, null);
        } else {
            if (zM46298w) {
                return;
            }
            this.connection.m46181O0(this.id);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m46281f() throws IOException {
        if (mo22521b().getClosed()) {
            throw new IOException("stream closed");
        }
        if (mo22521b().getFinished()) {
            throw new IOException("stream finished");
        }
        if (m46287l() != null) {
            IOException iOException = this.errorException;
            if (iOException != null) {
                throw iOException;
            }
            EnumC11921b enumC11921bM46287l = m46287l();
            Intrinsics.checkNotNull(enumC11921bM46287l);
            throw new C11920a0(enumC11921bM46287l);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m46282g(@NotNull EnumC11921b rstStatusCode, @Nullable IOException errorException) {
        Intrinsics.checkNotNullParameter(rstStatusCode, "rstStatusCode");
        if (m46283h(rstStatusCode, errorException)) {
            this.connection.m46194a1(this.id, rstStatusCode);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m46283h(EnumC11921b errorCode, IOException errorException) {
        if (C9059q.f34475b && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (m46287l() != null) {
                return false;
            }
            this.errorCode = errorCode;
            this.errorException = errorException;
            Intrinsics.m30302d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (mo22520a().getFinished() && mo22521b().getFinished()) {
                return false;
            }
            Unit unit = Unit.f28062a;
            this.connection.m46181O0(this.id);
            return true;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m46284i(@NotNull EnumC11921b errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (m46283h(errorCode, null)) {
            this.connection.m46199e1(this.id, errorCode);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m46285j() {
        return !this.connection.getClient() || mo22521b().getClosed() || mo22521b().getFinished();
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final C11934o getConnection() {
        return this.connection;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final EnumC11921b m46287l() {
        EnumC11921b enumC11921b;
        synchronized (this) {
            enumC11921b = this.errorCode;
        }
        return enumC11921b;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final IOException getErrorException() {
        return this.errorException;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final WindowCounter getReadBytes() {
        return this.readBytes;
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final d getReadTimeout() {
        return this.readTimeout;
    }

    @Override // p115ew.InterfaceC4735k0
    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter and merged with bridge method [inline-methods] */
    public b getSink() {
        return this.sink;
    }

    @Override // p115ew.InterfaceC4735k0
    @NotNull
    /* JADX INFO: renamed from: r, reason: from getter and merged with bridge method [inline-methods] */
    public c getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String() {
        return this.source;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final d getWriteTimeout() {
        return this.writeTimeout;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m46297v() {
        return this.connection.getClient() == ((this.id & 1) == 1);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m46298w() {
        synchronized (this) {
            try {
                if (m46287l() != null) {
                    return false;
                }
                if (mo22520a().getFinished() || mo22520a().getClosed()) {
                    if ((mo22521b().getFinished() || mo22521b().getClosed()) && this.hasResponseHeaders) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m46299x() {
        boolean z10;
        synchronized (this) {
            z10 = mo22520a().getFinished() && mo22520a().getReadBuffer().mo22391c2();
        }
        return z10;
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public final C4739m0 m46300y() {
        return this.readTimeout;
    }

    /* JADX INFO: renamed from: z */
    public final void m46301z(@NotNull InterfaceC4726g source, int length) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!C9059q.f34475b || !Thread.holdsLock(this)) {
            mo22520a().m46308d(source, length);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }
}
