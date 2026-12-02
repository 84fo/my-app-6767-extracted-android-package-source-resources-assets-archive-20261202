package p331ob;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC1903e2;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: ob.oe */
/* JADX INFO: loaded from: classes.dex */
public final class C9455oe implements InterfaceC9628z8 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1903e2 f35766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f35767b;

    public C9455oe(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1903e2 interfaceC1903e2) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f35767b = appMeasurementDynamiteService;
        this.f35766a = interfaceC1903e2;
    }

    @Override // p331ob.InterfaceC9628z8
    /* JADX INFO: renamed from: a */
    public final void mo38113a(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f35766a.mo10048p(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            C9397l7 c9397l7 = this.f35767b.f9642a;
            if (c9397l7 != null) {
                c9397l7.mo38001a().m37624r().m38562b("Event interceptor threw exception", e10);
            }
        }
    }
}
