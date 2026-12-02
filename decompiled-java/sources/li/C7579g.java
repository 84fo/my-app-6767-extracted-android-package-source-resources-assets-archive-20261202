package li;

import android.content.res.Resources;
import android.os.LocaleList;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: li.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\r\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "eligibleCountries", BuildConfig.FLAVOR, "b", "(Ljava/util/Set;)Z", "a", "()Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7579g {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m31416a() {
        LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
        Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
        if (locales.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        String country = locales.get(0).getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        return country;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m31417b(@NotNull Set<String> eligibleCountries) {
        Intrinsics.checkNotNullParameter(eligibleCountries, "eligibleCountries");
        String strM31416a = m31416a();
        boolean zContains = eligibleCountries.contains(strM31416a);
        Log.i("PgsUtils", "Device country: " + strM31416a + ", eligible: " + zContains);
        return zContains;
    }
}
