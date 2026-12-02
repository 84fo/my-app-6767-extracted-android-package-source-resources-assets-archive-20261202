package p297n0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p433s0.C10859g;
import p493v0.C11959g;

/* JADX INFO: renamed from: n0.o3 */
/* JADX INFO: loaded from: classes.dex */
public final class C8523o3 {

    /* JADX INFO: renamed from: j */
    public static final List<Integer> f32550j = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a */
    public final List<f> f32551a;

    /* JADX INFO: renamed from: b */
    public final f f32552b;

    /* JADX INFO: renamed from: c */
    public final List<CameraDevice.StateCallback> f32553c;

    /* JADX INFO: renamed from: d */
    public final List<CameraCaptureSession.StateCallback> f32554d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC8549u> f32555e;

    /* JADX INFO: renamed from: f */
    public final d f32556f;

    /* JADX INFO: renamed from: g */
    public final C8506l1 f32557g;

    /* JADX INFO: renamed from: h */
    public final int f32558h;

    /* JADX INFO: renamed from: i */
    public InputConfiguration f32559i;

    /* JADX INFO: renamed from: n0.o3$a */
    public static class a {

        /* JADX INFO: renamed from: f */
        public d f32565f;

        /* JADX INFO: renamed from: g */
        public InputConfiguration f32566g;

        /* JADX INFO: renamed from: i */
        public f f32568i;

        /* JADX INFO: renamed from: a */
        public final Set<f> f32560a = new LinkedHashSet();

        /* JADX INFO: renamed from: b */
        public final C8506l1.a f32561b = new C8506l1.a();

        /* JADX INFO: renamed from: c */
        public final List<CameraDevice.StateCallback> f32562c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final List<CameraCaptureSession.StateCallback> f32563d = new ArrayList();

        /* JADX INFO: renamed from: e */
        public final List<AbstractC8549u> f32564e = new ArrayList();

        /* JADX INFO: renamed from: h */
        public int f32567h = 0;
    }

