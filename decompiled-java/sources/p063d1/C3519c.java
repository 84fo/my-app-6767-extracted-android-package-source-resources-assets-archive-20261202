package p063d1;

import android.annotation.SuppressLint;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0691f0;
import androidx.p637lifecycle.InterfaceC0714r;
import androidx.p637lifecycle.InterfaceC0716s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p144g0.AbstractC5576w2;
import p144g0.C5512g2;
import p144g0.C5551q1;
import p144g0.InterfaceC5529l;
import p144g0.InterfaceC5533m;
import p144g0.InterfaceC5561t;
import p205j0.ResolvedFeatureGroup;
import p297n0.InterfaceC8520o0;
import p433s0.C10858f;

/* JADX INFO: renamed from: d1.c */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UsesNonDefaultVisibleForTesting"})
public final class C3519c implements InterfaceC0714r, InterfaceC5529l {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0716s f15175b;

    /* JADX INFO: renamed from: c */
    public final C10858f f15176c;

    /* JADX INFO: renamed from: a */
    public final Object f15174a = new Object();

    /* JADX INFO: renamed from: d */
    public volatile boolean f15177d = false;

    /* JADX INFO: renamed from: e */
    public boolean f15178e = false;

    /* JADX INFO: renamed from: f */
    public boolean f15179f = false;

    /* JADX INFO: renamed from: g */
    public C5512g2 f15180g = null;

