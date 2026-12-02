package at;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p255kt.C7379b;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.text.C7317w;

/* JADX INFO: renamed from: at.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lat/a;", BuildConfig.FLAVOR, "wrappedValue", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "f", "(Ljava/util/List;)Ljava/lang/Object;", "p", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC0935a {
    @Nullable
    /* JADX INFO: renamed from: a */
    default Object mo5447a(@Nullable Object wrappedValue) {
        if (wrappedValue instanceof Number) {
            return Double.valueOf(((Number) wrappedValue).doubleValue());
        }
        if (wrappedValue instanceof String) {
            Double dM30617r = C7317w.m30617r((String) wrappedValue);
            return dM30617r == null ? wrappedValue : dM30617r;
        }
        if (!(wrappedValue instanceof List)) {
            return wrappedValue instanceof Boolean ? Double.valueOf(C7379b.m30861a(((Boolean) wrappedValue).booleanValue())) : wrappedValue;
        }
        Object objM5448f = m5448f((List) wrappedValue);
        return objM5448f == null ? wrappedValue : objM5448f;
    }

    /* JADX INFO: renamed from: f */
    default Object m5448f(List<?> list) {
        if (C7378a.m30859g(list)) {
            return Double.valueOf(0.0d);
        }
        return list.isEmpty() ? BuildConfig.FLAVOR : m5449p(list);
    }

    /* JADX INFO: renamed from: p */
    default Object m5449p(List<?> list) {
        if (((list.size() != 1 || (CollectionsKt.firstOrNull(list) instanceof Boolean)) ? null : list) != null) {
            return mo5447a(CollectionsKt.firstOrNull(list));
        }
        return null;
    }
}
