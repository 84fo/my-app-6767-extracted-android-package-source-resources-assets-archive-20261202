package p607z;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: z.o3 */
/* JADX INFO: loaded from: classes.dex */
public class C13551o3 {

    /* JADX INFO: renamed from: a */
    public final Executor f49393a;

    /* JADX INFO: renamed from: b */
    public final Object f49394b = new Object();

    /* JADX INFO: renamed from: c */
    public final Set<InterfaceC13497h5> f49395c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    public final Set<InterfaceC13497h5> f49396d = new LinkedHashSet();

    /* JADX INFO: renamed from: e */
    public final Set<InterfaceC13497h5> f49397e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    public final CameraDevice.StateCallback f49398f = new a();

    /* JADX INFO: renamed from: z.o3$a */
    public class a extends CameraDevice.StateCallback {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m51564a(LinkedHashSet linkedHashSet, int i10) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC13497h5) it.next()).mo51417d(i10);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m51566c() {
            List<InterfaceC13497h5> listM51558f;
            synchronized (C13551o3.this.f49394b) {
                listM51558f = C13551o3.this.m51558f();
                C13551o3.this.f49397e.clear();
                C13551o3.this.f49395c.clear();
                C13551o3.this.f49396d.clear();
            }
            Iterator<InterfaceC13497h5> it = listM51558f.iterator();
            while (it.hasNext()) {
                it.next().mo51416c();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m51567d(final int i10) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C13551o3.this.f49394b) {
                linkedHashSet.addAll(C13551o3.this.f49397e);
                linkedHashSet.addAll(C13551o3.this.f49395c);
            }
            C13551o3.this.f49393a.execute(new Runnable() { // from class: z.n3
                @Override // java.lang.Runnable
                public final void run() {
                    C13551o3.a.m51564a(linkedHashSet, i10);
                }
            });
        }

        /* JADX INFO: renamed from: e */
        public final void m51568e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C13551o3.this.f49394b) {
                linkedHashSet.addAll(C13551o3.this.f49397e);
                linkedHashSet.addAll(C13551o3.this.f49395c);
            }
            C13551o3.this.f49393a.execute(new Runnable() { // from class: z.m3
                @Override // java.lang.Runnable
                public final void run() {
                    C13551o3.m51553b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            m51568e();
            m51566c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            m51568e();
            m51566c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            m51568e();
            m51567d(i10);
            m51566c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }

    public C13551o3(Executor executor) {
        this.f49393a = executor;
    }

    /* JADX INFO: renamed from: b */
    public static void m51553b(Set<InterfaceC13497h5> set) {
        for (InterfaceC13497h5 interfaceC13497h5 : set) {
            interfaceC13497h5.mo51415b().mo51432r(interfaceC13497h5);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m51554a(InterfaceC13497h5 interfaceC13497h5) {
        InterfaceC13497h5 next;
        Iterator<InterfaceC13497h5> it = m51558f().iterator();
        while (it.hasNext() && (next = it.next()) != interfaceC13497h5) {
            next.mo51416c();
        }
    }

    /* JADX INFO: renamed from: c */
    public CameraDevice.StateCallback m51555c() {
        return this.f49398f;
    }

    /* JADX INFO: renamed from: d */
    public List<InterfaceC13497h5> m51556d() {
        ArrayList arrayList;
        synchronized (this.f49394b) {
            arrayList = new ArrayList(this.f49395c);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public List<InterfaceC13497h5> m51557e() {
        ArrayList arrayList;
        synchronized (this.f49394b) {
            arrayList = new ArrayList(this.f49397e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public List<InterfaceC13497h5> m51558f() {
        ArrayList arrayList;
        synchronized (this.f49394b) {
            arrayList = new ArrayList();
            arrayList.addAll(m51556d());
            arrayList.addAll(m51557e());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public void m51559g(InterfaceC13497h5 interfaceC13497h5) {
        synchronized (this.f49394b) {
            this.f49395c.remove(interfaceC13497h5);
            this.f49396d.remove(interfaceC13497h5);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m51560h(InterfaceC13497h5 interfaceC13497h5) {
        synchronized (this.f49394b) {
            this.f49396d.add(interfaceC13497h5);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m51561i(InterfaceC13497h5 interfaceC13497h5) {
        m51554a(interfaceC13497h5);
        synchronized (this.f49394b) {
            this.f49397e.remove(interfaceC13497h5);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m51562j(InterfaceC13497h5 interfaceC13497h5) {
        synchronized (this.f49394b) {
            this.f49395c.add(interfaceC13497h5);
            this.f49397e.remove(interfaceC13497h5);
        }
        m51554a(interfaceC13497h5);
    }

    /* JADX INFO: renamed from: k */
    public void m51563k(InterfaceC13497h5 interfaceC13497h5) {
        synchronized (this.f49394b) {
            this.f49397e.add(interfaceC13497h5);
        }
    }
}
