package p331ob;

import android.content.ComponentName;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: renamed from: ob.oc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9453oc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ServiceConnectionC9520sc f35761a;

    public RunnableC9453oc(ServiceConnectionC9520sc serviceConnectionC9520sc) {
        Objects.requireNonNull(serviceConnectionC9520sc);
        this.f35761a = serviceConnectionC9520sc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9616yc c9616yc = this.f35761a.f35934c;
        C9397l7 c9397l7 = c9616yc.f35744a;
        Context contextMo38004d = c9397l7.mo38004d();
        c9397l7.mo38003c();
        c9616yc.m38502K(new ComponentName(contextMo38004d, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
