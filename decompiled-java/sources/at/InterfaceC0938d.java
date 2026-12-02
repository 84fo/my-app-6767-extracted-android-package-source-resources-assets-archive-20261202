package at;

import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: at.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, m29992d2 = {"Lat/d;", BuildConfig.FLAVOR, "wrappedValue", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;)Z", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC0938d {
    /* JADX INFO: renamed from: b */
    default boolean mo5453b(@Nullable Object wrappedValue) {
        if (wrappedValue == null) {
            return false;
        }
        if (wrappedValue instanceof Boolean) {
            return ((Boolean) wrappedValue).booleanValue();
        }
        if (wrappedValue instanceof Number) {
            return ((Number) wrappedValue).doubleValue() != 0.0d;
        }
        if (wrappedValue instanceof String) {
            return (((CharSequence) wrappedValue).length() <= 0 || Intrinsics.m30301c(wrappedValue, "[]") || Intrinsics.m30301c(wrappedValue, "null")) ? false : true;
        }
        if (wrappedValue instanceof Collection) {
            return !((Collection) wrappedValue).isEmpty();
        }
        return ((wrappedValue instanceof Object[]) && ((Object[]) wrappedValue).length == 0) ? false : true;
    }
}
