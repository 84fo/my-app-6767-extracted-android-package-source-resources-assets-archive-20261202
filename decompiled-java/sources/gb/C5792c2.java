package gb;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.AbstractC9147i;
import p329o9.C9138f;

/* JADX INFO: renamed from: gb.c2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5792c2 extends AbstractC9147i {

    /* JADX INFO: renamed from: e */
    public final C5844q1 f22843e;

    public C5792c2(Context context, Looper looper, C9138f c9138f, C5844q1 c5844q1, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n) {
        super(context, looper, 1, c9138f, interfaceC7918e, interfaceC7945n);
        this.f22843e = c5844q1;
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.connect.IGamesConnectService");
        return iInterfaceQueryLocalInterface instanceof C5820j2 ? (C5820j2) iInterfaceQueryLocalInterface : new C5820j2(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    public final Bundle getGetServiceRequestExtraArgs() {
        Bundle bundle = new Bundle();
        C5844q1 c5844q1 = this.f22843e;
        bundle.putInt("com.google.android.gms.games.key.API_VERSION", c5844q1.f22915a);
        bundle.putString("com.google.android.gms.games.key.gamePackageName", c5844q1.f22916b);
        return bundle;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 213000000;
    }

    @Override // p329o9.AbstractC9132d
    public final String getServiceDescriptor() {
        return "com.google.android.gms.games.internal.connect.IGamesConnectService";
    }

    @Override // p329o9.AbstractC9132d
    public final String getStartServiceAction() {
        return "com.google.android.gms.games.internal.connect.service.START";
    }

    @Override // p329o9.AbstractC9132d
    public final boolean usesClientTelemetry() {
        return true;
    }
}
