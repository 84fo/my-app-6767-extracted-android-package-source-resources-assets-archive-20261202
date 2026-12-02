package sv;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import mv.AbstractC8399g0;
import mv.C8393d0;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8405j0;
import mv.C8423z;
import mv.InterfaceC8387a0;
import org.jetbrains.annotations.NotNull;
import p317nv.C9051i;
import p317nv.C9056n;
import p317nv.C9059q;
import p431rv.C10833h;
import p431rv.C10838m;
import p431rv.C10839n;
import p490uv.C11919a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Regex;

/* JADX INFO: renamed from: sv.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\f\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\f\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010%¨\u0006&"}, m29992d2 = {"Lsv/j;", "Lmv/a0;", "Lmv/d0;", "client", "<init>", "(Lmv/d0;)V", "Lmv/a0$a;", "chain", "Lmv/h0;", "intercept", "(Lmv/a0$a;)Lmv/h0;", "Ljava/io/IOException;", "e", "Lrv/m;", "call", "Lmv/f0;", "userRequest", BuildConfig.FLAVOR, "d", "(Ljava/io/IOException;Lrv/m;Lmv/f0;)Z", "(Ljava/io/IOException;Lmv/f0;)Z", "requestSendStarted", "c", "(Ljava/io/IOException;Z)Z", "userResponse", "Lrv/h;", "exchange", "b", "(Lmv/h0;Lrv/h;)Lmv/f0;", BuildConfig.FLAVOR, "method", "a", "(Lmv/h0;Ljava/lang/String;)Lmv/f0;", BuildConfig.FLAVOR, "defaultDelay", "f", "(Lmv/h0;I)I", "Lmv/d0;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11129j implements InterfaceC8387a0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C8393d0 client;

    public C11129j(@NotNull C8393d0 client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    /* JADX INFO: renamed from: a */
    public final C8397f0 m43805a(C8401h0 userResponse, String method) {
        String strM34436n;
        C8423z c8423zM34608s;
        if (!this.client.getFollowRedirects() || (strM34436n = C8401h0.m34436n(userResponse, "Location", null, 2, null)) == null || (c8423zM34608s = userResponse.getRequest().getUrl().m34608s(strM34436n)) == null) {
            return null;
        }
        if (!Intrinsics.m30301c(c8423zM34608s.getScheme(), userResponse.getRequest().getUrl().getScheme()) && !this.client.getFollowSslRedirects()) {
            return null;
        }
        C8397f0.a aVarM34379j = userResponse.getRequest().m34379j();
        if (C11125f.m43788c(method)) {
            int code = userResponse.getCode();
            C11125f c11125f = C11125f.f41188a;
            boolean z10 = c11125f.m43792e(method) || code == 308 || code == 307;
            if (!c11125f.m43791d(method) || code == 308 || code == 307) {
                aVarM34379j.m34397o(method, z10 ? userResponse.getRequest().getBody() : null);
            } else {
                aVarM34379j.m34397o("GET", null);
            }
            if (!z10) {
                aVarM34379j.m34399q("Transfer-Encoding");
                aVarM34379j.m34399q("Content-Length");
                aVarM34379j.m34399q("Content-Type");
            }
        }
        if (!C9059q.m37024f(userResponse.getRequest().getUrl(), c8423zM34608s)) {
            aVarM34379j.m34399q("Authorization");
        }
        return aVarM34379j.m34404v(c8423zM34608s).m34384b();
    }

    /* JADX INFO: renamed from: b */
    public final C8397f0 m43806b(C8401h0 userResponse, C10833h exchange) throws ProtocolException {
        C10839n c10839nM42583j;
        C8405j0 c8405j0M42668u = (exchange == null || (c10839nM42583j = exchange.m42583j()) == null) ? null : c10839nM42583j.m42668u();
        int code = userResponse.getCode();
        String method = userResponse.getRequest().getMethod();
        if (code != 307 && code != 308) {
            if (code == 401) {
                return this.client.getAuthenticator().mo34179a(c8405j0M42668u, userResponse);
            }
            if (code == 421) {
                AbstractC8399g0 body = userResponse.getRequest().getBody();
                if ((body != null && body.mo34227g()) || exchange == null || !exchange.m42587n()) {
                    return null;
                }
                exchange.m42583j().m42667t();
                return userResponse.getRequest();
            }
            if (code == 503) {
                C8401h0 priorResponse = userResponse.getPriorResponse();
                if ((priorResponse == null || priorResponse.getCode() != 503) && m43810f(userResponse, Integer.MAX_VALUE) == 0) {
                    return userResponse.getRequest();
                }
                return null;
            }
            if (code == 407) {
                Intrinsics.checkNotNull(c8405j0M42668u);
                if (c8405j0M42668u.getProxy().type() == Proxy.Type.HTTP) {
                    return this.client.getProxyAuthenticator().mo34179a(c8405j0M42668u, userResponse);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (code == 408) {
                if (!this.client.getRetryOnConnectionFailure()) {
                    return null;
                }
                AbstractC8399g0 body2 = userResponse.getRequest().getBody();
                if (body2 != null && body2.mo34227g()) {
                    return null;
                }
                C8401h0 priorResponse2 = userResponse.getPriorResponse();
                if ((priorResponse2 == null || priorResponse2.getCode() != 408) && m43810f(userResponse, 0) <= 0) {
                    return userResponse.getRequest();
                }
                return null;
            }
            switch (code) {
                case MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE /* 300 */:
                case MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE /* 301 */:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return m43805a(userResponse, method);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m43807c(IOException e10, boolean requestSendStarted) {
        if (e10 instanceof ProtocolException) {
            return false;
        }
        if (e10 instanceof InterruptedIOException) {
            return (e10 instanceof SocketTimeoutException) && !requestSendStarted;
        }
        return (((e10 instanceof SSLHandshakeException) && (e10.getCause() instanceof CertificateException)) || (e10 instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m43808d(IOException e10, C10838m call, C8397f0 userRequest) {
        boolean z10 = e10 instanceof C11919a;
        boolean z11 = !z10;
        if (this.client.getRetryOnConnectionFailure()) {
            return (z10 || !m43809e(e10, userRequest)) && m43807c(e10, z11) && call.m42620F();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m43809e(IOException e10, C8397f0 userRequest) {
        AbstractC8399g0 body = userRequest.getBody();
        return (body != null && body.mo34227g()) || (e10 instanceof FileNotFoundException);
    }

    /* JADX INFO: renamed from: f */
    public final int m43810f(C8401h0 userResponse, int defaultDelay) {
        String strM34436n = C8401h0.m34436n(userResponse, "Retry-After", null, 2, null);
        if (strM34436n == null) {
            return defaultDelay;
        }
        if (!new Regex("\\d+").m30443f(strM34436n)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strM34436n);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
        return numValueOf.intValue();
    }

    @Override // mv.InterfaceC8387a0
    @NotNull
    public C8401h0 intercept(@NotNull InterfaceC8387a0.a chain) throws Throwable {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C11126g c11126g = (C11126g) chain;
        C8397f0 c8397f0M43799j = c11126g.m43799j();
        C10838m call = c11126g.getCall();
        List listM30215k = C7220p.m30215k();
        boolean z10 = false;
        int i10 = 0;
        C8401h0 c8401h0M34458c = null;
        while (true) {
            boolean z11 = true;
            while (true) {
                call.m42629k(c8397f0M43799j, z11, c11126g);
                try {
                    if (call.getCanceled()) {
                        throw new IOException("Canceled");
                    }
                    try {
                    } catch (IOException e10) {
                        boolean zM43808d = m43808d(e10, call, c8397f0M43799j);
                        call.getEventListener().retryDecision(call, e10, zM43808d);
                        if (!zM43808d) {
                            throw C9056n.m36991G(e10, listM30215k);
                        }
                        listM30215k = CollectionsKt.m30053x0(listM30215k, e10);
                        call.m42630l(true);
                        z11 = false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z10 = true;
                }
                call.m42630l(z10);
                throw th;
            }
            c8401h0M34458c = c11126g.mo34176a(c8397f0M43799j).m34451s().m34472q(c8397f0M43799j).m34469n(c8401h0M34458c != null ? C9051i.m36943a(c8401h0M34458c) : null).m34458c();
            C10833h interceptorScopedExchange = call.getInterceptorScopedExchange();
            C8397f0 c8397f0M43806b = m43806b(c8401h0M34458c, interceptorScopedExchange);
            try {
                if (c8397f0M43806b == null) {
                    if (interceptorScopedExchange != null && interceptorScopedExchange.getIsDuplex()) {
                        call.m42621G();
                    }
                    call.getEventListener().followUpDecision(call, c8401h0M34458c, null);
                    call.m42630l(false);
                    return c8401h0M34458c;
                }
                AbstractC8399g0 body = c8397f0M43806b.getBody();
                if (body != null && body.mo34227g()) {
                    call.getEventListener().followUpDecision(call, c8401h0M34458c, null);
                    call.m42630l(false);
                    return c8401h0M34458c;
                }
                C9056n.m36998f(c8401h0M34458c.getBody());
                i10++;
                if (i10 > 20) {
                    call.getEventListener().followUpDecision(call, c8401h0M34458c, null);
                    throw new ProtocolException("Too many follow-up requests: " + i10);
                }
                call.getEventListener().followUpDecision(call, c8401h0M34458c, c8397f0M43806b);
                call.m42630l(true);
                c8397f0M43799j = c8397f0M43806b;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }
}
