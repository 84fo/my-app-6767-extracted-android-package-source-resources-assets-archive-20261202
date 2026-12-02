package ss;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.text.C7317w;

/* JADX INFO: renamed from: ss.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, m29992d2 = {"Lss/a;", BuildConfig.FLAVOR, "wrappedValue", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11110a {
    @Nullable
    /* JADX INFO: renamed from: b */
    default Boolean mo18304b(@Nullable Object wrappedValue) {
        Double dM30617r;
        if (wrappedValue instanceof Boolean) {
            return (Boolean) wrappedValue;
        }
        if (wrappedValue instanceof Number) {
            return Boolean.valueOf(((Number) wrappedValue).longValue() > 0);
        }
        if (!(wrappedValue instanceof String) || (dM30617r = C7317w.m30617r((String) wrappedValue)) == null) {
            return null;
        }
        return Boolean.valueOf(((long) dM30617r.doubleValue()) > 0);
    }
}
