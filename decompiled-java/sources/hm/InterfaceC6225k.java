package hm;

import com.github.luben.zstd.BuildConfig;
import jm.EnumC6895c;
import jm.NativeAdsProgressData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: hm.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, m29992d2 = {"Lhm/k;", BuildConfig.FLAVOR, "Ljm/c;", "status", BuildConfig.FLAVOR, "watchDuration", BuildConfig.FLAVOR, "d", "(Ljm/c;F)V", BuildConfig.FLAVOR, "gmaAdType", BuildConfig.FLAVOR, "isEndCardVisible", "c", "(Ljava/lang/String;Z)V", "Ljm/b;", "progressData", "a", "(Ljm/b;)V", "reasonKey", "description", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC6225k {
    /* JADX INFO: renamed from: a */
    void mo9052a(@NotNull NativeAdsProgressData progressData);

    /* JADX INFO: renamed from: b */
    void mo9053b(@NotNull String reasonKey, @NotNull String description);

    /* JADX INFO: renamed from: c */
    void mo9054c(@Nullable String gmaAdType, boolean isEndCardVisible);

    /* JADX INFO: renamed from: d */
    void mo9055d(@NotNull EnumC6895c status, float watchDuration);
}
