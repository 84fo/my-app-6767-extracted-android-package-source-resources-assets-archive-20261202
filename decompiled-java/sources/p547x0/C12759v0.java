package p547x0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p144g0.InterfaceC5524j2;
import p297n0.InterfaceC8525p0;
import p353p0.C9819a0;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;
import p608z0.AbstractC13637f;

/* JADX INFO: renamed from: x0.v0 */
/* JADX INFO: loaded from: classes.dex */
public class C12759v0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12751r0 f46391a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8525p0 f46392b;

    /* JADX INFO: renamed from: c */
    public c f46393c;

    /* JADX INFO: renamed from: d */
    public b f46394d;

    /* JADX INFO: renamed from: x0.v0$a */
    public class a implements InterfaceC10566c<InterfaceC5524j2> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12743n0 f46395a;

        public a(C12743n0 c12743n0) {
            this.f46395a = c12743n0;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC5524j2 interfaceC5524j2) {
            C12778g.m48587g(interfaceC5524j2);
            C12759v0.this.f46391a.mo25249d(interfaceC5524j2);
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (this.f46395a.m48474t() == 2 && (th2 instanceof CancellationException)) {
                C5555r1.m25289a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            C5555r1.m25301m("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + C12767z0.m48555b(this.f46395a.m48474t()), th2);
        }
    }

    /* JADX INFO: renamed from: x0.v0$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m48529c(C12743n0 c12743n0, List<AbstractC13637f> list) {
            return new C12720c(c12743n0, list);
        }

        /* JADX INFO: renamed from: a */
        public abstract List<AbstractC13637f> mo48452a();

        /* JADX INFO: renamed from: b */
        public abstract C12743n0 mo48453b();
    }

    /* JADX INFO: renamed from: x0.v0$c */
    public static class c extends HashMap<AbstractC13637f, C12743n0> {
    }

    public C12759v0(InterfaceC8525p0 interfaceC8525p0, InterfaceC12751r0 interfaceC12751r0) {
        this.f46392b = interfaceC8525p0;
        this.f46391a = interfaceC12751r0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m48518b(Map map, C5572v2.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int iMo25238b = hVar.mo25238b() - ((AbstractC13637f) entry.getKey()).mo51862c();
            if (((AbstractC13637f) entry.getKey()).mo51866g()) {
                iMo25238b = -iMo25238b;
            }
            ((C12743n0) entry.getValue()).m48480z(C9819a0.m39260w(iMo25238b), -1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m48519c(C12759v0 c12759v0) {
        c cVar = c12759v0.f46393c;
        if (cVar != null) {
            Iterator<C12743n0> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().m48463i();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m48520d(C12743n0 c12743n0, Map.Entry<AbstractC13637f, C12743n0> entry) {
        C12743n0 value = entry.getValue();
        C5555r1.m25289a("SurfaceProcessorNode", "     -> outputEdge = " + value);
        C10577n.m41839j(value.m48464j(entry.getKey().mo51861b(), InterfaceC5524j2.a.m25235f(c12743n0.m48473s().mo35109f(), entry.getKey().mo51860a(), c12743n0.m48475u() ? this.f46392b : null, entry.getKey().mo51862c(), entry.getKey().mo51866g()), null), new a(value), C10212c.m40918e());
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC12751r0 m48521e() {
        return this.f46391a;
    }

    /* JADX INFO: renamed from: f */
    public void m48522f() {
        this.f46391a.mo48492a();
        C9844z.m39376e(new Runnable() { // from class: x0.u0
            @Override // java.lang.Runnable
            public final void run() {
                C12759v0.m48519c(this.f46388a);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m48523g(final C12743n0 c12743n0, Map<AbstractC13637f, C12743n0> map) {
        for (final Map.Entry<AbstractC13637f, C12743n0> entry : map.entrySet()) {
            m48520d(c12743n0, entry);
            entry.getValue().m48459e(new Runnable() { // from class: x0.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f46371a.m48520d(c12743n0, entry);
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m48524h(C12743n0 c12743n0) {
        this.f46391a.mo25248b(c12743n0.m48465k(this.f46392b));
    }

    /* JADX INFO: renamed from: i */
    public void m48525i(C12743n0 c12743n0, final Map<AbstractC13637f, C12743n0> map) {
        c12743n0.m48460f(new InterfaceC12772a() { // from class: x0.t0
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C12759v0.m48518b(map, (C5572v2.h) obj);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public c m48526j(b bVar) {
        C9844z.m39373b();
        C5555r1.m25289a("SurfaceProcessorNode", "SurfaceProcessorNode Transform (Processor=" + this.f46391a + "\n   inputEdge = " + bVar.mo48453b());
        Iterator<AbstractC13637f> it = bVar.mo48452a().iterator();
        while (it.hasNext()) {
            C5555r1.m25289a("SurfaceProcessorNode", "   outputConfig = " + it.next());
        }
        this.f46394d = bVar;
        this.f46393c = new c();
        C12743n0 c12743n0Mo48453b = bVar.mo48453b();
        for (AbstractC13637f abstractC13637f : bVar.mo48452a()) {
            this.f46393c.put(abstractC13637f, m48527k(c12743n0Mo48453b, abstractC13637f));
        }
        m48524h(c12743n0Mo48453b);
        m48523g(c12743n0Mo48453b, this.f46393c);
        m48525i(c12743n0Mo48453b, this.f46393c);
        return this.f46393c;
    }

    /* JADX INFO: renamed from: k */
    public final C12743n0 m48527k(C12743n0 c12743n0, AbstractC13637f abstractC13637f) {
        Rect rectM39255r;
        Rect rectMo51860a = abstractC13637f.mo51860a();
        int iMo51862c = abstractC13637f.mo51862c();
        boolean zMo51866g = abstractC13637f.mo51866g();
        Matrix matrix = new Matrix(c12743n0.m48472r());
        Matrix matrixM39242e = C9819a0.m39242e(new RectF(rectMo51860a), C9819a0.m39257t(abstractC13637f.mo51863d()), iMo51862c, zMo51866g);
        matrix.postConcat(matrixM39242e);
        C12778g.m48581a(C9819a0.m39247j(C9819a0.m39243f(rectMo51860a, iMo51862c), abstractC13637f.mo51863d()));
        if (abstractC13637f.mo51867k()) {
            C12778g.m48582b(abstractC13637f.mo51860a().contains(c12743n0.m48468n()), String.format("Output crop rect %s must contain input crop rect %s", abstractC13637f.mo51860a(), c12743n0.m48468n()));
            rectM39255r = new Rect();
            RectF rectF = new RectF(c12743n0.m48468n());
            matrixM39242e.mapRect(rectF);
            rectF.round(rectM39255r);
        } else {
            rectM39255r = C9819a0.m39255r(abstractC13637f.mo51863d());
        }
        Rect rect = rectM39255r;
        return new C12743n0(abstractC13637f.mo51864e(), abstractC13637f.mo51861b(), c12743n0.m48473s().mo35112i().mo35118f(abstractC13637f.mo51863d()).mo35113a(), matrix, false, rect, c12743n0.m48471q() - iMo51862c, -1, c12743n0.m48477w() != zMo51866g);
    }
}
