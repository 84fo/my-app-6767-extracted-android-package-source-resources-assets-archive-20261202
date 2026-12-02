package p485up;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.network.CurrentRelaySessionResponse;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12367i;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: up.y */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m29992d2 = {"Lup/y;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "relayToken", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/internal/network/CurrentRelaySessionResponse;", "a", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11870y {
    @InterfaceC12364f("/api/internal/relay/v1/current-relay-session")
    @Nullable
    /* JADX INFO: renamed from: a */
    Object m45956a(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull InterfaceC4681b<? super C11157x<CurrentRelaySessionResponse>> interfaceC4681b);
}
