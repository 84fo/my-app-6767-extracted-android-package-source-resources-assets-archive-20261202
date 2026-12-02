package p229jt;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ms.InterfaceC8378l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jt.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J;\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00022\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\t\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m29992d2 = {"Ljt/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "expression", "data", "Lms/l;", "evaluator", "l", "(Ljava/util/List;Ljava/lang/Object;Lms/l;)Ljava/util/List;", "k", "(Ljava/lang/Object;Ljava/lang/Object;Lms/l;)Ljava/lang/Object;", "operations-api_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC6919a {
    /* JADX INFO: renamed from: k */
    default Object m29031k(Object obj, Object obj2, InterfaceC8378l interfaceC8378l) {
        if (!(obj instanceof List)) {
            if (!C7378a.m30858f(obj)) {
                return obj;
            }
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            return interfaceC8378l.mo34073a((Map) obj, obj2);
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(m29031k(it.next(), obj2, interfaceC8378l));
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    default List<Object> mo29032l(@NotNull List<? extends Object> expression, @Nullable Object data, @NotNull InterfaceC8378l evaluator) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        Intrinsics.checkNotNullParameter(evaluator, "evaluator");
        Object objM29031k = m29031k(CollectionsKt.firstOrNull(expression), data, evaluator);
        if (objM29031k instanceof List) {
            return (List) objM29031k;
        }
        return null;
    }
}
