package com.google.android.gms.internal.measurement;

import backtraceio.library.services.BacktraceMetrics;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1995j0 extends AbstractC2249x {
    public C1995j0() {
        this.f8990a.add(EnumC2070n0.FOR_IN);
        this.f8990a.add(EnumC2070n0.FOR_IN_CONST);
        this.f8990a.add(EnumC2070n0.FOR_IN_LET);
        this.f8990a.add(EnumC2070n0.FOR_LET);
        this.f8990a.add(EnumC2070n0.FOR_OF);
        this.f8990a.add(EnumC2070n0.FOR_OF_CONST);
        this.f8990a.add(EnumC2070n0.FOR_OF_LET);
        this.f8990a.add(EnumC2070n0.WHILE);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2123q m10677c(InterfaceC1958h0 interfaceC1958h0, InterfaceC2123q interfaceC2123q, InterfaceC2123q interfaceC2123q2) {
        return m10679e(interfaceC1958h0, interfaceC2123q.zzf(), interfaceC2123q2);
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC2123q m10678d(InterfaceC1958h0 interfaceC1958h0, InterfaceC2123q interfaceC2123q, InterfaceC2123q interfaceC2123q2) {
        if (interfaceC2123q instanceof Iterable) {
            return m10679e(interfaceC1958h0, ((Iterable) interfaceC2123q).iterator(), interfaceC2123q2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC2123q m10679e(InterfaceC1958h0 interfaceC1958h0, Iterator it, InterfaceC2123q interfaceC2123q) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC2123q interfaceC2123qM11441b = interfaceC1958h0.mo10523a((InterfaceC2123q) it.next()).m11441b((C1919f) interfaceC2123q);
                if (interfaceC2123qM11441b instanceof C1957h) {
                    C1957h c1957h = (C1957h) interfaceC2123qM11441b;
                    if ("break".equals(c1957h.m10635c())) {
                        return InterfaceC2123q.f8819Co;
                    }
                    if ("return".equals(c1957h.m10635c())) {
                        return c1957h;
                    }
                }
            }
        }
        return InterfaceC2123q.f8819Co;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2249x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list) {
        EnumC2070n0 enumC2070n0 = EnumC2070n0.ADD;
        int iOrdinal = C2291z5.m11501e(str).ordinal();
        if (iOrdinal == 65) {
            C2291z5.m11497a(EnumC2070n0.WHILE.name(), 4, list);
            InterfaceC2123q interfaceC2123q = (InterfaceC2123q) list.get(0);
            InterfaceC2123q interfaceC2123q2 = (InterfaceC2123q) list.get(1);
            InterfaceC2123q interfaceC2123q3 = (InterfaceC2123q) list.get(2);
            InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(3));
            if (c2272y4.m11440a(interfaceC2123q3).zze().booleanValue()) {
                InterfaceC2123q interfaceC2123qM11441b = c2272y4.m11441b((C1919f) interfaceC2123qM11440a);
                if (interfaceC2123qM11441b instanceof C1957h) {
                    C1957h c1957h = (C1957h) interfaceC2123qM11441b;
                    if ("break".equals(c1957h.m10635c())) {
                        return InterfaceC2123q.f8819Co;
                    }
                    if ("return".equals(c1957h.m10635c())) {
                        return c1957h;
                    }
                }
            }
            while (c2272y4.m11440a(interfaceC2123q).zze().booleanValue()) {
                InterfaceC2123q interfaceC2123qM11441b2 = c2272y4.m11441b((C1919f) interfaceC2123qM11440a);
                if (interfaceC2123qM11441b2 instanceof C1957h) {
                    C1957h c1957h2 = (C1957h) interfaceC2123qM11441b2;
                    if ("break".equals(c1957h2.m10635c())) {
                        return InterfaceC2123q.f8819Co;
                    }
                    if ("return".equals(c1957h2.m10635c())) {
                        return c1957h2;
                    }
                }
                c2272y4.m11440a(interfaceC2123q2);
            }
            return InterfaceC2123q.f8819Co;
        }
        switch (iOrdinal) {
            case 26:
                C2291z5.m11497a(EnumC2070n0.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof C2195u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return m10677c(new C1977i0(c2272y4, ((InterfaceC2123q) list.get(0)).zzc()), c2272y4.m11440a((InterfaceC2123q) list.get(1)), c2272y4.m11440a((InterfaceC2123q) list.get(2)));
            case 27:
                C2291z5.m11497a(EnumC2070n0.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C2195u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return m10677c(new C1920f0(c2272y4, ((InterfaceC2123q) list.get(0)).zzc()), c2272y4.m11440a((InterfaceC2123q) list.get(1)), c2272y4.m11440a((InterfaceC2123q) list.get(2)));
            case 28:
                C2291z5.m11497a(EnumC2070n0.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof C2195u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return m10677c(new C1939g0(c2272y4, ((InterfaceC2123q) list.get(0)).zzc()), c2272y4.m11440a((InterfaceC2123q) list.get(1)), c2272y4.m11440a((InterfaceC2123q) list.get(2)));
            case 29:
                C2291z5.m11497a(EnumC2070n0.FOR_LET.name(), 4, list);
                InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                if (!(interfaceC2123qM11440a2 instanceof C1919f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C1919f c1919f = (C1919f) interfaceC2123qM11440a2;
                InterfaceC2123q interfaceC2123q4 = (InterfaceC2123q) list.get(1);
                InterfaceC2123q interfaceC2123q5 = (InterfaceC2123q) list.get(2);
                InterfaceC2123q interfaceC2123qM11440a3 = c2272y4.m11440a((InterfaceC2123q) list.get(3));
                C2272y4 c2272y4M11442c = c2272y4.m11442c();
                for (int i10 = 0; i10 < c1919f.m10514j(); i10++) {
                    String strZzc = c1919f.m10516m(i10).zzc();
                    c2272y4M11442c.m11444e(strZzc, c2272y4.m11447h(strZzc));
                }
                while (c2272y4.m11440a(interfaceC2123q4).zze().booleanValue()) {
                    InterfaceC2123q interfaceC2123qM11441b3 = c2272y4.m11441b((C1919f) interfaceC2123qM11440a3);
                    if (interfaceC2123qM11441b3 instanceof C1957h) {
                        C1957h c1957h3 = (C1957h) interfaceC2123qM11441b3;
                        if ("break".equals(c1957h3.m10635c())) {
                            return InterfaceC2123q.f8819Co;
                        }
                        if ("return".equals(c1957h3.m10635c())) {
                            return c1957h3;
                        }
                    }
                    C2272y4 c2272y4M11442c2 = c2272y4.m11442c();
                    for (int i11 = 0; i11 < c1919f.m10514j(); i11++) {
                        String strZzc2 = c1919f.m10516m(i11).zzc();
                        c2272y4M11442c2.m11444e(strZzc2, c2272y4M11442c.m11447h(strZzc2));
                    }
                    c2272y4M11442c2.m11440a(interfaceC2123q5);
                    c2272y4M11442c = c2272y4M11442c2;
                }
                return InterfaceC2123q.f8819Co;
            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                C2291z5.m11497a(EnumC2070n0.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof C2195u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return m10678d(new C1977i0(c2272y4, ((InterfaceC2123q) list.get(0)).zzc()), c2272y4.m11440a((InterfaceC2123q) list.get(1)), c2272y4.m11440a((InterfaceC2123q) list.get(2)));
            case 31:
                C2291z5.m11497a(EnumC2070n0.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C2195u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return m10678d(new C1920f0(c2272y4, ((InterfaceC2123q) list.get(0)).zzc()), c2272y4.m11440a((InterfaceC2123q) list.get(1)), c2272y4.m11440a((InterfaceC2123q) list.get(2)));
            case Barcode.FORMAT_EAN_13 /* 32 */:
                C2291z5.m11497a(EnumC2070n0.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof C2195u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return m10678d(new C1939g0(c2272y4, ((InterfaceC2123q) list.get(0)).zzc()), c2272y4.m11440a((InterfaceC2123q) list.get(1)), c2272y4.m11440a((InterfaceC2123q) list.get(2)));
            default:
                return super.m11423b(str);
        }
    }
}
