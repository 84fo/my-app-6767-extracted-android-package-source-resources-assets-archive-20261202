package com.roblox.client.startup;

import ai.C0186b;
import ai.C0192h;
import ai.C0195k;
import ai.ExpBackOffRetryPolicy;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.PowerManager;
import android.view.Display;
import android.view.SurfaceView;
import android.view.Window;
import android.webkit.WebSettings;
import androidx.annotation.Keep;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import bh.C1250b1;
import bh.C1259d2;
import bh.C1312u0;
import bh.C1326z;
import bi.C1336h;
import bn.AbstractC1357k;
import bn.EnumC1361o;
import ch.C1644a;
import cm.EnumC1675a;
import cn.C1676a;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.C2955d;
import com.roblox.client.RbxKeyboard;
import com.roblox.client.ShareAppChosenReceiver;
import com.roblox.client.flags.C2962a;
import com.roblox.client.ossearch.C2985b;
import com.roblox.client.shortcuts.PinShortcutHandler;
import com.roblox.client.startup.NativeHelper;
import com.roblox.client.widgets.RecentlyPlayedWidgetHandler;
import com.roblox.engine.jni.NativeAppBridgeInterface;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.NativeGLJavaInterface;
import com.roblox.engine.jni.NativeReportingInterface;
import com.roblox.engine.jni.NativeSettingsInterface;
import com.roblox.engine.jni.locale.NativeLocaleJavaInterface;
import com.roblox.engine.jni.memstorage.MemStorage;
import com.roblox.engine.jni.model.NativeTextBoxInfo;
import com.roblox.platform.util.DeviceUtils;
import com.roblox.protocols.apphangmonitor.AppHangMonitor;
import com.roblox.protocols.calling.CallingHandler;
import com.roblox.protocols.connectivityv2.ConnectivityV2Monitor;
import com.roblox.protocols.devicedisplay.DeviceDisplayHandler;
import com.roblox.protocols.externalidentity.ExternalIdentityHandler;
import com.roblox.protocols.mediapicker.MediaPickerProtocol;
import com.roblox.universalapp.appratingprompt.AppRatingPromptHandler;
import com.roblox.universalapp.facialageestimation.FacialAgeEstimationProtocol;
import com.roblox.universalapp.logging.LoggingProtocol;
import com.roblox.universalapp.systemtheme.SystemThemeProtocol;
import dj.C3856b;
import dj.C3859e;
import dj.C3861g;
import dj.C3862h;
import eu.InterfaceC4681b;
import fm.C5252j;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hk.C6209a;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import li.C7581i;
import mm.C8112c;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.fmod.FMOD;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p079dl.C3868e;
import p079dl.C3871h;
import p079dl.C3873j;
import p104eh.C4240f;
import p104eh.C4250k;
import p105ei.AbstractC4298k;
import p105ei.C4279a1;
import p105ei.C4294i;
import p105ei.C4311q0;
import p105ei.C4313r0;
import p105ei.C4321v0;
import p105ei.InterfaceC4325x0;
import p106ej.C4330a;
import p140fu.C5447c;
import p154gj.C5934a;
import p198ih.InterfaceC6515a;
import p200ik.C6560k0;
import p200ik.C6598t2;
import p200ik.C6602u2;
import p311nk.C8770c;
import p337oh.InterfaceC9695i;
import p340ok.C9704c;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.C9726v;
import p340ok.C9730z;
import p422rj.C10760t;
import p508vm.C12132b;
import p532wh.C12587a;
import p532wh.C12589c;
import p536wl.C12617b;
import p563xi.C12848b;
import p563xi.C12849c;
import p563xi.C12859m;
import p593yh.C13271j;
import p594yi.C13274b;
import p598ym.C13298g;
import p625zj.C13865f;
import p627zl.InterfaceC13872f;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13929b;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.InterfaceC7259h;
import p638kotlin.jvm.internal.Intrinsics;
import sl.C11002d;
import sl.C11005g;
import sm.C11006a;
import tl.C11399a;
import uk.ViewOnTouchListenerC11751f;
import vi.C12108a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 £\u00012\u00020\u0001:\u0001cB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ/\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0007¢\u0006\u0004\b)\u0010\u000eJ\u000f\u0010*\u001a\u00020\fH\u0007¢\u0006\u0004\b*\u0010\u000eJ\u000f\u0010+\u001a\u00020\fH\u0007¢\u0006\u0004\b+\u0010\u000eJ\u000f\u0010,\u001a\u00020\fH\u0007¢\u0006\u0004\b,\u0010\u000eJ\u0017\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u00020-H\u0007¢\u0006\u0004\b2\u00100J\u001f\u00106\u001a\u00020\f2\u0006\u00103\u001a\u00020\u00172\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\f2\u0006\u00108\u001a\u00020\"H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020\"H\u0007¢\u0006\u0004\b<\u0010:J\u000f\u0010=\u001a\u00020\fH\u0007¢\u0006\u0004\b=\u0010\u000eJ\u0017\u0010>\u001a\u00020\f2\u0006\u00108\u001a\u00020\"H\u0007¢\u0006\u0004\b>\u0010:J\u0017\u0010?\u001a\u00020\f2\u0006\u00108\u001a\u00020\"H\u0007¢\u0006\u0004\b?\u0010:J\u0017\u0010@\u001a\u00020\f2\u0006\u00108\u001a\u00020\"H\u0007¢\u0006\u0004\b@\u0010:J\u000f\u0010A\u001a\u00020\fH\u0007¢\u0006\u0004\bA\u0010\u000eJ\u000f\u0010B\u001a\u00020\fH\u0007¢\u0006\u0004\bB\u0010\u000eJ\u000f\u0010C\u001a\u00020\fH\u0007¢\u0006\u0004\bC\u0010\u000eJ\u0017\u0010F\u001a\u00020\f2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\fH\u0007¢\u0006\u0004\bH\u0010\u000eJ\u000f\u0010I\u001a\u00020\fH\u0007¢\u0006\u0004\bI\u0010\u000eJ/\u0010P\u001a\u00020\f2\u0006\u0010J\u001a\u00020-2\u0006\u0010K\u001a\u0002042\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020NH\u0007¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\fH\u0007¢\u0006\u0004\bR\u0010\u000eJ\u0017\u0010T\u001a\u00020\f2\u0006\u0010S\u001a\u00020\"H\u0007¢\u0006\u0004\bT\u0010:J\u000f\u0010U\u001a\u00020\fH\u0007¢\u0006\u0004\bU\u0010\u000eJ\u0017\u0010W\u001a\u00020\f2\u0006\u0010V\u001a\u00020\"H\u0007¢\u0006\u0004\bW\u0010:J/\u0010\\\u001a\u00020\f2\u0006\u0010X\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\"2\u0006\u0010[\u001a\u00020\"H\u0007¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\f2\u0006\u0010_\u001a\u00020^H\u0007¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\fH\u0007¢\u0006\u0004\bb\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010u\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0016\u0010y\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010tR\u0016\u0010{\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010tR\u0016\u0010}\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010tR\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u0015R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001¨\u0006¤\u0001"}, m29992d2 = {"Lcom/roblox/client/startup/NativeHelper;", BuildConfig.FLAVOR, "Lcom/roblox/client/startup/MainGameActivity;", "activity", "Loh/i;", "upgradeDialog", "Lch/a;", "adsHelper", "Lav/l0;", "ioDispatcher", "<init>", "(Lcom/roblox/client/startup/MainGameActivity;Loh/i;Lch/a;Lav/l0;)V", BuildConfig.FLAVOR, "s0", "()V", "q0", "l0", "t0", "x0", "v0", "w0", "I", "i0", BuildConfig.FLAVOR, "contentViewId", "Landroid/view/SurfaceView;", "surfaceView", "Lcom/roblox/client/RbxKeyboard;", "rbxEditText", "Luk/f$f;", "inputAdapter", "r0", "(ILandroid/view/SurfaceView;Lcom/roblox/client/RbxKeyboard;Luk/f$f;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "gameActivity_getShellFlagKeys", "()[Ljava/lang/String;", "Ljava/nio/ByteBuffer;", "flagsBuffer", "gameActivity_onFlagsLoaded", "(Ljava/nio/ByteBuffer;)V", "gameActivity_onFlagsFailed", "gameActivity_onEngineInitialized", "gameActivity_onHomePageLoaded", "gameActivity_onHomePageInteractive", BuildConfig.FLAVOR, "browserTrackerId", "gameActivity_setBrowserTrackerId", "(J)V", PinShortcutHandler.EXTRA_PLACE_ID, "gameActivity_onGameLoaded", "orientation", BuildConfig.FLAVOR, "inExperience", "gameActivity_onScreenOrientationChanged", "(IZ)V", "data", "gameActivity_onGameStreamingStatusChanged", "(Ljava/lang/String;)V", "motionType", "gameActivity_onMotionEventListening", "gameActivity_onLuaAppDidReturn", "gameActivity_onDidLogInReceived", "gameActivity_onDidSignUp", "gameActivity_onAppReady", "gameActivity_onDidLogOutReceived", "gameActivity_onDidSwitchAccountReceived", "gameActivity_onExperienceStart", BuildConfig.FLAVOR, "timeInMs", "gameActivity_onExperienceStop", "(D)V", "gameActivity_onRestartLuaApp", "gameActivity_onScanQrCode", "textBox", "showNativeInput", BuildConfig.FLAVOR, "byteArrayFromTextBox", "Lcom/roblox/engine/jni/model/NativeTextBoxInfo;", "textBoxInfo", "gameActivity_showKeyboard", "(JZ[BLcom/roblox/engine/jni/model/NativeTextBoxInfo;)V", "gameActivity_hideKeyboard", "value", "gameActivity_onLuaTextBoxChanged", "gameActivity_onLuaTextBoxPropertyChanged", "path", "gameActivity_onScreenshotReady", "result", "upgradeStatusCode", "apkUrl", "apkCheckSum", "gameActivity_setAppUpgradeStatus", "(IILjava/lang/String;Ljava/lang/String;)V", "Lyh/j;", "event", "onCodeParsedFromSMS", "(Lyh/j;)V", "k0", "a", "Lcom/roblox/client/startup/MainGameActivity;", "b", "Loh/i;", "c", "Lch/a;", "d", "Lav/l0;", "Luk/f;", "e", "Luk/f;", "inputListener", "Lei/x0;", "f", "Lei/x0;", "overlayEditTextController", "g", "Z", "isVisible", "h", "isForeground", "i", "isEngineInitialized", "j", "isInExperience", "k", "enableConnectivityV2ForAndroid", "Lih/a;", "l", "Lih/a;", "rtcAudioManager", "Lcom/roblox/protocols/apphangmonitor/AppHangMonitor;", "m", "Lcom/roblox/protocols/apphangmonitor/AppHangMonitor;", "appHangMonitor", "n", "Lei/i;", "o", "Lei/i;", "batteryStatusObserver", "Lei/a1;", "p", "Lei/a1;", "thermalStatusObserver", "Landroid/hardware/display/DisplayManager$DisplayListener;", "q", "Landroid/hardware/display/DisplayManager$DisplayListener;", "displayListener", "Landroidx/lifecycle/p;", "r", "Landroidx/lifecycle/p;", "lifecycleEventObserver", "Ldj/e$e;", "s", "Ldj/e$e;", "notificationObserver", "Lcom/roblox/engine/jni/NativeGLJavaInterface$WebViewUserAgentGetter;", "t", "Lcom/roblox/engine/jni/NativeGLJavaInterface$WebViewUserAgentGetter;", "webViewUserAgentGetter", "Lcom/roblox/engine/jni/NativeGLJavaInterface$MobileAdvertisingIdGetter;", "u", "Lcom/roblox/engine/jni/NativeGLJavaInterface$MobileAdvertisingIdGetter;", "mobileAdvertisingIdGetter", "v", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class NativeHelper {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w */
    @NotNull
    public static final C3871h.d f12270w = new C3871h.d() { // from class: ik.n2
        @Override // p079dl.C3871h.d
        /* JADX INFO: renamed from: a */
        public final void mo19804a() {
            NativeHelper.m16051u0();
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final MainGameActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC9695i upgradeDialog;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C1644a adsHelper;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 ioDispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public ViewOnTouchListenerC11751f inputListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public InterfaceC4325x0 overlayEditTextController;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isVisible;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isForeground;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isEngineInitialized;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isInExperience;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public volatile boolean enableConnectivityV2ForAndroid;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public InterfaceC6515a rtcAudioManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public AppHangMonitor appHangMonitor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int contentViewId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public C4294i batteryStatusObserver;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public C4279a1 thermalStatusObserver;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public DisplayManager.DisplayListener displayListener;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0710p lifecycleEventObserver;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C3859e.e notificationObserver;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final NativeGLJavaInterface.WebViewUserAgentGetter webViewUserAgentGetter;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final NativeGLJavaInterface.MobileAdvertisingIdGetter mobileAdvertisingIdGetter;

    /* JADX INFO: renamed from: com.roblox.client.startup.NativeHelper$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lcom/roblox/client/startup/NativeHelper$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroidx/lifecycle/l$a;", "event", BuildConfig.FLAVOR, "c", "(Landroid/app/Activity;Landroidx/lifecycle/l$a;)V", BuildConfig.FLAVOR, "orientation", "d", "(I)I", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "Ldl/h$d;", "securityCookieObserver", "Ldl/h$d;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.roblox.client.startup.NativeHelper$a$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f12292a;

            static {
                int[] iArr = new int[AbstractC0702l.a.values().length];
                try {
                    iArr[AbstractC0702l.a.ON_RESUME.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AbstractC0702l.a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f12292a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final void m16071c(Activity activity, AbstractC0702l.a event) {
            AbstractC1357k abstractC1357kM6955k = C1326z.m6945h().m6955k();
            int i10 = a.f12292a[event.ordinal()];
            if (i10 == 1) {
                abstractC1357kM6955k.m7502S(activity);
                abstractC1357kM6955k.m7501R();
                abstractC1357kM6955k.m7504c("POST_NOTIFICATIONS", C10760t.m42340g());
                abstractC1357kM6955k.m7504c("MEDIA_PICKER", C4330a.m21244e());
                return;
            }
            if (i10 == 2) {
                abstractC1357kM6955k.m7497N("POST_NOTIFICATIONS");
                abstractC1357kM6955k.m7497N("MEDIA_PICKER");
            } else {
                throw new IllegalStateException(("Unhandled lifecycle event: " + event).toString());
            }
        }

        /* JADX INFO: renamed from: d */
        public final int m16072d(int orientation) {
            if (orientation == 0) {
                return 8;
            }
            if (orientation == 1) {
                return 0;
            }
            if (orientation == 2) {
                return 6;
            }
            if (orientation == 3) {
                return 7;
            }
            if (orientation == 4) {
                return 2;
            }
            C9721q.m38951k("NativeHelper", "orientationFromEngineToNative: Unsupported orientation = " + orientation);
            return -1;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.NativeHelper$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C3048b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12293a;

        static {
            int[] iArr = new int[AbstractC0702l.a.values().length];
            try {
                iArr[AbstractC0702l.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC0702l.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC0702l.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC0702l.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC0702l.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC0702l.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC0702l.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f12293a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.NativeHelper$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.startup.NativeHelper$gameActivity_onAppReady$2", m26366f = "NativeHelper.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3049c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12294t;

        public C3049c(InterfaceC4681b<? super C3049c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return NativeHelper.this.new C3049c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3049c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12294t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C6602u2.m27958b(NativeHelper.this.activity);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.NativeHelper$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.startup.NativeHelper$gameActivity_onScreenshotReady$1", m26366f = "NativeHelper.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3050d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12296t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f12297u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3050d(String str, InterfaceC4681b<? super C3050d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12297u = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3050d(this.f12297u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3050d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12296t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            AbstractC4298k.m21144v(this.f12297u);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.NativeHelper$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C3051e implements SystemThemeProtocol.InterfaceC3187a, InterfaceC7259h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12859m f12298a;

        public C3051e(C12859m c12859m) {
            this.f12298a = c12859m;
        }

        @Override // com.roblox.universalapp.systemtheme.SystemThemeProtocol.InterfaceC3187a
        /* JADX INFO: renamed from: a */
        public final void mo6863a(String p8) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            this.f12298a.m49234f(p8);
        }

        @Override // p638kotlin.jvm.internal.InterfaceC7259h
        /* JADX INFO: renamed from: b */
        public final InterfaceC13929b<?> mo295b() {
            return new C7265k(1, this.f12298a, C12859m.class, "onAppIconChanged", "onAppIconChanged(Ljava/lang/String;)V", 0);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof SystemThemeProtocol.InterfaceC3187a) && (obj instanceof InterfaceC7259h)) {
                return Intrinsics.m30301c(mo295b(), ((InterfaceC7259h) obj).mo295b());
            }
            return false;
        }

        public final int hashCode() {
            return mo295b().hashCode();
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.NativeHelper$f */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m29992d2 = {"com/roblox/client/startup/NativeHelper$f", "Lcom/roblox/client/d$d;", "Lcom/roblox/client/d$e;", "result", BuildConfig.FLAVOR, "a", "(Lcom/roblox/client/d$e;)V", "status", "b", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C3052f implements C2955d.d {
        public C3052f() {
        }

        @Override // com.roblox.client.C2955d.d
        /* JADX INFO: renamed from: a */
        public void mo15141a(C2955d.e result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.m15446b()) {
                NativeHelper.this.upgradeDialog.mo38880a(InterfaceC9695i.a.Optional);
                return;
            }
            if (result.m15447c()) {
                NativeHelper.this.upgradeDialog.mo38880a(InterfaceC9695i.a.Required);
            } else if (C9724t.m38980k() && result.m15445a()) {
                NativeHelper.this.upgradeDialog.mo38880a(InterfaceC9695i.a.NewApp);
                C3856b.m19640f().m19647i(NativeHelper.this.activity, C3856b.d.LOGOUT_BY_USER_IN_NATIVE);
            }
        }

        @Override // com.roblox.client.C2955d.d
        /* JADX INFO: renamed from: b */
        public void mo15142b(C2955d.e status) {
            Intrinsics.checkNotNullParameter(status, "status");
            if (C1250b1.m6809q0() && status.m15447c()) {
                NativeHelper.this.upgradeDialog.mo38880a(InterfaceC9695i.a.Required);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.NativeHelper$g */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m29992d2 = {"com/roblox/client/startup/NativeHelper$g", "Landroid/hardware/display/DisplayManager$DisplayListener;", BuildConfig.FLAVOR, "displayId", BuildConfig.FLAVOR, "onDisplayAdded", "(I)V", "onDisplayRemoved", "onDisplayChanged", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C3053g implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ DisplayManager f12300a;

        public C3053g(DisplayManager displayManager) {
            this.f12300a = displayManager;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int displayId) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int displayId) {
            Display display;
            if (displayId != 0 || (display = this.f12300a.getDisplay(0)) == null) {
                return;
            }
            NativeGLInterface.nativePassCurrentDisplayRefreshRate(DeviceUtils.getCurrentRefreshRate(display));
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int displayId) {
        }
    }

    public NativeHelper(@NotNull MainGameActivity activity, @NotNull InterfaceC9695i upgradeDialog, @NotNull C1644a adsHelper, @NotNull AbstractC1003l0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(upgradeDialog, "upgradeDialog");
        Intrinsics.checkNotNullParameter(adsHelper, "adsHelper");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.activity = activity;
        this.upgradeDialog = upgradeDialog;
        this.adsHelper = adsHelper;
        this.ioDispatcher = ioDispatcher;
        InterfaceC0710p interfaceC0710p = new InterfaceC0710p() { // from class: ik.z1
            @Override // androidx.p637lifecycle.InterfaceC0710p
            /* JADX INFO: renamed from: g */
            public final void mo3605g(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar) {
                NativeHelper.m16026e0(this.f25439a, interfaceC0716s, aVar);
            }
        };
        this.lifecycleEventObserver = interfaceC0710p;
        this.notificationObserver = new C3859e.e() { // from class: ik.a2
            @Override // dj.C3859e.e
            /* JADX INFO: renamed from: R */
            public final void mo15097R(int i10, Bundle bundle) {
                NativeHelper.m16032h0(i10, bundle);
            }
        };
        this.webViewUserAgentGetter = new NativeGLJavaInterface.WebViewUserAgentGetter() { // from class: ik.b2
            @Override // com.roblox.engine.jni.NativeGLJavaInterface.WebViewUserAgentGetter
            /* JADX INFO: renamed from: n0 */
            public final void mo15129n0() {
                NativeHelper.m16056y0(this.f25286a);
            }
        };
        this.mobileAdvertisingIdGetter = new NativeGLJavaInterface.MobileAdvertisingIdGetter() { // from class: ik.c2
            @Override // com.roblox.engine.jni.NativeGLJavaInterface.MobileAdvertisingIdGetter
            /* JADX INFO: renamed from: S */
            public final void mo15099S() {
                NativeHelper.m16030g0();
            }
        };
        activity.mo3649a().mo3678a(interfaceC0710p);
    }

    /* JADX INFO: renamed from: J */
    public static final void m16000J(NativeHelper nativeHelper) {
        InterfaceC4325x0 interfaceC4325x0 = nativeHelper.overlayEditTextController;
        if (interfaceC4325x0 != null) {
            interfaceC4325x0.mo15602a();
        }
        nativeHelper.m16058I();
    }

    /* JADX INFO: renamed from: K */
    public static final void m16001K(NativeHelper nativeHelper) {
        nativeHelper.activity.m15973r2();
    }

    /* JADX INFO: renamed from: L */
    public static final void m16002L(NativeHelper nativeHelper, String str) {
        C6560k0.m27911s(nativeHelper.activity).m27919H(str);
        if (C1336h.m7066a().mo7224W3()) {
            C3856b.m19640f().m19646h();
            nativeHelper.activity.getWindow().clearFlags(8192);
        }
        if (C1336h.m7066a().mo7078B3()) {
            if (C1336h.m7066a().mo7071A3()) {
                NativeGLInterface.screenTimeStartByGuac();
            }
            C2985b.m15663h(nativeHelper.activity);
            C2985b.m15661f(nativeHelper.activity);
        }
        nativeHelper.m16064s0();
        nativeHelper.m16062q0();
    }

    /* JADX INFO: renamed from: M */
    public static final void m16003M(NativeHelper nativeHelper) {
        if (C1336h.m7066a().mo7215V1() && !C3862h.m19727e().m19734f()) {
            C3856b.m19640f().m19652o(C3856b.d.LOGOUT_BY_USER_IN_LUA);
            C3873j.m19806e().m19811g(C1250b1.m6747O(), C1250b1.m6788g());
        }
        if (C3862h.m19727e().m19734f()) {
            C3856b.m19640f().m19647i(nativeHelper.activity, C3856b.d.LOGOUT_BY_USER_IN_LUA);
            if (C1336h.m7066a().mo7078B3() && C1336h.m7066a().mo7071A3()) {
                NativeGLInterface.screenTimeStop();
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public static final void m16004N(NativeHelper nativeHelper, String str) {
        C6560k0.m27911s(nativeHelper.activity).m27920I(str);
    }

    /* JADX INFO: renamed from: O */
    public static final void m16005O(NativeHelper nativeHelper) {
        C3856b.m19640f().m19648j(nativeHelper.activity);
    }

    /* JADX INFO: renamed from: P */
    public static final void m16006P(NativeHelper nativeHelper) {
        nativeHelper.m16061l0();
        if (C1336h.m7066a().mo7078B3()) {
            nativeHelper.m16066v0();
        }
    }

    /* JADX INFO: renamed from: Q */
    public static final void m16007Q(NativeHelper nativeHelper) {
        nativeHelper.m16058I();
        C12132b.m46742h().m46743e();
        C1326z.m6945h().m6949d().mo15284c(nativeHelper.activity);
        C11399a.m44539b().m44542e();
    }

    /* JADX INFO: renamed from: R */
    public static final void m16008R(boolean z10, NativeHelper nativeHelper, double d10) {
        if (z10) {
            nativeHelper.m16058I();
        }
        C12132b.m46742h().m46744f();
        C1326z.m6945h().m6949d().mo15288e(nativeHelper.activity, (long) d10);
        if (nativeHelper.isForeground) {
            C11399a.m44539b().m44541d(nativeHelper.activity);
        }
    }

    /* JADX INFO: renamed from: S */
    public static final void m16009S(Context context, NativeHelper nativeHelper) {
        NativeGLInterface.nativeSetAppPreviousExitReasons(C6598t2.m27953a(context));
        C4240f.m20851h().m20855i(context);
        boolean zMo7140K2 = C1336h.m7066a().mo7140K2();
        if (zMo7140K2) {
            LoggingProtocol.m16516i("fmod_init_begin", 0L, 2, null);
        }
        FMOD.init(nativeHelper.activity);
        if (zMo7140K2) {
            LoggingProtocol.m16516i("fmod_init_end", 0L, 2, null);
        }
        C1250b1.m6762V0();
        NativeSettingsInterface.nativeSetPreferencesFile(C9730z.m38992e(nativeHelper.activity).m38995f());
        C13274b.m50707f().m50717m(nativeHelper.activity);
        C6560k0.m27912w(context);
        if (nativeHelper.appHangMonitor == null) {
            AppHangMonitor appHangMonitor = new AppHangMonitor();
            appHangMonitor.m16330c();
            if (nativeHelper.isVisible) {
                appHangMonitor.m16329b();
            }
            nativeHelper.appHangMonitor = appHangMonitor;
        }
        nativeHelper.activity.m15966k2();
        C13298g.m50776G().m50810w();
        C5252j c5252jM24312j = C5252j.m24312j();
        if (c5252jM24312j.m24314f()) {
            c5252jM24312j.m24317i(context);
        }
        C1326z.m6945h().m6949d().mo15280a(nativeHelper.activity);
        if (C1336h.m7066a().mo7402v2() && Intrinsics.m30301c(Environment.getExternalStorageState(), "mounted")) {
            File externalFilesDir = nativeHelper.activity.getExternalFilesDir(null);
            NativeSettingsInterface.nativeSetExternalDirectory(externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null);
        }
        if (C1336h.m7066a().mo7212U5()) {
            Intrinsics.checkNotNull(context);
            C7581i.m31426m(context);
        }
        if (C1336h.m7066a().mo7232X4()) {
            C12589c.m48190c(context);
        }
    }

    /* JADX INFO: renamed from: T */
    public static final void m16010T(NativeHelper nativeHelper) {
        nativeHelper.m16058I();
        if (nativeHelper.isInExperience) {
            nativeHelper.activity.m15973r2();
        }
        C3054a.m16095n();
    }

    /* JADX INFO: renamed from: U */
    public static final void m16011U(NativeHelper nativeHelper) {
        nativeHelper.activity.reportFullyDrawn();
        if (C1336h.m7066a().mo7212U5()) {
            nativeHelper.activity.mo3649a().mo3681d(C7581i.f28899a);
            C7581i.m31428o(nativeHelper.activity);
        }
    }

    /* JADX INFO: renamed from: V */
    public static final void m16012V(NativeHelper nativeHelper) {
        C7581i.m31429p(nativeHelper.activity);
    }

    /* JADX INFO: renamed from: W */
    public static final void m16013W(NativeHelper nativeHelper, String str) {
        InterfaceC4325x0 interfaceC4325x0 = nativeHelper.overlayEditTextController;
        if (interfaceC4325x0 != null) {
            interfaceC4325x0.mo15605d(str);
        }
    }

    /* JADX INFO: renamed from: X */
    public static final void m16014X(NativeHelper nativeHelper) {
        InterfaceC4325x0 interfaceC4325x0 = nativeHelper.overlayEditTextController;
        if (interfaceC4325x0 != null) {
            interfaceC4325x0.mo15604c();
        }
    }

    /* JADX INFO: renamed from: Y */
    public static final void m16015Y(NativeHelper nativeHelper) {
        ViewOnTouchListenerC11751f viewOnTouchListenerC11751f = nativeHelper.inputListener;
        if (viewOnTouchListenerC11751f != null) {
            viewOnTouchListenerC11751f.m45517H(true);
        }
    }

    /* JADX INFO: renamed from: Z */
    public static final void m16016Z(NativeHelper nativeHelper) {
        nativeHelper.activity.recreate();
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m16018a0(NativeHelper nativeHelper) {
        C13865f.m52474f(nativeHelper.activity, nativeHelper.contentViewId);
    }

    /* JADX INFO: renamed from: b0 */
    public static final void m16020b0(NativeHelper nativeHelper, int i10) {
        nativeHelper.activity.setRequestedOrientation(i10);
    }

    /* JADX INFO: renamed from: c0 */
    public static final void m16022c0(int i10, NativeHelper nativeHelper, int i11, String str, String str2) {
        if (i10 != 0) {
            C3861g.m19667b().m19717q("Android-AppLogin-BrowserTracker-Failed");
            nativeHelper.m16059i0();
            return;
        }
        C2955d.e eVar = new C2955d.e();
        if (i11 == 1) {
            eVar.m15448d();
        } else if (i11 != 2) {
            eVar.m15450f();
        } else {
            eVar.m15449e();
        }
        eVar.f11668b = str;
        eVar.f11669c = str2;
        C3861g.m19667b().m19717q("Android-AppLogin-BrowserTracker-Success");
        if (C1336h.m7066a().mo7078B3()) {
            C1312u0.m6889b(nativeHelper.activity, "appLaunch");
            if (nativeHelper.activity.m15978x2()) {
                C1312u0.m6889b(nativeHelper.activity, "protocolLaunch");
            }
        }
        if (eVar.m15446b() || eVar.m15447c()) {
            C2955d.m15436e().m15441g(eVar);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static final void m16024d0(byte[] bArr, NativeHelper nativeHelper, long j10, boolean z10, NativeTextBoxInfo nativeTextBoxInfo) {
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        String str = new String(bArr, UTF_8);
        InterfaceC4325x0 interfaceC4325x0 = nativeHelper.overlayEditTextController;
        if (interfaceC4325x0 != null) {
            interfaceC4325x0.mo15603b(j10, z10, str, nativeTextBoxInfo);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m16026e0(NativeHelper nativeHelper, InterfaceC0716s owner, AbstractC0702l.a event) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(event, "event");
        C9721q.m38942b("NativeHelper", "onStateChanged: event: " + event);
        switch (C3048b.f12293a[event.ordinal()]) {
            case 1:
                C13274b.m50707f().m50725u(nativeHelper.activity);
                NativeLocaleJavaInterface.setImplementation(new C12108a());
                C3859e.m19659c().m19661d(nativeHelper.activity);
                C9721q.m38942b("NativeHelper", "Initializing RTC audio manager.");
                InterfaceC6515a interfaceC6515aM6948c = C1326z.m6945h().m6948c(nativeHelper.activity.getApplicationContext());
                interfaceC6515aM6948c.mo27862b(nativeHelper.activity);
                nativeHelper.rtcAudioManager = interfaceC6515aM6948c;
                if (C1336h.m7066a().mo7224W3() && !C3856b.m19642m()) {
                    nativeHelper.activity.getWindow().addFlags(8192);
                }
                if (C1336h.m7066a().mo7212U5()) {
                    nativeHelper.activity.mo3649a().mo3678a(C7581i.f28899a);
                }
                if (C1336h.m7066a().mo7405v5()) {
                    if (C1336h.m7066a().mo7381s2()) {
                        nativeHelper.activity.mo3649a().mo3678a(C11005g.f40670a);
                    } else {
                        nativeHelper.activity.mo3649a().mo3678a(C11002d.f40665a);
                    }
                }
                MediaPickerProtocol.m16402o().m16406l(nativeHelper.activity);
                C1326z.m6945h().m6952g().m48275n(nativeHelper.activity);
                NativeGLJavaInterface.setWebviewUserAgentGetter(nativeHelper.webViewUserAgentGetter);
                NativeGLJavaInterface.setMobileAdvertisingIdGetter(nativeHelper.mobileAdvertisingIdGetter);
                C8770c.m36077c().m36089m();
                nativeHelper.adsHelper.m8997d(nativeHelper.activity);
                if (C0195k.m647a()) {
                    C0192h.m632r(C7209j0.m30113g(new Pair("webrtcsdk", new ExpBackOffRetryPolicy(3, 2000L))));
                    C9721q.m38948h("NativeHelper", "Requesting WebRTC SDK module download immediately.");
                    C0192h.m627m("webrtcsdk");
                }
                if (C9726v.m38984b()) {
                    C9726v.m38983a(C0192h.f579a, "NativeHelper");
                    owner.mo3649a().mo3678a(FacialAgeEstimationProtocol.INSTANCE);
                }
                if (C1336h.m7066a().mo7244Z2()) {
                    nativeHelper.activity.mo3649a().mo3678a(C4321v0.f17773a);
                }
                if (C1336h.m7066a().mo7186R() || C1336h.m7066a().mo7307h5()) {
                    nativeHelper.activity.mo3649a().mo3678a(DeviceDisplayHandler.INSTANCE);
                }
                if (C1336h.m7066a().mo7352o1()) {
                    nativeHelper.activity.mo3649a().mo3678a(ExternalIdentityHandler.INSTANCE);
                }
                if (C1336h.m7066a().mo7078B3()) {
                    nativeHelper.activity.mo3649a().mo3678a(C12617b.m48252a());
                    nativeHelper.m16065t0();
                    return;
                }
                return;
            case 2:
                nativeHelper.isVisible = true;
                if (C1336h.m7066a().mo7078B3() && C1336h.m7066a().mo7094D5()) {
                    NativeReportingInterface.setAppSuspended(false);
                }
                C1676a.m9114c().m9115a();
                nativeHelper.m16064s0();
                C3871h.m19797j().m19799k(f12270w);
                if (C1336h.m7066a().mo7215V1() && C3868e.m19766o()) {
                    C3871h.m19797j().m19802n(C1250b1.m6788g());
                }
                C3861g.m19667b().m19709i0();
                C8426c.m34652d().m34663n(nativeHelper);
                AppHangMonitor appHangMonitor = nativeHelper.appHangMonitor;
                if (appHangMonitor != null) {
                    appHangMonitor.m16329b();
                }
                C12132b.m46742h().m46743e();
                C13298g.m50776G().m50788H(nativeHelper.activity);
                return;
            case 3:
                nativeHelper.isForeground = true;
                nativeHelper.m16058I();
                nativeHelper.m16062q0();
                nativeHelper.m16061l0();
                ViewOnTouchListenerC11751f viewOnTouchListenerC11751f = nativeHelper.inputListener;
                if (viewOnTouchListenerC11751f != null) {
                    viewOnTouchListenerC11751f.m45517H(false);
                }
                INSTANCE.m16071c(nativeHelper.activity, event);
                C8112c.m32953i().m32958j(nativeHelper.activity);
                C11006a.m43341k().m43343l(nativeHelper.activity, new Intent(nativeHelper.activity, (Class<?>) ShareAppChosenReceiver.class), 20124, new C11006a.g() { // from class: ik.i2
                    @Override // sm.C11006a.g
                    /* JADX INFO: renamed from: a */
                    public final void mo6860a(String str, String str2) {
                        NativeHelper.m16028f0(str, str2);
                    }
                });
                return;
            case 4:
                nativeHelper.isForeground = false;
                ViewOnTouchListenerC11751f viewOnTouchListenerC11751f2 = nativeHelper.inputListener;
                if (viewOnTouchListenerC11751f2 != null) {
                    viewOnTouchListenerC11751f2.m45518I();
                }
                C11399a.m44539b().m44542e();
                C8112c.m32953i().m32959k(nativeHelper.activity);
                C11006a.m43341k().m43344m();
                return;
            case 5:
                nativeHelper.isVisible = false;
                if (C1336h.m7066a().mo7078B3() && C1336h.m7066a().mo7094D5() && !nativeHelper.isInExperience) {
                    NativeReportingInterface.setAppSuspended(true);
                }
                C8426c.m34652d().m34665p(nativeHelper);
                C1676a.m9114c().m9116b();
                C3859e.m19659c().m19664g(nativeHelper.notificationObserver);
                INSTANCE.m16071c(nativeHelper.activity, event);
                C3871h.m19797j().m19801m(f12270w);
                AppHangMonitor appHangMonitor2 = nativeHelper.appHangMonitor;
                if (appHangMonitor2 != null) {
                    appHangMonitor2.m16328a();
                }
                C12132b.m46742h().m46744f();
                C13298g.m50776G().m50789I();
                return;
            case 6:
                C9721q.m38942b("NativeHelper", "Disposing RTC audio manager.");
                InterfaceC6515a interfaceC6515a = nativeHelper.rtcAudioManager;
                if (interfaceC6515a != null) {
                    interfaceC6515a.mo27861a();
                }
                nativeHelper.rtcAudioManager = null;
                NativeGLJavaInterface.setWebviewUserAgentGetter(null);
                NativeGLJavaInterface.setMobileAdvertisingIdGetter(null);
                nativeHelper.adsHelper.m8998e();
                nativeHelper.m16068x0();
                nativeHelper.m16067w0();
                return;
            case 7:
                return;
            default:
                throw new C13944l();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m16028f0(String str, String str2) {
        C6209a.m26896c(str, str2);
    }

    /* JADX INFO: renamed from: g0 */
    public static final void m16030g0() {
        NativeGLInterface.setMobileAdvertisingId(C9704c.m38900d());
    }

    /* JADX INFO: renamed from: h0 */
    public static final void m16032h0(int i10, Bundle bundle) {
        if (i10 != 2) {
            if (i10 != 101) {
                throw new IllegalStateException("Unhandled notificationId");
            }
            C9721q.m38945e("NativeHelper", "handleNotification: Start PlaceID event...");
            throw new IllegalStateException("Error: Notification 'Start PlaceID' still needs to be handled.");
        }
        C3856b.d dVarM19641g = C3856b.m19641g(bundle);
        C9721q.m38942b("NativeHelper", "handleNotification: Logout event. type = " + dVarM19641g);
        if (!C1336h.m7066a().mo7078B3() || dVarM19641g == C3856b.d.LOGOUT_BY_USER_IN_LUA) {
            return;
        }
        NativeGLInterface.nativeAppBridgeV2UserDidLogout();
        MemStorage.fire("NativeShellEvent", "NETWORK_ERROR_401");
    }

    /* JADX INFO: renamed from: j0 */
    public static final void m16035j0(NativeHelper nativeHelper) {
        C4240f.m20851h().m20855i(nativeHelper.activity.getApplicationContext());
        nativeHelper.activity.m15960I();
    }

    /* JADX INFO: renamed from: m0 */
    public static final void m16039m0() {
        C9721q.m38948h("NativeHelper", "Requesting permissions for MediaPickerProtocol");
        C1326z.m6945h().m6955k().m7498O(new String[]{EnumC1361o.MEDIA_PICKER.toString()});
    }

    /* JADX INFO: renamed from: n0 */
    public static final void m16041n0(NativeHelper nativeHelper, final String str) {
        nativeHelper.activity.runOnUiThread(new Runnable() { // from class: ik.h2
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16043o0(str);
            }
        });
    }

    /* JADX INFO: renamed from: o0 */
    public static final void m16043o0(String str) {
        C8770c.m36077c().m36097u(EnumC1675a.INSTANCE.m9113a(str));
    }

    /* JADX INFO: renamed from: p0 */
    public static final void m16045p0(NativeHelper nativeHelper, boolean z10) {
        C12849c.f47115a.m49195j(z10);
        C12848b.f47114a.m49186b(nativeHelper.activity, z10);
    }

    /* JADX INFO: renamed from: u0 */
    public static final void m16051u0() {
        C9721q.m38948h("NativeHelper", "(callback) onCookieChanged: Update cookies (from web) => engine.");
        if (C1336h.m7066a().mo7215V1()) {
            C1250b1.m6724C0();
        }
        C1250b1.m6758T0();
    }

    /* JADX INFO: renamed from: y0 */
    public static final void m16056y0(NativeHelper nativeHelper) {
        if (C1336h.m7066a().mo7332l2()) {
            NativeGLInterface.setWebviewUserAgent(C6602u2.m27959c(nativeHelper.activity));
        } else {
            NativeGLInterface.setWebviewUserAgent(WebSettings.getDefaultUserAgent(nativeHelper.activity));
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m16058I() {
        boolean z10 = false;
        boolean z11 = this.activity.getResources().getConfiguration().orientation == 2;
        if (C1250b1.m6799l0() && z11) {
            z10 = true;
        }
        C9721q.m38942b("NativeHelper", "adjustWindowInsets: isForeground=" + this.isForeground + ", isInExperience=" + this.isInExperience + ", isLandscape=" + z11 + ", shouldHideInLandscape=" + z10);
        if (this.isInExperience || z10) {
            Window window = this.activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            C1259d2.m6831b(window);
        } else {
            Window window2 = this.activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
            C1259d2.m6832c(window2);
        }
    }

    @Keep
    @NotNull
    public final String[] gameActivity_getShellFlagKeys() {
        Set<Map.Entry<String, C2962a>> setMo7065Z3 = C1336h.m7066a().mo7065Z3();
        Intrinsics.checkNotNullExpressionValue(setMo7065Z3, "getEntrySet(...)");
        Set<Map.Entry<String, C2962a>> set = setMo7065Z3;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNull(entry);
            arrayList.add(C12587a.m48185d((String) entry.getKey(), (C2962a) entry.getValue()));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Keep
    public final void gameActivity_hideKeyboard() {
        this.activity.runOnUiThread(new Runnable() { // from class: ik.y1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16000J(this.f25435a);
            }
        });
    }

    @Keep
    public final void gameActivity_onAppReady(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C9721q.m38942b("NativeHelper", "gameActivity_onAppReady: data = " + data);
        this.activity.runOnUiThread(new Runnable() { // from class: ik.q1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16001K(this.f25369a);
            }
        });
        if (Intrinsics.m30301c(data, "Push")) {
            C1326z.m6945h().m6955k().m7500Q(this.activity.getApplicationContext());
        }
        if (C1336h.m7066a().mo7332l2()) {
            C0997k.m5804d(C1025q0.m5911a(this.ioDispatcher), null, null, new C3049c(null), 3, null);
        }
    }

    @Keep
    public final void gameActivity_onDidLogInReceived(@NotNull final String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C9721q.m38942b("NativeHelper", "gameActivity_onDidLogInReceived: data = " + data);
        this.activity.runOnUiThread(new Runnable() { // from class: ik.u1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16002L(this.f25400a, data);
            }
        });
    }

    @Keep
    public final void gameActivity_onDidLogOutReceived() {
        C9721q.m38942b("NativeHelper", "gameActivity_onDidLogOutReceived:");
        this.activity.runOnUiThread(new Runnable() { // from class: ik.x1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16003M(this.f25433a);
            }
        });
    }

    @Keep
    public final void gameActivity_onDidSignUp(@NotNull final String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C9721q.m38942b("NativeHelper", "gameActivity_onDidSignUp: data = " + data);
        this.activity.runOnUiThread(new Runnable() { // from class: ik.r1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16004N(this.f25378a, data);
            }
        });
    }

    @Keep
    public final void gameActivity_onDidSwitchAccountReceived() {
        C9721q.m38942b("NativeHelper", "gameActivity_onDidSwitchAccountReceived:");
        this.activity.runOnUiThread(new Runnable() { // from class: ik.m1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16005O(this.f25348a);
            }
        });
    }

    @Keep
    public final void gameActivity_onEngineInitialized() {
        C9721q.m38942b("NativeHelper", "gameActivity_onEngineInitialized:");
        this.isEngineInitialized = true;
        if (this.enableConnectivityV2ForAndroid) {
            Context applicationContext = this.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            ConnectivityV2Monitor.setup(applicationContext);
        }
        if (CallingHandler.isCallingEnabled()) {
            Context applicationContext2 = this.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            CallingHandler.setup(applicationContext2);
        }
        this.activity.runOnUiThread(new Runnable() { // from class: ik.l1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16006P(this.f25346a);
            }
        });
    }

    @Keep
    public final void gameActivity_onExperienceStart() {
        C9721q.m38942b("NativeHelper", "gameActivity_onExperienceStart:");
        this.isInExperience = true;
        C5934a.f23032a.m26185b(true);
        this.activity.runOnUiThread(new Runnable() { // from class: ik.k2
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16007Q(this.f25345a);
            }
        });
    }

    @Keep
    public final void gameActivity_onExperienceStop(final double timeInMs) {
        C9721q.m38942b("NativeHelper", "gameActivity_onExperienceStop:");
        final boolean zMo7078B3 = C1336h.m7066a().mo7078B3();
        if (zMo7078B3) {
            this.isInExperience = false;
            C5934a.f23032a.m26185b(false);
        }
        this.activity.runOnUiThread(new Runnable() { // from class: ik.w1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16008R(zMo7078B3, this, timeInMs);
            }
        });
    }

    @Keep
    public final void gameActivity_onFlagsFailed() {
        C9721q.m38942b("NativeHelper", "gameActivity_onFlagsFailed:");
        m16059i0();
    }

    @Keep
    public final void gameActivity_onFlagsLoaded(@NotNull ByteBuffer flagsBuffer) {
        PowerManager powerManager;
        Intrinsics.checkNotNullParameter(flagsBuffer, "flagsBuffer");
        C9721q.m38942b("NativeHelper", "gameActivity_onFlagsLoaded: size = " + flagsBuffer.remaining());
        String string = StandardCharsets.UTF_8.newDecoder().decode(flagsBuffer).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final Context applicationContext = this.activity.getApplicationContext();
        C3054a.m16078F(string, applicationContext);
        C3054a.m16074B(applicationContext);
        this.enableConnectivityV2ForAndroid = C1336h.m7066a().mo7361p3();
        if (C1336h.m7066a().mo7078B3() && Build.VERSION.SDK_INT >= 29 && (powerManager = (PowerManager) this.activity.getSystemService(PowerManager.class)) != null) {
            LoggingProtocol.m16515h("android_thermal_throttling", ((long) powerManager.getCurrentThermalStatus()) + 1000);
        }
        NativeAppBridgeInterface.setEnableConnectivityV2ForAndroid(this.enableConnectivityV2ForAndroid);
        C3054a.m16088g(applicationContext);
        this.activity.runOnUiThread(new Runnable() { // from class: ik.o1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16009S(applicationContext, this);
            }
        });
    }

    @Keep
    public final void gameActivity_onGameLoaded(long placeId) {
        C9721q.m38948h("NativeHelper", "gameActivity_onGameLoaded: placeId = " + placeId);
        boolean z10 = placeId > 0;
        this.isInExperience = z10;
        C5934a.f23032a.m26185b(z10);
        if (C1336h.m7066a().mo7376r4() && this.isInExperience) {
            LoggingProtocol.m16516i("native_experience_start", 0L, 2, null);
        }
        this.activity.runOnUiThread(new Runnable() { // from class: ik.k1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16010T(this.f25344a);
            }
        });
    }

    @Keep
    public final void gameActivity_onGameStreamingStatusChanged(@NotNull String data) {
        Object objM52691b;
        Intrinsics.checkNotNullParameter(data, "data");
        if (C1336h.m7066a().mo7222W1()) {
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                if (new JSONObject(data).optBoolean("inGameStreaming", false)) {
                    C4311q0.m21203f(this.activity);
                } else {
                    C4311q0.m21206i(this.activity);
                }
                objM52691b = C13946n.m52691b(Unit.f28062a);
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            Throwable thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                C9721q.m38945e("NativeHelper", "Failed to parse GAME_STREAMING_STATUS_CHANGED: " + thM52694e.getMessage());
            }
        }
    }

    @Keep
    public final void gameActivity_onHomePageInteractive() {
        C9721q.m38942b("NativeHelper", "gameActivity_onHomePageInteractive:");
        if (C1336h.m7066a().mo7078B3()) {
            this.activity.runOnUiThread(new Runnable() { // from class: ik.v1
                @Override // java.lang.Runnable
                public final void run() {
                    NativeHelper.m16011U(this.f25406a);
                }
            });
            C3054a.m16095n();
            if (C1336h.m7066a().mo7408w1()) {
                FlagCacheUtils.flushRetryDialogTelemetry();
            }
        }
    }

    @Keep
    public final void gameActivity_onHomePageLoaded() {
        C9721q.m38942b("NativeHelper", "gameActivity_onHomePageLoaded:");
        if (C1336h.m7066a().mo7078B3()) {
            if (C1336h.m7066a().mo7325k2()) {
                C4250k.m20893q().m20903k("luaHomeScreen");
            }
            Context applicationContext = this.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            FlagCacheUtils.flushPendingVersionBWrite(applicationContext);
            FlagCacheUtils.flushPendingVersionBTelemetry();
            if (C1336h.m7066a().mo7273d1()) {
                C0186b.m607c();
            }
            if (C1336h.m7066a().mo7212U5()) {
                this.activity.runOnUiThread(new Runnable() { // from class: ik.g2
                    @Override // java.lang.Runnable
                    public final void run() {
                        NativeHelper.m16012V(this.f25305a);
                    }
                });
            }
        }
    }

    @Keep
    public final void gameActivity_onLuaAppDidReturn() {
        C9721q.m38942b("NativeHelper", "gameActivity_onLuaAppDidReturn:");
        this.activity.requestOrientationAsDefault();
    }

    @Keep
    public final void gameActivity_onLuaTextBoxChanged(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.activity.runOnUiThread(new Runnable() { // from class: ik.o2
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16013W(this.f25358a, value);
            }
        });
    }

    @Keep
    public final void gameActivity_onLuaTextBoxPropertyChanged() {
        this.activity.runOnUiThread(new Runnable() { // from class: ik.j2
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16014X(this.f25315a);
            }
        });
    }

    @Keep
    public final void gameActivity_onMotionEventListening(@NotNull String motionType) {
        Intrinsics.checkNotNullParameter(motionType, "motionType");
        this.activity.runOnUiThread(new Runnable() { // from class: ik.n1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16015Y(this.f25353a);
            }
        });
    }

    @Keep
    public final void gameActivity_onRestartLuaApp() {
        this.activity.runOnUiThread(new Runnable() { // from class: ik.t1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16016Z(this.f25395a);
            }
        });
    }

    @Keep
    public final void gameActivity_onScanQrCode() {
        this.activity.runOnUiThread(new Runnable() { // from class: ik.p1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16018a0(this.f25362a);
            }
        });
    }

    @Keep
    public final void gameActivity_onScreenOrientationChanged(int orientation, boolean inExperience) {
        if (!inExperience) {
            C9721q.m38948h("NativeHelper", "gameActivity_onScreenOrientationChanged: (In-App) request the default Orientation.");
            this.activity.requestOrientationAsDefault();
            return;
        }
        final int iM16072d = INSTANCE.m16072d(orientation);
        if (iM16072d != -1) {
            C9721q.m38948h("NativeHelper", "gameActivity_onScreenOrientationChanged: orientation:" + orientation + " => " + iM16072d);
            this.activity.runOnUiThread(new Runnable() { // from class: ik.m2
                @Override // java.lang.Runnable
                public final void run() {
                    NativeHelper.m16020b0(this.f25349a, iM16072d);
                }
            });
        }
    }

    @Keep
    public final void gameActivity_onScreenshotReady(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C0997k.m5804d(C1025q0.m5911a(this.ioDispatcher), null, null, new C3050d(path, null), 3, null);
    }

    @Keep
    public final void gameActivity_setAppUpgradeStatus(final int result, final int upgradeStatusCode, @NotNull final String apkUrl, @NotNull final String apkCheckSum) {
        Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
        Intrinsics.checkNotNullParameter(apkCheckSum, "apkCheckSum");
        this.activity.runOnUiThread(new Runnable() { // from class: ik.s1
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16022c0(result, this, upgradeStatusCode, apkUrl, apkCheckSum);
            }
        });
    }

    @Keep
    public final void gameActivity_setBrowserTrackerId(long browserTrackerId) {
        C9721q.m38942b("NativeHelper", "gameActivity_setBrowserTrackerId:");
        if (C1336h.m7066a().mo7078B3()) {
            C1250b1.f5126u = browserTrackerId;
            if (C1336h.m7066a().mo7212U5()) {
                Context applicationContext = this.activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                C7581i.m31427n(applicationContext, browserTrackerId);
            }
        }
    }

    @Keep
    public final void gameActivity_showKeyboard(final long textBox, final boolean showNativeInput, @NotNull final byte[] byteArrayFromTextBox, @NotNull final NativeTextBoxInfo textBoxInfo) {
        Intrinsics.checkNotNullParameter(byteArrayFromTextBox, "byteArrayFromTextBox");
        Intrinsics.checkNotNullParameter(textBoxInfo, "textBoxInfo");
        this.activity.runOnUiThread(new Runnable() { // from class: ik.p2
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16024d0(byteArrayFromTextBox, this, textBox, showNativeInput, textBoxInfo);
            }
        });
    }

    /* JADX INFO: renamed from: i0 */
    public final void m16059i0() {
        LoggingProtocol.m16516i("init_failure", 0L, 2, null);
        this.activity.runOnUiThread(new Runnable() { // from class: ik.l2
            @Override // java.lang.Runnable
            public final void run() {
                NativeHelper.m16035j0(this.f25347a);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public final void m16060k0() {
        m16058I();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m16061l0() {
        C9721q.m38942b("NativeHelper", "onForegroundOrEngineInitialized: isForeground = " + this.isForeground + ", isEngineInitialized = " + this.isEngineInitialized);
        if (this.isForeground && this.isEngineInitialized) {
            MediaPickerProtocol.m16402o().m16407m(this.activity, new InterfaceC13872f() { // from class: ik.d2
                @Override // p627zl.InterfaceC13872f
                /* JADX INFO: renamed from: a */
                public final void mo27885a() {
                    NativeHelper.m16039m0();
                }
            });
            C11399a.m44539b().m44541d(this.activity);
            AbstractC0702l abstractC0702lMo3649a = this.activity.mo3649a();
            SystemThemeProtocol systemThemeProtocol = SystemThemeProtocol.f12888a;
            abstractC0702lMo3649a.mo3678a(systemThemeProtocol);
            systemThemeProtocol.m16578O(new SystemThemeProtocol.InterfaceC3190d() { // from class: ik.e2
                @Override // com.roblox.universalapp.systemtheme.SystemThemeProtocol.InterfaceC3190d
                /* JADX INFO: renamed from: a */
                public final void mo6862a(String str) {
                    NativeHelper.m16041n0(this.f25295a, str);
                }
            });
            if (C1336h.m7066a().mo7285e5()) {
                systemThemeProtocol.m16575H(new C3051e(C12859m.f47134a));
            } else if (C1336h.m7066a().mo7242Z0()) {
                systemThemeProtocol.m16576K(new SystemThemeProtocol.InterfaceC3188b() { // from class: ik.f2
                    @Override // com.roblox.universalapp.systemtheme.SystemThemeProtocol.InterfaceC3188b
                    /* JADX INFO: renamed from: a */
                    public final void mo6829a(boolean z10) {
                        NativeHelper.m16045p0(this.f25301a, z10);
                    }
                });
            }
            if (C1336h.m7066a().mo7333l3()) {
                this.activity.mo3649a().mo3678a(AppRatingPromptHandler.f12854a);
            }
            if (C1336h.m7066a().mo7257b1()) {
                this.activity.mo3649a().mo3678a(PinShortcutHandler.INSTANCE);
            }
            if (C1336h.m7066a().mo7150L5()) {
                this.activity.mo3649a().mo3678a(RecentlyPlayedWidgetHandler.INSTANCE);
            }
        }
    }

    @InterfaceC8433j(threadMode = ThreadMode.MAIN)
    @Keep
    public final void onCodeParsedFromSMS(@NotNull C13271j event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C9721q.m38948h("NativeHelper", "SMS code received.");
        C9721q.m38948h("NativeHelper", "Calling IdentityProtocol to parse OTP.");
        C1326z.m6945h().m6952g().m48276o(event.f48560a);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m16062q0() {
        C9721q.m38942b("NativeHelper", "onForegroundOrLogin: isForeground = " + this.isForeground + ", isLoggedIn = " + C3862h.m19727e().m19734f());
        if (this.isForeground) {
            C2955d.m15436e().m15437b(new C3052f());
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m16063r0(int contentViewId, @NotNull SurfaceView surfaceView, @NotNull RbxKeyboard rbxEditText, @NotNull ViewOnTouchListenerC11751f.f inputAdapter) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(rbxEditText, "rbxEditText");
        Intrinsics.checkNotNullParameter(inputAdapter, "inputAdapter");
        this.contentViewId = contentViewId;
        ViewOnTouchListenerC11751f viewOnTouchListenerC11751f = this.inputListener;
        if (viewOnTouchListenerC11751f != null) {
            viewOnTouchListenerC11751f.m45518I();
        }
        ViewOnTouchListenerC11751f viewOnTouchListenerC11751f2 = new ViewOnTouchListenerC11751f(this.activity, surfaceView, inputAdapter);
        this.inputListener = viewOnTouchListenerC11751f2;
        surfaceView.setOnTouchListener(viewOnTouchListenerC11751f2);
        this.overlayEditTextController = new C4313r0(rbxEditText);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m16064s0() {
        C9721q.m38942b("NativeHelper", "onVisibleOrLogin: isVisible = " + this.isVisible + ", isLoggedIn = " + C3862h.m19727e().m19734f());
        if (this.isVisible && C3862h.m19727e().m19734f()) {
            C3859e.m19659c().m19660b(this.notificationObserver);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m16065t0() {
        DisplayManager displayManager = (DisplayManager) this.activity.getSystemService(DisplayManager.class);
        if (displayManager == null) {
            return;
        }
        C3053g c3053g = new C3053g(displayManager);
        displayManager.registerDisplayListener(c3053g, null);
        this.displayListener = c3053g;
        Display display = displayManager.getDisplay(0);
        if (display == null) {
            return;
        }
        NativeGLInterface.nativePassCurrentDisplayRefreshRate(DeviceUtils.getCurrentRefreshRate(display));
        NativeGLInterface.nativePassSupportedRefreshRates(DeviceUtils.getSupportedRefreshRates(display));
    }

    /* JADX INFO: renamed from: v0 */
    public final void m16066v0() {
        if (this.activity.isDestroyed()) {
            return;
        }
        if (this.batteryStatusObserver == null) {
            C4294i c4294i = new C4294i(this.activity.getApplicationContext());
            c4294i.m21106i();
            this.batteryStatusObserver = c4294i;
        }
        if (this.thermalStatusObserver == null) {
            C4279a1 c4279a1 = new C4279a1(this.activity.getApplicationContext());
            c4279a1.m21056a();
            this.thermalStatusObserver = c4279a1;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m16067w0() {
        C4294i c4294i = this.batteryStatusObserver;
        if (c4294i != null) {
            c4294i.m21107j();
        }
        this.batteryStatusObserver = null;
        C4279a1 c4279a1 = this.thermalStatusObserver;
        if (c4279a1 != null) {
            c4279a1.m21057b();
        }
        this.thermalStatusObserver = null;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m16068x0() {
        DisplayManager displayManager;
        DisplayManager.DisplayListener displayListener = this.displayListener;
        if (displayListener != null && (displayManager = (DisplayManager) this.activity.getSystemService(DisplayManager.class)) != null) {
            displayManager.unregisterDisplayListener(displayListener);
        }
        this.displayListener = null;
    }

    public /* synthetic */ NativeHelper(MainGameActivity mainGameActivity, InterfaceC9695i interfaceC9695i, C1644a c1644a, AbstractC1003l0 abstractC1003l0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mainGameActivity, interfaceC9695i, c1644a, (i10 & 8) != 0 ? C0979g1.m5662b() : abstractC1003l0);
    }
}
