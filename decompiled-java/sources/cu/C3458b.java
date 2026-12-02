package cu;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cu.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u000f\n\u0002\b\u0006\u001a/\u0010\u0004\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {BuildConfig.FLAVOR, "T", "a", "b", "d", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/comparisons/ComparisonsKt")
public class C3458b extends C3457a {
    @NotNull
    /* JADX INFO: renamed from: d */
    public static <T extends Comparable<? super T>> T m18319d(@NotNull T a10, @NotNull T b) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return a10.compareTo(b) >= 0 ? a10 : b;
    }
}
