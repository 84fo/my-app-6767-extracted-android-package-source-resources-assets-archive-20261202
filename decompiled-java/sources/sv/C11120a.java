package sv;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.C8389b0;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8411n;
import mv.InterfaceC8387a0;
import mv.InterfaceC8412o;
import org.jetbrains.annotations.NotNull;
import p115ew.C4744p;
import p115ew.C4751v;
import p317nv.C9059q;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: sv.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lsv/a;", "Lmv/a0;", "Lmv/o;", "cookieJar", "<init>", "(Lmv/o;)V", "Lmv/a0$a;", "chain", "Lmv/h0;", "intercept", "(Lmv/a0$a;)Lmv/h0;", BuildConfig.FLAVOR, "Lmv/n;", "cookies", BuildConfig.FLAVOR, "a", "(Ljava/util/List;)Ljava/lang/String;", "Lmv/o;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11120a implements InterfaceC8387a0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8412o cookieJar;

    public C11120a(@NotNull InterfaceC8412o cookieJar) {
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }

    /* JADX INFO: renamed from: a */
    public final String m43764a(List<C8411n> cookies) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Object obj : cookies) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C7220p.m30224t();
            }
            C8411n c8411n = (C8411n) obj;
            if (i10 > 0) {
                sb2.append("; ");
            }
            sb2.append(c8411n.getName());
            sb2.append('=');
            sb2.append(c8411n.getValue());
            i10 = i11;
        }
        return sb2.toString();
    }

    @Override // mv.InterfaceC8387a0
    @NotNull
    public C8401h0 intercept(@NotNull InterfaceC8387a0.a chain) {
        AbstractC8403i0 body;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C8397f0 request = chain.getRequest();
        C8397f0.a aVarM34379j = request.m34379j();
        AbstractC8399g0 body2 = request.getBody();
        if (body2 != null) {
            C8389b0 mediaType = body2.getMediaType();
            if (mediaType != null) {
                aVarM34379j.m34395m("Content-Type", mediaType.getMediaType());
            }
            long jMo34225a = body2.mo34225a();
            if (jMo34225a != -1) {
                aVarM34379j.m34395m("Content-Length", String.valueOf(jMo34225a));
                aVarM34379j.m34399q("Transfer-Encoding");
            } else {
                aVarM34379j.m34395m("Transfer-Encoding", "chunked");
                aVarM34379j.m34399q("Content-Length");
            }
        }
        boolean z10 = false;
        if (request.m34374e("Host") == null) {
            aVarM34379j.m34395m("Host", C9059q.m37039u(request.getUrl(), false, 1, null));
        }
        if (request.m34374e("Connection") == null) {
            aVarM34379j.m34395m("Connection", "Keep-Alive");
        }
        if (request.m34374e("Accept-Encoding") == null && request.m34374e("Range") == null) {
            aVarM34379j.m34395m("Accept-Encoding", "gzip");
            z10 = true;
        }
        List<C8411n> listMo19808b = this.cookieJar.mo19808b(request.getUrl());
        if (!listMo19808b.isEmpty()) {
            aVarM34379j.m34395m("Cookie", m43764a(listMo19808b));
        }
        if (request.m34374e("User-Agent") == null) {
            aVarM34379j.m34395m("User-Agent", "okhttp/5.3.2");
        }
        C8397f0 c8397f0M34384b = aVarM34379j.m34384b();
        C8401h0 c8401h0Mo34176a = chain.mo34176a(c8397f0M34384b);
        C11124e.m43784f(this.cookieJar, c8397f0M34384b.getUrl(), c8401h0Mo34176a.getHeaders());
        C8401h0.a aVarM34472q = c8401h0Mo34176a.m34451s().m34472q(c8397f0M34384b);
        if (z10 && C7318x.m30622E("gzip", C8401h0.m34436n(c8401h0Mo34176a, "Content-Encoding", null, 2, null), true) && C11124e.m43780b(c8401h0Mo34176a) && (body = c8401h0Mo34176a.getBody()) != null) {
            C4744p c4744p = new C4744p(body.getCom.appsflyer.sdk_base.referrer.Payload.SOURCE java.lang.String());
            aVarM34472q.m34465j(c8401h0Mo34176a.getHeaders().m34576e().m34587i("Content-Encoding").m34587i("Content-Length").m34584f());
            aVarM34472q.m34457b(new C11127h(C8401h0.m34436n(c8401h0Mo34176a, "Content-Type", null, 2, null), -1L, C4751v.m22556c(c4744p)));
        }
        return aVarM34472q.m34458c();
    }
}
