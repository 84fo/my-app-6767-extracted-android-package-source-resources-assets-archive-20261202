package p431rv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.AbstractC8416s;
import mv.C8397f0;
import mv.C8401h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4738m;
import p115ew.AbstractC4740n;
import p115ew.C4722e;
import p115ew.C4751v;
import p115ew.InterfaceC4733j0;
import p115ew.InterfaceC4735k0;
import p115ew.InterfaceC4737l0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sv.C11127h;
import sv.InterfaceC11123d;

/* JADX INFO: renamed from: rv.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u000261B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u000e¢\u0006\u0004\b(\u0010\u0017J\r\u0010)\u001a\u00020\u000e¢\u0006\u0004\b)\u0010\u0017J\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010\u0017J?\u00101\u001a\u0004\u0018\u0001002\b\b\u0002\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00112\b\b\u0002\u0010.\u001a\u00020\u00112\b\b\u0002\u0010/\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u000100¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u000e¢\u0006\u0004\b3\u0010\u0017J\u0017\u00104\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u000200H\u0002¢\u0006\u0004\b4\u00105R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010AR$\u0010F\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0014\u0010C\u001a\u0004\bD\u0010ER$\u0010H\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b*\u0010C\u001a\u0004\bG\u0010ER\u0014\u0010L\u001a\u00020I8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bM\u0010E¨\u0006O"}, m29992d2 = {"Lrv/h;", BuildConfig.FLAVOR, "Lrv/m;", "call", "Lmv/s;", "eventListener", "Lrv/i;", "finder", "Lsv/d;", "codec", "<init>", "(Lrv/m;Lmv/s;Lrv/i;Lsv/d;)V", "Lmv/f0;", "request", BuildConfig.FLAVOR, "x", "(Lmv/f0;)V", BuildConfig.FLAVOR, "duplex", "Lew/j0;", "e", "(Lmv/f0;Z)Lew/j0;", "h", "()V", "g", "u", "expectContinue", "Lmv/h0$a;", "s", "(Z)Lmv/h0$a;", "Lmv/h0;", Payload.RESPONSE, "t", "(Lmv/h0;)V", "Lmv/i0;", "r", "(Lmv/h0;)Lmv/i0;", "Lew/k0;", "w", "()Lew/k0;", "p", "d", "f", BuildConfig.FLAVOR, "bytesRead", "isSocket", "responseDone", "requestDone", "Ljava/io/IOException;", "b", "(JZZZLjava/io/IOException;)Ljava/io/IOException;", "q", "v", "(Ljava/io/IOException;)V", "a", "Lrv/m;", "i", "()Lrv/m;", "Lmv/s;", "k", "()Lmv/s;", "c", "Lrv/i;", "l", "()Lrv/i;", "Lsv/d;", "value", "Z", "o", "()Z", "isDuplex", "m", "hasFailure", "Lrv/n;", "j", "()Lrv/n;", "connection", "n", "isCoalescedConnection", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10833h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C10838m call;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC8416s eventListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10834i finder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11123d codec;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isDuplex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean hasFailure;

    /* JADX INFO: renamed from: rv.h$a */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001a¨\u0006\""}, m29992d2 = {"Lrv/h$a;", "Lew/m;", "Lew/j0;", "delegate", BuildConfig.FLAVOR, "contentLength", BuildConfig.FLAVOR, "isSocket", "<init>", "(Lrv/h;Lew/j0;JZ)V", "Ljava/io/IOException;", "e", "a", "(Ljava/io/IOException;)Ljava/io/IOException;", "Lew/e;", Payload.SOURCE, "byteCount", BuildConfig.FLAVOR, "R2", "(Lew/e;J)V", "flush", "()V", "close", "b", "J", "c", "Z", "d", "completed", "bytesReceived", "f", "invokeStartEvent", "g", "closed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class a extends AbstractC4738m {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long contentLength;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean isSocket;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public boolean completed;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public long bytesReceived;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean invokeStartEvent;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public boolean closed;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C10833h f40081h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull C10833h c10833h, InterfaceC4733j0 delegate, long j10, boolean z10) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f40081h = c10833h;
            this.contentLength = j10;
            this.isSocket = z10;
            this.invokeStartEvent = z10;
        }

        /* JADX INFO: renamed from: a */
        private final IOException m42598a(IOException e10) {
            if (this.completed) {
                return e10;
            }
            this.completed = true;
            return C10833h.m42575c(this.f40081h, this.bytesReceived, this.isSocket, false, true, e10, 4, null);
        }

        @Override // p115ew.AbstractC4738m, p115ew.InterfaceC4733j0
        /* JADX INFO: renamed from: R2 */
        public void mo22294R2(@NotNull C4722e source, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            long j10 = this.contentLength;
            if (j10 != -1 && this.bytesReceived + byteCount > j10) {
                throw new ProtocolException("expected " + this.contentLength + " bytes but received " + (this.bytesReceived + byteCount));
            }
            try {
                if (this.invokeStartEvent) {
                    this.invokeStartEvent = false;
                    this.f40081h.getEventListener().requestBodyStart(this.f40081h.getCall());
                }
                super.mo22294R2(source, byteCount);
                this.bytesReceived += byteCount;
            } catch (IOException e10) {
                IOException iOExceptionM42598a = m42598a(e10);
                Intrinsics.checkNotNull(iOExceptionM42598a);
                throw iOExceptionM42598a;
            }
        }

        @Override // p115ew.AbstractC4738m, p115ew.InterfaceC4733j0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            long j10 = this.contentLength;
            if (j10 != -1 && this.bytesReceived != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                m42598a(null);
            } catch (IOException e10) {
                IOException iOExceptionM42598a = m42598a(e10);
                Intrinsics.checkNotNull(iOExceptionM42598a);
                throw iOExceptionM42598a;
            }
        }

        @Override // p115ew.AbstractC4738m, p115ew.InterfaceC4733j0, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                IOException iOExceptionM42598a = m42598a(e10);
                Intrinsics.checkNotNull(iOExceptionM42598a);
                throw iOExceptionM42598a;
            }
        }
    }

    /* JADX INFO: renamed from: rv.h$b */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0080\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018¨\u0006 "}, m29992d2 = {"Lrv/h$b;", "Lew/n;", "Lew/l0;", "delegate", BuildConfig.FLAVOR, "contentLength", BuildConfig.FLAVOR, "isSocket", "<init>", "(Lrv/h;Lew/l0;JZ)V", "Lew/e;", "sink", "byteCount", "f3", "(Lew/e;J)J", BuildConfig.FLAVOR, "close", "()V", "Ljava/io/IOException;", "e", "b", "(Ljava/io/IOException;)Ljava/io/IOException;", "J", "c", "Z", "d", "bytesReceived", "invokeStartEvent", "f", "completed", "g", "closed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class b extends AbstractC4740n {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long contentLength;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean isSocket;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public long bytesReceived;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean invokeStartEvent;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean completed;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public boolean closed;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C10833h f40088h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull C10833h c10833h, InterfaceC4737l0 delegate, long j10, boolean z10) {
            super(delegate);
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.f40088h = c10833h;
            this.contentLength = j10;
            this.isSocket = z10;
            this.invokeStartEvent = true;
            if (j10 == 0) {
                m42599b(null);
            }
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final IOException m42599b(@Nullable IOException e10) {
            if (this.completed) {
                return e10;
            }
            this.completed = true;
            if (e10 == null && this.invokeStartEvent) {
                this.invokeStartEvent = false;
                this.f40088h.getEventListener().responseBodyStart(this.f40088h.getCall());
            }
            return C10833h.m42575c(this.f40088h, this.bytesReceived, this.isSocket, true, false, e10, 8, null);
        }

        @Override // p115ew.AbstractC4740n, p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                super.close();
                m42599b(null);
            } catch (IOException e10) {
                IOException iOExceptionM42599b = m42599b(e10);
                Intrinsics.checkNotNull(iOExceptionM42599b);
                throw iOExceptionM42599b;
            }
        }

        @Override // p115ew.AbstractC4740n, p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            try {
                long jMo22351f3 = getDelegate().mo22351f3(sink, byteCount);
                if (this.invokeStartEvent) {
                    this.invokeStartEvent = false;
                    this.f40088h.getEventListener().responseBodyStart(this.f40088h.getCall());
                }
                if (jMo22351f3 == -1) {
                    m42599b(null);
                    return -1L;
                }
                long j10 = this.bytesReceived + jMo22351f3;
                long j11 = this.contentLength;
                if (j11 != -1 && j10 > j11) {
                    throw new ProtocolException("expected " + this.contentLength + " bytes but received " + j10);
                }
                this.bytesReceived = j10;
                if (this.f40088h.codec.mo43771c()) {
                    m42599b(null);
                }
                return jMo22351f3;
            } catch (IOException e10) {
                IOException iOExceptionM42599b = m42599b(e10);
                Intrinsics.checkNotNull(iOExceptionM42599b);
                throw iOExceptionM42599b;
            }
        }
    }

    /* JADX INFO: renamed from: rv.h$c */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\u000b\u001a\u00060\u0005R\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0011\u001a\u00060\fR\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"rv/h$c", "Lew/k0;", BuildConfig.FLAVOR, "cancel", "()V", "Lrv/h$a;", "Lrv/h;", "a", "Lrv/h$a;", "c", "()Lrv/h$a;", "sink", "Lrv/h$b;", "b", "Lrv/h$b;", "d", "()Lrv/h$b;", Payload.SOURCE, "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC4735k0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final a sink;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final b source;

        public c() {
            this.sink = new a(C10833h.this, C10833h.this.codec.mo43776h().getSink(), -1L, true);
            this.source = new b(C10833h.this, C10833h.this.codec.mo43776h().getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String(), -1L, true);
        }

        @Override // p115ew.InterfaceC4735k0
        /* JADX INFO: renamed from: c, reason: from getter */
        public a getSink() {
            return this.sink;
        }

        @Override // p115ew.InterfaceC4735k0
        public void cancel() {
            C10833h.this.m42577d();
        }

        @Override // p115ew.InterfaceC4735k0
        /* JADX INFO: renamed from: d, reason: from getter and merged with bridge method [inline-methods] */
        public b getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String() {
            return this.source;
        }
    }

    public C10833h(@NotNull C10838m call, @NotNull AbstractC8416s eventListener, @NotNull InterfaceC10834i finder, @NotNull InterfaceC11123d codec) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.call = call;
        this.eventListener = eventListener;
        this.finder = finder;
        this.codec = codec;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ IOException m42575c(C10833h c10833h, long j10, boolean z10, boolean z11, boolean z12, IOException iOException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = -1;
        }
        return c10833h.m42576b(j10, z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, iOException);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final IOException m42576b(long bytesRead, boolean isSocket, boolean responseDone, boolean requestDone, @Nullable IOException e10) {
        if (e10 != null) {
            m42595v(e10);
        }
        if (requestDone) {
            if (e10 != null) {
                this.eventListener.requestFailed(this.call, e10);
            } else {
                this.eventListener.requestBodyEnd(this.call, bytesRead);
            }
        }
        if (responseDone) {
            if (e10 != null) {
                this.eventListener.responseFailed(this.call, e10);
            } else {
                this.eventListener.responseBodyEnd(this.call, bytesRead);
            }
        }
        return this.call.m42640y(this, requestDone && !isSocket, responseDone && !isSocket, responseDone && isSocket, requestDone && isSocket, e10);
    }

    /* JADX INFO: renamed from: d */
    public final void m42577d() {
        this.codec.cancel();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final InterfaceC4733j0 m42578e(@NotNull C8397f0 request, boolean duplex) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.isDuplex = duplex;
        AbstractC8399g0 body = request.getBody();
        Intrinsics.checkNotNull(body);
        long jMo34225a = body.mo34225a();
        this.eventListener.requestBodyStart(this.call);
        return new a(this, this.codec.mo43778j(request, jMo34225a), jMo34225a, false);
    }

    /* JADX INFO: renamed from: f */
    public final void m42579f() {
        this.codec.cancel();
        this.call.m42640y(this, true, true, true, true, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m42580g() {
        try {
            this.codec.mo43770b();
        } catch (IOException e10) {
            this.eventListener.requestFailed(this.call, e10);
            m42595v(e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m42581h() {
        try {
            this.codec.mo43775g();
        } catch (IOException e10) {
            this.eventListener.requestFailed(this.call, e10);
            m42595v(e10);
            throw e10;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final C10838m getCall() {
        return this.call;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final C10839n m42583j() {
        InterfaceC11123d.a carrier = this.codec.getCarrier();
        C10839n c10839n = carrier instanceof C10839n ? (C10839n) carrier : null;
        if (c10839n != null) {
            return c10839n;
        }
        throw new IllegalStateException("no connection for CONNECT tunnels");
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final AbstractC8416s getEventListener() {
        return this.eventListener;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final InterfaceC10834i getFinder() {
        return this.finder;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getHasFailure() {
        return this.hasFailure;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m42587n() {
        return !Intrinsics.m30301c(this.finder.getRoutePlanner().getAddress().getUrl().getHost(), this.codec.getCarrier().getRoute().getAddress().getUrl().getHost());
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getIsDuplex() {
        return this.isDuplex;
    }

    /* JADX INFO: renamed from: p */
    public final void m42589p() {
        this.codec.getCarrier().mo42551d();
    }

    /* JADX INFO: renamed from: q */
    public final void m42590q() {
        C10838m.m42616z(this.call, this, true, false, false, false, null, 28, null);
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final AbstractC8403i0 m42591r(@NotNull C8401h0 response) {
        C10833h c10833h;
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            String strM34436n = C8401h0.m34436n(response, "Content-Type", null, 2, null);
            long jMo43774f = this.codec.mo43774f(response);
            c10833h = this;
            try {
                return new C11127h(strM34436n, jMo43774f, C4751v.m22556c(new b(c10833h, this.codec.mo43772d(response), jMo43774f, false)));
            } catch (IOException e10) {
                e = e10;
                IOException iOException = e;
                c10833h.eventListener.responseFailed(c10833h.call, iOException);
                m42595v(iOException);
                throw iOException;
            }
        } catch (IOException e11) {
            e = e11;
            c10833h = this;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public final C8401h0.a m42592s(boolean expectContinue) {
        try {
            C8401h0.a aVarMo43773e = this.codec.mo43773e(expectContinue);
            if (aVarMo43773e == null) {
                return aVarMo43773e;
            }
            aVarMo43773e.m34466k(this);
            return aVarMo43773e;
        } catch (IOException e10) {
            this.eventListener.responseFailed(this.call, e10);
            m42595v(e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m42593t(@NotNull C8401h0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.eventListener.responseHeadersEnd(this.call, response);
    }

    /* JADX INFO: renamed from: u */
    public final void m42594u() {
        this.eventListener.responseHeadersStart(this.call);
    }

    /* JADX INFO: renamed from: v */
    public final void m42595v(IOException e10) {
        this.hasFailure = true;
        this.codec.getCarrier().mo42554g(this.call, e10);
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    public final InterfaceC4735k0 m42596w() throws SocketException {
        this.call.m42624M();
        InterfaceC11123d.a carrier = this.codec.getCarrier();
        Intrinsics.m30302d(carrier, "null cannot be cast to non-null type okhttp3.internal.connection.RealConnection");
        ((C10839n) carrier).m42651C();
        return new c();
    }

    /* JADX INFO: renamed from: x */
    public final void m42597x(@NotNull C8397f0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            this.eventListener.requestHeadersStart(this.call);
            this.codec.mo43769a(request);
            this.eventListener.requestHeadersEnd(this.call, request);
        } catch (IOException e10) {
            this.eventListener.requestFailed(this.call, e10);
            m42595v(e10);
            throw e10;
        }
    }
}
