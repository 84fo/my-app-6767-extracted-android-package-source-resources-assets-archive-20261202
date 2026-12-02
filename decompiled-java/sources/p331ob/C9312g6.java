package p331ob;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.google.android.gms.internal.measurement.C1870c7;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.g6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9312g6 extends AbstractC9320ge {
    public C9312g6(C9570ve c9570ve) {
        super(c9570ve);
    }

    @Override // p331ob.AbstractC9320ge
    /* JADX INFO: renamed from: l */
    public final boolean mo37565l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m37823m() {
        m37847j();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f35744a.mo38004d().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: n */
    public final void m37824n(String str, C9337he c9337he, C1870c7 c1870c7, InterfaceC9261d6 interfaceC9261d6) {
        C9312g6 c9312g6;
        String str2;
        mo37719h();
        m37847j();
        try {
            URL url = new URI(c9337he.m37958a()).toURL();
            this.f36236b.m38327K0();
            byte[] bArrM11295d = c1870c7.m11295d();
            c9312g6 = this;
            str2 = str;
            try {
                this.f35744a.mo38002b().m37954w(new RunnableC9295f6(c9312g6, str2, url, bArrM11295d, c9337he.m37959b(), interfaceC9261d6));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                c9312g6.f35744a.mo38001a().m37621o().m38563c("Failed to parse URL. Not uploading MeasurementBatch. appId", C9227b6.m37616x(str2), c9337he.m37958a());
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            c9312g6 = this;
            str2 = str;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m37825o(C9329h6 c9329h6, Map map, InterfaceC9261d6 interfaceC9261d6) {
        C9312g6 c9312g6;
        mo37719h();
        m37847j();
        C9177s.m37507l(c9329h6);
        C9177s.m37507l(interfaceC9261d6);
        C9354ie c9354ieM38314C0 = this.f36236b.m38314C0();
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) C9277e5.f35232f.m37699b(null)).encodedAuthority((String) C9277e5.f35235g.m37699b(null)).path("config/app/".concat(String.valueOf(c9329h6.m37922r0()))).appendQueryParameter("platform", "android");
        c9354ieM38314C0.f35744a.m38018w().m38029A();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(133005L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            URL url = new URI(string).toURL();
            c9312g6 = this;
            try {
                this.f35744a.mo38002b().m37954w(new RunnableC9295f6(c9312g6, c9329h6.m37916o0(), url, null, map, interfaceC9261d6));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                c9312g6.f35744a.mo38001a().m37621o().m38563c("Failed to parse config URL. Not fetching. appId", C9227b6.m37616x(c9329h6.m37916o0()), string);
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            c9312g6 = this;
        }
    }
}
