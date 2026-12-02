package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import je.C6866n;
import p261l2.C7423g;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1834a9 implements InterfaceC2258x8 {

    /* JADX INFO: renamed from: d */
    public static C1834a9 f8257d;

    /* JADX INFO: renamed from: a */
    public final Context f8258a;

    /* JADX INFO: renamed from: b */
    public final ContentObserver f8259b;

    /* JADX INFO: renamed from: c */
    public boolean f8260c;

    public C1834a9() {
        this.f8260c = false;
        this.f8258a = null;
        this.f8259b = null;
    }

    /* JADX INFO: renamed from: c */
    public static C1834a9 m9998c(Context context) {
        C1834a9 c1834a9;
        synchronized (C1834a9.class) {
            try {
                if (f8257d == null) {
                    f8257d = C7423g.m31017b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C1834a9(context) : new C1834a9();
                }
                C1834a9 c1834a10 = f8257d;
                if (c1834a10 != null && c1834a10.f8259b != null && !c1834a10.f8260c) {
                    try {
                        context.getContentResolver().registerContentObserver(C1985i8.f8499a, true, f8257d.f8259b);
                        ((C1834a9) C6866n.m28866l(f8257d)).f8260c = true;
                    } catch (SecurityException e10) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e10);
                    }
                }
                c1834a9 = (C1834a9) C6866n.m28866l(f8257d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1834a9;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized void m9999e() {
        Context context;
        try {
            C1834a9 c1834a9 = f8257d;
            if (c1834a9 != null && (context = c1834a9.f8258a) != null && c1834a9.f8259b != null && c1834a9.f8260c) {
                context.getContentResolver().unregisterContentObserver(f8257d.f8259b);
            }
            f8257d = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2258x8
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String mo10000b(final String str) {
        Context context = this.f8258a;
        if (context != null && !C2096o8.m11033b(context)) {
            try {
                return (String) InterfaceC2258x8.m11429a(new InterfaceC2240w8() { // from class: com.google.android.gms.internal.measurement.z8
                    @Override // com.google.android.gms.internal.measurement.InterfaceC2240w8
                    public final /* synthetic */ Object zza() {
                        return this.f9052a.m10002f(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e10) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String m10002f(String str) {
        return C1966h8.m10651a(((Context) C6866n.m28866l(this.f8258a)).getContentResolver(), str, null);
    }

    public C1834a9(Context context) {
        this.f8260c = false;
        this.f8258a = context;
        this.f8259b = new C2276y8(this, null);
    }
}
