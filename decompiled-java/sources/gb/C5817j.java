package gb;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: renamed from: gb.j */
/* JADX INFO: loaded from: classes.dex */
public final class C5817j implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final Application f22878a;

    /* JADX INFO: renamed from: b */
    public boolean f22879b;

    /* JADX INFO: renamed from: c */
    public boolean f22880c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5821k f22881d;

    public /* synthetic */ C5817j(C5821k c5821k, Application application, byte[] bArr) {
        Objects.requireNonNull(c5821k);
        this.f22881d = c5821k;
        this.f22879b = false;
        this.f22878a = application;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m26023a() {
        if (this.f22879b) {
            return;
        }
        this.f22878a.registerActivityLifecycleCallbacks(this);
        this.f22879b = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        String className = activity.getComponentName().getClassName();
        if (this.f22880c) {
            if (!Objects.equals(className, "com.epicgames.unreal.GameActivity")) {
                return;
            }
        } else if (Objects.equals(className, "com.epicgames.unreal.SplashActivity") && C5825l.f22889c.m26035a(activity)) {
            this.f22880c = true;
            return;
        }
        this.f22878a.unregisterActivityLifecycleCallbacks(this);
        if (this.f22879b) {
            this.f22879b = false;
            C5852t0.m26052a("AutomaticGamesAuthenticator", "Automatic connection attempt triggered");
            this.f22881d.m26031c().zzd();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
    }
}
