package p331ob;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.measurement.EnumC2169s9;
import com.google.android.gms.internal.measurement.EnumC2187t9;
import java.util.Map;
import ke.AbstractC7148t;
import ke.AbstractC7150u;
import ke.AbstractC7154w;

/* JADX INFO: renamed from: ob.td */
/* JADX INFO: loaded from: classes.dex */
public final class C9537td {

    /* JADX INFO: renamed from: a */
    public static final AbstractC7148t f35966a = AbstractC7148t.m29848E("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    /* JADX INFO: renamed from: a */
    public static String m38191a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, BuildConfig.FLAVOR);
        } catch (ClassCastException unused) {
            return BuildConfig.FLAVOR;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m38192b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m38193c(EnumC2169s9 enumC2169s9, AbstractC7150u abstractC7150u, AbstractC7150u abstractC7150u2, AbstractC7154w abstractC7154w, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        int i15;
        int i16;
        AbstractC7154w abstractC7154w2;
        String str4;
        EnumC9521sd enumC9521sd;
        char c10;
        int iM38195e = m38195e(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (iM38195e > 0) {
            i16 = i12;
            if (i16 == 1) {
                i15 = i11;
                if (i15 != 1) {
                    i16 = 1;
                } else {
                    i15 = 1;
                    i16 = 1;
                }
            } else {
                i15 = i11;
            }
            cArr[iM38195e] = '2';
        } else {
            i15 = i11;
            i16 = i12;
        }
        if (m38199i(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i14, str, str2, str3, z10, z11, true) == EnumC2187t9.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c10 = '3';
        } else {
            int i17 = i14;
            if (enumC2169s9 == EnumC2169s9.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
                abstractC7154w2 = abstractC7154w;
                str4 = str;
                if (i17 == 1) {
                    if (abstractC7154w2.contains(str4)) {
                        if (iM38195e > 0 && cArr[iM38195e] != '2') {
                            cArr[iM38195e] = '1';
                        }
                        return true;
                    }
                    i17 = 1;
                }
            } else {
                abstractC7154w2 = abstractC7154w;
                str4 = str;
            }
            if (abstractC7150u.containsKey(enumC2169s9) && (enumC9521sd = (EnumC9521sd) abstractC7150u.get(enumC2169s9)) != null) {
                int iOrdinal = enumC9521sd.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return m38199i(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) == EnumC2187t9.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? m38198h(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) : m38197g(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                        }
                        if (iOrdinal == 3) {
                            return m38199i(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w2, cArr, i10, i15, i16, i13, i17, str4, str2, str3, z10, z11, true) == EnumC2187t9.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? m38197g(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) : m38198h(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                        }
                        c10 = '0';
                    } else if (m38199i(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) != EnumC2187t9.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                        return m38198h(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                    }
                } else if (m38199i(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true) != EnumC2187t9.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    return m38197g(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i15, i16, i13, i17, str, str2, str3, z10, z11, true);
                }
                c10 = '8';
            } else {
                c10 = '0';
            }
        }
        if (iM38195e <= 0 || cArr[iM38195e] == '2') {
            return false;
        }
        cArr[iM38195e] = c10;
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final Map m38194d(AbstractC7150u abstractC7150u, AbstractC7150u abstractC7150u2, AbstractC7154w abstractC7154w, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        if (!z12) {
            return AbstractC7150u.m29878i();
        }
        EnumC2169s9 enumC2169s9 = EnumC2169s9.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        EnumC2187t9 enumC2187t9 = (EnumC2187t9) abstractC7150u2.get(enumC2169s9);
        EnumC2169s9 enumC2169s10 = EnumC2169s9.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        EnumC2187t9 enumC2187t10 = (EnumC2187t9) abstractC7150u2.get(enumC2169s10);
        EnumC2169s9 enumC2169s11 = EnumC2169s9.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        EnumC2187t9 enumC2187t11 = (EnumC2187t9) abstractC7150u2.get(enumC2169s11);
        EnumC2169s9 enumC2169s12 = EnumC2169s9.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        EnumC2187t9 enumC2187t12 = (EnumC2187t9) abstractC7150u2.get(enumC2169s12);
        return AbstractC7150u.m29875a().mo29804f("Version", "2").mo29804f("VendorConsent", true != z10 ? "0" : "1").mo29804f("VendorLegitimateInterest", true != z11 ? "0" : "1").mo29804f("gdprApplies", i12 != 1 ? "0" : "1").mo29804f("EnableAdvertiserConsentMode", i11 != 1 ? "0" : "1").mo29804f("PolicyVersion", String.valueOf(i13)).mo29804f("CmpSdkID", String.valueOf(i10)).mo29804f("PurposeOneTreatment", i14 != 1 ? "0" : "1").mo29804f("PublisherCC", str).mo29804f("PublisherRestrictions1", String.valueOf(enumC2187t9 != null ? enumC2187t9.zza() : EnumC2187t9.PURPOSE_RESTRICTION_UNDEFINED.zza())).mo29804f("PublisherRestrictions3", String.valueOf(enumC2187t10 != null ? enumC2187t10.zza() : EnumC2187t9.PURPOSE_RESTRICTION_UNDEFINED.zza())).mo29804f("PublisherRestrictions4", String.valueOf(enumC2187t11 != null ? enumC2187t11.zza() : EnumC2187t9.PURPOSE_RESTRICTION_UNDEFINED.zza())).mo29804f("PublisherRestrictions7", String.valueOf(enumC2187t12 != null ? enumC2187t12.zza() : EnumC2187t9.PURPOSE_RESTRICTION_UNDEFINED.zza())).mo29807i(AbstractC7150u.m29881l("Purpose1", m38196f(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true), "Purpose3", m38196f(enumC2169s10, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true), "Purpose4", m38196f(enumC2169s11, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true), "Purpose7", m38196f(enumC2169s12, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true))).mo29807i(AbstractC7150u.m29882m("AuthorizePurpose1", true != m38193c(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : "1", "AuthorizePurpose3", true != m38193c(enumC2169s10, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : "1", "AuthorizePurpose4", true != m38193c(enumC2169s11, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : "1", "AuthorizePurpose7", true != m38193c(enumC2169s12, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true) ? "0" : "1", "PurposeDiagnostics", new String(cArr))).mo29803c();
    }

    /* JADX INFO: renamed from: e */
    public static final int m38195e(EnumC2169s9 enumC2169s9, AbstractC7150u abstractC7150u, AbstractC7150u abstractC7150u2, AbstractC7154w abstractC7154w, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        if (enumC2169s9 == EnumC2169s9.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (enumC2169s9 == EnumC2169s9.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (enumC2169s9 == EnumC2169s9.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return enumC2169s9 == EnumC2169s9.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    /* JADX INFO: renamed from: f */
    public static final String m38196f(EnumC2169s9 enumC2169s9, AbstractC7150u abstractC7150u, AbstractC7150u abstractC7150u2, AbstractC7154w abstractC7154w, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str2) || str2.length() < enumC2169s9.zza()) ? "0" : String.valueOf(str2.charAt(enumC2169s9.zza() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= enumC2169s9.zza()) {
            strValueOf = String.valueOf(str3.charAt(enumC2169s9.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m38197g(EnumC2169s9 enumC2169s9, AbstractC7150u abstractC7150u, AbstractC7150u abstractC7150u2, AbstractC7154w abstractC7154w, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        char c10;
        int iM38195e = m38195e(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (!z10) {
            c10 = '4';
        } else {
            if (str2.length() >= enumC2169s9.zza()) {
                char cCharAt = str2.charAt(enumC2169s9.zza() - 1);
                boolean z13 = cCharAt == '1';
                if (iM38195e > 0 && cArr[iM38195e] != '2') {
                    cArr[iM38195e] = cCharAt != '1' ? '6' : '1';
                }
                return z13;
            }
            c10 = '0';
        }
        if (iM38195e > 0 && cArr[iM38195e] != '2') {
            cArr[iM38195e] = c10;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m38198h(EnumC2169s9 enumC2169s9, AbstractC7150u abstractC7150u, AbstractC7150u abstractC7150u2, AbstractC7154w abstractC7154w, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        char c10;
        int iM38195e = m38195e(enumC2169s9, abstractC7150u, abstractC7150u2, abstractC7154w, cArr, i10, i11, i12, i13, i14, str, str2, str3, z10, z11, true);
        if (!z11) {
            c10 = '5';
        } else {
            if (str3.length() >= enumC2169s9.zza()) {
                char cCharAt = str3.charAt(enumC2169s9.zza() - 1);
                boolean z13 = cCharAt == '1';
                if (iM38195e > 0 && cArr[iM38195e] != '2') {
                    cArr[iM38195e] = cCharAt != '1' ? '7' : '1';
                }
                return z13;
            }
            c10 = '0';
        }
        if (iM38195e > 0 && cArr[iM38195e] != '2') {
            cArr[iM38195e] = c10;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final EnumC2187t9 m38199i(EnumC2169s9 enumC2169s9, AbstractC7150u abstractC7150u, AbstractC7150u abstractC7150u2, AbstractC7154w abstractC7154w, char[] cArr, int i10, int i11, int i12, int i13, int i14, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        return (EnumC2187t9) abstractC7150u2.getOrDefault(enumC2169s9, EnumC2187t9.PURPOSE_RESTRICTION_UNDEFINED);
    }
}
