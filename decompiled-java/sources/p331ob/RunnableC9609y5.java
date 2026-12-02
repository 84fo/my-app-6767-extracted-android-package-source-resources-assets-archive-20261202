package p331ob;

import android.util.Log;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Objects;

/* JADX INFO: renamed from: ob.y5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9609y5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36167a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f36168b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36169c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f36170d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f36171e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9227b6 f36172f;

    public RunnableC9609y5(C9227b6 c9227b6, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.f36167a = i10;
        this.f36168b = str;
        this.f36169c = obj;
        this.f36170d = obj2;
        this.f36171e = obj3;
        Objects.requireNonNull(c9227b6);
        this.f36172f = c9227b6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9227b6 c9227b6 = this.f36172f;
        C9464p6 c9464p6M38019x = c9227b6.f35744a.m38019x();
        if (!c9464p6M38019x.m38142k()) {
            Log.println(6, c9227b6.m37631z(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (c9227b6.m37617D() == 0) {
            C9397l7 c9397l7 = c9227b6.f35744a;
            if (c9397l7.m38018w().m38030B()) {
                c9397l7.mo38003c();
                c9227b6.m37618E('C');
            } else {
                c9397l7.mo38003c();
                c9227b6.m37618E('c');
            }
        }
        if (c9227b6.m37619F() < 0) {
            c9227b6.f35744a.m38018w().m38029A();
            c9227b6.m37620G(133005L);
        }
        int i10 = this.f36167a;
        char cM37617D = c9227b6.m37617D();
        long jM37619F = c9227b6.m37619F();
        String str = this.f36168b;
        Object obj = this.f36169c;
        Object obj2 = this.f36170d;
        Object obj3 = this.f36171e;
        char cCharAt = "01VDIWEA?".charAt(i10);
        String strM37613A = C9227b6.m37613A(true, str, obj, obj2, obj3);
        int length = String.valueOf(cCharAt).length();
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(cM37617D).length() + String.valueOf(jM37619F).length() + 1 + strM37613A.length());
        sb2.append("2");
        sb2.append(cCharAt);
        sb2.append(cM37617D);
        sb2.append(jM37619F);
        sb2.append(":");
        sb2.append(strM37613A);
        String string = sb2.toString();
        if (string.length() > 1024) {
            string = str.substring(0, Barcode.FORMAT_UPC_E);
        }
        C9430n6 c9430n6 = c9464p6M38019x.f35792e;
        if (c9430n6 != null) {
            c9430n6.m38065a(string, 1L);
        }
    }
}
