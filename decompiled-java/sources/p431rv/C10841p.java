package p431rv;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.util.List;
import mv.C8386a;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8405j0;
import mv.C8410m;
import mv.C8423z;
import mv.EnumC8395e0;
import okhttp3.internal.platform.C9733c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317nv.C9059q;
import p401qv.C10557d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7206i;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rv.p */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u001f\u0010 J/\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001e2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0000¢\u0006\u0004\b&\u0010'J)\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020#2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0000¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00152\u0006\u0010(\u001a\u00020#H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0004\u0018\u00010#2\u0006\u00107\u001a\u00020+H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010?R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010?R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010?R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010@R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010@R\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b:\u0010CR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010DR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010ER\u0014\u0010F\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR \u0010U\u001a\b\u0012\u0004\u0012\u00020\u001b0Q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b>\u0010T¨\u0006V"}, m29992d2 = {"Lrv/p;", "Lrv/t;", "Lqv/d;", "taskRunner", "Lrv/o;", "connectionPool", BuildConfig.FLAVOR, "readTimeoutMillis", "writeTimeoutMillis", "socketConnectTimeoutMillis", "socketReadTimeoutMillis", "pingIntervalMillis", BuildConfig.FLAVOR, "retryOnConnectionFailure", "fastFallback", "Lmv/a;", "address", "Lrv/s;", "routeDatabase", "Lrv/m;", "call", "Lmv/f0;", "request", "<init>", "(Lqv/d;Lrv/o;IIIIIZZLmv/a;Lrv/s;Lrv/m;Lmv/f0;)V", "m", "()Z", "Lrv/t$b;", "d", "()Lrv/t$b;", "Lrv/f;", "h", "()Lrv/f;", "planToReplace", BuildConfig.FLAVOR, "Lmv/j0;", "routes", "Lrv/r;", "l", "(Lrv/f;Ljava/util/List;)Lrv/r;", "route", "i", "(Lmv/j0;Ljava/util/List;)Lrv/f;", "Lrv/n;", "failedConnection", "e", "(Lrv/n;)Z", "Lmv/z;", "url", "f", "(Lmv/z;)Z", "k", "()Lrv/r;", "g", "(Lmv/j0;)Lmv/f0;", "connection", "o", "(Lrv/n;)Lmv/j0;", "a", "Lqv/d;", "b", "Lrv/o;", "c", "I", "Z", "j", "Lmv/a;", "()Lmv/a;", "Lrv/s;", "Lrv/m;", "doExtensiveHealthChecks", "Lrv/u$b;", "n", "Lrv/u$b;", "routeSelection", "Lrv/u;", "Lrv/u;", "routeSelector", "p", "Lmv/j0;", "nextRouteToTry", "Lkotlin/collections/i;", "q", "Lkotlin/collections/i;", "()Lkotlin/collections/i;", "deferredPlans", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10841p implements InterfaceC10845t {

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
    public final boolean fastFallback;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C8386a address;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C10844s routeDatabase;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C10838m call;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final boolean doExtensiveHealthChecks;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public C10846u.b routeSelection;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public C10846u routeSelector;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public C8405j0 nextRouteToTry;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C7206i<InterfaceC10845t.b> deferredPlans;

    public C10841p(@NotNull C10557d taskRunner, @NotNull C10840o connectionPool, int i10, int i11, int i12, int i13, int i14, boolean z10, boolean z11, @NotNull C8386a address, @NotNull C10844s routeDatabase, @NotNull C10838m call, @NotNull C8397f0 request) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(request, "request");
        this.taskRunner = taskRunner;
        this.connectionPool = connectionPool;
        this.readTimeoutMillis = i10;
        this.writeTimeoutMillis = i11;
        this.socketConnectTimeoutMillis = i12;
        this.socketReadTimeoutMillis = i13;
        this.pingIntervalMillis = i14;
        this.retryOnConnectionFailure = z10;
        this.fastFallback = z11;
        this.address = address;
        this.routeDatabase = routeDatabase;
        this.call = call;
        this.doExtensiveHealthChecks = !Intrinsics.m30301c(request.getMethod(), "GET");
        this.deferredPlans = new C7206i<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ C10831f m42682j(C10841p c10841p, C8405j0 c8405j0, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        return c10841p.m42691i(c8405j0, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ C10843r m42683n(C10841p c10841p, C10831f c10831f, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c10831f = null;
        }
        if ((i10 & 2) != 0) {
            list = null;
        }
        return c10841p.m42693l(c10831f, list);
    }

    @Override // p431rv.InterfaceC10845t
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public C8386a getAddress() {
        return this.address;
    }

    @Override // p431rv.InterfaceC10845t
    @NotNull
    /* JADX INFO: renamed from: c */
    public C7206i<InterfaceC10845t.b> mo42685c() {
        return this.deferredPlans;
    }

    @Override // p431rv.InterfaceC10845t
    @NotNull
    /* JADX INFO: renamed from: d */
    public InterfaceC10845t.b mo42686d() throws IOException {
        C10843r c10843rM42692k = m42692k();
        if (c10843rM42692k != null) {
            return c10843rM42692k;
        }
        C10843r c10843rM42683n = m42683n(this, null, null, 3, null);
        if (c10843rM42683n != null) {
            return c10843rM42683n;
        }
        if (!mo42685c().isEmpty()) {
            return mo42685c().removeFirst();
        }
        C10831f c10831fM42690h = m42690h();
        C10843r c10843rM42693l = m42693l(c10831fM42690h, c10831fM42690h.m42562t());
        return c10843rM42693l != null ? c10843rM42693l : c10831fM42690h;
    }

    @Override // p431rv.InterfaceC10845t
    /* JADX INFO: renamed from: e */
    public boolean mo42687e(@Nullable C10839n failedConnection) {
        C10846u c10846u;
        C8405j0 c8405j0M42695o;
        if (!mo42685c().isEmpty() || this.nextRouteToTry != null) {
            return true;
        }
        if (failedConnection != null && (c8405j0M42695o = m42695o(failedConnection)) != null) {
            this.nextRouteToTry = c8405j0M42695o;
            return true;
        }
        C10846u.b bVar = this.routeSelection;
        if ((bVar == null || !bVar.m42721b()) && (c10846u = this.routeSelector) != null) {
            return c10846u.m42713a();
        }
        return true;
    }

    @Override // p431rv.InterfaceC10845t
    /* JADX INFO: renamed from: f */
    public boolean mo42688f(@NotNull C8423z url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C8423z url2 = getAddress().getUrl();
        return url.getPort() == url2.getPort() && Intrinsics.m30301c(url.getHost(), url2.getHost());
    }

    /* JADX INFO: renamed from: g */
    public final C8397f0 m42689g(C8405j0 route) {
        C8397f0 c8397f0M34384b = new C8397f0.a().m34404v(route.getAddress().getUrl()).m34397o("CONNECT", null).m34395m("Host", C9059q.m37038t(route.getAddress().getUrl(), true)).m34395m("Proxy-Connection", "Keep-Alive").m34395m("User-Agent", "okhttp/5.3.2").m34384b();
        C8397f0 c8397f0Mo34179a = route.getAddress().getProxyAuthenticator().mo34179a(route, new C8401h0.a().m34472q(c8397f0M34384b).m34470o(EnumC8395e0.HTTP_1_1).m34461f(407).m34467l("Preemptive Authenticate").m34473r(-1L).m34471p(-1L).m34464i("Proxy-Authenticate", "OkHttp-Preemptive").m34458c());
        return c8397f0Mo34179a == null ? c8397f0M34384b : c8397f0Mo34179a;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final C10831f m42690h() throws IOException {
        C8405j0 c8405j0 = this.nextRouteToTry;
        if (c8405j0 != null) {
            this.nextRouteToTry = null;
            return m42682j(this, c8405j0, null, 2, null);
        }
        C10846u.b bVar = this.routeSelection;
        if (bVar != null && bVar.m42721b()) {
            return m42682j(this, bVar.m42722c(), null, 2, null);
        }
        C10846u c10846u = this.routeSelector;
        if (c10846u == null) {
            c10846u = new C10846u(getAddress(), this.routeDatabase, this.call, this.fastFallback);
            this.routeSelector = c10846u;
        }
        if (!c10846u.m42713a()) {
            throw new IOException("exhausted all routes");
        }
        C10846u.b bVarM42715c = c10846u.m42715c();
        this.routeSelection = bVarM42715c;
        if (mo42694m()) {
            throw new IOException("Canceled");
        }
        return m42691i(bVarM42715c.m42722c(), bVarM42715c.m42720a());
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final C10831f m42691i(@NotNull C8405j0 route, @Nullable List<C8405j0> routes) throws UnknownServiceException {
        Intrinsics.checkNotNullParameter(route, "route");
        if (route.getAddress().getSslSocketFactory() == null) {
            if (!route.getAddress().m34165b().contains(C8410m.f32134k)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String host = route.getAddress().getUrl().getHost();
            if (!C9733c.INSTANCE.m39027e().mo39006l(host)) {
                throw new UnknownServiceException("CLEARTEXT communication to " + host + " not permitted by network security policy");
            }
        } else if (route.getAddress().m34169f().contains(EnumC8395e0.H2_PRIOR_KNOWLEDGE)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        return new C10831f(this.taskRunner, this.connectionPool, this.readTimeoutMillis, this.writeTimeoutMillis, this.socketConnectTimeoutMillis, this.socketReadTimeoutMillis, this.pingIntervalMillis, this.retryOnConnectionFailure, this.call, this, route, routes, 0, route.m34502c() ? m42689g(route) : null, -1, false);
    }

    /* JADX INFO: renamed from: k */
    public final C10843r m42692k() {
        Socket socketM42619D;
        boolean z10;
        C10839n connection = this.call.getConnection();
        if (connection == null) {
            return null;
        }
        boolean zM42664q = connection.m42664q(this.doExtensiveHealthChecks);
        synchronized (connection) {
            try {
                if (!zM42664q) {
                    z10 = !connection.getNoNewExchanges();
                    connection.m42671x(true);
                    socketM42619D = this.call.m42619D();
                } else if (connection.getNoNewExchanges() || !mo42688f(connection.m42668u().getAddress().getUrl())) {
                    socketM42619D = this.call.m42619D();
                    z10 = false;
                } else {
                    z10 = false;
                    socketM42619D = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.call.getConnection() != null) {
            if (socketM42619D == null) {
                return new C10843r(connection);
            }
            throw new IllegalStateException("Check failed.");
        }
        if (socketM42619D != null) {
            C9059q.m37026h(socketM42619D);
        }
        this.call.getEventListener().connectionReleased(this.call, connection);
        connection.getConnectionListener().m42571g(connection, this.call);
        if (socketM42619D != null) {
            connection.getConnectionListener().m42570f(connection);
        } else if (z10) {
            connection.getConnectionListener().m42572h(connection);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final C10843r m42693l(@Nullable C10831f planToReplace, @Nullable List<C8405j0> routes) {
        C10839n c10839nM42674a = this.connectionPool.m42674a(this.doExtensiveHealthChecks, getAddress(), this.call, routes, planToReplace != null && planToReplace.getIsReady());
        if (c10839nM42674a == null) {
            return null;
        }
        if (planToReplace != null) {
            this.nextRouteToTry = planToReplace.getRoute();
            planToReplace.m42556k();
        }
        this.call.getEventListener().connectionAcquired(this.call, c10839nM42674a);
        c10839nM42674a.getConnectionListener().m42569e(c10839nM42674a, this.call);
        return new C10843r(c10839nM42674a);
    }

    @Override // p431rv.InterfaceC10845t
    /* JADX INFO: renamed from: m */
    public boolean mo42694m() {
        return this.call.getCanceled();
    }

    /* JADX INFO: renamed from: o */
    public final C8405j0 m42695o(C10839n connection) {
        C8405j0 c8405j0M42668u;
        synchronized (connection) {
            c8405j0M42668u = null;
            if (connection.getRouteFailureCount() == 0 && connection.getNoNewExchanges() && C9059q.m37024f(connection.m42668u().getAddress().getUrl(), getAddress().getUrl())) {
                c8405j0M42668u = connection.m42668u();
            }
        }
        return c8405j0M42668u;
    }
}
