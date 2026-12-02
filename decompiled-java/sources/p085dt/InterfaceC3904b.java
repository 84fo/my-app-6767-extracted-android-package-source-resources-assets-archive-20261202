package p085dt;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.text.C7317w;

/* JADX INFO: renamed from: dt.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J!\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0082\u0010¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Ldt/b;", BuildConfig.FLAVOR, "wrappedValue", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;)Ljava/util/List;", "value", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC3904b {
    @NotNull
    /* JADX INFO: renamed from: a */
    default List<Object> mo7637a(@Nullable Object wrappedValue) {
        List<Object> listM30855c = C7378a.m30855c(wrappedValue);
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM30855c, 10));
        Iterator<T> it = listM30855c.iterator();
        while (it.hasNext()) {
            arrayList.add(m19913b(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    default Object m19913b(Object value) {
        while (!(value instanceof Number)) {
            if (value instanceof String) {
                return C7317w.m30617r((String) value);
            }
            if (!(value instanceof List)) {
                return null;
            }
            value = CollectionsKt.firstOrNull((List) value);
        }
        return Double.valueOf(((Number) value).doubleValue());
    }
}
