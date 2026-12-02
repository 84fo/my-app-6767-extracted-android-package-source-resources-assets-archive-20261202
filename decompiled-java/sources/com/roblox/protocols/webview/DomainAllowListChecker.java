package com.roblox.protocols.webview;

import androidx.annotation.Keep;
import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\b\u0010\tJ(\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m29992d2 = {"Lcom/roblox/protocols/webview/DomainAllowListChecker;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "targetUrl", "contextUrl", BuildConfig.FLAVOR, "isKnownTrustedDomain", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/roblox/protocols/webview/DomainAllowListChecker$Callback;", "callback", BuildConfig.FLAVOR, "checkDomainAllowList", "(Ljava/lang/String;Ljava/lang/String;Lcom/roblox/protocols/webview/DomainAllowListChecker$Callback;)V", "enableDomainAllowListChecker", "()Z", "Callback", "a", "robloxengine_commonDefaultProtectionRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class DomainAllowListChecker {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final DomainAllowListChecker f12797a = new DomainAllowListChecker();

    @Keep
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lcom/roblox/protocols/webview/DomainAllowListChecker$Callback;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "onResult", "(I)V", "Lcom/roblox/protocols/webview/DomainAllowListChecker$a;", "(Lcom/roblox/protocols/webview/DomainAllowListChecker$a;)V", "robloxengine_commonDefaultProtectionRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface Callback {
        default void onResult(int result) {
            InterfaceC6361a<EnumC3155a> interfaceC6361aM16420b = EnumC3155a.m16420b();
            onResult((result < 0 || result >= interfaceC6361aM16420b.size()) ? EnumC3155a.Unknown : interfaceC6361aM16420b.get(result));
        }

        void onResult(@NotNull EnumC3155a result);
    }

    /* JADX INFO: renamed from: com.roblox.protocols.webview.DomainAllowListChecker$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m29992d2 = {"Lcom/roblox/protocols/webview/DomainAllowListChecker$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "robloxengine_commonDefaultProtectionRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum EnumC3155a {
        Unknown,
        FirstParty,
        SecondParty,
        ThirdParty;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC6361a f12803f = C6362b.m27375a(m16419a());

        @NotNull
        /* JADX INFO: renamed from: b */
        public static InterfaceC6361a<EnumC3155a> m16420b() {
            return f12803f;
        }
    }

    public final native void checkDomainAllowList(@NotNull String targetUrl, @NotNull String contextUrl, @NotNull Callback callback);

    public final native boolean enableDomainAllowListChecker();

    public final native boolean isKnownTrustedDomain(@NotNull String targetUrl, @NotNull String contextUrl);
}
