package p584y6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC0965d2;
import p453t6.InterfaceC11185d;
import p614z6.Size;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: y6.r */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, m29992d2 = {"Ly6/r;", BuildConfig.FLAVOR, "Ly6/g;", "request", "Lav/d2;", "job", BuildConfig.FLAVOR, "findLifecycle", "Ly6/q;", "b", "(Ly6/g;Lav/d2;Z)Ly6/q;", "d", "(Ly6/g;)Ly6/g;", "Lz6/g;", "size", "Ly6/p;", "c", "(Ly6/g;Lz6/g;)Ly6/p;", "options", "a", "(Ly6/p;)Ly6/p;", "Lt6/d$c;", "cacheValue", "e", "(Ly6/g;Lt6/d$c;)Z", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC13159r {
    @NotNull
    /* JADX INFO: renamed from: a */
    Options mo50209a(@NotNull Options options);

    @NotNull
    /* JADX INFO: renamed from: b */
    InterfaceC13158q mo50210b(@NotNull ImageRequest request, @NotNull InterfaceC0965d2 job, boolean findLifecycle);

    @NotNull
    /* JADX INFO: renamed from: c */
    Options mo50211c(@NotNull ImageRequest request, @NotNull Size size);

    @NotNull
    /* JADX INFO: renamed from: d */
    ImageRequest mo50212d(@NotNull ImageRequest request);

    /* JADX INFO: renamed from: e */
    boolean mo50213e(@NotNull ImageRequest request, @NotNull InterfaceC11185d.Value cacheValue);
}
