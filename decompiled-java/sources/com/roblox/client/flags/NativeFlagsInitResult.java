package com.roblox.client.flags;

import androidx.annotation.Keep;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p340ok.C9721q;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m29992d2 = {"Lcom/roblox/client/flags/NativeFlagsInitResult;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "nativeFlagProviderId", "<init>", "(I)V", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "resolveFlagValue", "(Ljava/lang/String;)Z", "value", "found", BuildConfig.FLAVOR, "addBoolean", "(Ljava/lang/String;ZZ)V", "I", "getNativeFlagProviderId", "()I", BuildConfig.FLAVOR, "booleanCachedMap", "Ljava/util/Map;", "getBooleanCachedMap", "()Ljava/util/Map;", "Companion", "a", "flags_prodRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class NativeFlagsInitResult {

    @NotNull
    private static final String TAG = "NativeFlagsInitResult";

    @NotNull
    private final Map<String, Boolean> booleanCachedMap = new LinkedHashMap();
    private final int nativeFlagProviderId;

    public NativeFlagsInitResult(int i10) {
        this.nativeFlagProviderId = i10;
    }

    private final boolean resolveFlagValue(String key) {
        C2962a c2962aMo7064S0 = C1336h.m7066a().mo7064S0(key);
        if (!(c2962aMo7064S0 instanceof C2962a.d)) {
            C9721q.m38951k(TAG, "resolveFlagValue: Unexpected type (not NativeBoolean) or flag not found for key: " + key + ". Defaulting to false.");
            return false;
        }
        C2962a.d dVar = (C2962a.d) c2962aMo7064S0;
        C9721q.m38948h(TAG, "resolveFlagValue: Using initial value: " + dVar.m15472d() + " for " + key);
        Boolean boolM15472d = dVar.m15472d();
        Intrinsics.checkNotNull(boolM15472d);
        return boolM15472d.booleanValue();
    }

    public final void addBoolean(@NotNull String key, boolean value, boolean found) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!found) {
            value = resolveFlagValue(key);
        }
        String str = "FFlag" + key;
        C9721q.m38942b(TAG, "addBoolean: Adding " + str + " = " + value);
        this.booleanCachedMap.put(str, Boolean.valueOf(value));
    }

    @NotNull
    public final Map<String, Boolean> getBooleanCachedMap() {
        return this.booleanCachedMap;
    }

    public final int getNativeFlagProviderId() {
        return this.nativeFlagProviderId;
    }
}
