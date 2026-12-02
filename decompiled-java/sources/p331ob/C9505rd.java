package p331ob;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import ke.AbstractC7148t;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.rd */
/* JADX INFO: loaded from: classes.dex */
public final class C9505rd {

    /* JADX INFO: renamed from: a */
    public final Map f35893a;

    public C9505rd(Map map) {
        HashMap map2 = new HashMap();
        this.f35893a = map2;
        map2.putAll(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final String m38163a() {
        StringBuilder sb2 = new StringBuilder();
        AbstractC7148t abstractC7148t = C9537td.f35966a;
        int size = abstractC7148t.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = (String) abstractC7148t.get(i10);
            Map map = this.f35893a;
            if (map.containsKey(str)) {
                if (sb2.length() > 0) {
                    sb2.append(";");
                }
                sb2.append(str);
                sb2.append("=");
                sb2.append((String) map.get(str));
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0071, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public final Bundle m38164b() {
        Map map;
        Bundle bundle;
        String str;
        String str2;
        C9260d5 c9260d5 = C9277e5.f35219a1;
        if (((Boolean) c9260d5.m37699b(null)).booleanValue()) {
            Map map2 = this.f35893a;
            if ("1".equals(map2.get("gdprApplies")) && "1".equals(map2.get("EnableAdvertiserConsentMode"))) {
                if (((Boolean) c9260d5.m37699b(null)).booleanValue()) {
                    return m38168f();
                }
                map = this.f35893a;
                if (map.get("Version") == null) {
                    return m38168f();
                }
                if (m38169g() >= 0) {
                    bundle = new Bundle();
                    String str3 = EnumC9548u8.AD_STORAGE.f35992a;
                    if (true != Objects.equals(map.get("AuthorizePurpose1"), "1")) {
                        str = "denied";
                    } else {
                        str = "granted";
                    }
                    bundle.putString(str3, str);
                    String str4 = EnumC9548u8.AD_PERSONALIZATION.f35992a;
                    if (Objects.equals(map.get("AuthorizePurpose3"), "1") || !Objects.equals(map.get("AuthorizePurpose4"), "1")) {
                        str2 = "denied";
                    } else {
                        str2 = "granted";
                    }
                    bundle.putString(str4, str2);
                    if (m38169g() >= 4) {
                        bundle.putString(EnumC9548u8.AD_USER_DATA.f35992a, (Objects.equals(map.get("AuthorizePurpose1"), "1") || !Objects.equals(map.get("AuthorizePurpose7"), "1")) ? "denied" : "granted");
                    }
                    return bundle;
                }
            }
        } else {
            Map map3 = this.f35893a;
            if ("1".equals(map3.get("GoogleConsent")) && "1".equals(map3.get("gdprApplies")) && "1".equals(map3.get("EnableAdvertiserConsentMode"))) {
                if (((Boolean) c9260d5.m37699b(null)).booleanValue()) {
                    return m38168f();
                }
                map = this.f35893a;
                if (map.get("Version") == null) {
                    return m38168f();
                }
                if (m38169g() >= 0) {
                    bundle = new Bundle();
                    String str5 = EnumC9548u8.AD_STORAGE.f35992a;
                    if (true != Objects.equals(map.get("AuthorizePurpose1"), "1")) {
                        str = "denied";
                    } else {
                        str = "granted";
                    }
                    bundle.putString(str5, str);
                    String str6 = EnumC9548u8.AD_PERSONALIZATION.f35992a;
                    if (Objects.equals(map.get("AuthorizePurpose3"), "1")) {
                        str2 = "denied";
                    } else {
                        str2 = "denied";
                    }
                    bundle.putString(str6, str2);
                    if (m38169g() >= 4) {
                        bundle.putString(EnumC9548u8.AD_USER_DATA.f35992a, (Objects.equals(map.get("AuthorizePurpose1"), "1") || !Objects.equals(map.get("AuthorizePurpose7"), "1")) ? "denied" : "granted");
                    }
                    return bundle;
                }
            }
        }
        return Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: c */
    public final String m38165c() {
        String str = (String) this.f35893a.get("PurposeDiagnostics");
        return TextUtils.isEmpty(str) ? "200000" : str;
    }

    /* JADX INFO: renamed from: d */
    public final String m38166d(C9505rd c9505rd) {
        Map map = c9505rd.f35893a;
        String str = (map.isEmpty() || ((String) map.get("Version")) != null) ? "0" : "1";
        Bundle bundleM38164b = m38164b();
        Bundle bundleM38164b2 = c9505rd.m38164b();
        return str.concat((bundleM38164b.size() == bundleM38164b2.size() && Objects.equals(bundleM38164b.getString("ad_storage"), bundleM38164b2.getString("ad_storage")) && Objects.equals(bundleM38164b.getString("ad_personalization"), bundleM38164b2.getString("ad_personalization")) && Objects.equals(bundleM38164b.getString("ad_user_data"), bundleM38164b2.getString("ad_user_data"))) ? "0" : "1");
    }

    /* JADX INFO: renamed from: e */
    public final String m38167e() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("1");
        int i10 = -1;
        try {
            String str = (String) this.f35893a.get("CmpSdkID");
            if (!TextUtils.isEmpty(str)) {
                i10 = Integer.parseInt(str);
            }
        } catch (NumberFormatException unused) {
        }
        if (i10 < 0 || i10 > 4095) {
            sb2.append("00");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i10 >> 6));
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i10 & 63));
        }
        int iM38169g = m38169g();
        if (iM38169g < 0 || iM38169g > 63) {
            sb2.append("0");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iM38169g));
        }
        C9177s.m37496a(true);
        Map map = this.f35893a;
        int i11 = true != "1".equals(map.get("gdprApplies")) ? 0 : 2;
        boolean zEquals = "1".equals(map.get("EnableAdvertiserConsentMode"));
        int i12 = i11 | 4;
        if (zEquals) {
            i12 = i11 | 12;
        }
        sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i12));
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9505rd) {
            return m38163a().equalsIgnoreCase(((C9505rd) obj).m38163a());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m38168f() {
        int iM38169g;
        Map map = this.f35893a;
        if ("1".equals(map.get("GoogleConsent")) && (iM38169g = m38169g()) >= 0) {
            String str = (String) map.get("PurposeConsents");
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                String str2 = "denied";
                if (str.length() > 0) {
                    bundle.putString(EnumC9548u8.AD_STORAGE.f35992a, str.charAt(0) == '1' ? "granted" : "denied");
                }
                if (str.length() > 3) {
                    bundle.putString(EnumC9548u8.AD_PERSONALIZATION.f35992a, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
                }
                if (str.length() > 6 && iM38169g >= 4) {
                    String str3 = EnumC9548u8.AD_USER_DATA.f35992a;
                    if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                        str2 = "granted";
                    }
                    bundle.putString(str3, str2);
                }
                return bundle;
            }
        }
        return Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: g */
    public final int m38169g() {
        try {
            String str = (String) this.f35893a.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final int hashCode() {
        return m38163a().hashCode();
    }

    public final String toString() {
        return m38163a();
    }
}
