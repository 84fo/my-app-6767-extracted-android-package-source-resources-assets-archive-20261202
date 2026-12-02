package p340ok;

import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: ok.r */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "b", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;", BuildConfig.FLAVOR, "a", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9722r {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Integer m38966a(@NotNull Map<String, ?> map, @NotNull String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object intOrNull = map.get(key);
        Object obj = null;
        if (intOrNull != null) {
            if (!(intOrNull instanceof Integer) && (intOrNull = StringsKt.toIntOrNull(intOrNull.toString())) == null) {
                intOrNull = null;
            }
            obj = intOrNull;
        }
        return (Integer) obj;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Long m38967b(@NotNull Map<String, ?> map, @NotNull String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objT = map.get(key);
        Object obj = null;
        if (objT != null) {
            if (!(objT instanceof Long) && (objT = StringsKt.m30448t(objT.toString())) == null) {
                objT = null;
            }
            obj = objT;
        }
        return (Long) obj;
    }
}
