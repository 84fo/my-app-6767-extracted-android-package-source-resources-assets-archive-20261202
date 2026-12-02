package p524w7;

import com.android.billingclient.api.C1692d;
import com.google.android.gms.internal.play_billing.C2307a0;
import com.google.android.gms.internal.play_billing.C2413j7;
import com.google.android.gms.internal.play_billing.C2435l7;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.C2457n7;
import com.google.android.gms.internal.play_billing.C2479p7;
import com.google.android.gms.internal.play_billing.C2490q7;
import com.google.android.gms.internal.play_billing.C2534u7;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import com.google.android.gms.internal.play_billing.EnumC2589z7;

/* JADX INFO: renamed from: w7.h1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12454h1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f45736a = 0;

    static {
        int i10 = InterfaceC12458i1.f45751a;
    }

    /* JADX INFO: renamed from: a */
    public static String m47993a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + C2307a0.m11546c(exc.getMessage());
            int i10 = C2439m0.f9322a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to get truncated exception info", th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C2435l7 m47994b(EnumC2512s7 enumC2512s7, int i10, C1692d c1692d, String str, EnumC2589z7 enumC2589z7) {
        try {
            C2490q7 c2490q7M12169C = C2534u7.m12169C();
            c2490q7M12169C.m12072v(c1692d.m9330c());
            c2490q7M12169C.m12068r(c1692d.m9328a());
            if (c1692d.m9329b() != 0) {
                c2490q7M12169C.m12070t(c1692d.m9329b());
            }
            if (enumC2512s7 != null) {
                c2490q7M12169C.m12071u(enumC2512s7);
            }
            if (str != null) {
                c2490q7M12169C.m12067q(str);
            }
            C2413j7 c2413j7M11924E = C2435l7.m11924E();
            c2413j7M11924E.m11890r(c2490q7M12169C);
            c2413j7M11924E.m11894v(i10);
            if (!enumC2589z7.equals(EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED)) {
                c2413j7M11924E.m11889q(enumC2589z7);
            }
            return (C2435l7) c2413j7M11924E.m12024k();
        } catch (Throwable th2) {
            C2439m0.m11945n("BillingLogger", "Unable to create logging payload", th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C2479p7 m47995c(int i10, EnumC2589z7 enumC2589z7) {
        try {
            C2457n7 c2457n7M12043C = C2479p7.m12043C();
            c2457n7M12043C.m12003u(i10);
            if (!enumC2589z7.equals(EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED)) {
                c2457n7M12043C.m11999q(enumC2589z7);
            }
            return (C2479p7) c2457n7M12043C.m12024k();
        } catch (Exception e10) {
            C2439m0.m11945n("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }
}
