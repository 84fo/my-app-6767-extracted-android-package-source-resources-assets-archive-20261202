package p340ok;

import android.content.Context;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p242k9.C7044e;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ok.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lok/l;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)Z", BuildConfig.FLAVOR, "minVersionCode", "a", "(Landroid/content/Context;I)Z", "utils_googleRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9716l {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9716l f36521a = new C9716l();

    /* JADX INFO: renamed from: a */
    public static final boolean m38933a(@NotNull Context context, int minVersionCode) {
        Object objM52691b;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            int iMo29541h = C7044e.m29535o().mo29541h(context, minVersionCode);
            boolean z10 = iMo29541h == 0;
            C9721q.m38942b("GooglePlayServices", "Google Play Services status for minVersionCode=" + minVersionCode + ": " + iMo29541h + ", available=" + z10);
            objM52691b = C13946n.m52691b(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            Log.w("GooglePlayServices", "Failed to query Google Play Services version", thM52694e);
            objM52691b = Boolean.FALSE;
        }
        return ((Boolean) objM52691b).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m38934b(@Nullable Context context) {
        Object objM52691b;
        if (context == null) {
            return false;
        }
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            int iMo29540g = C7044e.m29535o().mo29540g(context);
            boolean z10 = iMo29540g == 0;
            C9721q.m38942b("GooglePlayServices", "Google Play Services availability status: " + iMo29540g + ", available=" + z10);
            objM52691b = C13946n.m52691b(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            Log.w("GooglePlayServices", "Failed to query Google Play Services availability", thM52694e);
        }
        Boolean bool = Boolean.FALSE;
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = bool;
        }
        return ((Boolean) objM52691b).booleanValue();
    }
}
