package bh;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxWebActivity;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.engine.jni.NativeGLInterface;
import dj.C3861g;
import org.json.JSONObject;
import p105ei.C4299k0;
import p200ik.C6594s2;
import p340ok.C9710f;
import p340ok.C9721q;

/* JADX INFO: renamed from: bh.q */
/* JADX INFO: loaded from: classes2.dex */
public class C1299q {
    /* JADX INFO: renamed from: a */
    public static Intent m6864a(Activity activity, String str, String str2, boolean z10, boolean z11, boolean z12) {
        Intent intent = new Intent(activity, (Class<?>) RobloxWebActivity.class);
        intent.putExtra("URL_EXTRA", C9710f.m38919c(str));
        intent.putExtra("TITLE_EXTRA", str2);
        intent.putExtra("USE_GENERIC_WEB_FRAG_EXTRA", z10);
        intent.putExtra("SEND_DATA_MODEL_FOCUS_EVENTS_EXTRA", z11);
        intent.putExtra("HIDE_ACCESSORY_BUTTONS_EXTRA", z12);
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public static void m6865b(JSONObject jSONObject, Activity activity) {
        C4299k0 c4299k0M21147a;
        JSONObject jSONObjectM27951a = C6594s2.m27951a(jSONObject);
        if (jSONObjectM27951a != null) {
            long jOptLong = jSONObjectM27951a.optLong(PinShortcutHandler.EXTRA_PLACE_ID);
            long jOptLong2 = jSONObjectM27951a.optLong("userId");
            long jOptLong3 = jSONObjectM27951a.optLong("conversationId");
            String strOptString = jSONObjectM27951a.optString("gameInstanceId");
            String strOptString2 = jSONObjectM27951a.optString("reservedServerAccessCode");
            String strOptString3 = jSONObjectM27951a.optString("callId");
            String strOptString4 = jSONObjectM27951a.optString("referralPage");
            String strOptString5 = jSONObjectM27951a.optString("accessCode");
            String strOptString6 = jSONObjectM27951a.optString("linkCode");
            String strOptString7 = jSONObjectM27951a.optString("launchData");
            long jOptLong4 = C1336h.m7066a().mo7275d3() ? jSONObjectM27951a.optLong("referredByPlayerId") : 0L;
            String strOptString8 = jSONObjectM27951a.optString("eventId");
            String strOptString9 = jSONObjectM27951a.optString("gameJoinContext");
            String strOptString10 = jSONObjectM27951a.optString("joinAttemptId");
            String strOptString11 = jSONObjectM27951a.optString("joinAttemptOrigin");
            String strOptString12 = jSONObjectM27951a.optString("isoContext");
            String strOptString13 = C1336h.m7066a().mo7106F3() ? jSONObjectM27951a.optString("gameIdToExclude") : BuildConfig.FLAVOR;
            if (jOptLong > 0 && jOptLong3 > 0) {
                c4299k0M21147a = C4299k0.m21148b(Long.valueOf(jOptLong), Long.valueOf(jOptLong3), strOptString4, strOptString10, strOptString11);
            } else if (jOptLong > 0 || jOptLong2 > 0) {
                Long lValueOf = jOptLong == 0 ? null : Long.valueOf(jOptLong);
                Long lValueOf2 = jOptLong2 == 0 ? null : Long.valueOf(jOptLong2);
                if (TextUtils.isEmpty(strOptString5)) {
                    strOptString5 = null;
                }
                if (TextUtils.isEmpty(strOptString6)) {
                    strOptString6 = null;
                }
                String str = TextUtils.isEmpty(strOptString) ? null : strOptString;
                if (TextUtils.isEmpty(strOptString2)) {
                    strOptString2 = null;
                }
                if (TextUtils.isEmpty(strOptString3)) {
                    strOptString3 = null;
                }
                c4299k0M21147a = C4299k0.m21147a(lValueOf, lValueOf2, strOptString5, strOptString6, str, strOptString2, strOptString3, null, strOptString4, strOptString7, strOptString9, strOptString8, strOptString10, strOptString11, strOptString12, Long.valueOf(jOptLong4), strOptString13);
            } else {
                c4299k0M21147a = null;
            }
            if (c4299k0M21147a != null) {
                m6873j(c4299k0M21147a, activity);
                C3861g.m19667b().m19710j(activity);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6866c(C4299k0 c4299k0, Activity activity) {
        int iMyPid = Process.myPid();
        boolean zIsDebuggerConnected = Debug.isDebuggerConnected();
        if (c4299k0 != null) {
            long jM21175p = c4299k0.m21175p();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Launching PlaceId:");
            sb2.append(jM21175p);
            sb2.append(" Pid:");
            sb2.append(iMyPid);
            sb2.append(" Debugger:");
            sb2.append(zIsDebuggerConnected ? "attached" : PayloadNotificationChannel.SOUND_NONE);
            C9721q.m38948h("ActivityUtils", sb2.toString());
        }
        C1326z.m6945h().m6951f().m15629q(activity, c4299k0, 20104);
    }

    /* JADX INFO: renamed from: d */
    public static void m6867d(Activity activity, String str, boolean z10) {
        activity.startActivity(m6864a(activity, str, activity.getString(C1303r0.f5503w), true, z10, true));
        activity.overridePendingTransition(C1273h0.f5171b, R.anim.fade_out);
    }

    /* JADX INFO: renamed from: e */
    public static void m6868e(Activity activity, String str, int i10, boolean z10, boolean z11) {
        m6871h(activity, str, activity.getString(i10), z10, z11);
    }

    /* JADX INFO: renamed from: f */
    public static void m6869f(Activity activity, String str, String str2) {
        m6872i(activity, str, str2, false, false, false);
    }

    /* JADX INFO: renamed from: g */
    public static void m6870g(Activity activity, String str, String str2, String str3) {
        Intent intentM6864a = m6864a(activity, str, str2, true, true, true);
        if (str3 != null) {
            intentM6864a.putExtra("SEARCH_PARAMS", str3);
        }
        m6874k(activity, intentM6864a, true);
    }

    /* JADX INFO: renamed from: h */
    public static void m6871h(Activity activity, String str, String str2, boolean z10, boolean z11) {
        m6872i(activity, str, str2, z10, z11, false);
    }

    /* JADX INFO: renamed from: i */
    public static void m6872i(Activity activity, String str, String str2, boolean z10, boolean z11, boolean z12) {
        m6874k(activity, m6864a(activity, str, str2, z10, z11, z12), z10);
    }

    /* JADX INFO: renamed from: j */
    public static void m6873j(C4299k0 c4299k0, Activity activity) {
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        C1250b1.f5127v = true;
        C9721q.m38942b("GameLaunch", "startLaunchGame: activity=" + activity);
        m6866c(c4299k0, activity);
    }

    /* JADX INFO: renamed from: k */
    public static void m6874k(Activity activity, Intent intent, boolean z10) {
        activity.startActivityForResult(intent, 20110);
        if (z10 || NativeGLInterface.nativeUserGameSettingsGetReducedMotion()) {
            activity.overridePendingTransition(0, 0);
        } else {
            activity.overridePendingTransition(C1273h0.f5171b, R.anim.fade_out);
        }
    }
}
