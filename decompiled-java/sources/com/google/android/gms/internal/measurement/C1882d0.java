package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1882d0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static InterfaceC2123q m10174a(String str, C1919f c1919f, C2272y4 c2272y4, List list) {
        double dM10514j;
        Double dValueOf = Double.valueOf(-1.0d);
        String strZzc = ",";
        double dM10514j2 = 0.0d;
        AbstractC2013k abstractC2013k = null;
        int i10 = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    C2291z5.m11497a("toString", 0, list);
                    return new C2195u(c1919f.m10522x(","));
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                if (str.equals("concat")) {
                    C1919f c1919f2 = (C1919f) c1919f.mo10508a();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) it.next());
                            if (interfaceC2123qM11440a instanceof C1957h) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            int iM10514j = c1919f2.m10514j();
                            if (interfaceC2123qM11440a instanceof C1919f) {
                                C1919f c1919f3 = (C1919f) interfaceC2123qM11440a;
                                Iterator itM10513i = c1919f3.m10513i();
                                while (itM10513i.hasNext()) {
                                    Integer num = (Integer) itM10513i.next();
                                    c1919f2.m10517n(num.intValue() + iM10514j, c1919f3.m10516m(num.intValue()));
                                }
                            } else {
                                c1919f2.m10517n(iM10514j, interfaceC2123qM11440a);
                            }
                        }
                    }
                    return c1919f2;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1274492040:
                if (str.equals("filter")) {
                    C2291z5.m11497a("filter", 1, list);
                    InterfaceC2123q interfaceC2123qM11440a2 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    if (!(interfaceC2123qM11440a2 instanceof C2105p)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c1919f.m10515l() == 0) {
                        return new C1919f();
                    }
                    C1919f c1919f4 = (C1919f) c1919f.mo10508a();
                    C1919f c1919fM10176c = m10176c(c1919f, c2272y4, (C2105p) interfaceC2123qM11440a2, null, Boolean.TRUE);
                    C1919f c1919f5 = new C1919f();
                    Iterator itM10513i2 = c1919fM10176c.m10513i();
                    while (itM10513i2.hasNext()) {
                        c1919f5.m10517n(c1919f5.m10514j(), c1919f4.m10516m(((Integer) itM10513i2.next()).intValue()));
                    }
                    return c1919f5;
                }
                throw new IllegalArgumentException("Command not supported");
            case -934873754:
                if (str.equals("reduce")) {
                    return m10175b(c1919f, c2272y4, list, true);
                }
                throw new IllegalArgumentException("Command not supported");
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new C1919f();
                    }
                    int iM11505i = (int) C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue());
                    if (iM11505i < 0) {
                        iM11505i = Math.max(0, iM11505i + c1919f.m10514j());
                    } else if (iM11505i > c1919f.m10514j()) {
                        iM11505i = c1919f.m10514j();
                    }
                    int iM10514j2 = c1919f.m10514j();
                    C1919f c1919f6 = new C1919f();
                    if (list.size() > 1) {
                        int iMax = Math.max(0, (int) C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue()));
                        if (iMax > 0) {
                            for (int i11 = iM11505i; i11 < Math.min(iM10514j2, iM11505i + iMax); i11++) {
                                c1919f6.m10517n(c1919f6.m10514j(), c1919f.m10516m(iM11505i));
                                c1919f.m10521w(iM11505i);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i12 = 2; i12 < list.size(); i12++) {
                                InterfaceC2123q interfaceC2123qM11440a3 = c2272y4.m11440a((InterfaceC2123q) list.get(i12));
                                if (interfaceC2123qM11440a3 instanceof C1957h) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                c1919f.m10520v((iM11505i + i12) - 2, interfaceC2123qM11440a3);
                            }
                        }
                    } else {
                        while (iM11505i < iM10514j2) {
                            c1919f6.m10517n(c1919f6.m10514j(), c1919f.m10516m(iM11505i));
                            c1919f.m10517n(iM11505i, null);
                            iM11505i++;
                        }
                    }
                    return c1919f6;
                }
                throw new IllegalArgumentException("Command not supported");
            case -678635926:
                if (str.equals("forEach")) {
                    C2291z5.m11497a("forEach", 1, list);
                    InterfaceC2123q interfaceC2123qM11440a4 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    if (!(interfaceC2123qM11440a4 instanceof C2105p)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c1919f.m10515l() == 0) {
                        return InterfaceC2123q.f8819Co;
                    }
                    m10176c(c1919f, c2272y4, (C2105p) interfaceC2123qM11440a4, null, null);
                    return InterfaceC2123q.f8819Co;
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    C2291z5.m11499c("lastIndexOf", 2, list);
                    InterfaceC2123q interfaceC2123qM11440a5 = InterfaceC2123q.f8819Co;
                    if (!list.isEmpty()) {
                        interfaceC2123qM11440a5 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    }
                    int iM10514j3 = c1919f.m10514j() - 1;
                    if (list.size() > 1) {
                        InterfaceC2123q interfaceC2123qM11440a6 = c2272y4.m11440a((InterfaceC2123q) list.get(1));
                        dM10514j = Double.isNaN(interfaceC2123qM11440a6.zzd().doubleValue()) ? c1919f.m10514j() - 1 : C2291z5.m11505i(interfaceC2123qM11440a6.zzd().doubleValue());
                        if (dM10514j < 0.0d) {
                            dM10514j += (double) c1919f.m10514j();
                        }
                    } else {
                        dM10514j = iM10514j3;
                    }
                    if (dM10514j < 0.0d) {
                        return new C1994j(dValueOf);
                    }
                    for (int iMin = (int) Math.min(c1919f.m10514j(), dM10514j); iMin >= 0; iMin--) {
                        if (c1919f.m10518q(iMin) && C2291z5.m11502f(c1919f.m10516m(iMin), interfaceC2123qM11440a5)) {
                            return new C1994j(Double.valueOf(iMin));
                        }
                    }
                    return new C1994j(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        C1919f c1919f7 = new C1919f();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            InterfaceC2123q interfaceC2123qM11440a7 = c2272y4.m11440a((InterfaceC2123q) it2.next());
                            if (interfaceC2123qM11440a7 instanceof C1957h) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            c1919f7.m10517n(c1919f7.m10514j(), interfaceC2123qM11440a7);
                        }
                        int iM10514j4 = c1919f7.m10514j();
                        Iterator itM10513i3 = c1919f.m10513i();
                        while (itM10513i3.hasNext()) {
                            Integer num2 = (Integer) itM10513i3.next();
                            c1919f7.m10517n(num2.intValue() + iM10514j4, c1919f.m10516m(num2.intValue()));
                        }
                        c1919f.m10519t();
                        Iterator itM10513i4 = c1919f7.m10513i();
                        while (itM10513i4.hasNext()) {
                            Integer num3 = (Integer) itM10513i4.next();
                            c1919f.m10517n(num3.intValue(), c1919f7.m10516m(num3.intValue()));
                        }
                    }
                    return new C1994j(Double.valueOf(c1919f.m10514j()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 107868:
                if (str.equals("map")) {
                    C2291z5.m11497a("map", 1, list);
                    InterfaceC2123q interfaceC2123qM11440a8 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    if (interfaceC2123qM11440a8 instanceof C2105p) {
                        return c1919f.m10514j() == 0 ? new C1919f() : m10176c(c1919f, c2272y4, (C2105p) interfaceC2123qM11440a8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                throw new IllegalArgumentException("Command not supported");
            case 111185:
                if (str.equals("pop")) {
                    C2291z5.m11497a("pop", 0, list);
                    int iM10514j5 = c1919f.m10514j();
                    if (iM10514j5 == 0) {
                        return InterfaceC2123q.f8819Co;
                    }
                    int i13 = iM10514j5 - 1;
                    InterfaceC2123q interfaceC2123qM10516m = c1919f.m10516m(i13);
                    c1919f.m10521w(i13);
                    return interfaceC2123qM10516m;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3267882:
                if (str.equals("join")) {
                    C2291z5.m11499c("join", 1, list);
                    if (c1919f.m10514j() == 0) {
                        return InterfaceC2123q.f8826Ko;
                    }
                    if (!list.isEmpty()) {
                        InterfaceC2123q interfaceC2123qM11440a9 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                        strZzc = ((interfaceC2123qM11440a9 instanceof C2087o) || (interfaceC2123qM11440a9 instanceof C2213v)) ? BuildConfig.FLAVOR : interfaceC2123qM11440a9.zzc();
                    }
                    return new C2195u(c1919f.m10522x(strZzc));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3452698:
                if (str.equals("push")) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            c1919f.m10517n(c1919f.m10514j(), c2272y4.m11440a((InterfaceC2123q) it3.next()));
                        }
                    }
                    return new C1994j(Double.valueOf(c1919f.m10514j()));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536116:
                if (str.equals("some")) {
                    C2291z5.m11497a("some", 1, list);
                    InterfaceC2123q interfaceC2123qM11440a10 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    if (!(interfaceC2123qM11440a10 instanceof AbstractC2013k)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c1919f.m10514j() == 0) {
                        return InterfaceC2123q.f8825Jo;
                    }
                    AbstractC2013k abstractC2013k2 = (AbstractC2013k) interfaceC2123qM11440a10;
                    Iterator itM10513i5 = c1919f.m10513i();
                    while (itM10513i5.hasNext()) {
                        int iIntValue = ((Integer) itM10513i5.next()).intValue();
                        if (c1919f.m10518q(iIntValue) && abstractC2013k2.mo10119h(c2272y4, Arrays.asList(c1919f.m10516m(iIntValue), new C1994j(Double.valueOf(iIntValue)), c1919f)).zze().booleanValue()) {
                            return InterfaceC2123q.f8824Ho;
                        }
                    }
                    return InterfaceC2123q.f8825Jo;
                }
                throw new IllegalArgumentException("Command not supported");
            case 3536286:
                if (str.equals("sort")) {
                    C2291z5.m11499c("sort", 1, list);
                    if (c1919f.m10514j() >= 2) {
                        List listM10512h = c1919f.m10512h();
                        if (!list.isEmpty()) {
                            InterfaceC2123q interfaceC2123qM11440a11 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                            if (!(interfaceC2123qM11440a11 instanceof AbstractC2013k)) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            abstractC2013k = (AbstractC2013k) interfaceC2123qM11440a11;
                        }
                        Collections.sort(listM10512h, new C1844b0(abstractC2013k, c2272y4));
                        c1919f.m10519t();
                        Iterator it4 = listM10512h.iterator();
                        while (it4.hasNext()) {
                            c1919f.m10517n(i10, (InterfaceC2123q) it4.next());
                            i10++;
                        }
                    }
                    return c1919f;
                }
                throw new IllegalArgumentException("Command not supported");
            case 96891675:
                if (str.equals("every")) {
                    C2291z5.m11497a("every", 1, list);
                    InterfaceC2123q interfaceC2123qM11440a12 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    if (!(interfaceC2123qM11440a12 instanceof C2105p)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (c1919f.m10514j() != 0 && m10176c(c1919f, c2272y4, (C2105p) interfaceC2123qM11440a12, Boolean.FALSE, Boolean.TRUE).m10514j() != c1919f.m10514j()) {
                        return InterfaceC2123q.f8825Jo;
                    }
                    return InterfaceC2123q.f8824Ho;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109407362:
                if (str.equals("shift")) {
                    C2291z5.m11497a("shift", 0, list);
                    if (c1919f.m10514j() == 0) {
                        return InterfaceC2123q.f8819Co;
                    }
                    InterfaceC2123q interfaceC2123qM10516m2 = c1919f.m10516m(0);
                    c1919f.m10521w(0);
                    return interfaceC2123qM10516m2;
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    C2291z5.m11499c("slice", 2, list);
                    if (list.isEmpty()) {
                        return c1919f.mo10508a();
                    }
                    double dM10514j3 = c1919f.m10514j();
                    double dM11505i = C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(0)).zzd().doubleValue());
                    double dMax = dM11505i < 0.0d ? Math.max(dM11505i + dM10514j3, 0.0d) : Math.min(dM11505i, dM10514j3);
                    if (list.size() == 2) {
                        double dM11505i2 = C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue());
                        dM10514j3 = dM11505i2 < 0.0d ? Math.max(dM10514j3 + dM11505i2, 0.0d) : Math.min(dM10514j3, dM11505i2);
                    }
                    C1919f c1919f8 = new C1919f();
                    for (int i14 = (int) dMax; i14 < dM10514j3; i14++) {
                        c1919f8.m10517n(c1919f8.m10514j(), c1919f.m10516m(i14));
                    }
                    return c1919f8;
                }
                throw new IllegalArgumentException("Command not supported");
            case 965561430:
                if (str.equals("reduceRight")) {
                    return m10175b(c1919f, c2272y4, list, false);
                }
                throw new IllegalArgumentException("Command not supported");
            case 1099846370:
                if (str.equals("reverse")) {
                    C2291z5.m11497a("reverse", 0, list);
                    int iM10514j6 = c1919f.m10514j();
                    if (iM10514j6 != 0) {
                        while (i10 < iM10514j6 / 2) {
                            if (c1919f.m10518q(i10)) {
                                InterfaceC2123q interfaceC2123qM10516m3 = c1919f.m10516m(i10);
                                c1919f.m10517n(i10, null);
                                int i15 = (iM10514j6 - 1) - i10;
                                if (c1919f.m10518q(i15)) {
                                    c1919f.m10517n(i10, c1919f.m10516m(i15));
                                }
                                c1919f.m10517n(i15, interfaceC2123qM10516m3);
                            }
                            i10++;
                        }
                    }
                    return c1919f;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    C2291z5.m11499c("indexOf", 2, list);
                    InterfaceC2123q interfaceC2123qM11440a13 = InterfaceC2123q.f8819Co;
                    if (!list.isEmpty()) {
                        interfaceC2123qM11440a13 = c2272y4.m11440a((InterfaceC2123q) list.get(0));
                    }
                    if (list.size() > 1) {
                        double dM11505i3 = C2291z5.m11505i(c2272y4.m11440a((InterfaceC2123q) list.get(1)).zzd().doubleValue());
                        if (dM11505i3 >= c1919f.m10514j()) {
                            return new C1994j(dValueOf);
                        }
                        dM10514j2 = dM11505i3 < 0.0d ? ((double) c1919f.m10514j()) + dM11505i3 : dM11505i3;
                    }
                    Iterator itM10513i6 = c1919f.m10513i();
                    while (itM10513i6.hasNext()) {
                        int iIntValue2 = ((Integer) itM10513i6.next()).intValue();
                        double d10 = iIntValue2;
                        if (d10 >= dM10514j2 && C2291z5.m11502f(c1919f.m10516m(iIntValue2), interfaceC2123qM11440a13)) {
                            return new C1994j(Double.valueOf(d10));
                        }
                    }
                    return new C1994j(dValueOf);
                }
                throw new IllegalArgumentException("Command not supported");
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC2123q m10175b(C1919f c1919f, C2272y4 c2272y4, List list, boolean z10) {
        InterfaceC2123q interfaceC2123qMo10119h;
        C2291z5.m11498b("reduce", 1, list);
        C2291z5.m11499c("reduce", 2, list);
        InterfaceC2123q interfaceC2123qM11440a = c2272y4.m11440a((InterfaceC2123q) list.get(0));
        if (!(interfaceC2123qM11440a instanceof AbstractC2013k)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            interfaceC2123qMo10119h = c2272y4.m11440a((InterfaceC2123q) list.get(1));
            if (interfaceC2123qMo10119h instanceof C1957h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c1919f.m10514j() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC2123qMo10119h = null;
        }
        AbstractC2013k abstractC2013k = (AbstractC2013k) interfaceC2123qM11440a;
        int iM10514j = c1919f.m10514j();
        int i10 = z10 ? 0 : iM10514j - 1;
        int i11 = z10 ? iM10514j - 1 : 0;
        int i12 = true == z10 ? 1 : -1;
        if (interfaceC2123qMo10119h == null) {
            interfaceC2123qMo10119h = c1919f.m10516m(i10);
            i10 += i12;
        }
        while ((i11 - i10) * i12 >= 0) {
            if (c1919f.m10518q(i10)) {
                interfaceC2123qMo10119h = abstractC2013k.mo10119h(c2272y4, Arrays.asList(interfaceC2123qMo10119h, c1919f.m10516m(i10), new C1994j(Double.valueOf(i10)), c1919f));
                if (interfaceC2123qMo10119h instanceof C1957h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i10 += i12;
            } else {
                i10 += i12;
            }
        }
        return interfaceC2123qMo10119h;
    }

    /* JADX INFO: renamed from: c */
    public static C1919f m10176c(C1919f c1919f, C2272y4 c2272y4, AbstractC2013k abstractC2013k, Boolean bool, Boolean bool2) {
        C1919f c1919f2 = new C1919f();
        Iterator itM10513i = c1919f.m10513i();
        while (itM10513i.hasNext()) {
            int iIntValue = ((Integer) itM10513i.next()).intValue();
            if (c1919f.m10518q(iIntValue)) {
                InterfaceC2123q interfaceC2123qMo10119h = abstractC2013k.mo10119h(c2272y4, Arrays.asList(c1919f.m10516m(iIntValue), new C1994j(Double.valueOf(iIntValue)), c1919f));
                if (interfaceC2123qMo10119h.zze().equals(bool)) {
                    break;
                }
                if (bool2 == null || interfaceC2123qMo10119h.zze().equals(bool2)) {
                    c1919f2.m10517n(iIntValue, interfaceC2123qMo10119h);
                }
            }
        }
        return c1919f2;
    }
}
