package androidx.p637lifecycle;

import com.github.luben.zstd.BuildConfig;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.b1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0003R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Landroidx/lifecycle/b1;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "key", "Landroidx/lifecycle/x0;", "viewModel", BuildConfig.FLAVOR, "d", "(Ljava/lang/String;Landroidx/lifecycle/x0;)V", "b", "(Ljava/lang/String;)Landroidx/lifecycle/x0;", BuildConfig.FLAVOR, "c", "()Ljava/util/Set;", "a", BuildConfig.FLAVOR, "Ljava/util/Map;", "map", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C0680b1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AbstractC0727x0> map = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m3626a() {
        Iterator<AbstractC0727x0> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().m3753b();
        }
        this.map.clear();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final AbstractC0727x0 m3627b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.map.get(key);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Set<String> m3628c() {
        return new HashSet(this.map.keySet());
    }

    /* JADX INFO: renamed from: d */
    public final void m3629d(@NotNull String key, @NotNull AbstractC0727x0 viewModel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        AbstractC0727x0 abstractC0727x0Put = this.map.put(key, viewModel);
        if (abstractC0727x0Put != null) {
            abstractC0727x0Put.m3753b();
        }
    }
}
