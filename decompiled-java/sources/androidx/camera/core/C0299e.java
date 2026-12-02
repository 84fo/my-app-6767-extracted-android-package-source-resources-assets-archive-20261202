package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.C0299e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p144g0.C5493c;
import p144g0.C5516h2;
import p144g0.C5555r1;
import p144g0.InterfaceC5519i1;
import p297n0.AbstractC8549u;
import p297n0.InterfaceC8464e0;
import p297n0.InterfaceC8496j2;
import p433s0.C10855c;
import p549x2.C12778g;

/* JADX INFO: renamed from: androidx.camera.core.e */
/* JADX INFO: loaded from: classes.dex */
public class C0299e implements InterfaceC8496j2, AbstractC0296b.a {

    /* JADX INFO: renamed from: a */
    public final Object f1486a;

    /* JADX INFO: renamed from: b */
    public AbstractC8549u f1487b;

    /* JADX INFO: renamed from: c */
    public int f1488c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8496j2.a f1489d;

    /* JADX INFO: renamed from: e */
    public boolean f1490e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8496j2 f1491f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8496j2.a f1492g;

    /* JADX INFO: renamed from: h */
    public Executor f1493h;

    /* JADX INFO: renamed from: i */
    public final LongSparseArray<InterfaceC5519i1> f1494i;

    /* JADX INFO: renamed from: j */
    public final LongSparseArray<InterfaceC0298d> f1495j;

    /* JADX INFO: renamed from: k */
    public int f1496k;

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC0298d> f1497l;

    /* JADX INFO: renamed from: m */
    public final List<InterfaceC0298d> f1498m;

    /* JADX INFO: renamed from: androidx.camera.core.e$a */
    public class a extends AbstractC8549u {
        public a() {
        }

        @Override // p297n0.AbstractC8549u
        /* JADX INFO: renamed from: b */
        public void mo1467b(int i10, InterfaceC8464e0 interfaceC8464e0) {
            super.mo1467b(i10, interfaceC8464e0);
            C0299e.this.m1466q(interfaceC8464e0);
        }
    }

