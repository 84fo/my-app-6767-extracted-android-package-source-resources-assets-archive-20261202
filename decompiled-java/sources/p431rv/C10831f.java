package p431rv;

import bw.AbstractC1425c;
import bw.C1426d;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import mv.C8386a;
import mv.C8397f0;
import mv.C8400h;
import mv.C8401h0;
import mv.C8405j0;
import mv.C8410m;
import mv.C8421x;
import mv.EnumC8395e0;
import okhttp3.internal.platform.C9733c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4739m0;
import p317nv.C9059q;
import p401qv.C10557d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7312r;
import p638kotlin.text.C7318x;
import sv.InterfaceC11123d;
import tv.C11565b;

/* JADX INFO: renamed from: rv.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001?B\u0093\u0001\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\"\u0010 J%\u0010'\u001a\u00020\u00002\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00152\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u0004\u0018\u00010\u00002\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00152\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b)\u0010(J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020.H\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u0001H\u0016¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020.¢\u0006\u0004\b6\u00102J9\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020.H\u0002¢\u0006\u0004\b9\u00102J\u001f\u0010;\u001a\u00020.2\u0006\u0010&\u001a\u00020%2\u0006\u0010:\u001a\u00020#H\u0002¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010AR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010BR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010BR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010BR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010BR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010BR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010DR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010I\u001a\u0004\bC\u0010JR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010BR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010\u001a\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010B\u001a\u0004\bQ\u0010RR\u001a\u0010\u001b\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010D\u001a\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010DR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR$\u0010^\u001a\u0004\u0018\u00010V8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010X\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010`R\u0018\u0010d\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010cR\u0016\u0010g\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010T¨\u0006m"}, m29992d2 = {"Lrv/f;", "Lrv/t$b;", "Lsv/d$a;", "Lqv/d;", "taskRunner", "Lrv/o;", "connectionPool", BuildConfig.FLAVOR, "readTimeoutMillis", "writeTimeoutMillis", "socketConnectTimeoutMillis", "socketReadTimeoutMillis", "pingIntervalMillis", BuildConfig.FLAVOR, "retryOnConnectionFailure", "Lrv/m;", "call", "Lrv/p;", "routePlanner", "Lmv/j0;", "route", BuildConfig.FLAVOR, "routes", "attempt", "Lmv/f0;", "tunnelRequest", "connectionSpecIndex", "isTlsFallback", "<init>", "(Lqv/d;Lrv/o;IIIIIZLrv/m;Lrv/p;Lmv/j0;Ljava/util/List;ILmv/f0;IZ)V", "Lrv/t$a;", "h", "()Lrv/t$a;", "e", "p", "Lmv/m;", "connectionSpecs", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "v", "(Ljava/util/List;Ljavax/net/ssl/SSLSocket;)Lrv/f;", "u", "Lrv/n;", "c", "()Lrv/n;", "Ljava/io/IOException;", BuildConfig.FLAVOR, "g", "(Lrv/m;Ljava/io/IOException;)V", "d", "()V", "cancel", "b", "()Lrv/t$b;", "k", "q", "(ILmv/f0;IZ)Lrv/f;", "l", "connectionSpec", "m", "(Ljavax/net/ssl/SSLSocket;Lmv/m;)V", "s", "()Lmv/f0;", "a", "Lqv/d;", "Lrv/o;", "I", "f", "Z", "i", "Lrv/m;", "j", "Lrv/p;", "Lmv/j0;", "()Lmv/j0;", "Ljava/util/List;", "t", "()Ljava/util/List;", "n", "Lmv/f0;", "o", "getConnectionSpecIndex$okhttp", "()I", "isTlsFallback$okhttp", "()Z", "canceled", "Ljava/net/Socket;", "r", "Ljava/net/Socket;", "rawSocket", "getJavaNetSocket$okhttp", "()Ljava/net/Socket;", "setJavaNetSocket$okhttp", "(Ljava/net/Socket;)V", "javaNetSocket", "Lmv/x;", "Lmv/x;", "handshake", "Lmv/e0;", "Lmv/e0;", "protocol", "Lrv/a;", "Lrv/a;", "socket", "w", "Lrv/n;", "connection", "isReady", "x", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10831f implements InterfaceC10845t.b, InterfaceC11123d.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C10557d taskRunner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C10840o connectionPool;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int readTimeoutMillis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int writeTimeoutMillis;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int socketConnectTimeoutMillis;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int socketReadTimeoutMillis;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int pingIntervalMillis;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean retryOnConnectionFailure;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C10838m call;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C10841p routePlanner;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C8405j0 route;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final List<C8405j0> routes;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final int attempt;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public final C8397f0 tunnelRequest;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int connectionSpecIndex;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final boolean isTlsFallback;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public volatile boolean canceled;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Socket rawSocket;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Socket javaNetSocket;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public C8421x handshake;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public EnumC8395e0 protocol;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public InterfaceC10826a socket;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public C10839n connection;

    /* JADX INFO: renamed from: rv.f$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40066a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40066a = iArr;
        }
    }

    public C10831f(@NotNull C10557d taskRunner, @NotNull C10840o connectionPool, int i10, int i11, int i12, int i13, int i14, boolean z10, @NotNull C10838m call, @NotNull C10841p routePlanner, @NotNull C8405j0 route, @Nullable List<C8405j0> list, int i15, @Nullable C8397f0 c8397f0, int i16, boolean z11) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(routePlanner, "routePlanner");
        Intrinsics.checkNotNullParameter(route, "route");
        this.taskRunner = taskRunner;
        this.connectionPool = connectionPool;
        this.readTimeoutMillis = i10;
        this.writeTimeoutMillis = i11;
        this.socketConnectTimeoutMillis = i12;
        this.socketReadTimeoutMillis = i13;
        this.pingIntervalMillis = i14;
        this.retryOnConnectionFailure = z10;
        this.call = call;
        this.routePlanner = routePlanner;
        this.route = route;
        this.routes = list;
        this.attempt = i15;
        this.tunnelRequest = c8397f0;
        this.connectionSpecIndex = i16;
        this.isTlsFallback = z11;
    }

    /* JADX INFO: renamed from: n */
    public static final List m42545n(C8400h c8400h, C8421x c8421x, C8386a c8386a) {
        AbstractC1425c certificateChainCleaner = c8400h.getCertificateChainCleaner();
        Intrinsics.checkNotNull(certificateChainCleaner);
        return certificateChainCleaner.mo7668a(c8421x.m34563e(), c8386a.getUrl().getHost());
    }

    /* JADX INFO: renamed from: o */
    public static final List m42546o(C8421x c8421x) {
        List<Certificate> listM34563e = c8421x.m34563e();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM34563e, 10));
        for (Certificate certificate : listM34563e) {
            Intrinsics.m30302d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ C10831f m42547r(C10831f c10831f, int i10, C8397f0 c8397f0, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = c10831f.attempt;
        }
        if ((i12 & 2) != 0) {
            c8397f0 = c10831f.tunnelRequest;
        }
        if ((i12 & 4) != 0) {
            i11 = c10831f.connectionSpecIndex;
        }
        if ((i12 & 8) != 0) {
            z10 = c10831f.isTlsFallback;
        }
        return c10831f.m42560q(i10, c8397f0, i11, z10);
    }

    @Override // p431rv.InterfaceC10845t.b
    /* JADX INFO: renamed from: a */
    public boolean getIsReady() {
        return this.protocol != null;
    }

    @Override // p431rv.InterfaceC10845t.b
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC10845t.b mo42549b() {
        return new C10831f(this.taskRunner, this.connectionPool, this.readTimeoutMillis, this.writeTimeoutMillis, this.socketConnectTimeoutMillis, this.socketReadTimeoutMillis, this.pingIntervalMillis, this.retryOnConnectionFailure, this.call, this.routePlanner, getRoute(), this.routes, this.attempt, this.tunnelRequest, this.connectionSpecIndex, this.isTlsFallback);
    }

    @Override // p431rv.InterfaceC10845t.b
    @NotNull
    /* JADX INFO: renamed from: c */
    public C10839n getConnection() {
        this.call.getClient().getRouteDatabase().m42702a(getRoute());
        C10839n c10839n = this.connection;
        Intrinsics.checkNotNull(c10839n);
        c10839n.getConnectionListener().m42566b(c10839n, getRoute(), this.call);
        C10843r c10843rM42693l = this.routePlanner.m42693l(this, this.routes);
        if (c10843rM42693l != null) {
            return c10843rM42693l.m42700i();
        }
        synchronized (c10839n) {
            this.connectionPool.m42680g(c10839n);
            this.call.m42625c(c10839n);
            Unit unit = Unit.f28062a;
        }
        this.call.getEventListener().connectionAcquired(this.call, c10839n);
        c10839n.getConnectionListener().m42569e(c10839n, this.call);
        return c10839n;
    }

    @Override // p431rv.InterfaceC10845t.b, sv.InterfaceC11123d.a
    public void cancel() {
        this.canceled = true;
        Socket socket = this.rawSocket;
        if (socket != null) {
            C9059q.m37026h(socket);
        }
    }

    @Override // sv.InterfaceC11123d.a
    /* JADX INFO: renamed from: d */
    public void mo42551d() {
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dc  */
    @Override // p431rv.InterfaceC10845t.b
    @NotNull
    /* JADX INFO: renamed from: e */
    public InterfaceC10845t.ConnectResult getResult() throws Throwable {
        IOException iOException;
        C10831f c10831f;
        Socket socket;
        Socket socket2 = this.rawSocket;
        if (socket2 == null) {
            throw new IllegalArgumentException("TCP not connected");
        }
        if (getIsReady()) {
            throw new IllegalStateException("already connected");
        }
        List<C8410m> listM34165b = getRoute().getAddress().m34165b();
        this.call.m42637u().add(this);
        C10831f c10831f2 = null;
        boolean z10 = false;
        try {
            try {
                if (this.tunnelRequest != null) {
                    InterfaceC10845t.ConnectResult connectResultM42559p = m42559p();
                    if (connectResultM42559p.m42708c() != null || connectResultM42559p.m42710e() != null) {
                        this.call.m42637u().remove(this);
                        Socket socket3 = this.javaNetSocket;
                        if (socket3 != null) {
                            C9059q.m37026h(socket3);
                        }
                        C9059q.m37026h(socket2);
                        return connectResultM42559p;
                    }
                }
                if (getRoute().getAddress().getSslSocketFactory() != null) {
                    InterfaceC10826a interfaceC10826a = this.socket;
                    if (interfaceC10826a == null) {
                        Intrinsics.m30319u("socket");
                        interfaceC10826a = null;
                    }
                    if (interfaceC10826a.getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String().getBufferField().mo22391c2()) {
                        InterfaceC10826a interfaceC10826a2 = this.socket;
                        if (interfaceC10826a2 == null) {
                            Intrinsics.m30319u("socket");
                            interfaceC10826a2 = null;
                        }
                        if (interfaceC10826a2.getSink().getBufferField().mo22391c2()) {
                            this.call.getEventListener().secureConnectStart(this.call);
                            Socket socketCreateSocket = getRoute().getAddress().getSslSocketFactory().createSocket(socket2, getRoute().getAddress().getUrl().getHost(), getRoute().getAddress().getUrl().getPort(), true);
                            Intrinsics.m30302d(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                            C10831f c10831fM42564v = m42564v(listM34165b, sSLSocket);
                            C8410m c8410m = listM34165b.get(c10831fM42564v.connectionSpecIndex);
                            C10831f c10831fM42563u = c10831fM42564v.m42563u(listM34165b, sSLSocket);
                            try {
                                c8410m.m34511b(sSLSocket, c10831fM42564v.isTlsFallback);
                                m42558m(sSLSocket, c8410m);
                                this.call.getEventListener().secureConnectEnd(this.call, this.handshake);
                                c10831f = c10831fM42563u;
                            } catch (IOException e10) {
                                iOException = e10;
                                c10831f = c10831fM42563u;
                                this.call.getEventListener().connectFailed(this.call, getRoute().getSocketAddress(), getRoute().getProxy(), null, iOException);
                                this.connectionPool.getConnectionListener().m42567c(getRoute(), this.call, iOException);
                                if (this.retryOnConnectionFailure && C10842q.m42696a(iOException)) {
                                    c10831f2 = c10831f;
                                }
                                InterfaceC10845t.ConnectResult connectResult = new InterfaceC10845t.ConnectResult(this, c10831f2, iOException);
                                this.call.m42637u().remove(this);
                                if (!z10) {
                                    socket = this.javaNetSocket;
                                    if (socket != null) {
                                        C9059q.m37026h(socket);
                                    }
                                    C9059q.m37026h(socket2);
                                }
                                return connectResult;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.javaNetSocket = socket2;
                List<EnumC8395e0> listM34169f = getRoute().getAddress().m34169f();
                EnumC8395e0 enumC8395e0 = EnumC8395e0.H2_PRIOR_KNOWLEDGE;
                if (!listM34169f.contains(enumC8395e0)) {
                    enumC8395e0 = EnumC8395e0.HTTP_1_1;
                }
                this.protocol = enumC8395e0;
                c10831f = null;
                try {
                    C10557d c10557d = this.taskRunner;
                    C10840o c10840o = this.connectionPool;
                    C8405j0 route = getRoute();
                    Socket socket4 = this.javaNetSocket;
                    Intrinsics.checkNotNull(socket4);
                    C8421x c8421x = this.handshake;
                    EnumC8395e0 enumC8395e1 = this.protocol;
                    Intrinsics.checkNotNull(enumC8395e1);
                    InterfaceC10826a interfaceC10826a3 = this.socket;
                    if (interfaceC10826a3 == null) {
                        Intrinsics.m30319u("socket");
                        interfaceC10826a3 = null;
                    }
                    C10839n c10839n = new C10839n(c10557d, c10840o, route, socket2, socket4, c8421x, enumC8395e1, interfaceC10826a3, this.pingIntervalMillis, this.connectionPool.getConnectionListener());
                    this.connection = c10839n;
                    c10839n.m42673z();
                    this.call.getEventListener().connectEnd(this.call, getRoute().getSocketAddress(), getRoute().getProxy(), this.protocol);
                    try {
                        InterfaceC10845t.ConnectResult connectResult2 = new InterfaceC10845t.ConnectResult(this, null, null, 6, null);
                        this.call.m42637u().remove(this);
                        return connectResult2;
                    } catch (IOException e11) {
                        iOException = e11;
                        z10 = true;
                        this.call.getEventListener().connectFailed(this.call, getRoute().getSocketAddress(), getRoute().getProxy(), null, iOException);
                        this.connectionPool.getConnectionListener().m42567c(getRoute(), this.call, iOException);
                        if (this.retryOnConnectionFailure) {
                            c10831f2 = c10831f;
                        }
                        InterfaceC10845t.ConnectResult connectResult3 = new InterfaceC10845t.ConnectResult(this, c10831f2, iOException);
                        this.call.m42637u().remove(this);
                        if (!z10) {
                            socket = this.javaNetSocket;
                            if (socket != null) {
                                C9059q.m37026h(socket);
                            }
                            C9059q.m37026h(socket2);
                        }
                        return connectResult3;
                    } catch (Throwable th2) {
                        th = th2;
                        z10 = true;
                        this.call.m42637u().remove(this);
                        if (!z10) {
                            Socket socket5 = this.javaNetSocket;
                            if (socket5 != null) {
                                C9059q.m37026h(socket5);
                            }
                            C9059q.m37026h(socket2);
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    iOException = e12;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            iOException = e13;
            c10831f = null;
        }
    }

    @Override // sv.InterfaceC11123d.a
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public C8405j0 getRoute() {
        return this.route;
    }

    @Override // sv.InterfaceC11123d.a
    /* JADX INFO: renamed from: g */
    public void mo42554g(@NotNull C10838m call, @Nullable IOException e10) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00fb  */
    @Override // p431rv.InterfaceC10845t.b
    @NotNull
    /* JADX INFO: renamed from: h */
    public InterfaceC10845t.ConnectResult mo42555h() throws Throwable {
        C10831f c10831f;
        C10831f c10831f2;
        Socket socket;
        Socket socket2;
        if (this.rawSocket != null) {
            throw new IllegalStateException("TCP already connected");
        }
        this.call.m42637u().add(this);
        boolean z10 = false;
        try {
            try {
                this.call.getEventListener().connectStart(this.call, getRoute().getSocketAddress(), getRoute().getProxy());
                this.connectionPool.getConnectionListener().m42568d(getRoute(), this.call);
                m42557l();
                z10 = true;
                c10831f2 = this;
                try {
                    InterfaceC10845t.ConnectResult connectResult = new InterfaceC10845t.ConnectResult(c10831f2, null, null, 6, null);
                    c10831f2.call.m42637u().remove(this);
                    return connectResult;
                } catch (IOException e10) {
                    e = e10;
                    IOException iOException = e;
                    if (getRoute().getAddress().getProxy() == null && getRoute().getProxy().type() != Proxy.Type.DIRECT) {
                        getRoute().getAddress().getProxySelector().connectFailed(getRoute().getAddress().getUrl().m34610u(), getRoute().getProxy().address(), iOException);
                    }
                    c10831f2.call.getEventListener().connectFailed(c10831f2.call, getRoute().getSocketAddress(), getRoute().getProxy(), null, iOException);
                    c10831f2.connectionPool.getConnectionListener().m42567c(getRoute(), c10831f2.call, iOException);
                    C10831f c10831f3 = c10831f2;
                    try {
                        InterfaceC10845t.ConnectResult connectResult2 = new InterfaceC10845t.ConnectResult(c10831f3, null, iOException, 2, null);
                        c10831f2.call.m42637u().remove(this);
                        if (!z10 && (socket2 = c10831f2.rawSocket) != null) {
                            C9059q.m37026h(socket2);
                        }
                        return connectResult2;
                    } catch (Throwable th2) {
                        th = th2;
                        c10831f = c10831f3;
                        c10831f.call.m42637u().remove(this);
                        if (!z10) {
                            C9059q.m37026h(socket);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                c10831f.call.m42637u().remove(this);
                if (!z10 && (socket = c10831f.rawSocket) != null) {
                    C9059q.m37026h(socket);
                }
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            c10831f2 = this;
        } catch (Throwable th4) {
            th = th4;
            c10831f = this;
            c10831f.call.m42637u().remove(this);
            if (!z10) {
                C9059q.m37026h(socket);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m42556k() {
        Socket socket = this.javaNetSocket;
        if (socket != null) {
            C9059q.m37026h(socket);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m42557l() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = getRoute().getProxy().type();
        int i10 = type == null ? -1 : b.f40066a[type.ordinal()];
        if (i10 == 1 || i10 == 2) {
            socketCreateSocket = getRoute().getAddress().getSocketFactory().createSocket();
            Intrinsics.checkNotNull(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(getRoute().getProxy());
        }
        this.rawSocket = socketCreateSocket;
        if (this.canceled) {
            throw new IOException("canceled");
        }
        socketCreateSocket.setSoTimeout(this.socketReadTimeoutMillis);
        try {
            C9733c.INSTANCE.m39027e().mo39014h(socketCreateSocket, getRoute().getSocketAddress(), this.socketConnectTimeoutMillis);
            try {
                this.socket = C10827b.m42542b(socketCreateSocket);
            } catch (NullPointerException e10) {
                if (Intrinsics.m30301c(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + getRoute().getSocketAddress());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m42558m(SSLSocket sslSocket, C8410m connectionSpec) {
        final C8386a address = getRoute().getAddress();
        try {
            if (connectionSpec.getSupportsTlsExtensions()) {
                C9733c.INSTANCE.m39027e().mo39003g(sslSocket, address.getUrl().getHost(), address.m34169f());
            }
            sslSocket.startHandshake();
            SSLSession session = sslSocket.getSession();
            C8421x.Companion companion = C8421x.INSTANCE;
            Intrinsics.checkNotNull(session);
            final C8421x c8421xM34569c = companion.m34569c(session);
            HostnameVerifier hostnameVerifier = address.getHostnameVerifier();
            Intrinsics.checkNotNull(hostnameVerifier);
            if (hostnameVerifier.verify(address.getUrl().getHost(), session)) {
                final C8400h certificatePinner = address.getCertificatePinner();
                Intrinsics.checkNotNull(certificatePinner);
                final C8421x c8421x = new C8421x(c8421xM34569c.getTlsVersion(), c8421xM34569c.getCipherSuite(), c8421xM34569c.m34562d(), new Function0() { // from class: rv.d
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10831f.m42545n(certificatePinner, c8421xM34569c, address);
                    }
                });
                this.handshake = c8421x;
                certificatePinner.m34424d(address.getUrl().getHost(), new Function0() { // from class: rv.e
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10831f.m42546o(c8421x);
                    }
                });
                String strMo39004j = connectionSpec.getSupportsTlsExtensions() ? C9733c.INSTANCE.m39027e().mo39004j(sslSocket) : null;
                this.javaNetSocket = sslSocket;
                this.socket = C10827b.m42542b(sslSocket);
                this.protocol = strMo39004j != null ? EnumC8395e0.INSTANCE.m34369a(strMo39004j) : EnumC8395e0.HTTP_1_1;
                C9733c.INSTANCE.m39027e().m39019d(sslSocket);
                return;
            }
            List<Certificate> listM34563e = c8421xM34569c.m34563e();
            if (listM34563e.isEmpty()) {
                throw new SSLPeerUnverifiedException("Hostname " + address.getUrl().getHost() + " not verified (no certificates)");
            }
            Certificate certificate = listM34563e.get(0);
            Intrinsics.m30302d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) certificate;
            throw new SSLPeerUnverifiedException(C7312r.m30615p("\n            |Hostname " + address.getUrl().getHost() + " not verified:\n            |    certificate: " + C8400h.INSTANCE.m34429a(x509Certificate) + "\n            |    DN: " + x509Certificate.getSubjectDN().getName() + "\n            |    subjectAltNames: " + C1426d.f5931a.m7672a(x509Certificate) + "\n            ", null, 1, null));
        } catch (Throwable th2) {
            C9733c.INSTANCE.m39027e().m39019d(sslSocket);
            C9059q.m37026h(sslSocket);
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public final InterfaceC10845t.ConnectResult m42559p() throws IOException {
        C8397f0 c8397f0M42561s = m42561s();
        if (c8397f0M42561s == null) {
            return new InterfaceC10845t.ConnectResult(this, null, null, 6, null);
        }
        Socket socket = this.rawSocket;
        if (socket != null) {
            C9059q.m37026h(socket);
        }
        int i10 = this.attempt + 1;
        if (i10 < 21) {
            this.call.getEventListener().connectEnd(this.call, getRoute().getSocketAddress(), getRoute().getProxy(), null);
            return new InterfaceC10845t.ConnectResult(this, m42547r(this, i10, c8397f0M42561s, 0, false, 12, null), null, 4, null);
        }
        ProtocolException protocolException = new ProtocolException("Too many tunnel connections attempted: 21");
        this.call.getEventListener().connectFailed(this.call, getRoute().getSocketAddress(), getRoute().getProxy(), null, protocolException);
        this.connectionPool.getConnectionListener().m42567c(getRoute(), this.call, protocolException);
        return new InterfaceC10845t.ConnectResult(this, null, protocolException, 2, null);
    }

    /* JADX INFO: renamed from: q */
    public final C10831f m42560q(int attempt, C8397f0 tunnelRequest, int connectionSpecIndex, boolean isTlsFallback) {
        return new C10831f(this.taskRunner, this.connectionPool, this.readTimeoutMillis, this.writeTimeoutMillis, this.socketConnectTimeoutMillis, this.socketReadTimeoutMillis, this.pingIntervalMillis, this.retryOnConnectionFailure, this.call, this.routePlanner, getRoute(), this.routes, attempt, tunnelRequest, connectionSpecIndex, isTlsFallback);
    }

    /* JADX INFO: renamed from: s */
    public final C8397f0 m42561s() throws IOException {
        C8397f0 c8397f0 = this.tunnelRequest;
        Intrinsics.checkNotNull(c8397f0);
        String str = "CONNECT " + C9059q.m37038t(getRoute().getAddress().getUrl(), true) + " HTTP/1.1";
        while (true) {
            InterfaceC10826a interfaceC10826a = this.socket;
            if (interfaceC10826a == null) {
                Intrinsics.m30319u("socket");
                interfaceC10826a = null;
            }
            C11565b c11565b = new C11565b(null, this, interfaceC10826a);
            InterfaceC10826a interfaceC10826a2 = this.socket;
            if (interfaceC10826a2 == null) {
                Intrinsics.m30319u("socket");
                interfaceC10826a2 = null;
            }
            C4739m0 timeout = interfaceC10826a2.getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String().getTimeout();
            long j10 = this.readTimeoutMillis;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            timeout.mo22530g(j10, timeUnit);
            InterfaceC10826a interfaceC10826a3 = this.socket;
            if (interfaceC10826a3 == null) {
                Intrinsics.m30319u("socket");
                interfaceC10826a3 = null;
            }
            interfaceC10826a3.getSink().getTimeout().mo22530g(this.writeTimeoutMillis, timeUnit);
            c11565b.m44947B(c8397f0.getHeaders(), str);
            c11565b.mo43770b();
            C8401h0.a aVarMo43773e = c11565b.mo43773e(false);
            Intrinsics.checkNotNull(aVarMo43773e);
            C8401h0 c8401h0M34458c = aVarMo43773e.m34472q(c8397f0).m34458c();
            c11565b.m44946A(c8401h0M34458c);
            int code = c8401h0M34458c.getCode();
            if (code == 200) {
                return null;
            }
            if (code != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + c8401h0M34458c.getCode());
            }
            C8397f0 c8397f0Mo34179a = getRoute().getAddress().getProxyAuthenticator().mo34179a(getRoute(), c8401h0M34458c);
            if (c8397f0Mo34179a == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (C7318x.m30622E("close", C8401h0.m34436n(c8401h0M34458c, "Connection", null, 2, null), true)) {
                return c8397f0Mo34179a;
            }
            c8397f0 = c8397f0Mo34179a;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public final List<C8405j0> m42562t() {
        return this.routes;
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    public final C10831f m42563u(@NotNull List<C8410m> connectionSpecs, @NotNull SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        int i10 = this.connectionSpecIndex + 1;
        int size = connectionSpecs.size();
        for (int i11 = i10; i11 < size; i11++) {
            if (connectionSpecs.get(i11).m34514e(sslSocket)) {
                return m42547r(this, 0, null, i11, this.connectionSpecIndex != -1, 3, null);
            }
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public final C10831f m42564v(@NotNull List<C8410m> connectionSpecs, @NotNull SSLSocket sslSocket) throws UnknownServiceException {
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (this.connectionSpecIndex != -1) {
            return this;
        }
        C10831f c10831fM42563u = m42563u(connectionSpecs, sslSocket);
        if (c10831fM42563u != null) {
            return c10831fM42563u;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.isTlsFallback);
        sb2.append(", modes=");
        sb2.append(connectionSpecs);
        sb2.append(", supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        Intrinsics.checkNotNull(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        throw new UnknownServiceException(sb2.toString());
    }
}
