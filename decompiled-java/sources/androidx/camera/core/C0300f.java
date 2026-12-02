package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.C0300f;
import androidx.camera.core.InterfaceC0298d;
import java.util.concurrent.Executor;
import p144g0.C5520i2;
import p297n0.InterfaceC8496j2;

/* JADX INFO: renamed from: androidx.camera.core.f */
/* JADX INFO: loaded from: classes.dex */
public class C0300f implements InterfaceC8496j2 {

    /* JADX INFO: renamed from: d */
    public final InterfaceC8496j2 f1503d;

    /* JADX INFO: renamed from: e */
    public final Surface f1504e;

    /* JADX INFO: renamed from: f */
    public AbstractC0296b.a f1505f;

    /* JADX INFO: renamed from: a */
    public final Object f1500a = new Object();

    /* JADX INFO: renamed from: b */
    public int f1501b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f1502c = false;

    /* JADX INFO: renamed from: g */
    public final AbstractC0296b.a f1506g = new AbstractC0296b.a() { // from class: g0.e2
        @Override // androidx.camera.core.AbstractC0296b.a
        /* JADX INFO: renamed from: a */
        public final void mo1443a(InterfaceC0298d interfaceC0298d) {
            C0300f.m1469h(this.f21535a, interfaceC0298d);
        }
    };

    public C0300f(InterfaceC8496j2 interfaceC8496j2) {
        this.f1503d = interfaceC8496j2;
        this.f1504e = interfaceC8496j2.getSurface();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m1468a(C0300f c0300f, InterfaceC8496j2.a aVar, InterfaceC8496j2 interfaceC8496j2) {
        c0300f.getClass();
        aVar.mo25052a(c0300f);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m1469h(C0300f c0300f, InterfaceC0298d interfaceC0298d) {
        AbstractC0296b.a aVar;
        synchronized (c0300f.f1500a) {
            try {
                int i10 = c0300f.f1501b - 1;
                c0300f.f1501b = i10;
                if (c0300f.f1502c && i10 == 0) {
                    c0300f.close();
                }
                aVar = c0300f.f1505f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.mo1443a(interfaceC0298d);
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: b */
    public InterfaceC0298d mo1454b() {
        InterfaceC0298d interfaceC0298dM1473l;
        synchronized (this.f1500a) {
            interfaceC0298dM1473l = m1473l(this.f1503d.mo1454b());
        }
        return interfaceC0298dM1473l;
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: c */
    public int mo1455c() {
        int iMo1455c;
        synchronized (this.f1500a) {
            iMo1455c = this.f1503d.mo1455c();
        }
        return iMo1455c;
    }

    @Override // p297n0.InterfaceC8496j2
    public void close() {
        synchronized (this.f1500a) {
            try {
                Surface surface = this.f1504e;
                if (surface != null) {
                    surface.release();
                }
                this.f1503d.close();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: d */
    public void mo1456d() {
        synchronized (this.f1500a) {
            this.f1503d.mo1456d();
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: e */
    public int mo1457e() {
        int iMo1457e;
        synchronized (this.f1500a) {
            iMo1457e = this.f1503d.mo1457e();
        }
        return iMo1457e;
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: f */
    public void mo1458f(final InterfaceC8496j2.a aVar, Executor executor) {
        synchronized (this.f1500a) {
            this.f1503d.mo1458f(new InterfaceC8496j2.a() { // from class: g0.d2
                @Override // p297n0.InterfaceC8496j2.a
                /* JADX INFO: renamed from: a */
                public final void mo25052a(InterfaceC8496j2 interfaceC8496j2) {
                    C0300f.m1468a(this.f21521a, aVar, interfaceC8496j2);
                }
            }, executor);
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: g */
    public InterfaceC0298d mo1459g() {
        InterfaceC0298d interfaceC0298dM1473l;
        synchronized (this.f1500a) {
            interfaceC0298dM1473l = m1473l(this.f1503d.mo1459g());
        }
        return interfaceC0298dM1473l;
    }

    @Override // p297n0.InterfaceC8496j2
    public int getHeight() {
        int height;
        synchronized (this.f1500a) {
            height = this.f1503d.getHeight();
        }
        return height;
    }

    @Override // p297n0.InterfaceC8496j2
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f1500a) {
            surface = this.f1503d.getSurface();
        }
        return surface;
    }

    @Override // p297n0.InterfaceC8496j2
    public int getWidth() {
        int width;
        synchronized (this.f1500a) {
            width = this.f1503d.getWidth();
        }
        return width;
    }

    /* JADX INFO: renamed from: i */
    public int m1470i() {
        int iMo1457e;
        synchronized (this.f1500a) {
            iMo1457e = this.f1503d.mo1457e() - this.f1501b;
        }
        return iMo1457e;
    }

    /* JADX INFO: renamed from: j */
    public void m1471j() {
        synchronized (this.f1500a) {
            try {
                this.f1502c = true;
                this.f1503d.mo1456d();
                if (this.f1501b == 0) {
                    close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m1472k(AbstractC0296b.a aVar) {
        synchronized (this.f1500a) {
            this.f1505f = aVar;
        }
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC0298d m1473l(InterfaceC0298d interfaceC0298d) {
        if (interfaceC0298d == null) {
            return null;
        }
        this.f1501b++;
        C5520i2 c5520i2 = new C5520i2(interfaceC0298d);
        c5520i2.m1441a(this.f1506g);
        return c5520i2;
    }
}
