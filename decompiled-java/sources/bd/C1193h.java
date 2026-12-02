package bd;

import android.os.Build;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.util.Locale;

/* JADX INFO: renamed from: bd.h */
/* JADX INFO: loaded from: classes2.dex */
public class C1193h {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m6548a() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6549b() {
        return m6548a().equals("meizu");
    }
}
