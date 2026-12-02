package za;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p268l9.AbstractC7487h;
import p329o9.AbstractC9147i;
import p329o9.C9138f;
import p616z8.C13758f;
import p616z8.C13759g;

/* JADX INFO: renamed from: za.v */
/* JADX INFO: loaded from: classes.dex */
public final class C13794v extends AbstractC9147i {

    /* JADX INFO: renamed from: e */
    public final C13759g f50211e;

    public C13794v(Context context, Looper looper, C9138f c9138f, C13759g c13759g, AbstractC7487h.a aVar, AbstractC7487h.b bVar) {
        super(context, looper, 68, c9138f, aVar, bVar);
        C13758f c13758f = new C13758f(c13759g == null ? C13759g.f50170d : c13759g);
        c13758f.m52289a(C13790r.m52310a());
        this.f50211e = new C13759g(c13758f);
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof C13795w ? (C13795w) iInterfaceQueryLocalInterface : new C13795w(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.f50211e.m52293a();
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // p329o9.AbstractC9132d
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // p329o9.AbstractC9132d
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
