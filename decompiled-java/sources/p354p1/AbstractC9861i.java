package p354p1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.util.Range;
import android.util.Rational;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.C0685d0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p002a1.C0052a;
import p002a1.C0054c;
import p063d1.C3527k;
import p118f1.AbstractC4777b2;
import p118f1.C4771a0;
import p118f1.C4787e1;
import p118f1.C4820p1;
import p118f1.C4825r0;
import p144g0.AbstractC5537n;
import p144g0.AbstractC5571v1;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p144g0.C5526k0;
import p144g0.C5534m0;
import p144g0.C5538n0;
import p144g0.C5555r1;
import p144g0.C5566u0;
import p144g0.C5569v;
import p144g0.C5580x2;
import p144g0.C5584y2;
import p144g0.InterfaceC5529l;
import p144g0.InterfaceC5533m;
import p144g0.InterfaceC5561t;
import p144g0.InterfaceC5588z2;
import p297n0.AbstractC8548t3;
import p297n0.InterfaceC8490i2;
import p353p0.C9818a;
import p353p0.C9821c;
import p353p0.C9824f;
import p353p0.C9831m;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p405r1.C10580a;
import p446t.InterfaceC11160a;
import p549x2.InterfaceC12772a;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: p1.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9861i {

    /* JADX INFO: renamed from: Q */
    public static final C5507f1.j f37077Q = new a();

    /* JADX INFO: renamed from: A */
    public int f37078A;

    /* JADX INFO: renamed from: B */
    public boolean f37079B;

    /* JADX INFO: renamed from: C */
    public boolean f37080C;

    /* JADX INFO: renamed from: D */
    public b f37081D;

    /* JADX INFO: renamed from: E */
    public final C9865k<InterfaceC5588z2> f37082E;

    /* JADX INFO: renamed from: F */
    public final C9865k<Integer> f37083F;

    /* JADX INFO: renamed from: G */
    public final C0685d0<C9866k0> f37084G;

    /* JADX INFO: renamed from: H */
    public final AbstractC0676a0<Integer> f37085H;

    /* JADX INFO: renamed from: I */
    public final C9871n<Boolean> f37086I;

    /* JADX INFO: renamed from: J */
    public final C9871n<Float> f37087J;

    /* JADX INFO: renamed from: K */
    public final C9871n<Float> f37088K;

    /* JADX INFO: renamed from: L */
    public final Set<AbstractC5537n> f37089L;

    /* JADX INFO: renamed from: M */
    public final Context f37090M;

    /* JADX INFO: renamed from: N */
    public final InterfaceFutureC10017x<Void> f37091N;

    /* JADX INFO: renamed from: O */
    public final Map<C10580a.a, C10580a> f37092O;

    /* JADX INFO: renamed from: P */
    public long f37093P;

    /* JADX INFO: renamed from: a */
    public C5569v f37094a;

    /* JADX INFO: renamed from: b */
    public int f37095b;

    /* JADX INFO: renamed from: c */
    public C5488a2 f37096c;

    /* JADX INFO: renamed from: d */
    public C0054c f37097d;

    /* JADX INFO: renamed from: e */
    public C5507f1 f37098e;

    /* JADX INFO: renamed from: f */
    public C0054c f37099f;

    /* JADX INFO: renamed from: g */
    public Executor f37100g;

    /* JADX INFO: renamed from: h */
    public Executor f37101h;

    /* JADX INFO: renamed from: i */
    public Executor f37102i;

    /* JADX INFO: renamed from: j */
    public C5566u0.a f37103j;

    /* JADX INFO: renamed from: k */
    public C5566u0 f37104k;

    /* JADX INFO: renamed from: l */
    public C0054c f37105l;

    /* JADX INFO: renamed from: m */
    public C4820p1<C4825r0> f37106m;

    /* JADX INFO: renamed from: n */
    public C4787e1 f37107n;

    /* JADX INFO: renamed from: o */
    public Map<InterfaceC12772a<AbstractC4777b2>, C4787e1> f37108o;

    /* JADX INFO: renamed from: p */
    public C4771a0 f37109p;

    /* JADX INFO: renamed from: q */
    public int f37110q;

    /* JADX INFO: renamed from: r */
    public C5526k0 f37111r;

    /* JADX INFO: renamed from: s */
    public C5526k0 f37112s;

    /* JADX INFO: renamed from: t */
    public Range<Integer> f37113t;

    /* JADX INFO: renamed from: u */
    public InterfaceC5529l f37114u;

    /* JADX INFO: renamed from: v */
    public InterfaceC9885y f37115v;

    /* JADX INFO: renamed from: w */
    public C5584y2 f37116w;

    /* JADX INFO: renamed from: x */
    public C5488a2.c f37117x;

    /* JADX INFO: renamed from: y */
    public final C9848b0 f37118y;

    /* JADX INFO: renamed from: z */
    public final C9848b0.b f37119z;

    /* JADX INFO: renamed from: p1.i$a */
    public class a implements C5507f1.j {
        @Override // p144g0.C5507f1.j
        /* JADX INFO: renamed from: a */
        public void mo25166a(long j10, C5507f1.k kVar) {
            kVar.mo25167a();
        }

        @Override // p144g0.C5507f1.j
        public void clear() {
        }
    }

    /* JADX INFO: renamed from: p1.i$b */
    public static class b implements InterfaceC10566c<C5538n0> {

        /* JADX INFO: renamed from: b */
        public final PointF f37121b;

        /* JADX INFO: renamed from: c */
        public final C0685d0<C9866k0> f37122c;

        /* JADX INFO: renamed from: a */
        public boolean f37120a = false;

        /* JADX INFO: renamed from: d */
        public final Object f37123d = new Object();

        public b(PointF pointF, C0685d0<C9866k0> c0685d0) {
            this.f37121b = pointF;
            this.f37122c = c0685d0;
        }

        /* JADX INFO: renamed from: a */
        public void m39440a() {
            synchronized (this.f37123d) {
                this.f37120a = true;
            }
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C5538n0 c5538n0) {
            synchronized (this.f37123d) {
                try {
                    if (this.f37120a) {
                        return;
                    }
                    if (c5538n0 == null) {
                        return;
                    }
                    C5555r1.m25289a("CameraController", "Tap-to-focus onSuccess: " + c5538n0.m25277c());
                    this.f37122c.mo3599m(new C9866k0(c5538n0.m25277c() ? 2 : 3, this.f37121b));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m39442c() {
            synchronized (this.f37123d) {
                try {
                    if (this.f37120a) {
                        return;
                    }
                    C5555r1.m25289a("CameraController", "Tap-to-focus reset.");
                    this.f37122c.mo3599m(new C9866k0(0, null));
                    this.f37120a = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            synchronized (this.f37123d) {
                try {
                    if (this.f37120a) {
                        return;
                    }
                    if (!(th2 instanceof InterfaceC5533m.a)) {
                        C5555r1.m25290b("CameraController", "Tap-to-focus failed.", th2);
                        this.f37122c.mo3599m(new C9866k0(4, this.f37121b));
                    } else {
                        C5555r1.m25290b("CameraController", "Tap-to-focus canceled", th2);
                        this.f37122c.mo3599m(new C9866k0(0, null));
                        m39440a();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: p1.i$c */
    @Deprecated
    public static final class c {
    }

    public AbstractC9861i(Context context) {
        this(context, C10577n.m41853x(C3527k.m18674e(context), new InterfaceC11160a() { // from class: p1.e
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return new C9886z((C3527k) obj);
            }
        }, C10212c.m40915b()));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Void m39391a(AbstractC9861i abstractC9861i, InterfaceC9885y interfaceC9885y) {
        abstractC9861i.f37115v = interfaceC9885y;
        abstractC9861i.m39408P();
        abstractC9861i.m39404L();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m39392b(AbstractC9861i abstractC9861i, int i10) {
        abstractC9861i.f37078A = i10;
        abstractC9861i.f37104k.m25330u0(i10);
        abstractC9861i.f37098e.m25105R0(i10);
        abstractC9861i.f37106m.m22797c1(i10);
    }

    /* JADX INFO: renamed from: A */
    public void m39393A(float f10) {
        if (!m39433t()) {
            C5555r1.m25300l("CameraController", "Use cases not attached to camera.");
            return;
        }
        if (!this.f37079B) {
            C5555r1.m25289a("CameraController", "Pinch to zoom disabled.");
            return;
        }
        C5555r1.m25289a("CameraController", "Pinch to zoom with scale: " + f10);
        InterfaceC5588z2 interfaceC5588z2Mo3592f = m39432s().mo3592f();
        if (interfaceC5588z2Mo3592f == null) {
            return;
        }
        m39401I(Math.min(Math.max(interfaceC5588z2Mo3592f.mo25491d() * m39402J(f10), interfaceC5588z2Mo3592f.mo25490c()), interfaceC5588z2Mo3592f.mo25488a()));
    }

    /* JADX INFO: renamed from: B */
    public void m39394B(AbstractC5571v1 abstractC5571v1, float f10, float f11) {
        if (!m39433t()) {
            C5555r1.m25300l("CameraController", "Use cases not attached to camera.");
            return;
        }
        if (!this.f37080C) {
            C5555r1.m25289a("CameraController", "Tap to focus disabled. ");
            return;
        }
        PointF pointF = new PointF(f10, f11);
        C5534m0 c5534m0M39419f = m39419f(abstractC5571v1, pointF);
        C5555r1.m25289a("CameraController", "Tap to focus started: " + f10 + ", " + f11);
        b bVar = this.f37081D;
        if (bVar != null) {
            bVar.m39440a();
        }
        this.f37084G.mo3599m(new C9866k0(1, pointF));
        final b bVar2 = new b(pointF, this.f37084G);
        this.f37081D = bVar2;
        C10577n.m41839j(this.f37114u.mo18610c().mo25255o(c5534m0M39419f), bVar2, C10212c.m40915b());
        long millis = TimeUnit.NANOSECONDS.toMillis(this.f37093P);
        C5555r1.m25289a("CameraController", "Tap to focus auto cancel duration: " + millis + " ms");
        if (millis > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: p1.d
                @Override // java.lang.Runnable
                public final void run() {
                    bVar2.m39442c();
                }
            }, millis);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m39395C(C5566u0.a aVar, C5566u0.a aVar2) {
        if (Objects.equals(aVar == null ? null : aVar.mo20261c(), aVar2 != null ? aVar2.mo20261c() : null)) {
            return;
        }
        m39410R(Integer.valueOf(this.f37104k.m25322m0()), Integer.valueOf(this.f37104k.m25323n0()), Integer.valueOf(this.f37104k.m25325p0()));
        m39404L();
    }

    /* JADX INFO: renamed from: D */
    public void m39396D(Executor executor, C5566u0.a aVar) {
        C9844z.m39373b();
        C5566u0.a aVar2 = this.f37103j;
        if (aVar2 == aVar && this.f37101h == executor) {
            return;
        }
        this.f37101h = executor;
        this.f37103j = aVar;
        this.f37104k.m25329t0(executor, aVar);
        m39395C(aVar2, aVar);
    }

    /* JADX INFO: renamed from: E */
    public void m39397E(C0054c c0054c) {
        C9844z.m39373b();
        if (this.f37105l == c0054c) {
            return;
        }
        this.f37105l = c0054c;
        m39410R(Integer.valueOf(this.f37104k.m25322m0()), Integer.valueOf(this.f37104k.m25323n0()), Integer.valueOf(this.f37104k.m25325p0()));
        m39404L();
    }

    /* JADX INFO: renamed from: F */
    public void m39398F(int i10) {
        C9844z.m39373b();
        if (i10 == 3) {
            Integer numM25357d = this.f37094a.m25357d();
            if (numM25357d != null && numM25357d.intValue() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
            m39415W();
        }
        this.f37098e.m25101N0(i10);
    }

    /* JADX INFO: renamed from: G */
    public InterfaceFutureC10017x<Void> m39399G(float f10) {
        C9844z.m39373b();
        return !m39433t() ? this.f37087J.m39448c(Float.valueOf(f10)) : this.f37114u.mo18610c().mo25253e(f10);
    }

    /* JADX INFO: renamed from: H */
    public void m39400H(C10580a c10580a) {
        C10580a c10580aM39429p = m39429p();
        this.f37092O.put(c10580a.m41863a(), c10580a);
        C10580a c10580aM39429p2 = m39429p();
        if (c10580aM39429p2 == null || c10580aM39429p2.equals(c10580aM39429p)) {
            return;
        }
        m39415W();
    }

    /* JADX INFO: renamed from: I */
    public InterfaceFutureC10017x<Void> m39401I(float f10) {
        C9844z.m39373b();
        return !m39433t() ? this.f37088K.m39448c(Float.valueOf(f10)) : this.f37114u.mo18610c().mo25254g(f10);
    }

    /* JADX INFO: renamed from: J */
    public final float m39402J(float f10) {
        return f10 > 1.0f ? ((f10 - 1.0f) * 2.0f) + 1.0f : 1.0f - ((1.0f - f10) * 2.0f);
    }

    /* JADX INFO: renamed from: K */
    public abstract InterfaceC5529l mo39403K();

    /* JADX INFO: renamed from: L */
    public void m39404L() {
        m39405M(null);
    }

    /* JADX INFO: renamed from: M */
    public void m39405M(Runnable runnable) {
        try {
            this.f37114u = mo39403K();
            if (!m39433t()) {
                C5555r1.m25289a("CameraController", "Use cases not attached to camera.");
                return;
            }
            this.f37082E.m39443r(this.f37114u.mo18611d().mo25314z());
            this.f37083F.m39443r(this.f37114u.mo18611d().mo25312p());
            this.f37086I.m39447b(new InterfaceC11160a() { // from class: p1.a
                @Override // p446t.InterfaceC11160a
                public final Object apply(Object obj) {
                    return this.f37043a.m39425l(((Boolean) obj).booleanValue());
                }
            });
            this.f37087J.m39447b(new InterfaceC11160a() { // from class: p1.b
                @Override // p446t.InterfaceC11160a
                public final Object apply(Object obj) {
                    return this.f37047a.m39399G(((Float) obj).floatValue());
                }
            });
            this.f37088K.m39447b(new InterfaceC11160a() { // from class: p1.c
                @Override // p446t.InterfaceC11160a
                public final Object apply(Object obj) {
                    return this.f37057a.m39401I(((Float) obj).floatValue());
                }
            });
        } catch (RuntimeException e10) {
            if (runnable != null) {
                runnable.run();
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m39406N() {
        if (this.f37118y.m39379a(C10212c.m40918e(), this.f37119z)) {
            return;
        }
        C5555r1.m25300l("CameraController", "The device cannot detect rotation changes.");
    }

    /* JADX INFO: renamed from: O */
    public final void m39407O() {
        this.f37118y.m39380c(this.f37119z);
    }

    /* JADX INFO: renamed from: P */
    public final void m39408P() {
        m39412T();
        m39411S(Integer.valueOf(m39427n()));
        m39410R(Integer.valueOf(this.f37104k.m25322m0()), Integer.valueOf(this.f37104k.m25323n0()), Integer.valueOf(this.f37104k.m25325p0()));
        m39413U();
    }

    /* JADX INFO: renamed from: Q */
    public final void m39409Q() {
        if (m39434u()) {
            this.f37115v.mo39455c(this.f37096c, this.f37098e, this.f37104k, this.f37106m);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m39410R(Integer num, Integer num2, Integer num3) {
        C5566u0.a aVar;
        C9844z.m39373b();
        if (m39434u()) {
            this.f37115v.mo39455c(this.f37104k);
        }
        C5566u0 c5566u0M39420g = m39420g(num, num2, num3);
        this.f37104k = c5566u0M39420g;
        Executor executor = this.f37101h;
        if (executor == null || (aVar = this.f37103j) == null) {
            return;
        }
        c5566u0M39420g.m25329t0(executor, aVar);
    }

    /* JADX INFO: renamed from: S */
    public final void m39411S(Integer num) {
        if (m39434u()) {
            this.f37115v.mo39455c(this.f37098e);
        }
        int iM25119w0 = this.f37098e.m25119w0();
        this.f37098e = m39421h(num);
        m39398F(iM25119w0);
    }

    /* JADX INFO: renamed from: T */
    public final void m39412T() {
        if (m39434u()) {
            this.f37115v.mo39455c(this.f37096c);
        }
        C5488a2 c5488a2M39422i = m39422i();
        this.f37096c = c5488a2M39422i;
        C5488a2.c cVar = this.f37117x;
        if (cVar != null) {
            c5488a2M39422i.m25019q0(cVar);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m39413U() {
        if (m39434u()) {
            this.f37115v.mo39455c(this.f37106m);
        }
        this.f37106m = m39424k();
    }

    /* JADX INFO: renamed from: V */
    public void m39414V(Matrix matrix) {
        C9844z.m39373b();
        C5566u0.a aVar = this.f37103j;
        if (aVar != null && aVar.mo20262d() == 1) {
            this.f37103j.mo20263e(matrix);
        }
    }

    /* JADX INFO: renamed from: W */
    public void m39415W() {
        C10580a c10580aM39429p = m39429p();
        if (c10580aM39429p == null) {
            C5555r1.m25289a("CameraController", "No ScreenFlash instance set yet, need to wait for controller to be set to either ScreenFlashView or PreviewView");
            this.f37098e.m25102O0(f37077Q);
            return;
        }
        this.f37098e.m25102O0(c10580aM39429p.m41864b());
        C5555r1.m25289a("CameraController", "Set ScreenFlash instance to ImageCapture, provided by " + c10580aM39429p.m41863a().name());
    }

    @SuppressLint({"MissingPermission", "WrongConstant"})
    /* JADX INFO: renamed from: c */
    public void m39416c(C5488a2.c cVar, C5584y2 c5584y2) {
        C9844z.m39373b();
        if (this.f37117x != cVar) {
            this.f37117x = cVar;
            this.f37096c.m25019q0(cVar);
        }
        boolean z10 = this.f37116w == null || m39431r(c5584y2) != m39431r(this.f37116w);
        this.f37116w = c5584y2;
        m39406N();
        if (z10) {
            m39408P();
        }
        m39404L();
    }

    /* JADX INFO: renamed from: d */
    public void m39417d() {
        C9844z.m39373b();
        InterfaceC9885y interfaceC9885y = this.f37115v;
        if (interfaceC9885y != null) {
            interfaceC9885y.mo39455c(this.f37096c, this.f37098e, this.f37104k, this.f37106m);
        }
        this.f37096c.m25019q0(null);
        this.f37114u = null;
        this.f37117x = null;
        this.f37116w = null;
        m39407O();
    }

    /* JADX INFO: renamed from: e */
    public final void m39418e(InterfaceC8490i2.a<?> aVar, C0054c c0054c, c cVar) {
        C0052a c0052aM39431r;
        if (c0054c != null) {
            aVar.mo22810b(c0054c);
            return;
        }
        C5584y2 c5584y2 = this.f37116w;
        if (c5584y2 == null || (c0052aM39431r = m39431r(c5584y2)) == null) {
            return;
        }
        aVar.mo22810b(new C0054c.a().m118d(c0052aM39431r).m116a());
    }

    /* JADX INFO: renamed from: f */
    public final C5534m0 m39419f(AbstractC5571v1 abstractC5571v1, PointF pointF) {
        C5534m0.a aVarM25261a = new C5534m0.a(abstractC5571v1.m25365c(pointF.x, pointF.y, 0.16666667f), 1).m25261a(abstractC5571v1.m25365c(pointF.x, pointF.y, 0.25f), 2);
        long j10 = this.f37093P;
        return (j10 > 0 ? aVarM25261a.m25265e(j10, TimeUnit.NANOSECONDS) : aVarM25261a.m25263c()).m25262b();
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: g */
    public final C5566u0 m39420g(Integer num, Integer num2, Integer num3) {
        C5566u0.c cVar = new C5566u0.c();
        if (num != null) {
            cVar.m25336j(num.intValue());
        }
        if (num2 != null) {
            cVar.m25340n(num2.intValue());
        }
        if (num3 != null) {
            cVar.m25341o(num3.intValue());
        }
        m39418e(cVar, this.f37105l, null);
        Executor executor = this.f37102i;
        if (executor != null) {
            cVar.m25335i(executor);
        }
        int i10 = this.f37078A;
        if (i10 != -1) {
            cVar.mo22811c(i10);
        }
        return cVar.m25333f();
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: h */
    public final C5507f1 m39421h(Integer num) {
        C5507f1.b bVar = new C5507f1.b();
        if (num != null) {
            bVar.m25128i(num.intValue());
        }
        m39418e(bVar, this.f37099f, null);
        Executor executor = this.f37100g;
        if (executor != null) {
            bVar.m25131l(executor);
        }
        int i10 = this.f37078A;
        if (i10 != -1) {
            bVar.mo22811c(i10);
        }
        return bVar.m25126f();
    }

    /* JADX INFO: renamed from: i */
    public final C5488a2 m39422i() {
        C5488a2.a aVar = new C5488a2.a();
        m39418e(aVar, this.f37097d, null);
        aVar.m25027j(this.f37112s);
        return aVar.m25024f();
    }

    /* JADX INFO: renamed from: j */
    public C5580x2 m39423j() {
        if (!m39434u()) {
            C5555r1.m25289a("CameraController", "Camera not initialized.");
            return null;
        }
        if (!m39437x()) {
            C5555r1.m25289a("CameraController", "PreviewView not attached to CameraController.");
            return null;
        }
        m39409Q();
        C5580x2.a aVarM25472b = new C5580x2.a().m25472b(this.f37096c);
        if (m39436w()) {
            aVarM25472b.m25472b(this.f37098e);
        }
        if (m39435v()) {
            aVarM25472b.m25472b(this.f37104k);
        }
        if (m39439z()) {
            aVarM25472b.m25472b(this.f37106m);
        }
        aVarM25472b.m25475e(this.f37116w);
        Iterator<AbstractC5537n> it = this.f37089L.iterator();
        while (it.hasNext()) {
            aVarM25472b.m25471a(it.next());
        }
        return aVarM25472b.m25473c();
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: k */
    public final C4820p1<C4825r0> m39424k() {
        int iM39430q;
        C4825r0.i iVarM22929f = new C4825r0.i().m22929f(this.f37109p);
        C5584y2 c5584y2 = this.f37116w;
        if (c5584y2 != null && this.f37109p == C4825r0.f19301s0 && (iM39430q = m39430q(c5584y2)) != -1) {
            iVarM22929f.m22927d(iM39430q);
        }
        C4820p1.d dVarM22816k = new C4820p1.d(iVarM22929f.m22926c()).m22822q(this.f37113t).m22817l(this.f37110q).m22816k(this.f37111r);
        int i10 = this.f37078A;
        if (i10 != -1) {
            dVarM22816k.mo22811c(i10);
        }
        return dVarM22816k.m22813f();
    }

    /* JADX INFO: renamed from: l */
    public InterfaceFutureC10017x<Void> m39425l(boolean z10) {
        C9844z.m39373b();
        return !m39433t() ? this.f37086I.m39448c(Boolean.valueOf(z10)) : this.f37114u.mo18610c().mo25252a(z10);
    }

    /* JADX INFO: renamed from: m */
    public int m39426m() {
        C9844z.m39373b();
        return this.f37098e.m25119w0();
    }

    /* JADX INFO: renamed from: n */
    public int m39427n() {
        C9844z.m39373b();
        return this.f37098e.m25118v0();
    }

    /* JADX INFO: renamed from: o */
    public final String m39428o(C5569v c5569v) {
        if (c5569v == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("CameraSelector{");
        Integer numM25357d = c5569v.m25357d();
        if (numM25357d != null) {
            int iIntValue = numM25357d.intValue();
            if (iIntValue == 0) {
                sb2.append("lensFacing=FRONT");
            } else if (iIntValue == 1) {
                sb2.append("lensFacing=BACK");
            } else if (iIntValue != 2) {
                sb2.append("lensFacing=UNKNOWN(");
                sb2.append(numM25357d);
                sb2.append(")");
            } else {
                sb2.append("lensFacing=EXTERNAL");
            }
        } else {
            sb2.append("lensFacing=NOT_SPECIFIED");
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public C10580a m39429p() {
        Map<C10580a.a, C10580a> map = this.f37092O;
        C10580a.a aVar = C10580a.a.SCREEN_FLASH_VIEW;
        if (map.get(aVar) != null) {
            return this.f37092O.get(aVar);
        }
        Map<C10580a.a, C10580a> map2 = this.f37092O;
        C10580a.a aVar2 = C10580a.a.PREVIEW_VIEW;
        if (map2.get(aVar2) != null) {
            return this.f37092O.get(aVar2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[RETURN] */
    /* JADX INFO: renamed from: q */
    public final int m39430q(C5584y2 c5584y2) {
        int iMo6201d;
        boolean z10;
        int iM39267a;
        Rational rationalM25479a;
        int iM39268b = c5584y2 == null ? 0 : C9821c.m39268b(c5584y2.m25481c());
        try {
            InterfaceC9885y interfaceC9885y = this.f37115v;
            if (interfaceC9885y != null) {
                InterfaceC5561t interfaceC5561tMo39453a = interfaceC9885y.mo39453a(this.f37094a);
                iMo6201d = interfaceC5561tMo39453a.mo6201d();
                try {
                    if (interfaceC5561tMo39453a.mo25311i() != 1) {
                        z10 = false;
                    }
                } catch (IllegalArgumentException e10) {
                    e = e10;
                    C5555r1.m25301m("CameraController", "Failed to retrieve CameraInfo for selector: " + m39428o(this.f37094a), e);
                }
                iM39267a = C9821c.m39267a(iM39268b, iMo6201d, z10);
                rationalM25479a = c5584y2.m25479a();
                if (iM39267a != 90 || iM39267a == 270) {
                    rationalM25479a = new Rational(rationalM25479a.getDenominator(), rationalM25479a.getNumerator());
                }
                if (rationalM25479a.equals(C9818a.f36961a)) {
                    return 0;
                }
                if (rationalM25479a.equals(C9818a.f36963c)) {
                    return 1;
                }
                return -1;
            }
            iMo6201d = 0;
        } catch (IllegalArgumentException e11) {
            e = e11;
            iMo6201d = 0;
        }
        z10 = true;
        iM39267a = C9821c.m39267a(iM39268b, iMo6201d, z10);
        rationalM25479a = c5584y2.m25479a();
        if (iM39267a != 90) {
            rationalM25479a = new Rational(rationalM25479a.getDenominator(), rationalM25479a.getNumerator());
        } else {
            rationalM25479a = new Rational(rationalM25479a.getDenominator(), rationalM25479a.getNumerator());
        }
        if (rationalM25479a.equals(C9818a.f36961a)) {
            return 0;
        }
        if (rationalM25479a.equals(C9818a.f36963c)) {
            return 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public final C0052a m39431r(C5584y2 c5584y2) {
        int iM39430q = m39430q(c5584y2);
        if (iM39430q != -1) {
            return new C0052a(iM39430q, 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC0676a0<InterfaceC5588z2> m39432s() {
        C9844z.m39373b();
        return this.f37082E;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m39433t() {
        return this.f37114u != null;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m39434u() {
        return this.f37115v != null;
    }

    /* JADX INFO: renamed from: v */
    public boolean m39435v() {
        C9844z.m39373b();
        return m39438y(2);
    }

    /* JADX INFO: renamed from: w */
    public boolean m39436w() {
        C9844z.m39373b();
        return m39438y(1);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m39437x() {
        return (this.f37117x == null || this.f37116w == null) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m39438y(int i10) {
        return (i10 & this.f37095b) != 0;
    }

    /* JADX INFO: renamed from: z */
    public boolean m39439z() {
        C9844z.m39373b();
        return m39438y(4);
    }

    public AbstractC9861i(Context context, InterfaceFutureC10017x<InterfaceC9885y> interfaceFutureC10017x) {
        this.f37094a = C5569v.f21757d;
        this.f37095b = 3;
        this.f37107n = null;
        this.f37108o = new HashMap();
        this.f37109p = C4825r0.f19301s0;
        this.f37110q = 0;
        C5526k0 c5526k0 = C5526k0.f21668c;
        this.f37111r = c5526k0;
        this.f37112s = c5526k0;
        this.f37113t = AbstractC8548t3.f32666a;
        this.f37078A = -1;
        this.f37079B = true;
        this.f37080C = true;
        this.f37082E = new C9865k<>();
        this.f37083F = new C9865k<>();
        C0685d0<C9866k0> c0685d0 = new C0685d0<>(new C9866k0(0, null));
        this.f37084G = c0685d0;
        this.f37085H = C9831m.m39352a(c0685d0, new InterfaceC11160a() { // from class: p1.f
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return Integer.valueOf(((C9866k0) obj).getFocusState());
            }
        });
        this.f37086I = new C9871n<>();
        this.f37087J = new C9871n<>();
        this.f37088K = new C9871n<>();
        this.f37089L = new HashSet();
        this.f37092O = new HashMap();
        this.f37093P = TimeUnit.MILLISECONDS.toNanos(5000L);
        Context contextM39276a = C9824f.m39276a(context);
        this.f37090M = contextM39276a;
        this.f37096c = m39422i();
        this.f37098e = m39421h(null);
        this.f37104k = m39420g(null, null, null);
        this.f37106m = m39424k();
        this.f37091N = C10577n.m41853x(interfaceFutureC10017x, new InterfaceC11160a() { // from class: p1.g
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return AbstractC9861i.m39391a(this.f37071a, (InterfaceC9885y) obj);
            }
        }, C10212c.m40918e());
        this.f37118y = new C9848b0(contextM39276a);
        this.f37119z = new C9848b0.b() { // from class: p1.h
            @Override // p354p1.C9848b0.b
            /* JADX INFO: renamed from: a */
            public final void mo39381a(int i10) {
                AbstractC9861i.m39392b(this.f37073a, i10);
            }
        };
    }
}
