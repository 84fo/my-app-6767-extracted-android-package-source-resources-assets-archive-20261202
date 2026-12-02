package androidx.datastore.preferences.protobuf;

import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0640q extends AbstractC0637p<AbstractC0658x.d> {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2657a;

        static {
            int[] iArr = new int[C0648s1.b.values().length];
            f2657a = iArr;
            try {
                iArr[C0648s1.b.f2689c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2657a[C0648s1.b.f2690d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2657a[C0648s1.b.f2691e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2657a[C0648s1.b.f2692f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2657a[C0648s1.b.f2693g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2657a[C0648s1.b.f2694h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2657a[C0648s1.b.f2695i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2657a[C0648s1.b.f2696j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2657a[C0648s1.b.f2701o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2657a[C0648s1.b.f2703q.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2657a[C0648s1.b.f2704r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2657a[C0648s1.b.f2705s.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2657a[C0648s1.b.f2706t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f2657a[C0648s1.b.f2702p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f2657a[C0648s1.b.f2700n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f2657a[C0648s1.b.f2697k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f2657a[C0648s1.b.f2698l.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f2657a[C0648s1.b.f2699m.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: a */
    public int mo3173a(Map.Entry<?, ?> entry) {
        return ((AbstractC0658x.d) entry.getKey()).getNumber();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: b */
    public Object mo3174b(C0634o c0634o, InterfaceC0644r0 interfaceC0644r0, int i10) {
        return c0634o.m3151a(interfaceC0644r0, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: c */
    public C0649t<AbstractC0658x.d> mo3175c(Object obj) {
        return ((AbstractC0658x.c) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: d */
    public C0649t<AbstractC0658x.d> mo3176d(Object obj) {
        return ((AbstractC0658x.c) obj).m3453U();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: e */
    public boolean mo3177e(InterfaceC0644r0 interfaceC0644r0) {
        return interfaceC0644r0 instanceof AbstractC0658x.c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: f */
    public void mo3178f(Object obj) {
        mo3175c(obj).m3325u();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: g */
    public <UT, UB> UB mo3179g(Object obj, InterfaceC0609f1 interfaceC0609f1, Object obj2, C0634o c0634o, C0649t<AbstractC0658x.d> c0649t, UB ub, AbstractC0633n1<UT, UB> abstractC0633n1) {
        Object objM3317i;
        ArrayList arrayList;
        AbstractC0658x.e eVar = (AbstractC0658x.e) obj2;
        int iM3458c = eVar.m3458c();
        if (eVar.f2830b.mo3330f() && eVar.f2830b.mo3333l()) {
            switch (a.f2657a[eVar.m3456a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2641G(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2637C(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2659i(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2657g(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2673w(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2667q(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2674x(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2663m(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2670t(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2653c(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2672v(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2668r(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2654d(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    interfaceC0609f1.mo2660j(arrayList);
                    eVar.f2830b.m3455b();
                    ub = (UB) C0618i1.m2864z(obj, iM3458c, arrayList, null, ub, abstractC0633n1);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f2830b.mo3331g());
            }
            c0649t.m3328y(eVar.f2830b, arrayList);
            return ub;
        }
        Object objM3481g = null;
        if (eVar.m3456a() == C0648s1.b.f2702p) {
            interfaceC0609f1.mo2666p();
            eVar.f2830b.m3455b();
            throw null;
        }
        int[] iArr = a.f2657a;
        switch (iArr[eVar.m3456a().ordinal()]) {
            case 1:
                objM3481g = Double.valueOf(interfaceC0609f1.readDouble());
                break;
            case 2:
                objM3481g = Float.valueOf(interfaceC0609f1.readFloat());
                break;
            case 3:
                objM3481g = Long.valueOf(interfaceC0609f1.mo2642H());
                break;
            case 4:
                objM3481g = Long.valueOf(interfaceC0609f1.mo2669s());
                break;
            case 5:
                objM3481g = Integer.valueOf(interfaceC0609f1.mo2666p());
                break;
            case 6:
                objM3481g = Long.valueOf(interfaceC0609f1.mo2652b());
                break;
            case 7:
                objM3481g = Integer.valueOf(interfaceC0609f1.mo2671u());
                break;
            case 8:
                objM3481g = Boolean.valueOf(interfaceC0609f1.mo2655e());
                break;
            case 9:
                objM3481g = Integer.valueOf(interfaceC0609f1.mo2658h());
                break;
            case 10:
                objM3481g = Integer.valueOf(interfaceC0609f1.mo2639E());
                break;
            case 11:
                objM3481g = Long.valueOf(interfaceC0609f1.mo2656f());
                break;
            case 12:
                objM3481g = Integer.valueOf(interfaceC0609f1.mo2662l());
                break;
            case 13:
                objM3481g = Long.valueOf(interfaceC0609f1.mo2675y());
                break;
            case 14:
                throw new IllegalStateException("Shouldn't reach here.");
            case 15:
                objM3481g = interfaceC0609f1.mo2665o();
                break;
            case 16:
                objM3481g = interfaceC0609f1.mo2676z();
                break;
            case 17:
                if (!eVar.m3459d()) {
                    Object objM3317i2 = c0649t.m3317i(eVar.f2830b);
                    if (objM3317i2 instanceof AbstractC0658x) {
                        InterfaceC0612g1 interfaceC0612g1M2606d = C0600c1.m2603a().m2606d(objM3317i2);
                        if (!((AbstractC0658x) objM3317i2).m3424I()) {
                            Object objMo2711e = interfaceC0612g1M2606d.mo2711e();
                            interfaceC0612g1M2606d.mo2707a(objMo2711e, objM3317i2);
                            c0649t.m3328y(eVar.f2830b, objMo2711e);
                            objM3317i2 = objMo2711e;
                        }
                        interfaceC0609f1.mo2649O(objM3317i2, interfaceC0612g1M2606d, c0634o);
                        return ub;
                    }
                }
                objM3481g = interfaceC0609f1.mo2647M(eVar.m3457b().getClass(), c0634o);
                break;
            case MlKitException.UNSUPPORTED /* 18 */:
                if (!eVar.m3459d()) {
                    Object objM3317i3 = c0649t.m3317i(eVar.f2830b);
                    if (objM3317i3 instanceof AbstractC0658x) {
                        InterfaceC0612g1 interfaceC0612g1M2606d2 = C0600c1.m2603a().m2606d(objM3317i3);
                        if (!((AbstractC0658x) objM3317i3).m3424I()) {
                            Object objMo2711e2 = interfaceC0612g1M2606d2.mo2711e();
                            interfaceC0612g1M2606d2.mo2707a(objMo2711e2, objM3317i3);
                            c0649t.m3328y(eVar.f2830b, objMo2711e2);
                            objM3317i3 = objMo2711e2;
                        }
                        interfaceC0609f1.mo2644J(objM3317i3, interfaceC0612g1M2606d2, c0634o);
                        return ub;
                    }
                }
                objM3481g = interfaceC0609f1.mo2646L(eVar.m3457b().getClass(), c0634o);
                break;
        }
        if (eVar.m3459d()) {
            c0649t.m3314a(eVar.f2830b, objM3481g);
            return ub;
        }
        int i10 = iArr[eVar.m3456a().ordinal()];
        if ((i10 == 17 || i10 == 18) && (objM3317i = c0649t.m3317i(eVar.f2830b)) != null) {
            objM3481g = C0662z.m3481g(objM3317i, objM3481g);
        }
        c0649t.m3328y(eVar.f2830b, objM3481g);
        return ub;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: h */
    public void mo3180h(InterfaceC0609f1 interfaceC0609f1, Object obj, C0634o c0634o, C0649t<AbstractC0658x.d> c0649t) {
        AbstractC0658x.e eVar = (AbstractC0658x.e) obj;
        c0649t.m3328y(eVar.f2830b, interfaceC0609f1.mo2646L(eVar.m3457b().getClass(), c0634o));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: i */
    public void mo3181i(AbstractC0610g abstractC0610g, Object obj, C0634o c0634o, C0649t<AbstractC0658x.d> c0649t) {
        AbstractC0658x.e eVar = (AbstractC0658x.e) obj;
        InterfaceC0644r0.a aVarMo3266e = eVar.m3457b().mo3266e();
        AbstractC0613h abstractC0613hMo2692m = abstractC0610g.mo2692m();
        aVarMo3266e.mo3269E(abstractC0613hMo2692m, c0634o);
        c0649t.m3328y(eVar.f2830b, aVarMo3266e.mo3270d());
        abstractC0613hMo2692m.mo2730a(0);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0637p
    /* JADX INFO: renamed from: j */
    public void mo3182j(InterfaceC0651t1 interfaceC0651t1, Map.Entry<?, ?> entry) {
        AbstractC0658x.d dVar = (AbstractC0658x.d) entry.getKey();
        if (!dVar.mo3330f()) {
            switch (a.f2657a[dVar.mo3331g().ordinal()]) {
                case 1:
                    interfaceC0651t1.mo3072p(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    interfaceC0651t1.mo3018B(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    interfaceC0651t1.mo3082u(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    interfaceC0651t1.mo3052f(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    interfaceC0651t1.mo3056h(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    interfaceC0651t1.mo3078s(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    interfaceC0651t1.mo3046c(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    interfaceC0651t1.mo3084v(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    interfaceC0651t1.mo3070o(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    interfaceC0651t1.mo3086w(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    interfaceC0651t1.mo3058i(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    interfaceC0651t1.mo3024H(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    interfaceC0651t1.mo3066m(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    interfaceC0651t1.mo3056h(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    interfaceC0651t1.mo3027K(dVar.getNumber(), (AbstractC0610g) entry.getValue());
                    break;
                case 16:
                    interfaceC0651t1.mo3050e(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    interfaceC0651t1.mo3030N(dVar.getNumber(), entry.getValue(), C0600c1.m2603a().m2605c(entry.getValue().getClass()));
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    interfaceC0651t1.mo3028L(dVar.getNumber(), entry.getValue(), C0600c1.m2603a().m2605c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f2657a[dVar.mo3331g().ordinal()]) {
            case 1:
                C0618i1.m2823O(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 2:
                C0618i1.m2827S(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 3:
                C0618i1.m2830V(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 4:
                C0618i1.m2842d0(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 5:
                C0618i1.m2829U(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 6:
                C0618i1.m2826R(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 7:
                C0618i1.m2825Q(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 8:
                C0618i1.m2821M(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 9:
                C0618i1.m2840c0(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 10:
                C0618i1.m2832X(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 11:
                C0618i1.m2833Y(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 12:
                C0618i1.m2834Z(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 13:
                C0618i1.m2836a0(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 14:
                C0618i1.m2829U(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, dVar.mo3333l());
                break;
            case 15:
                C0618i1.m2822N(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1);
                break;
            case 16:
                C0618i1.m2838b0(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    C0618i1.m2828T(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, C0600c1.m2603a().m2605c(list.get(0).getClass()));
                    break;
                }
                break;
            case MlKitException.UNSUPPORTED /* 18 */:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    C0618i1.m2831W(dVar.getNumber(), (List) entry.getValue(), interfaceC0651t1, C0600c1.m2603a().m2605c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