    public C0299e(int i10, int i11, int i12, int i13) {
        this(m1453j(i10, i11, i12, i13));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m1451h(C0299e c0299e, InterfaceC8496j2.a aVar) {
        c0299e.getClass();
        aVar.mo25052a(c0299e);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m1452i(C0299e c0299e, InterfaceC8496j2 interfaceC8496j2) {
        synchronized (c0299e.f1486a) {
            c0299e.f1488c++;
        }
        c0299e.m1463n(interfaceC8496j2);
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC8496j2 m1453j(int i10, int i11, int i12, int i13) {
        return new C5493c(ImageReader.newInstance(i10, i11, i12, i13));
    }

    @Override // androidx.camera.core.AbstractC0296b.a
    /* JADX INFO: renamed from: a */
    public void mo1443a(InterfaceC0298d interfaceC0298d) {
        synchronized (this.f1486a) {
            m1460k(interfaceC0298d);
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: b */
    public InterfaceC0298d mo1454b() {
        synchronized (this.f1486a) {
            try {
                if (this.f1497l.isEmpty()) {
                    return null;
                }
                if (this.f1496k >= this.f1497l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                for (int i11 = 0; i11 < this.f1497l.size() - 1; i11++) {
                    if (!this.f1498m.contains(this.f1497l.get(i11))) {
                        arrayList.add(this.f1497l.get(i11));
                    }
                }
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((InterfaceC0298d) obj).close();
                }
                int size2 = this.f1497l.size();
                List<InterfaceC0298d> list = this.f1497l;
                this.f1496k = size2;
                InterfaceC0298d interfaceC0298d = list.get(size2 - 1);
                this.f1498m.add(interfaceC0298d);
                return interfaceC0298d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: c */
    public int mo1455c() {
        int iMo1455c;
        synchronized (this.f1486a) {
            iMo1455c = this.f1491f.mo1455c();
        }
        return iMo1455c;
    }

    @Override // p297n0.InterfaceC8496j2
    public void close() {
        synchronized (this.f1486a) {
            try {
                if (this.f1490e) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f1497l);
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((InterfaceC0298d) obj).close();
                }
                this.f1497l.clear();
                this.f1491f.close();
                this.f1490e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: d */
    public void mo1456d() {
        synchronized (this.f1486a) {
            this.f1491f.mo1456d();
            this.f1492g = null;
            this.f1493h = null;
            this.f1488c = 0;
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: e */
    public int mo1457e() {
        int iMo1457e;
        synchronized (this.f1486a) {
            iMo1457e = this.f1491f.mo1457e();
        }
        return iMo1457e;
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: f */
    public void mo1458f(InterfaceC8496j2.a aVar, Executor executor) {
        synchronized (this.f1486a) {
            this.f1492g = (InterfaceC8496j2.a) C12778g.m48587g(aVar);
            this.f1493h = (Executor) C12778g.m48587g(executor);
            this.f1491f.mo1458f(this.f1489d, executor);
        }
    }

    @Override // p297n0.InterfaceC8496j2
    /* JADX INFO: renamed from: g */
    public InterfaceC0298d mo1459g() {
        synchronized (this.f1486a) {
            try {
                if (this.f1497l.isEmpty()) {
                    return null;
                }
                if (this.f1496k >= this.f1497l.size()) {
                    throw new IllegalStateException("Maximum image number reached.");
                }
                List<InterfaceC0298d> list = this.f1497l;
                int i10 = this.f1496k;
                this.f1496k = i10 + 1;
                InterfaceC0298d interfaceC0298d = list.get(i10);
                this.f1498m.add(interfaceC0298d);
                return interfaceC0298d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8496j2
    public int getHeight() {
        int height;
        synchronized (this.f1486a) {
            height = this.f1491f.getHeight();
        }
        return height;
    }

    @Override // p297n0.InterfaceC8496j2
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f1486a) {
            surface = this.f1491f.getSurface();
        }
        return surface;
    }

    @Override // p297n0.InterfaceC8496j2
    public int getWidth() {
        int width;
        synchronized (this.f1486a) {
            width = this.f1491f.getWidth();
        }
        return width;
    }

    /* JADX INFO: renamed from: k */
    public final void m1460k(InterfaceC0298d interfaceC0298d) {
        synchronized (this.f1486a) {
            try {
                int iIndexOf = this.f1497l.indexOf(interfaceC0298d);
                if (iIndexOf >= 0) {
                    this.f1497l.remove(iIndexOf);
                    int i10 = this.f1496k;
                    if (iIndexOf <= i10) {
                        this.f1496k = i10 - 1;
                    }
                }
                this.f1498m.remove(interfaceC0298d);
                if (this.f1488c > 0) {
                    m1463n(this.f1491f);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1461l(C5516h2 c5516h2) {
        final InterfaceC8496j2.a aVar;
        Executor executor;
        synchronized (this.f1486a) {
            try {
                if (this.f1497l.size() < mo1457e()) {
                    c5516h2.m1441a(this);
                    this.f1497l.add(c5516h2);
                    aVar = this.f1492g;
                    executor = this.f1493h;
                } else {
                    C5555r1.m25289a("TAG", "Maximum image number reached.");
                    c5516h2.close();
                    aVar = null;
                    executor = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            if (executor != null) {
                executor.execute(new Runnable() { // from class: g0.t1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0299e.m1451h(this.f21730a, aVar);
                    }
                });
            } else {
                aVar.mo25052a(this);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public AbstractC8549u m1462m() {
        return this.f1487b;
    }

    /* JADX INFO: renamed from: n */
    public void m1463n(InterfaceC8496j2 interfaceC8496j2) {
        InterfaceC0298d interfaceC0298dMo1459g;
        synchronized (this.f1486a) {
            try {
                if (this.f1490e) {
                    return;
                }
                int size = this.f1495j.size() + this.f1497l.size();
                if (size >= interfaceC8496j2.mo1457e()) {
                    C5555r1.m25289a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        interfaceC0298dMo1459g = interfaceC8496j2.mo1459g();
                        if (interfaceC0298dMo1459g != null) {
                            this.f1488c--;
                            size++;
                            this.f1495j.put(interfaceC0298dMo1459g.mo1438L2().getTimestamp(), interfaceC0298dMo1459g);
                            m1464o();
                        }
                    } catch (IllegalStateException e10) {
                        C5555r1.m25290b("MetadataImageReader", "Failed to acquire next image.", e10);
                        interfaceC0298dMo1459g = null;
                    }
                    if (interfaceC0298dMo1459g == null || this.f1488c <= 0) {
                        break;
                    }
                } while (size < interfaceC8496j2.mo1457e());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1464o() {
        synchronized (this.f1486a) {
            try {
                for (int size = this.f1494i.size() - 1; size >= 0; size--) {
                    InterfaceC5519i1 interfaceC5519i1ValueAt = this.f1494i.valueAt(size);
                    long timestamp = interfaceC5519i1ValueAt.getTimestamp();
                    InterfaceC0298d interfaceC0298d = this.f1495j.get(timestamp);
                    if (interfaceC0298d != null) {
                        this.f1495j.remove(timestamp);
                        this.f1494i.removeAt(size);
                        m1461l(new C5516h2(interfaceC0298d, interfaceC5519i1ValueAt));
                    }
                }
                m1465p();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m1465p() {
        synchronized (this.f1486a) {
            try {
                if (this.f1495j.size() != 0 && this.f1494i.size() != 0) {
                    long jKeyAt = this.f1495j.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f1494i.keyAt(0);
                    C12778g.m48581a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f1495j.size() - 1; size >= 0; size--) {
                            if (this.f1495j.keyAt(size) < jKeyAt2) {
                                this.f1495j.valueAt(size).close();
                                this.f1495j.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f1494i.size() - 1; size2 >= 0; size2--) {
                            if (this.f1494i.keyAt(size2) < jKeyAt) {
                                this.f1494i.removeAt(size2);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m1466q(InterfaceC8464e0 interfaceC8464e0) {
        synchronized (this.f1486a) {
            try {
                if (this.f1490e) {
                    return;
                }
                this.f1494i.put(interfaceC8464e0.getTimestamp(), new C10855c(interfaceC8464e0));
                m1464o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C0299e(InterfaceC8496j2 interfaceC8496j2) {
        this.f1486a = new Object();
        this.f1487b = new a();
        this.f1488c = 0;
        this.f1489d = new InterfaceC8496j2.a() { // from class: g0.s1
            @Override // p297n0.InterfaceC8496j2.a
            /* JADX INFO: renamed from: a */
            public final void mo25052a(InterfaceC8496j2 interfaceC8496j3) {
                C0299e.m1452i(this.f21726a, interfaceC8496j3);
            }
        };
        this.f1490e = false;
        this.f1494i = new LongSparseArray<>();
        this.f1495j = new LongSparseArray<>();
        this.f1498m = new ArrayList();
        this.f1491f = interfaceC8496j2;
        this.f1496k = 0;
        this.f1497l = new ArrayList(mo1457e());
    }
}
