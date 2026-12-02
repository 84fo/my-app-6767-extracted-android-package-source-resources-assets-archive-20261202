package bg;

import ag.InterfaceC0177b;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import cg.InterfaceC1643a;
import com.google.android.gms.tasks.Task;
import eg.AbstractC4227d;
import eg.AbstractC4229f;
import eg.C4226c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p076dg.AbstractC3840d;
import p076dg.C3838b;
import p076dg.C3839c;
import p173hf.C6187e;
import p329o9.C9177s;
import p335of.C9668x;
import p457tb.C11292k;
import p457tb.C11296m;
import p591yf.InterfaceC13252i;

/* JADX INFO: renamed from: bg.g */
/* JADX INFO: loaded from: classes2.dex */
public class C1234g implements InterfaceC1235h {

    /* JADX INFO: renamed from: m */
    public static final Object f5073m = new Object();

    /* JADX INFO: renamed from: n */
    public static final ThreadFactory f5074n = new a();

    /* JADX INFO: renamed from: a */
    public final C6187e f5075a;

    /* JADX INFO: renamed from: b */
    public final C4226c f5076b;

    /* JADX INFO: renamed from: c */
    public final C3839c f5077c;

    /* JADX INFO: renamed from: d */
    public final C1243p f5078d;

    /* JADX INFO: renamed from: e */
    public final C9668x<C3838b> f5079e;

    /* JADX INFO: renamed from: f */
    public final C1241n f5080f;

    /* JADX INFO: renamed from: g */
    public final Object f5081g;

    /* JADX INFO: renamed from: h */
    public final ExecutorService f5082h;

    /* JADX INFO: renamed from: i */
    public final Executor f5083i;

    /* JADX INFO: renamed from: j */
    public String f5084j;

    /* JADX INFO: renamed from: k */
    public Set<InterfaceC1643a> f5085k;

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC1242o> f5086l;

    /* JADX INFO: renamed from: bg.g$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f5087a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f5087a.getAndIncrement())));
        }
    }

    /* JADX INFO: renamed from: bg.g$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5088a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f5089b;

        static {
            int[] iArr = new int[AbstractC4229f.b.values().length];
            f5089b = iArr;
            try {
                iArr[AbstractC4229f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5089b[AbstractC4229f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5089b[AbstractC4229f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AbstractC4227d.b.values().length];
            f5088a = iArr2;
            try {
                iArr2[AbstractC4227d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5088a[AbstractC4227d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    public C1234g(final C6187e c6187e, @NonNull InterfaceC0177b<InterfaceC13252i> interfaceC0177b, @NonNull ExecutorService executorService, @NonNull Executor executor) {
        this(executorService, executor, c6187e, new C4226c(c6187e.m26823j(), interfaceC0177b), new C3839c(c6187e), C1243p.m6709c(), new C9668x(new InterfaceC0177b() { // from class: bg.c
            @Override // ag.InterfaceC0177b
            public final Object get() {
                return C1234g.m6677e(c6187e);
            }
        }), new C1241n());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C3838b m6677e(C6187e c6187e) {
        return new C3838b(c6187e);
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public static C1234g m6678p() {
        return m6679q(C6187e.m26815l());
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public static C1234g m6679q(@NonNull C6187e c6187e) {
        C9177s.m37497b(c6187e != null, "Null is not a valid value of FirebaseApp.");
        return (C1234g) c6187e.m26822i(InterfaceC1235h.class);
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m6680A(String str) {
        this.f5084j = str;
    }

    /* JADX INFO: renamed from: B */
    public final synchronized void m6681B(AbstractC3840d abstractC3840d, AbstractC3840d abstractC3840d2) {
        if (this.f5085k.size() != 0 && !TextUtils.equals(abstractC3840d.mo19555d(), abstractC3840d2.mo19555d())) {
            Iterator<InterfaceC1643a> it = this.f5085k.iterator();
            while (it.hasNext()) {
                it.next().m8993a(abstractC3840d2.mo19555d());
            }
        }
    }

