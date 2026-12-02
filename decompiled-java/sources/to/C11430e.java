package to;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.featureflag.network.FeatureFlagResponse;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p484uo.FeatureFlagArguments;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: to.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u000fB'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\"\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u001c\u0010\"\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001d¨\u0006$"}, m29992d2 = {"Lto/e;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lto/d;", "defaultFeatureFlags", "Landroid/content/Context;", "context", "Landroidx/lifecycle/l0;", "savedStateHandle", "<init>", "(Ljava/util/Set;Landroid/content/Context;Landroidx/lifecycle/l0;)V", "featureFlag", BuildConfig.FLAVOR, "d", "(Lto/d;)Z", "a", "Lcom/withpersona/sdk2/inquiry/featureflag/network/FeatureFlagResponse;", "data", BuildConfig.FLAVOR, "e", "(Lcom/withpersona/sdk2/inquiry/featureflag/network/FeatureFlagResponse;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "b", "()Ljava/util/Map;", "Luo/a;", "c", "()Luo/a;", "Landroidx/lifecycle/l0;", "Ljava/util/Map;", "cache", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "featureFlagPrefs", "defaultFeatureFlagMap", "feature-flag_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11430e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public volatile Map<String, Boolean> cache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SharedPreferences featureFlagPrefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InterfaceC11429d> defaultFeatureFlagMap;

    public C11430e(@NotNull Set<InterfaceC11429d> defaultFeatureFlags, @NotNull Context context, @NotNull C0703l0 savedStateHandle) {
        Intrinsics.checkNotNullParameter(defaultFeatureFlags, "defaultFeatureFlags");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.cache = C7211k0.m30117j();
        this.featureFlagPrefs = context.getSharedPreferences("com.withpersona.sdk2.feature_flag_prefs", 0);
        Set<InterfaceC11429d> set = defaultFeatureFlags;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(set, 10)), 16));
        for (Object obj : set) {
            linkedHashMap.put(((InterfaceC11429d) obj).getKey(), obj);
        }
        this.defaultFeatureFlagMap = linkedHashMap;
        Object objM3690b = this.savedStateHandle.m3690b("FeatureFlagManager.cache");
        Map<String, Boolean> map = objM3690b instanceof Map ? (Map) objM3690b : null;
        if (map != null) {
            this.cache = map;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44600a(@NotNull InterfaceC11429d featureFlag) {
        Intrinsics.checkNotNullParameter(featureFlag, "featureFlag");
        return m44603d(featureFlag);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, Boolean> m44601b() {
        Map<String, InterfaceC11429d> map = this.defaultFeatureFlagMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7209j0.m30112f(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), Boolean.valueOf(m44603d((InterfaceC11429d) entry.getValue())));
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final FeatureFlagArguments m44602c() {
        return new FeatureFlagArguments(CollectionsKt.m30014M0(this.defaultFeatureFlagMap.keySet()));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m44603d(@NotNull InterfaceC11429d featureFlag) {
        Intrinsics.checkNotNullParameter(featureFlag, "featureFlag");
        String string = this.featureFlagPrefs.getString(featureFlag.getKey(), "nil");
        if (!C7318x.m30640x(string, "nil")) {
            return Intrinsics.m30301c(string, "true");
        }
        Boolean bool = this.cache.get(featureFlag.getKey());
        if (bool != null) {
            return bool.booleanValue();
        }
        InterfaceC11429d interfaceC11429d = this.defaultFeatureFlagMap.get(featureFlag.getKey());
        Boolean boolValueOf = interfaceC11429d != null ? Boolean.valueOf(interfaceC11429d.getDefaultValue()) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m44604e(@Nullable FeatureFlagResponse data) {
        if (data == null) {
            return;
        }
        List<FeatureFlagResponse.FeatureFlagDataResponse> listM16730a = data.m16730a();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(listM16730a, 10)), 16));
        for (FeatureFlagResponse.FeatureFlagDataResponse featureFlagDataResponse : listM16730a) {
            Pair pairM52708a = C13951s.m52708a(featureFlagDataResponse.getId(), Boolean.valueOf(featureFlagDataResponse.getEnabled()));
            linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
        }
        this.cache = linkedHashMap;
        this.savedStateHandle.m3697i("FeatureFlagManager.cache", this.cache);
    }
}
