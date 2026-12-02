package p331ob;

import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: ob.mc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9419mc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2251x1 f35682a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f35683b;

    public RunnableC9419mc(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC2251x1 interfaceC2251x1) {
        this.f35682a = interfaceC2251x1;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f35683b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f35683b;
        appMeasurementDynamiteService.f9642a.m37988C().m37783e0(this.f35682a, appMeasurementDynamiteService.f9642a.m38006f());
    }
}
