package p433s0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p021b1.C1090g;
import p144g0.AbstractC5537n;
import p144g0.AbstractC5576w2;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p144g0.C5518i0;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.C5557s;
import p144g0.C5572v2;
import p144g0.C5584y2;
import p144g0.InterfaceC5529l;
import p144g0.InterfaceC5533m;
import p144g0.InterfaceC5561t;
import p159h0.InterfaceC6073a;
import p184i0.AbstractC6377b;
import p205j0.ResolvedFeatureGroup;
import p297n0.AbstractC8548t3;
import p297n0.C8463e;
import p297n0.C8469f;
import p297n0.C8478g2;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.InterfaceC8482h0;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8505l0;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8525p0;
import p372q0.C10212c;
import p493v0.C11957e;
import p547x0.C12767z0;
import p549x2.C12778g;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: s0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10858f implements InterfaceC5529l {

    /* JADX INFO: renamed from: a */
    public final C8469f f40232a;

    /* JADX INFO: renamed from: b */
    public final C8469f f40233b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8498j4 f40234c;

    /* JADX INFO: renamed from: d */
    public final C5557s f40235d;

    /* JADX INFO: renamed from: g */
    public final InterfaceC6073a f40238g;

    /* JADX INFO: renamed from: h */
    public C5584y2 f40239h;

    /* JADX INFO: renamed from: l */
    public final InterfaceC8482h0 f40243l;

    /* JADX INFO: renamed from: p */
    public AbstractC5576w2 f40247p;

    /* JADX INFO: renamed from: q */
    public C1090g f40248q;

    /* JADX INFO: renamed from: r */
    public final C5518i0 f40249r;

    /* JADX INFO: renamed from: s */
    public final C5518i0 f40250s;

    /* JADX INFO: renamed from: u */
    public final InterfaceC10865m f40252u;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC5576w2> f40236e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final List<AbstractC5576w2> f40237f = new ArrayList();

    /* JADX INFO: renamed from: i */
    public List<AbstractC5537n> f40240i = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: j */
    public int f40241j = 0;

    /* JADX INFO: renamed from: k */
    public Range<Integer> f40242k = AbstractC8548t3.f32666a;

    /* JADX INFO: renamed from: m */
    public final Object f40244m = new Object();

    /* JADX INFO: renamed from: n */
    public boolean f40245n = true;

    /* JADX INFO: renamed from: o */
    public InterfaceC8516n1 f40246o = null;

    /* JADX INFO: renamed from: t */
    public final C11957e f40251t = new C11957e();

    /* JADX INFO: renamed from: s0.f$a */
    public static final class a extends Exception {
        public a(Throwable th2) {
            super(th2);
        }
    }

    /* JADX INFO: renamed from: s0.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public InterfaceC8492i4<?> f40253a;

        /* JADX INFO: renamed from: b */
        public InterfaceC8492i4<?> f40254b;

        public b(InterfaceC8492i4<?> interfaceC8492i4, InterfaceC8492i4<?> interfaceC8492i5) {
            this.f40253a = interfaceC8492i4;
            this.f40254b = interfaceC8492i5;
        }
    }

    public C10858f(InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, C8463e c8463e, C8463e c8463e2, C5518i0 c5518i0, C5518i0 c5518i1, InterfaceC6073a interfaceC6073a, InterfaceC10865m interfaceC10865m, InterfaceC8498j4 interfaceC8498j4) {
        this.f40243l = c8463e.m34782C();
        this.f40232a = new C8469f(interfaceC8525p0, c8463e);
        if (interfaceC8525p1 == null || c8463e2 == null) {
            this.f40233b = null;
        } else {
            this.f40233b = new C8469f(interfaceC8525p1, c8463e2);
        }
        this.f40249r = c5518i0;
        this.f40250s = c5518i1;
        this.f40238g = interfaceC6073a;
        this.f40234c = interfaceC8498j4;
        this.f40235d = C5557s.m25303b(c8463e, c8463e2);
        this.f40252u = interfaceC10865m;
    }

    /* JADX INFO: renamed from: B */
    public static Matrix m42779B(Rect rect, Size size) {
        C12778g.m48582b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    /* JADX INFO: renamed from: D */
    public static void m42780D(Collection<AbstractC5576w2> collection) {
        Iterator<AbstractC5576w2> it = collection.iterator();
        while (it.hasNext()) {
            it.next().m25418Y(null);
        }
    }

    /* JADX INFO: renamed from: I */
    public static InterfaceC8492i4<?> m42781I(InterfaceC8498j4 interfaceC8498j4, C1090g c1090g) {
        InterfaceC8492i4<?> interfaceC8492i4Mo6125m = new C5488a2.a().m25024f().mo6125m(false, interfaceC8498j4);
        if (interfaceC8492i4Mo6125m == null) {
            return null;
        }
        C8567x2 c8567x2M35220l0 = C8567x2.m35220l0(interfaceC8492i4Mo6125m);
        c8567x2M35220l0.m35221m0(InterfaceC10869q.f40280N);
        return c1090g.mo6110D(c8567x2M35220l0).mo6140e();
    }

    /* JADX INFO: renamed from: K */
    private int m42782K() {
        synchronized (this.f40244m) {
            try {
                return this.f40238g.mo20255e() == 2 ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static Map<AbstractC5576w2, b> m42783L(Collection<AbstractC5576w2> collection, InterfaceC8498j4 interfaceC8498j4, InterfaceC8498j4 interfaceC8498j5, int i10, Range<Integer> range) {
        HashMap map = new HashMap();
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            map.put(abstractC5576w2, new b(C1090g.m6098A0(abstractC5576w2) ? m42781I(interfaceC8498j4, (C1090g) abstractC5576w2) : abstractC5576w2.mo6125m(false, interfaceC8498j4), m42803v(abstractC5576w2, abstractC5576w2.mo6125m(true, interfaceC8498j5), i10, range)));
        }
        return map;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m42784Q(AbstractC8548t3 abstractC8548t3, C8523o3 c8523o3) {
        InterfaceC8516n1 interfaceC8516n1Mo35107d = abstractC8548t3.mo35107d();
        InterfaceC8516n1 interfaceC8516n1M35015g = c8523o3.m35015g();
        Objects.requireNonNull(interfaceC8516n1Mo35107d);
        if (interfaceC8516n1Mo35107d.mo34738b().size() != c8523o3.m35015g().mo34738b().size()) {
            return true;
        }
        for (InterfaceC8516n1.a<?> aVar : interfaceC8516n1Mo35107d.mo34738b()) {
            if (!interfaceC8516n1M35015g.mo34737a(aVar) || !Objects.equals(interfaceC8516n1M35015g.mo34741e(aVar), interfaceC8516n1Mo35107d.mo34741e(aVar))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m42785R(Collection<AbstractC5576w2> collection) {
        Iterator<AbstractC5576w2> it = collection.iterator();
        while (it.hasNext()) {
            if (m42793a0(it.next().m25435l().m34857M())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m42786S(Collection<AbstractC5576w2> collection) {
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            if (m42792Z(abstractC5576w2)) {
                InterfaceC8492i4<?> interfaceC8492i4M25435l = abstractC5576w2.m25435l();
                InterfaceC8516n1.a<?> aVar = C8478g2.f32397U;
                if (interfaceC8492i4M25435l.mo34737a(aVar) && ((Integer) C12778g.m48587g((Integer) interfaceC8492i4M25435l.mo34741e(aVar))).intValue() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: T */
    public static boolean m42787T(Collection<AbstractC5576w2> collection) {
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            if (m42792Z(abstractC5576w2)) {
                InterfaceC8492i4<?> interfaceC8492i4M25435l = abstractC5576w2.m25435l();
                InterfaceC8516n1.a<?> aVar = C8478g2.f32397U;
                if (interfaceC8492i4M25435l.mo34737a(aVar) && ((Integer) C12778g.m48587g((Integer) interfaceC8492i4M25435l.mo34741e(aVar))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m42788U(Collection<AbstractC5576w2> collection) {
        Iterator<AbstractC5576w2> it = collection.iterator();
        while (it.hasNext()) {
            if (m42796e0(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: W */
    public static boolean m42789W(Collection<AbstractC5576w2> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            if (m42794b0(abstractC5576w2) || C1090g.m6098A0(abstractC5576w2)) {
                z10 = true;
            } else if (m42792Z(abstractC5576w2)) {
                z11 = true;
            }
        }
        return z10 && !z11;
    }

    /* JADX INFO: renamed from: X */
    public static boolean m42790X(Collection<AbstractC5576w2> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            if (m42794b0(abstractC5576w2) || C1090g.m6098A0(abstractC5576w2)) {
                z11 = true;
            } else if (m42792Z(abstractC5576w2)) {
                z10 = true;
            }
        }
        return z10 && !z11;
    }

    @SafeVarargs
    /* JADX INFO: renamed from: Y */
    public static boolean m42791Y(List<AbstractC5576w2>... listArr) {
        boolean z10 = false;
        for (List<AbstractC5576w2> list : listArr) {
            Iterator<AbstractC5576w2> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().m25437o() != null) {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                return z10;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: Z */
    public static boolean m42792Z(AbstractC5576w2 abstractC5576w2) {
        return abstractC5576w2 instanceof C5507f1;
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m42793a0(C5526k0 c5526k0) {
        return (c5526k0.m25244a() == 10) || (c5526k0.m25245b() != 1 && c5526k0.m25245b() != 0);
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m42794b0(AbstractC5576w2 abstractC5576w2) {
        return abstractC5576w2 instanceof C5488a2;
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m42795d0(Collection<AbstractC5576w2> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (abstractC5576w2.m25407F(i11)) {
                    if (hashSet.contains(Integer.valueOf(i11))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i11));
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m42796e0(AbstractC5576w2 abstractC5576w2) {
        if (abstractC5576w2 != null) {
            if (abstractC5576w2.m25435l().mo34737a(InterfaceC8492i4.f32464G)) {
                return abstractC5576w2.m25435l().mo34921X() == InterfaceC8498j4.b.VIDEO_CAPTURE;
            }
            Log.e("CameraUseCaseAdapter", abstractC5576w2 + " UseCase does not have capture type.");
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m42797g(C5572v2 c5572v2) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(c5572v2.m25383q().getWidth(), c5572v2.m25383q().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        c5572v2.m25389w(surface, C10212c.m40915b(), new InterfaceC12772a() { // from class: s0.d
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C10858f.m42800m(surface, surfaceTexture, (C5572v2.g) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g0 */
    public static void m42798g0(Map<AbstractC5576w2, Set<AbstractC6377b>> map) {
        for (Map.Entry<AbstractC5576w2, Set<AbstractC6377b>> entry : map.entrySet()) {
            entry.getKey().m25418Y(entry.getValue());
        }
    }

    /* JADX INFO: renamed from: j0 */
    public static List<AbstractC5537n> m42799j0(List<AbstractC5537n> list, Collection<AbstractC5576w2> collection) {
        ArrayList arrayList = new ArrayList(list);
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            abstractC5576w2.m25417X(null);
            for (AbstractC5537n abstractC5537n : list) {
                if (abstractC5576w2.m25407F(abstractC5537n.m25273g())) {
                    C12778g.m48590j(abstractC5576w2.m25436n() == null, abstractC5576w2 + " already has effect" + abstractC5576w2.m25436n());
                    abstractC5576w2.m25417X(abstractC5537n);
                    arrayList.remove(abstractC5537n);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m42800m(Surface surface, SurfaceTexture surfaceTexture, C5572v2.g gVar) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: renamed from: p0 */
    public static void m42801p0(List<AbstractC5537n> list, Collection<AbstractC5576w2> collection, Collection<AbstractC5576w2> collection2) {
        List<AbstractC5537n> listM42799j0 = m42799j0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<AbstractC5537n> listM42799j1 = m42799j0(listM42799j0, arrayList);
        if (listM42799j1.isEmpty()) {
            return;
        }
        C5555r1.m25300l("CameraUseCaseAdapter", "Unused effects: " + listM42799j1);
    }

    /* JADX INFO: renamed from: u */
    public static Map<AbstractC5576w2, Set<AbstractC6377b>> m42802u(Collection<AbstractC5576w2> collection, ResolvedFeatureGroup resolvedFeatureGroup) {
        HashMap map = new HashMap();
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            map.put(abstractC5576w2, abstractC5576w2.m25437o());
            abstractC5576w2.m25418Y(resolvedFeatureGroup != null ? resolvedFeatureGroup.m28530a() : null);
        }
        return map;
    }

    /* JADX INFO: renamed from: v */
    public static InterfaceC8492i4<?> m42803v(AbstractC5576w2 abstractC5576w2, InterfaceC8492i4<?> interfaceC8492i4, int i10, Range<Integer> range) {
        C8567x2 c8567x2M35220l0 = interfaceC8492i4 != null ? C8567x2.m35220l0(interfaceC8492i4) : C8567x2.m35219k0();
        c8567x2M35220l0.mo35187G(InterfaceC8492i4.f32459B, Integer.valueOf(i10));
        if (!AbstractC8548t3.f32666a.equals(range)) {
            c8567x2M35220l0.mo35186D(InterfaceC8492i4.f32460C, InterfaceC8516n1.c.HIGH_PRIORITY_REQUIRED, range);
            c8567x2M35220l0.mo35187G(InterfaceC8492i4.f32461D, Boolean.TRUE);
        }
        return abstractC5576w2.mo6110D(c8567x2M35220l0).mo6140e();
    }

    /* JADX INFO: renamed from: z */
    public static Collection<AbstractC5576w2> m42804z(Collection<AbstractC5576w2> collection, AbstractC5576w2 abstractC5576w2, C1090g c1090g) {
        ArrayList arrayList = new ArrayList(collection);
        if (abstractC5576w2 != null) {
            arrayList.add(abstractC5576w2);
        }
        if (c1090g != null) {
            arrayList.add(c1090g);
            arrayList.removeAll(c1090g.m6130s0());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX INFO: renamed from: A */
    public final AbstractC5576w2 m42805A(Collection<AbstractC5576w2> collection, C1090g c1090g) {
        AbstractC5576w2 abstractC5576w2M42807E;
        synchronized (this.f40244m) {
            try {
                ArrayList arrayList = new ArrayList(collection);
                if (c1090g != null) {
                    arrayList.add(c1090g);
                    arrayList.removeAll(c1090g.m6130s0());
                }
                if (!m42816V()) {
                    abstractC5576w2M42807E = null;
                } else if (m42790X(arrayList)) {
                    abstractC5576w2M42807E = m42794b0(this.f40247p) ? this.f40247p : m42808F();
                } else if (m42789W(arrayList)) {
                    abstractC5576w2M42807E = m42792Z(this.f40247p) ? this.f40247p : m42807E();
                } else {
                    abstractC5576w2M42807E = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC5576w2M42807E;
    }

    /* JADX INFO: renamed from: C */
    public final void m42806C(Collection<AbstractC5576w2> collection) {
        if (m42815P()) {
            if (m42785R(collection)) {
                throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
            }
            if (m42786S(collection)) {
                throw new IllegalArgumentException("Extensions are not supported for use with Raw image capture.");
            }
        }
        synchronized (this.f40244m) {
            try {
                if (!this.f40240i.isEmpty() && (m42787T(collection) || m42786S(collection))) {
                    throw new IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final C5507f1 m42807E() {
        return new C5507f1.b().m25138s("ImageCapture-Extra").m25126f();
    }

    /* JADX INFO: renamed from: F */
    public final C5488a2 m42808F() {
        C5488a2 c5488a2M25024f = new C5488a2.a().m25033p("Preview-Extra").m25024f();
        c5488a2M25024f.m25019q0(new C5488a2.c() { // from class: s0.e
            @Override // p144g0.C5488a2.c
            /* JADX INFO: renamed from: a */
            public final void mo1602a(C5572v2 c5572v2) {
                C10858f.m42797g(c5572v2);
            }
        });
        return c5488a2M25024f;
    }

    /* JADX INFO: renamed from: G */
    public final C1090g m42809G(Collection<AbstractC5576w2> collection, boolean z10) {
        synchronized (this.f40244m) {
            try {
                Set<AbstractC5576w2> setM42813N = m42813N(collection, z10);
                if (setM42813N.size() >= 2 || (m42815P() && m42788U(setM42813N))) {
                    C1090g c1090g = this.f40248q;
                    if (c1090g == null || !c1090g.m6130s0().equals(setM42813N)) {
                        if (!m42795d0(setM42813N)) {
                            return null;
                        }
                        return new C1090g(this.f40232a, this.f40233b, this.f40249r, this.f40250s, setM42813N, this.f40234c);
                    }
                    this.f40248q.m6113F0(setM42813N);
                    C1090g c1090g2 = this.f40248q;
                    Objects.requireNonNull(c1090g2);
                    return c1090g2;
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public void m42810H() {
        synchronized (this.f40244m) {
            try {
                if (this.f40245n) {
                    this.f40232a.mo6149j(new ArrayList(this.f40237f));
                    C8469f c8469f = this.f40233b;
                    if (c8469f != null) {
                        c8469f.mo6149j(new ArrayList(this.f40237f));
                    }
                    m42832x();
                    this.f40245n = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public C5557s m42811J() {
        return this.f40235d;
    }

    /* JADX INFO: renamed from: M */
    public final int m42812M(boolean z10) {
        int iM25273g;
        synchronized (this.f40244m) {
            try {
                Iterator<AbstractC5537n> it = this.f40240i.iterator();
                AbstractC5537n abstractC5537n = null;
                while (true) {
                    iM25273g = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    AbstractC5537n next = it.next();
                    if (C12767z0.m48557d(next.m25273g()) > 1) {
                        C12778g.m48590j(abstractC5537n == null, "Can only have one sharing effect.");
                        abstractC5537n = next;
                    }
                }
                if (abstractC5537n != null) {
                    iM25273g = abstractC5537n.m25273g();
                }
                if (z10) {
                    iM25273g |= 3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iM25273g;
    }

    /* JADX INFO: renamed from: N */
    public final Set<AbstractC5576w2> m42813N(Collection<AbstractC5576w2> collection, boolean z10) {
        HashSet hashSet = new HashSet();
        int iM42812M = m42812M(z10);
        for (AbstractC5576w2 abstractC5576w2 : collection) {
            C12778g.m48582b(!C1090g.m6098A0(abstractC5576w2), "Only support one level of sharing for now.");
            if (abstractC5576w2.m25407F(iM42812M)) {
                hashSet.add(abstractC5576w2);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: O */
    public List<AbstractC5576w2> m42814O() {
        ArrayList arrayList;
        synchronized (this.f40244m) {
            arrayList = new ArrayList(this.f40236e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m42815P() {
        boolean z10;
        synchronized (this.f40244m) {
            z10 = this.f40243l.m34853w(null) != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m42816V() {
        boolean z10;
        synchronized (this.f40244m) {
            z10 = true;
            if (this.f40243l.m34852v() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // p144g0.InterfaceC5529l
    /* JADX INFO: renamed from: c */
    public InterfaceC5533m mo18610c() {
        return this.f40232a.mo18610c();
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m42817c0() {
        return (m42815P() || this.f40233b != null || this.f40241j == 1) ? false : true;
    }

    @Override // p144g0.InterfaceC5529l
    /* JADX INFO: renamed from: d */
    public InterfaceC5561t mo18611d() {
        return this.f40232a.mo18611d();
    }

    /* JADX INFO: renamed from: f0 */
    public void m42818f0(Collection<AbstractC5576w2> collection) {
        synchronized (this.f40244m) {
            m42780D(collection);
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f40236e);
            linkedHashSet.removeAll(collection);
            m42829s(m42833y(linkedHashSet, this.f40233b != null, false));
        }
    }

    /* JADX INFO: renamed from: h */
    public void m42819h(boolean z10) {
        this.f40232a.mo34797h(z10);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m42820h0() {
        synchronized (this.f40244m) {
            try {
                if (this.f40246o != null) {
                    this.f40232a.mo6146e().mo34731l(this.f40246o);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m42821i0(List<AbstractC5537n> list) {
        synchronized (this.f40244m) {
            this.f40240i = list;
        }
    }

    /* JADX INFO: renamed from: k0 */
    public void m42822k0(Range<Integer> range) {
        synchronized (this.f40244m) {
            this.f40242k = range;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void m42823l0(int i10) {
        synchronized (this.f40244m) {
            this.f40241j = i10;
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m42824m0(C5584y2 c5584y2) {
        synchronized (this.f40244m) {
            this.f40239h = c5584y2;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m42825n(Collection<AbstractC5576w2> collection, ResolvedFeatureGroup resolvedFeatureGroup) {
        C5555r1.m25289a("CameraUseCaseAdapter", "addUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + resolvedFeatureGroup);
        synchronized (this.f40244m) {
            try {
                m42830t();
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f40236e);
                linkedHashSet.addAll(collection);
                Map<AbstractC5576w2, Set<AbstractC6377b>> mapM42802u = m42802u(linkedHashSet, resolvedFeatureGroup);
                try {
                    m42829s(m42833y(linkedHashSet, this.f40233b != null, false));
                } catch (IllegalArgumentException e10) {
                    m42798g0(mapM42802u);
                    throw new a(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m42826n0(Collection<AbstractC5576w2> collection) {
        if (m42815P() && m42788U(collection)) {
            return true;
        }
        return this.f40251t.m46361a(this.f40232a.mo6150k().mo6202e(), collection);
    }

    /* JADX INFO: renamed from: o0 */
    public CalculatedUseCaseInfo m42827o0(Collection<AbstractC5576w2> collection, ResolvedFeatureGroup resolvedFeatureGroup, boolean z10) {
        CalculatedUseCaseInfo calculatedUseCaseInfoM42833y;
        C5555r1.m25289a("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + collection + ", featureGroup = " + resolvedFeatureGroup);
        synchronized (this.f40244m) {
            m42830t();
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f40236e);
            linkedHashSet.addAll(collection);
            Map<AbstractC5576w2, Set<AbstractC6377b>> mapM42802u = m42802u(linkedHashSet, resolvedFeatureGroup);
            try {
                try {
                    calculatedUseCaseInfoM42833y = m42833y(linkedHashSet, this.f40233b != null, z10);
                    m42798g0(mapM42802u);
                } catch (IllegalArgumentException e10) {
                    throw new a(e10);
                }
            } catch (Throwable th2) {
                m42798g0(mapM42802u);
                throw th2;
            }
        }
        return calculatedUseCaseInfoM42833y;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m42828q0(Map<AbstractC5576w2, AbstractC8548t3> map, Collection<AbstractC5576w2> collection) {
        Map<AbstractC5576w2, AbstractC8548t3> map2;
        synchronized (this.f40244m) {
            try {
                if (this.f40239h == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map<AbstractC5576w2, Rect> mapM42884a = C10871s.m42884a(this.f40232a.mo6150k().mo34760h(), this.f40232a.mo6150k().mo25311i() == 0, this.f40239h.m25479a(), this.f40232a.mo6150k().mo6203w(this.f40239h.m25481c()), this.f40239h.m25482d(), this.f40239h.m25480b(), map2);
                    for (AbstractC5576w2 abstractC5576w2 : collection) {
                        abstractC5576w2.mo22795b0((Rect) C12778g.m48587g(mapM42884a.get(abstractC5576w2)));
                    }
                }
                for (AbstractC5576w2 abstractC5576w3 : collection) {
                    abstractC5576w3.mo25319Z(m42779B(this.f40232a.mo6150k().mo34760h(), ((AbstractC8548t3) C12778g.m48587g(map2.get(abstractC5576w3))).mo35109f()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m42829s(CalculatedUseCaseInfo calculatedUseCaseInfo) {
        m42828q0(calculatedUseCaseInfo.getPrimaryStreamSpecResult().m42851b(), calculatedUseCaseInfo.m42769b());
        m42801p0(this.f40240i, calculatedUseCaseInfo.m42769b(), calculatedUseCaseInfo.m42768a());
        Iterator<AbstractC5576w2> it = calculatedUseCaseInfo.m42771d().iterator();
        while (it.hasNext()) {
            it.next().m25423c0(this.f40232a);
        }
        this.f40232a.mo6149j(calculatedUseCaseInfo.m42771d());
        if (this.f40233b != null) {
            for (AbstractC5576w2 abstractC5576w2 : calculatedUseCaseInfo.m42771d()) {
                C8469f c8469f = this.f40233b;
                Objects.requireNonNull(c8469f);
                abstractC5576w2.m25423c0(c8469f);
            }
            C8469f c8469f2 = this.f40233b;
            Objects.requireNonNull(c8469f2);
            c8469f2.mo6149j(calculatedUseCaseInfo.m42771d());
        }
        if (calculatedUseCaseInfo.m42771d().isEmpty()) {
            for (AbstractC5576w2 abstractC5576w3 : calculatedUseCaseInfo.m42772e()) {
                Map<AbstractC5576w2, AbstractC8548t3> mapM42851b = calculatedUseCaseInfo.getPrimaryStreamSpecResult().m42851b();
                if (mapM42851b.containsKey(abstractC5576w3)) {
                    AbstractC8548t3 abstractC8548t3 = mapM42851b.get(abstractC5576w3);
                    Objects.requireNonNull(abstractC8548t3);
                    InterfaceC8516n1 interfaceC8516n1Mo35107d = abstractC8548t3.mo35107d();
                    if (interfaceC8516n1Mo35107d != null && m42784Q(abstractC8548t3, abstractC5576w3.m25448z())) {
                        abstractC5576w3.m25429f0(interfaceC8516n1Mo35107d);
                        if (this.f40245n) {
                            this.f40232a.mo6147g(abstractC5576w3);
                            C8469f c8469f3 = this.f40233b;
                            if (c8469f3 != null) {
                                Objects.requireNonNull(c8469f3);
                                c8469f3.mo6147g(abstractC5576w3);
                            }
                        }
                    }
                }
            }
        }
        for (AbstractC5576w2 abstractC5576w4 : calculatedUseCaseInfo.m42770c()) {
            b bVar = calculatedUseCaseInfo.m42777j().get(abstractC5576w4);
            Objects.requireNonNull(bVar);
            C8469f c8469f4 = this.f40233b;
            if (c8469f4 != null) {
                C8469f c8469f5 = this.f40232a;
                Objects.requireNonNull(c8469f4);
                abstractC5576w4.m25424d(c8469f5, c8469f4, bVar.f40253a, bVar.f40254b);
                abstractC5576w4.m25427e0((AbstractC8548t3) C12778g.m48587g(calculatedUseCaseInfo.getPrimaryStreamSpecResult().m42851b().get(abstractC5576w4)), ((StreamSpecQueryResult) C12778g.m48587g(calculatedUseCaseInfo.getSecondaryStreamSpecResult())).m42851b().get(abstractC5576w4));
            } else {
                abstractC5576w4.m25424d(this.f40232a, null, bVar.f40253a, bVar.f40254b);
                abstractC5576w4.m25427e0((AbstractC8548t3) C12778g.m48587g(calculatedUseCaseInfo.getPrimaryStreamSpecResult().m42851b().get(abstractC5576w4)), null);
            }
        }
        if (this.f40245n) {
            this.f40232a.mo6148i(calculatedUseCaseInfo.m42770c());
            C8469f c8469f6 = this.f40233b;
            if (c8469f6 != null) {
                Objects.requireNonNull(c8469f6);
                c8469f6.mo6148i(calculatedUseCaseInfo.m42770c());
            }
        }
        Iterator<AbstractC5576w2> it2 = calculatedUseCaseInfo.m42770c().iterator();
        while (it2.hasNext()) {
            it2.next().m25414M();
        }
        this.f40236e.clear();
        this.f40236e.addAll(calculatedUseCaseInfo.m42768a());
        this.f40237f.clear();
        this.f40237f.addAll(calculatedUseCaseInfo.m42769b());
        this.f40247p = calculatedUseCaseInfo.getPlaceholderForExtensions();
        this.f40248q = calculatedUseCaseInfo.getStreamSharing();
    }

    /* JADX INFO: renamed from: t */
    public final void m42830t() {
        this.f40232a.mo34799o(this.f40243l);
        C8469f c8469f = this.f40233b;
        if (c8469f != null) {
            c8469f.mo34799o(this.f40243l);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m42831w() {
        synchronized (this.f40244m) {
            try {
                if (!this.f40245n) {
                    if (!this.f40237f.isEmpty()) {
                        this.f40232a.mo34799o(this.f40243l);
                        C8469f c8469f = this.f40233b;
                        if (c8469f != null) {
                            c8469f.mo34799o(this.f40243l);
                        }
                    }
                    this.f40232a.mo6148i(this.f40237f);
                    C8469f c8469f2 = this.f40233b;
                    if (c8469f2 != null) {
                        c8469f2.mo6148i(this.f40237f);
                    }
                    m42820h0();
                    Iterator<AbstractC5576w2> it = this.f40237f.iterator();
                    while (it.hasNext()) {
                        it.next().m25414M();
                    }
                    this.f40245n = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m42832x() {
        synchronized (this.f40244m) {
            InterfaceC8505l0 interfaceC8505l0Mo6146e = this.f40232a.mo6146e();
            this.f40246o = interfaceC8505l0Mo6146e.mo34729j();
            interfaceC8505l0Mo6146e.mo34733n();
        }
    }

    /* JADX INFO: renamed from: y */
    public final CalculatedUseCaseInfo m42833y(Collection<AbstractC5576w2> collection, boolean z10, boolean z11) {
        StreamSpecQueryResult c10864lMo42852a;
        boolean z12 = z11;
        m42806C(collection);
        if (!z10 && m42826n0(collection)) {
            return m42833y(collection, true, z12);
        }
        C1090g c1090gM42809G = m42809G(collection, z10);
        AbstractC5576w2 abstractC5576w2M42805A = m42805A(collection, c1090gM42809G);
        Collection<AbstractC5576w2> collectionM42804z = m42804z(collection, abstractC5576w2M42805A, c1090gM42809G);
        ArrayList arrayList = new ArrayList(collectionM42804z);
        arrayList.removeAll(this.f40237f);
        ArrayList arrayList2 = new ArrayList(collectionM42804z);
        arrayList2.retainAll(this.f40237f);
        ArrayList arrayList3 = new ArrayList(this.f40237f);
        arrayList3.removeAll(collectionM42804z);
        Map<AbstractC5576w2, b> mapM42783L = m42783L(arrayList, this.f40243l.m34851k(), this.f40234c, this.f40241j, this.f40242k);
        boolean zM42791Y = m42791Y(arrayList, arrayList2);
        try {
            StreamSpecQueryResult c10864lMo42852a2 = this.f40252u.mo42852a(m42782K(), this.f40232a.mo6150k(), arrayList, arrayList2, this.f40243l, this.f40241j, this.f40242k, zM42791Y, z12);
            try {
                if (this.f40233b != null) {
                    InterfaceC10865m interfaceC10865m = this.f40252u;
                    int iM42782K = m42782K();
                    C8469f c8469f = this.f40233b;
                    Objects.requireNonNull(c8469f);
                    z12 = z11;
                    c10864lMo42852a = interfaceC10865m.mo42852a(iM42782K, c8469f.mo6150k(), arrayList, arrayList2, this.f40243l, this.f40241j, this.f40242k, zM42791Y, z12);
                } else {
                    c10864lMo42852a = null;
                }
                return new CalculatedUseCaseInfo(collection, collectionM42804z, arrayList, arrayList2, arrayList3, c1090gM42809G, abstractC5576w2M42805A, mapM42783L, c10864lMo42852a2, c10864lMo42852a);
            } catch (IllegalArgumentException e10) {
                e = e10;
                z12 = z11;
                if (z10 || !m42817c0()) {
                    throw e;
                }
                return m42833y(collection, true, z12);
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
        }
    }
}
