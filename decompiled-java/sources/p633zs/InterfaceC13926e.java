package p633zs;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p604ys.InterfaceC13402c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zs.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J3\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0011\u001a\u0010\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\r\u0018\u00010\u00102\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r2\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, m29992d2 = {"Lzs/e;", "Lys/c;", BuildConfig.FLAVOR, "values", "Lkotlin/Function2;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "operator", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Z", "wrappedValue", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "first", "second", BuildConfig.FLAVOR, "d", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/util/List;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC13926e extends InterfaceC13402c {
    @Nullable
    /* JADX INFO: renamed from: a */
    default Object mo5447a(@Nullable Object wrappedValue) {
        Number number = wrappedValue instanceof Number ? (Number) wrappedValue : null;
        return number != null ? Double.valueOf(number.doubleValue()) : wrappedValue;
    }

    @Override // p604ys.InterfaceC13402c
    /* JADX INFO: renamed from: c */
    default boolean mo51076c(@Nullable Object values, @NotNull Function2<? super Integer, ? super Integer, Boolean> operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        List<Object> listM30855c = C7378a.m30855c(values);
        if (listM30855c.size() == 1) {
            return false;
        }
        List<Object> list = listM30855c;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo5447a(it.next()));
        }
        return mo18306e(arrayList, operator);
    }

    @Override // ss.InterfaceC11111b
    @Nullable
    /* JADX INFO: renamed from: d */
    default List<Comparable<?>> mo18305d(@Nullable Comparable<?> first, @Nullable Comparable<?> second) {
        return mo18307h(first, second);
    }
}
