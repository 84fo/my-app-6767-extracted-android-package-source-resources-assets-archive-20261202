package p331ob;

import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: ob.v8 */
/* JADX INFO: loaded from: classes.dex */
public final class C9564v8 {

    /* JADX INFO: renamed from: c */
    public static final C9564v8 f36018c = new C9564v8(null, null, 100);

    /* JADX INFO: renamed from: a */
    public final EnumMap f36019a;

    /* JADX INFO: renamed from: b */
    public final int f36020b;

    public C9564v8(Boolean bool, Boolean bool2, int i10) {
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        this.f36019a = enumMap;
        enumMap.put(EnumC9548u8.AD_STORAGE, m38222h(null));
        enumMap.put(EnumC9548u8.ANALYTICS_STORAGE, m38222h(null));
        this.f36020b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C9564v8 m38217a(EnumC9516s8 enumC9516s8, EnumC9516s8 enumC9516s9, int i10) {
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        enumMap.put(EnumC9548u8.AD_STORAGE, enumC9516s8);
        enumMap.put(EnumC9548u8.ANALYTICS_STORAGE, enumC9516s9);
        return new C9564v8(enumMap, -10);
    }

    /* JADX INFO: renamed from: d */
    public static String m38218d(int i10) {
        if (i10 == -30) {
            return "TCF";
        }
        if (i10 == -20) {
            return "API";
        }
        if (i10 == -10) {
            return "MANIFEST";
        }
        if (i10 == 0) {
            return "1P_API";
        }
        if (i10 == 30) {
            return "1P_INIT";
        }
        if (i10 != 90) {
            return i10 != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    /* JADX INFO: renamed from: e */
    public static C9564v8 m38219e(Bundle bundle, int i10) {
        if (bundle == null) {
            return new C9564v8(null, null, i10);
        }
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.STORAGE.m38190b()) {
            enumMap.put(enumC9548u8, m38221g(bundle.getString(enumC9548u8.f35992a)));
        }
        return new C9564v8(enumMap, i10);
    }

    /* JADX INFO: renamed from: f */
    public static C9564v8 m38220f(String str, int i10) {
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        EnumC9548u8[] enumC9548u8ArrM38189a = EnumC9532t8.STORAGE.m38189a();
        for (int i11 = 0; i11 < enumC9548u8ArrM38189a.length; i11++) {
            String str2 = str == null ? BuildConfig.FLAVOR : str;
            EnumC9548u8 enumC9548u8 = enumC9548u8ArrM38189a[i11];
            int i12 = i11 + 2;
            if (i12 < str2.length()) {
                enumMap.put(enumC9548u8, m38224j(str2.charAt(i12)));
            } else {
                enumMap.put(enumC9548u8, EnumC9516s8.UNINITIALIZED);
            }
        }
        return new C9564v8(enumMap, i10);
    }

    /* JADX INFO: renamed from: g */
    public static EnumC9516s8 m38221g(String str) {
        if (str == null) {
            return EnumC9516s8.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return EnumC9516s8.GRANTED;
        }
        return str.equals("denied") ? EnumC9516s8.DENIED : EnumC9516s8.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: h */
    public static EnumC9516s8 m38222h(Boolean bool) {
        if (bool == null) {
            return EnumC9516s8.UNINITIALIZED;
        }
        return bool.booleanValue() ? EnumC9516s8.GRANTED : EnumC9516s8.DENIED;
    }

    /* JADX INFO: renamed from: i */
    public static String m38223i(EnumC9516s8 enumC9516s8) {
        int iOrdinal = enumC9516s8.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    /* JADX INFO: renamed from: j */
    public static EnumC9516s8 m38224j(char c10) {
        if (c10 == '+') {
            return EnumC9516s8.POLICY;
        }
        if (c10 != '0') {
            return c10 != '1' ? EnumC9516s8.UNINITIALIZED : EnumC9516s8.GRANTED;
        }
        return EnumC9516s8.DENIED;
    }

    /* JADX INFO: renamed from: m */
    public static char m38225m(EnumC9516s8 enumC9516s8) {
        if (enumC9516s8 == null) {
            return '-';
        }
        int iOrdinal = enumC9516s8.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    /* JADX INFO: renamed from: u */
    public static boolean m38226u(int i10, int i11) {
        int i12 = -30;
        if (i10 == -20) {
            if (i11 == -30) {
                return true;
            }
            i10 = -20;
        }
        if (i10 != -30) {
            i12 = i10;
        } else if (i11 == -20) {
            return true;
        }
        return i12 == i11 || i10 < i11;
    }

    /* JADX INFO: renamed from: b */
    public final int m38227b() {
        return this.f36020b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m38228c() {
        Iterator it = this.f36019a.values().iterator();
        while (it.hasNext()) {
            if (((EnumC9516s8) it.next()) != EnumC9516s8.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9564v8)) {
            return false;
        }
        C9564v8 c9564v8 = (C9564v8) obj;
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.STORAGE.m38190b()) {
            if (this.f36019a.get(enumC9548u8) != c9564v8.f36019a.get(enumC9548u8)) {
                return false;
            }
        }
        return this.f36020b == c9564v8.f36020b;
    }

    public final int hashCode() {
        Iterator it = this.f36019a.values().iterator();
        int iHashCode = this.f36020b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((EnumC9516s8) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX INFO: renamed from: k */
    public final String m38229k() {
        int iOrdinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.STORAGE.m38189a()) {
            EnumC9516s8 enumC9516s8 = (EnumC9516s8) this.f36019a.get(enumC9548u8);
            char c10 = '-';
            if (enumC9516s8 != null && (iOrdinal = enumC9516s8.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c10 = '1';
                } else if (iOrdinal == 2) {
                    c10 = '0';
                } else if (iOrdinal == 3) {
                    c10 = '1';
                }
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: l */
    public final String m38230l() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.STORAGE.m38189a()) {
            sb2.append(m38225m((EnumC9516s8) this.f36019a.get(enumC9548u8)));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: n */
    public final Bundle m38231n() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f36019a.entrySet()) {
            String strM38223i = m38223i((EnumC9516s8) entry.getValue());
            if (strM38223i != null) {
                bundle.putString(((EnumC9548u8) entry.getKey()).f35992a, strM38223i);
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m38232o(EnumC9548u8 enumC9548u8) {
        return ((EnumC9516s8) this.f36019a.get(enumC9548u8)) != EnumC9516s8.DENIED;
    }

    /* JADX INFO: renamed from: p */
    public final EnumC9516s8 m38233p() {
        EnumC9516s8 enumC9516s8 = (EnumC9516s8) this.f36019a.get(EnumC9548u8.AD_STORAGE);
        return enumC9516s8 == null ? EnumC9516s8.UNINITIALIZED : enumC9516s8;
    }

    /* JADX INFO: renamed from: q */
    public final EnumC9516s8 m38234q() {
        EnumC9516s8 enumC9516s8 = (EnumC9516s8) this.f36019a.get(EnumC9548u8.ANALYTICS_STORAGE);
        return enumC9516s8 == null ? EnumC9516s8.UNINITIALIZED : enumC9516s8;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m38235r(C9564v8 c9564v8) {
        EnumMap enumMap = this.f36019a;
        for (EnumC9548u8 enumC9548u8 : (EnumC9548u8[]) enumMap.keySet().toArray(new EnumC9548u8[0])) {
            EnumC9516s8 enumC9516s8 = (EnumC9516s8) enumMap.get(enumC9548u8);
            EnumC9516s8 enumC9516s9 = (EnumC9516s8) c9564v8.f36019a.get(enumC9548u8);
            EnumC9516s8 enumC9516s10 = EnumC9516s8.DENIED;
            if (enumC9516s8 == enumC9516s10 && enumC9516s9 != enumC9516s10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX INFO: renamed from: s */
    public final C9564v8 m38236s(C9564v8 c9564v8) {
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.STORAGE.m38190b()) {
            EnumC9516s8 enumC9516s8 = (EnumC9516s8) this.f36019a.get(enumC9548u8);
            EnumC9516s8 enumC9516s9 = (EnumC9516s8) c9564v8.f36019a.get(enumC9548u8);
            if (enumC9516s8 == null) {
                enumC9516s8 = enumC9516s9;
            } else if (enumC9516s9 != null) {
                EnumC9516s8 enumC9516s10 = EnumC9516s8.UNINITIALIZED;
                if (enumC9516s8 == enumC9516s10) {
                    enumC9516s8 = enumC9516s9;
                } else if (enumC9516s9 != enumC9516s10) {
                    EnumC9516s8 enumC9516s11 = EnumC9516s8.POLICY;
                    if (enumC9516s8 == enumC9516s11) {
                        enumC9516s8 = enumC9516s9;
                    } else if (enumC9516s9 != enumC9516s11) {
                        EnumC9516s8 enumC9516s12 = EnumC9516s8.DENIED;
                        enumC9516s8 = (enumC9516s8 == enumC9516s12 || enumC9516s9 == enumC9516s12) ? enumC9516s12 : EnumC9516s8.GRANTED;
                    }
                }
            }
            if (enumC9516s8 != null) {
                enumMap.put(enumC9548u8, enumC9516s8);
            }
        }
        return new C9564v8(enumMap, 100);
    }

    /* JADX INFO: renamed from: t */
    public final C9564v8 m38237t(C9564v8 c9564v8) {
        EnumMap enumMap = new EnumMap(EnumC9548u8.class);
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.STORAGE.m38190b()) {
            EnumC9516s8 enumC9516s8 = (EnumC9516s8) this.f36019a.get(enumC9548u8);
            if (enumC9516s8 == EnumC9516s8.UNINITIALIZED) {
                enumC9516s8 = (EnumC9516s8) c9564v8.f36019a.get(enumC9548u8);
            }
            if (enumC9516s8 != null) {
                enumMap.put(enumC9548u8, enumC9516s8);
            }
        }
        return new C9564v8(enumMap, this.f36020b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(m38218d(this.f36020b));
        for (EnumC9548u8 enumC9548u8 : EnumC9532t8.STORAGE.m38190b()) {
            sb2.append(",");
            sb2.append(enumC9548u8.f35992a);
            sb2.append("=");
            EnumC9516s8 enumC9516s8 = (EnumC9516s8) this.f36019a.get(enumC9548u8);
            if (enumC9516s8 == null) {
                enumC9516s8 = EnumC9516s8.UNINITIALIZED;
            }
            sb2.append(enumC9516s8);
        }
        return sb2.toString();
    }

    public C9564v8(EnumMap enumMap, int i10) {
        EnumMap enumMap2 = new EnumMap(EnumC9548u8.class);
        this.f36019a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f36020b = i10;
    }
}
