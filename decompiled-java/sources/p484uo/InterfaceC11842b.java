package p484uo;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.featureflag.network.FeatureFlagResponse;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12367i;
import p516vw.InterfaceC12378t;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: uo.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J0\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Luo/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", BuildConfig.FLAVOR, "gateId", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/featureflag/network/FeatureFlagResponse;", "a", "(Ljava/lang/String;[Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "feature-flag_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11842b {
    @InterfaceC12364f("/api/internal/verify/v1/feature-flags")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m45821a(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12378t("gates[]") @NotNull String[] strArr, @NotNull InterfaceC4681b<? super C11157x<FeatureFlagResponse>> interfaceC4681b);
}
