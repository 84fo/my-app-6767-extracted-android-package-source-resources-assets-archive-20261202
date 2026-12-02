package p104eh;

import android.content.SharedPreferences;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eh.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Leh/a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "json", "Lorg/json/JSONObject;", "b", "(Ljava/lang/String;)Lorg/json/JSONObject;", "dma", BuildConfig.FLAVOR, "a", "(Lorg/json/JSONObject;)Ljava/lang/Boolean;", "Landroid/content/SharedPreferences;", "prefs", BuildConfig.FLAVOR, "nowMs", "ttlMs", "Leh/a0;", "d", "(Landroid/content/SharedPreferences;JJ)Leh/a0;", "defaultTtlMs", "blockAwareEnabled", "optOutStorageEnabled", "Leh/s;", "c", "(Landroid/content/SharedPreferences;JJZZ)Leh/s;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4230a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4230a f17374a = new C4230a();

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Boolean m20803a(@Nullable JSONObject dma) {
        if (dma == null || !dma.has("consented")) {
            return null;
        }
        return Boolean.valueOf(dma.optBoolean("consented"));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final JSONObject m20804b(@Nullable String json) {
        if (json == null) {
            return null;
        }
        try {
            return new JSONObject(json);
        } catch (JSONException unused) {
            return null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final FirebaseColdStartInputs m20805c(@NotNull SharedPreferences prefs, long nowMs, long defaultTtlMs, boolean blockAwareEnabled, boolean optOutStorageEnabled) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        if (prefs.contains("delayedStartFreshnessTtlMs")) {
            defaultTtlMs = prefs.getLong("delayedStartFreshnessTtlMs", defaultTtlMs);
        }
        long j10 = prefs.getLong("delayedStartEligibilityTs", 0L);
        boolean z10 = j10 != 0 && nowMs - j10 <= defaultTtlMs && (!blockAwareEnabled || prefs.getBoolean("delayedStartEligibilityBlockAware", false));
        return new FirebaseColdStartInputs(z10 ? Boolean.valueOf(prefs.getBoolean("delayedStartFlagged", true)) : null, m20806d(prefs, nowMs, defaultTtlMs), optOutStorageEnabled && prefs.getBoolean("disableDeeplinkTracking", false), z10 && blockAwareEnabled && prefs.getBoolean("delayedStartAttributionBlocked", false), blockAwareEnabled && !z10);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final InterfaceC4231a0 m20806d(@NotNull SharedPreferences prefs, long nowMs, long ttlMs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        String string = prefs.getString("delayedStartConsentDma", null);
        JSONObject jSONObjectM20804b = m20804b(string);
        return C4233b0.m20809a(prefs.getLong("delayedStartConsentTs", 0L), prefs.contains("delayedStartConsentApplySharingFilter"), prefs.getBoolean("delayedStartConsentApplySharingFilter", true), m20803a(jSONObjectM20804b), string != null && jSONObjectM20804b == null, nowMs, ttlMs);
    }
}
