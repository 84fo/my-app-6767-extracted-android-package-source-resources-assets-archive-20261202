package p173hf;

import ag.InterfaceC0177b;
import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import gg.C5930a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kg.C7167b;
import kg.C7168c;
import p291m9.ComponentCallbacks2C7912c;
import p329o9.C9171q;
import p329o9.C9177s;
import p335of.C9643c;
import p335of.C9649f;
import p335of.C9659o;
import p335of.C9668x;
import p354p1.C9880t;
import p467u2.C11593p;
import p501v9.C11997c;
import p501v9.C12007m;
import p501v9.C12008n;
import p519w1.C12396a;
import p560xf.InterfaceC12841c;
import p591yf.C13249f;
import pf.EnumC10021a0;

/* JADX INFO: renamed from: hf.e */
/* JADX INFO: loaded from: classes2.dex */
public class C6187e {

    /* JADX INFO: renamed from: k */
    public static final Object f23573k = new Object();

    /* JADX INFO: renamed from: l */
    public static final Map<String, C6187e> f23574l = new C12396a();

    /* JADX INFO: renamed from: a */
    public final Context f23575a;

    /* JADX INFO: renamed from: b */
    public final String f23576b;

    /* JADX INFO: renamed from: c */
    public final C6193k f23577c;

    /* JADX INFO: renamed from: d */
    public final C9659o f23578d;

