package p272lg;

import com.github.luben.zstd.BuildConfig;
import java.util.Objects;

/* JADX INFO: renamed from: lg.e */
/* JADX INFO: loaded from: classes2.dex */
public class C7547e {

    /* JADX INFO: renamed from: d */
    public static final C7547e f28798d = new C7547e(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false);

    /* JADX INFO: renamed from: e */
    public static final C7547e f28799e = new C7547e("\n", "  ", true);

    /* JADX INFO: renamed from: a */
    public final String f28800a;

    /* JADX INFO: renamed from: b */
    public final String f28801b;

    /* JADX INFO: renamed from: c */
    public final boolean f28802c;

    public C7547e(String str, String str2, boolean z10) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f28800a = str;
        this.f28801b = str2;
        this.f28802c = z10;
    }

    /* JADX INFO: renamed from: a */
    public String m31282a() {
        return this.f28801b;
    }

    /* JADX INFO: renamed from: b */
    public String m31283b() {
        return this.f28800a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m31284c() {
        return this.f28802c;
    }
}
