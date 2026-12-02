package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.AbstractBinderC2179t1;
import com.google.android.gms.internal.measurement.C1960h2;
import com.google.android.gms.internal.measurement.C1997j2;
import com.google.android.gms.internal.measurement.InterfaceC1827a2;
import com.google.android.gms.internal.measurement.InterfaceC1903e2;
import com.google.android.gms.internal.measurement.InterfaceC1941g2;
import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import java.util.Map;
import p329o9.C9177s;
import p331ob.C9304ff;
import p331ob.C9306g0;
import p331ob.C9321gf;
import p331ob.C9340i0;
import p331ob.C9350ia;
import p331ob.C9397l7;
import p331ob.C9455oe;
import p331ob.C9566va;
import p331ob.InterfaceC9213a9;
import p331ob.RunnableC9347i7;
import p331ob.RunnableC9349i9;
import p331ob.RunnableC9364j8;
import p331ob.RunnableC9382k9;
import p331ob.RunnableC9383ka;
import p331ob.RunnableC9399l9;
import p331ob.RunnableC9418mb;
import p331ob.RunnableC9419mc;
import p331ob.RunnableC9581w9;
import p519w1.C12396a;
import p617z9.BinderC13763b;
import p617z9.InterfaceC13762a;

/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends AbstractBinderC2179t1 {

    /* JADX INFO: renamed from: a */
    public C9397l7 f9642a = null;

    /* JADX INFO: renamed from: b */
    public final Map f9643b = new C12396a();

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void beginAdUnitExposure(@NonNull String str, long j10) {
        m12255s2();
        this.f9642a.m37998M().m37689i(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        m12255s2();
        this.f9642a.m37987B().m38252O(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void clearMeasurementEnabled(long j10) {
        m12255s2();
        this.f9642a.m37987B().m38277n0(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void endAdUnitExposure(@NonNull String str, long j10) {
        m12255s2();
        this.f9642a.m37998M().m37690j(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void generateEventId(InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        long jM37793p0 = this.f9642a.m37988C().m37793p0();
        m12255s2();
        this.f9642a.m37988C().m37780b0(interfaceC2251x1, jM37793p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getAppInstanceId(InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        this.f9642a.mo38002b().m37951t(new RunnableC9347i7(this, interfaceC2251x1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getCachedAppInstanceId(InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        m12256t2(interfaceC2251x1, this.f9642a.m37987B().m38241D());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getConditionalUserProperties(String str, String str2, InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        this.f9642a.mo38002b().m37951t(new RunnableC9418mb(this, interfaceC2251x1, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getCurrentScreenClass(InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        m12256t2(interfaceC2251x1, this.f9642a.m37987B().m38255R());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getCurrentScreenName(InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        m12256t2(interfaceC2251x1, this.f9642a.m37987B().m38254Q());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getGmpAppId(InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        m12256t2(interfaceC2251x1, this.f9642a.m37987B().m38256S());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getMaxUserProperties(String str, InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        this.f9642a.m37987B().m38249L(str);
        m12255s2();
        this.f9642a.m37988C().m37781c0(interfaceC2251x1, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getSessionId(InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        C9566va c9566vaM37987B = this.f9642a.m37987B();
        c9566vaM37987B.f35744a.mo38002b().m37951t(new RunnableC9581w9(c9566vaM37987B, interfaceC2251x1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getTestFlag(InterfaceC2251x1 interfaceC2251x1, int i10) {
        m12255s2();
        if (i10 == 0) {
            this.f9642a.m37988C().m37779a0(interfaceC2251x1, this.f9642a.m37987B().m38273j0());
            return;
        }
        if (i10 == 1) {
            this.f9642a.m37988C().m37780b0(interfaceC2251x1, this.f9642a.m37987B().m38274k0().longValue());
            return;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                this.f9642a.m37988C().m37781c0(interfaceC2251x1, this.f9642a.m37987B().m38275l0().intValue());
                return;
            } else {
                if (i10 != 4) {
                    return;
                }
                this.f9642a.m37988C().m37783e0(interfaceC2251x1, this.f9642a.m37987B().m38272i0().booleanValue());
                return;
            }
        }
        C9304ff c9304ffM37988C = this.f9642a.m37988C();
        double dDoubleValue = this.f9642a.m37987B().m38276m0().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            c9304ffM37988C.f35744a.mo38001a().m37624r().m38562b("Error returning double value to wrapper", e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void getUserProperties(String str, String str2, boolean z10, InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        this.f9642a.mo38002b().m37951t(new RunnableC9382k9(this, interfaceC2251x1, str, str2, z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void initForTests(@NonNull Map map) {
        m12255s2();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void initialize(InterfaceC13762a interfaceC13762a, C1960h2 c1960h2, long j10) {
        C9397l7 c9397l7 = this.f9642a;
        if (c9397l7 == null) {
            this.f9642a = C9397l7.m37980O((Context) C9177s.m37507l((Context) BinderC13763b.m52295t2(interfaceC13762a)), c1960h2, Long.valueOf(j10));
        } else {
            c9397l7.mo38001a().m37624r().m38561a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void isDataCollectionEnabled(InterfaceC2251x1 interfaceC2251x1) {
        m12255s2();
        this.f9642a.mo38002b().m37951t(new RunnableC9419mc(this, interfaceC2251x1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z10, boolean z11, long j10) {
        m12255s2();
        this.f9642a.m37987B().m38282q(str, str2, bundle, z10, z11, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC2251x1 interfaceC2251x1, long j10) {
        m12255s2();
        C9177s.m37501f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", Payload.TYPE_APP);
        this.f9642a.mo38002b().m37951t(new RunnableC9364j8(this, interfaceC2251x1, new C9340i0(str2, new C9306g0(bundle), Payload.TYPE_APP, j10), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void logHealthData(int i10, @NonNull String str, @NonNull InterfaceC13762a interfaceC13762a, @NonNull InterfaceC13762a interfaceC13762a2, @NonNull InterfaceC13762a interfaceC13762a3) {
        m12255s2();
        this.f9642a.mo38001a().m37630y(i10, true, false, str, interfaceC13762a == null ? null : BinderC13763b.m52295t2(interfaceC13762a), interfaceC13762a2 == null ? null : BinderC13763b.m52295t2(interfaceC13762a2), interfaceC13762a3 != null ? BinderC13763b.m52295t2(interfaceC13762a3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityCreated(@NonNull InterfaceC13762a interfaceC13762a, @NonNull Bundle bundle, long j10) {
        m12255s2();
        onActivityCreatedByScionActivityInfo(C1997j2.m10681a((Activity) C9177s.m37507l((Activity) BinderC13763b.m52295t2(interfaceC13762a))), bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityCreatedByScionActivityInfo(C1997j2 c1997j2, Bundle bundle, long j10) {
        m12255s2();
        C9350ia c9350ia = this.f9642a.m37987B().f36026c;
        if (c9350ia != null) {
            this.f9642a.m37987B().m38271h0();
            c9350ia.mo37834e(c1997j2, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityDestroyed(@NonNull InterfaceC13762a interfaceC13762a, long j10) {
        m12255s2();
        onActivityDestroyedByScionActivityInfo(C1997j2.m10681a((Activity) C9177s.m37507l((Activity) BinderC13763b.m52295t2(interfaceC13762a))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityDestroyedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        m12255s2();
        C9350ia c9350ia = this.f9642a.m37987B().f36026c;
        if (c9350ia != null) {
            this.f9642a.m37987B().m38271h0();
            c9350ia.mo37831b(c1997j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityPaused(@NonNull InterfaceC13762a interfaceC13762a, long j10) {
        m12255s2();
        onActivityPausedByScionActivityInfo(C1997j2.m10681a((Activity) C9177s.m37507l((Activity) BinderC13763b.m52295t2(interfaceC13762a))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityPausedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        m12255s2();
        C9350ia c9350ia = this.f9642a.m37987B().f36026c;
        if (c9350ia != null) {
            this.f9642a.m37987B().m38271h0();
            c9350ia.mo37830a(c1997j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityResumed(@NonNull InterfaceC13762a interfaceC13762a, long j10) {
        m12255s2();
        onActivityResumedByScionActivityInfo(C1997j2.m10681a((Activity) C9177s.m37507l((Activity) BinderC13763b.m52295t2(interfaceC13762a))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityResumedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        m12255s2();
        C9350ia c9350ia = this.f9642a.m37987B().f36026c;
        if (c9350ia != null) {
            this.f9642a.m37987B().m38271h0();
            c9350ia.mo37833d(c1997j2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivitySaveInstanceState(InterfaceC13762a interfaceC13762a, InterfaceC2251x1 interfaceC2251x1, long j10) {
        m12255s2();
        onActivitySaveInstanceStateByScionActivityInfo(C1997j2.m10681a((Activity) C9177s.m37507l((Activity) BinderC13763b.m52295t2(interfaceC13762a))), interfaceC2251x1, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivitySaveInstanceStateByScionActivityInfo(C1997j2 c1997j2, InterfaceC2251x1 interfaceC2251x1, long j10) {
        m12255s2();
        C9350ia c9350ia = this.f9642a.m37987B().f36026c;
        Bundle bundle = new Bundle();
        if (c9350ia != null) {
            this.f9642a.m37987B().m38271h0();
            c9350ia.mo37832c(c1997j2, bundle);
        }
        try {
            interfaceC2251x1.mo11129l(bundle);
        } catch (RemoteException e10) {
            this.f9642a.mo38001a().m37624r().m38562b("Error returning bundle value to wrapper", e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityStarted(@NonNull InterfaceC13762a interfaceC13762a, long j10) {
        m12255s2();
        onActivityStartedByScionActivityInfo(C1997j2.m10681a((Activity) C9177s.m37507l((Activity) BinderC13763b.m52295t2(interfaceC13762a))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityStartedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        m12255s2();
        if (this.f9642a.m37987B().f36026c != null) {
            this.f9642a.m37987B().m38271h0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityStopped(@NonNull InterfaceC13762a interfaceC13762a, long j10) {
        m12255s2();
        onActivityStoppedByScionActivityInfo(C1997j2.m10681a((Activity) C9177s.m37507l((Activity) BinderC13763b.m52295t2(interfaceC13762a))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void onActivityStoppedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        m12255s2();
        if (this.f9642a.m37987B().f36026c != null) {
            this.f9642a.m37987B().m38271h0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void performAction(Bundle bundle, InterfaceC2251x1 interfaceC2251x1, long j10) {
        m12255s2();
        interfaceC2251x1.mo11129l(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void registerOnMeasurementEventListener(InterfaceC1903e2 interfaceC1903e2) {
        InterfaceC9213a9 c9321gf;
        m12255s2();
        Map map = this.f9643b;
        synchronized (map) {
            try {
                c9321gf = (InterfaceC9213a9) map.get(Integer.valueOf(interfaceC1903e2.zzf()));
                if (c9321gf == null) {
                    c9321gf = new C9321gf(this, interfaceC1903e2);
                    map.put(Integer.valueOf(interfaceC1903e2.zzf()), c9321gf);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f9642a.m37987B().m38247J(c9321gf);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void resetAnalyticsData(long j10) {
        m12255s2();
        this.f9642a.m37987B().m38244G(j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void retrieveAndUploadBatches(final InterfaceC1827a2 interfaceC1827a2) {
        m12255s2();
        this.f9642a.m37987B().m38285r0(new Runnable() { // from class: ob.nd
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    interfaceC1827a2.zze();
                } catch (RemoteException e10) {
                    ((C9397l7) C9177s.m37507l(this.f35727a.f9642a)).mo38001a().m37624r().m38562b("Failed to call IDynamiteUploadBatchesCallback", e10);
                }
            }
        });
    }

    /* JADX INFO: renamed from: s2 */
    public final void m12255s2() {
        if (this.f9642a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j10) {
        m12255s2();
        if (bundle == null) {
            this.f9642a.mo38001a().m37621o().m38561a("Conditional user property must not be null");
        } else {
            this.f9642a.m37987B().m38251N(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setConsent(@NonNull Bundle bundle, long j10) {
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setConsentThirdParty(@NonNull Bundle bundle, long j10) {
        m12255s2();
        this.f9642a.m37987B().m38279o0(bundle, -20, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setCurrentScreen(@NonNull InterfaceC13762a interfaceC13762a, @NonNull String str, @NonNull String str2, long j10) {
        m12255s2();
        setCurrentScreenByScionActivityInfo(C1997j2.m10681a((Activity) C9177s.m37507l((Activity) BinderC13763b.m52295t2(interfaceC13762a))), str, str2, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setCurrentScreenByScionActivityInfo(C1997j2 c1997j2, String str, String str2, long j10) {
        m12255s2();
        this.f9642a.m37994I().m38102t(c1997j2, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setDataCollectionEnabled(boolean z10) {
        m12255s2();
        C9566va c9566vaM37987B = this.f9642a.m37987B();
        c9566vaM37987B.m37820j();
        c9566vaM37987B.f35744a.mo38002b().m37951t(new RunnableC9349i9(c9566vaM37987B, z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        m12255s2();
        final C9566va c9566vaM37987B = this.f9642a.m37987B();
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        c9566vaM37987B.f35744a.mo38002b().m37951t(new Runnable() { // from class: ob.qa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c9566vaM37987B.m38258U(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setEventInterceptor(InterfaceC1903e2 interfaceC1903e2) {
        m12255s2();
        C9455oe c9455oe = new C9455oe(this, interfaceC1903e2);
        if (this.f9642a.mo38002b().m37947p()) {
            this.f9642a.m37987B().m38246I(c9455oe);
        } else {
            this.f9642a.mo38002b().m37951t(new RunnableC9383ka(this, c9455oe));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setInstanceIdProvider(InterfaceC1941g2 interfaceC1941g2) {
        m12255s2();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setMeasurementEnabled(boolean z10, long j10) {
        m12255s2();
        this.f9642a.m37987B().m38277n0(Boolean.valueOf(z10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setMinimumSessionDuration(long j10) {
        m12255s2();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setSessionTimeoutDuration(long j10) {
        m12255s2();
        C9566va c9566vaM37987B = this.f9642a.m37987B();
        c9566vaM37987B.f35744a.mo38002b().m37951t(new RunnableC9399l9(c9566vaM37987B, j10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setSgtmDebugInfo(@NonNull Intent intent) {
        m12255s2();
        C9566va c9566vaM37987B = this.f9642a.m37987B();
        Uri data = intent.getData();
        if (data == null) {
            c9566vaM37987B.f35744a.mo38001a().m37627u().m38561a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            C9397l7 c9397l7 = c9566vaM37987B.f35744a;
            c9397l7.mo38001a().m37627u().m38561a("[sgtm] Preview Mode was not enabled.");
            c9397l7.m38018w().m38045Q(null);
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            C9397l7 c9397l8 = c9566vaM37987B.f35744a;
            c9397l8.mo38001a().m37627u().m38562b("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            c9397l8.m38018w().m38045Q(queryParameter2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setUserId(@NonNull final String str, long j10) {
        m12255s2();
        final C9566va c9566vaM37987B = this.f9642a.m37987B();
        if (str != null && TextUtils.isEmpty(str)) {
            c9566vaM37987B.f35744a.mo38001a().m37624r().m38561a("User ID must be non-empty or null");
        } else {
            c9566vaM37987B.f35744a.mo38002b().m37951t(new Runnable() { // from class: ob.ra
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C9397l7 c9397l7 = c9566vaM37987B.f35744a;
                    if (c9397l7.m37997L().m38128x(str)) {
                        c9397l7.m37997L().m38120p();
                    }
                }
            });
            c9566vaM37987B.m38299z(null, "_id", str, true, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull InterfaceC13762a interfaceC13762a, boolean z10, long j10) {
        m12255s2();
        this.f9642a.m37987B().m38299z(str, str2, BinderC13763b.m52295t2(interfaceC13762a), z10, j10);
    }

    /* JADX INFO: renamed from: t2 */
    public final void m12256t2(InterfaceC2251x1 interfaceC2251x1, String str) {
        m12255s2();
        this.f9642a.m37988C().m37779a0(interfaceC2251x1, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public void unregisterOnMeasurementEventListener(InterfaceC1903e2 interfaceC1903e2) {
        InterfaceC9213a9 c9321gf;
        m12255s2();
        Map map = this.f9643b;
        synchronized (map) {
            c9321gf = (InterfaceC9213a9) map.remove(Integer.valueOf(interfaceC1903e2.zzf()));
        }
        if (c9321gf == null) {
            c9321gf = new C9321gf(this, interfaceC1903e2);
        }
        this.f9642a.m37987B().m38248K(c9321gf);
    }
}
