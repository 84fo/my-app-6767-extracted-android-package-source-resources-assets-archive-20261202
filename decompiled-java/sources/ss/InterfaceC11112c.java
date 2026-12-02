package ss;

import com.github.luben.zstd.BuildConfig;
import cu.C3457a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ss.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J;\u0010\t\u001a\u00020\u00072\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ=\u0010\f\u001a\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0002¢\u0006\u0004\b\f\u0010\nJ-\u0010\u000f\u001a\u0004\u0018\u00010\u00062\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, m29992d2 = {"Lss/c;", "Lss/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "values", "Lkotlin/Function2;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "operator", "e", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)Z", BuildConfig.FLAVOR, "m", "first", "second", "j", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Integer;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11112c extends InterfaceC11111b {
    /* JADX INFO: renamed from: e */
    default boolean mo18306e(@Nullable List<? extends Object> values, @NotNull Function2<? super Integer, ? super Integer, Boolean> operator) {
        List<Comparable<?>> listM30856d;
        Intrinsics.checkNotNullParameter(operator, "operator");
        if (values == null || (listM30856d = C7378a.m30856d(values)) == null) {
            return false;
        }
        return m43751m(listM30856d, operator);
    }

    /* JADX INFO: renamed from: j */
    default Integer m43750j(Comparable<?> first, Comparable<?> second) {
        List<Comparable<?>> listMo18305d = mo18305d(first, second);
        if (listMo18305d == null) {
            return null;
        }
        List<Comparable<?>> list = listMo18305d;
        boolean z10 = list instanceof Collection;
        if (!z10 || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Comparable) it.next()) != null) {
                    if (!z10 || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((Comparable) it2.next()) == null) {
                                return null;
                            }
                        }
                    }
                    return Integer.valueOf(C3457a.m18316a((Comparable) CollectionsKt.firstOrNull(listMo18305d), (Comparable) C7380c.m30863b(listMo18305d)));
                }
            }
        }
        return Integer.valueOf(C3457a.m18316a((Comparable) CollectionsKt.firstOrNull(listMo18305d), (Comparable) C7380c.m30863b(listMo18305d)));
    }

    /* JADX INFO: renamed from: m */
    default boolean m43751m(List<? extends Comparable<?>> values, Function2<? super Integer, ? super Integer, Boolean> operator) {
        Integer numM43750j = m43750j((Comparable) CollectionsKt.firstOrNull(values), (Comparable) C7380c.m30863b(values));
        if (numM43750j != null) {
            return operator.invoke(Integer.valueOf(numM43750j.intValue()), 0).booleanValue();
        }
        return false;
    }
}
