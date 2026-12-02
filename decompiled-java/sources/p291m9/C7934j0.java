package p291m9;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import p242k9.C7038b;
import p242k9.C7042d;
import p268l9.AbstractC7486g;
import p268l9.AbstractC7487h;
import p268l9.C7480a;
import p268l9.C7497r;
import p329o9.C9171q;
import p329o9.C9177s;
import p380q9.C10251e;
import p457tb.C11292k;
import p501v9.C11996b;
import p519w1.C12396a;

/* JADX INFO: renamed from: m9.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7934j0 implements AbstractC7487h.a, AbstractC7487h.b {

    /* JADX INFO: renamed from: b */
    public final C7480a.f f29944b;

    /* JADX INFO: renamed from: c */
    public final C7909b f29945c;

    /* JADX INFO: renamed from: d */
    public final C7981z f29946d;

    /* JADX INFO: renamed from: g */
    public final int f29949g;

    /* JADX INFO: renamed from: h */
    public final BinderC7923f1 f29950h;

    /* JADX INFO: renamed from: i */
    public boolean f29951i;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C7921f f29955r;

    /* JADX INFO: renamed from: a */
    public final Queue f29943a = new LinkedList();

    /* JADX INFO: renamed from: e */
    public final Set f29947e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Map f29948f = new HashMap();

    /* JADX INFO: renamed from: o */
    public final List f29952o = new ArrayList();

    /* JADX INFO: renamed from: p */
    public C7038b f29953p = null;

    /* JADX INFO: renamed from: q */
    public int f29954q = 0;

    public C7934j0(C7921f c7921f, AbstractC7486g abstractC7486g) {
        this.f29955r = c7921f;
        C7480a.f fVarM31215L = abstractC7486g.m31215L(c7921f.f29924s.getLooper(), this);
        this.f29944b = fVarM31215L;
        this.f29945c = abstractC7486g.mo31219v();
        this.f29946d = new C7981z();
        this.f29949g = abstractC7486g.m31214K();
        if (fVarM31215L.requiresSignIn()) {
            this.f29950h = abstractC7486g.m31216M(c7921f.f29915e, c7921f.f29924s);
        } else {
            this.f29950h = null;
        }
    }

    /* JADX INFO: renamed from: A */
    public static /* bridge */ /* synthetic */ void m32500A(C7934j0 c7934j0, C7940l0 c7940l0) {
        C7042d[] c7042dArrMo32551g;
        if (c7934j0.f29952o.remove(c7940l0)) {
            c7934j0.f29955r.f29924s.removeMessages(15, c7940l0);
            c7934j0.f29955r.f29924s.removeMessages(16, c7940l0);
            C7042d c7042d = c7940l0.f29963b;
            ArrayList arrayList = new ArrayList(c7934j0.f29943a.size());
            for (AbstractC7950o1 abstractC7950o1 : c7934j0.f29943a) {
                if ((abstractC7950o1 instanceof AbstractC7958r0) && (c7042dArrMo32551g = ((AbstractC7958r0) abstractC7950o1).mo32551g(c7934j0)) != null && C11996b.m46529b(c7042dArrMo32551g, c7042d)) {
                    arrayList.add(abstractC7950o1);
                }
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC7950o1 abstractC7950o2 = (AbstractC7950o1) arrayList.get(i10);
                c7934j0.f29943a.remove(abstractC7950o2);
                abstractC7950o2.mo32497b(new C7497r(c7042d));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static /* bridge */ /* synthetic */ void m32508z(C7934j0 c7934j0, C7940l0 c7940l0) {
        if (c7934j0.f29952o.contains(c7940l0) && !c7934j0.f29951i) {
            if (c7934j0.f29944b.isConnected()) {
                c7934j0.m32526g();
            } else {
                c7934j0.m32510C();
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m32509B() {
        C9177s.m37499d(this.f29955r.f29924s);
        this.f29953p = null;
    }

    /* JADX INFO: renamed from: C */
    public final void m32510C() {
        C9177s.m37499d(this.f29955r.f29924s);
        if (this.f29944b.isConnected() || this.f29944b.isConnecting()) {
            return;
        }
        try {
            C7921f c7921f = this.f29955r;
            int iM37469b = c7921f.f29917g.m37469b(c7921f.f29915e, this.f29944b);
            if (iM37469b == 0) {
                C7921f c7921f2 = this.f29955r;
                C7480a.f fVar = this.f29944b;
                C7946n0 c7946n0 = new C7946n0(c7921f2, fVar, this.f29945c);
                if (fVar.requiresSignIn()) {
                    ((BinderC7923f1) C9177s.m37507l(this.f29950h)).m32479u2(c7946n0);
                }
                try {
                    this.f29944b.connect(c7946n0);
                    return;
                } catch (SecurityException e10) {
                    m32513F(new C7038b(10), e10);
                    return;
                }
            }
            C7038b c7038b = new C7038b(iM37469b, null);
            Log.w("GoogleApiManager", "The service for " + this.f29944b.getClass().getName() + " is not available: " + c7038b.toString());
            m32513F(c7038b, null);
        } catch (IllegalStateException e11) {
            m32513F(new C7038b(10), e11);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m32511D(AbstractC7950o1 abstractC7950o1) {
        C9177s.m37499d(this.f29955r.f29924s);
        if (this.f29944b.isConnected()) {
            if (m32532m(abstractC7950o1)) {
                m32529j();
                return;
            } else {
                this.f29943a.add(abstractC7950o1);
                return;
            }
        }
        this.f29943a.add(abstractC7950o1);
        C7038b c7038b = this.f29953p;
        if (c7038b == null || !c7038b.m29529E3()) {
            m32510C();
        } else {
            m32513F(this.f29953p, null);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m32512E() {
        this.f29954q++;
    }

    /* JADX INFO: renamed from: F */
    public final void m32513F(@NonNull C7038b c7038b, Exception exc) {
        C9177s.m37499d(this.f29955r.f29924s);
        BinderC7923f1 binderC7923f1 = this.f29950h;
        if (binderC7923f1 != null) {
            binderC7923f1.m32480v2();
        }
        m32509B();
        this.f29955r.f29917g.m37470c();
        m32523d(c7038b);
        if ((this.f29944b instanceof C10251e) && c7038b.m29526B3() != 24) {
            this.f29955r.f29912b = true;
            C7921f c7921f = this.f29955r;
            c7921f.f29924s.sendMessageDelayed(c7921f.f29924s.obtainMessage(19), 300000L);
        }
        if (c7038b.m29526B3() == 4) {
            m32524e(C7921f.f29908v);
            return;
        }
        if (this.f29943a.isEmpty()) {
            this.f29953p = c7038b;
            return;
        }
        if (exc != null) {
            C9177s.m37499d(this.f29955r.f29924s);
            m32525f(null, exc, false);
            return;
        }
        if (!this.f29955r.f29925t) {
            m32524e(C7921f.m32446g(this.f29945c, c7038b));
            return;
        }
        m32525f(C7921f.m32446g(this.f29945c, c7038b), null, true);
        if (this.f29943a.isEmpty() || m32533n(c7038b) || this.f29955r.m32466f(c7038b, this.f29949g)) {
            return;
        }
        if (c7038b.m29526B3() == 18) {
            this.f29951i = true;
        }
        if (!this.f29951i) {
            m32524e(C7921f.m32446g(this.f29945c, c7038b));
            return;
        }
        C7921f c7921f2 = this.f29955r;
        c7921f2.f29924s.sendMessageDelayed(Message.obtain(c7921f2.f29924s, 9, this.f29945c), 5000L);
    }

    /* JADX INFO: renamed from: G */
    public final void m32514G(@NonNull C7038b c7038b) {
        C9177s.m37499d(this.f29955r.f29924s);
        C7480a.f fVar = this.f29944b;
        fVar.disconnect("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(c7038b));
        m32513F(c7038b, null);
    }

    /* JADX INFO: renamed from: H */
    public final void m32515H(C7953p1 c7953p1) {
        C9177s.m37499d(this.f29955r.f29924s);
        this.f29947e.add(c7953p1);
    }

    /* JADX INFO: renamed from: I */
    public final void m32516I() {
        C9177s.m37499d(this.f29955r.f29924s);
        if (this.f29951i) {
            m32510C();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m32517J() {
        C9177s.m37499d(this.f29955r.f29924s);
        m32524e(C7921f.f29907u);
        this.f29946d.m32613f();
        for (C7936k.a aVar : (C7936k.a[]) this.f29948f.keySet().toArray(new C7936k.a[0])) {
            m32511D(new C7947n1(aVar, new C11292k()));
        }
        m32523d(new C7038b(4));
        if (this.f29944b.isConnected()) {
            this.f29944b.onUserSignOut(new C7931i0(this));
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m32518K() {
        C9177s.m37499d(this.f29955r.f29924s);
        if (this.f29951i) {
            m32531l();
            C7921f c7921f = this.f29955r;
            m32524e(c7921f.f29916f.mo29540g(c7921f.f29915e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f29944b.disconnect("Timing out connection while resuming.");
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m32519N() {
        return this.f29944b.isConnected();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m32520a() {
        return this.f29944b.requiresSignIn();
    }

    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: b */
    public final boolean m32521b() {
        return m32534o(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final C7042d m32522c(C7042d[] c7042dArr) {
        if (c7042dArr != null && c7042dArr.length != 0) {
            C7042d[] availableFeatures = this.f29944b.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new C7042d[0];
            }
            C12396a c12396a = new C12396a(availableFeatures.length);
            for (C7042d c7042d : availableFeatures) {
                c12396a.put(c7042d.getName(), Long.valueOf(c7042d.m29534B3()));
            }
            for (C7042d c7042d2 : c7042dArr) {
                Long l10 = (Long) c12396a.get(c7042d2.getName());
                if (l10 == null || l10.longValue() < c7042d2.m29534B3()) {
                    return c7042d2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m32523d(C7038b c7038b) {
        Iterator it = this.f29947e.iterator();
        while (it.hasNext()) {
            ((C7953p1) it.next()).m32579c(this.f29945c, c7038b, C9171q.m37480b(c7038b, C7038b.f27699k) ? this.f29944b.getEndpointPackageName() : null);
        }
        this.f29947e.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m32524e(Status status) {
        C9177s.m37499d(this.f29955r.f29924s);
        m32525f(status, null, false);
    }

    /* JADX INFO: renamed from: f */
    public final void m32525f(Status status, Exception exc, boolean z10) {
        C9177s.m37499d(this.f29955r.f29924s);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f29943a.iterator();
        while (it.hasNext()) {
            AbstractC7950o1 abstractC7950o1 = (AbstractC7950o1) it.next();
            if (!z10 || abstractC7950o1.f29982a == 2) {
                if (status != null) {
                    abstractC7950o1.mo32496a(status);
                } else {
                    abstractC7950o1.mo32497b(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m32526g() {
        ArrayList arrayList = new ArrayList(this.f29943a);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC7950o1 abstractC7950o1 = (AbstractC7950o1) arrayList.get(i10);
            if (!this.f29944b.isConnected()) {
                return;
            }
            if (m32532m(abstractC7950o1)) {
                this.f29943a.remove(abstractC7950o1);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m32527h() {
        m32509B();
        m32523d(C7038b.f27699k);
        m32531l();
        Iterator it = this.f29948f.values().iterator();
        while (it.hasNext()) {
            C7973w0 c7973w0 = (C7973w0) it.next();
            if (m32522c(c7973w0.f30032a.m32561c()) != null) {
                it.remove();
            } else {
                try {
                    c7973w0.f30032a.mo32562d(this.f29944b, new C11292k<>());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    this.f29944b.disconnect("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        m32526g();
        m32529j();
    }

    /* JADX INFO: renamed from: i */
    public final void m32528i(int i10) {
        m32509B();
        this.f29951i = true;
        this.f29946d.m32612e(i10, this.f29944b.getLastDisconnectMessage());
        C7909b c7909b = this.f29945c;
        C7921f c7921f = this.f29955r;
        c7921f.f29924s.sendMessageDelayed(Message.obtain(c7921f.f29924s, 9, c7909b), 5000L);
        C7909b c7909b2 = this.f29945c;
        C7921f c7921f2 = this.f29955r;
        c7921f2.f29924s.sendMessageDelayed(Message.obtain(c7921f2.f29924s, 11, c7909b2), 120000L);
        this.f29955r.f29917g.m37470c();
        Iterator it = this.f29948f.values().iterator();
        while (it.hasNext()) {
            ((C7973w0) it.next()).f30034c.run();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m32529j() {
        this.f29955r.f29924s.removeMessages(12, this.f29945c);
        C7909b c7909b = this.f29945c;
        C7921f c7921f = this.f29955r;
        c7921f.f29924s.sendMessageDelayed(c7921f.f29924s.obtainMessage(12, c7909b), this.f29955r.f29911a);
    }

    /* JADX INFO: renamed from: k */
    public final void m32530k(AbstractC7950o1 abstractC7950o1) {
        abstractC7950o1.mo32544d(this.f29946d, m32520a());
        try {
            abstractC7950o1.mo32498c(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.f29944b.disconnect("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m32531l() {
        if (this.f29951i) {
            C7921f c7921f = this.f29955r;
            c7921f.f29924s.removeMessages(11, this.f29945c);
            C7921f c7921f2 = this.f29955r;
            c7921f2.f29924s.removeMessages(9, this.f29945c);
            this.f29951i = false;
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m32532m(AbstractC7950o1 abstractC7950o1) {
        if (!(abstractC7950o1 instanceof AbstractC7958r0)) {
            m32530k(abstractC7950o1);
            return true;
        }
        AbstractC7958r0 abstractC7958r0 = (AbstractC7958r0) abstractC7950o1;
        C7042d c7042dM32522c = m32522c(abstractC7958r0.mo32551g(this));
        if (c7042dM32522c == null) {
            m32530k(abstractC7950o1);
            return true;
        }
        Log.w("GoogleApiManager", this.f29944b.getClass().getName() + " could not execute call because it requires feature (" + c7042dM32522c.getName() + ", " + c7042dM32522c.m29534B3() + ").");
        if (!this.f29955r.f29925t || !abstractC7958r0.mo32550f(this)) {
            abstractC7958r0.mo32497b(new C7497r(c7042dM32522c));
            return true;
        }
        C7940l0 c7940l0 = new C7940l0(this.f29945c, c7042dM32522c, null);
        int iIndexOf = this.f29952o.indexOf(c7940l0);
        if (iIndexOf >= 0) {
            C7940l0 c7940l1 = (C7940l0) this.f29952o.get(iIndexOf);
            this.f29955r.f29924s.removeMessages(15, c7940l1);
            C7921f c7921f = this.f29955r;
            c7921f.f29924s.sendMessageDelayed(Message.obtain(c7921f.f29924s, 15, c7940l1), 5000L);
            return false;
        }
        this.f29952o.add(c7940l0);
        C7921f c7921f2 = this.f29955r;
        c7921f2.f29924s.sendMessageDelayed(Message.obtain(c7921f2.f29924s, 15, c7940l0), 5000L);
        C7921f c7921f3 = this.f29955r;
        c7921f3.f29924s.sendMessageDelayed(Message.obtain(c7921f3.f29924s, 16, c7940l0), 120000L);
        C7038b c7038b = new C7038b(2, null);
        if (m32533n(c7038b)) {
            return false;
        }
        this.f29955r.m32466f(c7038b, this.f29949g);
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m32533n(@NonNull C7038b c7038b) {
        synchronized (C7921f.f29909w) {
            try {
                C7921f c7921f = this.f29955r;
                if (c7921f.f29921p == null || !c7921f.f29922q.contains(this.f29945c)) {
                    return false;
                }
                this.f29955r.f29921p.m32591s(c7038b, this.f29949g);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m32534o(boolean z10) {
        C9177s.m37499d(this.f29955r.f29924s);
        if (!this.f29944b.isConnected() || !this.f29948f.isEmpty()) {
            return false;
        }
        if (!this.f29946d.m32614g()) {
            this.f29944b.disconnect("Timing out service connection.");
            return true;
        }
        if (!z10) {
            return false;
        }
        m32529j();
        return false;
    }

    @Override // p291m9.InterfaceC7918e
    public final void onConnected(Bundle bundle) {
        if (Looper.myLooper() == this.f29955r.f29924s.getLooper()) {
            m32527h();
        } else {
            this.f29955r.f29924s.post(new RunnableC7922f0(this));
        }
    }

    @Override // p291m9.InterfaceC7945n
    public final void onConnectionFailed(@NonNull C7038b c7038b) {
        m32513F(c7038b, null);
    }

    @Override // p291m9.InterfaceC7918e
    public final void onConnectionSuspended(int i10) {
        if (Looper.myLooper() == this.f29955r.f29924s.getLooper()) {
            m32528i(i10);
        } else {
            this.f29955r.f29924s.post(new RunnableC7925g0(this, i10));
        }
    }

    /* JADX INFO: renamed from: p */
    public final int m32535p() {
        return this.f29949g;
    }

    /* JADX INFO: renamed from: q */
    public final int m32536q() {
        return this.f29954q;
    }

    /* JADX INFO: renamed from: r */
    public final C7038b m32537r() {
        C9177s.m37499d(this.f29955r.f29924s);
        return this.f29953p;
    }

    /* JADX INFO: renamed from: t */
    public final C7480a.f m32538t() {
        return this.f29944b;
    }

    /* JADX INFO: renamed from: v */
    public final Map m32539v() {
        return this.f29948f;
    }
}
