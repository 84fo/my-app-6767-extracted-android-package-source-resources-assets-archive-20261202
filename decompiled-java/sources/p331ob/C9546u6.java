package p331ob;

import android.content.Context;
import android.content.Intent;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.u6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9546u6 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9530t6 f35982a;

    public C9546u6(InterfaceC9530t6 interfaceC9530t6) {
        C9177s.m37507l(interfaceC9530t6);
        this.f35982a = interfaceC9530t6;
    }

    /* JADX INFO: renamed from: a */
    public final void m38212a(Context context, Intent intent) {
        C9397l7 c9397l7M37980O = C9397l7.m37980O(context, null, null);
        C9227b6 c9227b6Mo38001a = c9397l7M37980O.mo38001a();
        if (intent == null) {
            c9227b6Mo38001a.m37624r().m38561a("Receiver called with null intent");
            return;
        }
        c9397l7M37980O.mo38003c();
        String action = intent.getAction();
        c9227b6Mo38001a.m37629w().m38562b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c9227b6Mo38001a.m37624r().m38561a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            c9227b6Mo38001a.m37629w().m38561a("Starting wakeful intent.");
            this.f35982a.mo12253a(context, className);
        }
    }
}
