package pn;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: pn.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {BuildConfig.FLAVOR, "T", BuildConfig.FLAVOR, "Lpn/c;", "a", "(Ljava/util/List;)Lpn/c;", "wf1-container-common"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C10086d {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> C10085c<T> m40238a(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return new C10085c<>(CollectionsKt.m30033d0(list), list.subList(1, list.size()));
    }
}
