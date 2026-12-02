package p542wr;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Mdoc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wr.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Mdoc$Provider;", "Lwr/a;", "a", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Mdoc$Provider;)Lwr/a;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12692b {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final InterfaceC12691a m48389a(@NotNull Mdoc.Provider provider) {
        Mdoc.ClientMetadata clientMetadata;
        String requestJsonString;
        InterfaceC12691a.b bVar;
        Intrinsics.checkNotNullParameter(provider, "<this>");
        if (!Intrinsics.m30301c(provider.getProviderType(), "google_wallet") || (clientMetadata = provider.getClientMetadata()) == null || (requestJsonString = clientMetadata.getRequestJsonString()) == null) {
            return null;
        }
        try {
            new JSONObject(requestJsonString);
            String nonce = provider.getNonce();
            if (nonce == null) {
                return null;
            }
            String idType = provider.getIdType();
            if (!Intrinsics.m30301c(idType, "dl")) {
                if (Intrinsics.m30301c(idType, "pp")) {
                    bVar = InterfaceC12691a.b.PP;
                }
                return null;
            }
            bVar = InterfaceC12691a.b.DL;
            return new InterfaceC12691a.GoogleWalletRequestMetadata(nonce, bVar, requestJsonString);
        } catch (Exception unused) {
        }
    }
}
