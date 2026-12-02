package tl;

import android.app.Activity;
import android.app.Activity$ScreenCaptureCallback;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.roblox.protocols.bugreporterplatforminterface.generated.BugReporterTriggerType;
import com.roblox.protocols.bugreporterplatforminterface.generated.IBugReporterCore;
import com.roblox.protocols.bugreporterplatforminterface.generated.IPlatformBugReporter;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: tl.a */
/* JADX INFO: loaded from: classes2.dex */
public class C11399a extends IPlatformBugReporter {

    /* JADX INFO: renamed from: a */
    public WeakReference<Activity> f41935a;

    /* JADX INFO: renamed from: b */
    public final Executor f41936b;

    /* JADX INFO: renamed from: c */
    public Activity$ScreenCaptureCallback f41937c;

    /* JADX INFO: renamed from: d */
    public boolean f41938d;

    /* JADX INFO: renamed from: e */
    public IBugReporterCore f41939e;

    /* JADX INFO: renamed from: tl.a$a */
    public class a implements Activity$ScreenCaptureCallback {
        public a() {
        }

        public void onScreenCaptured() {
            C11399a.this.m44540c(BugReporterTriggerType.SCREENSHOT);
        }
    }

    /* JADX INFO: renamed from: tl.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C11399a f41941a = new C11399a();
    }

    /* JADX INFO: renamed from: b */
    public static C11399a m44539b() {
        return b.f41941a;
    }

    /* JADX INFO: renamed from: c */
    public final void m44540c(BugReporterTriggerType bugReporterTriggerType) {
        IBugReporterCore iBugReporterCore = this.f41939e;
        if (iBugReporterCore != null) {
            iBugReporterCore.requestBugReport(bugReporterTriggerType);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m44541d(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 34) {
            if (this.f41938d) {
                Log.w("BugReporterProtocolV2", "Unbalanced calls to start and stop. Already started.");
                return;
            }
            this.f41935a = new WeakReference<>(activity);
            a aVar = new a();
            this.f41937c = aVar;
            activity.registerScreenCaptureCallback(this.f41936b, aVar);
            this.f41938d = true;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m44542e() {
        if (Build.VERSION.SDK_INT >= 34) {
            if (!this.f41938d) {
                Log.w("BugReporterProtocolV2", "Unbalanced calls to start and stop. Not started.");
                return;
            }
            this.f41938d = false;
            Activity activity = this.f41935a.get();
            if (activity != null) {
                activity.unregisterScreenCaptureCallback(this.f41937c);
            } else {
                Log.w("BugReporterProtocolV2", "Could not stop listening. Activity is null");
            }
            this.f41937c = null;
            this.f41935a = null;
        }
    }

    @Override // com.roblox.protocols.bugreporterplatforminterface.generated.IPlatformBugReporter
    public boolean isAvailable() {
        return true;
    }

    public C11399a() {
        this.f41936b = Executors.newSingleThreadExecutor();
        this.f41938d = false;
        this.f41939e = null;
        this.f41939e = IBugReporterCore.setPlatformImpl(this);
    }
}
