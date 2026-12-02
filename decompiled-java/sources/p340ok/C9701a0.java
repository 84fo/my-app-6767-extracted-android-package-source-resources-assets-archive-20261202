package p340ok;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ok.a0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Landroid/content/Context;", BuildConfig.FLAVOR, "d", "(Landroid/content/Context;)Z", "c", BuildConfig.FLAVOR, "deeplinkUriFormat", "webUriFormat", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "uri", "a", "(Landroid/content/Context;Ljava/lang/String;)Z", "utils_googleRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9701a0 {
    /* JADX INFO: renamed from: a */
    public static final boolean m38893a(Context context, String str) {
        Object objM52691b;
        boolean z10;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(1208483840);
            if ("com.android.vending".length() > 0) {
                intent.setPackage("com.android.vending");
            }
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            if (listQueryIntentActivities.isEmpty()) {
                z10 = false;
            } else {
                context.startActivity(intent);
                z10 = true;
            }
            objM52691b = C13946n.m52691b(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            C9721q.m38946f("PackageUtils", "Error while trying to launch activity using URI " + str, thM52694e);
            objM52691b = Boolean.FALSE;
        }
        return ((Boolean) objM52691b).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m38894b(Context context, String str, String str2) {
        Locale locale = Locale.ROOT;
        String str3 = String.format(locale, str, Arrays.copyOf(new Object[]{context.getPackageName()}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String str4 = String.format(locale, str2, Arrays.copyOf(new Object[]{context.getPackageName()}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        return m38893a(context, str3) || m38893a(context, str4);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m38895c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return m38894b(context, "market://details?id=%s", "https://play.google.com/store/apps/details?id=%s");
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m38896d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return m38894b(context, "market://details?id=%s", "https://play.google.com/store/apps/details?id=%s");
    }
}
