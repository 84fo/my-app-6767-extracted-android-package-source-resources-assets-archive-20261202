package p413r9;

import android.util.Log;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.util.Locale;
import p329o9.C9153k;

/* JADX INFO: renamed from: r9.a */
/* JADX INFO: loaded from: classes.dex */
public class C10638a {

    /* JADX INFO: renamed from: a */
    public final String f39637a;

    /* JADX INFO: renamed from: b */
    public final String f39638b;

    /* JADX INFO: renamed from: c */
    public final C9153k f39639c;

    /* JADX INFO: renamed from: d */
    public final int f39640d;

    public C10638a(@NonNull String str, @NonNull String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = BuildConfig.FLAVOR;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.f39638b = string;
        this.f39637a = str;
        this.f39639c = new C9153k(str);
        int i10 = 2;
        while (i10 <= 7 && !Log.isLoggable(this.f39637a, i10)) {
            i10++;
        }
        this.f39640d = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m42019a(@NonNull String str, @NonNull Object... objArr) {
        if (m42022d(3)) {
            Log.d(this.f39637a, m42021c(str, objArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42020b(@NonNull String str, @NonNull Object... objArr) {
        Log.e(this.f39637a, m42021c(str, objArr));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public String m42021c(@NonNull String str, @NonNull Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f39638b.concat(str);
    }

    /* JADX INFO: renamed from: d */
    public boolean m42022d(int i10) {
        return this.f39640d <= i10;
    }
}