    public C3519c(InterfaceC0716s interfaceC0716s, C10858f c10858f) {
        this.f15175b = interfaceC0716s;
        this.f15176c = c10858f;
        if (interfaceC0716s.mo3649a().getState().m3688b(AbstractC0702l.b.STARTED)) {
            c10858f.m42831w();
        } else {
            c10858f.m42810H();
        }
        interfaceC0716s.mo3649a().mo3678a(this);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m18608m(ResolvedFeatureGroup resolvedFeatureGroup, C5512g2 c5512g2) {
        HashSet hashSet = new HashSet();
        if (resolvedFeatureGroup != null) {
            hashSet.addAll(resolvedFeatureGroup.m28530a());
        }
        c5512g2.m25195d().accept(hashSet);
    }

    /* JADX INFO: renamed from: A */
    public void m18609A() {
        synchronized (this.f15174a) {
            try {
                if (this.f15178e) {
                    this.f15178e = false;
                    if (this.f15175b.mo3649a().getState().m3688b(AbstractC0702l.b.STARTED)) {
                        onStart(this.f15175b);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p144g0.InterfaceC5529l
    /* JADX INFO: renamed from: c */
    public InterfaceC5533m mo18610c() {
        return this.f15176c.mo18610c();
    }

    @Override // p144g0.InterfaceC5529l
    /* JADX INFO: renamed from: d */
    public InterfaceC5561t mo18611d() {
        return this.f15176c.mo18611d();
    }

    /* JADX INFO: renamed from: n */
    public void m18612n(final C5512g2 c5512g2) {
        synchronized (this.f15174a) {
            try {
                if (this.f15180g == null) {
                    this.f15180g = c5512g2;
                } else if (c5512g2.getIsLegacy()) {
                    if (!this.f15180g.getIsLegacy()) {
                        throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                    }
                    ArrayList arrayList = new ArrayList(this.f15180g.m25202k());
                    arrayList.addAll(c5512g2.m25202k());
                    this.f15180g = new C5551q1(arrayList, c5512g2.getViewPort(), c5512g2.m25194c());
                } else {
                    if (this.f15180g.getIsLegacy()) {
                        throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                    }
                    this.f15180g = c5512g2;
                    C10858f c10858f = this.f15176c;
                    c10858f.m42818f0(c10858f.m42814O());
                }
                this.f15176c.m42824m0(c5512g2.getViewPort());
                this.f15176c.m42821i0(c5512g2.m25194c());
                this.f15176c.m42823l0(c5512g2.getSessionType());
                this.f15176c.m42822k0(c5512g2.m25197f());
                final ResolvedFeatureGroup resolvedFeatureGroupM28529b = ResolvedFeatureGroup.m28529b(c5512g2, (InterfaceC8520o0) mo18611d());
                c5512g2.getFeatureSelectionListenerExecutor().execute(new Runnable() { // from class: d1.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3519c.m18608m(resolvedFeatureGroupM28529b, c5512g2);
                    }
                });
                this.f15176c.m42825n(c5512g2.m25202k(), resolvedFeatureGroupM28529b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC0691f0(AbstractC0702l.a.ON_DESTROY)
    public void onDestroy(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15174a) {
            C10858f c10858f = this.f15176c;
            c10858f.m42818f0(c10858f.m42814O());
        }
    }

    @InterfaceC0691f0(AbstractC0702l.a.ON_PAUSE)
    public void onPause(InterfaceC0716s interfaceC0716s) {
        this.f15176c.m42819h(false);
    }

    @InterfaceC0691f0(AbstractC0702l.a.ON_RESUME)
    public void onResume(InterfaceC0716s interfaceC0716s) {
        this.f15176c.m42819h(true);
    }

    @InterfaceC0691f0(AbstractC0702l.a.ON_START)
    public void onStart(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15174a) {
            try {
                if (!this.f15178e && !this.f15179f) {
                    this.f15176c.m42831w();
                    this.f15177d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC0691f0(AbstractC0702l.a.ON_STOP)
    public void onStop(InterfaceC0716s interfaceC0716s) {
        synchronized (this.f15174a) {
            try {
                if (!this.f15178e && !this.f15179f) {
                    this.f15176c.m42810H();
                    this.f15177d = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public C10858f m18613s() {
        return this.f15176c;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC0716s m18614t() {
        InterfaceC0716s interfaceC0716s;
        synchronized (this.f15174a) {
            interfaceC0716s = this.f15175b;
        }
        return interfaceC0716s;
    }

    /* JADX INFO: renamed from: u */
    public List<AbstractC5576w2> m18615u() {
        List<AbstractC5576w2> listUnmodifiableList;
        synchronized (this.f15174a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f15176c.m42814O());
        }
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: v */
    public boolean m18616v(AbstractC5576w2 abstractC5576w2) {
        boolean zContains;
        synchronized (this.f15174a) {
            zContains = this.f15176c.m42814O().contains(abstractC5576w2);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: w */
    public boolean m18617w() {
        boolean zMo25204m;
        synchronized (this.f15174a) {
            C5512g2 c5512g2 = this.f15180g;
            zMo25204m = c5512g2 == null ? false : c5512g2.getIsLegacy();
        }
        return zMo25204m;
    }

    /* JADX INFO: renamed from: x */
    public void m18618x() {
        synchronized (this.f15174a) {
            try {
                if (this.f15178e) {
                    return;
                }
                onStop(this.f15175b);
                this.f15178e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m18619y(C5512g2 c5512g2) {
        synchronized (this.f15174a) {
            try {
                C5512g2 c5512g3 = this.f15180g;
                if (c5512g3 != null && c5512g3.getIsLegacy() == c5512g2.getIsLegacy()) {
                    C5551q1 c5551q1 = null;
                    if (this.f15180g.getIsLegacy() || c5512g2.getIsLegacy()) {
                        if (this.f15180g.getIsLegacy() && c5512g2.getIsLegacy()) {
                            ArrayList arrayList = new ArrayList(this.f15180g.m25202k());
                            arrayList.removeAll(c5512g2.m25202k());
                            if (!arrayList.isEmpty()) {
                                c5551q1 = new C5551q1(arrayList, this.f15180g.getViewPort(), this.f15180g.m25194c());
                            }
                            this.f15180g = c5551q1;
                        }
                    } else if (this.f15180g != c5512g2) {
                        return;
                    } else {
                        this.f15180g = null;
                    }
                    ArrayList arrayList2 = new ArrayList(c5512g2.m25202k());
                    arrayList2.retainAll(this.f15176c.m42814O());
                    this.f15176c.m42818f0(arrayList2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m18620z() {
        synchronized (this.f15174a) {
            C10858f c10858f = this.f15176c;
            c10858f.m42818f0(c10858f.m42814O());
            this.f15180g = null;
        }
    }
}
