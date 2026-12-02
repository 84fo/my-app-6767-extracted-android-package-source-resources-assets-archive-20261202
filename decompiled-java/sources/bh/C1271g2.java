package bh;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.webview.DomainAllowListChecker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p598ym.C13298g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: bh.g2 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m29992d2 = {"Lbh/g2;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "hasGesture", "a", "(Ljava/lang/String;Z)Ljava/lang/String;", "b", "(Ljava/lang/String;Z)Z", "isForMainFrame", "c", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1271g2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1271g2 f5168a = new C1271g2();

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final String m6856a(@NotNull String url, boolean hasGesture) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (m6857b(url, hasGesture)) {
            return C13298g.m50776G().m50798k(url, "android_webview");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m6857b(@NotNull String url, boolean hasGesture) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!hasGesture) {
            return false;
        }
        String scheme = Uri.parse(url).getScheme();
        return (C7318x.m30622E(scheme, "https", true) || C7318x.m30622E(scheme, "http", true)) && DomainAllowListChecker.f12797a.isKnownTrustedDomain(url, url);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m6858c(@NotNull String url, boolean isForMainFrame) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!isForMainFrame) {
            return false;
        }
        String scheme = Uri.parse(url).getScheme();
        return (C7318x.m30622E(scheme, "https", true) || C7318x.m30622E(scheme, "http", true)) && DomainAllowListChecker.f12797a.isKnownTrustedDomain(url, url);
    }
}