    @Override // bg.InterfaceC1235h
    @NonNull
    /* JADX INFO: renamed from: a */
    public Task<AbstractC1240m> mo6682a(final boolean z10) {
        m6697v();
        Task<AbstractC1240m> taskM6683f = m6683f();
        this.f5082h.execute(new Runnable() { // from class: bg.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f5071a.m6687j(z10);
            }
        });
        return taskM6683f;
    }

    /* JADX INFO: renamed from: f */
    public final Task<AbstractC1240m> m6683f() {
        C11292k c11292k = new C11292k();
        m6685h(new C1238k(this.f5078d, c11292k));
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: g */
    public final Task<String> m6684g() {
        C11292k c11292k = new C11292k();
        m6685h(new C1239l(c11292k));
        return c11292k.m44262a();
    }

    @Override // bg.InterfaceC1235h
    @NonNull
    public Task<String> getId() {
        m6697v();
        String strM6691n = m6691n();
        if (strM6691n != null) {
            return C11296m.m44272f(strM6691n);
        }
        Task<String> taskM6684g = m6684g();
        this.f5082h.execute(new Runnable() { // from class: bg.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f5068a.m6687j(false);
            }
        });
        return taskM6684g;
    }

    /* JADX INFO: renamed from: h */
    public final void m6685h(InterfaceC1242o interfaceC1242o) {
        synchronized (this.f5081g) {
            this.f5086l.add(interfaceC1242o);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6686i(boolean z10) {
        AbstractC3840d abstractC3840dM6699x;
        AbstractC3840d abstractC3840dM6693r = m6693r();
        try {
            if (abstractC3840dM6693r.m19584i() || abstractC3840dM6693r.m19587l()) {
                abstractC3840dM6699x = m6699x(abstractC3840dM6693r);
            } else {
                if (!z10 && !this.f5078d.m6716f(abstractC3840dM6693r)) {
                    return;
                }
                abstractC3840dM6699x = m6688k(abstractC3840dM6693r);
            }
            m6696u(abstractC3840dM6699x);
            m6681B(abstractC3840dM6693r, abstractC3840dM6699x);
            if (abstractC3840dM6699x.m19586k()) {
                m6680A(abstractC3840dM6699x.mo19555d());
            }
            if (abstractC3840dM6699x.m19584i()) {
                m6700y(new C1236i(C1236i.a.BAD_CONFIG));
            } else if (abstractC3840dM6699x.m19585j()) {
                m6700y(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                m6701z(abstractC3840dM6699x);
            }
        } catch (C1236i e10) {
            m6700y(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m6687j(final boolean z10) {
        AbstractC3840d abstractC3840dM6694s = m6694s();
        if (z10) {
            abstractC3840dM6694s = abstractC3840dM6694s.m19590p();
        }
        m6701z(abstractC3840dM6694s);
        this.f5083i.execute(new Runnable() { // from class: bg.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f5069a.m6686i(z10);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC3840d m6688k(@NonNull AbstractC3840d abstractC3840d) throws C1236i {
        AbstractC4229f abstractC4229fM20785e = this.f5076b.m20785e(m6689l(), abstractC3840d.mo19555d(), m6695t(), abstractC3840d.mo19557f());
        int i10 = b.f5089b[abstractC4229fM20785e.mo20767b().ordinal()];
        if (i10 == 1) {
            return abstractC3840d.m19589o(abstractC4229fM20785e.mo20768c(), abstractC4229fM20785e.mo20769d(), this.f5078d.m6714b());
        }
        if (i10 == 2) {
            return abstractC3840d.m19591q("BAD CONFIG");
        }
        if (i10 != 3) {
            throw new C1236i("Firebase Installations Service is unavailable. Please try again later.", C1236i.a.UNAVAILABLE);
        }
        m6680A(null);
        return abstractC3840d.m19592r();
    }

    /* JADX INFO: renamed from: l */
    public String m6689l() {
        return this.f5075a.m26825n().m26839b();
    }

    /* JADX INFO: renamed from: m */
    public String m6690m() {
        return this.f5075a.m26825n().m26840c();
    }

    /* JADX INFO: renamed from: n */
    public final synchronized String m6691n() {
        return this.f5084j;
    }

    /* JADX INFO: renamed from: o */
    public final C3838b m6692o() {
        return this.f5079e.get();
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC3840d m6693r() {
        AbstractC3840d abstractC3840dM19581d;
        synchronized (f5073m) {
            try {
                C1229b c1229bM6672a = C1229b.m6672a(this.f5075a.m26823j(), "generatefid.lock");
                try {
                    abstractC3840dM19581d = this.f5077c.m19581d();
                    if (c1229bM6672a != null) {
                        c1229bM6672a.m6673b();
                    }
                } catch (Throwable th2) {
                    if (c1229bM6672a != null) {
                        c1229bM6672a.m6673b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return abstractC3840dM19581d;
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC3840d m6694s() {
        AbstractC3840d abstractC3840dM19581d;
        synchronized (f5073m) {
            try {
                C1229b c1229bM6672a = C1229b.m6672a(this.f5075a.m26823j(), "generatefid.lock");
                try {
                    abstractC3840dM19581d = this.f5077c.m19581d();
                    if (abstractC3840dM19581d.m19585j()) {
                        abstractC3840dM19581d = this.f5077c.m19579b(abstractC3840dM19581d.m19594t(m6698w(abstractC3840dM19581d)));
                    }
                    if (c1229bM6672a != null) {
                        c1229bM6672a.m6673b();
                    }
                } catch (Throwable th2) {
                    if (c1229bM6672a != null) {
                        c1229bM6672a.m6673b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return abstractC3840dM19581d;
    }

    /* JADX INFO: renamed from: t */
    public String m6695t() {
        return this.f5075a.m26825n().m26842e();
    }

    /* JADX INFO: renamed from: u */
    public final void m6696u(AbstractC3840d abstractC3840d) {
        synchronized (f5073m) {
            try {
                C1229b c1229bM6672a = C1229b.m6672a(this.f5075a.m26823j(), "generatefid.lock");
                try {
                    this.f5077c.m19579b(abstractC3840d);
                    if (c1229bM6672a != null) {
                        c1229bM6672a.m6673b();
                    }
                } catch (Throwable th2) {
                    if (c1229bM6672a != null) {
                        c1229bM6672a.m6673b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m6697v() {
        C9177s.m37502g(m6690m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C9177s.m37502g(m6695t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C9177s.m37502g(m6689l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C9177s.m37497b(C1243p.m6712h(m6690m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C9177s.m37497b(C1243p.m6711g(m6689l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* JADX INFO: renamed from: w */
    public final String m6698w(AbstractC3840d abstractC3840d) {
        if ((!this.f5075a.m26824m().equals("CHIME_ANDROID_SDK") && !this.f5075a.m26829u()) || !abstractC3840d.m19588m()) {
            return this.f5080f.m6708a();
        }
        String strM19574f = m6692o().m19574f();
        return TextUtils.isEmpty(strM19574f) ? this.f5080f.m6708a() : strM19574f;
    }

    /* JADX INFO: renamed from: x */
    public final AbstractC3840d m6699x(AbstractC3840d abstractC3840d) throws C1236i {
        AbstractC4227d abstractC4227dM20784d = this.f5076b.m20784d(m6689l(), abstractC3840d.mo19555d(), m6695t(), m6690m(), (abstractC3840d.mo19555d() == null || abstractC3840d.mo19555d().length() != 11) ? null : m6692o().m19577i());
        int i10 = b.f5088a[abstractC4227dM20784d.mo20759e().ordinal()];
        if (i10 == 1) {
            return abstractC3840d.m19593s(abstractC4227dM20784d.mo20757c(), abstractC4227dM20784d.mo20758d(), this.f5078d.m6714b(), abstractC4227dM20784d.mo20756b().mo20768c(), abstractC4227dM20784d.mo20756b().mo20769d());
        }
        if (i10 == 2) {
            return abstractC3840d.m19591q("BAD CONFIG");
        }
        throw new C1236i("Firebase Installations Service is unavailable. Please try again later.", C1236i.a.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: y */
    public final void m6700y(Exception exc) {
        synchronized (this.f5081g) {
            try {
                Iterator<InterfaceC1242o> it = this.f5086l.iterator();
                while (it.hasNext()) {
                    if (it.next().mo6703a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m6701z(AbstractC3840d abstractC3840d) {
        synchronized (this.f5081g) {
            try {
                Iterator<InterfaceC1242o> it = this.f5086l.iterator();
                while (it.hasNext()) {
                    if (it.next().mo6704b(abstractC3840d)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    public C1234g(ExecutorService executorService, Executor executor, C6187e c6187e, C4226c c4226c, C3839c c3839c, C1243p c1243p, C9668x<C3838b> c9668x, C1241n c1241n) {
        this.f5081g = new Object();
        this.f5085k = new HashSet();
        this.f5086l = new ArrayList();
        this.f5075a = c6187e;
        this.f5076b = c4226c;
        this.f5077c = c3839c;
        this.f5078d = c1243p;
        this.f5079e = c9668x;
        this.f5080f = c1241n;
        this.f5082h = executorService;
        this.f5083i = executor;
    }
}
