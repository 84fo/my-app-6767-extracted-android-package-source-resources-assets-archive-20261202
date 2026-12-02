package androidx.credentials.playservices.controllers.identityauth.createpublickeycredential;

import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import p120f3.AbstractC4868f;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;

/* JADX INFO: renamed from: androidx.credentials.playservices.controllers.identityauth.createpublickeycredential.CredentialProviderCreatePublicKeyCredentialController$resultReceiver$1$onReceiveResult$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
public final /* synthetic */ class C0465xdfe2be02 extends C7265k implements Function2<String, String, AbstractC4868f> {
    public C0465xdfe2be02(Object obj) {
        super(2, obj, CredentialProviderBaseController.Companion.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0);
    }

    @Override // p638kotlin.jvm.functions.Function2
    public final AbstractC4868f invoke(String str, String str2) {
        return ((CredentialProviderBaseController.Companion) this.receiver).m2537x5e74af(str, str2);
    }
}
