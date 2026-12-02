package p128fb;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import ba.C1146b;
import p242k9.C7042d;
import p268l9.AbstractC7487h;
import p329o9.AbstractC9147i;
import p329o9.C9138f;

/* JADX INFO: renamed from: fb.t4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5118t4 extends AbstractC9147i {
    public C5118t4(Context context, Looper looper, C9138f c9138f, AbstractC7487h.a aVar, AbstractC7487h.b bVar) {
        super(context, looper, 148, c9138f, aVar, bVar);
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        return iInterfaceQueryLocalInterface instanceof C5136w4 ? (C5136w4) iInterfaceQueryLocalInterface : new C5136w4(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    public final C7042d[] getApiFeatures() {
        return new C7042d[]{C1146b.f4827h, C1146b.f4826g};
    }

    @Override // p329o9.AbstractC9132d
    public final Bundle getGetServiceRequestExtraArgs() {
        Bundle bundle = new Bundle();
        bundle.putString("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
        return bundle;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 13000000;
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override // p329o9.AbstractC9132d
    public final boolean usesClientTelemetry() {
        return true;
    }
}
