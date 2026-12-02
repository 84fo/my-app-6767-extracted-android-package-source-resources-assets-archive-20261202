package de;

import android.content.Context;
import android.os.LocaleList;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: de.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3751o0 {

    /* JADX INFO: renamed from: a */
    public final Context f15866a;

    public C3751o0(Context context) {
        this.f15866a = context;
    }

    /* JADX INFO: renamed from: b */
    public static String m19352b(Locale locale) {
        return String.valueOf(locale.getLanguage()).concat(locale.getCountry().isEmpty() ? BuildConfig.FLAVOR : "_".concat(String.valueOf(locale.getCountry())));
    }

    /* JADX INFO: renamed from: a */
    public final List m19353a() {
        LocaleList locales = this.f15866a.getResources().getConfiguration().getLocales();
        ArrayList arrayList = new ArrayList(locales.size());
        for (int i10 = 0; i10 < locales.size(); i10++) {
            arrayList.add(m19352b(locales.get(i10)));
        }
        return arrayList;
    }
}
