package ch;

import android.content.Context;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.client.ads.GmaSdkBackgroundInstallWorker;
import java.util.concurrent.TimeUnit;
import p583y5.AbstractC13121p0;
import p583y5.C13140z;
import p583y5.EnumC13108j;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: ch.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m29992d2 = {BuildConfig.FLAVOR, "b", "()V", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1647d {
    /* JADX INFO: renamed from: b */
    public static final void m9007b() {
        AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
        Context contextM15178f = RobloxApplication.m15178f();
        Intrinsics.checkNotNullExpressionValue(contextM15178f, "getAppContext(...)");
        companion.m50143a(contextM15178f).m50142g("gmasdk-background-install", EnumC13108j.REPLACE, new C13140z.a(GmaSdkBackgroundInstallWorker.class).m50161n(C7285d.m30409d(C1336h.m7066a().mo7256b0(), 0L), TimeUnit.MILLISECONDS).m50151b());
    }
}
