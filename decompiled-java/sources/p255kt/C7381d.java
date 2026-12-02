package p255kt;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7317w;

/* JADX INFO: renamed from: kt.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0015\u0010\f\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "b", "(Ljava/lang/String;)I", "intOrZero", BuildConfig.FLAVOR, "c", "(Ljava/lang/String;)J", "longOrZero", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)D", "doubleOrZero", "utils_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7381d {
    /* JADX INFO: renamed from: a */
    public static final double m30865a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Double dM30617r = C7317w.m30617r(str);
        if (dM30617r != null) {
            return dM30617r.doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: b */
    public static final int m30866b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (int) m30865a(str);
    }

    /* JADX INFO: renamed from: c */
    public static final long m30867c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (long) m30865a(str);
    }
}
