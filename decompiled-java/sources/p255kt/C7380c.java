package p255kt;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kt.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0003\u001a'\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"T", BuildConfig.FLAVOR, "b", "(Ljava/util/List;)Ljava/lang/Object;", "c", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "(Ljava/util/List;)Ljava/util/Map;", "utils_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7380c {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Map<String, Object> m30862a(@NotNull List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Object objM30863b = m30863b(list);
        if (!C7378a.m30858f(objM30863b)) {
            objM30863b = null;
        }
        if (objM30863b instanceof Map) {
            return (Map) objM30863b;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> T m30863b(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return (T) CollectionsKt.m30035f0(list, 1);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <T> T m30864c(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return (T) CollectionsKt.m30035f0(list, 2);
    }
}
