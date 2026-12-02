package p195ib;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p242k9.C7042d;
import p268l9.AbstractC7487h;
import p292mb.C7994d0;
import p329o9.AbstractC9147i;
import p329o9.C9138f;

/* JADX INFO: renamed from: ib.x */
/* JADX INFO: loaded from: classes.dex */
public class C6488x extends AbstractC9147i<InterfaceC6470f> {

    /* JADX INFO: renamed from: e */
    public final String f25104e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC6484t<InterfaceC6470f> f25105f;

    public C6488x(Context context, Looper looper, AbstractC7487h.a aVar, AbstractC7487h.b bVar, String str, C9138f c9138f) {
        super(context, looper, 23, c9138f, aVar, bVar);
        this.f25105f = new C6487w(this);
        this.f25104e = str;
    }

    @Override // p329o9.AbstractC9132d
    public final /* bridge */ /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC6470f ? (InterfaceC6470f) iInterfaceQueryLocalInterface : new C6469e(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    public final C7042d[] getApiFeatures() {
        return C7994d0.f30066f;
    }

    @Override // p329o9.AbstractC9132d
    public final Bundle getGetServiceRequestExtraArgs() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.f25104e);
        return bundle;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // p329o9.AbstractC9132d
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // p329o9.AbstractC9132d
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }
}
