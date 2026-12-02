package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import androidx.profileinstaller.C0737c;
import androidx.profileinstaller.ProfileInstallerInitializer;
import backtraceio.library.anr.BacktraceANRSettings;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p264l5.InterfaceC7437b;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC7437b<C0734b> {

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$a */
    public static class C0733a {
        /* JADX INFO: renamed from: a */
        public static Handler m3775a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$b */
    public static class C0734b {
    }

    /* JADX INFO: renamed from: g */
    public static void m3772g(@NonNull final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: v4.h
            @Override // java.lang.Runnable
            public final void run() {
                C0737c.m3800h(context);
            }
        });
    }

    @Override // p264l5.InterfaceC7437b
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<Class<? extends InterfaceC7437b<?>>> mo3485a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p264l5.InterfaceC7437b
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0734b create(@NonNull Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: v4.f
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                this.f43974a.m3774f(applicationContext);
            }
        });
        return new C0734b();
    }

    /* JADX INFO: renamed from: f */
    public void m3774f(@NonNull final Context context) {
        (Build.VERSION.SDK_INT >= 28 ? C0733a.m3775a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new Runnable() { // from class: v4.g
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.m3772g(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + BacktraceANRSettings.DEFAULT_ANR_TIMEOUT);
    }
}
