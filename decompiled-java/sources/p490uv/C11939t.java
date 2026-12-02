package p490uv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import mv.C8393d0;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8422y;
import mv.EnumC8395e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4739m0;
import p115ew.InterfaceC4733j0;
import p115ew.InterfaceC4735k0;
import p115ew.InterfaceC4737l0;
import p317nv.C9059q;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sv.C11124e;
import sv.C11126g;
import sv.C11128i;
import sv.C11130k;
import sv.InterfaceC11123d;

/* JADX INFO: renamed from: uv.t */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0016\u00103\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00102R\u0014\u00105\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u00104R\u0014\u00109\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, m29992d2 = {"Luv/t;", "Lsv/d;", "Lmv/d0;", "client", "Lsv/d$a;", "carrier", "Lsv/g;", "chain", "Luv/o;", "http2Connection", "<init>", "(Lmv/d0;Lsv/d$a;Lsv/g;Luv/o;)V", "Lmv/f0;", "request", BuildConfig.FLAVOR, "contentLength", "Lew/j0;", "j", "(Lmv/f0;J)Lew/j0;", BuildConfig.FLAVOR, "a", "(Lmv/f0;)V", "g", "()V", "b", BuildConfig.FLAVOR, "expectContinue", "Lmv/h0$a;", "e", "(Z)Lmv/h0$a;", "Lmv/h0;", Payload.RESPONSE, "f", "(Lmv/h0;)J", "Lew/l0;", "d", "(Lmv/h0;)Lew/l0;", "cancel", "Lsv/d$a;", "i", "()Lsv/d$a;", "Lsv/g;", "c", "Luv/o;", "Luv/v;", "Luv/v;", "stream", "Lmv/e0;", "Lmv/e0;", "protocol", "Z", "canceled", "()Z", "isResponseComplete", "Lew/k0;", "h", "()Lew/k0;", "socket", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11939t implements InterfaceC11123d {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final List<String> f43785h = C9059q.m37030l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final List<String> f43786i = C9059q.m37030l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11123d.a carrier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11126g chain;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C11934o http2Connection;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public volatile C11941v stream;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC8395e0 protocol;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public volatile boolean canceled;

    /* JADX INFO: renamed from: uv.t$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Luv/t$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/f0;", "request", BuildConfig.FLAVOR, "Luv/d;", "a", "(Lmv/f0;)Ljava/util/List;", "Lmv/y;", "headerBlock", "Lmv/e0;", "protocol", "Lmv/h0$a;", "b", "(Lmv/y;Lmv/e0;)Lmv/h0$a;", BuildConfig.FLAVOR, "CONNECTION", "Ljava/lang/String;", "HOST", "KEEP_ALIVE", "PROXY_CONNECTION", "TRANSFER_ENCODING", "TE", "ENCODING", "UPGRADE", "HTTP_2_SKIPPED_REQUEST_HEADERS", "Ljava/util/List;", "HTTP_2_SKIPPED_RESPONSE_HEADERS", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<C11923d> m46247a(@NotNull C8397f0 request) {
            Intrinsics.checkNotNullParameter(request, "request");
            C8422y headers = request.getHeaders();
            ArrayList arrayList = new ArrayList(headers.size() + 4);
            arrayList.add(new C11923d(C11923d.f43675g, request.getMethod()));
            arrayList.add(new C11923d(C11923d.f43676h, C11128i.f41201a.m43804c(request.getUrl())));
            String strM34374e = request.m34374e("Host");
            if (strM34374e != null) {
                arrayList.add(new C11923d(C11923d.f43678j, strM34374e));
            }
            arrayList.add(new C11923d(C11923d.f43677i, request.getUrl().getScheme()));
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strM34574c = headers.m34574c(i10);
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String lowerCase = strM34574c.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!C11939t.f43785h.contains(lowerCase) || (Intrinsics.m30301c(lowerCase, "te") && Intrinsics.m30301c(headers.m34577g(i10), "trailers"))) {
                    arrayList.add(new C11923d(lowerCase, headers.m34577g(i10)));
                }
            }
            return arrayList;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C8401h0.a m46248b(@NotNull C8422y headerBlock, @NotNull EnumC8395e0 protocol) throws ProtocolException {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            C8422y.a aVar = new C8422y.a();
            int size = headerBlock.size();
            C11130k c11130kM43811a = null;
            for (int i10 = 0; i10 < size; i10++) {
                String strM34574c = headerBlock.m34574c(i10);
                String strM34577g = headerBlock.m34577g(i10);
                if (Intrinsics.m30301c(strM34574c, ":status")) {
                    c11130kM43811a = C11130k.INSTANCE.m43811a("HTTP/1.1 " + strM34577g);
                } else if (!C11939t.f43786i.contains(strM34574c)) {
                    aVar.m34582d(strM34574c, strM34577g);
                }
            }
            if (c11130kM43811a != null) {
                return new C8401h0.a().m34470o(protocol).m34461f(c11130kM43811a.code).m34467l(c11130kM43811a.message).m34465j(aVar.m34584f());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        public Companion() {
        }
    }

    public C11939t(@NotNull C8393d0 client, @NotNull InterfaceC11123d.a carrier, @NotNull C11126g chain, @NotNull C11934o http2Connection) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(http2Connection, "http2Connection");
        this.carrier = carrier;
        this.chain = chain;
        this.http2Connection = http2Connection;
        List<EnumC8395e0> listM34277C = client.m34277C();
        EnumC8395e0 enumC8395e0 = EnumC8395e0.H2_PRIOR_KNOWLEDGE;
        this.protocol = listM34277C.contains(enumC8395e0) ? enumC8395e0 : EnumC8395e0.HTTP_2;
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: a */
    public void mo43769a(@NotNull C8397f0 request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.stream != null) {
            return;
        }
        this.stream = this.http2Connection.m46207w0(INSTANCE.m46247a(request), request.getBody() != null);
        if (this.canceled) {
            C11941v c11941v = this.stream;
            Intrinsics.checkNotNull(c11941v);
            c11941v.m46284i(EnumC11921b.CANCEL);
            throw new IOException("Canceled");
        }
        C11941v c11941v2 = this.stream;
        Intrinsics.checkNotNull(c11941v2);
        C4739m0 c4739m0M46300y = c11941v2.m46300y();
        long readTimeoutMillis = this.chain.getReadTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c4739m0M46300y.mo22530g(readTimeoutMillis, timeUnit);
        C11941v c11941v3 = this.stream;
        Intrinsics.checkNotNull(c11941v3);
        c11941v3.m46278F().mo22530g(this.chain.getWriteTimeoutMillis(), timeUnit);
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: b */
    public void mo43770b() {
        C11941v c11941v = this.stream;
        Intrinsics.checkNotNull(c11941v);
        c11941v.mo22521b().close();
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: c */
    public boolean mo43771c() {
        C11941v c11941v = this.stream;
        return c11941v != null && c11941v.m46299x();
    }

    @Override // sv.InterfaceC11123d
    public void cancel() {
        this.canceled = true;
        C11941v c11941v = this.stream;
        if (c11941v != null) {
            c11941v.m46284i(EnumC11921b.CANCEL);
        }
    }

    @Override // sv.InterfaceC11123d
    @NotNull
    /* JADX INFO: renamed from: d */
    public InterfaceC4737l0 mo43772d(@NotNull C8401h0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        C11941v c11941v = this.stream;
        Intrinsics.checkNotNull(c11941v);
        return c11941v.mo22520a();
    }

    @Override // sv.InterfaceC11123d
    @Nullable
    /* JADX INFO: renamed from: e */
    public C8401h0.a mo43773e(boolean expectContinue) throws IOException {
        C11941v c11941v = this.stream;
        if (c11941v == null) {
            throw new IOException("stream wasn't created");
        }
        C8401h0.a aVarM46248b = INSTANCE.m46248b(c11941v.m46276D(expectContinue), this.protocol);
        if (expectContinue && aVarM46248b.getCode() == 100) {
            return null;
        }
        return aVarM46248b;
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: f */
    public long mo43774f(@NotNull C8401h0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (C11124e.m43780b(response)) {
            return C9059q.m37029k(response);
        }
        return 0L;
    }

    @Override // sv.InterfaceC11123d
    /* JADX INFO: renamed from: g */
    public void mo43775g() {
        this.http2Connection.flush();
    }

    @Override // sv.InterfaceC11123d
    @NotNull
    /* JADX INFO: renamed from: h */
    public InterfaceC4735k0 mo43776h() {
        C11941v c11941v = this.stream;
        Intrinsics.checkNotNull(c11941v);
        return c11941v;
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
    public InterfaceC4733j0 mo43778j(@NotNull C8397f0 request, long contentLength) {
        Intrinsics.checkNotNullParameter(request, "request");
        C11941v c11941v = this.stream;
        Intrinsics.checkNotNull(c11941v);
        return c11941v.mo22521b();
    }
}
