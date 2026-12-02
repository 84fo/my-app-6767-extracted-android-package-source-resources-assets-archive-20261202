package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2291z5 {
    /* JADX INFO: renamed from: a */
    public static void m11497a(String str, int i10, List list) {
        if (list.size() != i10) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m11498b(String str, int i10, List list) {
        if (list.size() < i10) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m11499c(String str, int i10, List list) {
        if (list.size() > i10) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i10), Integer.valueOf(list.size())));
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m11500d(InterfaceC2123q interfaceC2123q) {
        if (interfaceC2123q == null) {
            return false;
        }
        Double dZzd = interfaceC2123q.zzd();
        return !dZzd.isNaN() && dZzd.doubleValue() >= 0.0d && dZzd.equals(Double.valueOf(Math.floor(dZzd.doubleValue())));
    }

    /* JADX INFO: renamed from: e */
    public static EnumC2070n0 m11501e(String str) {
        EnumC2070n0 enumC2070n0M11008a = null;
        if (str != null && !str.isEmpty()) {
            enumC2070n0M11008a = EnumC2070n0.m11008a(Integer.parseInt(str));
        }
        if (enumC2070n0M11008a != null) {
            return enumC2070n0M11008a;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m11502f(InterfaceC2123q interfaceC2123q, InterfaceC2123q interfaceC2123q2) {
        if (!interfaceC2123q.getClass().equals(interfaceC2123q2.getClass())) {
            return false;
        }
        if ((interfaceC2123q instanceof C2213v) || (interfaceC2123q instanceof C2087o)) {
            return true;
        }
        if (interfaceC2123q instanceof C1994j) {
            if (Double.isNaN(interfaceC2123q.zzd().doubleValue()) || Double.isNaN(interfaceC2123q2.zzd().doubleValue())) {
                return false;
            }
            return interfaceC2123q.zzd().equals(interfaceC2123q2.zzd());
        }
        if (interfaceC2123q instanceof C2195u) {
            return interfaceC2123q.zzc().equals(interfaceC2123q2.zzc());
        }
        if (interfaceC2123q instanceof C1938g) {
            return interfaceC2123q.zze().equals(interfaceC2123q2.zze());
        }
        return interfaceC2123q == interfaceC2123q2;
    }

    /* JADX INFO: renamed from: g */
    public static int m11503g(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10) || d10 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10))) % 4.294967296E9d);
    }

    /* JADX INFO: renamed from: h */
    public static long m11504h(double d10) {
        return ((long) m11503g(d10)) & 4294967295L;
    }

    /* JADX INFO: renamed from: i */
    public static double m11505i(double d10) {
        if (Double.isNaN(d10)) {
            return 0.0d;
        }
        if (Double.isInfinite(d10) || d10 == 0.0d || d10 == 0.0d) {
            return d10;
        }
        return ((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10));
    }

    /* JADX INFO: renamed from: j */
    public static Object m11506j(InterfaceC2123q interfaceC2123q) {
        if (InterfaceC2123q.f8820Do.equals(interfaceC2123q)) {
            return null;
        }
        if (InterfaceC2123q.f8819Co.equals(interfaceC2123q)) {
            return BuildConfig.FLAVOR;
        }
        if (interfaceC2123q instanceof C2069n) {
            return m11507k((C2069n) interfaceC2123q);
        }
        if (!(interfaceC2123q instanceof C1919f)) {
            return !interfaceC2123q.zzd().isNaN() ? interfaceC2123q.zzd() : interfaceC2123q.zzc();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((C1919f) interfaceC2123q).iterator();
        while (it.hasNext()) {
            Object objM11506j = m11506j((InterfaceC2123q) it.next());
            if (objM11506j != null) {
                arrayList.add(objM11506j);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static Map m11507k(C2069n c2069n) {
        HashMap map = new HashMap();
        for (String str : c2069n.m11007h()) {
            Object objM11506j = m11506j(c2069n.mo10509c(str));
            if (objM11506j != null) {
                map.put(str, objM11506j);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    public static int m11508l(C2272y4 c2272y4) {
        int iM11503g = m11503g(c2272y4.m11447h("runtime.counter").zzd().doubleValue() + 1.0d);
        if (iM11503g > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        c2272y4.m11444e("runtime.counter", new C1994j(Double.valueOf(iM11503g)));
        return iM11503g;
    }
}
