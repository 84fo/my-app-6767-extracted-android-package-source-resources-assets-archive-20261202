package p340ok;

import com.github.luben.zstd.BuildConfig;
import java.util.Locale;

/* JADX INFO: renamed from: ok.b0 */
/* JADX INFO: loaded from: classes2.dex */
public class C9703b0 {
    /* JADX INFO: renamed from: a */
    public static String m38897a(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m38898b(Object obj) {
        return obj == null ? BuildConfig.FLAVOR : String.valueOf(obj);
    }
}
