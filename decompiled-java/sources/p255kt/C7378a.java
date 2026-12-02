package p255kt;

import com.github.luben.zstd.BuildConfig;
import ht.C6360a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7317w;

/* JADX INFO: renamed from: kt.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000f\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0007\u0010\u0006\"\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\b*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\")\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\f0\b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\" \u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f*\u0004\u0018\u00010\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\b*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\n\"(\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0018"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "h", "(Ljava/lang/Object;)Ljava/lang/String;", BuildConfig.FLAVOR, "g", "(Ljava/lang/Object;)Z", "f", BuildConfig.FLAVOR, "c", "(Ljava/lang/Object;)Ljava/util/List;", "asList", BuildConfig.FLAVOR, "d", "(Ljava/util/List;)Ljava/util/List;", "comparableList", "a", "(Ljava/lang/Object;)Ljava/lang/Comparable;", "asComparable", BuildConfig.FLAVOR, "b", "asDoubleList", "e", "doubleList", "utils_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7378a {
    /* JADX INFO: renamed from: a */
    public static final Comparable<?> m30853a(Object obj) {
        if (obj instanceof Comparable) {
            return (Comparable) obj;
        }
        if (obj instanceof List) {
            return new C6360a((List) obj);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final List<Double> m30854b(@Nullable Object obj) {
        return m30857e(m30855c(obj));
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final List<Object> m30855c(@Nullable Object obj) {
        List list = obj instanceof List ? (List) obj : null;
        return list != null ? new C6360a(list) : new C6360a(C7218o.m30201d(obj));
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final List<Comparable<?>> m30856d(@NotNull List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Object> listM30855c = m30855c(list);
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM30855c, 10));
        Iterator<T> it = listM30855c.iterator();
        while (it.hasNext()) {
            arrayList.add(m30853a(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final List<Double> m30857e(List<? extends Object> list) {
        List<? extends Object> list2 = list;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list2, 10));
        for (Object obj : list2) {
            arrayList.add(obj instanceof Number ? Double.valueOf(((Number) obj).doubleValue()) : obj instanceof String ? C7317w.m30617r((String) obj) : null);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m30858f(@Nullable Object obj) {
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null && !map.isEmpty()) {
            Set setKeySet = map.keySet();
            if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                return true;
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof String)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m30859g(@Nullable Object obj) {
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        return list.size() == 1 && CollectionsKt.m30033d0(list) == null;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final String m30860h(@Nullable Object obj) {
        String string = obj != null ? obj.toString() : null;
        return string == null ? BuildConfig.FLAVOR : string;
    }
}
