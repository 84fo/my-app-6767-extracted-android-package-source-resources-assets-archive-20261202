package p200ik;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.system.OsConstants;
import android.util.Pair;
import bi.C1336h;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEvent;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventData;
import com.roblox.engine.jni.model.ApplicationExitInfoCpp;
import com.roblox.universalapp.logging.LoggingProtocol;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p165h6.C6123l;
import p340ok.C9721q;

/* JADX INFO: renamed from: ik.t2 */
/* JADX INFO: loaded from: classes2.dex */
public class C6598t2 {

    /* JADX INFO: renamed from: a */
    public static final String[] f25396a = {":isolate"};

    /* JADX INFO: renamed from: a */
    public static List<ApplicationExitInfoCpp> m27953a(Context context) {
        ActivityManager activityManager;
        if (Build.VERSION.SDK_INT >= 30 && (activityManager = (ActivityManager) context.getSystemService("activity")) != null) {
            List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, C1336h.m7066a().mo7255b());
            if (historicalProcessExitReasons.isEmpty()) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<ApplicationExitInfo> it = historicalProcessExitReasons.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo applicationExitInfoM26675a = C6123l.m26675a(it.next());
                if (!m27956d(applicationExitInfoM26675a).booleanValue()) {
                    int reason = applicationExitInfoM26675a.getReason();
                    int status = applicationExitInfoM26675a.getStatus();
                    String string = applicationExitInfoM26675a.toString();
                    String strM27954b = m27954b(string, "reason");
                    String strM27954b2 = m27954b(string, "subreason");
                    if (!strM27954b.equals("APPLICATION EXIT INFO FORMAT CHANGED") && !ActivityManager.isLowMemoryKillReportSupported() && reason == 2 && status == OsConstants.SIGKILL) {
                        strM27954b2 = "LOW_MEMORY";
                    }
                    arrayList.add(new ApplicationExitInfoCpp(applicationExitInfoM26675a.getPid(), status, applicationExitInfoM26675a.getTimestamp(), strM27954b, strM27954b2, applicationExitInfoM26675a.getDescription(), applicationExitInfoM26675a.getPss(), applicationExitInfoM26675a.getRss(), applicationExitInfoM26675a.getImportance()));
                }
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: b */
    public static String m27954b(String str, String str2) {
        String strSubstring;
        int iIndexOf;
        if (!str2.equals("reason") && !str2.equals("subreason")) {
            return "INVALID USE OF FUNCTION";
        }
        int iIndexOf2 = str.indexOf(str2 + "=");
        if (iIndexOf2 == -1 || (iIndexOf = (strSubstring = str.substring(iIndexOf2)).indexOf(") ")) == -1) {
            return "APPLICATION EXIT INFO FORMAT CHANGED";
        }
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        return strSubstring2.indexOf(40) != -1 ? strSubstring2.substring(strSubstring2.indexOf(40) + 1) : "APPLICATION EXIT INFO FORMAT CHANGED";
    }

    /* JADX INFO: renamed from: c */
    public static void m27955c(ApplicationExitInfo applicationExitInfo) {
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(RobloxTelemetryEventConfig.POINTS_BACKEND);
        arrayList.add(RobloxTelemetryEventConfig.EVENT_INGEST_BACKEND);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_OS_INFO);
        arrayList2.add(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_universe_ID);
        arrayList2.add(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_PLACE_ID);
        arrayList2.add(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_PLACE_SESSION_ID);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new Pair("description", applicationExitInfo.getDescription()));
        arrayList3.add(new Pair("importance", String.valueOf(applicationExitInfo.getImportance())));
        arrayList3.add(new Pair("processName", applicationExitInfo.getProcessName()));
        String string = applicationExitInfo.toString();
        String strM27954b = m27954b(string, "reason");
        String strM27954b2 = m27954b(string, "subreason");
        arrayList3.add(new Pair("reason", strM27954b));
        arrayList3.add(new Pair("subreason", strM27954b2));
        LoggingProtocol.m16517j(RobloxTelemetryEvent.builder().mo16245e(RobloxTelemetryEvent.ROBLOX_TELEMETRY_EVENT_TYPE).mo16243c(RobloxTelemetryEventConfig.builder().mo16247c(arrayList).mo16249e(C1336h.m7066a().mo7181Q1()).mo16248d("SkipInferredCrashEvent").m16291b()).mo16244d(RobloxTelemetryEventData.builder().mo16252d(arrayList2).mo16251c(arrayList3).m16292b()).m16290b());
    }

    /* JADX INFO: renamed from: d */
    public static Boolean m27956d(ApplicationExitInfo applicationExitInfo) {
        if (Build.VERSION.SDK_INT < 30) {
            return Boolean.FALSE;
        }
        for (String str : f25396a) {
            String processName = applicationExitInfo.getProcessName();
            if (processName.endsWith(str)) {
                C9721q.m38948h("PreviousExitReasonHelper", "Skipping reporting inferred crash for process name " + processName);
                m27955c(applicationExitInfo);
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}
