package p104eh;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eh.b0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014JI\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m29992d2 = {"Leh/b0;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "consentRequired", "Leh/a0;", "cache", "trackingOptedOut", "attributionBlocked", "Leh/c0;", "b", "(Ljava/lang/Boolean;Leh/a0;ZZ)Leh/c0;", "e", "(Leh/a0;)Z", "applySharingFilter", "dmaConsented", "d", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZ)Leh/c0;", "c", "(ZLjava/lang/Boolean;)Leh/c0;", BuildConfig.FLAVOR, "timestampMs", "hasApplySharingFilter", "dmaMalformed", "nowMs", "ttlMs", "a", "(JZZLjava/lang/Boolean;ZJJ)Leh/a0;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4233b0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4233b0 f17382a = new C4233b0();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4231a0 m20809a(long timestampMs, boolean hasApplySharingFilter, boolean applySharingFilter, @Nullable Boolean dmaConsented, boolean dmaMalformed, long nowMs, long ttlMs) {
        boolean z10 = timestampMs != 0;
        if (!z10 && !hasApplySharingFilter) {
            return InterfaceC4231a0.a.f17375a;
        }
        if (z10 && hasApplySharingFilter && !dmaMalformed) {
            return nowMs - timestampMs > ttlMs ? InterfaceC4231a0.d.f17379a : new InterfaceC4231a0.Fresh(applySharingFilter, dmaConsented);
        }
        return InterfaceC4231a0.c.f17378a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final EnumC4235c0 m20810b(@Nullable Boolean consentRequired, @NotNull InterfaceC4231a0 cache, boolean trackingOptedOut, boolean attributionBlocked) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        if (trackingOptedOut) {
            return EnumC4235c0.BLOCK_TRACKING_OPT_OUT;
        }
        if (attributionBlocked) {
            return EnumC4235c0.BLOCK_ATTRIBUTION_BLOCKED;
        }
        InterfaceC4231a0.Fresh fresh = cache instanceof InterfaceC4231a0.Fresh ? (InterfaceC4231a0.Fresh) cache : null;
        EnumC4235c0 enumC4235c0M20811c = fresh != null ? m20811c(fresh.getApplySharingFilter(), fresh.getDmaConsented()) : null;
        if (enumC4235c0M20811c == null || enumC4235c0M20811c.getCollectionEnabled()) {
            if (Intrinsics.m30301c(consentRequired, Boolean.FALSE)) {
                return EnumC4235c0.NOT_REQUIRED;
            }
            if (enumC4235c0M20811c == null) {
                return Intrinsics.m30301c(cache, InterfaceC4231a0.a.f17375a) ? EnumC4235c0.STAY_OFF_NO_DECISION : EnumC4235c0.STAY_OFF_STALE_CACHE;
            }
        }
        return enumC4235c0M20811c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final EnumC4235c0 m20811c(boolean applySharingFilter, @Nullable Boolean dmaConsented) {
        if (applySharingFilter) {
            return EnumC4235c0.BLOCK_SHARING_FILTER;
        }
        return Intrinsics.m30301c(dmaConsented, Boolean.FALSE) ? EnumC4235c0.BLOCK_DMA_WITHDRAWAL : EnumC4235c0.ALLOW;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final EnumC4235c0 m20812d(@Nullable Boolean consentRequired, @Nullable Boolean applySharingFilter, @Nullable Boolean dmaConsented, boolean trackingOptedOut, boolean attributionBlocked) {
        if (trackingOptedOut) {
            return EnumC4235c0.BLOCK_TRACKING_OPT_OUT;
        }
        if (attributionBlocked) {
            return EnumC4235c0.BLOCK_ATTRIBUTION_BLOCKED;
        }
        if (applySharingFilter != null) {
            return m20811c(applySharingFilter.booleanValue(), dmaConsented);
        }
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.m30301c(consentRequired, bool)) {
            return m20811c(true, dmaConsented);
        }
        if (Intrinsics.m30301c(dmaConsented, bool)) {
            return EnumC4235c0.BLOCK_DMA_WITHDRAWAL;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m20813e(@NotNull InterfaceC4231a0 cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        InterfaceC4231a0.Fresh fresh = cache instanceof InterfaceC4231a0.Fresh ? (InterfaceC4231a0.Fresh) cache : null;
        return fresh != null && (m20811c(fresh.getApplySharingFilter(), fresh.getDmaConsented()).getCollectionEnabled() ^ true);
    }
}
