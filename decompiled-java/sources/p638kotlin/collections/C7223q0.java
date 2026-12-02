package p638kotlin.collections;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.collections.q0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a%\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"T", BuildConfig.FLAVOR, "d", "()Ljava/util/Set;", BuildConfig.FLAVOR, "elements", "g", "([Ljava/lang/Object;)Ljava/util/Set;", BuildConfig.FLAVOR, "e", "f", "(Ljava/util/Set;)Ljava/util/Set;", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/collections/SetsKt")
public class C7223q0 extends C7221p0 {
    @NotNull
    /* JADX INFO: renamed from: d */
    public static <T> Set<T> m30231d() {
        return C7193b0.f28068a;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static <T> Set<T> m30232e(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return (Set) C7214m.m30188h0(elements, new LinkedHashSet(C7209j0.m30112f(elements.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: f */
    public static final <T> Set<T> m30233f(@NotNull Set<? extends T> set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C7221p0.m30227c(set.iterator().next());
        }
        return m30231d();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static <T> Set<T> m30234g(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return C7214m.m30193m0(elements);
    }
}
