package p144g0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p002a1.C0054c;
import p184i0.AbstractC6377b;
import p233k0.DynamicRangeFeature;
import p233k0.FpsRangeFeature;
import p233k0.VideoStabilizationFeature;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8505l0;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p353p0.C9819a0;
import p433s0.C10858f;
import p433s0.InterfaceC10869q;
import p518w0.C12394e;
import p547x0.C12767z0;
import p549x2.C12778g;

/* JADX INFO: renamed from: g0.w2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5576w2 {

    /* JADX INFO: renamed from: e */
    public InterfaceC8492i4<?> f21818e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8492i4<?> f21819f;

    /* JADX INFO: renamed from: g */
    public Set<AbstractC6377b> f21820g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8492i4<?> f21821h;

    /* JADX INFO: renamed from: i */
    public AbstractC8548t3 f21822i;

    /* JADX INFO: renamed from: j */
    public InterfaceC8492i4<?> f21823j;

    /* JADX INFO: renamed from: k */
    public Rect f21824k;

    /* JADX INFO: renamed from: m */
    public InterfaceC8525p0 f21826m;

    /* JADX INFO: renamed from: n */
    public InterfaceC8525p0 f21827n;

    /* JADX INFO: renamed from: o */
    public AbstractC5537n f21828o;

    /* JADX INFO: renamed from: p */
    public String f21829p;

    /* JADX INFO: renamed from: a */
    public boolean f21814a = false;

    /* JADX INFO: renamed from: b */
    public final Set<c> f21815b = new HashSet();

    /* JADX INFO: renamed from: c */
    public final Object f21816c = new Object();

    /* JADX INFO: renamed from: d */
    public b f21817d = b.INACTIVE;

    /* JADX INFO: renamed from: l */
    public Matrix f21825l = new Matrix();

    /* JADX INFO: renamed from: q */
    public C8523o3 f21830q = C8523o3.m35010b();

    /* JADX INFO: renamed from: r */
    public C8523o3 f21831r = C8523o3.m35010b();

    /* JADX INFO: renamed from: g0.w2$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21832a;

        static {
            int[] iArr = new int[VideoStabilizationFeature.b.values().length];
            f21832a = iArr;
            try {
                iArr[VideoStabilizationFeature.b.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21832a[VideoStabilizationFeature.b.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21832a[VideoStabilizationFeature.b.PREVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: g0.w2$b */
    public enum b {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: renamed from: g0.w2$c */
    public interface c {
        /* JADX INFO: renamed from: g */
        void mo6147g(AbstractC5576w2 abstractC5576w2);

        /* JADX INFO: renamed from: m */
        void mo6151m(AbstractC5576w2 abstractC5576w2);

        /* JADX INFO: renamed from: n */
        void mo6152n(AbstractC5576w2 abstractC5576w2);

        /* JADX INFO: renamed from: s */
        void mo6154s(AbstractC5576w2 abstractC5576w2);
    }

    public AbstractC5576w2(InterfaceC8492i4<?> interfaceC8492i4) {
        this.f21819f = interfaceC8492i4;
        this.f21821h = interfaceC8492i4;
    }

    /* JADX INFO: renamed from: A */
    public Set<C5526k0> mo6106A(InterfaceC8520o0 interfaceC8520o0) {
        return null;
    }

    /* JADX INFO: renamed from: B */
    public Set<Integer> mo6107B() {
        return Collections.EMPTY_SET;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: C */
    public int m25405C() {
        return ((InterfaceC8490i2) this.f21821h).m34899J(0);
    }

    /* JADX INFO: renamed from: D */
    public abstract InterfaceC8492i4.b<?, ?, ?> mo6110D(InterfaceC8516n1 interfaceC8516n1);

    /* JADX INFO: renamed from: E */
    public Rect m25406E() {
        return this.f21824k;
    }

    /* JADX INFO: renamed from: F */
    public boolean m25407F(int i10) {
        Iterator<Integer> it = mo6107B().iterator();
        while (it.hasNext()) {
            if (C12767z0.m48558e(i10, it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public boolean m25408G() {
        return this.f21814a;
    }

    /* JADX INFO: renamed from: H */
    public boolean m25409H(InterfaceC8525p0 interfaceC8525p0) {
        int iM25439q = m25439q();
        if (iM25439q == -1 || iM25439q == 0) {
            return false;
        }
        if (iM25439q == 1) {
            return true;
        }
        if (iM25439q == 2) {
            return interfaceC8525p0.mo34798l();
        }
        throw new AssertionError("Unknown mirrorMode: " + iM25439q);
    }

    /* JADX INFO: renamed from: I */
    public InterfaceC8492i4<?> m25410I(InterfaceC8520o0 interfaceC8520o0, InterfaceC8492i4<?> interfaceC8492i4, InterfaceC8492i4<?> interfaceC8492i5) {
        C8567x2 c8567x2M35219k0;
        if (interfaceC8492i5 != null) {
            c8567x2M35219k0 = C8567x2.m35220l0(interfaceC8492i5);
            c8567x2M35219k0.m35221m0(InterfaceC10869q.f40279M);
        } else {
            c8567x2M35219k0 = C8567x2.m35219k0();
        }
        if (this.f21819f.mo34737a(InterfaceC8490i2.f32444m) || this.f21819f.mo34737a(InterfaceC8490i2.f32448q)) {
            InterfaceC8516n1.a<C0054c> aVar = InterfaceC8490i2.f32452u;
            if (c8567x2M35219k0.mo34737a(aVar)) {
                c8567x2M35219k0.m35221m0(aVar);
            }
        }
        InterfaceC8492i4<?> interfaceC8492i6 = this.f21819f;
        InterfaceC8516n1.a<C0054c> aVar2 = InterfaceC8490i2.f32452u;
        if (interfaceC8492i6.mo34737a(aVar2)) {
            InterfaceC8516n1.a<Size> aVar3 = InterfaceC8490i2.f32450s;
            if (c8567x2M35219k0.mo34737a(aVar3) && ((C0054c) this.f21819f.mo34741e(aVar2)).m114d() != null) {
                c8567x2M35219k0.m35221m0(aVar3);
            }
        }
        Iterator<InterfaceC8516n1.a<?>> it = this.f21819f.mo34738b().iterator();
        while (it.hasNext()) {
            InterfaceC8516n1.m35003P(c8567x2M35219k0, c8567x2M35219k0, this.f21819f, it.next());
        }
        if (interfaceC8492i4 != null) {
            for (InterfaceC8516n1.a<?> aVar4 : interfaceC8492i4.mo34738b()) {
                if (!aVar4.mo34930c().equals(InterfaceC10869q.f40279M.mo34930c())) {
                    InterfaceC8516n1.m35003P(c8567x2M35219k0, c8567x2M35219k0, interfaceC8492i4, aVar4);
                }
            }
        }
        if (c8567x2M35219k0.mo34737a(InterfaceC8490i2.f32448q)) {
            InterfaceC8516n1.a<Integer> aVar5 = InterfaceC8490i2.f32444m;
            if (c8567x2M35219k0.mo34737a(aVar5)) {
                c8567x2M35219k0.m35221m0(aVar5);
            }
        }
        InterfaceC8516n1.a<C0054c> aVar6 = InterfaceC8490i2.f32452u;
        if (c8567x2M35219k0.mo34737a(aVar6) && ((C0054c) c8567x2M35219k0.mo34741e(aVar6)).m111a() != 0) {
            c8567x2M35219k0.mo35187G(InterfaceC8492i4.f32462E, Boolean.TRUE);
        }
        m25422c(c8567x2M35219k0);
        return mo6116Q(interfaceC8520o0, mo6110D(c8567x2M35219k0));
    }

    /* JADX INFO: renamed from: J */
    public final void m25411J() {
        this.f21817d = b.ACTIVE;
        m25414M();
    }

    /* JADX INFO: renamed from: K */
    public final void m25412K() {
        this.f21817d = b.INACTIVE;
        m25414M();
    }

    /* JADX INFO: renamed from: L */
    public final void m25413L() {
        Iterator<c> it = this.f21815b.iterator();
        while (it.hasNext()) {
            it.next().mo6152n(this);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m25414M() {
        int iOrdinal = this.f21817d.ordinal();
        if (iOrdinal == 0) {
            Iterator<c> it = this.f21815b.iterator();
            while (it.hasNext()) {
                it.next().mo6154s(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator<c> it2 = this.f21815b.iterator();
            while (it2.hasNext()) {
                it2.next().mo6151m(this);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m25415N() {
        Iterator<c> it = this.f21815b.iterator();
        while (it.hasNext()) {
            it.next().mo6147g(this);
        }
    }

    /* JADX INFO: renamed from: O */
    public void mo6114O() {
    }

    /* JADX INFO: renamed from: P */
    public void mo6115P() {
    }

    /* JADX INFO: renamed from: Q */
    public InterfaceC8492i4<?> mo6116Q(InterfaceC8520o0 interfaceC8520o0, InterfaceC8492i4.b<?, ?, ?> bVar) {
        return bVar.mo6140e();
    }

    /* JADX INFO: renamed from: R */
    public void mo6117R() {
        this.f21814a = true;
    }

    /* JADX INFO: renamed from: S */
    public void mo6118S() {
        this.f21814a = false;
    }

    /* JADX INFO: renamed from: T */
    public AbstractC8548t3 mo6119T(InterfaceC8516n1 interfaceC8516n1) {
        AbstractC8548t3 abstractC8548t3 = this.f21822i;
        if (abstractC8548t3 != null) {
            return abstractC8548t3.mo35112i().mo35116d(interfaceC8516n1).mo35113a();
        }
        throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
    }

    /* JADX INFO: renamed from: U */
    public AbstractC8548t3 mo6120U(AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        return abstractC8548t3;
    }

    /* JADX INFO: renamed from: V */
    public void mo6121V() {
    }

    /* JADX INFO: renamed from: W */
    public final void m25416W(c cVar) {
        this.f21815b.remove(cVar);
    }

    /* JADX INFO: renamed from: X */
    public void m25417X(AbstractC5537n abstractC5537n) {
        C12778g.m48581a(abstractC5537n == null || m25407F(abstractC5537n.m25273g()));
        this.f21828o = abstractC5537n;
    }

    /* JADX INFO: renamed from: Y */
    public void m25418Y(Set<AbstractC6377b> set) {
        this.f21820g = set != null ? new HashSet(set) : null;
    }

    /* JADX INFO: renamed from: Z */
    public void mo25319Z(Matrix matrix) {
        this.f21825l = new Matrix(matrix);
    }

    /* JADX INFO: renamed from: a */
    public final void m25419a(c cVar) {
        this.f21815b.add(cVar);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m25420a0(int i10) {
        int iM34899J = ((InterfaceC8490i2) m25435l()).m34899J(-1);
        if (iM34899J != -1 && iM34899J == i10) {
            return false;
        }
        InterfaceC8492i4.b<?, ?, ?> bVarMo6110D = mo6110D(this.f21819f);
        C12394e.m47853a(bVarMo6110D, i10);
        this.f21819f = bVarMo6110D.mo6140e();
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        if (interfaceC8525p0M25432i == null) {
            this.f21821h = this.f21819f;
            return true;
        }
        this.f21821h = m25410I(interfaceC8525p0M25432i.mo6150k(), this.f21818e, this.f21823j);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m25421b(C8523o3.b bVar, AbstractC8548t3 abstractC8548t3) {
        if (!AbstractC8548t3.f32666a.equals(abstractC8548t3.mo35106c())) {
            bVar.m35050v(abstractC8548t3.mo35106c());
            return;
        }
        synchronized (this.f21816c) {
            try {
                List listM34949c = ((InterfaceC8525p0) C12778g.m48587g(this.f21826m)).mo6150k().mo34763l().m34949c(AeFpsRangeQuirk.class);
                boolean z10 = true;
                if (listM34949c.size() > 1) {
                    z10 = false;
                }
                C12778g.m48582b(z10, "There should not have more than one AeFpsRangeQuirk.");
                if (!listM34949c.isEmpty()) {
                    bVar.m35050v(((AeFpsRangeQuirk) listM34949c.get(0)).mo1283a());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void mo22795b0(Rect rect) {
        this.f21824k = rect;
    }

    /* JADX INFO: renamed from: c */
    public final void m25422c(C8567x2 c8567x2) {
        C5555r1.m25289a("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.f21820g + ", this = " + this);
        Set<AbstractC6377b> set = this.f21820g;
        if (set == null) {
            return;
        }
        C5526k0 c5526k0M29096f = DynamicRangeFeature.f27365j;
        Range<Integer> range = AbstractC8548t3.f32666a;
        VideoStabilizationFeature.b bVarM29103f = VideoStabilizationFeature.f27383j;
        for (AbstractC6377b abstractC6377b : set) {
            if (abstractC6377b instanceof DynamicRangeFeature) {
                c5526k0M29096f = ((DynamicRangeFeature) abstractC6377b).getDynamicRange();
            } else if (abstractC6377b instanceof FpsRangeFeature) {
                FpsRangeFeature c6939c = (FpsRangeFeature) abstractC6377b;
                range = new Range<>(Integer.valueOf(c6939c.getMinFps()), Integer.valueOf(c6939c.getMaxFps()));
            } else if (abstractC6377b instanceof VideoStabilizationFeature) {
                bVarM29103f = ((VideoStabilizationFeature) abstractC6377b).getMode();
            }
        }
        if ((this instanceof C5488a2) || C10858f.m42796e0(this)) {
            c8567x2.mo35187G(InterfaceC8484h2.f32427l, c5526k0M29096f);
        }
        c8567x2.mo35187G(InterfaceC8492i4.f32460C, range);
        int i10 = a.f21832a[bVarM29103f.ordinal()];
        if (i10 == 1) {
            c8567x2.mo35187G(InterfaceC8492i4.f32465H, 1);
            c8567x2.mo35187G(InterfaceC8492i4.f32466I, 1);
        } else if (i10 == 2) {
            c8567x2.mo35187G(InterfaceC8492i4.f32465H, 0);
            c8567x2.mo35187G(InterfaceC8492i4.f32466I, 2);
        } else {
            if (i10 != 3) {
                return;
            }
            c8567x2.mo35187G(InterfaceC8492i4.f32465H, 2);
            c8567x2.mo35187G(InterfaceC8492i4.f32466I, 0);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m25423c0(InterfaceC8525p0 interfaceC8525p0) {
        mo6121V();
        synchronized (this.f21816c) {
            try {
                InterfaceC8525p0 interfaceC8525p1 = this.f21826m;
                if (interfaceC8525p0 == interfaceC8525p1) {
                    m25416W(interfaceC8525p1);
                    this.f21826m = null;
                }
                InterfaceC8525p0 interfaceC8525p2 = this.f21827n;
                if (interfaceC8525p0 == interfaceC8525p2) {
                    m25416W(interfaceC8525p2);
                    this.f21827n = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f21822i = null;
        this.f21824k = null;
        this.f21821h = this.f21819f;
        this.f21818e = null;
        this.f21823j = null;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: d */
    public final void m25424d(InterfaceC8525p0 interfaceC8525p0, InterfaceC8525p0 interfaceC8525p1, InterfaceC8492i4<?> interfaceC8492i4, InterfaceC8492i4<?> interfaceC8492i5) {
        synchronized (this.f21816c) {
            try {
                this.f21826m = interfaceC8525p0;
                this.f21827n = interfaceC8525p1;
                m25419a(interfaceC8525p0);
                if (interfaceC8525p1 != null) {
                    m25419a(interfaceC8525p1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f21818e = interfaceC8492i4;
        this.f21823j = interfaceC8492i5;
        this.f21821h = m25410I(interfaceC8525p0.mo6150k(), this.f21818e, this.f21823j);
        mo6114O();
    }

    /* JADX INFO: renamed from: d0 */
    public void m25425d0(List<C8523o3> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f21830q = list.get(0);
        if (list.size() > 1) {
            this.f21831r = list.get(1);
        }
        Iterator<C8523o3> it = list.iterator();
        while (it.hasNext()) {
            for (AbstractC8551u1 abstractC8551u1 : it.next().m35024p()) {
                if (abstractC8551u1.m35147g() == null) {
                    abstractC8551u1.m35155p(getClass());
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC8492i4<?> m25426e() {
        return this.f21819f;
    }

    /* JADX INFO: renamed from: e0 */
    public void m25427e0(AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        this.f21822i = mo6120U(abstractC8548t3, abstractC8548t4);
    }

    /* JADX INFO: renamed from: f */
    public int m25428f() {
        return ((InterfaceC8490i2) this.f21821h).m34908t(-1);
    }

    /* JADX INFO: renamed from: f0 */
    public void m25429f0(InterfaceC8516n1 interfaceC8516n1) {
        this.f21822i = mo6119T(interfaceC8516n1);
    }

    /* JADX INFO: renamed from: g */
    public AbstractC8548t3 m25430g() {
        return this.f21822i;
    }

    /* JADX INFO: renamed from: h */
    public Size m25431h() {
        AbstractC8548t3 abstractC8548t3 = this.f21822i;
        if (abstractC8548t3 != null) {
            return abstractC8548t3.mo35109f();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC8525p0 m25432i() {
        InterfaceC8525p0 interfaceC8525p0;
        synchronized (this.f21816c) {
            interfaceC8525p0 = this.f21826m;
        }
        return interfaceC8525p0;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC8505l0 m25433j() {
        synchronized (this.f21816c) {
            try {
                InterfaceC8525p0 interfaceC8525p0 = this.f21826m;
                if (interfaceC8525p0 == null) {
                    return InterfaceC8505l0.f32502a;
                }
                return interfaceC8525p0.mo6146e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public String m25434k() {
        return ((InterfaceC8525p0) C12778g.m48588h(m25432i(), "No camera attached to use case: " + this)).mo6150k().mo6202e();
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC8492i4<?> m25435l() {
        return this.f21821h;
    }

    /* JADX INFO: renamed from: m */
    public abstract InterfaceC8492i4<?> mo6125m(boolean z10, InterfaceC8498j4 interfaceC8498j4);

    /* JADX INFO: renamed from: n */
    public AbstractC5537n m25436n() {
        return this.f21828o;
    }

    /* JADX INFO: renamed from: o */
    public Set<AbstractC6377b> m25437o() {
        return this.f21820g;
    }

    /* JADX INFO: renamed from: p */
    public int m25438p() {
        return this.f21821h.mo25495p();
    }

    /* JADX INFO: renamed from: q */
    public int m25439q() {
        return ((InterfaceC8490i2) this.f21821h).m34903g0(-1);
    }

    /* JADX INFO: renamed from: r */
    public String m25440r() {
        String strM42882u = this.f21821h.m42882u("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strM42882u);
        return strM42882u;
    }

    /* JADX INFO: renamed from: s */
    public String m25441s() {
        return this.f21829p;
    }

    /* JADX INFO: renamed from: t */
    public int m25442t(InterfaceC8525p0 interfaceC8525p0) {
        return m25443u(interfaceC8525p0, false);
    }

    /* JADX INFO: renamed from: u */
    public int m25443u(InterfaceC8525p0 interfaceC8525p0, boolean z10) {
        int iMo6203w = interfaceC8525p0.mo6150k().mo6203w(m25405C());
        return (interfaceC8525p0.mo6153q() || !z10) ? iMo6203w : C9819a0.m39260w(-iMo6203w);
    }

    /* JADX INFO: renamed from: v */
    public InterfaceC8525p0 m25444v() {
        InterfaceC8525p0 interfaceC8525p0;
        synchronized (this.f21816c) {
            interfaceC8525p0 = this.f21827n;
        }
        return interfaceC8525p0;
    }

    /* JADX INFO: renamed from: w */
    public String m25445w() {
        if (m25444v() == null) {
            return null;
        }
        return m25444v().mo6150k().mo6202e();
    }

    /* JADX INFO: renamed from: x */
    public C8523o3 m25446x() {
        return this.f21831r;
    }

    /* JADX INFO: renamed from: y */
    public Matrix m25447y() {
        return this.f21825l;
    }

    /* JADX INFO: renamed from: z */
    public C8523o3 m25448z() {
        return this.f21830q;
    }
}
