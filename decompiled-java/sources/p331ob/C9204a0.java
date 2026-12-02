package p331ob;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: ob.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9204a0 {

    /* JADX INFO: renamed from: f */
    public static final C9204a0 f34977f = new C9204a0((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a */
    public final int f34978a;

    /* JADX INFO: renamed from: b */
    public final String f34979b;

    /* JADX INFO: renamed from: c */
    public final Boolean f34980c;

    /* JADX INFO: renamed from: d */
    public final String f34981d;

    /* JADX INFO: renamed from: e */
    public final EnumMap f34982e;

    public C9204a0(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        this.f34982e = enumMap;
        enumMap.put(EnumC9548u8.AD_USER_DATA, C9564v8.m38222h(bool));
        this.f34978a = i10;
        this.f34979b = m37561l();
        this.f34980c = bool2;
        this.f34981d = str;
    }

    /* JADX INFO: renamed from: a */
    public static C9204a0 m37550a(EnumC9516s8 enumC9516s8, int i10) {
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        enumMap.put(EnumC9548u8.AD_USER_DATA, enumC9516s8);
        return new C9204a0(enumMap, -10, (Boolean) null, (String) null);
    }

    /* JADX INFO: renamed from: g */
    public static C9204a0 m37551g(String str) {
        if (str == null || str.length() <= 0) {
            return f34977f;
        }
        String[] strArrSplit = str.split(":");
        int i10 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        EnumC9548u8[] enumC9548u8ArrM38189a = EnumC9532t8.DMA.m38189a();
        int length = enumC9548u8ArrM38189a.length;
        int i11 = 1;
        int i12 = 0;
        while (i12 < length) {
            enumMap.put(enumC9548u8ArrM38189a[i12], C9564v8.m38224j(strArrSplit[i11].charAt(0)));
            i12++;
            i11++;
        }
        return new C9204a0(enumMap, i10, (Boolean) null, (String) null);
    }

    /* JADX INFO: renamed from: h */
    public static C9204a0 m37552h(Bundle bundle, int i10) {
        if (bundle == null) {
            return new C9204a0((Boolean) null, i10, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.DMA.m38189a()) {
            enumMap.put(enumC9548u8, C9564v8.m38221g(bundle.getString(enumC9548u8.f35992a)));
        }
        return new C9204a0(enumMap, i10, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    /* JADX INFO: renamed from: i */
    public static Boolean m37553i(Bundle bundle) {
        EnumC9516s8 enumC9516s8M38221g;
        if (bundle == null || (enumC9516s8M38221g = C9564v8.m38221g(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int iOrdinal = enumC9516s8M38221g.ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: b */
    public final int m37554b() {
        return this.f34978a;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC9516s8 m37555c() {
        EnumC9516s8 enumC9516s8 = (EnumC9516s8) this.f34982e.get(EnumC9548u8.AD_USER_DATA);
        return enumC9516s8 == null ? EnumC9516s8.UNINITIALIZED : enumC9516s8;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m37556d() {
        Iterator it = this.f34982e.values().iterator();
        while (it.hasNext()) {
            if (((EnumC9516s8) it.next()) != EnumC9516s8.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final String m37557e() {
        return this.f34979b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9204a0)) {
            return false;
        }
        C9204a0 c9204a0 = (C9204a0) obj;
        if (this.f34979b.equalsIgnoreCase(c9204a0.f34979b) && Objects.equals(this.f34980c, c9204a0.f34980c)) {
            return Objects.equals(this.f34981d, c9204a0.f34981d);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m37558f() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f34982e.entrySet()) {
            String strM38223i = C9564v8.m38223i((EnumC9516s8) entry.getValue());
            if (strM38223i != null) {
                bundle.putString(((EnumC9548u8) entry.getKey()).f35992a, strM38223i);
            }
        }
        Boolean bool = this.f34980c;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.f34981d;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final int hashCode() {
        int i10;
        Boolean bool = this.f34980c;
        if (bool == null) {
            i10 = 3;
        } else {
            i10 = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.f34981d;
        return this.f34979b.hashCode() + (i10 * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    /* JADX INFO: renamed from: j */
    public final Boolean m37559j() {
        return this.f34980c;
    }

    /* JADX INFO: renamed from: k */
    public final String m37560k() {
        return this.f34981d;
    }

    /* JADX INFO: renamed from: l */
    public final String m37561l() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f34978a);
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.DMA.m38189a()) {
            sb2.append(":");
            sb2.append(C9564v8.m38225m((EnumC9516s8) this.f34982e.get(enumC9548u8)));
        }
        return sb2.toString();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(C9564v8.m38218d(this.f34978a));
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.DMA.m38189a()) {
            sb2.append(",");
            sb2.append(enumC9548u8.f35992a);
            sb2.append("=");
            EnumC9516s8 enumC9516s8 = (EnumC9516s8) this.f34982e.get(enumC9548u8);
            if (enumC9516s8 == null) {
                sb2.append("uninitialized");
            } else {
                int iOrdinal = enumC9516s8.ordinal();
                if (iOrdinal == 0) {
                    sb2.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb2.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb2.append("denied");
                } else if (iOrdinal == 3) {
                    sb2.append("granted");
                }
            }
        }
        Boolean bool = this.f34980c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f34981d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public C9204a0(EnumMap enumMap, int i10, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(EnumC9548u8.class);
        this.f34982e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f34978a = i10;
        this.f34979b = m37561l();
        this.f34980c = bool;
        this.f34981d = str;
    }
}
