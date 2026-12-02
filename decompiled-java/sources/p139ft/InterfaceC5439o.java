package p139ft;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: ft.o */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, m29992d2 = {"Lft/o;", BuildConfig.FLAVOR, "wrappedValue", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;)Ljava/lang/String;", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC5439o {
    @Nullable
    /* JADX INFO: renamed from: a */
    default String mo24811a(@Nullable Object wrappedValue) {
        List<Object> listM30855c = C7378a.m30855c(wrappedValue);
        if (listM30855c.size() <= 1) {
            Object objFirstOrNull = CollectionsKt.firstOrNull(listM30855c);
            if (objFirstOrNull instanceof String) {
                return (String) objFirstOrNull;
            }
        }
        return null;
    }
}
