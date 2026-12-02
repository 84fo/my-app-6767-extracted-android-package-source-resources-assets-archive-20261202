package p571xq;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7258g0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.Regex;

/* JADX INFO: renamed from: xq.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001c\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0015\u0010\u000b\u001a\u00020\t*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n\"\u0015\u0010\r\u001a\u00020\t*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\f\u0010\n\"\u0015\u0010\u000f\u001a\u00020\t*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n\"\u0015\u0010\u0012\u001a\u00020\u0001*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0015\u0010\u0016\u001a\u00020\u0013*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0017\u0010\u0018\u001a\u00020\u0013*\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "g", "(I)Ljava/lang/String;", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "a", "Landroid/util/DisplayMetrics;", "displayMetrics", BuildConfig.FLAVOR, "(D)D", "dpToPx", "c", "pxToDp", "d", "spToPx", "b", "(Ljava/lang/String;)Ljava/lang/String;", "formattedResourceName", BuildConfig.FLAVOR, "e", "(Ljava/lang/String;)Z", "isFallbackInquiryId", "f", "isRegularInquiryId", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12934j {

    /* JADX INFO: renamed from: a */
    public static final DisplayMetrics f47478a = Resources.getSystem().getDisplayMetrics();

    /* JADX INFO: renamed from: a */
    public static final double m49514a(double d10) {
        return d10 * ((double) f47478a.density);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m49515b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new Regex("[- ]").replace(lowerCase, "_");
    }

    /* JADX INFO: renamed from: c */
    public static final double m49516c(double d10) {
        return d10 / ((double) f47478a.density);
    }

    /* JADX INFO: renamed from: d */
    public static final double m49517d(double d10) {
        return d10 * ((double) f47478a.scaledDensity);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m49518e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return C7318x.m30635R(str, "iqfs", true);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m49519f(@Nullable String str) {
        if (str != null) {
            return C7318x.m30635R(str, "inq_", true);
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final String m49520g(int i10) {
        C7258g0 c7258g0 = C7258g0.f28165a;
        String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i10 & 16777215)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
