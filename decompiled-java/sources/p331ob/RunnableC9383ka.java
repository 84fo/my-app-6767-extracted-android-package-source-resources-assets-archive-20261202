package p331ob;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: renamed from: ob.ka */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9383ka implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9455oe f35585a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f35586b;

    public RunnableC9383ka(AppMeasurementDynamiteService appMeasurementDynamiteService, C9455oe c9455oe) {
        this.f35585a = c9455oe;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f35586b = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35586b.f9642a.m37987B().m38246I(this.f35585a);
    }
}
