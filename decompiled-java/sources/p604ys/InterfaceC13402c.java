package p604ys;

import at.InterfaceC0935a;
import at.InterfaceC0937c;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import ss.InterfaceC11112c;

/* JADX INFO: renamed from: ys.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J3\u0010\n\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, m29992d2 = {"Lys/c;", "Lss/c;", "Lat/a;", "Lat/c;", BuildConfig.FLAVOR, "values", "Lkotlin/Function2;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "operator", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Z", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC13402c extends InterfaceC11112c, InterfaceC0935a, InterfaceC0937c {
    /* JADX INFO: renamed from: c */
    default boolean mo51076c(@Nullable Object values, @NotNull Function2<? super Integer, ? super Integer, Boolean> operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        List<Object> listM30855c = C7378a.m30855c(values);
        Object objMo5451k = mo5451k(CollectionsKt.firstOrNull(listM30855c));
        Object objMo5451k2 = mo5451k(C7380c.m30863b(listM30855c));
        C13403d c13403d = C13403d.f48941a;
        List<Object> listM51078a = c13403d.m51078a(objMo5451k);
        List<Object> listM51078a2 = c13403d.m51078a(objMo5451k2);
        if (listM51078a != null || listM51078a2 != null) {
            if (listM51078a != null ? listM51078a.contains(objMo5451k2) : false) {
                return true;
            }
            return listM51078a2 != null ? listM51078a2.contains(objMo5451k) : false;
        }
        List<Object> list = listM30855c;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mo5447a(it.next()));
        }
        return mo18306e(arrayList, operator);
    }
}
