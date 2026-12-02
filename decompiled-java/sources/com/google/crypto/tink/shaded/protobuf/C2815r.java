package com.google.crypto.tink.shaded.protobuf;

import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C2815r extends AbstractC2812q<AbstractC2832y.d> {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11060a;

        static {
            int[] iArr = new int[C2820s1.b.values().length];
            f11060a = iArr;
            try {
                iArr[C2820s1.b.f11068c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11060a[C2820s1.b.f11069d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11060a[C2820s1.b.f11070e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11060a[C2820s1.b.f11071f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11060a[C2820s1.b.f11072g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11060a[C2820s1.b.f11073h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11060a[C2820s1.b.f11074i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11060a[C2820s1.b.f11075j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11060a[C2820s1.b.f11080o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11060a[C2820s1.b.f11082q.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11060a[C2820s1.b.f11083r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11060a[C2820s1.b.f11084s.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11060a[C2820s1.b.f11085t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11060a[C2820s1.b.f11081p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11060a[C2820s1.b.f11079n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11060a[C2820s1.b.f11076k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11060a[C2820s1.b.f11077l.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11060a[C2820s1.b.f11078m.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: a */
    public int mo14413a(Map.Entry<?, ?> entry) {
        return ((AbstractC2832y.d) entry.getKey()).getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: b */
    public Object mo14414b(C2809p c2809p, InterfaceC2819s0 interfaceC2819s0, int i10) {
        return c2809p.m14393a(interfaceC2819s0, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: c */
    public C2824u<AbstractC2832y.d> mo14415c(Object obj) {
        return ((AbstractC2832y.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: d */
    public C2824u<AbstractC2832y.d> mo14416d(Object obj) {
        return ((AbstractC2832y.c) obj).m14709Z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: e */
    public boolean mo14417e(InterfaceC2819s0 interfaceC2819s0) {
        return interfaceC2819s0 instanceof AbstractC2832y.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: f */
    public void mo14418f(Object obj) {
        mo14415c(obj).m14560t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: g */
    public <UT, UB> UB mo14419g(Object obj, InterfaceC2781f1 interfaceC2781f1, Object obj2, C2809p c2809p, C2824u<AbstractC2832y.d> c2824u, UB ub, AbstractC2805n1<UT, UB> abstractC2805n1) {
        Object objValueOf;
        Object objM14552i;
        ArrayList arrayList;
        AbstractC2832y.e eVar = (AbstractC2832y.e) obj2;
        int iM14714c = eVar.m14714c();
        if (eVar.f11213b.mo14565f() && eVar.f11213b.mo14569l()) {
            switch (a.f11060a[eVar.m14712a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13857G(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13853C(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13875i(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13873g(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13889w(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13883q(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13890x(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13879m(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13886t(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13869c(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13888v(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13884r(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13870d(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    interfaceC2781f1.mo13876j(arrayList);
                    ub = (UB) C2790i1.m14062z(obj, iM14714c, arrayList, eVar.f11213b.m14711b(), ub, abstractC2805n1);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f11213b.mo14566g());
            }
            c2824u.m14563x(eVar.f11213b, arrayList);
            return ub;
        }
        if (eVar.m14712a() != C2820s1.b.f11081p) {
            switch (a.f11060a[eVar.m14712a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(interfaceC2781f1.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(interfaceC2781f1.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(interfaceC2781f1.mo13858H());
                    break;
                case 4:
                    objValueOf = Long.valueOf(interfaceC2781f1.mo13885s());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(interfaceC2781f1.mo13882p());
                    break;
                case 6:
                    objValueOf = Long.valueOf(interfaceC2781f1.mo13868b());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(interfaceC2781f1.mo13887u());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(interfaceC2781f1.mo13871e());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(interfaceC2781f1.mo13874h());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(interfaceC2781f1.mo13855E());
                    break;
                case 11:
                    objValueOf = Long.valueOf(interfaceC2781f1.mo13872f());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(interfaceC2781f1.mo13878l());
                    break;
                case 13:
                    objValueOf = Long.valueOf(interfaceC2781f1.mo13891y());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = interfaceC2781f1.mo13881o();
                    break;
                case 16:
                    objValueOf = interfaceC2781f1.mo13892z();
                    break;
                case 17:
                    if (!eVar.m14715d()) {
                        Object objM14552i2 = c2824u.m14552i(eVar.f11213b);
                        if (objM14552i2 instanceof AbstractC2832y) {
                            InterfaceC2784g1 interfaceC2784g1M13772d = C2772c1.m13769a().m13772d(objM14552i2);
                            if (!((AbstractC2832y) objM14552i2).m14681H()) {
                                Object objMo13901e = interfaceC2784g1M13772d.mo13901e();
                                interfaceC2784g1M13772d.mo13897a(objMo13901e, objM14552i2);
                                c2824u.m14563x(eVar.f11213b, objMo13901e);
                                objM14552i2 = objMo13901e;
                            }
                            interfaceC2781f1.mo13860J(objM14552i2, interfaceC2784g1M13772d, c2809p);
                            return ub;
                        }
                    }
                    objValueOf = interfaceC2781f1.mo13861K(eVar.m14713b().getClass(), c2809p);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    if (!eVar.m14715d()) {
                        Object objM14552i3 = c2824u.m14552i(eVar.f11213b);
                        if (objM14552i3 instanceof AbstractC2832y) {
                            InterfaceC2784g1 interfaceC2784g1M13772d2 = C2772c1.m13769a().m13772d(objM14552i3);
                            if (!((AbstractC2832y) objM14552i3).m14681H()) {
                                Object objMo13901e2 = interfaceC2784g1M13772d2.mo13901e();
                                interfaceC2784g1M13772d2.mo13897a(objMo13901e2, objM14552i3);
                                c2824u.m14563x(eVar.f11213b, objMo13901e2);
                                objM14552i3 = objMo13901e2;
                            }
                            interfaceC2781f1.mo13863M(objM14552i3, interfaceC2784g1M13772d2, c2809p);
                            return ub;
                        }
                    }
                    objValueOf = interfaceC2781f1.mo13865O(eVar.m14713b().getClass(), c2809p);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iMo13882p = interfaceC2781f1.mo13882p();
            if (eVar.f11213b.m14711b().mo8399a(iMo13882p) == null) {
                return (UB) C2790i1.m14016J(obj, iM14714c, iMo13882p, ub, abstractC2805n1);
            }
            objValueOf = Integer.valueOf(iMo13882p);
        }
        if (eVar.m14715d()) {
            c2824u.m14549a(eVar.f11213b, objValueOf);
            return ub;
        }
        int i10 = a.f11060a[eVar.m14712a().ordinal()];
        if ((i10 == 17 || i10 == 18) && (objM14552i = c2824u.m14552i(eVar.f11213b)) != null) {
            objValueOf = C2765a0.m13742g(objM14552i, objValueOf);
        }
        c2824u.m14563x(eVar.f11213b, objValueOf);
        return ub;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: h */
    public void mo14420h(InterfaceC2781f1 interfaceC2781f1, Object obj, C2809p c2809p, C2824u<AbstractC2832y.d> c2824u) {
        AbstractC2832y.e eVar = (AbstractC2832y.e) obj;
        c2824u.m14563x(eVar.f11213b, interfaceC2781f1.mo13865O(eVar.m14713b().getClass(), c2809p));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: i */
    public void mo14421i(AbstractC2785h abstractC2785h, Object obj, C2809p c2809p, C2824u<AbstractC2832y.d> c2824u) {
        AbstractC2832y.e eVar = (AbstractC2832y.e) obj;
        InterfaceC2819s0.a aVarMo8354e = eVar.m14713b().mo8354e();
        AbstractC2788i abstractC2788iMo13922m = abstractC2785h.mo13922m();
        aVarMo8354e.mo8362K(abstractC2788iMo13922m, c2809p);
        c2824u.m14563x(eVar.f11213b, aVarMo8354e.mo8364d());
        abstractC2788iMo13922m.mo13952a(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2812q
    /* JADX INFO: renamed from: j */
    public void mo14422j(InterfaceC2823t1 interfaceC2823t1, Map.Entry<?, ?> entry) {
        AbstractC2832y.d dVar = (AbstractC2832y.d) entry.getKey();
        if (!dVar.mo14565f()) {
            switch (a.f11060a[dVar.mo14566g().ordinal()]) {
                case 1:
                    interfaceC2823t1.mo14293p(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    interfaceC2823t1.mo14239B(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    interfaceC2823t1.mo14303u(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    interfaceC2823t1.mo14273f(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    interfaceC2823t1.mo14277h(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    interfaceC2823t1.mo14299s(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    interfaceC2823t1.mo14267c(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    interfaceC2823t1.mo14304v(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    interfaceC2823t1.mo14291o(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    interfaceC2823t1.mo14305w(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    interfaceC2823t1.mo14279i(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    interfaceC2823t1.mo14245H(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    interfaceC2823t1.mo14287m(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    interfaceC2823t1.mo14277h(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    interfaceC2823t1.mo14250M(dVar.getNumber(), (AbstractC2785h) entry.getValue());
                    break;
                case 16:
                    interfaceC2823t1.mo14271e(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    interfaceC2823t1.mo14248K(dVar.getNumber(), entry.getValue(), C2772c1.m13769a().m13771c(entry.getValue().getClass()));
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    interfaceC2823t1.mo14251N(dVar.getNumber(), entry.getValue(), C2772c1.m13769a().m13771c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f11060a[dVar.mo14566g().ordinal()]) {
            case 1:
                C2790i1.m14021O(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 2:
                C2790i1.m14025S(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 3:
                C2790i1.m14028V(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 4:
                C2790i1.m14040d0(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 5:
                C2790i1.m14027U(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 6:
                C2790i1.m14024R(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 7:
                C2790i1.m14023Q(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 8:
                C2790i1.m14019M(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 9:
                C2790i1.m14038c0(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 10:
                C2790i1.m14030X(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 11:
                C2790i1.m14031Y(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 12:
                C2790i1.m14032Z(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 13:
                C2790i1.m14034a0(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 14:
                C2790i1.m14027U(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, dVar.mo14569l());
                break;
            case 15:
                C2790i1.m14020N(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1);
                break;
            case 16:
                C2790i1.m14036b0(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    C2790i1.m14026T(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, C2772c1.m13769a().m13771c(list.get(0).getClass()));
                    break;
                }
                break;
            case MlKitException.UNSUPPORTED /* 18 */:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    C2790i1.m14029W(dVar.getNumber(), (List) entry.getValue(), interfaceC2823t1, C2772c1.m13769a().m13771c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
