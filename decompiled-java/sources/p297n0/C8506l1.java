package p297n0;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: n0.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8506l1 {

    /* JADX INFO: renamed from: i */
    public static final InterfaceC8516n1.a<Integer> f32505i = InterfaceC8516n1.a.m35005a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* JADX INFO: renamed from: j */
    public static final InterfaceC8516n1.a<Integer> f32506j = InterfaceC8516n1.a.m35005a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: k */
    public static final InterfaceC8516n1.a<Range<Integer>> f32507k = InterfaceC8516n1.a.m35005a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* JADX INFO: renamed from: a */
    public final List<AbstractC8551u1> f32508a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8516n1 f32509b;

    /* JADX INFO: renamed from: c */
    public final int f32510c;

    /* JADX INFO: renamed from: d */
    public final boolean f32511d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC8549u> f32512e;

    /* JADX INFO: renamed from: f */
    public final boolean f32513f;

    /* JADX INFO: renamed from: g */
    public final C8578z3 f32514g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC8464e0 f32515h;

    /* JADX INFO: renamed from: n0.l1$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo34990a(InterfaceC8492i4<?> interfaceC8492i4, a aVar);
    }

    public C8506l1(List<AbstractC8551u1> list, InterfaceC8516n1 interfaceC8516n1, int i10, boolean z10, List<AbstractC8549u> list2, boolean z11, C8578z3 c8578z3, InterfaceC8464e0 interfaceC8464e0) {
        this.f32508a = list;
        this.f32509b = interfaceC8516n1;
        this.f32510c = i10;
        this.f32512e = Collections.unmodifiableList(list2);
        this.f32513f = z11;
        this.f32514g = c8578z3;
        this.f32515h = interfaceC8464e0;
        this.f32511d = z10;
    }

    /* JADX INFO: renamed from: b */
    public static C8506l1 m34953b() {
        return new a().m34975h();
    }

    /* JADX INFO: renamed from: c */
    public List<AbstractC8549u> m34954c() {
        return this.f32512e;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC8464e0 m34955d() {
        return this.f32515h;
    }

    /* JADX INFO: renamed from: e */
    public Range<Integer> m34956e() {
        Range<Integer> range = (Range) this.f32509b.mo34744h(f32507k, AbstractC8548t3.f32666a);
        Objects.requireNonNull(range);
        return range;
    }

    /* JADX INFO: renamed from: f */
    public int m34957f() {
        Object objM35278d = this.f32514g.m35278d("CAPTURE_CONFIG_ID_KEY");
        if (objM35278d == null) {
            return -1;
        }
        return ((Integer) objM35278d).intValue();
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC8516n1 m34958g() {
        return this.f32509b;
    }

    /* JADX INFO: renamed from: h */
    public int m34959h() {
        Integer num = (Integer) this.f32509b.mo34744h(InterfaceC8492i4.f32465H, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: i */
    public List<AbstractC8551u1> m34960i() {
        return Collections.unmodifiableList(this.f32508a);
    }

    /* JADX INFO: renamed from: j */
    public C8578z3 m34961j() {
        return this.f32514g;
    }

    /* JADX INFO: renamed from: k */
    public int m34962k() {
        return this.f32510c;
    }

    /* JADX INFO: renamed from: l */
    public int m34963l() {
        Integer num = (Integer) this.f32509b.mo34744h(InterfaceC8492i4.f32466I, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: m */
    public boolean m34964m() {
        return this.f32511d;
    }

    /* JADX INFO: renamed from: n */
    public boolean m34965n() {
        return this.f32513f;
    }

    /* JADX INFO: renamed from: n0.l1$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Set<AbstractC8551u1> f32516a;

        /* JADX INFO: renamed from: b */
        public InterfaceC8562w2 f32517b;

        /* JADX INFO: renamed from: c */
        public int f32518c;

        /* JADX INFO: renamed from: d */
        public boolean f32519d;

        /* JADX INFO: renamed from: e */
        public List<AbstractC8549u> f32520e;

        /* JADX INFO: renamed from: f */
        public boolean f32521f;

        /* JADX INFO: renamed from: g */
        public C8577z2 f32522g;

        /* JADX INFO: renamed from: h */
        public InterfaceC8464e0 f32523h;

        public a() {
            this.f32516a = new HashSet();
            this.f32517b = C8567x2.m35219k0();
            this.f32518c = -1;
            this.f32519d = false;
            this.f32520e = new ArrayList();
            this.f32521f = false;
            this.f32522g = C8577z2.m35271g();
        }

        /* JADX INFO: renamed from: j */
        public static a m34966j(InterfaceC8492i4<?> interfaceC8492i4) {
            b bVarM34917K = interfaceC8492i4.m34917K(null);
            if (bVarM34917K != null) {
                a aVar = new a();
                bVarM34917K.mo34990a(interfaceC8492i4, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + interfaceC8492i4.m42882u(interfaceC8492i4.toString()));
        }

        /* JADX INFO: renamed from: k */
        public static a m34967k(C8506l1 c8506l1) {
            return new a(c8506l1);
        }

        /* JADX INFO: renamed from: a */
        public void m34968a(Collection<AbstractC8549u> collection) {
            Iterator<AbstractC8549u> it = collection.iterator();
            while (it.hasNext()) {
                m34970c(it.next());
            }
        }

        /* JADX INFO: renamed from: b */
        public void m34969b(C8578z3 c8578z3) {
            this.f32522g.m35273f(c8578z3);
        }

        /* JADX INFO: renamed from: c */
        public void m34970c(AbstractC8549u abstractC8549u) {
            if (this.f32520e.contains(abstractC8549u)) {
                return;
            }
            this.f32520e.add(abstractC8549u);
        }

        /* JADX INFO: renamed from: d */
        public <T> void m34971d(InterfaceC8516n1.a<T> aVar, T t8) {
            this.f32517b.mo35187G(aVar, t8);
        }

        /* JADX INFO: renamed from: e */
        public void m34972e(InterfaceC8516n1 interfaceC8516n1) {
            for (InterfaceC8516n1.a<?> aVar : interfaceC8516n1.mo34738b()) {
                Object objMo34744h = this.f32517b.mo34744h(aVar, null);
                Object objMo34741e = interfaceC8516n1.mo34741e(aVar);
                if (objMo34744h instanceof AbstractC8557v2) {
                    ((AbstractC8557v2) objMo34744h).m35177a(((AbstractC8557v2) objMo34741e).m35179c());
                } else {
                    if (objMo34741e instanceof AbstractC8557v2) {
                        objMo34741e = ((AbstractC8557v2) objMo34741e).clone();
                    }
                    this.f32517b.mo35186D(aVar, interfaceC8516n1.mo34743g(aVar), objMo34741e);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m34973f(AbstractC8551u1 abstractC8551u1) {
            this.f32516a.add(abstractC8551u1);
        }

        /* JADX INFO: renamed from: g */
        public void m34974g(String str, Object obj) {
            this.f32522g.m35274i(str, obj);
        }

        /* JADX INFO: renamed from: h */
        public C8506l1 m34975h() {
            return new C8506l1(new ArrayList(this.f32516a), C8455c3.m34736j0(this.f32517b), this.f32518c, this.f32519d, new ArrayList(this.f32520e), this.f32521f, C8578z3.m35277c(this.f32522g), this.f32523h);
        }

        /* JADX INFO: renamed from: i */
        public void m34976i() {
            this.f32516a.clear();
        }

        /* JADX INFO: renamed from: l */
        public Range<Integer> m34977l() {
            return (Range) this.f32517b.mo34744h(C8506l1.f32507k, AbstractC8548t3.f32666a);
        }

        /* JADX INFO: renamed from: m */
        public Set<AbstractC8551u1> m34978m() {
            return this.f32516a;
        }

        /* JADX INFO: renamed from: n */
        public int m34979n() {
            return this.f32518c;
        }

        /* JADX INFO: renamed from: o */
        public boolean m34980o(AbstractC8549u abstractC8549u) {
            return this.f32520e.remove(abstractC8549u);
        }

        /* JADX INFO: renamed from: p */
        public void m34981p(InterfaceC8464e0 interfaceC8464e0) {
            this.f32523h = interfaceC8464e0;
        }

        /* JADX INFO: renamed from: q */
        public void m34982q(Range<Integer> range) {
            m34971d(C8506l1.f32507k, range);
        }

        /* JADX INFO: renamed from: r */
        public void m34983r(int i10) {
            this.f32522g.m35274i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i10));
        }

        /* JADX INFO: renamed from: s */
        public void m34984s(InterfaceC8516n1 interfaceC8516n1) {
            this.f32517b = C8567x2.m35220l0(interfaceC8516n1);
        }

        /* JADX INFO: renamed from: t */
        public void m34985t(boolean z10) {
            this.f32519d = z10;
        }

        /* JADX INFO: renamed from: u */
        public void m34986u(int i10) {
            if (i10 != 0) {
                m34971d(InterfaceC8492i4.f32465H, Integer.valueOf(i10));
            }
        }

        /* JADX INFO: renamed from: v */
        public void m34987v(int i10) {
            this.f32518c = i10;
        }

        /* JADX INFO: renamed from: w */
        public void m34988w(boolean z10) {
            this.f32521f = z10;
        }

        /* JADX INFO: renamed from: x */
        public void m34989x(int i10) {
            if (i10 != 0) {
                m34971d(InterfaceC8492i4.f32466I, Integer.valueOf(i10));
            }
        }

        public a(C8506l1 c8506l1) {
            HashSet hashSet = new HashSet();
            this.f32516a = hashSet;
            this.f32517b = C8567x2.m35219k0();
            this.f32518c = -1;
            this.f32519d = false;
            this.f32520e = new ArrayList();
            this.f32521f = false;
            this.f32522g = C8577z2.m35271g();
            hashSet.addAll(c8506l1.f32508a);
            this.f32517b = C8567x2.m35220l0(c8506l1.f32509b);
            this.f32518c = c8506l1.f32510c;
            this.f32520e.addAll(c8506l1.m34954c());
            this.f32521f = c8506l1.m34965n();
            this.f32522g = C8577z2.m35272h(c8506l1.m34961j());
            this.f32519d = c8506l1.f32511d;
        }
    }
}
