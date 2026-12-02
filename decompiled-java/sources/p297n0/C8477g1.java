package p297n0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p144g0.C5555r1;
import p144g0.InterfaceC5529l;
import p159h0.InterfaceC6073a;
import p325o5.C9090a;
import p549x2.C12778g;

/* JADX INFO: renamed from: n0.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8477g1 implements InterfaceC6073a.a {

    /* JADX INFO: renamed from: a */
    public final StringBuilder f32383a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public final Object f32384b;

    /* JADX INFO: renamed from: c */
    public int f32385c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC6073a f32386d;

    /* JADX INFO: renamed from: e */
    public final Map<InterfaceC5529l, a> f32387e;

    /* JADX INFO: renamed from: f */
    public int f32388f;

    /* JADX INFO: renamed from: n0.g1$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC8525p0.a f32389a;

        /* JADX INFO: renamed from: b */
        public final Executor f32390b;

        /* JADX INFO: renamed from: c */
        public final b f32391c;

        /* JADX INFO: renamed from: d */
        public final c f32392d;

        public a(InterfaceC8525p0.a aVar, Executor executor, b bVar, c cVar) {
            this.f32389a = aVar;
            this.f32390b = executor;
            this.f32391c = bVar;
            this.f32392d = cVar;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC8525p0.a m34831a() {
            return this.f32389a;
        }

        /* JADX INFO: renamed from: b */
        public void m34832b() {
            try {
                Executor executor = this.f32390b;
                final b bVar = this.f32391c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: n0.f1
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.mo34835a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                C5555r1.m25292d("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m34833c() {
            try {
                Executor executor = this.f32390b;
                final c cVar = this.f32392d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: n0.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.mo34836a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                C5555r1.m25292d("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        /* JADX INFO: renamed from: d */
        public InterfaceC8525p0.a m34834d(InterfaceC8525p0.a aVar) {
            InterfaceC8525p0.a aVar2 = this.f32389a;
            this.f32389a = aVar;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: n0.g1$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo34835a();
    }

    /* JADX INFO: renamed from: n0.g1$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo34836a();
    }

    public C8477g1(InterfaceC6073a interfaceC6073a, int i10) {
        Object obj = new Object();
        this.f32384b = obj;
        this.f32387e = new HashMap();
        this.f32385c = i10;
        synchronized (obj) {
            this.f32386d = interfaceC6073a;
            this.f32388f = this.f32385c;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m34820d(InterfaceC8525p0.a aVar) {
        return aVar != null && aVar.m35083b();
    }

    /* JADX INFO: renamed from: h */
    public static void m34821h(InterfaceC5529l interfaceC5529l, InterfaceC8525p0.a aVar) {
        if (C9090a.m37194h()) {
            C9090a.m37196j("CX:State[" + interfaceC5529l + "]", aVar.ordinal());
        }
    }

    @Override // p159h0.InterfaceC6073a.a
    /* JADX INFO: renamed from: a */
    public void mo26568a(int i10, int i11) {
        synchronized (this.f32384b) {
            boolean z10 = true;
            this.f32385c = i11 == 2 ? 2 : 1;
            boolean z11 = i10 != 2 && i11 == 2;
            if (i10 != 2 || i11 == 2) {
                z10 = false;
            }
            if (z11 || z10) {
                m34825f();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final a m34822b(String str) {
        for (InterfaceC5529l interfaceC5529l : this.f32387e.keySet()) {
            if (str.equals(((InterfaceC8520o0) interfaceC5529l.mo18611d()).mo6202e())) {
                return this.f32387e.get(interfaceC5529l);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m34823c() {
        synchronized (this.f32384b) {
            try {
                Iterator<Map.Entry<InterfaceC5529l, a>> it = this.f32387e.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().m34831a() == InterfaceC8525p0.a.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX INFO: renamed from: e */
    public void m34824e(InterfaceC5529l interfaceC5529l, InterfaceC8525p0.a aVar, boolean z10) {
        a aVarM34822b;
        synchronized (this.f32384b) {
            try {
                int i10 = this.f32388f;
                if ((aVar == InterfaceC8525p0.a.RELEASED ? m34829k(interfaceC5529l) : m34830l(interfaceC5529l, aVar)) == aVar) {
                    return;
                }
                HashMap map = null;
                if (this.f32386d.mo20255e() == 2 && aVar == InterfaceC8525p0.a.CONFIGURED) {
                    String strMo20254d = this.f32386d.mo20254d(((InterfaceC8520o0) interfaceC5529l.mo18611d()).mo6202e());
                    if (strMo20254d != null) {
                        aVarM34822b = m34822b(strMo20254d);
                    } else {
                        aVarM34822b = null;
                    }
                } else {
                    aVarM34822b = null;
                }
                if (i10 < 1 && this.f32388f > 0) {
                    map = new HashMap();
                    for (Map.Entry<InterfaceC5529l, a> entry : this.f32387e.entrySet()) {
                        if (entry.getValue().m34831a() == InterfaceC8525p0.a.PENDING_OPEN) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else if (aVar == InterfaceC8525p0.a.PENDING_OPEN && this.f32388f > 0) {
                    map = new HashMap();
                    map.put(interfaceC5529l, this.f32387e.get(interfaceC5529l));
                }
                if (map != null && !z10) {
                    map.remove(interfaceC5529l);
                }
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).m34833c();
                    }
                }
                if (aVarM34822b != null) {
                    aVarM34822b.m34832b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m34825f() {
        if (C5555r1.m25294f("CameraStateRegistry")) {
            this.f32383a.setLength(0);
            this.f32383a.append("Recalculating open cameras:\n");
            this.f32383a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f32383a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry<InterfaceC5529l, a> entry : this.f32387e.entrySet()) {
            if (C5555r1.m25294f("CameraStateRegistry")) {
                this.f32383a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().m34831a() != null ? entry.getValue().m34831a().toString() : "UNKNOWN"));
            }
            if (m34820d(entry.getValue().m34831a())) {
                i10++;
            }
        }
        if (C5555r1.m25294f("CameraStateRegistry")) {
            this.f32383a.append("-------------------------------------------------------------------\n");
            this.f32383a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.f32385c)));
            C5555r1.m25289a("CameraStateRegistry", this.f32383a.toString());
        }
        this.f32388f = Math.max(this.f32385c - i10, 0);
    }

    /* JADX INFO: renamed from: g */
    public void m34826g(InterfaceC5529l interfaceC5529l, Executor executor, b bVar, c cVar) {
        synchronized (this.f32384b) {
            C12778g.m48590j(!this.f32387e.containsKey(interfaceC5529l), "Camera is already registered: " + interfaceC5529l);
            this.f32387e.put(interfaceC5529l, new a(null, executor, bVar, cVar));
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m34827i(InterfaceC5529l interfaceC5529l) {
        boolean z10;
        synchronized (this.f32384b) {
            try {
                a aVar = (a) C12778g.m48588h(this.f32387e.get(interfaceC5529l), "Camera must first be registered with registerCamera()");
                z10 = false;
                if (C5555r1.m25294f("CameraStateRegistry")) {
                    this.f32383a.setLength(0);
                    this.f32383a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC5529l, Integer.valueOf(this.f32388f), Boolean.valueOf(m34820d(aVar.m34831a())), aVar.m34831a()));
                }
                if (this.f32388f > 0 || m34820d(aVar.m34831a())) {
                    InterfaceC8525p0.a aVar2 = InterfaceC8525p0.a.OPENING;
                    aVar.m34834d(aVar2);
                    m34821h(interfaceC5529l, aVar2);
                    z10 = true;
                }
                if (C5555r1.m25294f("CameraStateRegistry")) {
                    this.f32383a.append(String.format(Locale.US, " --> %s", z10 ? "SUCCESS" : "FAIL"));
                    C5555r1.m25289a("CameraStateRegistry", this.f32383a.toString());
                }
                if (z10) {
                    m34825f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public boolean m34828j(String str, String str2) {
        synchronized (this.f32384b) {
            try {
                boolean z10 = true;
                if (this.f32386d.mo20255e() != 2) {
                    return true;
                }
                a aVarM34822b = m34822b(str);
                InterfaceC8525p0.a aVarM34831a = aVarM34822b != null ? aVarM34822b.m34831a() : null;
                a aVarM34822b2 = str2 != null ? m34822b(str2) : null;
                InterfaceC8525p0.a aVarM34831a2 = aVarM34822b2 != null ? aVarM34822b2.m34831a() : null;
                InterfaceC8525p0.a aVar = InterfaceC8525p0.a.OPEN;
                boolean z11 = aVar.equals(aVarM34831a) || InterfaceC8525p0.a.CONFIGURED.equals(aVarM34831a);
                boolean z12 = aVar.equals(aVarM34831a2) || InterfaceC8525p0.a.CONFIGURED.equals(aVarM34831a2);
                if (!z11 || !z12) {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC8525p0.a m34829k(InterfaceC5529l interfaceC5529l) {
        a aVarRemove = this.f32387e.remove(interfaceC5529l);
        if (aVarRemove == null) {
            return null;
        }
        m34825f();
        return aVarRemove.m34831a();
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC8525p0.a m34830l(InterfaceC5529l interfaceC5529l, InterfaceC8525p0.a aVar) {
        InterfaceC8525p0.a aVarM34834d = ((a) C12778g.m48588h(this.f32387e.get(interfaceC5529l), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).m34834d(aVar);
        InterfaceC8525p0.a aVar2 = InterfaceC8525p0.a.OPENING;
        if (aVar == aVar2) {
            C12778g.m48590j(m34820d(aVar) || aVarM34834d == aVar2, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarM34834d != aVar) {
            m34821h(interfaceC5529l, aVar);
            m34825f();
        }
        return aVarM34834d;
    }
}
