package p613z5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p583y5.AbstractC13134w;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.j0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m29992d2 = {BuildConfig.FLAVOR, "a", "Ljava/lang/String;", "TAG", BuildConfig.FLAVOR, "b", "[Ljava/lang/String;", "DATABASE_EXTRA_FILES", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13688j0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f50005a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final String[] f50006b;

    static {
        String strM50185i = AbstractC13134w.m50185i("WrkDbPathHelper");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f50005a = strM50185i;
        f50006b = new String[]{"-journal", "-shm", "-wal"};
    }
}
