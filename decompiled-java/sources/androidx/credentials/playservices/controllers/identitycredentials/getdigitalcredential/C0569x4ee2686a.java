package androidx.credentials.playservices.controllers.identitycredentials.getdigitalcredential;

import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import p120f3.AbstractC4876n;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;

/* JADX INFO: renamed from: androidx.credentials.playservices.controllers.identitycredentials.getdigitalcredential.CredentialProviderGetDigitalCredentialController$resultReceiver$1$onReceiveResult$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
public final /* synthetic */ class C0569x4ee2686a extends C7265k implements Function2<String, String, AbstractC4876n> {
    public C0569x4ee2686a(Object obj) {
        super(2, obj, CredentialProviderBaseController.Companion.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0);
    }

    @Override // p638kotlin.jvm.functions.Function2
    public final AbstractC4876n invoke(String str, String str2) {
        return ((CredentialProviderBaseController.Companion) this.receiver).m2539xd975db95(str, str2);
    }
}
