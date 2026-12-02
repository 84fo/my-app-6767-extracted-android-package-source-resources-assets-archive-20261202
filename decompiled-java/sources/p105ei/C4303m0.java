package p105ei;

import android.os.Bundle;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: ei.m0 */
/* JADX INFO: loaded from: classes2.dex */
public class C4303m0 {

    /* JADX INFO: renamed from: a */
    public int f17721a;

    /* JADX INFO: renamed from: b */
    public long f17722b;

    /* JADX INFO: renamed from: c */
    public long f17723c;

    /* JADX INFO: renamed from: d */
    public String f17724d;

    /* JADX INFO: renamed from: e */
    public String f17725e;

    /* JADX INFO: renamed from: f */
    public String f17726f;

    /* JADX INFO: renamed from: g */
    public long f17727g;

    /* JADX INFO: renamed from: h */
    public String f17728h;

    /* JADX INFO: renamed from: i */
    public String f17729i;

    /* JADX INFO: renamed from: j */
    public String f17730j;

    /* JADX INFO: renamed from: k */
    public String f17731k;

    /* JADX INFO: renamed from: l */
    public String f17732l;

    /* JADX INFO: renamed from: m */
    public String f17733m;

    /* JADX INFO: renamed from: n */
    public String f17734n;

    /* JADX INFO: renamed from: o */
    public String f17735o;

    /* JADX INFO: renamed from: p */
    public String f17736p;

    /* JADX INFO: renamed from: q */
    public long f17737q;

    /* JADX INFO: renamed from: r */
    public String f17738r;

    public C4303m0(Bundle bundle) {
        this.f17721a = 0;
        this.f17722b = 0L;
        this.f17723c = 0L;
        this.f17724d = BuildConfig.FLAVOR;
        this.f17725e = BuildConfig.FLAVOR;
        this.f17726f = BuildConfig.FLAVOR;
        this.f17727g = 0L;
        this.f17728h = BuildConfig.FLAVOR;
        this.f17729i = BuildConfig.FLAVOR;
        this.f17730j = BuildConfig.FLAVOR;
        this.f17731k = BuildConfig.FLAVOR;
        this.f17732l = BuildConfig.FLAVOR;
        this.f17733m = BuildConfig.FLAVOR;
        this.f17734n = BuildConfig.FLAVOR;
        this.f17735o = BuildConfig.FLAVOR;
        this.f17736p = BuildConfig.FLAVOR;
        this.f17737q = 0L;
        this.f17738r = BuildConfig.FLAVOR;
        this.f17723c = bundle.getLong("roblox_placeId", 0L);
        this.f17724d = bundle.getString("roblox_accessCode");
        this.f17725e = bundle.getString("roblox_linkCode");
        this.f17726f = bundle.getString("roblox_gameId");
        this.f17722b = bundle.getLong("roblox_userId", 0L);
        this.f17727g = bundle.getLong("roblox_conversationId", 0L);
        this.f17728h = bundle.getString("roblox_reservedServerAccessCode");
        this.f17729i = bundle.getString("roblox_callId");
        this.f17721a = bundle.getInt("roblox_joinRequestType", -1);
        this.f17730j = bundle.getString("roblox_referralPage");
        this.f17731k = bundle.getString("roblox_launchData");
        this.f17734n = bundle.getString("roblox_joinAttemptId");
        this.f17735o = bundle.getString("roblox_joinAttemptOrigin");
        this.f17736p = bundle.getString("roblox_isoContext");
        if (C1336h.m7066a().mo7275d3()) {
            this.f17737q = bundle.getLong("roblox_referredByPlayerId", 0L);
        }
        this.f17732l = bundle.getString("roblox_gameJoinContext");
        this.f17733m = bundle.getString("roblox_event_id");
        this.f17738r = bundle.getString("game_id_to_exclude");
    }
}
