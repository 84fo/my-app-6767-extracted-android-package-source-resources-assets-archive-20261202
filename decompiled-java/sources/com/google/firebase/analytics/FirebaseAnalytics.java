package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import bg.C1234g;
import com.google.android.gms.internal.measurement.C1997j2;
import com.google.android.gms.internal.measurement.C2289z3;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p219jf.C6874a;
import p329o9.C9177s;
import p331ob.InterfaceC9582wa;
import p457tb.C11296m;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b */
    public static volatile FirebaseAnalytics f11231b;

    /* JADX INFO: renamed from: a */
    public final C2289z3 f11232a;

    /* JADX INFO: renamed from: com.google.firebase.analytics.FirebaseAnalytics$a */
    public enum EnumC2840a {
        GRANTED,
        DENIED
    }

    /* JADX INFO: renamed from: com.google.firebase.analytics.FirebaseAnalytics$b */
    public enum EnumC2841b {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    public FirebaseAnalytics(C2289z3 c2289z3) {
        C9177s.m37507l(c2289z3);
        this.f11232a = c2289z3;
    }

    @NonNull
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f11231b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f11231b == null) {
                        f11231b = new FirebaseAnalytics(C2289z3.m11458r(context, null));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f11231b;
    }

    @Keep
    public static InterfaceC9582wa getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C2289z3 c2289z3M11458r = C2289z3.m11458r(context, bundle);
        if (c2289z3M11458r == null) {
            return null;
        }
        return new C6874a(c2289z3M11458r);
    }

    /* JADX INFO: renamed from: a */
    public void m14740a(boolean z10) {
        this.f11232a.m11463E(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: b */
    public void m14741b(@NonNull Map<EnumC2841b, EnumC2840a> map) {
        Bundle bundle = new Bundle();
        EnumC2840a enumC2840a = map.get(EnumC2841b.AD_STORAGE);
        if (enumC2840a != null) {
            int iOrdinal = enumC2840a.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        EnumC2840a enumC2840a2 = map.get(EnumC2841b.ANALYTICS_STORAGE);
        if (enumC2840a2 != null) {
            int iOrdinal2 = enumC2840a2.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        EnumC2840a enumC2840a3 = map.get(EnumC2841b.AD_USER_DATA);
        if (enumC2840a3 != null) {
            int iOrdinal3 = enumC2840a3.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        EnumC2840a enumC2840a4 = map.get(EnumC2841b.AD_PERSONALIZATION);
        if (enumC2840a4 != null) {
            int iOrdinal4 = enumC2840a4.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        this.f11232a.m11464F(bundle);
    }

    @NonNull
    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) C11296m.m44268b(C1234g.m6678p().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        } catch (ExecutionException e11) {
            throw new IllegalStateException(e11.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(@NonNull Activity activity, String str, String str2) {
        this.f11232a.m11462D(C1997j2.m10681a(activity), str, str2);
    }
}