    /* JADX INFO: renamed from: g */
    public final C9668x<C5930a> f23581g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC0177b<C13249f> f23582h;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f23579e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f23580f = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    public final List<a> f23583i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    public final List<Object> f23584j = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: hf.e$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26807a(boolean z10);
    }

    /* JADX INFO: renamed from: hf.e$b */
    @TargetApi(14)
    public static class b implements ComponentCallbacks2C7912c.a {

        /* JADX INFO: renamed from: a */
        public static AtomicReference<b> f23585a = new AtomicReference<>();

        /* JADX INFO: renamed from: c */
        public static void m26832c(Context context) {
            if (C12007m.m46554a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f23585a.get() == null) {
                    b bVar = new b();
                    if (C9880t.m39450a(f23585a, null, bVar)) {
                        ComponentCallbacks2C7912c.m32432c(application);
                        ComponentCallbacks2C7912c.m32431b().m32433a(bVar);
                    }
                }
            }
        }

        @Override // p291m9.ComponentCallbacks2C7912c.a
        /* JADX INFO: renamed from: a */
        public void mo26833a(boolean z10) {
            synchronized (C6187e.f23573k) {
                try {
                    ArrayList arrayList = new ArrayList(C6187e.f23574l.values());
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        C6187e c6187e = (C6187e) obj;
                        if (c6187e.f23579e.get()) {
                            c6187e.m26830w(z10);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: hf.e$c */
    @TargetApi(24)
    public static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b */
        public static AtomicReference<c> f23586b = new AtomicReference<>();

        /* JADX INFO: renamed from: a */
        public final Context f23587a;

        public c(Context context) {
            this.f23587a = context;
        }

        /* JADX INFO: renamed from: b */
        public static void m26835b(Context context) {
            if (f23586b.get() == null) {
                c cVar = new c(context);
                if (C9880t.m39450a(f23586b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m26836c() {
            this.f23587a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (C6187e.f23573k) {
                try {
                    Iterator<C6187e> it = C6187e.f23574l.values().iterator();
                    while (it.hasNext()) {
                        it.next().m26827p();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            m26836c();
        }
    }

    public C6187e(final Context context, String str, C6193k c6193k) {
        this.f23575a = (Context) C9177s.m37507l(context);
        this.f23576b = C9177s.m37501f(str);
        this.f23577c = (C6193k) C9177s.m37507l(c6193k);
        AbstractC6194l abstractC6194lM15050b = FirebaseInitProvider.m15050b();
        C7168c.m29937b("Firebase");
        C7168c.m29937b("ComponentDiscovery");
        List<InterfaceC0177b<ComponentRegistrar>> listM38658b = C9649f.m38656c(context, ComponentDiscoveryService.class).m38658b();
        C7168c.m29936a();
        C7168c.m29937b("Runtime");
        C9659o.b bVarM38681f = C9659o.m38666l(EnumC10021a0.INSTANCE).m38679d(listM38658b).m38678c(new FirebaseCommonRegistrar()).m38678c(new ExecutorsRegistrar()).m38677b(C9643c.m38618q(context, Context.class, new Class[0])).m38677b(C9643c.m38618q(this, C6187e.class, new Class[0])).m38677b(C9643c.m38618q(c6193k, C6193k.class, new Class[0])).m38681f(new C7167b());
        if (C11593p.m45006a(context) && FirebaseInitProvider.m15051c()) {
            bVarM38681f.m38677b(C9643c.m38618q(abstractC6194lM15050b, AbstractC6194l.class, new Class[0]));
        }
        C9659o c9659oM38680e = bVarM38681f.m38680e();
        this.f23578d = c9659oM38680e;
        C7168c.m29936a();
        this.f23581g = new C9668x<>(new InterfaceC0177b() { // from class: hf.c
            @Override // ag.InterfaceC0177b
            public final Object get() {
                return C6187e.m26809b(this.f23570a, context);
            }
        });
        this.f23582h = c9659oM38680e.mo38645d(C13249f.class);
        m26820g(new a() { // from class: hf.d
            @Override // p173hf.C6187e.a
            /* JADX INFO: renamed from: a */
            public final void mo26807a(boolean z10) {
                C6187e.m26808a(this.f23572a, z10);
            }
        });
        C7168c.m29936a();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m26808a(C6187e c6187e, boolean z10) {
        if (z10) {
            c6187e.getClass();
        } else {
            c6187e.f23582h.get().m50667h();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C5930a m26809b(C6187e c6187e, Context context) {
        return new C5930a(context, c6187e.m26826o(), (InterfaceC12841c) c6187e.f23578d.mo38642a(InterfaceC12841c.class));
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public static List<C6187e> m26814k(@NonNull Context context) {
        ArrayList arrayList;
        synchronized (f23573k) {
            arrayList = new ArrayList(f23574l.values());
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public static C6187e m26815l() {
        C6187e c6187e;
        synchronized (f23573k) {
            try {
                c6187e = f23574l.get("[DEFAULT]");
                if (c6187e == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + C12008n.m46565a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                c6187e.f23582h.get().m50667h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6187e;
    }

    /* JADX INFO: renamed from: q */
    public static C6187e m26816q(@NonNull Context context) {
        synchronized (f23573k) {
            try {
                if (f23574l.containsKey("[DEFAULT]")) {
                    return m26815l();
                }
                C6193k c6193kM26838a = C6193k.m26838a(context);
                if (c6193kM26838a == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return m26817r(context, c6193kM26838a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public static C6187e m26817r(@NonNull Context context, @NonNull C6193k c6193k) {
        return m26818s(context, c6193k, "[DEFAULT]");
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public static C6187e m26818s(@NonNull Context context, @NonNull C6193k c6193k, @NonNull String str) {
        C6187e c6187e;
        b.m26832c(context);
        String strM26819v = m26819v(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f23573k) {
            Map<String, C6187e> map = f23574l;
            C9177s.m37512q(!map.containsKey(strM26819v), "FirebaseApp name " + strM26819v + " already exists!");
            C9177s.m37508m(context, "Application context cannot be null.");
            c6187e = new C6187e(context, strM26819v, c6193k);
            map.put(strM26819v, c6187e);
        }
        c6187e.m26827p();
        return c6187e;
    }

    /* JADX INFO: renamed from: v */
    public static String m26819v(@NonNull String str) {
        return str.trim();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6187e) {
            return this.f23576b.equals(((C6187e) obj).m26824m());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m26820g(a aVar) {
        m26821h();
        if (this.f23579e.get() && ComponentCallbacks2C7912c.m32431b().m32434d()) {
            aVar.mo26807a(true);
        }
        this.f23583i.add(aVar);
    }

    /* JADX INFO: renamed from: h */
    public final void m26821h() {
        C9177s.m37512q(!this.f23580f.get(), "FirebaseApp was deleted");
    }

    public int hashCode() {
        return this.f23576b.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public <T> T m26822i(Class<T> cls) {
        m26821h();
        return (T) this.f23578d.mo38642a(cls);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public Context m26823j() {
        m26821h();
        return this.f23575a;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public String m26824m() {
        m26821h();
        return this.f23576b;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C6193k m26825n() {
        m26821h();
        return this.f23577c;
    }

    /* JADX INFO: renamed from: o */
    public String m26826o() {
        return C11997c.m46531b(m26824m().getBytes(Charset.defaultCharset())) + "+" + C11997c.m46531b(m26825n().m26840c().getBytes(Charset.defaultCharset()));
    }

    /* JADX INFO: renamed from: p */
    public final void m26827p() {
        if (!C11593p.m45006a(this.f23575a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m26824m());
            c.m26835b(this.f23575a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m26824m());
        this.f23578d.m38671o(m26829u());
        this.f23582h.get().m50667h();
    }

    /* JADX INFO: renamed from: t */
    public boolean m26828t() {
        m26821h();
        return this.f23581g.get().m26163b();
    }

    public String toString() {
        return C9171q.m37482d(this).m37483a("name", this.f23576b).m37483a("options", this.f23577c).toString();
    }

    /* JADX INFO: renamed from: u */
    public boolean m26829u() {
        return "[DEFAULT]".equals(m26824m());
    }

    /* JADX INFO: renamed from: w */
    public final void m26830w(boolean z10) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<a> it = this.f23583i.iterator();
        while (it.hasNext()) {
            it.next().mo26807a(z10);
        }
    }
}
