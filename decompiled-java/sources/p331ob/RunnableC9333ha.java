package p331ob;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsflyer.sdk_base.referrer.Payload;
import java.util.Objects;

/* JADX INFO: renamed from: ob.ha */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9333ha implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f35444a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Uri f35445b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f35446c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f35447d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9350ia f35448e;

    public RunnableC9333ha(C9350ia c9350ia, boolean z10, Uri uri, String str, String str2) {
        this.f35444a = z10;
        this.f35445b = uri;
        this.f35446c = str;
        this.f35447d = str2;
        Objects.requireNonNull(c9350ia);
        this.f35448e = c9350ia;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleM37798s0;
        Bundle bundleM37798s1;
        C9350ia c9350ia = this.f35448e;
        C9566va c9566va = c9350ia.f35525a;
        c9566va.mo37719h();
        String str = this.f35447d;
        Uri uri = this.f35445b;
        try {
            C9397l7 c9397l7 = c9566va.f35744a;
            C9304ff c9304ffM37988C = c9397l7.m37988C();
            if (TextUtils.isEmpty(str)) {
                bundleM37798s0 = null;
            } else if (str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id")) {
                bundleM37798s0 = c9304ffM37988C.m37798s0(Uri.parse("https://google.com/search?".concat(str)));
                if (bundleM37798s0 != null) {
                    bundleM37798s0.putString("_cis", Payload.RFR);
                }
            } else {
                c9304ffM37988C.f35744a.mo38001a().m37628v().m38561a("Activity created with data 'referrer' without required params");
                bundleM37798s0 = null;
            }
            String str2 = this.f35446c;
            if (this.f35444a && (bundleM37798s1 = c9397l7.m37988C().m37798s0(uri)) != null) {
                bundleM37798s1.putString("_cis", "intent");
                if (!bundleM37798s1.containsKey("gclid") && bundleM37798s0 != null && bundleM37798s0.containsKey("gclid")) {
                    bundleM37798s1.putString("_cer", String.format("gclid=%s", bundleM37798s0.getString("gclid")));
                }
                c9566va.m38288t(str2, "_cmp", bundleM37798s1);
                c9566va.f36041r.m38115b(str2, bundleM37798s1);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c9397l7.mo38001a().m37628v().m38562b("Activity created with referrer", str);
            if (c9397l7.m38018w().m38036H(null, C9277e5.f35180H0)) {
                if (bundleM37798s0 != null) {
                    c9566va.m38288t(str2, "_cmp", bundleM37798s0);
                    c9566va.f36041r.m38115b(str2, bundleM37798s0);
                } else {
                    c9397l7.mo38001a().m37628v().m38562b("Referrer does not contain valid parameters", str);
                }
                c9566va.m38298y("auto", "_ldl", null, true);
                return;
            }
            if (!str.contains("gclid") || (!str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                c9397l7.mo38001a().m37628v().m38561a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                c9566va.m38298y("auto", "_ldl", str, true);
            }
        } catch (RuntimeException e10) {
            c9350ia.f35525a.f35744a.mo38001a().m37621o().m38562b("Throwable caught in handleReferrerForOnActivityCreated", e10);
        }
    }
}
