package p095e5;

import android.os.Bundle;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13933d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7209j0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e5.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0001\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006\u0017"}, m29992d2 = {"Le5/c;", BuildConfig.FLAVOR, "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", Payload.SOURCE, "a", "(Landroid/os/Bundle;)Landroid/os/Bundle;", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "e", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "c", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;", "d", BuildConfig.FLAVOR, "f", "(Landroid/os/Bundle;)Z", "b", "(Landroid/os/Bundle;Ljava/lang/String;)Z", BuildConfig.FLAVOR, "g", "(Landroid/os/Bundle;)Ljava/util/Map;", "savedstate"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C4066c {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Bundle m20389a(@NotNull Bundle source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m20390b(Bundle bundle, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return bundle.containsKey(key);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final Bundle m20391c(Bundle bundle, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        C4067d.m20396a(key);
        throw new C13933d();
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final Bundle m20392d(Bundle bundle, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return bundle.getBundle(key);
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static final List<String> m20393e(Bundle bundle, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return bundle.getStringArrayList(key);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m20394f(Bundle bundle) {
        return bundle.isEmpty();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final Map<String, Object> m20395g(Bundle bundle) {
        Map mapM30111e = C7209j0.m30111e(bundle.size());
        for (String str : bundle.keySet()) {
            Intrinsics.checkNotNull(str);
            mapM30111e.put(str, bundle.get(str));
        }
        return C7209j0.m30109c(mapM30111e);
    }
}
