package p291m9;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC1806a;
import com.google.android.gms.tasks.Task;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p046cb.HandlerC1530j;
import p242k9.C7038b;
import p242k9.C7044e;
import p268l9.AbstractC7486g;
import p329o9.AbstractC9150j;
import p329o9.C9157l0;
import p329o9.C9168p;
import p329o9.C9177s;
import p329o9.C9180t;
import p329o9.C9183u;
import p329o9.C9189w;
import p329o9.C9192x;
import p329o9.InterfaceC9195y;
import p457tb.C11292k;
import p501v9.C12003i;
import p519w1.C12397b;

/* JADX INFO: renamed from: m9.f */
/* JADX INFO: loaded from: classes.dex */
public class C7921f implements Handler.Callback {

    /* JADX INFO: renamed from: u */
    @NonNull
    public static final Status f29907u = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: v */
    public static final Status f29908v = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: w */
    public static final Object f29909w = new Object();

    /* JADX INFO: renamed from: x */
    public static C7921f f29910x;

    /* JADX INFO: renamed from: c */
    public C9189w f29913c;

    /* JADX INFO: renamed from: d */
    public InterfaceC9195y f29914d;

    /* JADX INFO: renamed from: e */
    public final Context f29915e;

    /* JADX INFO: renamed from: f */
    public final C7044e f29916f;

    /* JADX INFO: renamed from: g */
    public final C9157l0 f29917g;

    /* JADX INFO: renamed from: s */
    public final Handler f29924s;

    /* JADX INFO: renamed from: t */
    public volatile boolean f29925t;

    /* JADX INFO: renamed from: a */
    public long f29911a = 10000;

    /* JADX INFO: renamed from: b */
    public boolean f29912b = false;

    /* JADX INFO: renamed from: h */
    public final AtomicInteger f29918h = new AtomicInteger(1);

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f29919i = new AtomicInteger(0);

    /* JADX INFO: renamed from: o */
    public final Map f29920o = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: p */
    public C7906a0 f29921p = null;

    /* JADX INFO: renamed from: q */
    public final Set f29922q = new C12397b();

    /* JADX INFO: renamed from: r */
    public final Set f29923r = new C12397b();

    public C7921f(Context context, Looper looper, C7044e c7044e) {
        this.f29925t = true;
        this.f29915e = context;
        HandlerC1530j handlerC1530j = new HandlerC1530j(looper, this);
        this.f29924s = handlerC1530j;
        this.f29916f = c7044e;
        this.f29917g = new C9157l0(c7044e);
        if (C12003i.m46541a(context)) {
            this.f29925t = false;
        }
        handlerC1530j.sendMessage(handlerC1530j.obtainMessage(6));
    }

