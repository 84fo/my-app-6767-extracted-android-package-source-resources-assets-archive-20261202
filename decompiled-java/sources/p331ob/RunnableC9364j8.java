package p331ob;

import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: ob.j8 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9364j8 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2251x1 f35547a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9340i0 f35548b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35549c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f35550d;

    public RunnableC9364j8(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC2251x1 interfaceC2251x1, C9340i0 c9340i0, String str) {
        this.f35547a = interfaceC2251x1;
        this.f35548b = c9340i0;
        this.f35549c = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f35550d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35550d.f9642a.m37995J().m38493B(this.f35547a, this.f35548b, this.f35549c);
    }
}
