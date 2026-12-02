package p085dt;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7379b;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.text.C7317w;

/* JADX INFO: renamed from: dt.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u0004*\u0006\u0012\u0002\b\u00030\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, m29992d2 = {"Ldt/a;", BuildConfig.FLAVOR, "wrappedValue", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "c", "(Ljava/lang/Object;)Ljava/util/List;", "value", "b", "(Ljava/lang/Object;)Ljava/lang/Double;", "d", "(Ljava/util/List;)Ljava/lang/Double;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC3903a {
    /* JADX INFO: renamed from: b */
    default Double m19911b(Object value) {
        if (value instanceof Number) {
            return Double.valueOf(((Number) value).doubleValue());
        }
        if (value instanceof String) {
            return C7317w.m30617r((String) value);
        }
        if (value instanceof List) {
            return m19912d((List) value);
        }
        if (value instanceof Boolean) {
            return Double.valueOf(C7379b.m30861a(((Boolean) value).booleanValue()));
        }
        if (value == null) {
            return Double.valueOf(0.0d);
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    default List<Double> mo7641c(@Nullable Object wrappedValue) {
        List<Object> listM30855c = C7378a.m30855c(wrappedValue);
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM30855c, 10));
        Iterator<T> it = listM30855c.iterator();
        while (it.hasNext()) {
            arrayList.add(m19911b(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    default Double m19912d(List<?> list) {
        int size = list.size();
        if (size == 0) {
            return Double.valueOf(0.0d);
        }
        if (size != 1) {
            return null;
        }
        return m19911b(CollectionsKt.m30033d0(list));
    }
}
