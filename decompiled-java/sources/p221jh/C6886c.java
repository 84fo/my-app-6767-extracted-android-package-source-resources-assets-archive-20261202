package p221jh;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.util.Pair;
import bh.C1250b1;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.JNIAAssetManagerSetup;
import com.roblox.client.RobloxApplication;
import com.roblox.client.startup.C3054a;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEvent;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventData;
import com.roblox.universalapp.logging.LoggingProtocol;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p047ce.AbstractC1543e;
import p047ce.C1539c;
import p047ce.C1541d;
import p047ce.InterfaceC1536b;
import p047ce.InterfaceC1545f;
import p144g0.C5542o0;
import p340ok.C9721q;

/* JADX INFO: renamed from: jh.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6886c {

    /* JADX INFO: renamed from: a */
    public static InterfaceC1536b f27121a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1545f f27122b = new InterfaceC1545f() { // from class: jh.a
        @Override // p558xd.InterfaceC12833a
        /* JADX INFO: renamed from: a */
        public final void mo636a(AbstractC1543e abstractC1543e) {
            C6886c.m28934a(abstractC1543e);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final SharedPreferences.OnSharedPreferenceChangeListener f27123c = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: jh.b
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            C6886c.m28935b(sharedPreferences, str);
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28934a(AbstractC1543e abstractC1543e) {
        switch (abstractC1543e.mo8298i()) {
            case 0:
                C9721q.m38948h("rbx.channel", "sStatus: UNKNOWN for module " + abstractC1543e.m8295f());
                m28940g("Unknown");
                break;
            case 1:
                C9721q.m38948h("rbx.channel", "sStatus: PENDING for module " + abstractC1543e.m8295f());
                m28940g("Pending");
                m28939f("start", abstractC1543e.m8295f());
                break;
            case 2:
                if (abstractC1543e.mo8299j() == 0) {
                    C9721q.m38947g("Downloading " + abstractC1543e.m8295f());
                } else {
                    C9721q.m38947g("Downloading " + abstractC1543e.m8295f() + ", " + ((abstractC1543e.mo8291a() * 100) / abstractC1543e.mo8299j()) + "%");
                }
                m28940g("Downloading");
                break;
            case 3:
                C9721q.m38948h("rbx.channel", "sStatus: DOWNLOADED for module " + abstractC1543e.m8295f());
                m28940g("Downloaded");
                m28939f("end", abstractC1543e.m8295f());
                break;
            case 4:
                C9721q.m38948h("rbx.channel", "Installing " + abstractC1543e.m8295f());
                m28940g("Installing");
                break;
            case 5:
                C9721q.m38948h("rbx.channel", "Installed " + abstractC1543e.m8295f());
                m28940g("Installed");
                JNIAAssetManagerSetup.m15162a(RobloxApplication.m15178f());
                break;
            case 6:
                C9721q.m38948h("rbx.channel", "sStatus: Failed for module " + abstractC1543e.m8295f());
                m28940g("Failed");
                break;
            case 7:
                C9721q.m38948h("rbx.channel", "sStatus: CANCELED for module " + abstractC1543e.m8295f());
                m28940g("Canceled");
                break;
            case 8:
                C9721q.m38948h("rbx.channel", "REQUIRES_USER_CONFIRMATION is unsupported " + abstractC1543e.m8295f());
                m28940g("Requires User Confirmation");
                break;
            case 9:
                C9721q.m38948h("rbx.channel", "sStatus: CANCELING for module " + abstractC1543e.m8295f());
                m28940g("Canceling");
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m28935b(SharedPreferences sharedPreferences, String str) {
        str.getClass();
        switch (str) {
            case "supportsAndroidBinaries":
                C9721q.m38948h("rbx.channel", "Supports ABC is " + sharedPreferences.getString("supportsAndroidBinaries", BuildConfig.FLAVOR).equals("true"));
                break;
            case "engine":
                C9721q.m38948h("rbx.channel", "Engine library name is " + sharedPreferences.getString("engine", BuildConfig.FLAVOR));
                break;
            case "moduleName":
                String string = sharedPreferences.getString("moduleName", BuildConfig.FLAVOR);
                if (!string.isEmpty()) {
                    C9721q.m38948h("rbx.channel", "ABC module name is " + string);
                    m28937d(string);
                    break;
                }
                break;
            default:
                if (str.equals("channel")) {
                    String string2 = sharedPreferences.getString("channel", BuildConfig.FLAVOR);
                    if (!string2.isEmpty() && string2.startsWith("zgooglebinary") && !f27121a.mo8271b().contains(string2)) {
                        f27121a.mo8273d(C1541d.m8282c().m8287a(string2).m8288b());
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m28936c(Context context) {
        InterfaceC1536b interfaceC1536bM8276a = C1539c.m8276a(context);
        f27121a = interfaceC1536bM8276a;
        interfaceC1536bM8276a.mo8272c(f27122b);
        SharedPreferences sharedPreferencesM6759U = C1250b1.m6759U(context);
        if (sharedPreferencesM6759U != null) {
            sharedPreferencesM6759U.registerOnSharedPreferenceChangeListener(f27123c);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m28937d(String str) {
        if (f27121a.mo8271b().contains(str)) {
            return;
        }
        f27121a.mo8273d(C1541d.m8282c().m8287a(str).m8288b());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m28938e(String str) {
        if (f27121a == null) {
            return false;
        }
        if (!C1336h.m7066a().mo7403v3() || !C1250b1.m6767Y()) {
            if (str.startsWith("zgooglebinary")) {
                return !f27121a.mo8271b().contains(str);
            }
            return false;
        }
        if (str.isEmpty()) {
            return false;
        }
        Set<String> setMo8271b = f27121a.mo8271b();
        String strM6737J = C1250b1.m6737J();
        if (strM6737J.isEmpty()) {
            C9721q.m38948h("rbx.channel", "ABC module name is empty");
            return false;
        }
        boolean z10 = !setMo8271b.contains(strM6737J);
        C9721q.m38948h("rbx.channel", "waiting for download: " + z10);
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public static void m28939f(String str, List<String> list) {
        if (C1336h.m7066a().mo7415x1()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(RobloxTelemetryEventConfig.POINTS_BACKEND);
            arrayList.add(RobloxTelemetryEventConfig.EVENT_INGEST_BACKEND);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new Pair("fingerprint", Build.FINGERPRINT));
            arrayList2.add(new Pair("phase", str));
            arrayList2.add(new Pair("module_names", String.join(",", list)));
            arrayList2.add(new Pair("elapsed_realtime_ms", String.valueOf(SystemClock.elapsedRealtime())));
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_OS_INFO);
            LoggingProtocol.m16517j(RobloxTelemetryEvent.builder().mo16245e(RobloxTelemetryEvent.ROBLOX_TELEMETRY_EVENT_TYPE).mo16243c(RobloxTelemetryEventConfig.builder().mo16247c(arrayList).mo16249e(0).mo16248d("android_binary_channel_download_timing").m16291b()).mo16244d(RobloxTelemetryEventData.builder().mo16252d(arrayList3).mo16251c(arrayList2).m16292b()).m16290b());
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m28940g(String str) {
        if (C1336h.m7066a().mo7233X5()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(RobloxTelemetryEventConfig.POINTS_BACKEND);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new Pair("fingerprint", Build.FINGERPRINT));
            arrayList2.add(new Pair("lib_status", str));
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_OS_INFO);
            LoggingProtocol.m16517j(RobloxTelemetryEvent.builder().mo16245e(RobloxTelemetryEvent.ROBLOX_TELEMETRY_EVENT_TYPE).mo16243c(RobloxTelemetryEventConfig.builder().mo16247c(arrayList).mo16249e(C1336h.m7066a().mo7116H()).mo16248d("android_binary_channel_gp").m16291b()).mo16244d(RobloxTelemetryEventData.builder().mo16252d(arrayList3).mo16251c(arrayList2).m16292b()).m16290b());
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m28941h(Context context) {
        if (!C1336h.m7066a().mo7403v3() || !C1250b1.m6767Y()) {
            String strM6763W = C1250b1.m6763W();
            Set<String> setMo8271b = f27121a.mo8271b();
            if (setMo8271b.contains(strM6763W)) {
                C3054a.m16075C(strM6763W);
            }
            ArrayList arrayList = new ArrayList();
            String strM6763W2 = C1250b1.m6763W();
            for (String str : setMo8271b) {
                if (!str.equalsIgnoreCase(strM6763W2) && str.startsWith("zgooglebinary")) {
                    arrayList.add(str);
                }
            }
            f27121a.mo8270a(arrayList);
            return;
        }
        String strM6737J = C1250b1.m6737J();
        if (strM6737J.isEmpty()) {
            return;
        }
        if (C1250b1.m6763W().isEmpty()) {
            List<String> listM25279a = C5542o0.m25279a(new Object[]{strM6737J});
            C9721q.m38948h("rbx.channel", "Uninstalling " + strM6737J);
            f27121a.mo8270a(listM25279a);
            C1250b1.m6812s(context);
            return;
        }
        if (!f27121a.mo8271b().contains(strM6737J)) {
            m28937d(strM6737J);
            return;
        }
        String strM6735I = C1250b1.m6735I();
        if (strM6735I.isEmpty()) {
            C9721q.m38948h("rbx.channel", "ABC library name is empty!");
            return;
        }
        C9721q.m38948h("rbx.channel", "Setting library name to " + strM6735I);
        C3054a.m16075C(strM6735I);
    }
}
