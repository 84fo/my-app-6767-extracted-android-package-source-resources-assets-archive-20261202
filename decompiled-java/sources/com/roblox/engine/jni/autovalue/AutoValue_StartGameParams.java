package com.roblox.engine.jni.autovalue;

import android.app.Activity;
import android.view.Surface;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.engine.jni.model.PlatformParams;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_StartGameParams extends StartGameParams {
    private final String accessCode;
    private final String callId;
    private final long conversationId;
    private final DeviceParams deviceParams;
    private final String eventId;
    private final String gameId;
    private final String gameIdToExclude;
    private final String gameJoinContext;
    private final boolean isUnder13;
    private final String isoContext;
    private final String joinAttemptId;
    private final String joinAttemptOrigin;
    private final int joinRequestType;
    private final String launchData;
    private final String linkCode;
    private final long placeId;
    private final PlatformParams platformParams;
    private final String referralPage;
    private final long referredByPlayerId;
    private final String reservedServerAccessCode;
    private final Surface surface;
    private final long userId;
    private final String username;
    private final Activity vrContext;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_StartGameParams$a */
    public static final class C3099a extends StartGameParams.AbstractC3109a {

        /* JADX INFO: renamed from: a */
        public Surface f12621a;

        /* JADX INFO: renamed from: b */
        public PlatformParams f12622b;

        /* JADX INFO: renamed from: c */
        public DeviceParams f12623c;

        /* JADX INFO: renamed from: d */
        public long f12624d;

        /* JADX INFO: renamed from: e */
        public long f12625e;

        /* JADX INFO: renamed from: f */
        public String f12626f;

        /* JADX INFO: renamed from: g */
        public String f12627g;

        /* JADX INFO: renamed from: h */
        public String f12628h;

        /* JADX INFO: renamed from: i */
        public boolean f12629i;

        /* JADX INFO: renamed from: j */
        public String f12630j;

        /* JADX INFO: renamed from: k */
        public long f12631k;

        /* JADX INFO: renamed from: l */
        public String f12632l;

        /* JADX INFO: renamed from: m */
        public String f12633m;

        /* JADX INFO: renamed from: n */
        public int f12634n;

        /* JADX INFO: renamed from: o */
        public String f12635o;

        /* JADX INFO: renamed from: p */
        public String f12636p;

        /* JADX INFO: renamed from: q */
        public String f12637q;

        /* JADX INFO: renamed from: r */
        public String f12638r;

        /* JADX INFO: renamed from: s */
        public String f12639s;

        /* JADX INFO: renamed from: t */
        public String f12640t;

        /* JADX INFO: renamed from: u */
        public String f12641u;

        /* JADX INFO: renamed from: v */
        public long f12642v;

        /* JADX INFO: renamed from: w */
        public String f12643w;

        /* JADX INFO: renamed from: x */
        public Activity f12644x;

        /* JADX INFO: renamed from: y */
        public byte f12645y;

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: a */
        public StartGameParams mo16265a() {
            Surface surface;
            PlatformParams platformParams;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            String str11;
            String str12;
            String str13;
            if (this.f12645y == 63 && (surface = this.f12621a) != null && (platformParams = this.f12622b) != null && (str = this.f12626f) != null && (str2 = this.f12627g) != null && (str3 = this.f12628h) != null && (str4 = this.f12630j) != null && (str5 = this.f12632l) != null && (str6 = this.f12633m) != null && (str7 = this.f12635o) != null && (str8 = this.f12636p) != null && (str9 = this.f12637q) != null && (str10 = this.f12638r) != null && (str11 = this.f12639s) != null && (str12 = this.f12640t) != null && (str13 = this.f12641u) != null) {
                return new AutoValue_StartGameParams(surface, platformParams, this.f12623c, this.f12624d, this.f12625e, str, str2, str3, this.f12629i, str4, this.f12631k, str5, str6, this.f12634n, str7, str8, str9, str10, str11, str12, str13, this.f12642v, this.f12643w, this.f12644x);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12621a == null) {
                sb2.append(" surface");
            }
            if (this.f12622b == null) {
                sb2.append(" platformParams");
            }
            if ((this.f12645y & 1) == 0) {
                sb2.append(" placeId");
            }
            if ((this.f12645y & 2) == 0) {
                sb2.append(" userId");
            }
            if (this.f12626f == null) {
                sb2.append(" accessCode");
            }
            if (this.f12627g == null) {
                sb2.append(" linkCode");
            }
            if (this.f12628h == null) {
                sb2.append(" gameId");
            }
            if ((this.f12645y & 4) == 0) {
                sb2.append(" isUnder13");
            }
            if (this.f12630j == null) {
                sb2.append(" username");
            }
            if ((this.f12645y & 8) == 0) {
                sb2.append(" conversationId");
            }
            if (this.f12632l == null) {
                sb2.append(" reservedServerAccessCode");
            }
            if (this.f12633m == null) {
                sb2.append(" callId");
            }
            if ((this.f12645y & 16) == 0) {
                sb2.append(" joinRequestType");
            }
            if (this.f12635o == null) {
                sb2.append(" referralPage");
            }
            if (this.f12636p == null) {
                sb2.append(" launchData");
            }
            if (this.f12637q == null) {
                sb2.append(" gameJoinContext");
            }
            if (this.f12638r == null) {
                sb2.append(" eventId");
            }
            if (this.f12639s == null) {
                sb2.append(" joinAttemptId");
            }
            if (this.f12640t == null) {
                sb2.append(" joinAttemptOrigin");
            }
            if (this.f12641u == null) {
                sb2.append(" isoContext");
            }
            if ((this.f12645y & 32) == 0) {
                sb2.append(" referredByPlayerId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: c */
        public StartGameParams.AbstractC3109a mo16266c(String str) {
            if (str == null) {
                throw new NullPointerException("Null accessCode");
            }
            this.f12626f = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: d */
        public StartGameParams.AbstractC3109a mo16267d(String str) {
            if (str == null) {
                throw new NullPointerException("Null callId");
            }
            this.f12633m = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: e */
        public StartGameParams.AbstractC3109a mo16268e(long j10) {
            this.f12631k = j10;
            this.f12645y = (byte) (this.f12645y | 8);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: f */
        public StartGameParams.AbstractC3109a mo16269f(DeviceParams deviceParams) {
            this.f12623c = deviceParams;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: g */
        public StartGameParams.AbstractC3109a mo16270g(String str) {
            if (str == null) {
                throw new NullPointerException("Null eventId");
            }
            this.f12638r = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: h */
        public StartGameParams.AbstractC3109a mo16271h(String str) {
            if (str == null) {
                throw new NullPointerException("Null gameId");
            }
            this.f12628h = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: i */
        public StartGameParams.AbstractC3109a mo16272i(String str) {
            this.f12643w = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: j */
        public StartGameParams.AbstractC3109a mo16273j(String str) {
            if (str == null) {
                throw new NullPointerException("Null gameJoinContext");
            }
            this.f12637q = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: k */
        public StartGameParams.AbstractC3109a mo16274k(boolean z10) {
            this.f12629i = z10;
            this.f12645y = (byte) (this.f12645y | 4);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: l */
        public StartGameParams.AbstractC3109a mo16275l(String str) {
            if (str == null) {
                throw new NullPointerException("Null isoContext");
            }
            this.f12641u = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: m */
        public StartGameParams.AbstractC3109a mo16276m(String str) {
            if (str == null) {
                throw new NullPointerException("Null joinAttemptId");
            }
            this.f12639s = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: n */
        public StartGameParams.AbstractC3109a mo16277n(String str) {
            if (str == null) {
                throw new NullPointerException("Null joinAttemptOrigin");
            }
            this.f12640t = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: o */
        public StartGameParams.AbstractC3109a mo16278o(int i10) {
            this.f12634n = i10;
            this.f12645y = (byte) (this.f12645y | 16);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: p */
        public StartGameParams.AbstractC3109a mo16279p(String str) {
            if (str == null) {
                throw new NullPointerException("Null launchData");
            }
            this.f12636p = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: q */
        public StartGameParams.AbstractC3109a mo16280q(String str) {
            if (str == null) {
                throw new NullPointerException("Null linkCode");
            }
            this.f12627g = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: r */
        public StartGameParams.AbstractC3109a mo16281r(long j10) {
            this.f12624d = j10;
            this.f12645y = (byte) (this.f12645y | 1);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: s */
        public StartGameParams.AbstractC3109a mo16282s(PlatformParams platformParams) {
            if (platformParams == null) {
                throw new NullPointerException("Null platformParams");
            }
            this.f12622b = platformParams;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: t */
        public StartGameParams.AbstractC3109a mo16283t(String str) {
            if (str == null) {
                throw new NullPointerException("Null referralPage");
            }
            this.f12635o = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: u */
        public StartGameParams.AbstractC3109a mo16284u(long j10) {
            this.f12642v = j10;
            this.f12645y = (byte) (this.f12645y | 32);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: v */
        public StartGameParams.AbstractC3109a mo16285v(String str) {
            if (str == null) {
                throw new NullPointerException("Null reservedServerAccessCode");
            }
            this.f12632l = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: w */
        public StartGameParams.AbstractC3109a mo16286w(Surface surface) {
            if (surface == null) {
                throw new NullPointerException("Null surface");
            }
            this.f12621a = surface;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: x */
        public StartGameParams.AbstractC3109a mo16287x(long j10) {
            this.f12625e = j10;
            this.f12645y = (byte) (this.f12645y | 2);
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: y */
        public StartGameParams.AbstractC3109a mo16288y(String str) {
            if (str == null) {
                throw new NullPointerException("Null username");
            }
            this.f12630j = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.StartGameParams.AbstractC3109a
        /* JADX INFO: renamed from: z */
        public StartGameParams.AbstractC3109a mo16289z(Activity activity) {
            this.f12644x = activity;
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String accessCode() {
        return this.accessCode;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String callId() {
        return this.callId;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public long conversationId() {
        return this.conversationId;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public DeviceParams deviceParams() {
        return this.deviceParams;
    }

    public boolean equals(Object obj) {
        DeviceParams deviceParams;
        String str;
        Activity activity;
        if (obj == this) {
            return true;
        }
        if (obj instanceof StartGameParams) {
            StartGameParams startGameParams = (StartGameParams) obj;
            if (this.surface.equals(startGameParams.surface()) && this.platformParams.equals(startGameParams.platformParams()) && ((deviceParams = this.deviceParams) != null ? deviceParams.equals(startGameParams.deviceParams()) : startGameParams.deviceParams() == null) && this.placeId == startGameParams.placeId() && this.userId == startGameParams.userId() && this.accessCode.equals(startGameParams.accessCode()) && this.linkCode.equals(startGameParams.linkCode()) && this.gameId.equals(startGameParams.gameId()) && this.isUnder13 == startGameParams.isUnder13() && this.username.equals(startGameParams.username()) && this.conversationId == startGameParams.conversationId() && this.reservedServerAccessCode.equals(startGameParams.reservedServerAccessCode()) && this.callId.equals(startGameParams.callId()) && this.joinRequestType == startGameParams.joinRequestType() && this.referralPage.equals(startGameParams.referralPage()) && this.launchData.equals(startGameParams.launchData()) && this.gameJoinContext.equals(startGameParams.gameJoinContext()) && this.eventId.equals(startGameParams.eventId()) && this.joinAttemptId.equals(startGameParams.joinAttemptId()) && this.joinAttemptOrigin.equals(startGameParams.joinAttemptOrigin()) && this.isoContext.equals(startGameParams.isoContext()) && this.referredByPlayerId == startGameParams.referredByPlayerId() && ((str = this.gameIdToExclude) != null ? str.equals(startGameParams.gameIdToExclude()) : startGameParams.gameIdToExclude() == null) && ((activity = this.vrContext) != null ? activity.equals(startGameParams.vrContext()) : startGameParams.vrContext() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String eventId() {
        return this.eventId;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String gameId() {
        return this.gameId;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String gameIdToExclude() {
        return this.gameIdToExclude;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String gameJoinContext() {
        return this.gameJoinContext;
    }

    public int hashCode() {
        int iHashCode = (((this.surface.hashCode() ^ 1000003) * 1000003) ^ this.platformParams.hashCode()) * 1000003;
        DeviceParams deviceParams = this.deviceParams;
        int iHashCode2 = deviceParams == null ? 0 : deviceParams.hashCode();
        long j10 = this.placeId;
        int i10 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.userId;
        int iHashCode3 = (((((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.accessCode.hashCode()) * 1000003) ^ this.linkCode.hashCode()) * 1000003) ^ this.gameId.hashCode()) * 1000003) ^ (this.isUnder13 ? 1231 : 1237)) * 1000003) ^ this.username.hashCode()) * 1000003;
        long j12 = this.conversationId;
        int iHashCode4 = (((((((((((((((((((((iHashCode3 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ this.reservedServerAccessCode.hashCode()) * 1000003) ^ this.callId.hashCode()) * 1000003) ^ this.joinRequestType) * 1000003) ^ this.referralPage.hashCode()) * 1000003) ^ this.launchData.hashCode()) * 1000003) ^ this.gameJoinContext.hashCode()) * 1000003) ^ this.eventId.hashCode()) * 1000003) ^ this.joinAttemptId.hashCode()) * 1000003) ^ this.joinAttemptOrigin.hashCode()) * 1000003) ^ this.isoContext.hashCode()) * 1000003;
        long j13 = this.referredByPlayerId;
        int i11 = (iHashCode4 ^ ((int) (j13 ^ (j13 >>> 32)))) * 1000003;
        String str = this.gameIdToExclude;
        int iHashCode5 = (i11 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        Activity activity = this.vrContext;
        return iHashCode5 ^ (activity != null ? activity.hashCode() : 0);
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public boolean isUnder13() {
        return this.isUnder13;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String isoContext() {
        return this.isoContext;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String joinAttemptId() {
        return this.joinAttemptId;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String joinAttemptOrigin() {
        return this.joinAttemptOrigin;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public int joinRequestType() {
        return this.joinRequestType;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String launchData() {
        return this.launchData;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String linkCode() {
        return this.linkCode;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public long placeId() {
        return this.placeId;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public PlatformParams platformParams() {
        return this.platformParams;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String referralPage() {
        return this.referralPage;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public long referredByPlayerId() {
        return this.referredByPlayerId;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String reservedServerAccessCode() {
        return this.reservedServerAccessCode;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public Surface surface() {
        return this.surface;
    }

    public String toString() {
        return "StartGameParams{surface=" + this.surface + ", platformParams=" + this.platformParams + ", deviceParams=" + this.deviceParams + ", placeId=" + this.placeId + ", userId=" + this.userId + ", accessCode=" + this.accessCode + ", linkCode=" + this.linkCode + ", gameId=" + this.gameId + ", isUnder13=" + this.isUnder13 + ", username=" + this.username + ", conversationId=" + this.conversationId + ", reservedServerAccessCode=" + this.reservedServerAccessCode + ", callId=" + this.callId + ", joinRequestType=" + this.joinRequestType + ", referralPage=" + this.referralPage + ", launchData=" + this.launchData + ", gameJoinContext=" + this.gameJoinContext + ", eventId=" + this.eventId + ", joinAttemptId=" + this.joinAttemptId + ", joinAttemptOrigin=" + this.joinAttemptOrigin + ", isoContext=" + this.isoContext + ", referredByPlayerId=" + this.referredByPlayerId + ", gameIdToExclude=" + this.gameIdToExclude + ", vrContext=" + this.vrContext + "}";
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public long userId() {
        return this.userId;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public String username() {
        return this.username;
    }

    @Override // com.roblox.engine.jni.autovalue.StartGameParams
    public Activity vrContext() {
        return this.vrContext;
    }

    private AutoValue_StartGameParams(Surface surface, PlatformParams platformParams, DeviceParams deviceParams, long j10, long j11, String str, String str2, String str3, boolean z10, String str4, long j12, String str5, String str6, int i10, String str7, String str8, String str9, String str10, String str11, String str12, String str13, long j13, String str14, Activity activity) {
        this.surface = surface;
        this.platformParams = platformParams;
        this.deviceParams = deviceParams;
        this.placeId = j10;
        this.userId = j11;
        this.accessCode = str;
        this.linkCode = str2;
        this.gameId = str3;
        this.isUnder13 = z10;
        this.username = str4;
        this.conversationId = j12;
        this.reservedServerAccessCode = str5;
        this.callId = str6;
        this.joinRequestType = i10;
        this.referralPage = str7;
        this.launchData = str8;
        this.gameJoinContext = str9;
        this.eventId = str10;
        this.joinAttemptId = str11;
        this.joinAttemptOrigin = str12;
        this.isoContext = str13;
        this.referredByPlayerId = j13;
        this.gameIdToExclude = str14;
        this.vrContext = activity;
    }
}
