package p513vs;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7380c;
import p255kt.C7381d;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import rs.InterfaceC10822b;
import ws.InterfaceC12693a;

/* JADX INFO: renamed from: vs.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\f\u001a\u0004\u0018\u00010\u0005*\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0016\u001a\u0004\u0018\u00010\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lvs/c;", "Lrs/b;", "Lws/a;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "e", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "value", "indexParts", "f", "(Ljava/lang/Object;Ljava/util/List;)Ljava/lang/Object;", BuildConfig.FLAVOR, "h", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "indexes", "g", "(Ljava/util/List;Ljava/util/List;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12355c implements InterfaceC10822b, InterfaceC12693a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C12355c f45497a = new C12355c();

    @Override // ws.InterfaceC12693a
    @Nullable
    /* JADX INFO: renamed from: d */
    public List<String> mo47784d(@Nullable Object obj) {
        return super.mo47784d(obj);
    }

    /* JADX INFO: renamed from: e */
    public final Object m47785e(List<String> list, Object obj, Object obj2) {
        if (!list.isEmpty()) {
            obj2 = m47786f(obj2, list);
        }
        if (m47788h(obj2, obj)) {
            obj2 = null;
            List list2 = obj instanceof List ? (List) obj : null;
            if (list2 != null) {
                return C7380c.m30863b(list2);
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: f */
    public final Object m47786f(Object value, List<String> indexParts) {
        if (value instanceof List) {
            return indexParts.size() == 1 ? ((List) value).get(C7381d.m30866b((String) CollectionsKt.m30033d0(indexParts))) : m47787g(indexParts, (List) value);
        }
        if (value instanceof Map) {
            value = ((Map) value).get(CollectionsKt.m30033d0(indexParts));
            for (String str : CollectionsKt.m30028Y(indexParts, 1)) {
                Map map = value instanceof Map ? (Map) value : null;
                value = map != null ? map.get(str) : null;
            }
        }
        return value;
    }

    /* JADX INFO: renamed from: g */
    public final Object m47787g(List<String> indexes, List<? extends Object> data) {
        String str = (String) CollectionsKt.firstOrNull(indexes);
        if (str == null) {
            return null;
        }
        Object objF0 = CollectionsKt.m30035f0(data, C7381d.m30866b(str));
        return objF0 instanceof List ? f45497a.m47787g(indexes.subList(1, indexes.size()), (List) objF0) : CollectionsKt.m30035f0(data, C7381d.m30866b(str));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m47788h(Object value, Object expression) {
        return (Intrinsics.m30301c(value, expression) || value == null) && (expression instanceof List) && ((List) expression).size() > 1;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        List<String> listMo47784d = mo47784d(C7378a.m30855c(expression));
        if (listMo47784d != null) {
            return m47785e(listMo47784d, expression, data);
        }
        return null;
    }
}
