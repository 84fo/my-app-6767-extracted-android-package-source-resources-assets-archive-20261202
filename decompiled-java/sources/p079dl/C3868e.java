package p079dl;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.CookieManager;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p340ok.C9721q;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: dl.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00034\u0019)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0006J#\u0010\u0014\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\t*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\u00020\t*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\u000eJ\u000f\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\"H\u0007¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010\u0006J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\"H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u0010\u0003J'\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001072\b\u00106\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020+H\u0002¢\u0006\u0004\b:\u0010-J\u0017\u0010<\u001a\u00020+2\u0006\u0010;\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0004H\u0002¢\u0006\u0004\b>\u0010\u0006R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010BR\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010DR\u0018\u0010G\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010IR\u0016\u0010L\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010KR\u0016\u0010N\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010MR$\u0010Q\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010D\u001a\u0004\bP\u0010\u0006R\u0018\u0010R\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010D¨\u0006S"}, m29992d2 = {"Ldl/e;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "j", "()Ljava/lang/String;", "Landroid/content/Context;", "ctx", BuildConfig.FLAVOR, "x", "(Landroid/content/Context;)V", "url", "z", "(Ljava/lang/String;)V", "m", "d", "cookie", "Ldl/e$c;", Payload.SOURCE, "y", "(Ljava/lang/String;Ldl/e$c;)V", "u", "(Ldl/e$c;)V", "Landroid/content/SharedPreferences$Editor;", "b", "(Landroid/content/SharedPreferences$Editor;)V", "r", "(Landroid/content/SharedPreferences$Editor;Ldl/e$c;)V", "Ldl/e$b;", "q", "()Ldl/e$b;", "domain", "A", BuildConfig.FLAVOR, "i", "()J", "h", "g", "f", "timestampMillis", "a", "(J)Ljava/lang/String;", BuildConfig.FLAVOR, "o", "()Z", "Ldl/e$a;", "e", "()Ldl/e$a;", "Landroid/webkit/CookieManager;", "k", "()Landroid/webkit/CookieManager;", "c", "w", "pair", "Lkotlin/Pair;", "p", "(Ljava/lang/String;)Lkotlin/Pair;", "l", "key", "n", "(Ljava/lang/String;)Z", "s", BuildConfig.FLAVOR, "Ljava/util/List;", "METADATA_SUFFIXES", "Landroid/content/Context;", "appContext", "Ljava/lang/String;", "migrationSourceUrl", "Landroid/webkit/CookieManager;", "webkitCookieManager", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "nativeStorage", "Ldl/e$a;", "migrationResult", "Z", "migrationTriggered", "value", "getWebViewCookieStateAtMigration", "webViewCookieStateAtMigration", "cachedCookieHeader", "robloxplatform_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3868e {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static volatile Context appContext;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static CookieManager webkitCookieManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public static SharedPreferences nativeStorage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static volatile boolean migrationTriggered;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public static volatile String cachedCookieHeader;

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C3868e f16238a = new C3868e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> METADATA_SUFFIXES = C7220p.m30218n("__write_time", "__write_source", "__delete_time", "__delete_source");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static volatile String migrationSourceUrl = "https://www.roblox.com";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static a migrationResult = a.OLD;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static volatile String webViewCookieStateAtMigration = "unknown";

    /* JADX INFO: renamed from: dl.e$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m29992d2 = {"Ldl/e$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "robloxplatform_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        OLD,
        NEW_FLOW_LOADED,
        NEW_FLOW_MIGRATED;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC6361a f16252e = C6362b.m27375a(m19783a());
    }

    /* JADX INFO: renamed from: dl.e$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m29992d2 = {"Ldl/e$b;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "robloxplatform_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum b {
        NO_WEBVIEW_COOKIE,
        UNCHANGED,
        FILLED_EMPTY,
        REPLACED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC6361a f16258f = C6362b.m27375a(m19784a());
    }

    /* JADX INFO: renamed from: dl.e$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m29992d2 = {"Ldl/e$c;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "robloxplatform_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum c {
        MIGRATION,
        OKHTTP_RESPONSE,
        WEBVIEW_PULL,
        ENGINE_PUSH,
        LOGOUT_CLEAR,
        UNKNOWN;


        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ InterfaceC6361a f16266h = C6362b.m27375a(m19785a());
    }

    /* JADX INFO: renamed from: A */
    public static final void m19756A(@NotNull String domain) {
        Object obj;
        Intrinsics.checkNotNullParameter(domain, "domain");
        C9721q.m38948h("NativeCookieStorage", "Populating WebView cookies from native storage");
        List listSplit$default = StringsKt.split$default(m19758d(), new String[]{"; "}, false, 0, 6, null);
        CookieManager cookieManagerM19776k = f16238a.m19776k();
        String str = "https://" + domain;
        Iterator it = listSplit$default.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (!StringsKt.m30512p0(str2)) {
                cookieManagerM19776k.setCookie(str, (StringsKt.m30482a0(str2, ".ROBLOSECURITY", false, 2, null) || StringsKt.m30482a0(str2, ".RBXIDCHECK", false, 2, null)) ? str2 + "; Domain=." + domain + "; Path=/; HttpOnly; Secure" : str2 + "; Domain=." + domain + "; Path=/");
            }
        }
        for (Object obj2 : listSplit$default) {
            if (C7318x.m30637T((String) obj2, ".ROBLOSECURITY=", false, 2, null)) {
                obj = obj2;
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 == null) {
            cookieManagerM19776k.setCookie(str, ".ROBLOSECURITY=; Domain=." + domain + "; Path=/; HttpOnly; Secure; Expires=Thu, 01 Jan 1970 00:00:00 GMT");
        }
        C3871h.m19797j().m19800l(str3);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m19757a(long timestampMillis) {
        if (timestampMillis <= 0) {
            return PayloadNotificationChannel.SOUND_NONE;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - timestampMillis) / ((long) 1000);
        if (jCurrentTimeMillis < 0) {
            return "clock_skew";
        }
        if (jCurrentTimeMillis < 60) {
            return "lt_1m";
        }
        if (jCurrentTimeMillis < 3600) {
            return "lt_1h";
        }
        if (jCurrentTimeMillis < 86400) {
            return "lt_1d";
        }
        return jCurrentTimeMillis < 604800 ? "lt_7d" : "ge_7d";
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final String m19758d() {
        C3868e c3868e = f16238a;
        c3868e.m19775c();
        String str = cachedCookieHeader;
        return str != null ? str : c3868e.m19781s();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final a m19759e() {
        return migrationResult;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final String m19760f() {
        String string;
        SharedPreferences sharedPreferences = nativeStorage;
        return (sharedPreferences == null || (string = sharedPreferences.getString(".ROBLOSECURITY__delete_source", "UNKNOWN")) == null) ? "UNKNOWN" : string;
    }

    /* JADX INFO: renamed from: g */
    public static final long m19761g() {
        SharedPreferences sharedPreferences = nativeStorage;
        if (sharedPreferences == null) {
            return 0L;
        }
        return sharedPreferences.getLong(".ROBLOSECURITY__delete_time", 0L);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final String m19762h() {
        String string;
        SharedPreferences sharedPreferences = nativeStorage;
        return (sharedPreferences == null || (string = sharedPreferences.getString(".ROBLOSECURITY__write_source", "UNKNOWN")) == null) ? "UNKNOWN" : string;
    }

    /* JADX INFO: renamed from: i */
    public static final long m19763i() {
        SharedPreferences sharedPreferences = nativeStorage;
        if (sharedPreferences == null) {
            return 0L;
        }
        return sharedPreferences.getLong(".ROBLOSECURITY__write_time", 0L);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final String m19764j() {
        return webViewCookieStateAtMigration;
    }

    /* JADX INFO: renamed from: m */
    public static final void m19765m() {
        Context context = appContext;
        SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("WebViewCookieHandlerNativeStorage", 0) : null;
        nativeStorage = sharedPreferences;
        boolean z10 = sharedPreferences != null;
        C9721q.m38948h("NativeCookieStorage", "NativeCookieStorage enabled: storageReady=" + z10 + ", migrationSourceUrl=" + migrationSourceUrl);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m19766o() {
        return webkitCookieManager != null;
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public static final b m19767q() {
        C9721q.m38948h("NativeCookieStorage", "Synchronizing cookie from WebView due to security change");
        String cookie = f16238a.m19776k().getCookie(migrationSourceUrl);
        if (cookie == null) {
            C9721q.m38951k("NativeCookieStorage", "pullSecurityCookieFromWebView: WebView returned null cookies, nothing to pull");
            return b.NO_WEBVIEW_COOKIE;
        }
        for (String str : StringsKt.split$default(cookie, new String[]{"; "}, false, 0, 6, null)) {
            if (C7318x.m30637T(str, ".ROBLOSECURITY=", false, 2, null)) {
                f16238a.m19775c();
                SharedPreferences sharedPreferences = nativeStorage;
                String string = sharedPreferences != null ? sharedPreferences.getString(".ROBLOSECURITY", null) : null;
                String strSubstring = str.substring(15);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (strSubstring.length() == 0) {
                    return b.NO_WEBVIEW_COOKIE;
                }
                m19772y(str, c.WEBVIEW_PULL);
                if (string == null || string.length() == 0) {
                    return b.FILLED_EMPTY;
                }
                return Intrinsics.m30301c(string, strSubstring) ? b.UNCHANGED : b.REPLACED;
            }
        }
        C9721q.m38951k("NativeCookieStorage", "pullSecurityCookieFromWebView: no .ROBLOSECURITY in WebView cookies, native store left unchanged");
        return b.NO_WEBVIEW_COOKIE;
    }

    /* JADX INFO: renamed from: t */
    public static final void m19768t() {
        m19770v(null, 1, null);
    }

    /* JADX INFO: renamed from: u */
    public static final void m19769u(@NotNull c source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C3868e c3868e = f16238a;
        c3868e.m19775c();
        SharedPreferences sharedPreferences = nativeStorage;
        if (sharedPreferences == null) {
            return;
        }
        C9721q.m38948h("NativeCookieStorage", "removeSecurityCookie: removing .ROBLOSECURITY from native storage (source=" + source.name() + ")");
        synchronized (c3868e) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(".ROBLOSECURITY");
            c3868e.m19774b(editorEdit);
            c3868e.m19780r(editorEdit, source);
            editorEdit.commit();
            cachedCookieHeader = null;
            Unit unit = Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m19770v(c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = c.LOGOUT_CLEAR;
        }
        m19769u(cVar);
    }

    /* JADX INFO: renamed from: x */
    public static final void m19771x(@Nullable Context ctx) {
        if (ctx != null) {
            appContext = ctx.getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m19772y(@Nullable String cookie, @NotNull c source) {
        SharedPreferences sharedPreferences;
        String strSubstring;
        Intrinsics.checkNotNullParameter(source, "source");
        C3868e c3868e = f16238a;
        c3868e.m19775c();
        if (cookie == null || cookie.length() == 0 || (sharedPreferences = nativeStorage) == null) {
            return;
        }
        int iM0 = StringsKt.m30506m0(cookie, ';', 0, false, 6, null);
        if (iM0 >= 0) {
            strSubstring = cookie.substring(0, iM0);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = cookie;
        }
        Pair<String, String> pairM19779p = c3868e.m19779p(strSubstring);
        if (pairM19779p == null) {
            return;
        }
        String strM29998a = pairM19779p.m29998a();
        String strM29999b = pairM19779p.m29999b();
        boolean zM30301c = Intrinsics.m30301c(strM29998a, ".ROBLOSECURITY");
        synchronized (c3868e) {
            String string = sharedPreferences.getString(strM29998a, null);
            if (strM29999b.length() == 0) {
                if (string == null) {
                    return;
                }
            } else if (zM30301c && Intrinsics.m30301c(strM29999b, string)) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (strM29999b.length() == 0) {
                editorEdit.remove(strM29998a);
                if (zM30301c) {
                    c3868e.m19774b(editorEdit);
                    c3868e.m19780r(editorEdit, source);
                    C9721q.m38948h("NativeCookieStorage", "setCookie: DELETING .ROBLOSECURITY (empty value, source=" + source.name() + ")");
                }
            } else {
                editorEdit.putString(strM29998a, strM29999b);
                if (zM30301c) {
                    editorEdit.putLong(".ROBLOSECURITY__write_time", System.currentTimeMillis());
                    editorEdit.putString(".ROBLOSECURITY__write_source", source.name());
                    C9721q.m38948h("NativeCookieStorage", "setCookie: wrote .ROBLOSECURITY (len=" + strM29999b.length() + ", source=" + source.name() + ")");
                }
            }
            if (zM30301c) {
                editorEdit.commit();
            } else {
                editorEdit.apply();
            }
            cachedCookieHeader = null;
            Unit unit = Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m19773z(@Nullable String url) {
        if (url != null) {
            migrationSourceUrl = url;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19774b(SharedPreferences.Editor editor) {
        editor.remove(".ROBLOSECURITY__write_time");
        editor.remove(".ROBLOSECURITY__write_source");
    }

    /* JADX INFO: renamed from: c */
    public final void m19775c() {
        if (migrationTriggered) {
            return;
        }
        if (nativeStorage == null) {
            C9721q.m38951k("NativeCookieStorage", "ensureMigratedIfNeeded: nativeStorage is null (context not injected); cookie store is inert");
            return;
        }
        synchronized (this) {
            if (migrationTriggered) {
                return;
            }
            migrationTriggered = true;
            f16238a.m19782w();
            Unit unit = Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: k */
    public final CookieManager m19776k() {
        CookieManager cookieManager = webkitCookieManager;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        webkitCookieManager = cookieManager2;
        Intrinsics.checkNotNullExpressionValue(cookieManager2, "also(...)");
        return cookieManager2;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m19777l() {
        SharedPreferences sharedPreferences = nativeStorage;
        if (sharedPreferences == null) {
            return false;
        }
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        if (all.isEmpty()) {
            return false;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue() instanceof String) {
                C3868e c3868e = f16238a;
                Intrinsics.checkNotNull(key);
                if (!c3868e.m19778n(key)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m19778n(String key) {
        List<String> list = METADATA_SUFFIXES;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (C7318x.m30621D(key, (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final Pair<String, String> m19779p(String pair) {
        String string;
        int iM0;
        if (pair == null || (iM0 = StringsKt.m30506m0((string = StringsKt.m30509n1(pair).toString()), '=', 0, false, 6, null)) <= 0) {
            return null;
        }
        String strSubstring = string.substring(0, iM0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = string.substring(iM0 + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return C13951s.m52708a(strSubstring, strSubstring2);
    }

    /* JADX INFO: renamed from: r */
    public final void m19780r(SharedPreferences.Editor editor, c cVar) {
        editor.putLong(".ROBLOSECURITY__delete_time", System.currentTimeMillis());
        editor.putString(".ROBLOSECURITY__delete_source", cVar.name());
    }

    /* JADX INFO: renamed from: s */
    public final synchronized String m19781s() {
        String str = cachedCookieHeader;
        if (str != null) {
            return str;
        }
        SharedPreferences sharedPreferences = nativeStorage;
        if (sharedPreferences == null) {
            return BuildConfig.FLAVOR;
        }
        StringBuilder sb2 = new StringBuilder();
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!Intrinsics.m30301c(key, "__migrated_from_webview_v5__")) {
                Intrinsics.checkNotNull(key);
                if (!m19778n(key)) {
                    String str2 = value instanceof String ? (String) value : null;
                    if (str2 != null) {
                        if (sb2.length() > 0) {
                            sb2.append("; ");
                        }
                        sb2.append(key);
                        sb2.append('=');
                        sb2.append(str2);
                    }
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        cachedCookieHeader = string;
        return string;
    }

    /* JADX INFO: renamed from: w */
    public final void m19782w() {
        String str;
        SharedPreferences sharedPreferences = nativeStorage;
        if (sharedPreferences == null) {
            return;
        }
        boolean z10 = false;
        if (sharedPreferences.getBoolean("__migrated_from_webview_v5__", false)) {
            webViewCookieStateAtMigration = "already_loaded";
            boolean zM19777l = m19777l();
            C9721q.m38948h("NativeCookieStorage", "Cookies already migrated, loading from native storage. hasData=" + zM19777l);
            migrationResult = zM19777l ? a.NEW_FLOW_LOADED : a.OLD;
            return;
        }
        String str2 = migrationSourceUrl;
        C9721q.m38948h("NativeCookieStorage", "Migrating cookies from WebView storage to SharedPreferences using " + str2);
        boolean zContains = sharedPreferences.contains(".ROBLOSECURITY");
        String cookie = m19776k().getCookie(str2);
        if (cookie != null && StringsKt.m30482a0(cookie, ".ROBLOSECURITY", false, 2, null)) {
            str = "has_roblosecurity";
        } else if (cookie == null) {
            str = zContains ? "null_kept_native" : "null";
        } else if (cookie.length() == 0) {
            str = zContains ? "empty_kept_native" : "empty";
        } else {
            str = zContains ? "no_roblosecurity_kept_native" : "no_roblosecurity";
        }
        webViewCookieStateAtMigration = str;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (cookie != null && cookie.length() != 0) {
            Iterator it = StringsKt.split$default(cookie, new String[]{";"}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                Pair<String, String> pairM19779p = f16238a.m19779p((String) it.next());
                if (pairM19779p != null) {
                    editorEdit.putString(pairM19779p.m30000c(), pairM19779p.m30001d());
                    if (Intrinsics.m30301c(pairM19779p.m30000c(), ".ROBLOSECURITY")) {
                        editorEdit.putLong(".ROBLOSECURITY__write_time", System.currentTimeMillis());
                        editorEdit.putString(".ROBLOSECURITY__write_source", "MIGRATION");
                    }
                    z10 = true;
                }
            }
        }
        editorEdit.putBoolean("__migrated_from_webview_v5__", true);
        editorEdit.apply();
        cachedCookieHeader = null;
        migrationResult = z10 ? a.NEW_FLOW_MIGRATED : a.OLD;
    }
}
