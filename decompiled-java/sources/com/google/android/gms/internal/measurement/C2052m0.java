package com.google.android.gms.internal.measurement;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2052m0 extends AbstractC2249x {
    public C2052m0() {
        this.f8990a.add(EnumC2070n0.ASSIGN);
        this.f8990a.add(EnumC2070n0.CONST);
        this.f8990a.add(EnumC2070n0.CREATE_ARRAY);
        this.f8990a.add(EnumC2070n0.CREATE_OBJECT);
        this.f8990a.add(EnumC2070n0.EXPRESSION_LIST);
        this.f8990a.add(EnumC2070n0.GET);
        this.f8990a.add(EnumC2070n0.GET_INDEX);
        this.f8990a.add(EnumC2070n0.GET_PROPERTY);
        this.f8990a.add(EnumC2070n0.NULL);
        this.f8990a.add(EnumC2070n0.SET_PROPERTY);
        this.f8990a.add(EnumC2070n0.TYPEOF);
        this.f8990a.add(EnumC2070n0.UNDEFINED);
        this.f8990a.add(EnumC2070n0.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2249x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list) {
        String str2;
        EnumC2070n0 enumC2070n0 = EnumC2070n0.ADD;
        int iOrdinal = C2291z5.m11501e(str).ordinal();
        int i10 = 0;
        if (iOrdinal == 3) {
            C2291z5.m11497a(EnumC2070n0.ASSIGN.name(), 2, list);
            InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            if (!(interfaceC2123qM11440a instanceof C2195u)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", interfaceC2123qM11440a.getClass().getCanonicalName()));
            }
            if (!c2272y4.m11443d(interfaceC2123qM11440a.zzc())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", interfaceC2123qM11440a.zzc()));
            }
            InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
            c2272y4.m11444e(interfaceC2123qM11440a.zzc(), interfaceC2123qM11440a2);
            return interfaceC2123qM11440a2;
        }
        if (iOrdinal == 14) {
            C2291z5.m11498b(EnumC2070n0.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            while (i10 < list.size() - 1) {
                InterfaceC2123q interfaceC2123qM11440a3 = c2272y4.m11440a((InterfaceC2123q) list.get(i10));
                if (!(interfaceC2123qM11440a3 instanceof C2195u)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", interfaceC2123qM11440a3.getClass().getCanonicalName()));
                }
                c2272y4.m11446g(interfaceC2123qM11440a3.zzc(), c2272y4.m11440a((InterfaceC2123q) list.get(i10 + 1)));
                i10 += 2;
            }
            return InterfaceC2123q.f8819Co;
        }
        if (iOrdinal == 24) {
            C2291z5.m11498b(EnumC2070n0.EXPRESSION_LIST.name(), 1, list);
            InterfaceC2123q interfaceC2123qM11440a4 = InterfaceC2123q.f8819Co;
            while (i10 < list.size()) {
                interfaceC2123qM11440a4 = c2272y4.m11440a((InterfaceC2123q) list.get(i10));
                if (interfaceC2123qM11440a4 instanceof C1957h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i10++;
            }
            return interfaceC2123qM11440a4;
        }
        if (iOrdinal == 33) {
            C2291z5.m11497a(EnumC2070n0.GET.name(), 1, list);
            InterfaceC2123q interfaceC2123qM11440a5 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            if (interfaceC2123qM11440a5 instanceof C2195u) {
                return c2272y4.m11447h(interfaceC2123qM11440a5.zzc());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", interfaceC2123qM11440a5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            C2291z5.m11497a(EnumC2070n0.NULL.name(), 0, list);
            return InterfaceC2123q.f8820Do;
        }
        if (iOrdinal == 58) {
            C2291z5.m11497a(EnumC2070n0.SET_PROPERTY.name(), 3, list);
            InterfaceC2123q interfaceC2123qM11440a6 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            InterfaceC2123q interfaceC2123qM11440a7 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
            InterfaceC2123q interfaceC2123qM11440a8 = c2272y4.m11440a((InterfaceC2123q) list.get(2));
            if (interfaceC2123qM11440a6 == InterfaceC2123q.f8819Co || interfaceC2123qM11440a6 == InterfaceC2123q.f8820Do) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", interfaceC2123qM11440a7.zzc(), interfaceC2123qM11440a6.zzc()));
            }
            if ((interfaceC2123qM11440a6 instanceof C1919f) && (interfaceC2123qM11440a7 instanceof C1994j)) {
                ((C1919f) interfaceC2123qM11440a6).m10517n(interfaceC2123qM11440a7.zzd().intValue(), interfaceC2123qM11440a8);
                return interfaceC2123qM11440a8;
            }
            if (!(interfaceC2123qM11440a6 instanceof InterfaceC2051m)) {
                return interfaceC2123qM11440a8;
            }
            ((InterfaceC2051m) interfaceC2123qM11440a6).mo10510d(interfaceC2123qM11440a7.zzc(), interfaceC2123qM11440a8);
            return interfaceC2123qM11440a8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new C1919f();
            }
            C1919f c1919f = new C1919f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC2123q interfaceC2123qM11440a9 = c2272y4.m11440a((InterfaceC2123q) it.next());
                if (interfaceC2123qM11440a9 instanceof C1957h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                c1919f.m10517n(i10, interfaceC2123qM11440a9);
                i10++;
            }
            return c1919f;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new C2069n();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            C2069n c2069n = new C2069n();
            while (i10 < list.size() - 1) {
                InterfaceC2123q interfaceC2123qM11440a10 = c2272y4.m11440a((InterfaceC2123q) list.get(i10));
                InterfaceC2123q interfaceC2123qM11440a11 = c2272y4.m11440a((InterfaceC2123q) list.get(i10 + 1));
                if ((interfaceC2123qM11440a10 instanceof C1957h) || (interfaceC2123qM11440a11 instanceof C1957h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                c2069n.mo10510d(interfaceC2123qM11440a10.zzc(), interfaceC2123qM11440a11);
                i10 += 2;
            }
            return c2069n;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            C2291z5.m11497a(EnumC2070n0.GET_PROPERTY.name(), 2, list);
            InterfaceC2123q interfaceC2123qM11440a12 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
            InterfaceC2123q interfaceC2123qM11440a13 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
            if ((interfaceC2123qM11440a12 instanceof C1919f) && C2291z5.m11500d(interfaceC2123qM11440a13)) {
                return ((C1919f) interfaceC2123qM11440a12).m10516m(interfaceC2123qM11440a13.zzd().intValue());
            }
            if (interfaceC2123qM11440a12 instanceof InterfaceC2051m) {
                return ((InterfaceC2051m) interfaceC2123qM11440a12).mo10509c(interfaceC2123qM11440a13.zzc());
            }
            if (interfaceC2123qM11440a12 instanceof C2195u) {
                if ("length".equals(interfaceC2123qM11440a13.zzc())) {
                    return new C1994j(Double.valueOf(interfaceC2123qM11440a12.zzc().length()));
                }
                if (C2291z5.m11500d(interfaceC2123qM11440a13) && interfaceC2123qM11440a13.zzd().doubleValue() < interfaceC2123qM11440a12.zzc().length()) {
                    return new C2195u(String.valueOf(interfaceC2123qM11440a12.zzc().charAt(interfaceC2123qM11440a13.zzd().intValue())));
                }
            }
            return InterfaceC2123q.f8819Co;
        }
        switch (iOrdinal) {
            case 62:
                C2291z5.m11497a(EnumC2070n0.TYPEOF.name(), 1, list);
                InterfaceC2123q interfaceC2123qM11440a14 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                if (interfaceC2123qM11440a14 instanceof C2213v) {
                    str2 = "undefined";
                } else if (interfaceC2123qM11440a14 instanceof C1938g) {
                    str2 = InquiryField.BooleanField.TYPE;
                } else if (interfaceC2123qM11440a14 instanceof C1994j) {
                    str2 = InquiryField.FloatField.TYPE2;
                } else if (interfaceC2123qM11440a14 instanceof C2195u) {
                    str2 = InquiryField.StringField.TYPE;
                } else if (interfaceC2123qM11440a14 instanceof C2105p) {
                    str2 = "function";
                } else {
                    if ((interfaceC2123qM11440a14 instanceof C2141r) || (interfaceC2123qM11440a14 instanceof C1957h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC2123qM11440a14));
                    }
                    str2 = "object";
                }
                return new C2195u(str2);
            case 63:
                C2291z5.m11497a(EnumC2070n0.UNDEFINED.name(), 0, list);
                return InterfaceC2123q.f8819Co;
            case Barcode.FORMAT_EAN_8 /* 64 */:
                C2291z5.m11498b(EnumC2070n0.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC2123q interfaceC2123qM11440a15 = c2272y4.m11440a((InterfaceC2123q) it2.next());
                    if (!(interfaceC2123qM11440a15 instanceof C2195u)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", interfaceC2123qM11440a15.getClass().getCanonicalName()));
                    }
                    c2272y4.m11445f(interfaceC2123qM11440a15.zzc(), InterfaceC2123q.f8819Co);
                }
                return InterfaceC2123q.f8819Co;
            default:
                return super.m11423b(str);
        }
    }
}
