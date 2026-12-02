package p088dw;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import lu.C7713c;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.C8389b0;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8422y;
import mv.C8423z;
import mv.InterfaceC8387a0;
import mv.InterfaceC8406k;
import org.jetbrains.annotations.NotNull;
import p115ew.C4722e;
import p115ew.C4744p;
import p115ew.InterfaceC4726g;
import p317nv.C9044b;
import p317nv.C9045c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import sv.C11124e;

/* JADX INFO: renamed from: dw.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\b\u0018\u0000 \b2\u00020\u0001:\u0003\u001f\u0019\u001cB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010(\"\u0004\b\u0007\u0010)¨\u0006*"}, m29992d2 = {"Ldw/a;", "Lmv/a0;", "Ldw/a$c;", "logger", "<init>", "(Ldw/a$c;)V", "Ldw/a$b;", "level", "e", "(Ldw/a$b;)Ldw/a;", "Lmv/a0$a;", "chain", "Lmv/h0;", "intercept", "(Lmv/a0$a;)Lmv/h0;", "Lmv/z;", "url", BuildConfig.FLAVOR, "d", "(Lmv/z;)Ljava/lang/String;", "Lmv/y;", "headers", BuildConfig.FLAVOR, "i", BuildConfig.FLAVOR, "c", "(Lmv/y;I)V", BuildConfig.FLAVOR, "a", "(Lmv/y;)Z", Payload.RESPONSE, "b", "(Lmv/h0;)Z", "Ldw/a$c;", BuildConfig.FLAVOR, "Ljava/util/Set;", "headersToRedact", "queryParamsNameToRedact", "Ldw/a$b;", "getLevel", "()Ldw/a$b;", "(Ldw/a$b;)V", "logging-interceptor"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3953a implements InterfaceC8387a0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final c logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public volatile Set<String> headersToRedact;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public volatile Set<String> queryParamsNameToRedact;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public volatile b level;

    /* JADX INFO: renamed from: dw.a$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m29992d2 = {"Ldw/a$b;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "logging-interceptor"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum b {
        NONE,
        BASIC,
        HEADERS,
        BODY;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC6361a f16793f = C6362b.m27375a(m20131a());
    }

    /* JADX INFO: renamed from: dw.a$c */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m29992d2 = {"Ldw/a$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "message", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", "logging-interceptor"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo19753a(@NotNull String message);
    }

    public C3953a(@NotNull c logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
        this.headersToRedact = C7223q0.m30231d();
        this.queryParamsNameToRedact = C7223q0.m30231d();
        this.level = b.NONE;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20126a(C8422y headers) {
        String strM34572a = headers.m34572a("Content-Encoding");
        return (strM34572a == null || C7318x.m30622E(strM34572a, "identity", true) || C7318x.m30622E(strM34572a, "gzip", true)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20127b(C8401h0 response) {
        C8389b0 f31986d = response.getBody().getMediaType();
        return f31986d != null && Intrinsics.m30301c(f31986d.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), Text.type) && Intrinsics.m30301c(f31986d.getSubtype(), "event-stream");
    }

    /* JADX INFO: renamed from: c */
    public final void m20128c(C8422y headers, int i10) {
        String strM34577g = this.headersToRedact.contains(headers.m34574c(i10)) ? "██" : headers.m34577g(i10);
        this.logger.mo19753a(headers.m34574c(i10) + ": " + strM34577g);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m20129d(@NotNull C8423z url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.queryParamsNameToRedact.isEmpty() || url.m34606q() == 0) {
            return url.getUrl();
        }
        C8423z.a aVarM34633q = url.m34599j().m34633q(null);
        int iM34606q = url.m34606q();
        for (int i10 = 0; i10 < iM34606q; i10++) {
            String strM34604o = url.m34604o(i10);
            aVarM34633q.m34617a(strM34604o, this.queryParamsNameToRedact.contains(strM34604o) ? "██" : url.m34605p(i10));
        }
        return aVarM34633q.toString();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C3953a m20130e(@NotNull b level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x010b A[LOOP:0: B:42:0x0109->B:43:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    @Override // mv.InterfaceC8387a0
    @NotNull
    public C8401h0 intercept(@NotNull InterfaceC8387a0.a chain) throws Exception {
        String string;
        boolean z10;
        char c10;
        Long l10;
        int size;
        int i10;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(chain, "chain");
        b bVar = this.level;
        C8397f0 request = chain.getRequest();
        if (bVar == b.NONE) {
            return chain.mo34176a(request);
        }
        boolean z11 = bVar == b.BODY;
        boolean z12 = z11 || bVar == b.HEADERS;
        AbstractC8399g0 body = request.getBody();
        InterfaceC8406k interfaceC8406kMo34177b = chain.mo34177b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(request.getMethod());
        sb2.append(' ');
        sb2.append(m20129d(request.getUrl()));
        if (interfaceC8406kMo34177b != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(' ');
            sb3.append(interfaceC8406kMo34177b.getProtocol());
            string = sb3.toString();
        } else {
            string = BuildConfig.FLAVOR;
        }
        sb2.append(string);
        String string2 = sb2.toString();
        if (!z12 && body != null) {
            string2 = string2 + " (" + body.mo34225a() + "-byte body)";
        }
        this.logger.mo19753a(string2);
        if (z12) {
            C8422y headers = request.getHeaders();
            if (body != null) {
                C8389b0 f31932c = body.getMediaType();
                if (f31932c != null && headers.m34572a("Content-Type") == null) {
                    this.logger.mo19753a("Content-Type: " + f31932c);
                }
                if (body.mo34225a() != -1 && headers.m34572a("Content-Length") == null) {
                    this.logger.mo19753a("Content-Length: " + body.mo34225a());
                }
                size = headers.size();
                for (i10 = 0; i10 < size; i10++) {
                    m20128c(headers, i10);
                }
                if (z11 != 0 || body == null) {
                    z10 = z11;
                    this.logger.mo19753a("--> END " + request.getMethod());
                } else {
                    if (m20126a(request.getHeaders())) {
                        this.logger.mo19753a("--> END " + request.getMethod() + " (encoded body omitted)");
                    } else if (body.m34408f()) {
                        this.logger.mo19753a("--> END " + request.getMethod() + " (duplex request body omitted)");
                    } else if (body.mo34227g()) {
                        this.logger.mo19753a("--> END " + request.getMethod() + " (one-shot body omitted)");
                    } else {
                        C4722e c4722e = new C4722e();
                        body.mo34228h(c4722e);
                        if (C7318x.m30622E("gzip", headers.m34572a("Content-Encoding"), true)) {
                            lValueOf = Long.valueOf(c4722e.getSize());
                            C4744p c4744p = new C4744p(c4722e);
                            try {
                                c4722e = new C4722e();
                                c4722e.mo22398h3(c4744p);
                                C7713c.m31849a(c4744p, null);
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    C7713c.m31849a(c4744p, th2);
                                    throw th3;
                                }
                            }
                        } else {
                            lValueOf = null;
                        }
                        Charset charsetM36935a = C9044b.m36935a(body.getMediaType());
                        this.logger.mo19753a(BuildConfig.FLAVOR);
                        z10 = z11;
                        if (!C9045c.m36938a(c4722e, 16L)) {
                            this.logger.mo19753a("--> END " + request.getMethod() + " (binary " + body.mo34225a() + "-byte body omitted)");
                        } else if (lValueOf != null) {
                            this.logger.mo19753a("--> END " + request.getMethod() + " (" + c4722e.getSize() + "-byte, " + lValueOf.longValue() + "-gzipped-byte body)");
                        } else {
                            this.logger.mo19753a(c4722e.mo22362C2(charsetM36935a));
                            this.logger.mo19753a("--> END " + request.getMethod() + " (" + body.mo34225a() + "-byte body)");
                        }
                    }
                    z10 = z11;
                }
            } else {
                z12 = z12;
            }
            size = headers.size();
            while (i10 < size) {
                m20128c(headers, i10);
            }
            if (z11 != 0) {
                z10 = z11;
                this.logger.mo19753a("--> END " + request.getMethod());
            } else {
                z10 = z11;
                this.logger.mo19753a("--> END " + request.getMethod());
            }
        } else {
            z12 = z12;
            request = request;
            z10 = z11;
        }
        long jNanoTime = System.nanoTime();
        try {
            C8401h0 c8401h0Mo34176a = chain.mo34176a(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            AbstractC8403i0 body2 = c8401h0Mo34176a.getBody();
            Intrinsics.checkNotNull(body2);
            long contentLength = body2.getContentLength();
            String str = contentLength != -1 ? contentLength + "-byte" : "unknown-length";
            c cVar = this.logger;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("<-- " + c8401h0Mo34176a.getCode());
            if (c8401h0Mo34176a.getMessage().length() > 0) {
                StringBuilder sb5 = new StringBuilder();
                c10 = ' ';
                sb5.append(' ');
                sb5.append(c8401h0Mo34176a.getMessage());
                sb4.append(sb5.toString());
            } else {
                c10 = ' ';
            }
            sb4.append(c10 + m20129d(c8401h0Mo34176a.getRequest().getUrl()) + " (" + millis + "ms");
            if (!z12) {
                sb4.append(", " + str + " body");
            }
            sb4.append(")");
            cVar.mo19753a(sb4.toString());
            if (z12) {
                C8422y headers2 = c8401h0Mo34176a.getHeaders();
                int size2 = headers2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    m20128c(headers2, i11);
                }
                if (z10 && C11124e.m43780b(c8401h0Mo34176a)) {
                    if (m20126a(c8401h0Mo34176a.getHeaders())) {
                        this.logger.mo19753a("<-- END HTTP (encoded body omitted)");
                        return c8401h0Mo34176a;
                    }
                    if (m20127b(c8401h0Mo34176a)) {
                        this.logger.mo19753a("<-- END HTTP (streaming)");
                        return c8401h0Mo34176a;
                    }
                    InterfaceC4726g source = body2.getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String();
                    source.request(Long.MAX_VALUE);
                    long millis2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                    C4722e c4722eMo22404l = source.getBufferField();
                    if (C7318x.m30622E("gzip", headers2.m34572a("Content-Encoding"), true)) {
                        Long lValueOf2 = Long.valueOf(c4722eMo22404l.getSize());
                        C4744p c4744p2 = new C4744p(c4722eMo22404l.clone());
                        try {
                            c4722eMo22404l = new C4722e();
                            c4722eMo22404l.mo22398h3(c4744p2);
                            C7713c.m31849a(c4744p2, null);
                            l10 = lValueOf2;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                C7713c.m31849a(c4744p2, th4);
                                throw th5;
                            }
                        }
                    } else {
                        l10 = null;
                    }
                    Charset charsetM36935a2 = C9044b.m36935a(body2.getMediaType());
                    if (!C9045c.m36938a(c4722eMo22404l, 16L)) {
                        this.logger.mo19753a(BuildConfig.FLAVOR);
                        this.logger.mo19753a("<-- END HTTP (" + millis2 + "ms, binary " + c4722eMo22404l.getSize() + "-byte body omitted)");
                        return c8401h0Mo34176a;
                    }
                    if (contentLength != 0) {
                        this.logger.mo19753a(BuildConfig.FLAVOR);
                        this.logger.mo19753a(c4722eMo22404l.clone().mo22362C2(charsetM36935a2));
                    }
                    c cVar2 = this.logger;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("<-- END HTTP (" + millis2 + "ms, " + c4722eMo22404l.getSize() + "-byte");
                    if (l10 != null) {
                        sb6.append(", " + l10.longValue() + "-gzipped-byte");
                    }
                    sb6.append(" body)");
                    cVar2.mo19753a(sb6.toString());
                    return c8401h0Mo34176a;
                }
                this.logger.mo19753a("<-- END HTTP");
            }
            return c8401h0Mo34176a;
        } catch (Exception e10) {
            long millis3 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            c cVar3 = this.logger;
            StringBuilder sb7 = new StringBuilder();
            sb7.append("<-- HTTP FAILED: " + e10 + '.');
            sb7.append(' ' + m20129d(request.getUrl()) + " (" + millis3 + "ms)");
            cVar3.mo19753a(sb7.toString());
            throw e10;
        }
    }
}
