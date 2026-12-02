package ni;

import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import mv.C8397f0;
import mv.C8401h0;
import mv.InterfaceC8387a0;

/* JADX INFO: renamed from: ni.a */
/* JADX INFO: loaded from: classes2.dex */
public class C8726a implements InterfaceC8387a0 {
    @Override // mv.InterfaceC8387a0
    @NonNull
    public C8401h0 intercept(InterfaceC8387a0.a aVar) {
        C8397f0 request = aVar.getRequest();
        String url = request.getUrl().getUrl();
        if (!url.matches(".*/settings-compressed/application/[^/]+/(?:bucket/[^/]+/)?[^/]+\\.dcz")) {
            return aVar.mo34176a(request);
        }
        String[] strArrSplit = url.split("/");
        return aVar.mo34176a(request.m34379j().m34395m("X-Rbx-Zstd-Dict-SHA", strArrSplit[strArrSplit.length - 1].replace(".dcz", BuildConfig.FLAVOR)).m34384b());
    }
}
