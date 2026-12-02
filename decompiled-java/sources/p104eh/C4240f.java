package p104eh;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import backtraceio.library.events.OnBeforeSendEventListener;
import backtraceio.library.models.BacktraceData;
import backtraceio.library.models.BacktraceExceptionHandler;
import backtraceio.library.watchdog.BacktraceWatchdogTimeoutException;
import backtraceio.library.watchdog.OnApplicationNotRespondingEvent;
import bh.C1250b1;
import bh.C1326z;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryStandardizedField;
import dj.C3861g;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.UUID;
import java.util.function.Supplier;
import javax.net.ssl.SSLException;
import p135fn.C5266c;
import p239k6.C6983a;
import p239k6.C6984b;
import p311nk.C8770c;
import p331ob.C9634ze;
import p340ok.C9712h;
import p340ok.C9721q;
import p574xt.AbstractC12966a;

/* JADX INFO: renamed from: eh.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4240f {

    /* JADX INFO: renamed from: a */
    public volatile C6983a f17425a;

    /* JADX INFO: renamed from: b */
    public volatile int f17426b;

    /* JADX INFO: renamed from: c */
    public volatile int f17427c;

    /* JADX INFO: renamed from: d */
    public UUID f17428d;

    /* JADX INFO: renamed from: eh.f$a */
    public class a extends ArrayList<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f17429a;

        public a(String str) {
            this.f17429a = str;
            add(str);
        }
    }

    /* JADX INFO: renamed from: eh.f$b */
    public class b implements OnApplicationNotRespondingEvent {

        /* JADX INFO: renamed from: a */
        public final C6983a f17431a;

        public b(C6983a c6983a) {
            this.f17431a = c6983a;
        }

        /* JADX INFO: renamed from: a */
        public static String m20859a(boolean z10) {
            if (C1250b1.m6809q0()) {
                return z10 ? "Quest-Backtrace-ANRException-Sent" : "Quest-Backtrace-ANRException-NotSent";
            }
            return z10 ? "Android-Backtrace-ANRException-Sent" : "Android-Backtrace-ANRException-NotSent";
        }

        /* JADX INFO: renamed from: b */
        public final boolean m20860b() {
            int iRandom = (int) (Math.random() * 100.0d);
            C4240f.m20847b(C4240f.this);
            return iRandom < C4240f.this.f17427c;
        }

        /* JADX INFO: renamed from: c */
        public final void m20861c(boolean z10) {
            C3861g.m19667b().m19717q(m20859a(z10));
            if (C1250b1.m6787f0()) {
                return;
            }
            C3861g.m19667b().m19717q(m20859a(z10) + "-Channel-" + C1250b1.m6763W());
        }

        @Override // backtraceio.library.watchdog.OnApplicationNotRespondingEvent
        public void onEvent(BacktraceWatchdogTimeoutException backtraceWatchdogTimeoutException) {
            C9721q.m38942b("rbx.backtrace", "OnApplicationNotRespondingEvent()");
            try {
                String[] activeShaders = NativeGLInterface.getActiveShaders();
                if (activeShaders != null) {
                    for (int i10 = 0; i10 < activeShaders.length; i10++) {
                        String str = activeShaders[i10];
                        if (str != null && !str.isEmpty()) {
                            this.f17431a.getAttributes().put(String.format("GfxActiveShader%d", Integer.valueOf(i10)), activeShaders[i10]);
                        }
                    }
                }
            } catch (Throwable th2) {
                C9721q.m38951k("rbx.backtrace", "Skipping active shaders due to " + th2);
            }
            if (!m20860b()) {
                m20861c(false);
            } else {
                m20861c(true);
                this.f17431a.m29400g(backtraceWatchdogTimeoutException);
            }
        }
    }

    /* JADX INFO: renamed from: eh.f$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final C4240f f17433a = new C4240f();
    }

    /* JADX INFO: renamed from: eh.f$d */
    public static final class d extends AbstractC12966a {
    }

    /* JADX INFO: renamed from: eh.f$e */
    public class e implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a */
        public final Thread.UncaughtExceptionHandler f17434a = Thread.getDefaultUncaughtExceptionHandler();

        /* JADX INFO: renamed from: b */
        public final Thread.UncaughtExceptionHandler f17435b;

        public e(C6983a c6983a) {
            BacktraceExceptionHandler.enable(c6983a);
            this.f17435b = Thread.getDefaultUncaughtExceptionHandler();
        }

        /* JADX INFO: renamed from: a */
        public static String m20863a(boolean z10) {
            if (C1250b1.m6809q0()) {
                return z10 ? "Quest-Backtrace-UnhandledException-Sent" : "Quest-Backtrace-UnhandledException-NotSent";
            }
            return z10 ? "Android-Backtrace-UnhandledException-Sent" : "Android-Backtrace-UnhandledException-NotSent";
        }

        /* JADX INFO: renamed from: b */
        public final boolean m20864b(Throwable th2) {
            return this.f17435b != null && (th2 instanceof Exception);
        }

        /* JADX INFO: renamed from: c */
        public final boolean m20865c() {
            int iRandom = (int) (Math.random() * 100.0d);
            C4240f.m20847b(C4240f.this);
            return iRandom < C4240f.this.f17426b;
        }

        /* JADX INFO: renamed from: d */
        public final void m20866d(Throwable th2) {
            try {
                C5266c.m24376i(new C5266c.a("clientcrash", C9634ze.m38567a(new Object[]{TelemetryBackend.EVENT_INGEST})).m24377d(), new C5266c.b().mo24361b("crash_uploader", "backtrace_android_java").mo24361b("rbx_crash_reason", th2.getClass().getSimpleName()).mo24361b("ixp_enrolled_experiments", C4240f.m20852m(new C4234c())).mo24361b("rollout_flags_in_variant", C4240f.m20852m(new C4236d())).mo24361b("rollout_flags_in_control", C4240f.m20852m(new C4238e())).mo24367h(TelemetryStandardizedField.ADD_OS_INFO).m24388l());
            } catch (Throwable th3) {
                C9721q.m38951k("rbx.backtrace", "Failed to report client crash telemetry: " + th3);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m20867e(boolean z10) {
            C3861g.m19667b().m19717q(m20863a(z10));
        }

        /* JADX INFO: renamed from: f */
        public final boolean m20868f(Throwable th2) {
            String name = th2.getClass().getName();
            if (Build.VERSION.SDK_INT == 33 && "android.app.RemoteServiceException$CannotDeliverBroadcastException".equals(name)) {
                return true;
            }
            if (!(th2 instanceof RuntimeException)) {
                return false;
            }
            Throwable cause = ((RuntimeException) th2).getCause();
            return (cause instanceof SSLException) && "Unable to create application data".equals(((SSLException) cause).getMessage());
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th2) {
            if (m20868f(th2)) {
                C9721q.m38942b("rbx.backtrace", "Suppressing known exception " + th2.getClass().getName());
                return;
            }
            if (C1336h.m7066a().mo7404v4()) {
                m20866d(th2);
            }
            if (m20865c() && m20864b(th2)) {
                C9721q.m38942b("rbx.backtrace", "uncaughtException() using the custom handler: " + this.f17435b);
                m20867e(true);
                this.f17435b.uncaughtException(thread, th2);
                return;
            }
            C9721q.m38942b("rbx.backtrace", "uncaughtException() using the default handler: " + this.f17434a);
            if (this.f17434a != null) {
                m20867e(false);
                this.f17434a.uncaughtException(thread, th2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* bridge */ /* synthetic */ d m20847b(C4240f c4240f) {
        c4240f.getClass();
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static C4240f m20851h() {
        return c.f17433a;
    }

    /* JADX INFO: renamed from: m */
    public static String m20852m(Supplier<String> supplier) {
        try {
            String str = supplier.get();
            return str != null ? str : BuildConfig.FLAVOR;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m20853f(Context context) {
        try {
            Process processStart = new ProcessBuilder("logcat", "-t", C1336h.m7066a().mo7070A2(), "-v", "time").start();
            File file = new File(context.getCacheDir(), "androidLog.txt");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    bufferedWriter.close();
                    processStart.destroy();
                    return;
                }
                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }
        } catch (Exception e10) {
            C9721q.m38951k("rbx.backtrace", "Bypass Java log due to " + e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public C6983a m20854g() {
        return this.f17425a;
    }

    /* JADX INFO: renamed from: i */
    public void m20855i(Context context) {
        m20856j(context, C1336h.m7066a().mo7184Q4(), C1336h.m7066a().mo7091D2(), C1336h.m7066a().mo7418x4(), C1336h.m7066a().mo7306h4(), C1336h.m7066a().mo7179Q());
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m20856j(final Context context, String str, String str2, int i10, int i11, int i12) {
        try {
            if (this.f17425a == null) {
                this.f17426b = i11;
                this.f17427c = i12;
                C6983a c6983a = new C6983a(context, new C6984b(str, str2), new a(context.getCacheDir() + "/androidLog.txt"));
                if (this.f17428d != null) {
                    c6983a.enableProguard();
                }
                c6983a.m29395b(i10, new b(c6983a));
                c6983a.setOnBeforeSendEventListener(new OnBeforeSendEventListener() { // from class: eh.b
                    @Override // backtraceio.library.events.OnBeforeSendEventListener
                    public final BacktraceData onEvent(BacktraceData backtraceData) {
                        return this.f17380a.m20858l(context, backtraceData);
                    }
                });
                Thread.setDefaultUncaughtExceptionHandler(new e(c6983a));
                this.f17425a = c6983a;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m20857k(Context context, BacktraceInitValues backtraceInitValues) {
        m20856j(context, backtraceInitValues.getUploadUrl(), backtraceInitValues.getUploadToken(), backtraceInitValues.getAnrMaximumTimeout(), backtraceInitValues.getJavaCrashUploadPercentage(), backtraceInitValues.getJavaAnrUploadPercentage());
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ BacktraceData m20858l(Context context, BacktraceData backtraceData) {
        backtraceData.attributes.put("BaseUrl", C1250b1.m6788g());
        backtraceData.attributes.put("UserId", Long.toString(C8770c.m36077c().m36086j()));
        backtraceData.attributes.put("IsInGame", Boolean.toString(C1326z.m6945h().m6951f().m15621i()));
        backtraceData.attributes.put("BuildVariant", C9712h.m38927a());
        backtraceData.attributes.put("BuildId", C1250b1.m6739K());
        backtraceData.attributes.put("RobloxChannel", C1250b1.m6763W());
        backtraceData.attributes.put("IxpEnrolledExperiments", m20852m(new C4234c()));
        backtraceData.attributes.put("RolloutFlagsInVariant", m20852m(new C4236d()));
        backtraceData.attributes.put("RolloutFlagsInControl", m20852m(new C4238e()));
        UUID uuid = this.f17428d;
        if (uuid != null) {
            backtraceData.attributes.put("symbolication_id", uuid.toString());
        }
        m20853f(context);
        return backtraceData;
    }

    public C4240f() {
        this.f17428d = null;
        if (TextUtils.isEmpty(BuildConfig.FLAVOR)) {
            C9721q.m38948h("rbx.backtrace", "No symbolication ID provided.");
            return;
        }
        try {
            this.f17428d = UUID.fromString(BuildConfig.FLAVOR);
        } catch (IllegalArgumentException unused) {
            C9721q.m38948h("rbx.backtrace", "Could not parse provided symbolication ID.");
        }
    }
}
