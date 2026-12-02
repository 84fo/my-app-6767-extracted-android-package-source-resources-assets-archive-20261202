package p524w7;

import android.content.Context;
import com.google.android.gms.internal.play_billing.C2439m0;

/* JADX INFO: renamed from: w7.f2 */
/* JADX INFO: loaded from: classes.dex */
public final class C12447f2 {
    /* JADX INFO: renamed from: a */
    public static synchronized double m47988a(final Context context) {
        return ((Double) m47992e(new InterfaceC12443e2(context) { // from class: w7.d2
            @Override // p524w7.InterfaceC12443e2
            public final Object zza() {
                return Double.valueOf(2.0d);
            }
        }, Double.valueOf(2.0d))).doubleValue();
    }

    /* JADX INFO: renamed from: b */
    public static synchronized long m47989b(final Context context) {
        return ((Long) m47992e(new InterfaceC12443e2(context) { // from class: w7.c2
            @Override // p524w7.InterfaceC12443e2
            public final Object zza() {
                return 3L;
            }
        }, 3L)).longValue();
    }

    /* JADX INFO: renamed from: c */
    public static synchronized long m47990c(final Context context) {
        return ((Long) m47992e(new InterfaceC12443e2(context) { // from class: w7.a2
            @Override // p524w7.InterfaceC12443e2
            public final Object zza() {
                return 100L;
            }
        }, 100L)).longValue();
    }

    /* JADX INFO: renamed from: d */
    public static synchronized long m47991d(final Context context) {
        return ((Long) m47992e(new InterfaceC12443e2(context) { // from class: w7.b2
            @Override // p524w7.InterfaceC12443e2
            public final Object zza() {
                return 60000L;
            }
        }, 60000L)).longValue();
    }

    /* JADX INFO: renamed from: e */
    public static Object m47992e(InterfaceC12443e2 interfaceC12443e2, Object obj) {
        try {
            return interfaceC12443e2.zza();
        } catch (Exception e10) {
            C2439m0.m11944m("RuntimeFlags", "Fail to get the runtime flags: ".concat(e10.toString()));
            return obj;
        }
    }
}