    /* JADX INFO: renamed from: a */
    public static void m32444a() {
        synchronized (f29909w) {
            try {
                C7921f c7921f = f29910x;
                if (c7921f != null) {
                    c7921f.f29919i.incrementAndGet();
                    Handler handler = c7921f.f29924s;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static Status m32446g(C7909b c7909b, C7038b c7038b) {
        return new Status(c7038b, "API: " + c7909b.m32428b() + " is not available on this device. Connection failed with: " + String.valueOf(c7038b));
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public static C7921f m32454u() {
        C7921f c7921f;
        synchronized (f29909w) {
            C9177s.m37508m(f29910x, "Must guarantee manager is non-null before using getInstance");
            c7921f = f29910x;
        }
        return c7921f;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: v */
    public static C7921f m32455v(@NonNull Context context) {
        C7921f c7921f;
        synchronized (f29909w) {
            try {
                if (f29910x == null) {
                    f29910x = new C7921f(context.getApplicationContext(), AbstractC9150j.m37453b().getLooper(), C7044e.m29535o());
                }
                c7921f = f29910x;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7921f;
    }

    /* JADX INFO: renamed from: E */
    public final void m32457E(@NonNull AbstractC7486g abstractC7486g, int i10, @NonNull AbstractC1806a abstractC1806a) {
        this.f29924s.sendMessage(this.f29924s.obtainMessage(4, new C7970v0(new C7938k1(i10, abstractC1806a), this.f29919i.get(), abstractC7486g)));
    }

    /* JADX INFO: renamed from: F */
    public final void m32458F(@NonNull AbstractC7486g abstractC7486g, int i10, @NonNull AbstractC7966u abstractC7966u, @NonNull C11292k c11292k, @NonNull InterfaceC7960s interfaceC7960s) {
        m32470k(c11292k, abstractC7966u.m32594f(), abstractC7486g);
        this.f29924s.sendMessage(this.f29924s.obtainMessage(4, new C7970v0(new C7944m1(i10, abstractC7966u, c11292k, interfaceC7960s), this.f29919i.get(), abstractC7486g)));
    }

    /* JADX INFO: renamed from: G */
    public final void m32459G(C9168p c9168p, int i10, long j10, int i11) {
        this.f29924s.sendMessage(this.f29924s.obtainMessage(18, new C7967u0(c9168p, i10, j10, i11)));
    }

    /* JADX INFO: renamed from: H */
    public final void m32460H(@NonNull C7038b c7038b, int i10) {
        if (m32466f(c7038b, i10)) {
            return;
        }
        Handler handler = this.f29924s;
        handler.sendMessage(handler.obtainMessage(5, i10, 0, c7038b));
    }

    /* JADX INFO: renamed from: I */
    public final void m32461I() {
        Handler handler = this.f29924s;
        handler.sendMessage(handler.obtainMessage(3));
    }

    /* JADX INFO: renamed from: J */
    public final void m32462J(@NonNull AbstractC7486g abstractC7486g) {
        Handler handler = this.f29924s;
        handler.sendMessage(handler.obtainMessage(7, abstractC7486g));
    }

    /* JADX INFO: renamed from: b */
    public final void m32463b(@NonNull C7906a0 c7906a0) {
        synchronized (f29909w) {
            try {
                if (this.f29921p != c7906a0) {
                    this.f29921p = c7906a0;
                    this.f29922q.clear();
                }
                this.f29922q.addAll(c7906a0.m32421t());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m32464c(@NonNull C7906a0 c7906a0) {
        synchronized (f29909w) {
            try {
                if (this.f29921p == c7906a0) {
                    this.f29921p = null;
                    this.f29922q.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m32465e() {
        if (this.f29912b) {
            return false;
        }
        C9183u c9183uM37520a = C9180t.m37519b().m37520a();
        if (c9183uM37520a != null && !c9183uM37520a.m37526C3()) {
            return false;
        }
        int iM37468a = this.f29917g.m37468a(this.f29915e, 203400000);
        return iM37468a == -1 || iM37468a == 0;
    }

    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: f */
    public final boolean m32466f(C7038b c7038b, int i10) {
        return this.f29916f.m29555y(this.f29915e, c7038b, i10);
    }

    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: h */
    public final C7934j0 m32467h(AbstractC7486g abstractC7486g) {
        Map map = this.f29920o;
        C7909b c7909bMo31219v = abstractC7486g.mo31219v();
        C7934j0 c7934j0 = (C7934j0) map.get(c7909bMo31219v);
        if (c7934j0 == null) {
            c7934j0 = new C7934j0(this, abstractC7486g);
            this.f29920o.put(c7909bMo31219v, c7934j0);
        }
        if (c7934j0.m32520a()) {
            this.f29923r.add(c7909bMo31219v);
        }
        c7934j0.m32510C();
        return c7934j0;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x0220  */
    /* JADX WARN: Code duplicated, block: B:67:0x022d  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ef, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x022d, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        int i10 = message.what;
        C7934j0 c7934j0 = null;
        switch (i10) {
            case 1:
                this.f29911a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f29924s.removeMessages(12);
                for (C7909b c7909b : this.f29920o.keySet()) {
                    Handler handler = this.f29924s;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c7909b), this.f29911a);
                }
                return true;
            case 2:
                C7953p1 c7953p1 = (C7953p1) message.obj;
                for (C7909b c7909b2 : c7953p1.m32578b()) {
                    C7934j0 c7934j1 = (C7934j0) this.f29920o.get(c7909b2);
                    if (c7934j1 == null) {
                        c7953p1.m32579c(c7909b2, new C7038b(13), null);
                        return true;
                    }
                    if (c7934j1.m32519N()) {
                        c7953p1.m32579c(c7909b2, C7038b.f27699k, c7934j1.m32538t().getEndpointPackageName());
                    } else {
                        C7038b c7038bM32537r = c7934j1.m32537r();
                        if (c7038bM32537r != null) {
                            c7953p1.m32579c(c7909b2, c7038bM32537r, null);
                        } else {
                            c7934j1.m32515H(c7953p1);
                            c7934j1.m32510C();
                        }
                    }
                }
                return true;
            case 3:
                for (C7934j0 c7934j2 : this.f29920o.values()) {
                    c7934j2.m32509B();
                    c7934j2.m32510C();
                }
                return true;
            case 4:
            case 8:
            case 13:
                C7970v0 c7970v0 = (C7970v0) message.obj;
                C7934j0 c7934j0M32467h = (C7934j0) this.f29920o.get(c7970v0.f30030c.mo31219v());
                if (c7934j0M32467h == null) {
                    c7934j0M32467h = m32467h(c7970v0.f30030c);
                }
                if (!c7934j0M32467h.m32520a() || this.f29919i.get() == c7970v0.f30029b) {
                    c7934j0M32467h.m32511D(c7970v0.f30028a);
                } else {
                    c7970v0.f30028a.mo32496a(f29907u);
                    c7934j0M32467h.m32517J();
                }
                return true;
            case 5:
                int i11 = message.arg1;
                C7038b c7038b = (C7038b) message.obj;
                for (C7934j0 c7934j3 : this.f29920o.values()) {
                    if (c7934j3.m32535p() == i11) {
                        c7934j0 = c7934j3;
                        if (c7934j0 != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                        } else if (c7038b.m29526B3() == 13) {
                            c7934j0.m32524e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f29916f.mo29539e(c7038b.m29526B3()) + ": " + c7038b.m29527C3()));
                        } else {
                            c7934j0.m32524e(m32446g(c7934j0.f29945c, c7038b));
                        }
                        return true;
                    }
                }
                if (c7934j0 != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i11 + " while trying to fail enqueued calls.", new Exception());
                } else if (c7038b.m29526B3() == 13) {
                    c7934j0.m32524e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f29916f.mo29539e(c7038b.m29526B3()) + ": " + c7038b.m29527C3()));
                } else {
                    c7934j0.m32524e(m32446g(c7934j0.f29945c, c7038b));
                }
                return true;
            case 6:
                if (this.f29915e.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C7912c.m32432c((Application) this.f29915e.getApplicationContext());
                    ComponentCallbacks2C7912c.m32431b().m32433a(new C7919e0(this));
                    if (!ComponentCallbacks2C7912c.m32431b().m32435e(true)) {
                        this.f29911a = 300000L;
                    }
                }
                return true;
            case 7:
                m32467h((AbstractC7486g) message.obj);
                return true;
            case 9:
                if (this.f29920o.containsKey(message.obj)) {
                    ((C7934j0) this.f29920o.get(message.obj)).m32516I();
                }
                return true;
            case 10:
                Iterator it = this.f29923r.iterator();
                while (it.hasNext()) {
                    C7934j0 c7934j4 = (C7934j0) this.f29920o.remove((C7909b) it.next());
                    if (c7934j4 != null) {
                        c7934j4.m32517J();
                    }
                }
                this.f29923r.clear();
                return true;
            case 11:
                if (this.f29920o.containsKey(message.obj)) {
                    ((C7934j0) this.f29920o.get(message.obj)).m32518K();
                }
                return true;
            case 12:
                if (this.f29920o.containsKey(message.obj)) {
                    ((C7934j0) this.f29920o.get(message.obj)).m32521b();
                }
                return true;
            case 14:
                C7910b0 c7910b0 = (C7910b0) message.obj;
                C7909b c7909bM32429a = c7910b0.m32429a();
                if (this.f29920o.containsKey(c7909bM32429a)) {
                    c7910b0.m32430b().m44264c(Boolean.valueOf(((C7934j0) this.f29920o.get(c7909bM32429a)).m32534o(false)));
                } else {
                    c7910b0.m32430b().m44264c(Boolean.FALSE);
                }
                return true;
            case 15:
                C7940l0 c7940l0 = (C7940l0) message.obj;
                if (this.f29920o.containsKey(c7940l0.f29962a)) {
                    C7934j0.m32508z((C7934j0) this.f29920o.get(c7940l0.f29962a), c7940l0);
                }
                return true;
            case 16:
                C7940l0 c7940l1 = (C7940l0) message.obj;
                if (this.f29920o.containsKey(c7940l1.f29962a)) {
                    C7934j0.m32500A((C7934j0) this.f29920o.get(c7940l1.f29962a), c7940l1);
                }
                return true;
            case 17:
                m32469j();
                return true;
            case MlKitException.UNSUPPORTED /* 18 */:
                C7967u0 c7967u0 = (C7967u0) message.obj;
                if (c7967u0.f30026c == 0) {
                    m32468i().mo37543g(new C9189w(c7967u0.f30025b, Arrays.asList(c7967u0.f30024a)));
                } else {
                    C9189w c9189w = this.f29913c;
                    if (c9189w != null) {
                        List listM37534B3 = c9189w.m37534B3();
                        if (c9189w.m37533A3() != c7967u0.f30025b || (listM37534B3 != null && listM37534B3.size() >= c7967u0.f30027d)) {
                            this.f29924s.removeMessages(17);
                            m32469j();
                        } else {
                            this.f29913c.m37535C3(c7967u0.f30024a);
                        }
                    }
                    if (this.f29913c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c7967u0.f30024a);
                        this.f29913c = new C9189w(c7967u0.f30025b, arrayList);
                        Handler handler2 = this.f29924s;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), c7967u0.f30026c);
                    }
                }
                return true;
            case 19:
                this.f29912b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i10);
                return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC9195y m32468i() {
        if (this.f29914d == null) {
            this.f29914d = C9192x.m37536a(this.f29915e);
        }
        return this.f29914d;
    }

    /* JADX INFO: renamed from: j */
    public final void m32469j() {
        C9189w c9189w = this.f29913c;
        if (c9189w != null) {
            if (c9189w.m37533A3() > 0 || m32465e()) {
                m32468i().mo37543g(c9189w);
            }
            this.f29913c = null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m32470k(C11292k c11292k, int i10, AbstractC7486g abstractC7486g) {
        C7964t0 c7964t0M32584a;
        if (i10 == 0 || (c7964t0M32584a = C7964t0.m32584a(this, i10, abstractC7486g.mo31219v())) == null) {
            return;
        }
        Task taskM44262a = c11292k.m44262a();
        final Handler handler = this.f29924s;
        handler.getClass();
        taskM44262a.mo12259c(new Executor() { // from class: m9.d0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, c7964t0M32584a);
    }

    /* JADX INFO: renamed from: l */
    public final int m32471l() {
        return this.f29918h.getAndIncrement();
    }

    /* JADX INFO: renamed from: t */
    public final C7934j0 m32472t(C7909b c7909b) {
        return (C7934j0) this.f29920o.get(c7909b);
    }

    @NonNull
    /* JADX INFO: renamed from: x */
    public final Task m32473x(@NonNull Iterable iterable) {
        C7953p1 c7953p1 = new C7953p1(iterable);
        this.f29924s.sendMessage(this.f29924s.obtainMessage(2, c7953p1));
        return c7953p1.m32577a();
    }

    @NonNull
    /* JADX INFO: renamed from: y */
    public final Task m32474y(@NonNull AbstractC7486g abstractC7486g, @NonNull AbstractC7948o abstractC7948o, @NonNull AbstractC7972w abstractC7972w, @NonNull Runnable runnable) {
        C11292k c11292k = new C11292k();
        m32470k(c11292k, abstractC7948o.m32563e(), abstractC7486g);
        this.f29924s.sendMessage(this.f29924s.obtainMessage(8, new C7970v0(new C7941l1(new C7973w0(abstractC7948o, abstractC7972w, runnable), c11292k), this.f29919i.get(), abstractC7486g)));
        return c11292k.m44262a();
    }

    @NonNull
    /* JADX INFO: renamed from: z */
    public final Task m32475z(@NonNull AbstractC7486g abstractC7486g, @NonNull C7936k.a aVar, int i10) {
        C11292k c11292k = new C11292k();
        m32470k(c11292k, i10, abstractC7486g);
        this.f29924s.sendMessage(this.f29924s.obtainMessage(13, new C7970v0(new C7947n1(aVar, c11292k), this.f29919i.get(), abstractC7486g)));
        return c11292k.m44262a();
    }
}
