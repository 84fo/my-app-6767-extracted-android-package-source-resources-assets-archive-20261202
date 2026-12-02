package p331ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.InterfaceC2251x1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p329o9.C9177s;
import p361p9.AbstractC9975a;
import p473u9.C11675a;

/* JADX INFO: renamed from: ob.yc */
/* JADX INFO: loaded from: classes.dex */
public final class C9616yc extends AbstractC9311g5 {

    /* JADX INFO: renamed from: c */
    public final ServiceConnectionC9520sc f36187c;

    /* JADX INFO: renamed from: d */
    public InterfaceC9345i5 f36188d;

    /* JADX INFO: renamed from: e */
    public volatile Boolean f36189e;

    /* JADX INFO: renamed from: f */
    public final AbstractC9619z f36190f;

    /* JADX INFO: renamed from: g */
    public ScheduledExecutorService f36191g;

    /* JADX INFO: renamed from: h */
    public final C9553ud f36192h;

    /* JADX INFO: renamed from: i */
    public final List f36193i;

    /* JADX INFO: renamed from: j */
    public final AbstractC9619z f36194j;

    public C9616yc(C9397l7 c9397l7) {
        super(c9397l7);
        this.f36193i = new ArrayList();
        this.f36192h = new C9553ud(c9397l7.mo38005e());
        this.f36187c = new ServiceConnectionC9520sc(this);
        this.f36190f = new C9615yb(this, c9397l7);
        this.f36194j = new C9250cc(this, c9397l7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void m38501J() {
        mo37719h();
        this.f36192h.m38214a();
        this.f35744a.m38018w();
        this.f36190f.m38556b(((Long) C9277e5.f35215Z.m37699b(null)).longValue());
    }

    /* JADX INFO: renamed from: A */
    public final void m38492A() {
        mo37719h();
        m37820j();
        ServiceConnectionC9520sc serviceConnectionC9520sc = this.f36187c;
        serviceConnectionC9520sc.m38186b();
        try {
            C11675a.m45254b().m45259c(this.f35744a.mo38004d(), serviceConnectionC9520sc);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f36188d = null;
    }

    /* JADX INFO: renamed from: B */
    public final void m38493B(InterfaceC2251x1 interfaceC2251x1, C9340i0 c9340i0, String str) {
        mo37719h();
        m37820j();
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.m37988C().m37776X(12451000) == 0) {
            m38510T(new RunnableC9233bc(this, c9340i0, str, interfaceC2251x1));
        } else {
            c9397l7.mo38001a().m37624r().m38561a("Not bundling data. Service unavailable or out of date");
            c9397l7.m37988C().m37782d0(interfaceC2251x1, new byte[0]);
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m38494C() {
        mo37719h();
        m37820j();
        return !m38539y() || this.f35744a.m37988C().m37775W() >= ((Integer) C9277e5.f35186K0.m37699b(null)).intValue();
    }

    /* JADX INFO: renamed from: D */
    public final boolean m38495D() {
        mo37719h();
        m37820j();
        return !m38539y() || this.f35744a.m37988C().m37775W() >= 241200;
    }

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m38496E() {
        InterfaceC9345i5 interfaceC9345i5 = this.f36188d;
        if (interfaceC9345i5 == null) {
            this.f35744a.mo38001a().m37621o().m38561a("Failed to send storage consent settings to service");
            return;
        }
        try {
            C9338hf c9338hfM38512V = m38512V(false);
            C9177s.m37507l(c9338hfM38512V);
            interfaceC9345i5.mo37737t0(c9338hfM38512V);
            m38501J();
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Failed to send storage consent settings to the service", e10);
        }
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m38497F() {
        InterfaceC9345i5 interfaceC9345i5 = this.f36188d;
        if (interfaceC9345i5 == null) {
            this.f35744a.mo38001a().m37621o().m38561a("Failed to send Dma consent settings to service");
            return;
        }
        try {
            C9338hf c9338hfM38512V = m38512V(false);
            C9177s.m37507l(c9338hfM38512V);
            interfaceC9345i5.mo37724I0(c9338hfM38512V);
            m38501J();
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Failed to send Dma consent settings to the service", e10);
        }
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m38498G(AtomicReference atomicReference, C9338hf c9338hf, Bundle bundle) {
        synchronized (atomicReference) {
            try {
                InterfaceC9345i5 interfaceC9345i5 = this.f36188d;
                if (interfaceC9345i5 == null) {
                    this.f35744a.mo38001a().m37621o().m38561a("Failed to request trigger URIs; not connected to service");
                    return;
                }
                C9177s.m37507l(c9338hf);
                interfaceC9345i5.mo37722H(c9338hf, bundle, new BinderC9486qb(this, atomicReference));
                m38501J();
            } catch (RemoteException e10) {
                this.f35744a.mo38001a().m37621o().m38562b("Failed to request trigger URIs; remote exception", e10);
                atomicReference.notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m38499H(AtomicReference atomicReference, C9338hf c9338hf, C9252ce c9252ce) {
        synchronized (atomicReference) {
            try {
                InterfaceC9345i5 interfaceC9345i5 = this.f36188d;
                if (interfaceC9345i5 == null) {
                    this.f35744a.mo38001a().m37621o().m38561a("[sgtm] Failed to get upload batches; not connected to service");
                    return;
                }
                C9177s.m37507l(c9338hf);
                interfaceC9345i5.mo37740y(c9338hf, c9252ce, new BinderC9503rb(this, atomicReference));
                m38501J();
            } catch (RemoteException e10) {
                this.f35744a.mo38001a().m37621o().m38562b("[sgtm] Failed to get upload batches; remote exception", e10);
                atomicReference.notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m38500I(C9338hf c9338hf, C9305g c9305g) {
        InterfaceC9345i5 interfaceC9345i5 = this.f36188d;
        if (interfaceC9345i5 == null) {
            this.f35744a.mo38001a().m37621o().m38561a("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            interfaceC9345i5.mo37731d0(c9338hf, c9305g);
            m38501J();
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37621o().m38563c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(c9305g.f35349f), e10);
        }
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m38502K(ComponentName componentName) {
        mo37719h();
        if (this.f36188d != null) {
            this.f36188d = null;
            this.f35744a.mo38001a().m37629w().m38562b("Disconnected from device MeasurementService", componentName);
            mo37719h();
            m38537w();
        }
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ServiceConnectionC9520sc m38504M() {
        return this.f36187c;
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ InterfaceC9345i5 m38505N() {
        return this.f36188d;
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m38506O(InterfaceC9345i5 interfaceC9345i5) {
        this.f36188d = null;
    }

    /* JADX INFO: renamed from: P */
    public final /* synthetic */ ScheduledExecutorService m38507P() {
        return this.f36191g;
    }

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ void m38508Q(ScheduledExecutorService scheduledExecutorService) {
        this.f36191g = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m38509R() {
        this.f35744a.mo38003c();
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final void m38510T(Runnable runnable) {
        mo37719h();
        if (m38513W()) {
            runnable.run();
            return;
        }
        List list = this.f36193i;
        long size = list.size();
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.m38018w();
        if (size >= 1000) {
            c9397l7.mo38001a().m37621o().m38561a("Discarding data. Max runnable queue size reached");
            return;
        }
        list.add(runnable);
        this.f36194j.m38556b(60000L);
        m38537w();
    }

    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void m38503L() {
        mo37719h();
        C9625z5 c9625z5M37629w = this.f35744a.mo38001a().m37629w();
        List list = this.f36193i;
        c9625z5M37629w.m38562b("Processing queued up service tasks", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e10) {
                this.f35744a.mo38001a().m37621o().m38562b("Task exception while flushing queue", e10);
            }
        }
        this.f36193i.clear();
        this.f36194j.m38558d();
    }

    /* JADX INFO: renamed from: V */
    public final C9338hf m38512V(boolean z10) {
        Pair pairM38066b;
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.mo38003c();
        C9463p5 c9463p5M37997L = this.f35744a.m37997L();
        String string = null;
        if (z10) {
            C9397l7 c9397l8 = c9397l7.mo38001a().f35744a;
            if (c9397l8.m38019x().f35792e != null && (pairM38066b = c9397l8.m38019x().f35792e.m38066b()) != null && pairM38066b != C9464p6.f35789A) {
                String strValueOf = String.valueOf(pairM38066b.second);
                String str = (String) pairM38066b.first;
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
                sb2.append(strValueOf);
                sb2.append(":");
                sb2.append(str);
                string = sb2.toString();
            }
        }
        return c9463p5M37997L.m38119o(string);
    }

    /* JADX INFO: renamed from: W */
    public final boolean m38513W() {
        mo37719h();
        m37820j();
        return this.f36188d != null;
    }

    /* JADX INFO: renamed from: X */
    public final void m38514X() {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9267dc(this, m38512V(true)));
    }

    /* JADX INFO: renamed from: Y */
    public final void m38515Y(boolean z10) {
        mo37719h();
        m37820j();
        if (m38494C()) {
            m38510T(new RunnableC9284ec(this, m38512V(false)));
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m38516Z(boolean z10) {
        mo37719h();
        m37820j();
        m38510T(new Runnable() { // from class: ob.xc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36149a.m38496E();
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    public final void m38517a0() {
        mo37719h();
        m37820j();
        m38510T(new Runnable() { // from class: ob.tc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35965a.m38497F();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00fe  */
    /* JADX INFO: renamed from: b0 */
    public final void m38518b0(InterfaceC9345i5 interfaceC9345i5, AbstractC9975a abstractC9975a, C9338hf c9338hf) {
        C9338hf c9338hf2;
        String str;
        long jMo46535b;
        long j10;
        mo37719h();
        m37820j();
        m38509R();
        C9397l7 c9397l7 = this.f35744a;
        c9397l7.m38018w();
        C9338hf c9338hf3 = c9338hf;
        int size = 100;
        int i10 = 0;
        for (int i11 = 100; i10 < 1001 && size == i11; i11 = 100) {
            C9397l7 c9397l8 = this.f35744a;
            ArrayList arrayList = new ArrayList();
            List listM38178t = c9397l8.m37990E().m38178t(i11);
            if (listM38178t != null) {
                arrayList.addAll(listM38178t);
                size = listM38178t.size();
            } else {
                size = 0;
            }
            if (abstractC9975a != 0 && size < i11) {
                arrayList.add(new C9497r5(abstractC9975a, c9338hf3.f35477h, c9338hf3.f35484o));
            }
            String str2 = null;
            boolean zM38036H = c9397l7.m38018w().m38036H(null, C9277e5.f35196P0);
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                C9497r5 c9497r5 = (C9497r5) arrayList.get(i12);
                AbstractC9975a abstractC9975a2 = c9497r5.f35878a;
                C9406m c9406mM38018w = c9397l7.m38018w();
                C9260d5 c9260d5 = C9277e5.f35225c1;
                if (c9406mM38018w.m38036H(str2, c9260d5)) {
                    String str3 = c9497r5.f35879b;
                    if (TextUtils.isEmpty(str3)) {
                        c9338hf2 = c9338hf3;
                    } else {
                        c9338hf2 = new C9338hf(c9338hf3.f35475f, c9338hf3.f35476g, str3, c9497r5.f35880c, c9338hf3.f35478i, c9338hf3.f35479j, c9338hf3.f35480k, c9338hf3.f35481l, c9338hf3.f35482m, c9338hf3.f35483n, c9338hf3.f35485p, c9338hf3.f35486q, c9338hf3.f35487r, c9338hf3.f35488s, c9338hf3.f35489t, c9338hf3.f35490u, c9338hf3.f35491v, c9338hf3.f35492w, c9338hf3.f35493x, c9338hf3.f35494y, c9338hf3.f35495z, c9338hf3.f35465A, c9338hf3.f35466B, c9338hf3.f35467C, c9338hf3.f35468D, c9338hf3.f35469E, c9338hf3.f35470F, c9338hf3.f35471G, c9338hf3.f35472H, c9338hf3.f35473I, c9338hf3.f35474J);
                    }
                } else {
                    c9338hf2 = c9338hf3;
                }
                if (abstractC9975a2 instanceof C9340i0) {
                    if (zM38036H) {
                        try {
                            C9397l7 c9397l9 = this.f35744a;
                            long jMo46534a = c9397l9.mo38005e().mo46534a();
                            try {
                                j10 = jMo46534a;
                                jMo46535b = c9397l9.mo38005e().mo46535b();
                            } catch (RemoteException e10) {
                                e = e10;
                                j10 = jMo46534a;
                                jMo46535b = 0;
                                this.f35744a.mo38001a().m37621o().m38562b("Failed to send event to the service", e);
                                if (zM38036H && j10 != 0) {
                                    C9397l7 c9397l10 = this.f35744a;
                                    C9593x5.m38478a(c9397l10).m38479b(36301, 13, j10, c9397l10.mo38005e().mo46534a(), (int) (c9397l10.mo38005e().mo46535b() - jMo46535b));
                                }
                                str = null;
                                i12++;
                                c9338hf3 = c9338hf2;
                                str2 = str;
                                c9397l7 = c9397l7;
                            }
                        } catch (RemoteException e11) {
                            e = e11;
                            jMo46535b = 0;
                            j10 = 0;
                        }
                    } else {
                        jMo46535b = 0;
                        j10 = 0;
                    }
                    try {
                        interfaceC9345i5.mo37741y1((C9340i0) abstractC9975a2, c9338hf2);
                        if (zM38036H) {
                            c9397l7.mo38001a().m37629w().m38561a("Logging telemetry for logEvent from database");
                            C9397l7 c9397l11 = this.f35744a;
                            C9593x5.m38478a(c9397l11).m38479b(36301, 0, j10, c9397l11.mo38005e().mo46534a(), (int) (c9397l11.mo38005e().mo46535b() - jMo46535b));
                        }
                    } catch (RemoteException e12) {
                        e = e12;
                        this.f35744a.mo38001a().m37621o().m38562b("Failed to send event to the service", e);
                        if (zM38036H) {
                            C9397l7 c9397l12 = this.f35744a;
                            C9593x5.m38478a(c9397l12).m38479b(36301, 13, j10, c9397l12.mo38005e().mo46534a(), (int) (c9397l12.mo38005e().mo46535b() - jMo46535b));
                        }
                    }
                } else if (abstractC9975a2 instanceof C9236bf) {
                    try {
                        interfaceC9345i5.mo37721G((C9236bf) abstractC9975a2, c9338hf2);
                    } catch (RemoteException e13) {
                        this.f35744a.mo38001a().m37621o().m38562b("Failed to send user property to the service", e13);
                    }
                } else {
                    if (abstractC9975a2 instanceof C9339i) {
                        try {
                            interfaceC9345i5.mo37720F1((C9339i) abstractC9975a2, c9338hf2);
                        } catch (RemoteException e14) {
                            this.f35744a.mo38001a().m37621o().m38562b("Failed to send conditional user property to the service", e14);
                        }
                    } else {
                        C9397l7 c9397l13 = this.f35744a;
                        str = null;
                        if (c9397l13.m38018w().m38036H(null, c9260d5) && (abstractC9975a2 instanceof C9306g0)) {
                            try {
                                interfaceC9345i5.mo37726L1(((C9306g0) abstractC9975a2).m37816D3(), c9338hf2);
                            } catch (RemoteException e15) {
                                this.f35744a.mo38001a().m37621o().m38562b("Failed to send default event parameters to the service", e15);
                            }
                        } else {
                            c9397l13.mo38001a().m37621o().m38561a("Discarding data. Unrecognized parcel type.");
                        }
                    }
                    i12++;
                    c9338hf3 = c9338hf2;
                    str2 = str;
                    c9397l7 = c9397l7;
                }
                str = null;
                i12++;
                c9338hf3 = c9338hf2;
                str2 = str;
                c9397l7 = c9397l7;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m38519c0(C9340i0 c9340i0, String str) {
        C9177s.m37507l(c9340i0);
        mo37719h();
        m37820j();
        m38509R();
        m38510T(new RunnableC9301fc(this, true, m38512V(true), this.f35744a.m37990E().m38174p(c9340i0), c9340i0, str));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m38520d0(C9339i c9339i) {
        C9177s.m37507l(c9339i);
        mo37719h();
        m37820j();
        this.f35744a.mo38003c();
        m38510T(new RunnableC9318gc(this, true, m38512V(true), this.f35744a.m37990E().m38176r(c9339i), new C9339i(c9339i), c9339i));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m38521e0(AtomicReference atomicReference, String str, String str2, String str3) {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9335hc(this, atomicReference, null, str2, str3, m38512V(false)));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m38522f0(InterfaceC2251x1 interfaceC2251x1, String str, String str2) {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9352ic(this, str, str2, m38512V(false), interfaceC2251x1));
    }

    /* JADX INFO: renamed from: g0 */
    public final void m38523g0(AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9368jc(this, atomicReference, null, str2, str3, m38512V(false), z10));
    }

    /* JADX INFO: renamed from: h0 */
    public final void m38524h0(InterfaceC2251x1 interfaceC2251x1, String str, String str2, boolean z10) {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9469pb(this, str, str2, m38512V(false), z10, interfaceC2251x1));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m38525i0(final AtomicReference atomicReference, final Bundle bundle) {
        mo37719h();
        m37820j();
        final C9338hf c9338hfM38512V = m38512V(false);
        m38510T(new Runnable() { // from class: ob.uc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36000a.m38498G(atomicReference, c9338hfM38512V, bundle);
            }
        });
    }

    /* JADX INFO: renamed from: j0 */
    public final void m38526j0(final AtomicReference atomicReference, final C9252ce c9252ce) {
        mo37719h();
        m37820j();
        final C9338hf c9338hfM38512V = m38512V(false);
        m38510T(new Runnable() { // from class: ob.vc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36050a.m38499H(atomicReference, c9338hfM38512V, c9252ce);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public final void m38527k0(final C9305g c9305g) {
        mo37719h();
        m37820j();
        final C9338hf c9338hfM38512V = m38512V(true);
        C9177s.m37507l(c9338hfM38512V);
        m38510T(new Runnable() { // from class: ob.wc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36125a.m38500I(c9338hfM38512V, c9305g);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public final C9457p m38528l0() {
        mo37719h();
        m37820j();
        InterfaceC9345i5 interfaceC9345i5 = this.f36188d;
        if (interfaceC9345i5 == null) {
            m38537w();
            this.f35744a.mo38001a().m37628v().m38561a("Failed to get consents; not connected to service yet.");
            return null;
        }
        C9338hf c9338hfM38512V = m38512V(false);
        C9177s.m37507l(c9338hfM38512V);
        try {
            C9457p c9457pMo37729Y = interfaceC9345i5.mo37729Y(c9338hfM38512V);
            m38501J();
            return c9457pMo37729Y;
        } catch (RemoteException e10) {
            this.f35744a.mo38001a().m37621o().m38562b("Failed to get consents; remote exception", e10);
            return null;
        }
    }

    @Override // p331ob.AbstractC9311g5
    /* JADX INFO: renamed from: m */
    public final boolean mo37679m() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m38529o(C9236bf c9236bf) {
        mo37719h();
        m37820j();
        m38509R();
        m38510T(new RunnableC9519sb(this, m38512V(true), this.f35744a.m37990E().m38175q(c9236bf), c9236bf));
    }

    /* JADX INFO: renamed from: p */
    public final void m38530p() {
        mo37719h();
        m37820j();
        C9338hf c9338hfM38512V = m38512V(false);
        m38509R();
        this.f35744a.m37990E().m38173o();
        m38510T(new RunnableC9535tb(this, c9338hfM38512V));
    }

    /* JADX INFO: renamed from: q */
    public final void m38531q(AtomicReference atomicReference) {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9551ub(this, atomicReference, m38512V(false)));
    }

    /* JADX INFO: renamed from: r */
    public final void m38532r(InterfaceC2251x1 interfaceC2251x1) {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9567vb(this, m38512V(false), interfaceC2251x1));
    }

    /* JADX INFO: renamed from: s */
    public final void m38533s() {
        mo37719h();
        m37820j();
        C9338hf c9338hfM38512V = m38512V(true);
        m38509R();
        this.f35744a.m38018w().m38036H(null, C9277e5.f35225c1);
        this.f35744a.m37990E().m38179u();
        m38510T(new RunnableC9583wb(this, c9338hfM38512V, true));
    }

    /* JADX INFO: renamed from: t */
    public final void m38534t() {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9599xb(this, m38512V(true)));
    }

    /* JADX INFO: renamed from: u */
    public final void m38535u(C9317gb c9317gb) {
        mo37719h();
        m37820j();
        m38510T(new RunnableC9631zb(this, c9317gb));
    }

    /* JADX INFO: renamed from: v */
    public final void m38536v(Bundle bundle) {
        mo37719h();
        m37820j();
        C9306g0 c9306g0 = new C9306g0(bundle);
        m38509R();
        m38510T(new RunnableC9216ac(this, true, m38512V(false), this.f35744a.m38018w().m38036H(null, C9277e5.f35225c1) && this.f35744a.m37990E().m38177s(c9306g0), c9306g0, bundle));
    }

    /* JADX INFO: renamed from: w */
    public final void m38537w() {
        mo37719h();
        m37820j();
        if (m38513W()) {
            return;
        }
        if (m38539y()) {
            this.f36187c.m38187c();
            return;
        }
        C9397l7 c9397l7 = this.f35744a;
        if (c9397l7.m38018w().m38051m()) {
            return;
        }
        c9397l7.mo38003c();
        List<ResolveInfo> listQueryIntentServices = c9397l7.mo38004d().getPackageManager().queryIntentServices(new Intent().setClassName(c9397l7.mo38004d(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            c9397l7.mo38001a().m37621o().m38561a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextMo38004d = c9397l7.mo38004d();
        c9397l7.mo38003c();
        intent.setComponent(new ComponentName(contextMo38004d, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f36187c.m38185a(intent);
    }

    /* JADX INFO: renamed from: x */
    public final Boolean m38538x() {
        return this.f36189e;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m38539y() {
        mo37719h();
        m37820j();
        if (this.f36189e == null) {
            mo37719h();
            m37820j();
            C9397l7 c9397l7 = this.f35744a;
            C9464p6 c9464p6M38019x = c9397l7.m38019x();
            c9464p6M38019x.mo37719h();
            boolean z10 = false;
            Boolean boolValueOf = !c9464p6M38019x.m38131p().contains("use_service") ? null : Boolean.valueOf(c9464p6M38019x.m38131p().getBoolean("use_service", false));
            boolean z11 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                c9397l7.mo38003c();
                if (this.f35744a.m37997L().m38126v() == 1) {
                    z10 = true;
                } else {
                    c9397l7.mo38001a().m37629w().m38561a("Checking service availability");
                    int iM37776X = c9397l7.m37988C().m37776X(12451000);
                    if (iM37776X == 0) {
                        c9397l7.mo38001a().m37629w().m38561a("Service available");
                    } else if (iM37776X == 1) {
                        c9397l7.mo38001a().m37629w().m38561a("Service missing");
                    } else if (iM37776X != 2) {
                        if (iM37776X == 3) {
                            c9397l7.mo38001a().m37624r().m38561a("Service disabled");
                        } else if (iM37776X == 9) {
                            c9397l7.mo38001a().m37624r().m38561a("Service invalid");
                        } else if (iM37776X != 18) {
                            c9397l7.mo38001a().m37624r().m38562b("Unexpected service status", Integer.valueOf(iM37776X));
                        } else {
                            c9397l7.mo38001a().m37624r().m38561a("Service updating");
                        }
                        z11 = false;
                    } else {
                        c9397l7.mo38001a().m37628v().m38561a("Service container out of date");
                        if (c9397l7.m37988C().m37775W() >= 17443) {
                            z10 = boolValueOf == null;
                            z11 = false;
                        }
                    }
                    z10 = true;
                }
                if (!z10 && c9397l7.m38018w().m38051m()) {
                    c9397l7.mo38001a().m37621o().m38561a("No way to upload. Consider using the full version of Analytics");
                } else if (z11) {
                    C9464p6 c9464p6M38019x2 = c9397l7.m38019x();
                    c9464p6M38019x2.mo37719h();
                    SharedPreferences.Editor editorEdit = c9464p6M38019x2.m38131p().edit();
                    editorEdit.putBoolean("use_service", z10);
                    editorEdit.apply();
                }
                z11 = z10;
            }
            this.f36189e = Boolean.valueOf(z11);
        }
        return this.f36189e.booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public final void m38540z(InterfaceC9345i5 interfaceC9345i5) {
        mo37719h();
        C9177s.m37507l(interfaceC9345i5);
        this.f36188d = interfaceC9345i5;
        m38501J();
        m38503L();
    }
}
