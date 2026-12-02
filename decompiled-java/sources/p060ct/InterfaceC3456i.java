package p060ct;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import ss.InterfaceC11112c;

/* JADX INFO: renamed from: ct.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J;\u0010\t\u001a\u00020\u00072\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ9\u0010\f\u001a\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0002¢\u0006\u0004\b\f\u0010\n¨\u0006\rÀ\u0006\u0003"}, m29992d2 = {"Lct/i;", "Lss/c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "values", "Lkotlin/Function2;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "operator", "i", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)Z", BuildConfig.FLAVOR, "n", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC3456i extends InterfaceC11112c {
    /* JADX INFO: renamed from: i */
    default boolean mo18312i(@Nullable List<? extends Object> values, @NotNull Function2<? super Integer, ? super Integer, Boolean> operator) {
        List<Comparable<?>> listM30856d;
        Intrinsics.checkNotNullParameter(operator, "operator");
        if (values != null && (listM30856d = C7378a.m30856d(values)) != null) {
            if (listM30856d.size() == 2) {
                return mo18306e(listM30856d, operator);
            }
            if (listM30856d.size() > 2) {
                return m18315n(listM30856d, operator);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    default boolean m18315n(List<? extends Comparable<?>> list, Function2<? super Integer, ? super Integer, Boolean> function2) {
        return mo18306e(C7220p.m30218n(CollectionsKt.firstOrNull(list), C7380c.m30863b(list)), function2) && mo18306e(C7220p.m30218n(C7380c.m30863b(list), C7380c.m30864c(list)), function2);
    }
}