    /* JADX INFO: renamed from: n0.o3$b */
    public static class b extends a {
        /* JADX INFO: renamed from: r */
        public static b m35026r(InterfaceC8492i4<?> interfaceC8492i4, Size size) {
            e eVarM34915F = interfaceC8492i4.m34915F(null);
            if (eVarM34915F != null) {
                b bVar = new b();
                eVarM34915F.mo35056a(size, interfaceC8492i4, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + interfaceC8492i4.m42882u(interfaceC8492i4.toString()));
        }

        /* JADX INFO: renamed from: A */
        public b m35027A(int i10) {
            this.f32567h = i10;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m35028B(int i10) {
            this.f32561b.m34987v(i10);
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m35029C(int i10) {
            if (i10 != 0) {
                this.f32561b.m34989x(i10);
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m35030a(Collection<AbstractC8549u> collection) {
            for (AbstractC8549u abstractC8549u : collection) {
                this.f32561b.m34970c(abstractC8549u);
                if (!this.f32564e.contains(abstractC8549u)) {
                    this.f32564e.add(abstractC8549u);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m35031b(Collection<CameraDevice.StateCallback> collection) {
            Iterator<CameraDevice.StateCallback> it = collection.iterator();
            while (it.hasNext()) {
                m35035f(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m35032c(Collection<AbstractC8549u> collection) {
            this.f32561b.m34968a(collection);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m35033d(List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                m35040k(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m35034e(AbstractC8549u abstractC8549u) {
            this.f32561b.m34970c(abstractC8549u);
            if (!this.f32564e.contains(abstractC8549u)) {
                this.f32564e.add(abstractC8549u);
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m35035f(CameraDevice.StateCallback stateCallback) {
            if (this.f32562c.contains(stateCallback)) {
                return this;
            }
            this.f32562c.add(stateCallback);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m35036g(InterfaceC8516n1 interfaceC8516n1) {
            this.f32561b.m34972e(interfaceC8516n1);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m35037h(AbstractC8551u1 abstractC8551u1) {
            return m35038i(abstractC8551u1, C5526k0.f21669d);
        }

        /* JADX INFO: renamed from: i */
        public b m35038i(AbstractC8551u1 abstractC8551u1, C5526k0 c5526k0) {
            this.f32560a.add(f.m35057a(abstractC8551u1).mo35065b(c5526k0).mo35064a());
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m35039j(AbstractC8549u abstractC8549u) {
            this.f32561b.m34970c(abstractC8549u);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m35040k(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f32563d.contains(stateCallback)) {
                return this;
            }
            this.f32563d.add(stateCallback);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m35041l(AbstractC8551u1 abstractC8551u1) {
            return m35042m(abstractC8551u1, C5526k0.f21669d);
        }

        /* JADX INFO: renamed from: m */
        public b m35042m(AbstractC8551u1 abstractC8551u1, C5526k0 c5526k0) {
            return m35043n(abstractC8551u1, c5526k0, null, -1);
        }

        /* JADX INFO: renamed from: n */
        public b m35043n(AbstractC8551u1 abstractC8551u1, C5526k0 c5526k0, String str, int i10) {
            this.f32560a.add(f.m35057a(abstractC8551u1).mo35067d(str).mo35065b(c5526k0).mo35066c(i10).mo35064a());
            this.f32561b.m34973f(abstractC8551u1);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m35044o(String str, Object obj) {
            this.f32561b.m34974g(str, obj);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public C8523o3 m35045p() {
            return new C8523o3(new ArrayList(this.f32560a), new ArrayList(this.f32562c), new ArrayList(this.f32563d), new ArrayList(this.f32564e), this.f32561b.m34975h(), this.f32565f, this.f32566g, this.f32567h, this.f32568i);
        }

        /* JADX INFO: renamed from: q */
        public b m35046q() {
            this.f32560a.clear();
            this.f32561b.m34976i();
            return this;
        }

        /* JADX INFO: renamed from: s */
        public List<AbstractC8549u> m35047s() {
            return Collections.unmodifiableList(this.f32564e);
        }

        /* JADX INFO: renamed from: t */
        public boolean m35048t(AbstractC8549u abstractC8549u) {
            return this.f32561b.m34980o(abstractC8549u) || this.f32564e.remove(abstractC8549u);
        }

        /* JADX INFO: renamed from: u */
        public b m35049u(d dVar) {
            this.f32565f = dVar;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public b m35050v(Range<Integer> range) {
            this.f32561b.m34982q(range);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m35051w(InterfaceC8516n1 interfaceC8516n1) {
            this.f32561b.m34984s(interfaceC8516n1);
            return this;
        }

        /* JADX INFO: renamed from: x */
        public b m35052x(InputConfiguration inputConfiguration) {
            this.f32566g = inputConfiguration;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m35053y(AbstractC8551u1 abstractC8551u1) {
            this.f32568i = f.m35057a(abstractC8551u1).mo35064a();
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m35054z(int i10) {
            if (i10 != 0) {
                this.f32561b.m34986u(i10);
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: n0.o3$c */
    public static final class c implements d {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f32569a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b */
        public final d f32570b;

        public c(d dVar) {
            this.f32570b = dVar;
        }

        @Override // p297n0.C8523o3.d
        /* JADX INFO: renamed from: a */
        public void mo6096a(C8523o3 c8523o3, g gVar) {
            if (this.f32569a.get()) {
                return;
            }
            this.f32570b.mo6096a(c8523o3, gVar);
        }

        /* JADX INFO: renamed from: b */
        public void m35055b() {
            this.f32569a.set(true);
        }
    }

    /* JADX INFO: renamed from: n0.o3$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo6096a(C8523o3 c8523o3, g gVar);
    }

    /* JADX INFO: renamed from: n0.o3$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo35056a(Size size, InterfaceC8492i4<?> interfaceC8492i4, b bVar);
    }

    /* JADX INFO: renamed from: n0.o3$f */
    public static abstract class f {

        /* JADX INFO: renamed from: n0.o3$f$a */
        public static abstract class a {
            /* JADX INFO: renamed from: a */
            public abstract f mo35064a();

            /* JADX INFO: renamed from: b */
            public abstract a mo35065b(C5526k0 c5526k0);

            /* JADX INFO: renamed from: c */
            public abstract a mo35066c(int i10);

            /* JADX INFO: renamed from: d */
            public abstract a mo35067d(String str);

            /* JADX INFO: renamed from: e */
            public abstract a mo35068e(List<AbstractC8551u1> list);

            /* JADX INFO: renamed from: f */
            public abstract a mo35069f(int i10);
        }

        /* JADX INFO: renamed from: a */
        public static a m35057a(AbstractC8551u1 abstractC8551u1) {
            return new C8529q.b().m35086g(abstractC8551u1).mo35068e(Collections.EMPTY_LIST).mo35067d(null).mo35066c(-1).mo35069f(-1).mo35065b(C5526k0.f21669d);
        }

        /* JADX INFO: renamed from: b */
        public abstract C5526k0 mo35058b();

        /* JADX INFO: renamed from: c */
        public abstract int mo35059c();

        /* JADX INFO: renamed from: d */
        public abstract String mo35060d();

        /* JADX INFO: renamed from: e */
        public abstract List<AbstractC8551u1> mo35061e();

        /* JADX INFO: renamed from: f */
        public abstract AbstractC8551u1 mo35062f();

        /* JADX INFO: renamed from: g */
        public abstract int mo35063g();
    }

    /* JADX INFO: renamed from: n0.o3$g */
    public enum g {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* JADX INFO: renamed from: n0.o3$h */
    public static final class h extends a {

        /* JADX INFO: renamed from: j */
        public final C11959g f32574j = new C11959g();

        /* JADX INFO: renamed from: k */
        public boolean f32575k = true;

        /* JADX INFO: renamed from: l */
        public StringBuilder f32576l = new StringBuilder();

        /* JADX INFO: renamed from: m */
        public boolean f32577m = false;

        /* JADX INFO: renamed from: n */
        public List<d> f32578n = new ArrayList();

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m35071a(h hVar, C8523o3 c8523o3, g gVar) {
            Iterator<d> it = hVar.f32578n.iterator();
            while (it.hasNext()) {
                it.next().mo6096a(c8523o3, gVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m35072b(C8523o3 c8523o3) {
            C8506l1 c8506l1M35020l = c8523o3.m35020l();
            if (c8506l1M35020l.m34962k() != -1) {
                this.f32577m = true;
                this.f32561b.m34987v(C8523o3.m35011f(c8506l1M35020l.m34962k(), this.f32561b.m34979n()));
            }
            m35078h(c8506l1M35020l.m34956e());
            m35079i(c8506l1M35020l.m34959h());
            m35080j(c8506l1M35020l.m34963l());
            this.f32561b.m34969b(c8523o3.m35020l().m34961j());
            this.f32562c.addAll(c8523o3.m35012c());
            this.f32563d.addAll(c8523o3.m35021m());
            this.f32561b.m34968a(c8523o3.m35019k());
            this.f32564e.addAll(c8523o3.m35023o());
            if (c8523o3.m35013d() != null) {
                this.f32578n.add(c8523o3.m35013d());
            }
            if (c8523o3.m35016h() != null) {
                this.f32566g = c8523o3.m35016h();
            }
            this.f32560a.addAll(c8523o3.m35017i());
            this.f32561b.m34978m().addAll(c8506l1M35020l.m34960i());
            if (!m35076f().containsAll(this.f32561b.m34978m())) {
                C5555r1.m25289a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f32575k = false;
                this.f32576l.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
            }
            if (c8523o3.m35022n() != this.f32567h && c8523o3.m35022n() != 0 && this.f32567h != 0) {
                C5555r1.m25289a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f32575k = false;
                this.f32576l.append("Invalid configuration due to that two non-default session types are set");
            } else if (c8523o3.m35022n() != 0) {
                this.f32567h = c8523o3.m35022n();
            }
            if (c8523o3.f32552b != null) {
                if (this.f32568i == c8523o3.f32552b || this.f32568i == null) {
                    this.f32568i = c8523o3.f32552b;
                } else {
                    C5555r1.m25289a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f32575k = false;
                    this.f32576l.append("Invalid configuration due to that two different postview output configs are set");
                }
            }
            this.f32561b.m34972e(c8506l1M35020l.m34958g());
        }

        /* JADX INFO: renamed from: c */
        public C8523o3 m35073c() {
            if (!this.f32575k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.f32560a);
            this.f32574j.m46364c(arrayList);
            if (this.f32567h == 1) {
                new C10859g().m42838e(arrayList, this.f32561b);
            }
            return new C8523o3(arrayList, new ArrayList(this.f32562c), new ArrayList(this.f32563d), new ArrayList(this.f32564e), this.f32561b.m34975h(), !this.f32578n.isEmpty() ? new d() { // from class: n0.p3
                @Override // p297n0.C8523o3.d
                /* JADX INFO: renamed from: a */
                public final void mo6096a(C8523o3 c8523o3, C8523o3.g gVar) {
                    C8523o3.h.m35071a(this.f32596a, c8523o3, gVar);
                }
            } : null, this.f32566g, this.f32567h, this.f32568i);
        }

        /* JADX INFO: renamed from: d */
        public void m35074d() {
            this.f32560a.clear();
            this.f32561b.m34976i();
        }

        /* JADX INFO: renamed from: e */
        public String m35075e() {
            return !this.f32577m ? "Template is not set" : this.f32576l.toString();
        }

        /* JADX INFO: renamed from: f */
        public final List<AbstractC8551u1> m35076f() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f32560a) {
                arrayList.add(fVar.mo35062f());
                Iterator<AbstractC8551u1> it = fVar.mo35061e().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: g */
        public boolean m35077g() {
            return this.f32577m && this.f32575k;
        }

        /* JADX INFO: renamed from: h */
        public final void m35078h(Range<Integer> range) {
            Range<Integer> range2 = AbstractC8548t3.f32666a;
            if (range.equals(range2)) {
                return;
            }
            if (this.f32561b.m34977l().equals(range2)) {
                this.f32561b.m34982q(range);
                return;
            }
            if (this.f32561b.m34977l().equals(range)) {
                return;
            }
            this.f32575k = false;
            String str = "Different ExpectedFrameRateRange values; current = " + this.f32561b.m34977l() + ", new = " + range;
            C5555r1.m25291c("ValidatingBuilder", str);
            this.f32576l.append(str);
        }

        /* JADX INFO: renamed from: i */
        public final void m35079i(int i10) {
            if (i10 != 0) {
                this.f32561b.m34986u(i10);
            }
        }

        /* JADX INFO: renamed from: j */
        public final void m35080j(int i10) {
            if (i10 != 0) {
                this.f32561b.m34989x(i10);
            }
        }
    }

    public C8523o3(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<AbstractC8549u> list4, C8506l1 c8506l1, d dVar, InputConfiguration inputConfiguration, int i10, f fVar) {
        this.f32551a = list;
        this.f32553c = Collections.unmodifiableList(list2);
        this.f32554d = Collections.unmodifiableList(list3);
        this.f32555e = Collections.unmodifiableList(list4);
        this.f32556f = dVar;
        this.f32557g = c8506l1;
        this.f32559i = inputConfiguration;
        this.f32558h = i10;
        this.f32552b = fVar;
    }

    /* JADX INFO: renamed from: b */
    public static C8523o3 m35010b() {
        return new C8523o3(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new C8506l1.a().m34975h(), null, null, 0, null);
    }

    /* JADX INFO: renamed from: f */
    public static int m35011f(int i10, int i11) {
        List<Integer> list = f32550j;
        return list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11)) ? i10 : i11;
    }

    /* JADX INFO: renamed from: c */
    public List<CameraDevice.StateCallback> m35012c() {
        return this.f32553c;
    }

    /* JADX INFO: renamed from: d */
    public d m35013d() {
        return this.f32556f;
    }

    /* JADX INFO: renamed from: e */
    public Range<Integer> m35014e() {
        return this.f32557g.m34956e();
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC8516n1 m35015g() {
        return this.f32557g.m34958g();
    }

    /* JADX INFO: renamed from: h */
    public InputConfiguration m35016h() {
        return this.f32559i;
    }

    /* JADX INFO: renamed from: i */
    public List<f> m35017i() {
        return this.f32551a;
    }

    /* JADX INFO: renamed from: j */
    public f m35018j() {
        return this.f32552b;
    }

    /* JADX INFO: renamed from: k */
    public List<AbstractC8549u> m35019k() {
        return this.f32557g.m34954c();
    }

    /* JADX INFO: renamed from: l */
    public C8506l1 m35020l() {
        return this.f32557g;
    }

    /* JADX INFO: renamed from: m */
    public List<CameraCaptureSession.StateCallback> m35021m() {
        return this.f32554d;
    }

    /* JADX INFO: renamed from: n */
    public int m35022n() {
        return this.f32558h;
    }

    /* JADX INFO: renamed from: o */
    public List<AbstractC8549u> m35023o() {
        return this.f32555e;
    }

    /* JADX INFO: renamed from: p */
    public List<AbstractC8551u1> m35024p() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f32551a) {
            arrayList.add(fVar.mo35062f());
            Iterator<AbstractC8551u1> it = fVar.mo35061e().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: q */
    public int m35025q() {
        return this.f32557g.m34962k();
    }
}
