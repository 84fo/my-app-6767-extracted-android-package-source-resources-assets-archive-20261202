package p012ab;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p242k9.C7042d;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.AbstractC9147i;
import p329o9.C9138f;

/* JADX INFO: renamed from: ab.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0156i extends AbstractC9147i {
    public C0156i(Context context, Looper looper, C9138f c9138f, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n) {
        super(context, looper, 126, c9138f, interfaceC7918e, interfaceC7945n);
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return iInterfaceQueryLocalInterface instanceof C0153f ? (C0153f) iInterfaceQueryLocalInterface : new C0153f(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    public final C7042d[] getApiFeatures() {
        return C0150c.f481e;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // p329o9.AbstractC9132d
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // p329o9.AbstractC9132d
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // p329o9.AbstractC9132d
    public final boolean usesClientTelemetry() {
        return true;
    }
}
