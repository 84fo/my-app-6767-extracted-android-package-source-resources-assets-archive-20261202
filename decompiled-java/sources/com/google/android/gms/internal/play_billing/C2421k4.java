package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2421k4 {

    /* JADX INFO: renamed from: d */
    public static final C2421k4 f9232d = new C2421k4(true);

    /* JADX INFO: renamed from: a */
    public final C2478p6 f9233a = new C2412j6();

    /* JADX INFO: renamed from: b */
    public boolean f9234b;

    /* JADX INFO: renamed from: c */
    public boolean f9235c;

    public C2421k4() {
    }

    /* JADX INFO: renamed from: a */
    public static int m11896a(EnumC2380g7 enumC2380g7, int i10, Object obj) {
        int iM11552v = AbstractC2311a4.m11552v(i10 << 3);
        if (enumC2380g7 == EnumC2380g7.f9179l) {
            iM11552v += iM11552v;
        }
        return iM11552v + m11897b(enumC2380g7, obj);
    }

    /* JADX INFO: renamed from: b */
    public static int m11897b(EnumC2380g7 enumC2380g7, Object obj) {
        int iM11721b;
        int iM11552v;
        EnumC2380g7 enumC2380g8 = EnumC2380g7.f9170c;
        EnumC2391h7 enumC2391h7 = EnumC2391h7.INT;
        switch (enumC2380g7.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                boolean z10 = AbstractC2311a4.f9069b;
                return 8;
            case 1:
                ((Float) obj).getClass();
                boolean z11 = AbstractC2311a4.f9069b;
                return 4;
            case 2:
                return AbstractC2311a4.m11553w(((Long) obj).longValue());
            case 3:
                return AbstractC2311a4.m11553w(((Long) obj).longValue());
            case 4:
                return AbstractC2311a4.m11553w(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                boolean z12 = AbstractC2311a4.f9069b;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                boolean z13 = AbstractC2311a4.f9069b;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                boolean z14 = AbstractC2311a4.f9069b;
                return 1;
            case 8:
                if (!(obj instanceof AbstractC2508s3)) {
                    boolean z15 = AbstractC2311a4.f9069b;
                    int i10 = C2358e7.f9132a;
                    iM11721b = C2336c7.m11721b((String) obj);
                    iM11552v = AbstractC2311a4.m11552v(iM11721b);
                } else {
                    boolean z16 = AbstractC2311a4.f9069b;
                    iM11721b = ((AbstractC2508s3) obj).mo11966d();
                    iM11552v = AbstractC2311a4.m11552v(iM11721b);
                }
                break;
            case 9:
                return ((InterfaceC2565x5) obj).zzn();
            case 10:
                return obj instanceof C2345d5 ? ((C2345d5) obj).m11741c() : AbstractC2311a4.m11551u((InterfaceC2565x5) obj);
            case 11:
                if (!(obj instanceof AbstractC2508s3)) {
                    boolean z17 = AbstractC2311a4.f9069b;
                    iM11721b = ((byte[]) obj).length;
                    iM11552v = AbstractC2311a4.m11552v(iM11721b);
                } else {
                    boolean z18 = AbstractC2311a4.f9069b;
                    iM11721b = ((AbstractC2508s3) obj).mo11966d();
                    iM11552v = AbstractC2311a4.m11552v(iM11721b);
                }
                break;
            case 12:
                return AbstractC2311a4.m11552v(((Integer) obj).intValue());
            case 13:
                return obj instanceof InterfaceC2542v4 ? AbstractC2311a4.m11553w(((InterfaceC2542v4) obj).zza()) : AbstractC2311a4.m11553w(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                boolean z19 = AbstractC2311a4.f9069b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                boolean z20 = AbstractC2311a4.f9069b;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC2311a4.m11552v((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC2311a4.m11553w((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM11552v + iM11721b;
    }

    /* JADX INFO: renamed from: c */
    public static int m11898c(InterfaceC2410j4 interfaceC2410j4, Object obj) {
        EnumC2380g7 enumC2380g7Zzb = interfaceC2410j4.zzb();
        int iZza = interfaceC2410j4.zza();
        if (!interfaceC2410j4.zze()) {
            return m11896a(enumC2380g7Zzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!interfaceC2410j4.zzd()) {
            int iM11896a = 0;
            while (i10 < size) {
                iM11896a += m11896a(enumC2380g7Zzb, iZza, list.get(i10));
                i10++;
            }
            return iM11896a;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM11897b = 0;
        while (i10 < size) {
            iM11897b += m11897b(enumC2380g7Zzb, list.get(i10));
            i10++;
        }
        return AbstractC2311a4.m11552v(iZza << 3) + iM11897b + AbstractC2311a4.m11552v(iM11897b);
    }

    /* JADX INFO: renamed from: e */
    public static C2421k4 m11899e() {
        return f9232d;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m11900j(Map.Entry entry) {
        InterfaceC2410j4 interfaceC2410j4 = (InterfaceC2410j4) entry.getKey();
        if (interfaceC2410j4.zzc() != EnumC2391h7.MESSAGE) {
            return true;
        }
        if (!interfaceC2410j4.zze()) {
            return m11901k(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!m11901k(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m11901k(Object obj) {
        if (obj instanceof InterfaceC2576y5) {
            return ((InterfaceC2576y5) obj).zzo();
        }
        if (obj instanceof C2345d5) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: l */
    public static final int m11902l(Map.Entry entry) {
        InterfaceC2410j4 interfaceC2410j4 = (InterfaceC2410j4) entry.getKey();
        Object value = entry.getValue();
        if (interfaceC2410j4.zzc() != EnumC2391h7.MESSAGE || interfaceC2410j4.zze() || interfaceC2410j4.zzd()) {
            return m11898c(interfaceC2410j4, value);
        }
        if (value instanceof C2345d5) {
            return ((C2345d5) value).m11739a(((InterfaceC2410j4) entry.getKey()).zza());
        }
        int iZza = ((InterfaceC2410j4) entry.getKey()).zza();
        int iM11552v = AbstractC2311a4.m11552v(8);
        return iM11552v + iM11552v + AbstractC2311a4.m11552v(16) + AbstractC2311a4.m11552v(iZza) + AbstractC2311a4.m11552v(24) + AbstractC2311a4.m11551u((InterfaceC2565x5) value);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0045 A[RETURN] */
    /* JADX INFO: renamed from: m */
    public static final void m11903m(InterfaceC2410j4 interfaceC2410j4, Object obj) {
        boolean z10;
        interfaceC2410j4.zzb();
        obj.getClass();
        EnumC2380g7 enumC2380g7 = EnumC2380g7.f9170c;
        EnumC2391h7 enumC2391h7 = EnumC2391h7.INT;
        switch (r0.m11819a()) {
            case INT:
                z10 = obj instanceof Integer;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            case LONG:
                z10 = obj instanceof Long;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            case FLOAT:
                z10 = obj instanceof Float;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            case DOUBLE:
                z10 = obj instanceof Double;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            case BOOLEAN:
                z10 = obj instanceof Boolean;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            case STRING:
                z10 = obj instanceof String;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof AbstractC2508s3) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof InterfaceC2542v4)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof InterfaceC2565x5) || (obj instanceof C2345d5)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2410j4.zza()), interfaceC2410j4.zzb().m11819a(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C2421k4 c2421k4 = new C2421k4();
        C2478p6 c2478p6 = this.f9233a;
        int iM12033c = c2478p6.m12033c();
        for (int i10 = 0; i10 < iM12033c; i10++) {
            Map.Entry entryM12036g = c2478p6.m12036g(i10);
            c2421k4.m11907h((InterfaceC2410j4) ((C2423k6) entryM12036g).m11910a(), entryM12036g.getValue());
        }
        for (Map.Entry entry : c2478p6.m12034d()) {
            c2421k4.m11907h((InterfaceC2410j4) entry.getKey(), entry.getValue());
        }
        c2421k4.f9235c = this.f9235c;
        return c2421k4;
    }

    /* JADX INFO: renamed from: d */
    public final int m11904d() {
        C2478p6 c2478p6 = this.f9233a;
        int iM12033c = c2478p6.m12033c();
        int iM11902l = 0;
        for (int i10 = 0; i10 < iM12033c; i10++) {
            iM11902l += m11902l(c2478p6.m12036g(i10));
        }
        Iterator it = c2478p6.m12034d().iterator();
        while (it.hasNext()) {
            iM11902l += m11902l((Map.Entry) it.next());
        }
        return iM11902l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2421k4) {
            return this.f9233a.equals(((C2421k4) obj).f9233a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Iterator m11905f() {
        C2478p6 c2478p6 = this.f9233a;
        if (c2478p6.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f9235c ? new C2323b5(c2478p6.entrySet().iterator()) : c2478p6.entrySet().iterator();
    }

    /* JADX INFO: renamed from: g */
    public final void m11906g() {
        if (this.f9234b) {
            return;
        }
        C2478p6 c2478p6 = this.f9233a;
        int iM12033c = c2478p6.m12033c();
        for (int i10 = 0; i10 < iM12033c; i10++) {
            Object value = c2478p6.m12036g(i10).getValue();
            if (value instanceof AbstractC2520t4) {
                ((AbstractC2520t4) value).m12127A();
            }
        }
        Iterator it = c2478p6.m12034d().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof AbstractC2520t4) {
                ((AbstractC2520t4) value2).m12127A();
            }
        }
        c2478p6.mo11888a();
        this.f9234b = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m11907h(InterfaceC2410j4 interfaceC2410j4, Object obj) {
        if (!interfaceC2410j4.zze()) {
            m11903m(interfaceC2410j4, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                m11903m(interfaceC2410j4, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof C2345d5) {
            this.f9235c = true;
        }
        this.f9233a.put(interfaceC2410j4, obj);
    }

    public final int hashCode() {
        return this.f9233a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m11908i() {
        C2478p6 c2478p6 = this.f9233a;
        int iM12033c = c2478p6.m12033c();
        for (int i10 = 0; i10 < iM12033c; i10++) {
            if (!m11900j(c2478p6.m12036g(i10))) {
                return false;
            }
        }
        Iterator it = c2478p6.m12034d().iterator();
        while (it.hasNext()) {
            if (!m11900j((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public C2421k4(boolean z10) {
        m11906g();
        m11906g();
    }
}
