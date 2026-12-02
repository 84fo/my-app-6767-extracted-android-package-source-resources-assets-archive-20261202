package ni;

import androidx.annotation.NonNull;
import com.github.luben.zstd.ZstdInputStream;
import com.roblox.client.RobloxApplication;
import com.withpersona.sdk2.inquiry.network.core.HttpStatusCode;
import mv.AbstractC8403i0;
import mv.C8401h0;
import mv.InterfaceC8387a0;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p294mi.C8067b;

/* JADX INFO: renamed from: ni.b */
/* JADX INFO: loaded from: classes2.dex */
public class C8727b implements InterfaceC8387a0 {
    @Override // mv.InterfaceC8387a0
    @NonNull
    public C8401h0 intercept(InterfaceC8387a0.a aVar) {
        String strM34572a;
        byte[] bArrM32866a;
        C8401h0 c8401h0Mo34176a = aVar.mo34176a(aVar.getRequest());
        if (c8401h0Mo34176a.getBody() == null || (strM34572a = c8401h0Mo34176a.getHeaders().m34572a("Content-Encoding")) == null) {
            return c8401h0Mo34176a;
        }
        if (!strM34572a.equals("zstd") && !strM34572a.equals("dcz")) {
            return c8401h0Mo34176a;
        }
        if (strM34572a.equals("dcz")) {
            C8401h0.a aVarM34467l = c8401h0Mo34176a.m34451s().m34461f(HttpStatusCode.NOT_FOUND_404).m34467l("Dictionary not found");
            String strM34374e = c8401h0Mo34176a.getRequest().m34374e("X-Rbx-Zstd-Dict-SHA");
            if (strM34374e == null) {
                return aVarM34467l.m34458c();
            }
            bArrM32866a = C8067b.m32865b().m32866a(RobloxApplication.m15178f(), strM34374e);
            if (bArrM32866a == null) {
                return aVarM34467l.m34458c();
            }
        } else {
            bArrM32866a = null;
        }
        ZstdInputStream zstdInputStream = new ZstdInputStream(c8401h0Mo34176a.getBody().m34480a());
        InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(C4751v.m22563j(zstdInputStream));
        if (bArrM32866a != null) {
            zstdInputStream.setDict(bArrM32866a);
        }
        return c8401h0Mo34176a.m34451s().m34457b(AbstractC8403i0.m34479g(c8401h0Mo34176a.getBody().getMediaType(), -1L, interfaceC4726gM22556c)).m34458c();
    }
}
