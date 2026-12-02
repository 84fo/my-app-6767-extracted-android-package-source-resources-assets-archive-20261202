package p331ob;

import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: ob.k9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9382k9 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2251x1 f35580a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35581b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35582c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f35583d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AppMeasurementDynamiteService f35584e;

    public RunnableC9382k9(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC2251x1 interfaceC2251x1, String str, String str2, boolean z10) {
        this.f35580a = interfaceC2251x1;
        this.f35581b = str;
        this.f35582c = str2;
        this.f35583d = z10;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f35584e = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35584e.f9642a.m37995J().m38524h0(this.f35580a, this.f35581b, this.f35582c, this.f35583d);
    }
}
