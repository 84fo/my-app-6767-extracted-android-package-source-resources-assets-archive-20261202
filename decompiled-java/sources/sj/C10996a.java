package sj;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: sj.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Landroid/net/Uri;", BuildConfig.FLAVOR, "appDomain", BuildConfig.FLAVOR, "a", "(Landroid/net/Uri;Ljava/lang/String;)Z", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10996a {
    /* JADX INFO: renamed from: a */
    public static final boolean m43312a(@NotNull Uri uri, @NotNull String appDomain) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(appDomain, "appDomain");
        if (Intrinsics.m30301c(uri.getScheme(), "https")) {
            if (!Intrinsics.m30301c(uri.getHost(), appDomain)) {
                String host = uri.getHost();
                if (host != null) {
                    if (C7318x.m30621D(host, "." + appDomain, false, 2, null)) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
