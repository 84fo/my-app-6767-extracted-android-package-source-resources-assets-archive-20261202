package p105ei;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import bh.C1250b1;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.NativeInputInterface;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p340ok.C9721q;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ei.q0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Lei/q0;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/app/Activity;", "activity", BuildConfig.FLAVOR, "f", "(Landroid/app/Activity;)V", "i", "e", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "pendingHandler", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "pendingListener", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "d", "Ljava/lang/ref/WeakReference;", "pendingRootView", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4311q0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4311q0 f17748a = new C4311q0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static Handler pendingHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static ViewTreeObserver.OnGlobalLayoutListener pendingListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static WeakReference<View> pendingRootView;

    /* JADX INFO: renamed from: ei.q0$a */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"ei/q0$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", BuildConfig.FLAVOR, "onGlobalLayout", "()V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ WeakReference<Activity> f17752a;

        public a(WeakReference<Activity> weakReference) {
            this.f17752a = weakReference;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Activity activity = this.f17752a.get();
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                C4311q0.f17748a.m21208e();
            } else if (activity.getResources().getConfiguration().orientation == 2) {
                C4311q0.f17748a.m21208e();
                C9721q.m38948h("GameStreamingOriCtrl", "Rotation to landscape complete, firing resolution ready");
                NativeInputInterface.nativeSignalGameStreamingResolutionReady();
            }
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* JADX INFO: renamed from: f */
    public static final void m21203f(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.runOnUiThread(new Runnable() { // from class: ei.n0
            @Override // java.lang.Runnable
            public final void run() {
                C4311q0.m21204g(activity);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static final void m21204g(Activity activity) {
        f17748a.m21208e();
        if (!C1250b1.m6807p0()) {
            C9721q.m38948h("GameStreamingOriCtrl", "Not a phone, firing resolution ready immediately");
            NativeInputInterface.nativeSignalGameStreamingResolutionReady();
            return;
        }
        if (activity.getResources().getConfiguration().orientation == 2) {
            C9721q.m38948h("GameStreamingOriCtrl", "Already landscape, locking orientation and firing resolution ready");
            activity.setRequestedOrientation(6);
            NativeInputInterface.nativeSignalGameStreamingResolutionReady();
            return;
        }
        C9721q.m38948h("GameStreamingOriCtrl", "Requesting landscape rotation before streaming");
        final WeakReference weakReference = new WeakReference(activity);
        Handler handler = new Handler(Looper.getMainLooper());
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        a aVar = new a(weakReference);
        pendingHandler = handler;
        pendingListener = aVar;
        pendingRootView = new WeakReference<>(decorView);
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        activity.setRequestedOrientation(6);
        handler.postDelayed(new Runnable() { // from class: ei.p0
            @Override // java.lang.Runnable
            public final void run() {
                C4311q0.m21205h(weakReference);
            }
        }, 3000L);
    }

    /* JADX INFO: renamed from: h */
    public static final void m21205h(WeakReference weakReference) {
        Activity activity = (Activity) weakReference.get();
        f17748a.m21208e();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        C9721q.m38951k("GameStreamingOriCtrl", "Orientation change timed out, firing resolution ready anyway");
        NativeInputInterface.nativeSignalGameStreamingResolutionReady();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* JADX INFO: renamed from: i */
    public static final void m21206i(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.runOnUiThread(new Runnable() { // from class: ei.o0
            @Override // java.lang.Runnable
            public final void run() {
                C4311q0.m21207j(activity);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static final void m21207j(Activity activity) {
        f17748a.m21208e();
        if (C1250b1.m6807p0()) {
            C9721q.m38948h("GameStreamingOriCtrl", "Reverting to default orientation after streaming stopped");
            if (activity instanceof InterfaceC4310q) {
                ((InterfaceC4310q) activity).mo15078E();
            } else {
                activity.setRequestedOrientation(7);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m21208e() {
        View view;
        ViewTreeObserver viewTreeObserver;
        Handler handler = pendingHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        WeakReference<View> weakReference = pendingRootView;
        if (weakReference != null && (view = weakReference.get()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(pendingListener);
        }
        pendingHandler = null;
        pendingListener = null;
        pendingRootView = null;
    }
}
