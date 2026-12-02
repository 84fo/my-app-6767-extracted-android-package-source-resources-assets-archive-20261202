package com.roblox.engine.jni.autovalue;

import android.app.Activity;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.engine.jni.model.PlatformParams;

/* JADX INFO: loaded from: classes2.dex */
public abstract class StartGameParams {
    private static final String TAG = "StartGameParams";

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.StartGameParams$a */
    public static abstract class AbstractC3109a {
        /* JADX INFO: renamed from: a */
        public abstract StartGameParams mo16265a();

        /* JADX INFO: renamed from: b */
        public final StartGameParams m16293b() {
            return mo16265a();
        }

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3109a mo16266c(String str);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3109a mo16267d(String str);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3109a mo16268e(long j10);

        /* JADX INFO: renamed from: f */
        public abstract AbstractC3109a mo16269f(DeviceParams deviceParams);

        /* JADX INFO: renamed from: g */
        public abstract AbstractC3109a mo16270g(String str);

        /* JADX INFO: renamed from: h */
        public abstract AbstractC3109a mo16271h(String str);

        /* JADX INFO: renamed from: i */
        public abstract AbstractC3109a mo16272i(String str);

        /* JADX INFO: renamed from: j */
        public abstract AbstractC3109a mo16273j(String str);

        /* JADX INFO: renamed from: k */
        public abstract AbstractC3109a mo16274k(boolean z10);

        /* JADX INFO: renamed from: l */
        public abstract AbstractC3109a mo16275l(String str);

        /* JADX INFO: renamed from: m */
        public abstract AbstractC3109a mo16276m(String str);

        /* JADX INFO: renamed from: n */
        public abstract AbstractC3109a mo16277n(String str);

        /* JADX INFO: renamed from: o */
        public abstract AbstractC3109a mo16278o(int i10);

        /* JADX INFO: renamed from: p */
        public abstract AbstractC3109a mo16279p(String str);

        /* JADX INFO: renamed from: q */
        public abstract AbstractC3109a mo16280q(String str);

        /* JADX INFO: renamed from: r */
        public abstract AbstractC3109a mo16281r(long j10);

        /* JADX INFO: renamed from: s */
        public abstract AbstractC3109a mo16282s(PlatformParams platformParams);

        /* JADX INFO: renamed from: t */
        public abstract AbstractC3109a mo16283t(String str);

        /* JADX INFO: renamed from: u */
        public abstract AbstractC3109a mo16284u(long j10);

        /* JADX INFO: renamed from: v */
        public abstract AbstractC3109a mo16285v(String str);

        /* JADX INFO: renamed from: w */
        public abstract AbstractC3109a mo16286w(Surface surface);

        /* JADX INFO: renamed from: x */
        public abstract AbstractC3109a mo16287x(long j10);

        /* JADX INFO: renamed from: y */
        public abstract AbstractC3109a mo16288y(String str);

        /* JADX INFO: renamed from: z */
        public abstract AbstractC3109a mo16289z(Activity activity);
    }

    public static AbstractC3109a builder() {
        return new AutoValue_StartGameParams.C3099a().mo16279p(BuildConfig.FLAVOR).mo16273j(BuildConfig.FLAVOR).mo16270g(BuildConfig.FLAVOR).mo16280q(BuildConfig.FLAVOR).mo16285v(BuildConfig.FLAVOR).mo16267d(BuildConfig.FLAVOR).mo16276m(BuildConfig.FLAVOR).mo16277n(BuildConfig.FLAVOR).mo16275l(BuildConfig.FLAVOR).mo16284u(0L).mo16272i(BuildConfig.FLAVOR);
    }

    public abstract String accessCode();

    public abstract String callId();

    public abstract long conversationId();

    public abstract DeviceParams deviceParams();

    public abstract String eventId();

    public abstract String gameId();

    public abstract String gameIdToExclude();

    public abstract String gameJoinContext();

    public abstract boolean isUnder13();

    public abstract String isoContext();

    public abstract String joinAttemptId();

    public abstract String joinAttemptOrigin();

    public abstract int joinRequestType();

    public abstract String launchData();

    public abstract String linkCode();

    public abstract long placeId();

    public abstract PlatformParams platformParams();

    public abstract String referralPage();

    public abstract long referredByPlayerId();

    public abstract String reservedServerAccessCode();

    public abstract Surface surface();

    public abstract long userId();

    public abstract String username();

    public abstract Activity vrContext();
}
