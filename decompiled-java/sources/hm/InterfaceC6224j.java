package hm;

import com.github.luben.zstd.BuildConfig;
import im.GetQueryInfoError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hm.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m29992d2 = {"Lhm/j;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "queryInfo", BuildConfig.FLAVOR, "onSuccess", "(Ljava/lang/String;)V", "Lim/a;", "error", "a", "(Lim/a;)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC6224j {
    /* JADX INFO: renamed from: a */
    default void mo9036a(@NotNull GetQueryInfoError error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    default void onSuccess(@Nullable String queryInfo) {
    }
}
