package p380q9;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import p046cb.C1526f;
import p242k9.C7042d;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.AbstractC9147i;
import p329o9.C9138f;
import p329o9.C9198z;

/* JADX INFO: renamed from: q9.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10251e extends AbstractC9147i {

    /* JADX INFO: renamed from: e */
    public final C9198z f38772e;

    public C10251e(Context context, Looper looper, C9138f c9138f, C9198z c9198z, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n) {
        super(context, looper, 270, c9138f, interfaceC7918e, interfaceC7945n);
        this.f38772e = c9198z;
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C10247a ? (C10247a) iInterfaceQueryLocalInterface : new C10247a(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    public final C7042d[] getApiFeatures() {
        return C1526f.f6415b;
    }

    @Override // p329o9.AbstractC9132d
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.f38772e.m37546b();
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 203400000;
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // p329o9.AbstractC9132d
    public final boolean getUseDynamicLookup() {
        return true;
    }
}
