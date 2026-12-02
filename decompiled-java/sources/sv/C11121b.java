package sv;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8387a0;
import mv.InterfaceC8409l0;
import org.jetbrains.annotations.NotNull;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p317nv.C9050h;
import p431rv.C10833h;
import p490uv.C11919a;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: sv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lsv/b;", "Lmv/a0;", "<init>", "()V", "Lmv/a0$a;", "chain", "Lmv/h0;", "intercept", "(Lmv/a0$a;)Lmv/h0;", BuildConfig.FLAVOR, "code", BuildConfig.FLAVOR, "a", "(I)Z", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11121b implements InterfaceC8387a0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11121b f41180a = new C11121b();

    /* JADX INFO: renamed from: sv.b$a */
    @Metadata(m29991d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m29992d2 = {"sv/b$a", "Lmv/l0;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC8409l0 {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C10833h f41181c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC8403i0 f41182d;

        public a(C10833h c10833h, AbstractC8403i0 abstractC8403i0) {
            this.f41181c = c10833h;
            this.f41182d = abstractC8403i0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m43765a(int code) {
        if (code == 100) {
            return true;
        }
        return 102 <= code && code < 200;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x020a  */
    /* JADX WARN: Code duplicated, block: B:96:0x020e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [mv.h0$a] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, mv.h0$a] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // mv.InterfaceC8387a0
    @NotNull
    public C8401h0 intercept(@NotNull InterfaceC8387a0.a chain) throws IllegalAccessException, IOException, InvocationTargetException {
        boolean z10;
        ?? r10;
        IOException iOException;
        ?? M42592s;
        C8401h0 c8401h0M34458c;
        C8401h0.a aVar;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C11126g c11126g = (C11126g) chain;
        C10833h exchange = c11126g.getExchange();
        Intrinsics.checkNotNull(exchange);
        C8397f0 c8397f0M43799j = c11126g.m43799j();
        AbstractC8399g0 body = c8397f0M43799j.getBody();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z11 = false;
        ?? r11 = (!C11125f.m43788c(c8397f0M43799j.getMethod()) || body == null) ? 0 : 1;
        boolean zM30622E = C7318x.m30622E("upgrade", c8397f0M43799j.m34374e("Connection"), true);
        try {
            exchange.m42597x(c8397f0M43799j);
            try {
                if (r11 != 0) {
                    if (C7318x.m30622E("100-continue", c8397f0M43799j.m34374e("Expect"), true)) {
                        exchange.m42581h();
                        C8401h0.a aVarM42592s = exchange.m42592s(true);
                        try {
                            exchange.m42594u();
                            z10 = false;
                            aVar = aVarM42592s;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            r10 = aVarM42592s;
                            if (e instanceof C11919a) {
                                throw e;
                            }
                            if (!exchange.getHasFailure()) {
                                throw e;
                            }
                            ?? r17 = r10;
                            iOException = e;
                            M42592s = r17;
                        }
                    } else {
                        z10 = true;
                        aVar = null;
                    }
                    if (aVar != null) {
                        exchange.m42590q();
                        r11 = aVar;
                        if (!exchange.m42583j().m42665r()) {
                            exchange.m42589p();
                            r11 = aVar;
                        }
                    } else if (body.m34408f()) {
                        exchange.m42581h();
                        body.mo34228h(C4751v.m22555b(exchange.m42578e(c8397f0M43799j, true)));
                        r11 = aVar;
                    } else {
                        InterfaceC4724f interfaceC4724fM22555b = C4751v.m22555b(exchange.m42578e(c8397f0M43799j, false));
                        body.mo34228h(interfaceC4724fM22555b);
                        interfaceC4724fM22555b.close();
                        r11 = aVar;
                    }
                } else {
                    exchange.m42590q();
                    z10 = true;
                    r11 = 0;
                }
                if (body == null || !body.m34408f()) {
                    exchange.m42580g();
                }
                M42592s = r11;
                iOException = null;
            } catch (IOException e11) {
                e = e11;
                r10 = r11;
            }
        } catch (IOException e12) {
            e = e12;
            z10 = true;
            r10 = 0;
        }
        if (M42592s == 0) {
            try {
                M42592s = exchange.m42592s(false);
                Intrinsics.checkNotNull(M42592s);
                if (z10) {
                    exchange.m42594u();
                    z10 = false;
                }
            } catch (IOException e13) {
                e = e13;
                if (iOException != null) {
                    throw e;
                }
                C13927a.m52660a(iOException, e);
                throw iOException;
            }
        }
        C8401h0 c8401h0M34458c2 = M42592s.m34472q(c8397f0M43799j).m34463h(exchange.m42583j().getHandshake()).m34473r(jCurrentTimeMillis).m34471p(System.currentTimeMillis()).m34458c();
        int code = c8401h0M34458c2.getCode();
        while (m43765a(code)) {
            try {
                C8401h0.a aVarM42592s2 = exchange.m42592s(z11);
                Intrinsics.checkNotNull(aVarM42592s2);
                if (z10) {
                    exchange.m42594u();
                }
                c8401h0M34458c2 = aVarM42592s2.m34472q(c8397f0M43799j).m34463h(exchange.m42583j().getHandshake()).m34473r(jCurrentTimeMillis).m34471p(System.currentTimeMillis()).m34458c();
                code = c8401h0M34458c2.getCode();
                z11 = false;
            } catch (IOException e14) {
                e = e14;
                if (iOException != null) {
                    throw e;
                }
                C13927a.m52660a(iOException, e);
                throw iOException;
            }
        }
        exchange.m42593t(c8401h0M34458c2);
        boolean z12 = code == 101;
        if (z12 && exchange.m42583j().m42665r()) {
            throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
        }
        boolean z13 = z12 && C7318x.m30622E("upgrade", C8401h0.m34436n(c8401h0M34458c2, "Connection", null, 2, null), true);
        if (zM30622E && z13) {
            c8401h0M34458c = c8401h0M34458c2.m34451s().m34457b(new C9050h(c8401h0M34458c2.getBody().getMediaType(), c8401h0M34458c2.getBody().getContentLength())).m34474s(exchange.m42596w()).m34458c();
        } else {
            AbstractC8403i0 abstractC8403i0M42591r = exchange.m42591r(c8401h0M34458c2);
            c8401h0M34458c = c8401h0M34458c2.m34451s().m34457b(abstractC8403i0M42591r).m34475t(new a(exchange, abstractC8403i0M42591r)).m34458c();
        }
        if (C7318x.m30622E("close", c8401h0M34458c.getRequest().m34374e("Connection"), true) || C7318x.m30622E("close", C8401h0.m34436n(c8401h0M34458c, "Connection", null, 2, null), true)) {
            exchange.m42589p();
        }
        if ((code != 204 && code != 205) || c8401h0M34458c.getBody().getContentLength() <= 0) {
            return c8401h0M34458c;
        }
        throw new ProtocolException("HTTP " + code + " had non-zero Content-Length: " + c8401h0M34458c.getBody().getContentLength());
    }
}
