package p331ob;

import com.google.mlkit.vision.barcode.common.Barcode;
import p555x9.C12810b;
import p555x9.C12811c;

/* JADX INFO: renamed from: ob.s6 */
/* JADX INFO: loaded from: classes.dex */
public final class C9514s6 {

    /* JADX INFO: renamed from: a */
    public final C9397l7 f35914a;

    public C9514s6(C9570ve c9570ve) {
        this.f35914a = c9570ve.m38355g0();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m38184a() {
        try {
            C9397l7 c9397l7 = this.f35914a;
            C12810b c12810bM49091a = C12811c.m49091a(c9397l7.mo38004d());
            if (c12810bM49091a != null) {
                return c12810bM49091a.m49088e("com.android.vending", Barcode.FORMAT_ITF).versionCode >= 80837300;
            }
            c9397l7.mo38001a().m37629w().m38561a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e10) {
            this.f35914a.mo38001a().m37629w().m38562b("Failed to retrieve Play Store version for Install Referrer", e10);
            return false;
        }
    }
}
