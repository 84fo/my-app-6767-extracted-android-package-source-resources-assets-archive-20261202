package p331ob;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC1903e2;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: ob.gf */
/* JADX INFO: loaded from: classes.dex */
public final class C9321gf implements InterfaceC9213a9 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1903e2 f35378a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f35379b;

    public C9321gf(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1903e2 interfaceC1903e2) {
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f35379b = appMeasurementDynamiteService;
        this.f35378a = interfaceC1903e2;
    }

    @Override // p331ob.InterfaceC9213a9
    /* JADX INFO: renamed from: a */
    public final void mo37563a(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f35378a.mo10048p(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            C9397l7 c9397l7 = this.f35379b.f9642a;
            if (c9397l7 != null) {
                c9397l7.mo38001a().m37624r().m38562b("Event listener threw exception", e10);
            }
        }
    }
}
