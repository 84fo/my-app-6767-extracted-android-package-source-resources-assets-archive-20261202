package at;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7317w;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: at.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lat/c;", BuildConfig.FLAVOR, "value", "k", "(Ljava/lang/Object;)Ljava/lang/Object;", "o", "g", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC0937c {
    /* JADX INFO: renamed from: g */
    default Object m5450g(Object value) {
        String string;
        Integer intOrNull;
        Object objM30617r = null;
        String str = value instanceof String ? (String) value : null;
        if (str != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
            objM30617r = intOrNull;
        } else if (str != null) {
            objM30617r = C7317w.m30617r(str);
        }
        return (objM30617r == null || (string = objM30617r.toString()) == null) ? value : string;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    default Object mo5451k(@Nullable Object value) {
        Object objM5452o = m5452o(value);
        return !Intrinsics.m30301c(objM5452o, value) ? new SingleNestedValue(m5450g(objM5452o)) : m5450g(value);
    }

    /* JADX INFO: renamed from: o */
    default Object m5452o(Object obj) {
        if (!(obj instanceof List)) {
            return obj;
        }
        List list = (List) obj;
        return list.size() == 1 ? m5452o(CollectionsKt.firstOrNull(list)) : obj;
    }
}
