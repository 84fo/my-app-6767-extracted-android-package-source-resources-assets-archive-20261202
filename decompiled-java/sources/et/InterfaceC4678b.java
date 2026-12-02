package et;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: et.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u0004*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\t¨\u0006\fÀ\u0006\u0003"}, m29992d2 = {"Let/b;", BuildConfig.FLAVOR, "wrappedValue", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;)Ljava/util/List;", "value", "d", "(Ljava/lang/Object;)Ljava/lang/String;", "c", "b", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC4678b {
    @NotNull
    /* JADX INFO: renamed from: a */
    default List<String> mo22235a(@Nullable Object wrappedValue) {
        List<Object> listM30855c = C7378a.m30855c(wrappedValue);
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM30855c, 10));
        Iterator<T> it = listM30855c.iterator();
        while (it.hasNext()) {
            arrayList.add(m22238d(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    default String m22236b(Object obj) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (number.doubleValue() == number.intValue()) {
                return String.valueOf(number.intValue());
            }
        }
        return C7378a.m30860h(obj);
    }

    /* JADX INFO: renamed from: c */
    default List<String> m22237c(Object obj) {
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return C7218o.m30201d(m22236b(obj));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7229u.m30254z(arrayList, m22237c(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    default String m22238d(Object value) {
        List list = value instanceof List ? (List) value : null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C7229u.m30254z(arrayList, m22237c(it.next()));
            }
            String strM0 = CollectionsKt.m30042m0(arrayList, ",", null, null, 0, null, null, 62, null);
            if (strM0 != null) {
                return strM0;
            }
        }
        return m22236b(value);
    }
}
