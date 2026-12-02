package p105ei;

import android.os.Bundle;
import androidx.annotation.NonNull;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: ei.k0 */
/* JADX INFO: loaded from: classes2.dex */
public class C4299k0 {

    /* JADX INFO: renamed from: a */
    public long f17697a = 0;

    /* JADX INFO: renamed from: b */
    public long f17698b = 0;

    /* JADX INFO: renamed from: c */
    public long f17699c = 0;

    /* JADX INFO: renamed from: d */
    public String f17700d = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: e */
    public String f17701e = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: f */
    public String f17702f = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: g */
    public String f17703g = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: h */
    public String f17704h = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: i */
    public String f17705i = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: j */
    public int f17706j = -1;

    /* JADX INFO: renamed from: k */
    public String f17707k = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: l */
    public String f17708l = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: m */
    public String f17709m = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: n */
    public String f17710n = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: o */
    public String f17711o = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: p */
    public String f17712p = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: q */
    public long f17713q = 0;

    /* JADX INFO: renamed from: r */
    public String f17714r = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: N */
    public static Bundle m21145N(Bundle bundle, C4299k0 c4299k0) {
        if (c4299k0 == null) {
            return null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("mPlaceId", c4299k0.m21175p());
        bundle.putLong("mUserId", c4299k0.m21180u());
        bundle.putLong("mConversationId", c4299k0.m21165f());
        bundle.putString("mAccessCode", c4299k0.m21163d());
        bundle.putString("mLinkCode", c4299k0.m21174o());
        bundle.putString("mGameId", c4299k0.m21167h());
        bundle.putInt("mRequestType", c4299k0.m21178s());
        bundle.putString("mReferralPage", c4299k0.m21176q());
        bundle.putString("mLaunchData", c4299k0.m21173n());
        bundle.putString("mJoinAttemptId", c4299k0.m21171l());
        bundle.putString("mJoinAttemptOrigin", c4299k0.m21172m());
        bundle.putString("mIsoContext", c4299k0.m21170k());
        if (C1336h.m7066a().mo7275d3()) {
            bundle.putLong("mReferredByPlayerId", c4299k0.m21177r());
        }
        if (C1336h.m7066a().mo7131J0()) {
            bundle.putString("mReservedServerAccessCode", c4299k0.m21179t());
            bundle.putString("mCallId", c4299k0.m21164e());
        }
        bundle.putString("mGameJoinContext", c4299k0.m21169j());
        bundle.putString("roblox_event_id", c4299k0.m21166g());
        if (C1336h.m7066a().mo7106F3()) {
            bundle.putString("game_id_to_exclude", c4299k0.m21168i());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: O */
    public static Bundle m21146O(C4299k0 c4299k0) {
        return m21145N(null, c4299k0);
    }

    /* JADX INFO: renamed from: a */
    public static C4299k0 m21147a(Long l10, Long l11, String str, String str2, String str3, String str4, String str5, Integer num, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Long l12, String str13) {
        int i10;
        C4299k0 c4299k0 = new C4299k0();
        long jLongValue = l10 != null ? l10.longValue() : -1L;
        long jLongValue2 = l11 != null ? l11.longValue() : -1L;
        long jLongValue3 = l12 != null ? l12.longValue() : -1L;
        if (jLongValue2 != -1) {
            c4299k0.m21162M(jLongValue2);
            if (jLongValue != -1) {
                c4299k0.m21157H(jLongValue);
            }
            i10 = 1;
        } else if (jLongValue != -1) {
            c4299k0.m21157H(jLongValue);
            if (str2 != null) {
                c4299k0.m21156G(str2);
            } else {
                if (str != null) {
                    c4299k0.m21181v(str);
                } else if (str3 != null) {
                    c4299k0.m21185z(str3);
                    i10 = 3;
                } else if (!C1336h.m7066a().mo7131J0() || str4 == null) {
                    i10 = 0;
                } else {
                    c4299k0.m21161L(str4);
                    i10 = 8;
                }
                if (C1336h.m7066a().mo7131J0() && str5 != null) {
                    c4299k0.m21182w(str5);
                }
            }
            i10 = 2;
            if (C1336h.m7066a().mo7131J0()) {
                c4299k0.m21182w(str5);
            }
        } else {
            i10 = -1;
        }
        if (num != null) {
            c4299k0.m21160K(num.intValue());
        } else {
            c4299k0.m21160K(i10);
        }
        if (str6 != null) {
            c4299k0.m21158I(str6);
        }
        if (str7 != null) {
            c4299k0.m21155F(str7);
        }
        if (C1336h.m7066a().mo7275d3() && jLongValue3 != -1) {
            c4299k0.m21159J(jLongValue3);
        }
        if (str8 != null) {
            c4299k0.m21151B(str8);
        }
        if (str9 != null) {
            c4299k0.m21184y(str9);
        }
        if (str10 != null) {
            c4299k0.m21153D(str10);
        }
        if (str11 != null) {
            c4299k0.m21154E(str11);
        }
        if (str12 != null) {
            c4299k0.m21152C(str12);
        }
        if (C1336h.m7066a().mo7106F3() && str13 != null) {
            c4299k0.m21150A(str13);
        }
        return c4299k0;
    }

    /* JADX INFO: renamed from: b */
    public static C4299k0 m21148b(Long l10, Long l11, String str, String str2, String str3) {
        C4299k0 c4299k0 = new C4299k0();
        long jLongValue = l10 != null ? l10.longValue() : -1L;
        long jLongValue2 = l11 != null ? l11.longValue() : -1L;
        if (jLongValue != -1 && jLongValue2 != -1) {
            c4299k0.m21183x(jLongValue2);
            c4299k0.m21157H(jLongValue);
            c4299k0.m21160K(6);
        }
        if (str != null) {
            c4299k0.m21158I(str);
        }
        if (str2 != null) {
            c4299k0.m21153D(str2);
        }
        if (str3 != null) {
            c4299k0.m21154E(str3);
        }
        return c4299k0;
    }

    /* JADX INFO: renamed from: c */
    public static C4299k0 m21149c(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C4299k0 c4299k0 = new C4299k0();
        c4299k0.m21157H(bundle.getLong("mPlaceId", 0L));
        c4299k0.m21162M(bundle.getLong("mUserId", 0L));
        c4299k0.m21183x(bundle.getLong("mConversationId", 0L));
        c4299k0.m21181v(bundle.getString("mAccessCode", BuildConfig.FLAVOR));
        c4299k0.m21156G(bundle.getString("mLinkCode", BuildConfig.FLAVOR));
        c4299k0.m21185z(bundle.getString("mGameId", BuildConfig.FLAVOR));
        c4299k0.m21160K(bundle.getInt("mRequestType", -1));
        c4299k0.m21158I(bundle.getString("mReferralPage", BuildConfig.FLAVOR));
        c4299k0.m21155F(bundle.getString("mLaunchData"));
        c4299k0.m21153D(bundle.getString("mJoinAttemptId", BuildConfig.FLAVOR));
        c4299k0.m21154E(bundle.getString("mJoinAttemptOrigin", BuildConfig.FLAVOR));
        c4299k0.m21152C(bundle.getString("mIsoContext", BuildConfig.FLAVOR));
        c4299k0.m21151B(bundle.getString("mGameJoinContext"));
        c4299k0.m21184y(bundle.getString("roblox_event_id"));
        if (C1336h.m7066a().mo7275d3()) {
            c4299k0.m21159J(bundle.getLong("mReferredByPlayerId", 0L));
        }
        if (C1336h.m7066a().mo7131J0()) {
            c4299k0.m21161L(bundle.getString("mReservedServerAccessCode", BuildConfig.FLAVOR));
            c4299k0.m21182w(bundle.getString("mCallId", BuildConfig.FLAVOR));
        }
        if (C1336h.m7066a().mo7106F3()) {
            c4299k0.m21150A(bundle.getString("game_id_to_exclude", BuildConfig.FLAVOR));
        }
        return c4299k0;
    }

    /* JADX INFO: renamed from: A */
    public void m21150A(String str) {
        this.f17714r = str;
    }

    /* JADX INFO: renamed from: B */
    public void m21151B(String str) {
        this.f17708l = str;
    }

    /* JADX INFO: renamed from: C */
    public void m21152C(@NonNull String str) {
        this.f17712p = str;
    }

    /* JADX INFO: renamed from: D */
    public void m21153D(String str) {
        this.f17710n = str;
    }

    /* JADX INFO: renamed from: E */
    public void m21154E(String str) {
        this.f17711o = str;
    }

    /* JADX INFO: renamed from: F */
    public void m21155F(String str) {
        this.f17707k = str;
    }

    /* JADX INFO: renamed from: G */
    public void m21156G(String str) {
        this.f17701e = str;
    }

    /* JADX INFO: renamed from: H */
    public void m21157H(long j10) {
        this.f17697a = j10;
    }

    /* JADX INFO: renamed from: I */
    public void m21158I(String str) {
        this.f17705i = str;
    }

    /* JADX INFO: renamed from: J */
    public void m21159J(long j10) {
        this.f17713q = j10;
    }

    /* JADX INFO: renamed from: K */
    public void m21160K(int i10) {
        this.f17706j = i10;
    }

    /* JADX INFO: renamed from: L */
    public void m21161L(String str) {
        this.f17703g = str;
    }

    /* JADX INFO: renamed from: M */
    public void m21162M(long j10) {
        this.f17698b = j10;
    }

    /* JADX INFO: renamed from: d */
    public String m21163d() {
        return this.f17700d;
    }

    /* JADX INFO: renamed from: e */
    public String m21164e() {
        return this.f17704h;
    }

    /* JADX INFO: renamed from: f */
    public long m21165f() {
        return this.f17699c;
    }

    /* JADX INFO: renamed from: g */
    public String m21166g() {
        return this.f17709m;
    }

    /* JADX INFO: renamed from: h */
    public String m21167h() {
        return this.f17702f;
    }

    /* JADX INFO: renamed from: i */
    public String m21168i() {
        return this.f17714r;
    }

    /* JADX INFO: renamed from: j */
    public String m21169j() {
        return this.f17708l;
    }

    /* JADX INFO: renamed from: k */
    public String m21170k() {
        return this.f17712p;
    }

    /* JADX INFO: renamed from: l */
    public String m21171l() {
        return this.f17710n;
    }

    /* JADX INFO: renamed from: m */
    public String m21172m() {
        return this.f17711o;
    }

    /* JADX INFO: renamed from: n */
    public String m21173n() {
        return this.f17707k;
    }

    /* JADX INFO: renamed from: o */
    public String m21174o() {
        return this.f17701e;
    }

    /* JADX INFO: renamed from: p */
    public long m21175p() {
        return this.f17697a;
    }

    /* JADX INFO: renamed from: q */
    public String m21176q() {
        return this.f17705i;
    }

    /* JADX INFO: renamed from: r */
    public long m21177r() {
        return this.f17713q;
    }

    /* JADX INFO: renamed from: s */
    public int m21178s() {
        return this.f17706j;
    }

    /* JADX INFO: renamed from: t */
    public String m21179t() {
        return this.f17703g;
    }

    public String toString() {
        return getClass().getSimpleName() + "{ placeId:" + this.f17697a + ", userId:" + this.f17698b + ", conversationId:" + this.f17699c + ", accessCode:" + this.f17700d + ", linkCode:" + this.f17701e + ", gameId:" + this.f17702f + ", reservedServerAccessCode:" + this.f17703g + ", callId:" + this.f17704h + ", reqType:" + this.f17706j + ", referralPage:" + this.f17705i + ", launchData:" + this.f17707k + ", gameJoinContext:" + this.f17708l + ", eventId:" + this.f17709m + ", joinAttemptId:" + this.f17710n + ", joinAttemptOrigin:" + this.f17711o + ", mIsoContext:" + this.f17712p + ", referredByPlayerId:" + this.f17713q + ", gameIdToExclude:" + this.f17714r + " }";
    }

    /* JADX INFO: renamed from: u */
    public long m21180u() {
        return this.f17698b;
    }

    /* JADX INFO: renamed from: v */
    public void m21181v(String str) {
        this.f17700d = str;
    }

    /* JADX INFO: renamed from: w */
    public void m21182w(String str) {
        this.f17704h = str;
    }

    /* JADX INFO: renamed from: x */
    public void m21183x(long j10) {
        this.f17699c = j10;
    }

    /* JADX INFO: renamed from: y */
    public void m21184y(String str) {
        this.f17709m = str;
    }

    /* JADX INFO: renamed from: z */
    public void m21185z(String str) {
        this.f17702f = str;
    }
}
