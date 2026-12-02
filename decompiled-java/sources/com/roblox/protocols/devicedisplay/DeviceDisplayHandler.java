package com.roblox.protocols.devicedisplay;

import android.app.Activity;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.view.WindowManager;
import androidx.annotation.Keep;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.protocols.devicedisplay.DeviceDisplayHandler;
import com.roblox.protocols.devicedisplayplatforminterface.generated.DeviceDisplayCapability;
import com.roblox.protocols.devicedisplayplatforminterface.generated.IDeviceDisplayHandlerCore;
import com.roblox.protocols.devicedisplayplatforminterface.generated.IPlatformDeviceDisplayHandler;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7280z;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010(¨\u0006*"}, m29992d2 = {"Lcom/roblox/protocols/devicedisplay/DeviceDisplayHandler;", "Landroidx/lifecycle/f;", "Lcom/roblox/protocols/devicedisplayplatforminterface/generated/IPlatformDeviceDisplayHandler;", "<init>", "()V", "Landroid/app/Activity;", "activity", BuildConfig.FLAVOR, "getSystemBrightness", "(Landroid/app/Activity;)F", "getBrightnessInternal", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onCreate", "(Landroidx/lifecycle/s;)V", "onDestroy", "brightnessLevel", "setBrightness", "(F)V", "getBrightness", "()F", "setBrightnessToDefault", BuildConfig.FLAVOR, "isAvailable", "()Z", "Lcom/roblox/protocols/devicedisplayplatforminterface/generated/DeviceDisplayCapability;", "capability", "hasCapability", "(Lcom/roblox/protocols/devicedisplayplatforminterface/generated/DeviceDisplayCapability;)Z", "enable", "setKeepAwake", "(Z)V", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "activityWeakRef", "Ljava/lang/ref/WeakReference;", "MAX_SCREEN_BRIGHTNESS", "F", "BRIGHTNESS_UNAVAILABLE", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class DeviceDisplayHandler extends IPlatformDeviceDisplayHandler implements InterfaceC0690f {
    private static final float BRIGHTNESS_UNAVAILABLE = -1.0f;

    @NotNull
    public static final DeviceDisplayHandler INSTANCE;
    private static final float MAX_SCREEN_BRIGHTNESS = 255.0f;

    @NotNull
    private static final String TAG = "DeviceDisplayHandler";

    @Nullable
    private static WeakReference<Activity> activityWeakRef;

    /* JADX INFO: renamed from: com.roblox.protocols.devicedisplay.DeviceDisplayHandler$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C3143a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12763a;

        static {
            int[] iArr = new int[DeviceDisplayCapability.values().length];
            try {
                iArr[DeviceDisplayCapability.BRIGHTNESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceDisplayCapability.WAKELOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12763a = iArr;
        }
    }

    static {
        DeviceDisplayHandler deviceDisplayHandler = new DeviceDisplayHandler();
        INSTANCE = deviceDisplayHandler;
        IDeviceDisplayHandlerCore.setPlatformImpl(deviceDisplayHandler);
    }

    private DeviceDisplayHandler() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getBrightness$lambda$0(C7280z c7280z, Activity activity, CountDownLatch countDownLatch) {
        c7280z.f28177a = INSTANCE.getBrightnessInternal(activity);
        countDownLatch.countDown();
    }

    private final float getBrightnessInternal(Activity activity) {
        float f10 = activity.getWindow().getAttributes().screenBrightness;
        return f10 < 0.0f ? getSystemBrightness(activity) : f10;
    }

    private final float getSystemBrightness(Activity activity) {
        Object objM52691b;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                return Settings.System.getFloat(activity.getContentResolver(), "screen_brightness_float");
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                C13946n.m52691b(C13947o.m52700a(th2));
            }
        }
        try {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(Float.valueOf(Settings.System.getInt(activity.getContentResolver(), "screen_brightness") / MAX_SCREEN_BRIGHTNESS));
        } catch (Throwable th3) {
            C13946n.Companion companion4 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th3));
        }
        Float fValueOf = Float.valueOf(BRIGHTNESS_UNAVAILABLE);
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = fValueOf;
        }
        return ((Number) objM52691b).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBrightness$lambda$0(Activity activity, float f10) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.screenBrightness = f10;
        activity.getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBrightnessToDefault$lambda$0(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.screenBrightness = BRIGHTNESS_UNAVAILABLE;
        activity.getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setKeepAwake$lambda$0(boolean z10, Activity activity) {
        if (z10) {
            activity.getWindow().addFlags(Barcode.FORMAT_ITF);
        } else {
            activity.getWindow().clearFlags(Barcode.FORMAT_ITF);
        }
    }

    @Override // com.roblox.protocols.devicedisplayplatforminterface.generated.IPlatformDeviceDisplayHandler
    public float getBrightness() throws InterruptedException {
        final Activity activity;
        WeakReference<Activity> weakReference = activityWeakRef;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            return BRIGHTNESS_UNAVAILABLE;
        }
        if (Intrinsics.m30301c(Looper.myLooper(), Looper.getMainLooper())) {
            return getBrightnessInternal(activity);
        }
        final C7280z c7280z = new C7280z();
        c7280z.f28177a = BRIGHTNESS_UNAVAILABLE;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        activity.runOnUiThread(new Runnable() { // from class: xl.a
            @Override // java.lang.Runnable
            public final void run() {
                DeviceDisplayHandler.getBrightness$lambda$0(c7280z, activity, countDownLatch);
            }
        });
        countDownLatch.await();
        return c7280z.f28177a;
    }

    @Override // com.roblox.protocols.devicedisplayplatforminterface.generated.IPlatformDeviceDisplayHandler
    public boolean hasCapability(@NotNull DeviceDisplayCapability capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        int i10 = C3143a.f12763a[capability.ordinal()];
        return i10 == 1 || i10 == 2;
    }

    @Override // com.roblox.protocols.devicedisplayplatforminterface.generated.IPlatformDeviceDisplayHandler
    public boolean isAvailable() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        activityWeakRef = new WeakReference<>((Activity) owner);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        WeakReference<Activity> weakReference = activityWeakRef;
        if (weakReference != null) {
            weakReference.clear();
        }
        activityWeakRef = null;
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onPause(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onPause(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onResume(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onResume(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStart(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStart(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStop(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStop(interfaceC0716s);
    }

    @Override // com.roblox.protocols.devicedisplayplatforminterface.generated.IPlatformDeviceDisplayHandler
    public void setBrightness(float brightnessLevel) {
        final Activity activity;
        WeakReference<Activity> weakReference = activityWeakRef;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            return;
        }
        final float fM30414i = C7285d.m30414i(brightnessLevel, 0.0f, 1.0f);
        activity.runOnUiThread(new Runnable() { // from class: xl.c
            @Override // java.lang.Runnable
            public final void run() {
                DeviceDisplayHandler.setBrightness$lambda$0(activity, fM30414i);
            }
        });
    }

    @Override // com.roblox.protocols.devicedisplayplatforminterface.generated.IPlatformDeviceDisplayHandler
    public void setBrightnessToDefault() {
        final Activity activity;
        WeakReference<Activity> weakReference = activityWeakRef;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: xl.d
            @Override // java.lang.Runnable
            public final void run() {
                DeviceDisplayHandler.setBrightnessToDefault$lambda$0(activity);
            }
        });
    }

    @Override // com.roblox.protocols.devicedisplayplatforminterface.generated.IPlatformDeviceDisplayHandler
    public void setKeepAwake(final boolean enable) {
        final Activity activity;
        WeakReference<Activity> weakReference = activityWeakRef;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: xl.b
            @Override // java.lang.Runnable
            public final void run() {
                DeviceDisplayHandler.setKeepAwake$lambda$0(enable, activity);
            }
        });
    }
}
