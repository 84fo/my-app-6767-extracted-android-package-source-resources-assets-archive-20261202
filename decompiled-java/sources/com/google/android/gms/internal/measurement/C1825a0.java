package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1825a0 extends AbstractC2249x {
    public C1825a0() {
        this.f8990a.add(EnumC2070n0.APPLY);
        this.f8990a.add(EnumC2070n0.BLOCK);
        this.f8990a.add(EnumC2070n0.BREAK);
        this.f8990a.add(EnumC2070n0.CASE);
        this.f8990a.add(EnumC2070n0.DEFAULT);
        this.f8990a.add(EnumC2070n0.CONTINUE);
        this.f8990a.add(EnumC2070n0.DEFINE_FUNCTION);
        this.f8990a.add(EnumC2070n0.FN);
        this.f8990a.add(EnumC2070n0.IF);
        this.f8990a.add(EnumC2070n0.QUOTE);
        this.f8990a.add(EnumC2070n0.RETURN);
        this.f8990a.add(EnumC2070n0.SWITCH);
        this.f8990a.add(EnumC2070n0.TERNARY);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2123q m9950c(C2272y4 c2272y4, List list) {
        C2291z5.m11498b(EnumC2070n0.FN.name(), 2, list);
        InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
        InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
        if (!(interfaceC2123qM11440a2 instanceof C1919f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", interfaceC2123qM11440a2.getClass().getCanonicalName()));
        }
        List listM10512h = ((C1919f) interfaceC2123qM11440a2).m10512h();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new C2105p(interfaceC2123qM11440a.zzc(), listM10512h, arrayList, c2272y4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2249x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list) {
        EnumC2070n0 enumC2070n0 = EnumC2070n0.ADD;
        int iOrdinal = C2291z5.m11501e(str).ordinal();
        if (iOrdinal == 2) {
            C2291z5.m11497a(EnumC2070n0.APPLY.name(), 3, list);
            InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            String strZzc = c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzc();
            InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(2));
            if (!(interfaceC2123qM11440a2 instanceof C1919f)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", interfaceC2123qM11440a2.getClass().getCanonicalName()));
            }
            if (strZzc.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return interfaceC2123qM11440a.mo10304e(strZzc, c2272y4, ((C1919f) interfaceC2123qM11440a2).m10512h());
        }
        if (iOrdinal == 15) {
            C2291z5.m11497a(EnumC2070n0.BREAK.name(), 0, list);
            return InterfaceC2123q.f8821Eo;
        }
        if (iOrdinal == 25) {
            return m9950c(c2272y4, list);
        }
        if (iOrdinal == 41) {
            C2291z5.m11498b(EnumC2070n0.IF.name(), 2, list);
            InterfaceC2123q interfaceC2123qM11440a3 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            InterfaceC2123q interfaceC2123qM11440a4 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
            InterfaceC2123q interfaceC2123qM11440a5 = list.size() > 2 ? c2272y4.m11440a((InterfaceC2123q) list.get(2)) : null;
            InterfaceC2123q interfaceC2123q = InterfaceC2123q.f8819Co;
            InterfaceC2123q interfaceC2123qM11441b = interfaceC2123qM11440a3.zze().booleanValue() ? c2272y4.m11441b((C1919f) interfaceC2123qM11440a4) : interfaceC2123qM11440a5 != null ? c2272y4.m11441b((C1919f) interfaceC2123qM11440a5) : interfaceC2123q;
            return true != (interfaceC2123qM11441b instanceof C1957h) ? interfaceC2123q : interfaceC2123qM11441b;
        }
        if (iOrdinal == 54) {
            return new C1919f(list);
        }
        if (iOrdinal == 57) {
            if (list.isEmpty()) {
                return InterfaceC2123q.f8823Go;
            }
            C2291z5.m11497a(EnumC2070n0.RETURN.name(), 1, list);
            return new C1957h("return", c2272y4.m11440a((InterfaceC2123q) list.get(0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                C2291z5.m11498b(EnumC2070n0.DEFINE_FUNCTION.name(), 2, list);
                C2105p c2105p = (C2105p) m9950c(c2272y4, list);
                if (c2105p.m10730i() == null) {
                    c2272y4.m11444e(BuildConfig.FLAVOR, c2105p);
                    return c2105p;
                }
                c2272y4.m11444e(c2105p.m10730i(), c2105p);
                return c2105p;
            }
            if (iOrdinal == 60) {
                C2291z5.m11497a(EnumC2070n0.SWITCH.name(), 3, list);
                InterfaceC2123q interfaceC2123qM11440a6 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                InterfaceC2123q interfaceC2123qM11440a7 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
                InterfaceC2123q interfaceC2123qM11440a8 = c2272y4.m11440a((InterfaceC2123q) list.get(2));
                if (!(interfaceC2123qM11440a7 instanceof C1919f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC2123qM11440a8 instanceof C1919f)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                C1919f c1919f = (C1919f) interfaceC2123qM11440a7;
                C1919f c1919f2 = (C1919f) interfaceC2123qM11440a8;
                boolean z10 = false;
                for (int i10 = 0; i10 < c1919f.m10514j(); i10++) {
                    if (z10 || interfaceC2123qM11440a6.equals(c2272y4.m11440a(c1919f.m10516m(i10)))) {
                        InterfaceC2123q interfaceC2123qM11440a9 = c2272y4.m11440a(c1919f2.m10516m(i10));
                        if (interfaceC2123qM11440a9 instanceof C1957h) {
                            return ((C1957h) interfaceC2123qM11440a9).m10635c().equals("break") ? InterfaceC2123q.f8819Co : interfaceC2123qM11440a9;
                        }
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (c1919f.m10514j() + 1 == c1919f2.m10514j()) {
                    InterfaceC2123q interfaceC2123qM11440a10 = c2272y4.m11440a(c1919f2.m10516m(c1919f.m10514j()));
                    if (interfaceC2123qM11440a10 instanceof C1957h) {
                        String strM10635c = ((C1957h) interfaceC2123qM11440a10).m10635c();
                        if (strM10635c.equals("return") || strM10635c.equals("continue")) {
                            return interfaceC2123qM11440a10;
                        }
                    }
                }
                return InterfaceC2123q.f8819Co;
            }
            if (iOrdinal == 61) {
                C2291z5.m11497a(EnumC2070n0.TERNARY.name(), 3, list);
                return c2272y4.m11440a((InterfaceC2123q) list.get(0)).zze().booleanValue() ? c2272y4.m11440a((InterfaceC2123q) list.get(1)) : c2272y4.m11440a((InterfaceC2123q) list.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return c2272y4.m11442c().m11441b(new C1919f(list));
                case 12:
                    C2291z5.m11497a(EnumC2070n0.BREAK.name(), 0, list);
                    return InterfaceC2123q.f8822Fo;
                case 13:
                    break;
                default:
                    return super.m11423b(str);
            }
        }
        if (list.isEmpty()) {
            return InterfaceC2123q.f8819Co;
        }
        InterfaceC2123q interfaceC2123qM11440a11 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
        return interfaceC2123qM11440a11 instanceof C1919f ? c2272y4.m11441b((C1919f) interfaceC2123qM11440a11) : InterfaceC2123q.f8819Co;
    }
}
