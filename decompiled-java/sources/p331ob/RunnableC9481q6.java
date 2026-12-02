package p331ob;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.InterfaceC2178t0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p473u9.C11675a;

/* JADX INFO: renamed from: ob.q6 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9481q6 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2178t0 f35849a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ServiceConnection f35850b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ServiceConnectionC9498r6 f35851c;

    public RunnableC9481q6(ServiceConnectionC9498r6 serviceConnectionC9498r6, InterfaceC2178t0 interfaceC2178t0, ServiceConnection serviceConnection) {
        this.f35849a = interfaceC2178t0;
        this.f35850b = serviceConnection;
        Objects.requireNonNull(serviceConnectionC9498r6);
        this.f35851c = serviceConnectionC9498r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleMo11127j;
        ServiceConnectionC9498r6 serviceConnectionC9498r6 = this.f35851c;
        C9514s6 c9514s6 = serviceConnectionC9498r6.f35882b;
        C9397l7 c9397l7 = c9514s6.f35914a;
        c9397l7.mo38002b().mo37719h();
        Bundle bundle = new Bundle();
        String strM38160a = serviceConnectionC9498r6.m38160a();
        bundle.putString("package_name", strM38160a);
        try {
            bundleMo11127j = this.f35849a.mo11127j(bundle);
            if (bundleMo11127j == null) {
                c9397l7.mo38001a().m37621o().m38561a("Install Referrer Service returned a null response");
                bundleMo11127j = null;
            }
        } catch (Exception e10) {
            c9514s6.f35914a.mo38001a().m37621o().m38562b("Exception occurred while retrieving the Install Referrer", e10.getMessage());
        }
        C9397l7 c9397l8 = c9514s6.f35914a;
        c9397l8.mo38002b().mo37719h();
        C9397l7.m37981q();
        if (bundleMo11127j != null) {
            long j10 = bundleMo11127j.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j10 == 0) {
                c9397l8.mo38001a().m37624r().m38561a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleMo11127j.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    c9397l8.mo38001a().m37621o().m38561a("No referrer defined in Install Referrer response");
                } else {
                    c9397l8.mo38001a().m37629w().m38562b("InstallReferrer API result", string);
                    Bundle bundleM37798s0 = c9397l8.m37988C().m37798s0(Uri.parse("?".concat(string)));
                    if (bundleM37798s0 == null) {
                        c9397l8.mo38001a().m37621o().m38561a("No campaign params defined in Install Referrer result");
                    } else {
                        List listAsList = Arrays.asList(((String) C9277e5.f35240h1.m37699b(null)).split(","));
                        Iterator<String> it = bundleM37798s0.keySet().iterator();
                        while (it.hasNext()) {
                            if (listAsList.contains(it.next())) {
                                long j11 = bundleMo11127j.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                                if (j11 <= 0) {
                                    break;
                                }
                                bundleM37798s0.putLong("click_timestamp", j11);
                                break;
                            }
                        }
                        if (j10 == c9397l8.m38019x().f35794g.m38061a()) {
                            c9397l8.mo38001a().m37629w().m38561a("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (c9397l8.m38007g()) {
                            c9397l8.m38019x().f35794g.m38062b(j10);
                            c9397l8.mo38001a().m37629w().m38562b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            bundleM37798s0.putString("_cis", "referrer API v2");
                            c9397l8.m37987B().m38294w("auto", "_cmp", bundleM37798s0, strM38160a);
                        }
                    }
                }
            }
        }
        C11675a.m45254b().m45259c(c9397l8.mo38004d(), this.f35850b);
    }
}
