package com.withpersona.sdk2.inquiry.tracking.network;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import mv.AbstractC8403i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12367i;
import p516vw.InterfaceC12373o;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/network/TrackingEventsServiceApi;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/tracking/network/PublicKeyResponse;", "getPublicKey", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/tracking/network/EncryptedTrackingEventsRequest;", "request", "Lmv/i0;", "sendEvents", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/network/EncryptedTrackingEventsRequest;Leu/b;)Ljava/lang/Object;", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface TrackingEventsServiceApi {
    @InterfaceC12364f("/public-key")
    @Nullable
    Object getPublicKey(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull InterfaceC4681b<? super C11157x<PublicKeyResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/v1/t")
    Object sendEvents(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12359a @NotNull EncryptedTrackingEventsRequest encryptedTrackingEventsRequest, @NotNull InterfaceC4681b<? super C11157x<AbstractC8403i0>> interfaceC4681b);
}
