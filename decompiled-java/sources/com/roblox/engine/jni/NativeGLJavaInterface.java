package com.roblox.engine.jni;

import androidx.annotation.Keep;
import com.roblox.engine.jni.autovalue.NativePurchaseContext;
import com.roblox.engine.jni.model.DeviceStaticParams;
import com.roblox.engine.jni.model.NativeTextBoxInfo;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class NativeGLJavaInterface {
    private static OnAppBridgeNotificationListener sAppBridgeNotificationListener;
    private static WeakReference<OnAppShellReloadNeededListener> sAppShellReloadNeededListener;
    private static DeviceStaticParams sDeviceStaticParams;
    private static EngineExitJavaCallback2 sExitImplementation;
    private static IExtendedAnalyticsInterface sExtendedAnalyticsImplementation;
    private static EngineJavaCallback2 sImplementation = new EngineJavaCallback2();
    private static WeakReference<MobileAdvertisingIdGetter> sMobileAdvertisingIdGetter;
    private static WeakReference<WebViewUserAgentGetter> sWebViewUserAgentGetter;

    public interface IExtendedAnalyticsInterface {
        /* JADX INFO: renamed from: a */
        void m16182a(byte[] bArr, int i10);
    }

    public interface MobileAdvertisingIdGetter {
        /* JADX INFO: renamed from: S */
        void mo15099S();
    }

    public interface OnAppShellReloadNeededListener {
        /* JADX INFO: renamed from: n */
        void mo15128n();
    }

    public interface WebViewUserAgentGetter {
        /* JADX INFO: renamed from: n0 */
        void mo15129n0();
    }

    public static void exitGameWithError(int i10) {
        sImplementation.mo15562a(i10);
    }

    public static void gameDidLeave() {
        EngineExitJavaCallback2 engineExitJavaCallback2 = sExitImplementation;
        if (engineExitJavaCallback2 != null) {
            engineExitJavaCallback2.mo15559a();
        }
    }

    public static void gameLoadedCallback(long j10) {
        sImplementation.mo15563b(j10);
    }

    public static DeviceStaticParams getDeviceStaticParams() {
        return sDeviceStaticParams;
    }

    public static EngineJavaCallback2 getImplementation() {
        return sImplementation;
    }

    public static void getMobileAdvertisingId() {
        MobileAdvertisingIdGetter mobileAdvertisingIdGetter = sMobileAdvertisingIdGetter.get();
        if (mobileAdvertisingIdGetter == null) {
            return;
        }
        mobileAdvertisingIdGetter.mo15099S();
    }

    public static void getWebViewUserAgent() {
        WebViewUserAgentGetter webViewUserAgentGetter = sWebViewUserAgentGetter.get();
        if (webViewUserAgentGetter == null) {
            return;
        }
        webViewUserAgentGetter.mo15129n0();
    }

    public static void hideKeyboard() {
        sImplementation.mo16173d();
    }

    public static void listenToMotionEvents(String str) {
        sImplementation.mo15564e(str);
    }

    public static void onAppBridgeNotification(String str, String str2) {
        OnAppBridgeNotificationListener onAppBridgeNotificationListener = sAppBridgeNotificationListener;
        if (onAppBridgeNotificationListener != null) {
            onAppBridgeNotificationListener.mo16186a(str, str2);
        }
    }

    public static void onAppShellReloadNeeded() {
        OnAppShellReloadNeededListener onAppShellReloadNeededListener = sAppShellReloadNeededListener.get();
        if (onAppShellReloadNeededListener != null) {
            onAppShellReloadNeededListener.mo15128n();
        }
    }

    public static void onDataModelNotificationCallback(String str, String str2) {
        sImplementation.mo15565f(str, str2);
    }

    public static void onExtendedAnalyticsRecvCallback(byte[] bArr, int i10) {
        IExtendedAnalyticsInterface iExtendedAnalyticsInterface = sExtendedAnalyticsImplementation;
        if (iExtendedAnalyticsInterface != null) {
            iExtendedAnalyticsInterface.m16182a(bArr, i10);
        }
    }

    public static void onLuaTextBoxChangedCallback(String str) {
        sImplementation.mo16174g(str);
    }

    public static void onLuaTextBoxPropertyChangedCallback() {
        sImplementation.mo16175h();
    }

    public static void onVrSessionStateUpdate(int i10) {
        sImplementation.mo16172c(i10);
    }

    public static void openNativeOverlay(String str, String str2) {
        sImplementation.mo16176i(str, str2);
    }

    public static void promptNativePurchase(long j10, String str, String str2) {
        sImplementation.mo15567k(j10, str, str2);
    }

    public static void promptNativePurchaseWithContext(long j10, String str, NativePurchaseContext nativePurchaseContext) {
        sImplementation.mo15568l(j10, str, nativePurchaseContext);
    }

    public static void promptNativePurchaseWithPayload(long j10, String str, String str2) {
        sImplementation.mo15569m(j10, str, str2);
    }

    public static void promptNativePurchaseWithPaymentSessionId(long j10, String str, String str2, String str3) {
        sImplementation.mo15571o(j10, str, str2, str3);
    }

    public static void replaceImplementation(Class<? extends EngineJavaCallback2> cls, EngineJavaCallback2 engineJavaCallback2) {
        if (sImplementation.getClass() == cls) {
            setImplementation(engineJavaCallback2);
        }
    }

    public static void saveImageToAlbum(String str) {
        sImplementation.mo16177p(str);
    }

    public static void screenOrientationChanged(int i10) {
        sImplementation.mo15572q(i10);
    }

    public static void setAppBridgeNotificationListener(OnAppBridgeNotificationListener onAppBridgeNotificationListener) {
        sAppBridgeNotificationListener = onAppBridgeNotificationListener;
    }

    public static void setAppShellReloadNeededListener(OnAppShellReloadNeededListener onAppShellReloadNeededListener) {
        sAppShellReloadNeededListener = new WeakReference<>(onAppShellReloadNeededListener);
    }

    public static void setDeviceStaticParams(DeviceStaticParams deviceStaticParams) {
        sDeviceStaticParams = deviceStaticParams;
    }

    public static void setExitImplementation(EngineExitJavaCallback2 engineExitJavaCallback2) {
        sExitImplementation = engineExitJavaCallback2;
    }

    public static void setExtendedAnalyticsImplementation(IExtendedAnalyticsInterface iExtendedAnalyticsInterface) {
        sExtendedAnalyticsImplementation = iExtendedAnalyticsInterface;
    }

    public static void setImplementation(EngineJavaCallback2 engineJavaCallback2) {
        if (engineJavaCallback2 != null) {
            sImplementation = engineJavaCallback2;
        }
    }

    public static void setMobileAdvertisingIdGetter(MobileAdvertisingIdGetter mobileAdvertisingIdGetter) {
        sMobileAdvertisingIdGetter = new WeakReference<>(mobileAdvertisingIdGetter);
    }

    public static void setWebviewUserAgentGetter(WebViewUserAgentGetter webViewUserAgentGetter) {
        sWebViewUserAgentGetter = new WeakReference<>(webViewUserAgentGetter);
    }

    public static void showKeyboard(long j10, boolean z10, byte[] bArr, NativeTextBoxInfo nativeTextBoxInfo) {
        sImplementation.mo16178r(j10, z10, bArr, nativeTextBoxInfo);
    }

    public static void promptNativePurchase(long j10, String str) {
        sImplementation.mo15566j(j10, str);
    }

    public static void promptNativePurchaseWithPaymentSessionId(long j10, String str, String str2) {
        sImplementation.mo15570n(j10, str, str2);
    }
}
