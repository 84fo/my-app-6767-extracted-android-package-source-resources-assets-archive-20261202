package p331ob;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.appsflyer.sdk_base.referrer.Payload;

/* JADX INFO: renamed from: ob.of */
/* JADX INFO: loaded from: classes.dex */
public final class C9456of {

    /* JADX INFO: renamed from: a */
    public final C9397l7 f35768a;

    public C9456of(C9397l7 c9397l7) {
        this.f35768a = c9397l7;
    }

    /* JADX INFO: renamed from: a */
    public final void m38114a() {
        C9397l7 c9397l7 = this.f35768a;
        c9397l7.mo38002b().mo37719h();
        if (m38118e()) {
            if (m38117d()) {
                c9397l7.m38019x().f35811x.m38089b(null);
                Bundle bundle = new Bundle();
                bundle.putString(Payload.SOURCE, "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                c9397l7.m37987B().m38288t("auto", "_cmpx", bundle);
            } else {
                String strM38088a = c9397l7.m38019x().f35811x.m38088a();
                if (TextUtils.isEmpty(strM38088a)) {
                    c9397l7.mo38001a().m37622p().m38561a("Cache still valid but referrer not found");
                } else {
                    long jM38061a = c9397l7.m38019x().f35812y.m38061a() / 3600000;
                    Uri uri = Uri.parse(strM38088a);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (jM38061a - 1) * 3600000);
                    Object obj = pair.first;
                    c9397l7.m37987B().m38288t(obj == null ? Payload.TYPE_APP : (String) obj, "_cmp", (Bundle) pair.second);
                }
                c9397l7.m38019x().f35811x.m38089b(null);
            }
            c9397l7.m38019x().f35812y.m38062b(0L);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m38115b(String str, Bundle bundle) {
        String string;
        C9397l7 c9397l7 = this.f35768a;
        c9397l7.mo38002b().mo37719h();
        if (c9397l7.m38007g()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        c9397l7.m38019x().f35811x.m38089b(string);
        c9397l7.m38019x().f35812y.m38062b(c9397l7.mo38005e().mo46534a());
    }

    /* JADX INFO: renamed from: c */
    public final void m38116c() {
        if (m38118e() && m38117d()) {
            this.f35768a.m38019x().f35811x.m38089b(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m38117d() {
        if (!m38118e()) {
            return false;
        }
        C9397l7 c9397l7 = this.f35768a;
        return c9397l7.mo38005e().mo46534a() - c9397l7.m38019x().f35812y.m38061a() > c9397l7.m38018w().m38032D(null, C9277e5.f35248k0);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m38118e() {
        return this.f35768a.m38019x().f35812y.m38061a() > 0;
    }
}
