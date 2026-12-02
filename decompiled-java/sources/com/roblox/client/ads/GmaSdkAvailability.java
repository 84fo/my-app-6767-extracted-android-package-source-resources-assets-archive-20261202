package com.roblox.client.ads;

import androidx.annotation.Keep;
import bi.C1336h;
import ch.C1644a;
import com.github.luben.zstd.BuildConfig;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0007¨\u0006\u0002"}, m29992d2 = {"isInstalled", BuildConfig.FLAVOR, "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GmaSdkAvailability {
    @Keep
    public static final boolean isInstalled() {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(Class.forName(C1336h.m7066a().mo7227X() ? "com.roblox.client.gmasdk.GmaSdkControllerImpl" : "com.roblox.client.gmasdk.LegacyGmaSdkController", false, C1644a.class.getClassLoader()));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        return C13946n.m52697h(objM52691b);
    }
}
