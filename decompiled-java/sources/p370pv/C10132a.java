package p370pv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import mv.AbstractC8416s;
import mv.C8390c;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8422y;
import mv.EnumC8395e0;
import mv.InterfaceC8387a0;
import mv.InterfaceC8394e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4739m0;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;
import p317nv.C9051i;
import p317nv.C9056n;
import p317nv.C9059q;
import p431rv.C10838m;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import sv.C11124e;
import sv.C11125f;
import sv.C11127h;

/* JADX INFO: renamed from: pv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00132\u00020\u0001:\u0001\u000eB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lpv/a;", "Lmv/a0;", "Lmv/c;", "cache", "<init>", "(Lmv/c;)V", "Lmv/a0$a;", "chain", "Lmv/h0;", "intercept", "(Lmv/a0$a;)Lmv/h0;", "Lpv/c;", "cacheRequest", Payload.RESPONSE, "a", "(Lpv/c;Lmv/h0;)Lmv/h0;", "Lmv/c;", "getCache$okhttp", "()Lmv/c;", "b", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10132a implements InterfaceC8387a0 {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final C8390c cache;

    /* JADX INFO: renamed from: pv.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lpv/a$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/y;", "cachedHeaders", "networkHeaders", "b", "(Lmv/y;Lmv/y;)Lmv/y;", BuildConfig.FLAVOR, "fieldName", BuildConfig.FLAVOR, "d", "(Ljava/lang/String;)Z", "c", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final C8422y m40353b(C8422y cachedHeaders, C8422y networkHeaders) {
            C8422y.a aVar = new C8422y.a();
            int size = cachedHeaders.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strM34574c = cachedHeaders.m34574c(i10);
                String strM34577g = cachedHeaders.m34577g(i10);
                if ((!C7318x.m30622E("Warning", strM34574c, true) || !C7318x.m30637T(strM34577g, "1", false, 2, null)) && (m40354c(strM34574c) || !m40355d(strM34574c) || networkHeaders.m34572a(strM34574c) == null)) {
                    aVar.m34582d(strM34574c, strM34577g);
                }
            }
            int size2 = networkHeaders.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strM34574c2 = networkHeaders.m34574c(i11);
                if (!m40354c(strM34574c2) && m40355d(strM34574c2)) {
                    aVar.m34582d(strM34574c2, networkHeaders.m34577g(i11));
                }
            }
            return aVar.m34584f();
        }

        /* JADX INFO: renamed from: c */
        public final boolean m40354c(String fieldName) {
            return C7318x.m30622E("Content-Length", fieldName, true) || C7318x.m30622E("Content-Encoding", fieldName, true) || C7318x.m30622E("Content-Type", fieldName, true);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m40355d(String fieldName) {
            return (C7318x.m30622E("Connection", fieldName, true) || C7318x.m30622E("Keep-Alive", fieldName, true) || C7318x.m30622E("Proxy-Authenticate", fieldName, true) || C7318x.m30622E("Proxy-Authorization", fieldName, true) || C7318x.m30622E("TE", fieldName, true) || C7318x.m30622E("Trailers", fieldName, true) || C7318x.m30622E("Transfer-Encoding", fieldName, true) || C7318x.m30622E("Upgrade", fieldName, true)) ? false : true;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: pv.a$b */
    @Metadata(m29991d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"pv/a$b", "Lew/l0;", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", "Lew/m0;", "t", "()Lew/m0;", BuildConfig.FLAVOR, "close", "()V", BuildConfig.FLAVOR, "a", "Z", "cacheRequestClosed", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC4737l0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean cacheRequestClosed;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4726g f37993b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC10134c f37994c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC4724f f37995d;

        public b(InterfaceC4726g interfaceC4726g, InterfaceC10134c interfaceC10134c, InterfaceC4724f interfaceC4724f) {
            this.f37993b = interfaceC4726g;
            this.f37994c = interfaceC10134c;
            this.f37995d = interfaceC4724f;
        }

        @Override // p115ew.InterfaceC4737l0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.cacheRequestClosed && !C9059q.m37027i(this, 100, TimeUnit.MILLISECONDS)) {
                this.cacheRequestClosed = true;
                this.f37994c.mo34220a();
            }
            this.f37993b.close();
        }

        @Override // p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(C4722e sink, long byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                long jMo22351f3 = this.f37993b.mo22351f3(sink, byteCount);
                if (jMo22351f3 != -1) {
                    sink.m22395f(this.f37995d.getBufferField(), sink.getSize() - jMo22351f3, jMo22351f3);
                    this.f37995d.mo22405l0();
                    return jMo22351f3;
                }
                if (!this.cacheRequestClosed) {
                    this.cacheRequestClosed = true;
                    this.f37995d.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (this.cacheRequestClosed) {
                    throw e10;
                }
                this.cacheRequestClosed = true;
                this.f37994c.mo34220a();
                throw e10;
            }
        }

        @Override // p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: t */
        public C4739m0 getTimeout() {
            return this.f37993b.getTimeout();
        }
    }

    public C10132a(@Nullable C8390c c8390c) {
        this.cache = c8390c;
    }

    /* JADX INFO: renamed from: a */
    public final C8401h0 m40351a(InterfaceC10134c cacheRequest, C8401h0 response) {
        if (cacheRequest == null) {
            return response;
        }
        b bVar = new b(response.getBody().getBodySource(), cacheRequest, C4751v.m22555b(cacheRequest.getBody()));
        return response.m34451s().m34457b(new C11127h(C8401h0.m34436n(response, "Content-Type", null, 2, null), response.getBody().getContentLength(), C4751v.m22556c(bVar))).m34458c();
    }

    @Override // mv.InterfaceC8387a0
    @NotNull
    public C8401h0 intercept(@NotNull InterfaceC8387a0.a chain) {
        AbstractC8416s eventListener;
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC8394e interfaceC8394eCall = chain.call();
        C8390c c8390c = this.cache;
        C8401h0 c8401h0M34192b = c8390c != null ? c8390c.m34192b(C10133b.m40357b(chain.getRequest())) : null;
        C10135d c10135dM40362b = new C10135d.b(System.currentTimeMillis(), chain.getRequest(), c8401h0M34192b).m40362b();
        C8397f0 c8397f0M40359b = c10135dM40362b.getNetworkRequest();
        C8401h0 c8401h0M40358a = c10135dM40362b.getCacheResponse();
        C8390c c8390c2 = this.cache;
        if (c8390c2 != null) {
            c8390c2.m34201n(c10135dM40362b);
        }
        C10838m c10838m = interfaceC8394eCall instanceof C10838m ? (C10838m) interfaceC8394eCall : null;
        if (c10838m == null || (eventListener = c10838m.getEventListener()) == null) {
            eventListener = AbstractC8416s.NONE;
        }
        if (c8401h0M34192b != null && c8401h0M40358a == null) {
            C9056n.m36998f(c8401h0M34192b.getBody());
        }
        if (c8397f0M40359b == null && c8401h0M40358a == null) {
            C8401h0 c8401h0M34458c = new C8401h0.a().m34472q(chain.getRequest()).m34470o(EnumC8395e0.HTTP_1_1).m34461f(504).m34467l("Unsatisfiable Request (only-if-cached)").m34473r(-1L).m34471p(System.currentTimeMillis()).m34458c();
            eventListener.satisfactionFailure(interfaceC8394eCall, c8401h0M34458c);
            return c8401h0M34458c;
        }
        if (c8397f0M40359b == null) {
            Intrinsics.checkNotNull(c8401h0M40358a);
            C8401h0 c8401h0M34458c2 = c8401h0M40358a.m34451s().m34459d(C9051i.m36943a(c8401h0M40358a)).m34458c();
            eventListener.cacheHit(interfaceC8394eCall, c8401h0M34458c2);
            return c8401h0M34458c2;
        }
        if (c8401h0M40358a != null) {
            eventListener.cacheConditionalHit(interfaceC8394eCall, c8401h0M40358a);
        } else if (this.cache != null) {
            eventListener.cacheMiss(interfaceC8394eCall);
        }
        try {
            C8401h0 c8401h0Mo34176a = chain.mo34176a(c8397f0M40359b);
            if (c8401h0Mo34176a == null && c8401h0M34192b != null) {
                C9056n.m36998f(c8401h0M34192b.getBody());
            }
            if (c8401h0M40358a != null) {
                if (c8401h0Mo34176a != null && c8401h0Mo34176a.getCode() == 304) {
                    C8401h0 c8401h0M34458c3 = c8401h0M40358a.m34451s().m34465j(INSTANCE.m40353b(c8401h0M40358a.getHeaders(), c8401h0Mo34176a.getHeaders())).m34473r(c8401h0Mo34176a.getSentRequestAtMillis()).m34471p(c8401h0Mo34176a.getReceivedResponseAtMillis()).m34459d(C9051i.m36943a(c8401h0M40358a)).m34468m(C9051i.m36943a(c8401h0Mo34176a)).m34458c();
                    c8401h0Mo34176a.getBody().close();
                    C8390c c8390c3 = this.cache;
                    Intrinsics.checkNotNull(c8390c3);
                    c8390c3.m34200m();
                    this.cache.m34202o(c8401h0M40358a, c8401h0M34458c3);
                    eventListener.cacheHit(interfaceC8394eCall, c8401h0M34458c3);
                    return c8401h0M34458c3;
                }
                C9056n.m36998f(c8401h0M40358a.getBody());
            }
            Intrinsics.checkNotNull(c8401h0Mo34176a);
            C8401h0 c8401h0M34458c4 = c8401h0Mo34176a.m34451s().m34459d(c8401h0M40358a != null ? C9051i.m36943a(c8401h0M40358a) : null).m34468m(C9051i.m36943a(c8401h0Mo34176a)).m34458c();
            if (this.cache != null) {
                C8397f0 c8397f0M40357b = C10133b.m40357b(c8397f0M40359b);
                if (C11124e.m43780b(c8401h0M34458c4) && C10135d.INSTANCE.m40360a(c8401h0M34458c4, c8397f0M40357b)) {
                    C8401h0 c8401h0M40351a = m40351a(this.cache.m34196f(c8401h0M34458c4.m34451s().m34472q(c8397f0M40357b).m34458c()), c8401h0M34458c4);
                    if (c8401h0M40358a != null) {
                        eventListener.cacheMiss(interfaceC8394eCall);
                    }
                    return c8401h0M40351a;
                }
                if (C11125f.m43787a(c8397f0M40359b.getMethod())) {
                    try {
                        this.cache.m34197g(c8397f0M40359b);
                    } catch (IOException unused) {
                    }
                }
            }
            return c8401h0M34458c4;
        } catch (Throwable th2) {
            if (c8401h0M34192b != null) {
                C9056n.m36998f(c8401h0M34192b.getBody());
            }
            throw th2;
        }
    }
}
