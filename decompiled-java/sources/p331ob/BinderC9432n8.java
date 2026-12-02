package p331ob;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.C1843b;
import com.google.android.gms.internal.measurement.C1870c7;
import com.google.android.gms.internal.measurement.C1883d1;
import com.google.android.gms.internal.measurement.C1884d2;
import com.google.android.gms.internal.measurement.C1889d7;
import com.google.android.gms.internal.measurement.C2243wb;
import com.google.android.gms.internal.measurement.C2292z6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p242k9.C7054j;
import p242k9.C7056k;
import p329o9.C9177s;
import p501v9.C12010p;

/* JADX INFO: renamed from: ob.n8 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC9432n8 extends AbstractBinderC9328h5 {

    /* JADX INFO: renamed from: a */
    public final C9570ve f35711a;

    /* JADX INFO: renamed from: b */
    public Boolean f35712b;

    /* JADX INFO: renamed from: c */
    public String f35713c;

    public BinderC9432n8(C9570ve c9570ve, String str) {
        C9177s.m37507l(c9570ve);
        this.f35711a = c9570ve;
        this.f35713c = null;
    }

    /* JADX INFO: renamed from: A2 */
    public final void m38069A2(C9340i0 c9340i0, C9338hf c9338hf) {
        C9570ve c9570ve = this.f35711a;
        c9570ve.m38317E();
        c9570ve.m38362k(c9340i0, c9338hf);
    }

    /* JADX INFO: renamed from: B2 */
    public final void m38070B2(C9338hf c9338hf, boolean z10) {
        C9177s.m37507l(c9338hf);
        String str = c9338hf.f35475f;
        C9177s.m37501f(str);
        m38071C2(str, false);
        this.f35711a.m38333N0().m37790o(c9338hf.f35476g);
    }

    /* JADX INFO: renamed from: C2 */
    public final void m38071C2(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            this.f35711a.mo38001a().m37621o().m38561a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z10) {
            try {
                if (this.f35712b == null) {
                    boolean z11 = true;
                    if (!"com.google.android.gms".equals(this.f35713c)) {
                        C9570ve c9570ve = this.f35711a;
                        if (!C12010p.m46568a(c9570ve.mo38004d(), Binder.getCallingUid()) && !C7056k.m29579a(c9570ve.mo38004d()).m29583c(Binder.getCallingUid())) {
                            z11 = false;
                        }
                    }
                    this.f35712b = Boolean.valueOf(z11);
                }
                if (this.f35712b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e10) {
                this.f35711a.mo38001a().m37621o().m38562b("Measurement Service called with invalid calling package. appId", C9227b6.m37616x(str));
                throw e10;
            }
        }
        if (this.f35713c == null && C7054j.m29577j(this.f35711a.mo38004d(), Binder.getCallingUid(), str)) {
            this.f35713c = str;
        }
        if (str.equals(this.f35713c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    /* JADX INFO: renamed from: D2 */
    public final void m38072D2(C9340i0 c9340i0, C9338hf c9338hf) {
        C9570ve c9570ve = this.f35711a;
        C9245c7 c9245c7M38316D0 = c9570ve.m38316D0();
        String str = c9338hf.f35475f;
        C1883d1 c1883d1 = TextUtils.isEmpty(str) ? null : (C1883d1) c9245c7M38316D0.f35082j.m47891d(str);
        if (c1883d1 == null) {
            this.f35711a.mo38001a().m37629w().m38562b("EES not loaded for", c9338hf.f35475f);
            m38069A2(c9340i0, c9338hf);
            return;
        }
        try {
            Map mapM37604Z = c9570ve.m38327K0().m37604Z(c9340i0.f35508g.m37816D3(), true);
            String str2 = c9340i0.f35507f;
            String strM38474a = C9580w8.m38474a(str2);
            if (strM38474a != null) {
                str2 = strM38474a;
            }
            if (c1883d1.m10178b(new C1843b(str2, c9340i0.f35510i, mapM37604Z))) {
                if (c1883d1.m10179c()) {
                    C9570ve c9570ve2 = this.f35711a;
                    c9570ve2.mo38001a().m37629w().m38562b("EES edited event", c9340i0.f35507f);
                    m38069A2(c9570ve2.m38327K0().m37605m(c1883d1.m10181e().m10084c()), c9338hf);
                } else {
                    m38069A2(c9340i0, c9338hf);
                }
                if (c1883d1.m10180d()) {
                    for (C1843b c1843b : c1883d1.m10181e().m10087f()) {
                        C9570ve c9570ve3 = this.f35711a;
                        c9570ve3.mo38001a().m37629w().m38562b("EES logging created event", c1843b.m10042b());
                        m38069A2(c9570ve3.m38327K0().m37605m(c1843b), c9338hf);
                    }
                    return;
                }
                return;
            }
        } catch (C1884d2 unused) {
            this.f35711a.mo38001a().m37621o().m38563c("EES error. appId, eventName", c9338hf.f35476g, c9340i0.f35507f);
        }
        this.f35711a.mo38001a().m37629w().m38562b("EES was not applied to event", c9340i0.f35507f);
        m38069A2(c9340i0, c9338hf);
    }

    /* JADX INFO: renamed from: E2 */
    public final C9340i0 m38073E2(C9340i0 c9340i0, C9338hf c9338hf) {
        C9306g0 c9306g0;
        if ("_cmp".equals(c9340i0.f35507f) && (c9306g0 = c9340i0.f35508g) != null && c9306g0.zze() != 0) {
            String strM37815C3 = c9306g0.m37815C3("_cis");
            if ("referrer broadcast".equals(strM37815C3) || "referrer API".equals(strM37815C3)) {
                this.f35711a.mo38001a().m37627u().m38562b("Event has been filtered ", c9340i0.toString());
                return new C9340i0("_cmpx", c9306g0, c9340i0.f35509h, c9340i0.f35510i);
            }
        }
        return c9340i0;
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: F1 */
    public final void mo37720F1(C9339i c9339i, C9338hf c9338hf) {
        C9177s.m37507l(c9339i);
        C9177s.m37507l(c9339i.f35498h);
        m38070B2(c9338hf, false);
        C9339i c9339i2 = new C9339i(c9339i);
        c9339i2.f35496f = c9338hf.f35475f;
        m38074F2(new RunnableC9482q7(this, c9339i2, c9338hf));
    }

    /* JADX INFO: renamed from: F2 */
    public final void m38074F2(Runnable runnable) {
        C9177s.m37507l(runnable);
        C9570ve c9570ve = this.f35711a;
        if (c9570ve.mo38002b().m37947p()) {
            runnable.run();
        } else {
            c9570ve.mo38002b().m37951t(runnable);
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: G */
    public final void mo37721G(C9236bf c9236bf, C9338hf c9338hf) {
        C9177s.m37507l(c9236bf);
        m38070B2(c9338hf, false);
        m38074F2(new RunnableC9263d8(this, c9236bf, c9338hf));
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: H */
    public final void mo37722H(final C9338hf c9338hf, final Bundle bundle, final InterfaceC9395l5 interfaceC9395l5) {
        m38070B2(c9338hf, false);
        final String str = (String) C9177s.m37507l(c9338hf.f35475f);
        this.f35711a.mo38002b().m37951t(new Runnable() { // from class: ob.h8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35438a.m38078v2(c9338hf, bundle, interfaceC9395l5, str);
            }
        });
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: H0 */
    public final void mo37723H0(C9338hf c9338hf) {
        m38070B2(c9338hf, false);
        m38074F2(new RunnableC9579w7(this, c9338hf));
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: I0 */
    public final void mo37724I0(final C9338hf c9338hf) {
        C9177s.m37501f(c9338hf.f35475f);
        C9177s.m37507l(c9338hf.f35493x);
        m38075s2(new Runnable() { // from class: ob.g8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35362a.m38077u2(c9338hf);
            }
        });
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: L */
    public final List mo37725L(String str, String str2, String str3) {
        m38071C2(str, true);
        try {
            return (List) this.f35711a.mo38002b().m37949r(new CallableC9563v7(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.f35711a.mo38001a().m37621o().m38562b("Failed to get conditional user properties as", e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: L1 */
    public final void mo37726L1(final Bundle bundle, final C9338hf c9338hf) {
        m38070B2(c9338hf, false);
        final String str = c9338hf.f35475f;
        C9177s.m37507l(str);
        m38074F2(new Runnable() { // from class: ob.l8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35638a.m38081y2(bundle, str, c9338hf);
            }
        });
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: O */
    public final void mo37727O(C9338hf c9338hf) {
        C9177s.m37501f(c9338hf.f35475f);
        C9177s.m37507l(c9338hf.f35493x);
        m38075s2(new RunnableC9611y7(this, c9338hf));
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: R */
    public final List mo37962R(C9338hf c9338hf, Bundle bundle) {
        m38070B2(c9338hf, false);
        C9177s.m37507l(c9338hf.f35475f);
        C9570ve c9570ve = this.f35711a;
        if (!c9570ve.m38312B0().m38036H(null, C9277e5.f35216Z0)) {
            try {
                return (List) this.f35711a.mo38002b().m37949r(new CallableC9297f8(this, c9338hf, bundle)).get();
            } catch (InterruptedException | ExecutionException e10) {
                this.f35711a.mo38001a().m37621o().m38563c("Failed to get trigger URIs. appId", C9227b6.m37616x(c9338hf.f35475f), e10);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) c9570ve.mo38002b().m37950s(new CallableC9280e8(this, c9338hf, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e11) {
            this.f35711a.mo38001a().m37621o().m38563c("Failed to get trigger URIs. appId", C9227b6.m37616x(c9338hf.f35475f), e11);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: V1 */
    public final byte[] mo37728V1(C9340i0 c9340i0, String str) {
        C9177s.m37501f(str);
        C9177s.m37507l(c9340i0);
        m38071C2(str, true);
        C9570ve c9570ve = this.f35711a;
        C9625z5 c9625z5M37628v = c9570ve.mo38001a().m37628v();
        C9545u5 c9545u5M38331M0 = c9570ve.m38331M0();
        String str2 = c9340i0.f35507f;
        c9625z5M37628v.m38562b("Log and bundle. event", c9545u5M38331M0.m38206a(str2));
        long jMo46536c = c9570ve.mo38005e().mo46536c() / 1000000;
        try {
            byte[] bArr = (byte[]) c9570ve.mo38002b().m37950s(new CallableC9246c8(this, c9340i0, str)).get();
            if (bArr == null) {
                c9570ve.mo38001a().m37621o().m38562b("Log and bundle returned null. appId", C9227b6.m37616x(str));
                bArr = new byte[0];
            }
            c9570ve.mo38001a().m37628v().m38564d("Log and bundle processed. event, size, time_ms", c9570ve.m38331M0().m38206a(str2), Integer.valueOf(bArr.length), Long.valueOf((c9570ve.mo38005e().mo46536c() / 1000000) - jMo46536c));
            return bArr;
        } catch (InterruptedException e10) {
            e = e10;
            C9570ve c9570ve2 = this.f35711a;
            c9570ve2.mo38001a().m37621o().m38564d("Failed to log and bundle. appId, event, error", C9227b6.m37616x(str), c9570ve2.m38331M0().m38206a(c9340i0.f35507f), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            C9570ve c9570ve3 = this.f35711a;
            c9570ve3.mo38001a().m37621o().m38564d("Failed to log and bundle. appId, event, error", C9227b6.m37616x(str), c9570ve3.m38331M0().m38206a(c9340i0.f35507f), e);
            return null;
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: X0 */
    public final void mo37963X0(C9340i0 c9340i0, String str, String str2) {
        C9177s.m37507l(c9340i0);
        C9177s.m37501f(str);
        m38071C2(str, true);
        m38074F2(new RunnableC9229b8(this, c9340i0, str));
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: Y */
    public final C9457p mo37729Y(C9338hf c9338hf) {
        m38070B2(c9338hf, false);
        C9177s.m37501f(c9338hf.f35475f);
        try {
            return (C9457p) this.f35711a.mo38002b().m37950s(new CallableC9627z7(this, c9338hf)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            this.f35711a.mo38001a().m37621o().m38563c("Failed to get consent. appId", C9227b6.m37616x(c9338hf.f35475f), e10);
            return new C9457p(null);
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: Y0 */
    public final String mo37730Y0(C9338hf c9338hf) {
        m38070B2(c9338hf, false);
        return this.f35711a.m38373p0(c9338hf);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: a0 */
    public final void mo37964a0(C9339i c9339i) {
        C9177s.m37507l(c9339i);
        C9177s.m37507l(c9339i.f35498h);
        C9177s.m37501f(c9339i.f35496f);
        m38071C2(c9339i.f35496f, true);
        m38074F2(new RunnableC9499r7(this, new C9339i(c9339i)));
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: d0 */
    public final void mo37731d0(final C9338hf c9338hf, final C9305g c9305g) {
        m38070B2(c9338hf, false);
        m38074F2(new Runnable() { // from class: ob.k8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35577a.m38080x2(c9338hf, c9305g);
            }
        });
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: d1 */
    public final void mo37732d1(long j10, String str, String str2, String str3) {
        m38074F2(new RunnableC9465p7(this, str2, str3, str, j10));
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: i0 */
    public final void mo37733i0(C9338hf c9338hf) {
        m38070B2(c9338hf, false);
        m38074F2(new RunnableC9431n7(this, c9338hf));
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: l1 */
    public final List mo37734l1(String str, String str2, C9338hf c9338hf) {
        m38070B2(c9338hf, false);
        String str3 = c9338hf.f35475f;
        C9177s.m37507l(str3);
        try {
            return (List) this.f35711a.mo38002b().m37949r(new CallableC9547u7(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.f35711a.mo38001a().m37621o().m38562b("Failed to get conditional user properties", e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: o */
    public final List mo37735o(String str, String str2, String str3, boolean z10) {
        m38071C2(str, true);
        try {
            List<C9270df> list = (List) this.f35711a.mo38002b().m37949r(new CallableC9531t7(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C9270df c9270df : list) {
                if (z10 || !C9304ff.m37748N(c9270df.f35142c)) {
                    arrayList.add(new C9236bf(c9270df));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.f35711a.mo38001a().m37621o().m38563c("Failed to get user properties as. appId", C9227b6.m37616x(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            this.f35711a.mo38001a().m37621o().m38563c("Failed to get user properties as. appId", C9227b6.m37616x(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: p2 */
    public final List mo37965p2(C9338hf c9338hf, boolean z10) {
        m38070B2(c9338hf, false);
        String str = c9338hf.f35475f;
        C9177s.m37507l(str);
        try {
            List<C9270df> list = (List) this.f35711a.mo38002b().m37949r(new CallableC9414m7(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C9270df c9270df : list) {
                if (z10 || !C9304ff.m37748N(c9270df.f35142c)) {
                    arrayList.add(new C9236bf(c9270df));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.f35711a.mo38001a().m37621o().m38563c("Failed to get user properties. appId", C9227b6.m37616x(c9338hf.f35475f), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            this.f35711a.mo38001a().m37621o().m38563c("Failed to get user properties. appId", C9227b6.m37616x(c9338hf.f35475f), e);
            return null;
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: q */
    public final void mo37736q(C9338hf c9338hf) {
        m38070B2(c9338hf, false);
        m38074F2(new RunnableC9448o7(this, c9338hf));
    }

    /* JADX INFO: renamed from: s2 */
    public final void m38075s2(Runnable runnable) {
        C9177s.m37507l(runnable);
        C9570ve c9570ve = this.f35711a;
        if (c9570ve.mo38002b().m37947p()) {
            runnable.run();
        } else {
            c9570ve.mo38002b().m37953v(runnable);
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: t0 */
    public final void mo37737t0(final C9338hf c9338hf) {
        C9177s.m37501f(c9338hf.f35475f);
        C9177s.m37507l(c9338hf.f35493x);
        m38075s2(new Runnable() { // from class: ob.m8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35673a.m38076t2(c9338hf);
            }
        });
    }

    /* JADX INFO: renamed from: t2 */
    public final /* synthetic */ void m38076t2(C9338hf c9338hf) {
        C9570ve c9570ve = this.f35711a;
        c9570ve.m38317E();
        c9570ve.m38337P0(c9338hf);
    }

    /* JADX INFO: renamed from: u2 */
    public final /* synthetic */ void m38077u2(C9338hf c9338hf) {
        C9570ve c9570ve = this.f35711a;
        c9570ve.m38317E();
        c9570ve.m38338Q0(c9338hf);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: v */
    public final void mo37738v(C9338hf c9338hf) {
        String str = c9338hf.f35475f;
        C9177s.m37501f(str);
        m38071C2(str, false);
        m38074F2(new RunnableC9595x7(this, c9338hf));
    }

    /* JADX INFO: renamed from: v2 */
    public final /* synthetic */ void m38078v2(C9338hf c9338hf, Bundle bundle, InterfaceC9395l5 interfaceC9395l5, String str) {
        C9570ve c9570ve = this.f35711a;
        c9570ve.m38317E();
        try {
            interfaceC9395l5.mo37971D0(c9570ve.m38375q0(c9338hf, bundle));
        } catch (RemoteException e10) {
            this.f35711a.mo38001a().m37621o().m38563c("Failed to return trigger URIs for app", str, e10);
        }
    }

    /* JADX INFO: renamed from: w2 */
    public final /* synthetic */ void m38079w2(String str, C9252ce c9252ce, InterfaceC9446o5 interfaceC9446o5) {
        C9570ve c9570ve = this.f35711a;
        c9570ve.m38317E();
        c9570ve.mo38002b().mo37719h();
        c9570ve.m38335O0();
        List<C9618ye> listM38451o = c9570ve.m38319F0().m38451o(str, c9252ce, ((Integer) C9277e5.f35167B.m37699b(null)).intValue());
        ArrayList arrayList = new ArrayList();
        for (C9618ye c9618ye : listM38451o) {
            if (c9570ve.m38380t(str, c9618ye.m38551e())) {
                int iM38555i = c9618ye.m38555i();
                if (iM38555i > 0) {
                    if (iM38555i <= ((Integer) C9277e5.f35279z.m37699b(null)).intValue()) {
                        if (c9570ve.mo38005e().mo46534a() >= c9618ye.m38554h() + Math.min(((Long) C9277e5.f35275x.m37699b(null)).longValue() * (1 << (iM38555i - 1)), ((Long) C9277e5.f35277y.m37699b(null)).longValue())) {
                        }
                    }
                    c9570ve.mo38001a().m37629w().m38564d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(c9618ye.m38549c()), Long.valueOf(c9618ye.m38554h()));
                }
                C9218ae c9218aeM38548b = c9618ye.m38548b();
                try {
                    C2292z6 c2292z6 = (C2292z6) C9219af.m37578W(C1870c7.m10099M(), c9218aeM38548b.f35009g);
                    for (int i10 = 0; i10 < c2292z6.m11509B(); i10++) {
                        C1889d7 c1889d7 = (C1889d7) c2292z6.m11510C(i10).m10788q();
                        c1889d7.m10286r1(c9570ve.mo38005e().mo46534a());
                        c2292z6.m11511D(i10, c1889d7);
                    }
                    c9218aeM38548b.f35009g = ((C1870c7) c2292z6.m10620v()).m11295d();
                    if (Log.isLoggable(c9570ve.mo38001a().m37631z(), 2)) {
                        c9218aeM38548b.f35014l = c9570ve.m38327K0().m37595K((C1870c7) c2292z6.m10620v());
                    }
                    arrayList.add(c9218aeM38548b);
                } catch (C2243wb unused) {
                    c9570ve.mo38001a().m37624r().m38562b("Failed to parse queued batch. appId", str);
                }
            } else {
                c9570ve.mo38001a().m37629w().m38564d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(c9618ye.m38549c()), c9618ye.m38551e());
            }
        }
        C9286ee c9286ee = new C9286ee(arrayList);
        try {
            interfaceC9446o5.mo38060H1(c9286ee);
            this.f35711a.mo38001a().m37629w().m38563c("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(c9286ee.f35309f.size()));
        } catch (RemoteException e10) {
            this.f35711a.mo38001a().m37621o().m38563c("[sgtm] Failed to return upload batches for app", str, e10);
        }
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: x1 */
    public final List mo37739x1(String str, String str2, boolean z10, C9338hf c9338hf) {
        m38070B2(c9338hf, false);
        String str3 = c9338hf.f35475f;
        C9177s.m37507l(str3);
        try {
            List<C9270df> list = (List) this.f35711a.mo38002b().m37949r(new CallableC9515s7(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C9270df c9270df : list) {
                if (z10 || !C9304ff.m37748N(c9270df.f35142c)) {
                    arrayList.add(new C9236bf(c9270df));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.f35711a.mo38001a().m37621o().m38563c("Failed to query user properties. appId", C9227b6.m37616x(c9338hf.f35475f), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            this.f35711a.mo38001a().m37621o().m38563c("Failed to query user properties. appId", C9227b6.m37616x(c9338hf.f35475f), e);
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: renamed from: x2 */
    public final /* synthetic */ void m38080x2(C9338hf c9338hf, C9305g c9305g) {
        C9570ve c9570ve = this.f35711a;
        c9570ve.m38317E();
        c9570ve.m38377r0((String) C9177s.m37507l(c9338hf.f35475f), c9305g);
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: y */
    public final void mo37740y(C9338hf c9338hf, final C9252ce c9252ce, final InterfaceC9446o5 interfaceC9446o5) {
        m38070B2(c9338hf, false);
        final String str = (String) C9177s.m37507l(c9338hf.f35475f);
        this.f35711a.mo38002b().m37951t(new Runnable() { // from class: ob.i8
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35519a.m38079w2(str, c9252ce, interfaceC9446o5);
            }
        });
    }

    @Override // p331ob.InterfaceC9345i5
    /* JADX INFO: renamed from: y1 */
    public final void mo37741y1(C9340i0 c9340i0, C9338hf c9338hf) {
        C9177s.m37507l(c9340i0);
        m38070B2(c9338hf, false);
        m38074F2(new RunnableC9212a8(this, c9340i0, c9338hf));
    }

    /* JADX INFO: renamed from: y2 */
    public final /* synthetic */ void m38081y2(Bundle bundle, String str, C9338hf c9338hf) {
        C9570ve c9570ve = this.f35711a;
        boolean zM38036H = c9570ve.m38312B0().m38036H(null, C9277e5.f35210W0);
        if (bundle.isEmpty() && zM38036H) {
            C9571w c9571wM38319F0 = this.f35711a.m38319F0();
            c9571wM38319F0.mo37719h();
            c9571wM38319F0.m37847j();
            try {
                c9571wM38319F0.m38463u0().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e10) {
                c9571wM38319F0.f35744a.mo38001a().m37621o().m38562b("Error clearing default event params", e10);
                return;
            }
        }
        C9571w c9571wM38319F1 = c9570ve.m38319F0();
        c9571wM38319F1.mo37719h();
        c9571wM38319F1.m37847j();
        byte[] bArrM11295d = c9571wM38319F1.f36236b.m38327K0().m37594J(new C9255d0(c9571wM38319F1.f35744a, BuildConfig.FLAVOR, str, "dep", 0L, 0L, bundle)).m11295d();
        C9397l7 c9397l7 = c9571wM38319F1.f35744a;
        c9397l7.mo38001a().m37629w().m38563c("Saving default event parameters, appId, data size", str, Integer.valueOf(bArrM11295d.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrM11295d);
        try {
            if (c9571wM38319F1.m38463u0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c9397l7.mo38001a().m37621o().m38562b("Failed to insert default event parameters (got -1). appId", C9227b6.m37616x(str));
            }
        } catch (SQLiteException e11) {
            c9571wM38319F1.f35744a.mo38001a().m37621o().m38563c("Error storing default event parameters. appId", C9227b6.m37616x(str), e11);
        }
        C9570ve c9570ve2 = this.f35711a;
        C9571w c9571wM38319F2 = c9570ve2.m38319F0();
        long j10 = c9338hf.f35473I;
        if (c9571wM38319F2.m38419H(str, j10)) {
            c9570ve2.m38319F0().m38421I(str, Long.valueOf(j10), null, bundle);
        }
    }

    /* JADX INFO: renamed from: z2 */
    public final /* synthetic */ C9570ve m38082z2() {
        return this.f35711a;
    }
}
