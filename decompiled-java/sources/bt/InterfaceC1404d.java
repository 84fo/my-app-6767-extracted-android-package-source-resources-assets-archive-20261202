package bt;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bt.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J7\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u001a\u0010\u0006\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lbt/d;", BuildConfig.FLAVOR, "expression", "Lkotlin/Function1;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "operation", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Double;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC1404d {
    @Nullable
    /* JADX INFO: renamed from: c */
    default Double mo7638c(@Nullable Object expression, @NotNull Function1<? super List<Double>, Double> operation) {
        List listA0;
        Intrinsics.checkNotNullParameter(operation, "operation");
        List<Double> listM30854b = expression != null ? C7378a.m30854b(expression) : null;
        List listA1 = listM30854b != null ? CollectionsKt.m30030a0(listM30854b) : null;
        if (!Intrinsics.m30301c(listA1 != null ? Integer.valueOf(listA1.size()) : null, listM30854b != null ? Integer.valueOf(listM30854b.size()) : null) || listM30854b == null || (listA0 = CollectionsKt.m30030a0(listM30854b)) == null) {
            return null;
        }
        return operation.invoke(listA0);
    }
}
