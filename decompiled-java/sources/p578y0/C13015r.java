package p578y0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p144g0.C5555r1;
import p144g0.InterfaceC5524j2;
import p297n0.InterfaceC8525p0;
import p353p0.C9819a0;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p547x0.C12743n0;
import p547x0.C12767z0;
import p547x0.InterfaceC12751r0;
import p549x2.C12778g;
import p608z0.AbstractC13637f;

/* JADX INFO: renamed from: y0.r */
/* JADX INFO: loaded from: classes.dex */
public class C13015r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12751r0 f47679a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8525p0 f47680b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8525p0 f47681c;

    /* JADX INFO: renamed from: d */
    public c f47682d;

    /* JADX INFO: renamed from: e */
    public b f47683e;

    /* JADX INFO: renamed from: y0.r$a */
    public class a implements InterfaceC10566c<InterfaceC5524j2> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12743n0 f47684a;

        public a(C12743n0 c12743n0) {
            this.f47684a = c12743n0;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC5524j2 interfaceC5524j2) {
            C12778g.m48587g(interfaceC5524j2);
            C13015r.this.f47679a.mo25249d(interfaceC5524j2);
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            if (this.f47684a.m48474t() == 2 && (th2 instanceof CancellationException)) {
                C5555r1.m25289a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            C5555r1.m25301m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + C12767z0.m48555b(this.f47684a.m48474t()), th2);
        }
    }

    /* JADX INFO: renamed from: y0.r$b */
    public static abstract class b {
        /* JADX INFO: renamed from: d */
        public static b m49651d(C12743n0 c12743n0, C12743n0 c12743n1, List<AbstractC13001d> list) {
            return new C12999b(c12743n0, c12743n1, list);
        }

        /* JADX INFO: renamed from: a */
        public abstract List<AbstractC13001d> mo49620a();

        /* JADX INFO: renamed from: b */
        public abstract C12743n0 mo49621b();

        /* JADX INFO: renamed from: c */
        public abstract C12743n0 mo49622c();
    }

    /* JADX INFO: renamed from: y0.r$c */
    public static class c extends HashMap<AbstractC13001d, C12743n0> {
    }

    public C13015r(InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, InterfaceC12751r0 interfaceC12751r0) {
        this.f47680b = interfaceC8525p0;
        this.f47681c = interfaceC8525p1;
        this.f47679a = interfaceC12751r0;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m49642a(C13015r c13015r) {
        c cVar = c13015r.f47682d;
        if (cVar != null) {
            Iterator<C12743n0> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().m48463i();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m49644c(InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, C12743n0 c12743n0, C12743n0 c12743n1, Map.Entry<AbstractC13001d, C12743n0> entry) {
        C12743n0 value = entry.getValue();
        C5555r1.m25289a("DualSurfaceProcessorNode", "     -> outputEdge = " + value);
        Size sizeMo35109f = c12743n0.m48473s().mo35109f();
        Rect rectMo51860a = entry.getKey().mo49618a().mo51860a();
        if (!c12743n0.m48475u()) {
            interfaceC8525p0 = null;
        }
        InterfaceC5524j2.a aVarM25235f = InterfaceC5524j2.a.m25235f(sizeMo35109f, rectMo51860a, interfaceC8525p0, entry.getKey().mo49618a().mo51862c(), entry.getKey().mo49618a().mo51866g());
        Size sizeMo35109f2 = c12743n1.m48473s().mo35109f();
        Rect rectMo51860a2 = entry.getKey().mo49619b().mo51860a();
        if (!c12743n1.m48475u()) {
            interfaceC8525p1 = null;
        }
        C10577n.m41839j(value.m48464j(entry.getKey().mo49618a().mo51861b(), aVarM25235f, InterfaceC5524j2.a.m25235f(sizeMo35109f2, rectMo51860a2, interfaceC8525p1, entry.getKey().mo49619b().mo51862c(), entry.getKey().mo49619b().mo51866g())), new a(value), C10212c.m40918e());
    }

    /* JADX INFO: renamed from: d */
    public void m49645d() {
        this.f47679a.mo48492a();
        C9844z.m39376e(new Runnable() { // from class: y0.p
            @Override // java.lang.Runnable
            public final void run() {
                C13015r.m49642a(this.f47672a);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m49646e(InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, C12743n0 c12743n0, C12743n0 c12743n1, Map<AbstractC13001d, C12743n0> map) {
        for (final Map.Entry<AbstractC13001d, C12743n0> entry : map.entrySet()) {
            final InterfaceC8525p0 interfaceC8525p2 = interfaceC8525p0;
            final InterfaceC8525p0 interfaceC8525p3 = interfaceC8525p1;
            final C12743n0 c12743n2 = c12743n0;
            final C12743n0 c12743n3 = c12743n1;
            m49644c(interfaceC8525p2, interfaceC8525p3, c12743n2, c12743n3, entry);
            entry.getValue().m48459e(new Runnable() { // from class: y0.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47673a.m49644c(interfaceC8525p2, interfaceC8525p3, c12743n2, c12743n3, entry);
                }
            });
            interfaceC8525p0 = interfaceC8525p2;
            interfaceC8525p1 = interfaceC8525p3;
            c12743n0 = c12743n2;
            c12743n1 = c12743n3;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m49647f(InterfaceC8525p0 interfaceC8525p0, C12743n0 c12743n0, boolean z10) {
        this.f47679a.mo25248b(c12743n0.m48466l(interfaceC8525p0, z10));
    }

    /* JADX INFO: renamed from: g */
    public c m49648g(b bVar) {
        C9844z.m39373b();
        C5555r1.m25289a("DualSurfaceProcessorNode", "DualSurfaceProcessorNode Transform Processor = " + this.f47679a + "\n   primary input = " + bVar.mo49621b() + "\n   secondary input = " + bVar.mo49622c());
        Iterator<AbstractC13001d> it = bVar.mo49620a().iterator();
        while (it.hasNext()) {
            C5555r1.m25289a("SurfaceProcessorNode", "   outputConfig = " + it.next());
        }
        this.f47683e = bVar;
        this.f47682d = new c();
        C12743n0 c12743n0Mo49621b = this.f47683e.mo49621b();
        C12743n0 c12743n0Mo49622c = this.f47683e.mo49622c();
        for (AbstractC13001d abstractC13001d : this.f47683e.mo49620a()) {
            this.f47682d.put(abstractC13001d, m49649h(c12743n0Mo49621b, abstractC13001d.mo49618a()));
        }
        m49647f(this.f47680b, c12743n0Mo49621b, true);
        m49647f(this.f47681c, c12743n0Mo49622c, false);
        m49646e(this.f47680b, this.f47681c, c12743n0Mo49621b, c12743n0Mo49622c, this.f47682d);
        return this.f47682d;
    }

    /* JADX INFO: renamed from: h */
    public final C12743n0 m49649h(C12743n0 c12743n0, AbstractC13637f abstractC13637f) {
        Rect rectMo51860a = abstractC13637f.mo51860a();
        int iMo51862c = abstractC13637f.mo51862c();
        boolean zMo51866g = abstractC13637f.mo51866g();
        Matrix matrix = new Matrix(c12743n0.m48472r());
        matrix.postConcat(C9819a0.m39242e(new RectF(rectMo51860a), C9819a0.m39257t(abstractC13637f.mo51863d()), iMo51862c, zMo51866g));
        C12778g.m48581a(C9819a0.m39247j(C9819a0.m39243f(rectMo51860a, iMo51862c), abstractC13637f.mo51863d()));
        Rect rectM39255r = C9819a0.m39255r(abstractC13637f.mo51863d());
        return new C12743n0(abstractC13637f.mo51864e(), abstractC13637f.mo51861b(), c12743n0.m48473s().mo35112i().mo35118f(abstractC13637f.mo51863d()).mo35113a(), matrix, false, rectM39255r, c12743n0.m48471q() - iMo51862c, -1, c12743n0.m48477w() != zMo51866g);
    }
}
