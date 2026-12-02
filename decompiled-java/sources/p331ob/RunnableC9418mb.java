package p331ob;

import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: ob.mb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9418mb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2251x1 f35678a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35679b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35680c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f35681d;

    public RunnableC9418mb(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC2251x1 interfaceC2251x1, String str, String str2) {
        this.f35678a = interfaceC2251x1;
        this.f35679b = str;
        this.f35680c = str2;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f35681d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35681d.f9642a.m37995J().m38522f0(this.f35678a, this.f35679b, this.f35680c);
    }
}
