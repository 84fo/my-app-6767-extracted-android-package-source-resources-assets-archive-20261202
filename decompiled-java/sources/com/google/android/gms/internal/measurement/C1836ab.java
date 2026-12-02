package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ab */
/* JADX INFO: loaded from: classes.dex */
public final class C1836ab {

    /* JADX INFO: renamed from: d */
    public static final C1836ab f8262d = new C1836ab(true);

    /* JADX INFO: renamed from: a */
    public final C2046ld f8263a = new C1971hd();

    /* JADX INFO: renamed from: b */
    public boolean f8264b;

    /* JADX INFO: renamed from: c */
    public boolean f8265c;

    public C1836ab() {
    }

    /* JADX INFO: renamed from: a */
    public static C1836ab m10020a() {
        return f8262d;
    }

    /* JADX INFO: renamed from: f */
    public static void m10021f(AbstractC2134qa abstractC2134qa, EnumC1839ae enumC1839ae, int i10, Object obj) {
        if (enumC1839ae == EnumC1839ae.f8278l) {
            InterfaceC2172sc interfaceC2172sc = (InterfaceC2172sc) obj;
            C2207ub.m11254d(interfaceC2172sc);
            abstractC2134qa.mo11043i(i10, 3);
            interfaceC2172sc.mo10777c(abstractC2134qa);
            abstractC2134qa.mo11043i(i10, 4);
            return;
        }
        abstractC2134qa.mo11043i(i10, enumC1839ae.m10037b());
        EnumC1858be enumC1858be = EnumC1858be.INT;
        switch (enumC1839ae.ordinal()) {
            case 0:
                abstractC2134qa.mo11038C(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC2134qa.mo11036A(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC2134qa.mo11037B(((Long) obj).longValue());
                break;
            case 3:
                abstractC2134qa.mo11037B(((Long) obj).longValue());
                break;
            case 4:
                abstractC2134qa.mo11059y(((Integer) obj).intValue());
                break;
            case 5:
                abstractC2134qa.mo11038C(((Long) obj).longValue());
                break;
            case 6:
                abstractC2134qa.mo11036A(((Integer) obj).intValue());
                break;
            case 7:
                abstractC2134qa.mo11058x(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC2043la)) {
                    abstractC2134qa.mo11040E((String) obj);
                } else {
                    abstractC2134qa.mo11052r((AbstractC2043la) obj);
                }
                break;
            case 9:
                ((InterfaceC2172sc) obj).mo10777c(abstractC2134qa);
                break;
            case 10:
                abstractC2134qa.mo11057w((InterfaceC2172sc) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC2043la)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC2134qa.mo11053s(bArr, 0, bArr.length);
                } else {
                    abstractC2134qa.mo11052r((AbstractC2043la) obj);
                }
                break;
            case 12:
                abstractC2134qa.mo11060z(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC2099ob)) {
                    abstractC2134qa.mo11059y(((Integer) obj).intValue());
                } else {
                    abstractC2134qa.mo11059y(((InterfaceC2099ob) obj).zza());
                }
                break;
            case 14:
                abstractC2134qa.mo11036A(((Integer) obj).intValue());
                break;
            case 15:
                abstractC2134qa.mo11038C(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC2134qa.mo11060z((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC2134qa.mo11037B((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m10022h(EnumC1839ae enumC1839ae, int i10, Object obj) {
        int iM11098G = AbstractC2134qa.m11098G(i10 << 3);
        if (enumC1839ae == EnumC1839ae.f8278l) {
            C2207ub.m11254d((InterfaceC2172sc) obj);
            iM11098G += iM11098G;
        }
        return iM11098G + m10023i(enumC1839ae, obj);
    }

    /* JADX INFO: renamed from: i */
    public static int m10023i(EnumC1839ae enumC1839ae, Object obj) {
        int iMo10609d;
        int iM11098G;
        EnumC1839ae enumC1839ae2 = EnumC1839ae.f8269c;
        EnumC1858be enumC1858be = EnumC1858be.INT;
        switch (enumC1839ae.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = AbstractC2134qa.f8835b;
                return 8;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC2134qa.f8835b;
                return 4;
            case 2:
                return AbstractC2134qa.m11099a(((Long) obj).longValue());
            case 3:
                return AbstractC2134qa.m11099a(((Long) obj).longValue());
            case 4:
                return AbstractC2134qa.m11099a(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC2134qa.f8835b;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC2134qa.f8835b;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC2134qa.f8835b;
                return 1;
            case 8:
                if (!(obj instanceof AbstractC2043la)) {
                    return AbstractC2134qa.m11100b((String) obj);
                }
                Logger logger6 = AbstractC2134qa.f8835b;
                iMo10609d = ((AbstractC2043la) obj).mo10609d();
                iM11098G = AbstractC2134qa.m11098G(iMo10609d);
                break;
                break;
            case 9:
                return ((InterfaceC2172sc) obj).mo10776a();
            case 10:
                if (!(obj instanceof C1837ac)) {
                    return AbstractC2134qa.m11101c((InterfaceC2172sc) obj);
                }
                Logger logger7 = AbstractC2134qa.f8835b;
                iMo10609d = ((C1837ac) obj).m10073b();
                iM11098G = AbstractC2134qa.m11098G(iMo10609d);
                break;
                break;
            case 11:
                if (!(obj instanceof AbstractC2043la)) {
                    Logger logger8 = AbstractC2134qa.f8835b;
                    iMo10609d = ((byte[]) obj).length;
                    iM11098G = AbstractC2134qa.m11098G(iMo10609d);
                } else {
                    Logger logger9 = AbstractC2134qa.f8835b;
                    iMo10609d = ((AbstractC2043la) obj).mo10609d();
                    iM11098G = AbstractC2134qa.m11098G(iMo10609d);
                }
                break;
            case 12:
                return AbstractC2134qa.m11098G(((Integer) obj).intValue());
            case 13:
                return obj instanceof InterfaceC2099ob ? AbstractC2134qa.m11099a(((InterfaceC2099ob) obj).zza()) : AbstractC2134qa.m11099a(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger10 = AbstractC2134qa.f8835b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger11 = AbstractC2134qa.f8835b;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC2134qa.m11098G((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC2134qa.m11099a((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iM11098G + iMo10609d;
    }

    /* JADX INFO: renamed from: j */
    public static int m10024j(InterfaceC2296za interfaceC2296za, Object obj) {
        EnumC1839ae enumC1839aeZzb = interfaceC2296za.zzb();
        int iZza = interfaceC2296za.zza();
        if (!interfaceC2296za.zzd()) {
            return m10022h(enumC1839aeZzb, iZza, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!interfaceC2296za.zze()) {
            int iM10022h = 0;
            while (i10 < size) {
                iM10022h += m10022h(enumC1839aeZzb, iZza, list.get(i10));
                i10++;
            }
            return iM10022h;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM10023i = 0;
        while (i10 < size) {
            iM10023i += m10023i(enumC1839aeZzb, list.get(i10));
            i10++;
        }
        return AbstractC2134qa.m11098G(iZza << 3) + iM10023i + AbstractC2134qa.m11098G(iM10023i);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m10025k(Map.Entry entry) {
        InterfaceC2296za interfaceC2296za = (InterfaceC2296za) entry.getKey();
        if (interfaceC2296za.zzc() != EnumC1858be.MESSAGE) {
            return true;
        }
        if (!interfaceC2296za.zzd()) {
            return m10026l(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!m10026l(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m10026l(Object obj) {
        if (obj instanceof InterfaceC2190tc) {
            return ((InterfaceC2190tc) obj).mo10613f();
        }
        if (obj instanceof C1837ac) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX INFO: renamed from: m */
    public static final int m10027m(Map.Entry entry) {
        int i10;
        int iM11098G;
        int iM11098G2;
        InterfaceC2296za interfaceC2296za = (InterfaceC2296za) entry.getKey();
        Object value = entry.getValue();
        if (interfaceC2296za.zzc() != EnumC1858be.MESSAGE || interfaceC2296za.zzd() || interfaceC2296za.zze()) {
            return m10024j(interfaceC2296za, value);
        }
        if (value instanceof C1837ac) {
            int iZza = ((InterfaceC2296za) entry.getKey()).zza();
            int iM11098G3 = AbstractC2134qa.m11098G(8);
            i10 = iM11098G3 + iM11098G3;
            iM11098G = AbstractC2134qa.m11098G(16) + AbstractC2134qa.m11098G(iZza);
            int iM11098G4 = AbstractC2134qa.m11098G(24);
            int iM10073b = ((C1837ac) value).m10073b();
            iM11098G2 = iM11098G4 + AbstractC2134qa.m11098G(iM10073b) + iM10073b;
        } else {
            int iZza2 = ((InterfaceC2296za) entry.getKey()).zza();
            int iM11098G5 = AbstractC2134qa.m11098G(8);
            i10 = iM11098G5 + iM11098G5;
            iM11098G = AbstractC2134qa.m11098G(16) + AbstractC2134qa.m11098G(iZza2);
            iM11098G2 = AbstractC2134qa.m11098G(24) + AbstractC2134qa.m11101c((InterfaceC2172sc) value);
        }
        return i10 + iM11098G + iM11098G2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[RETURN] */
    /* JADX INFO: renamed from: n */
    public static final void m10028n(InterfaceC2296za interfaceC2296za, Object obj) {
        boolean z10;
        interfaceC2296za.zzb();
        Charset charset = C2207ub.f8933a;
        obj.getClass();
        EnumC1839ae enumC1839ae = EnumC1839ae.f8269c;
        EnumC1858be enumC1858be = EnumC1858be.INT;
        switch (r0.m10036a()) {
            case INT:
                z10 = obj instanceof Integer;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            case LONG:
                z10 = obj instanceof Long;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            case FLOAT:
                z10 = obj instanceof Float;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            case DOUBLE:
                z10 = obj instanceof Double;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            case BOOLEAN:
                z10 = obj instanceof Boolean;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            case STRING:
                z10 = obj instanceof String;
                if (z10) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof AbstractC2043la) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof InterfaceC2099ob)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof InterfaceC2172sc) || (obj instanceof C1837ac)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(interfaceC2296za.zza()), interfaceC2296za.zzb().m10036a(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10029b() {
        if (this.f8264b) {
            return;
        }
        C2046ld c2046ld = this.f8263a;
        int iM10913c = c2046ld.m10913c();
        for (int i10 = 0; i10 < iM10913c; i10++) {
            Object value = c2046ld.m10914d(i10).getValue();
            if (value instanceof AbstractC2025kb) {
                ((AbstractC2025kb) value).m10786o();
            }
        }
        Iterator it = c2046ld.m10915e().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof AbstractC2025kb) {
                ((AbstractC2025kb) value2).m10786o();
            }
        }
        c2046ld.mo10652a();
        this.f8264b = true;
    }

    /* JADX INFO: renamed from: c */
    public final Iterator m10030c() {
        C2046ld c2046ld = this.f8263a;
        if (c2046ld.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f8265c ? new C2297zb(c2046ld.entrySet().iterator()) : c2046ld.entrySet().iterator();
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C1836ab c1836ab = new C1836ab();
        C2046ld c2046ld = this.f8263a;
        int iM10913c = c2046ld.m10913c();
        for (int i10 = 0; i10 < iM10913c; i10++) {
            Map.Entry entryM10914d = c2046ld.m10914d(i10);
            c1836ab.m10031d((InterfaceC2296za) ((C1990id) entryM10914d).m10674a(), entryM10914d.getValue());
        }
        for (Map.Entry entry : c2046ld.m10915e()) {
            c1836ab.m10031d((InterfaceC2296za) entry.getKey(), entry.getValue());
        }
        c1836ab.f8265c = this.f8265c;
        return c1836ab;
    }

    /* JADX INFO: renamed from: d */
    public final void m10031d(InterfaceC2296za interfaceC2296za, Object obj) {
        if (!interfaceC2296za.zzd()) {
            m10028n(interfaceC2296za, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                m10028n(interfaceC2296za, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof C1837ac) {
            this.f8265c = true;
        }
        this.f8263a.put(interfaceC2296za, obj);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10032e() {
        C2046ld c2046ld = this.f8263a;
        int iM10913c = c2046ld.m10913c();
        for (int i10 = 0; i10 < iM10913c; i10++) {
            if (!m10025k(c2046ld.m10914d(i10))) {
                return false;
            }
        }
        Iterator it = c2046ld.m10915e().iterator();
        while (it.hasNext()) {
            if (!m10025k((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1836ab) {
            return this.f8263a.equals(((C1836ab) obj).f8263a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final int m10033g() {
        C2046ld c2046ld = this.f8263a;
        int iM10913c = c2046ld.m10913c();
        int iM10027m = 0;
        for (int i10 = 0; i10 < iM10913c; i10++) {
            iM10027m += m10027m(c2046ld.m10914d(i10));
        }
        Iterator it = c2046ld.m10915e().iterator();
        while (it.hasNext()) {
            iM10027m += m10027m((Map.Entry) it.next());
        }
        return iM10027m;
    }

    public final int hashCode() {
        return this.f8263a.hashCode();
    }

    public C1836ab(boolean z10) {
        m10029b();
        m10029b();
    }
}
