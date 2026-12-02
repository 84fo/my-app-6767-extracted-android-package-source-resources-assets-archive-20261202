package tv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import mv.AbstractC8399g0;
import mv.C8393d0;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8422y;
import mv.C8423z;
import mv.InterfaceC8412o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4739m0;
import p115ew.C4742o;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4733j0;
import p115ew.InterfaceC4737l0;
import p317nv.C9056n;
import p317nv.C9059q;
import p431rv.InterfaceC10826a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;
import sv.C11124e;
import sv.C11128i;
import sv.C11130k;
import sv.InterfaceC11123d;

/* JADX INFO: renamed from: tv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 ,2\u00020\u0001:\u0007(-$7?,*B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001aH\u0016¢\u0006\u0004\b,\u0010#J\u000f\u0010-\u001a\u00020\u001aH\u0016¢\u0006\u0004\b-\u0010#J\u001d\u00102\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b9\u0010:R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010;R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010IR\u0018\u0010M\u001a\u000204*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0018\u0010M\u001a\u000204*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010Q\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010P¨\u0006R"}, m29992d2 = {"Ltv/b;", "Lsv/d;", "Lmv/d0;", "client", "Lsv/d$a;", "carrier", "Lrv/a;", "socket", "<init>", "(Lmv/d0;Lsv/d$a;Lrv/a;)V", "Lew/j0;", "v", "()Lew/j0;", "y", "Lmv/z;", "url", BuildConfig.FLAVOR, "length", "Lew/l0;", "x", "(Lmv/z;J)Lew/l0;", "w", "(Lmv/z;)Lew/l0;", "z", "Lew/o;", "timeout", BuildConfig.FLAVOR, "r", "(Lew/o;)V", "Lmv/f0;", "request", "contentLength", "j", "(Lmv/f0;J)Lew/j0;", "cancel", "()V", "a", "(Lmv/f0;)V", "Lmv/h0;", Payload.RESPONSE, "f", "(Lmv/h0;)J", "d", "(Lmv/h0;)Lew/l0;", "g", "b", "Lmv/y;", "headers", BuildConfig.FLAVOR, "requestLine", "B", "(Lmv/y;Ljava/lang/String;)V", BuildConfig.FLAVOR, "expectContinue", "Lmv/h0$a;", "e", "(Z)Lmv/h0$a;", "A", "(Lmv/h0;)V", "Lmv/d0;", "Lsv/d$a;", "i", "()Lsv/d$a;", "c", "Lrv/a;", "s", "()Lrv/a;", BuildConfig.FLAVOR, "I", "state", "Ltv/a;", "Ltv/a;", "headersReader", "Lmv/y;", "trailers", "u", "(Lmv/h0;)Z", "isChunked", "t", "(Lmv/f0;)Z", "()Z", "isResponseComplete", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11565b implements InterfaceC11123d {

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final C8422y f42333h = C8422y.INSTANCE.m34589a("OkHttp-Response-Body", "Truncated");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final C8393d0 client;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11123d.a carrier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10826a socket;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int state;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C11564a headersReader;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public C8422y trailers;

    /* JADX INFO: renamed from: tv.b$a */
    @Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b¢\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00188\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\"\u001a\u00020\u001d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0014\u0010 \"\u0004\b\u001e\u0010!¨\u0006#"}, m29992d2 = {"Ltv/b$a;", "Lew/l0;", "Lmv/z;", "url", "<init>", "(Ltv/b;Lmv/z;)V", "Lew/m0;", "t", "()Lew/m0;", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", "Lmv/y;", "trailers", BuildConfig.FLAVOR, "b", "(Lmv/y;)V", "a", "Lmv/z;", "getUrl", "()Lmv/z;", "Lew/o;", "Lew/o;", "getTimeout", "()Lew/o;", "timeout", BuildConfig.FLAVOR, "c", "Z", "()Z", "(Z)V", "closed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public abstract class a implements InterfaceC4737l0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C8423z url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C4742o timeout;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean closed;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C11565b f42343d;

        public a(@NotNull C11565b c11565b, C8423z url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f42343d = c11565b;
            this.url = url;
            this.timeout = new C4742o(c11565b.mo43776h().getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String().getTimeout());
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getClosed() {
            return this.closed;
        }

        /* JADX INFO: renamed from: b */
        public final void m44958b(@NotNull C8422y trailers) {
            C8393d0 c8393d0;
            InterfaceC8412o cookieJar;
            Intrinsics.checkNotNullParameter(trailers, "trailers");
            if (this.f42343d.state == 6) {
                return;
            }
            if (this.f42343d.state != 5) {
                throw new IllegalStateException("state: " + this.f42343d.state);
            }
            this.f42343d.m44948r(this.timeout);
            this.f42343d.trailers = trailers;
            this.f42343d.state = 6;
            if (trailers.size() <= 0 || (c8393d0 = this.f42343d.client) == null || (cookieJar = c8393d0.getCookieJar()) == null) {
                return;
            }
            C11124e.m43784f(cookieJar, this.url, trailers);
        }

        /* JADX INFO: renamed from: c */
        public final void m44959c(boolean z10) {
            this.closed = z10;
        }

        @Override // p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                return this.f42343d.mo43776h().getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String().mo22351f3(sink, byteCount);
            } catch (IOException e10) {
                this.f42343d.getCarrier().mo42551d();
                m44958b(C11565b.f42333h);
                throw e10;
            }
        }

        @Override // p115ew.InterfaceC4737l0
        @NotNull
        /* JADX INFO: renamed from: t */
        public C4739m0 getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: renamed from: tv.b$b */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Ltv/b$b;", "Lew/j0;", "<init>", "(Ltv/b;)V", "Lew/m0;", "t", "()Lew/m0;", "Lew/e;", Payload.SOURCE, BuildConfig.FLAVOR, "byteCount", BuildConfig.FLAVOR, "R2", "(Lew/e;J)V", "flush", "()V", "close", "Lew/o;", "a", "Lew/o;", "timeout", BuildConfig.FLAVOR, "b", "Z", "closed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class b implements InterfaceC4733j0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C4742o timeout;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean closed;

        public b() {
            this.timeout = new C4742o(C11565b.this.mo43776h().getSink().getTimeout());
        }

        @Override // p115ew.InterfaceC4733j0
        /* JADX INFO: renamed from: R2 */
        public void mo22294R2(@NotNull C4722e source, long byteCount) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            if (byteCount == 0) {
                return;
            }
            InterfaceC4724f interfaceC4724fMo22521b = C11565b.this.mo43776h().getSink();
            interfaceC4724fMo22521b.mo22368H2(byteCount);
            interfaceC4724fMo22521b.mo22363D0("\r\n");
            interfaceC4724fMo22521b.mo22294R2(source, byteCount);
            interfaceC4724fMo22521b.mo22363D0("\r\n");
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            C11565b.this.mo43776h().getSink().mo22363D0("0\r\n\r\n");
            C11565b.this.m44948r(this.timeout);
            C11565b.this.state = 3;
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Flushable
        public synchronized void flush() {
            if (this.closed) {
                return;
            }
            C11565b.this.mo43776h().getSink().flush();
        }

        @Override // p115ew.InterfaceC4733j0
        @NotNull
        /* JADX INFO: renamed from: t */
        public C4739m0 getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: renamed from: tv.b$c */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Ltv/b$c;", "Ltv/b$a;", "Ltv/b;", "Lmv/z;", "url", "<init>", "(Ltv/b;Lmv/z;)V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", BuildConfig.FLAVOR, "close", "()V", "d", "e", "J", "bytesRemainingInChunk", BuildConfig.FLAVOR, "f", "Z", "hasMoreChunks", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class c extends a {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public long bytesRemainingInChunk;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean hasMoreChunks;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C11565b f42349g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull C11565b c11565b, C8423z url) {
            super(c11565b, url);
            Intrinsics.checkNotNullParameter(url, "url");
            this.f42349g = c11565b;
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
        }

        @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.hasMoreChunks && !C9059q.m37027i(this, 100, TimeUnit.MILLISECONDS)) {
                this.f42349g.getCarrier().mo42551d();
                m44958b(C11565b.f42333h);
            }
            m44959c(true);
        }

        /* JADX INFO: renamed from: d */
        public final void m44960d() throws ProtocolException {
            if (this.bytesRemainingInChunk != -1) {
                this.f42349g.mo43776h().getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String().mo22388b1();
            }
            try {
                this.bytesRemainingInChunk = this.f42349g.mo43776h().getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String().mo22416t3();
                String string = StringsKt.m30509n1(this.f42349g.mo43776h().getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String().mo22388b1()).toString();
                if (this.bytesRemainingInChunk >= 0 && (string.length() <= 0 || C7318x.m30637T(string, ";", false, 2, null))) {
                    if (this.bytesRemainingInChunk == 0) {
                        this.hasMoreChunks = false;
                        m44958b(this.f42349g.headersReader.m44937a());
                        return;
                    }
                    return;
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + string + '\"');
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // tv.C11565b.a, p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (!this.hasMoreChunks) {
                return -1L;
            }
            long j10 = this.bytesRemainingInChunk;
            if (j10 == 0 || j10 == -1) {
                m44960d();
                if (!this.hasMoreChunks) {
                    return -1L;
                }
            }
            long jMo22351f3 = super.mo22351f3(sink, Math.min(byteCount, this.bytesRemainingInChunk));
            if (jMo22351f3 != -1) {
                this.bytesRemainingInChunk -= jMo22351f3;
                return jMo22351f3;
            }
            this.f42349g.getCarrier().mo42551d();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m44958b(C11565b.f42333h);
            throw protocolException;
        }
    }

    /* JADX INFO: renamed from: tv.b$e */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Ltv/b$e;", "Ltv/b$a;", "Ltv/b;", "Lmv/z;", "url", BuildConfig.FLAVOR, "bytesRemaining", "<init>", "(Ltv/b;Lmv/z;J)V", "Lew/e;", "sink", "byteCount", "f3", "(Lew/e;J)J", BuildConfig.FLAVOR, "close", "()V", "e", "J", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class e extends a {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public long bytesRemaining;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C11565b f42351f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull C11565b c11565b, C8423z url, long j10) {
            super(c11565b, url);
            Intrinsics.checkNotNullParameter(url, "url");
            this.f42351f = c11565b;
            this.bytesRemaining = j10;
            if (j10 == 0) {
                m44958b(C8422y.f32191c);
            }
        }

        @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (this.bytesRemaining != 0 && !C9059q.m37027i(this, 100, TimeUnit.MILLISECONDS)) {
                this.f42351f.getCarrier().mo42551d();
                m44958b(C11565b.f42333h);
            }
            m44959c(true);
        }

        @Override // tv.C11565b.a, p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            long j10 = this.bytesRemaining;
            if (j10 == 0) {
                return -1L;
            }
            long jMo22351f3 = super.mo22351f3(sink, Math.min(j10, byteCount));
            if (jMo22351f3 == -1) {
                this.f42351f.getCarrier().mo42551d();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m44958b(C11565b.f42333h);
                throw protocolException;
            }
            long j11 = this.bytesRemaining - jMo22351f3;
            this.bytesRemaining = j11;
            if (j11 == 0) {
                m44958b(C8422y.f32191c);
            }
            return jMo22351f3;
        }
    }

    /* JADX INFO: renamed from: tv.b$f */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Ltv/b$f;", "Lew/j0;", "<init>", "(Ltv/b;)V", "Lew/m0;", "t", "()Lew/m0;", "Lew/e;", Payload.SOURCE, BuildConfig.FLAVOR, "byteCount", BuildConfig.FLAVOR, "R2", "(Lew/e;J)V", "flush", "()V", "close", "Lew/o;", "a", "Lew/o;", "timeout", BuildConfig.FLAVOR, "b", "Z", "closed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class f implements InterfaceC4733j0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C4742o timeout;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean closed;

        public f() {
            this.timeout = new C4742o(C11565b.this.mo43776h().getSink().getTimeout());
        }

        @Override // p115ew.InterfaceC4733j0
        /* JADX INFO: renamed from: R2 */
        public void mo22294R2(@NotNull C4722e source, long byteCount) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.closed) {
                throw new IllegalStateException("closed");
            }
            C9056n.m36997e(source.getSize(), 0L, byteCount);
            C11565b.this.mo43776h().getSink().mo22294R2(source, byteCount);
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            C11565b.this.m44948r(this.timeout);
            C11565b.this.state = 3;
        }

        @Override // p115ew.InterfaceC4733j0, java.io.Flushable
        public void flush() {
            if (this.closed) {
                return;
            }
            C11565b.this.mo43776h().getSink().flush();
        }

        @Override // p115ew.InterfaceC4733j0
        @NotNull
        /* JADX INFO: renamed from: t */
        public C4739m0 getTimeout() {
            return this.timeout;
        }
    }

    /* JADX INFO: renamed from: tv.b$g */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Ltv/b$g;", "Ltv/b$a;", "Ltv/b;", "Lmv/z;", "url", "<init>", "(Ltv/b;Lmv/z;)V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", BuildConfig.FLAVOR, "close", "()V", BuildConfig.FLAVOR, "e", "Z", "inputExhausted", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public final class g extends a {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean inputExhausted;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C11565b f42356f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull C11565b c11565b, C8423z url) {
            super(c11565b, url);
            Intrinsics.checkNotNullParameter(url, "url");
            this.f42356f = c11565b;
        }

        @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (getClosed()) {
                return;
            }
            if (!this.inputExhausted) {
                m44958b(C11565b.f42333h);
            }
            m44959c(true);
        }

        @Override // tv.C11565b.a, p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (byteCount < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
            }
            if (getClosed()) {
                throw new IllegalStateException("closed");
            }
            if (this.inputExhausted) {
                return -1L;
            }
            long jMo22351f3 = super.mo22351f3(sink, byteCount);
            if (jMo22351f3 != -1) {
                return jMo22351f3;
            }
            this.inputExhausted = true;
            m44958b(C8422y.f32191c);
            return -1L;
        }
    }

    public C11565b(@Nullable C8393d0 c8393d0, @NotNull InterfaceC11123d.a carrier, @NotNull InterfaceC10826a socket) {
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.client = c8393d0;
        this.carrier = carrier;
        this.socket = socket;
        this.headersReader = new C11564a(mo43776h().getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String());
    }

    /* JADX INFO: renamed from: A */
    public final void m44946A(@NotNull C8401h0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        long jM37029k = C9059q.m37029k(response);
        if (jM37029k == -1) {
            return;
        }
        InterfaceC4737l0 interfaceC4737l0M44954x = m44954x(response.getRequest().getUrl(), jM37029k);
        C9059q.m37033o(interfaceC4737l0M44954x, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        interfaceC4737l0M44954x.close();
    }

    /* JADX INFO: renamed from: B */
    public final void m44947B(@NotNull C8422y headers, @NotNull String requestLine) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestLine, "requestLine");
        if (this.state != 0) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        mo43776h().getSink().mo22363D0(requestLine).mo22363D0("\r\n");
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            mo43776h().getSink().mo22363D0(headers.m34574c(i10)).mo22363D0(": ").mo22363D0(headers.m34577g(i10)).mo22363D0("\r\n");
        }
        mo43776h().getSink().mo22363D0("\r\n");
        this.state = 1;
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: a */
    public void mo43769a(@NotNull C8397f0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C11128i c11128i = C11128i.f41201a;
        Proxy.Type type = getCarrier().getRoute().getProxy().type();
        Intrinsics.checkNotNullExpressionValue(type, "type(...)");
        m44947B(request.getHeaders(), c11128i.m43802a(request, type));
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: b */
    public void mo43770b() {
        mo43776h().getSink().flush();
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: c */
    public boolean mo43771c() {
        return this.state == 6;
    }

    @Override // sv.InterfaceC11123d
    public void cancel() {
        getCarrier().cancel();
    }

    @Override // sv.InterfaceC11123d
    @NotNull
    /* JADX INFO: renamed from: d */
    public InterfaceC4737l0 mo43772d(@NotNull C8401h0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!C11124e.m43780b(response)) {
            return m44954x(response.getRequest().getUrl(), 0L);
        }
        if (m44951u(response)) {
            return m44953w(response.getRequest().getUrl());
        }
        long jM37029k = C9059q.m37029k(response);
        return jM37029k != -1 ? m44954x(response.getRequest().getUrl(), jM37029k) : m44956z(response.getRequest().getUrl());
    }

    @Override // sv.InterfaceC11123d
    @Nullable
    /* JADX INFO: renamed from: e */
    public C8401h0.a mo43773e(boolean expectContinue) throws IOException {
        int i10 = this.state;
        if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
        try {
            C11130k c11130kM43811a = C11130k.INSTANCE.m43811a(this.headersReader.m44938b());
            C8401h0.a aVarM34465j = new C8401h0.a().m34470o(c11130kM43811a.protocol).m34461f(c11130kM43811a.code).m34467l(c11130kM43811a.message).m34465j(this.headersReader.m44937a());
            if (expectContinue && c11130kM43811a.code == 100) {
                return null;
            }
            int i11 = c11130kM43811a.code;
            if (i11 == 100) {
                this.state = 3;
                return aVarM34465j;
            }
            if (102 > i11 || i11 >= 200) {
                this.state = 4;
                return aVarM34465j;
            }
            this.state = 3;
            return aVarM34465j;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on " + getCarrier().getRoute().getAddress().getUrl().m34607r(), e10);
        }
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: f */
    public long mo43774f(@NotNull C8401h0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!C11124e.m43780b(response)) {
            return 0L;
        }
        if (m44951u(response)) {
            return -1L;
        }
        return C9059q.m37029k(response);
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: g */
    public void mo43775g() {
        mo43776h().getSink().flush();
    }

    @Override // sv.InterfaceC11123d
    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public InterfaceC11123d.a getCarrier() {
        return this.carrier;
    }

    @Override // sv.InterfaceC11123d
    @NotNull
    /* JADX INFO: renamed from: j */
    public InterfaceC4733j0 mo43778j(@NotNull C8397f0 request, long contentLength) throws ProtocolException {
        Intrinsics.checkNotNullParameter(request, "request");
        AbstractC8399g0 body = request.getBody();
        if (body != null && body.m34408f()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (m44950t(request)) {
            return m44952v();
        }
        if (contentLength != -1) {
            return m44955y();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    /* JADX INFO: renamed from: r */
    public final void m44948r(C4742o timeout) {
        C4739m0 delegate = timeout.getDelegate();
        timeout.m22536j(C4739m0.f19064e);
        delegate.mo22524a();
        delegate.mo22525b();
    }

    @Override // sv.InterfaceC11123d
    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter and merged with bridge method [inline-methods] */
    public InterfaceC10826a mo43776h() {
        return this.socket;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m44950t(C8397f0 c8397f0) {
        return C7318x.m30622E("chunked", c8397f0.m34374e("Transfer-Encoding"), true);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m44951u(C8401h0 c8401h0) {
        return C7318x.m30622E("chunked", C8401h0.m34436n(c8401h0, "Transfer-Encoding", null, 2, null), true);
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC4733j0 m44952v() {
        if (this.state == 1) {
            this.state = 2;
            return new b();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC4737l0 m44953w(C8423z url) {
        if (this.state == 4) {
            this.state = 5;
            return new c(this, url);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC4737l0 m44954x(C8423z url, long length) {
        if (this.state == 4) {
            this.state = 5;
            return new e(this, url, length);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    /* JADX INFO: renamed from: y */
    public final InterfaceC4733j0 m44955y() {
        if (this.state == 1) {
            this.state = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    /* JADX INFO: renamed from: z */
    public final InterfaceC4737l0 m44956z(C8423z url) {
        if (this.state == 4) {
            this.state = 5;
            getCarrier().mo42551d();
            return new g(this, url);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }
}
