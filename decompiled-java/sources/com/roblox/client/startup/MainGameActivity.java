package com.roblox.client.startup;

import ai.C0194j;
import am.C0209d;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.appcompat.app.DialogInterfaceC0220a;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0695h0;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bh.C1250b1;
import bh.C1291n0;
import bh.C1294o0;
import bh.C1299q;
import bh.C1303r0;
import bh.C1312u0;
import bh.C1326z;
import bi.C1336h;
import ch.C1644a;
import com.github.luben.zstd.BuildConfig;
import com.google.androidgamesdk.GameActivity;
import com.roblox.client.AbstractActivityC2942b;
import com.roblox.client.RbxKeyboard;
import com.roblox.client.analytics.TelemetryFlushWorker;
import com.roblox.client.components.LoadingBar;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.flags.C2962a;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.client.pushnotification.actions.C3003a;
import com.roblox.client.startup.MainGameActivity;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.engine.jni.NativeReportingInterface;
import com.roblox.engine.jni.NativeSettingsInterface;
import com.roblox.engine.jni.autovalue.InitParams;
import com.roblox.engine.jni.autovalue.NativePurchaseContext;
import com.roblox.protocols.systemdialog.PlatformSystemDialogHandler;
import com.roblox.universalapp.logging.LoggingProtocol;
import com.roblox.universalapp.systemtheme.SystemThemeProtocol;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import dj.C3856b;
import dj.C3861g;
import dj.C3862h;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hk.C6209a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p089e.AbstractC3979m0;
import p089e.C3987q0;
import p089e.C4000x;
import p104eh.C4250k;
import p104eh.C4258o;
import p105ei.C4288f;
import p105ei.C4308p;
import p105ei.InterfaceC4310q;
import p107ek.C4331a;
import p133fh.C5218b;
import p140fu.C5447c;
import p200ik.C6520a0;
import p200ik.C6560k0;
import p200ik.C6576o0;
import p200ik.C6594s2;
import p295mj.InterfaceC8086a;
import p309nh.C8720e;
import p310nj.C8729a0;
import p310nj.C8752m;
import p337oh.C9696j;
import p340ok.AsyncTaskC9700a;
import p340ok.C9704c;
import p340ok.C9712h;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.C9727w;
import p340ok.C9728x;
import p422rj.C10758r;
import p422rj.C10761u;
import p422rj.C10763w;
import p422rj.C10764x;
import p479ui.C11702a;
import p505vj.AbstractC12118h;
import p532wh.C12588b;
import p535wk.C12612a;
import p567xm.C12880a;
import p594yi.C13274b;
import p594yi.C13278f;
import p598ym.C13298g;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13950r;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sm.C11006a;
import uk.C11748c;
import uk.C11753h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ²\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002³\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0007H\u0003¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0006J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0006J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0006J\u0019\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-H\u0014¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00072\u0006\u00101\u001a\u00020\tH\u0014¢\u0006\u0004\b2\u0010\fJ\u0017\u00103\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b3\u0010\u0016J\u000f\u00104\u001a\u00020\u0007H\u0014¢\u0006\u0004\b4\u0010\u0006J\u000f\u00105\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u0010\u0006J\u0017\u00108\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00072\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b:\u00109J\u000f\u0010;\u001a\u00020\u0007H\u0014¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0007H\u0014¢\u0006\u0004\b<\u0010\u0006J\u001f\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\"2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\"2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bB\u0010AJ-\u0010H\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\"2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0D2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ)\u0010L\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\"2\u0006\u0010J\u001a\u00020\"2\b\u0010K\u001a\u0004\u0018\u00010\rH\u0015¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0007H\u0007¢\u0006\u0004\bR\u0010\u0006J\u000f\u0010S\u001a\u00020\u0007H\u0007¢\u0006\u0004\bS\u0010\u0006J\u000f\u0010T\u001a\u00020\u0007H\u0007¢\u0006\u0004\bT\u0010\u0006J\u000f\u0010U\u001a\u00020\u0007H\u0017¢\u0006\u0004\bU\u0010\u0006J\u001f\u0010X\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000fH\u0007¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0007H\u0007¢\u0006\u0004\bZ\u0010\u0006J\u000f\u0010[\u001a\u00020\u0007H\u0007¢\u0006\u0004\b[\u0010\u0006J\u001f\u0010_\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u000fH\u0007¢\u0006\u0004\b_\u0010`J)\u0010c\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\\2\u0006\u0010a\u001a\u00020\u000f2\b\u0010b\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\bc\u0010dJ'\u0010f\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u000f2\u0006\u0010e\u001a\u00020\u000fH\u0007¢\u0006\u0004\bf\u0010dJ'\u0010i\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020gH\u0007¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0007H\u0007¢\u0006\u0004\bk\u0010\u0006J\u000f\u0010l\u001a\u00020\u0007H\u0007¢\u0006\u0004\bl\u0010\u0006J\u0011\u0010n\u001a\u0004\u0018\u00010mH\u0017¢\u0006\u0004\bn\u0010oJ\u000f\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\"H\u0016¢\u0006\u0004\bt\u0010%J\u0017\u0010u\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u000fH\u0016¢\u0006\u0004\bu\u0010*J\u000f\u0010v\u001a\u00020\u0007H\u0016¢\u0006\u0004\bv\u0010\u0006J\u000f\u0010w\u001a\u00020\u0007H\u0016¢\u0006\u0004\bw\u0010\u0006R\u0017\u0010}\u001a\u00020x8\u0007¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001b\u0010\u0083\u0001\u001a\u00020~8\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0019\u0010\u008a\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bt\u0010\u0089\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bu\u0010\u0089\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R!\u0010¡\u0001\u001a\u00030\u009c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R!\u0010¦\u0001\u001a\u00030¢\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b£\u0001\u0010\u009e\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0017\u0010\u00ad\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010\u0087\u0001\u001a\u00030\u0084\u0001*\u00020\r8BX\u0082\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u0014\u0010±\u0001\u001a\u00020\u00118F¢\u0006\b\u001a\u0006\b°\u0001\u0010¬\u0001¨\u0006´\u0001"}, m29992d2 = {"Lcom/roblox/client/startup/MainGameActivity;", "Lcom/google/androidgamesdk/GameActivity;", "Lmj/a;", "Lei/q;", "Lcom/roblox/client/startup/c$b;", "<init>", "()V", BuildConfig.FLAVOR, "t2", "Landroid/content/Context;", "appContext", "l2", "(Landroid/content/Context;)V", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "tag", BuildConfig.FLAVOR, "isNewIntent", "q2", "(Landroid/content/Intent;Ljava/lang/String;Z)V", "z2", "(Landroid/content/Intent;)V", "s2", "Lcom/roblox/client/RbxKeyboard;", "u2", "()Lcom/roblox/client/RbxKeyboard;", "G2", "visible", "O2", "(Z)V", "J2", "e2", "D2", BuildConfig.FLAVOR, "messageResourceId", "M2", "(I)V", "j2", "F2", "message", "v2", "(Ljava/lang/String;)V", "P2", "B2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "newBase", "attachBaseContext", "onNewIntent", "onStart", "onResume", "Landroid/view/SurfaceHolder;", "holder", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "surfaceDestroyed", "onPause", "onDestroy", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onKeyUp", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "r2", "bootstrapTheApp", "requestOrientationAsDefault", "E", "url", Title.type, "openWebActivity", "(Ljava/lang/String;Ljava/lang/String;)V", "syncCookiesFromEngine", "showLeaveAppPrompt", BuildConfig.FLAVOR, "userId", "productId", "promptNativePurchase", "(JLjava/lang/String;)V", "robloxNativeProductId", "payloadStr", "promptNativePurchaseWithPayload", "(JLjava/lang/String;Ljava/lang/String;)V", "paymentSessionId", "promptNativePurchaseWithPaymentSessionId", "Lcom/roblox/engine/jni/autovalue/NativePurchaseContext;", "context", "promptNativePurchaseWithContext", "(JLjava/lang/String;Lcom/roblox/engine/jni/autovalue/NativePurchaseContext;)V", "I", "k2", "Lcom/roblox/client/b;", "q0", "()Lcom/roblox/client/b;", "Landroid/app/Activity;", "e0", "()Landroid/app/Activity;", "stringResourceId", "T", "V", "i", "M", "Lcom/roblox/client/startup/NativeHelper;", "Q", "Lcom/roblox/client/startup/NativeHelper;", "getNativeHelper", "()Lcom/roblox/client/startup/NativeHelper;", "nativeHelper", "Lui/a;", "R", "Lui/a;", "m2", "()Lui/a;", "appInsetManager", "Lcom/roblox/client/startup/StartedForEnum;", "S", "Lcom/roblox/client/startup/StartedForEnum;", "startReason", "Landroid/view/View;", "Landroid/view/View;", "splashScreen", "Lcom/roblox/client/components/LoadingBar;", "U", "Lcom/roblox/client/components/LoadingBar;", "loadingView", "webOverlayView", "Ljava/util/concurrent/atomic/AtomicBoolean;", "W", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initParamsForEngineDone", "Lcom/roblox/client/purchase/IAPPurchaseManager;", "X", "Lcom/roblox/client/purchase/IAPPurchaseManager;", "iapPurchaseManager", "Lik/o0;", "Y", "Lik/o0;", "inputAdapter", "Lik/a0;", "Z", "Lzt/h;", "n2", "()Lik/a0;", "browserServiceAppAdapter", "Lfh/b;", "a0", "o2", "()Lfh/b;", "browserServiceBridge", "Lam/d;", "b0", "Lam/d;", "platformEmergencyObserver", "w2", "()Z", "isInForeground", "p2", "(Landroid/content/Intent;)Lcom/roblox/client/startup/StartedForEnum;", "x2", "isProtocolLaunch", "c0", "Companion", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class MainGameActivity extends GameActivity implements InterfaceC8086a, InterfaceC4310q, C3056c.b {

    /* JADX INFO: renamed from: d0 */
    public static boolean f12249d0;

    /* JADX INFO: renamed from: e0 */
    public static boolean f12250e0;

    /* JADX INFO: renamed from: g0 */
    public static boolean f12252g0;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final NativeHelper nativeHelper;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public View splashScreen;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @Nullable
    public LoadingBar loadingView;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public View webOverlayView;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    @Nullable
    public C0209d platformEmergencyObserver;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f0 */
    public static boolean f12251f0 = true;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final C11702a appInsetManager = new C11702a();

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    public StartedForEnum startReason = StartedForEnum.SYSTEM;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean initParamsForEngineDone = new AtomicBoolean(false);

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final IAPPurchaseManager iapPurchaseManager = new IAPPurchaseManager(this, true);

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final C6576o0 inputAdapter = new C6576o0();

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h browserServiceAppAdapter = C13941i.m52686a(new Function0() { // from class: ik.a1
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MainGameActivity.m15951g2(this.f25283a);
        }
    });

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h browserServiceBridge = C13941i.m52686a(new Function0() { // from class: ik.b1
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MainGameActivity.m15952h2(this.f25285a);
        }
    });

    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0087 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u0010\u0010\u0003J\u001a\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0083 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0011H\u0083 ¢\u0006\u0004\b\u0016\u0010\u0014J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0083 ¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u00118CX\u0083\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010\"\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010%\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010&\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010#¨\u0006'"}, m29992d2 = {"Lcom/roblox/client/startup/MainGameActivity$Companion;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "packageContext", "Lcom/roblox/client/startup/StartedForEnum;", "reason", "Landroid/content/Intent;", "e", "(Landroid/content/Context;Lcom/roblox/client/startup/StartedForEnum;)Landroid/content/Intent;", "Lcom/roblox/engine/jni/autovalue/InitParams;", "initParams", BuildConfig.FLAVOR, "f", "(Lcom/roblox/engine/jni/autovalue/InitParams;)V", "i", BuildConfig.FLAVOR, "assetPath", "j", "(Ljava/lang/String;)V", "overrides", "h", BuildConfig.FLAVOR, "usePersistentStorage", "g", "(Z)V", "getAppUpgradeKey", "()Ljava/lang/String;", "getAppUpgradeKey$annotations", "appUpgradeKey", "TAG", "Ljava/lang/String;", "STARTED_FOR_INTENT_KEY", "overrideFlagsAtStartupDone", "Z", "initialized", "isFirstTimeCreating", "inferredCrashMarkerInitialized", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Keep
        public final String getAppUpgradeKey() {
            String strM6727E = C1250b1.m6727E();
            Intrinsics.checkNotNullExpressionValue(strM6727E, "getAppUpgradeKey(...)");
            return strM6727E;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final Intent m15984e(@NotNull Context packageContext, @NotNull StartedForEnum reason) {
            Intrinsics.checkNotNullParameter(packageContext, "packageContext");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intent intentPutExtra = new Intent(packageContext, (Class<?>) MainGameActivity.class).putExtra("STARTED_FOR_INTENT_KEY", reason);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        /* JADX INFO: renamed from: f */
        public final void m15985f(@Nullable InitParams initParams) {
            MainGameActivity.nativeAppBridgeSetInitParams(initParams);
        }

        /* JADX INFO: renamed from: g */
        public final void m15986g(boolean usePersistentStorage) {
            MainGameActivity.nativeEnableVersionBFlagCache(usePersistentStorage);
        }

        /* JADX INFO: renamed from: h */
        public final void m15987h(String overrides) {
            MainGameActivity.nativePreloadFlagOverrides(overrides);
        }

        /* JADX INFO: renamed from: i */
        public final void m15988i() {
            MainGameActivity.nativeRetryInit();
        }

        /* JADX INFO: renamed from: j */
        public final void m15989j(String assetPath) {
            MainGameActivity.nativeSetAssetPath(assetPath);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.MainGameActivity$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m29992d2 = {"com/roblox/client/startup/MainGameActivity$a", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onStart", "(Landroidx/lifecycle/s;)V", "onStop", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C3045a implements InterfaceC0690f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f12265a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MainGameActivity f12266b;

        public C3045a(Context context, MainGameActivity mainGameActivity) {
            this.f12265a = context;
            this.f12266b = mainGameActivity;
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onCreate(InterfaceC0716s interfaceC0716s) {
            super.onCreate(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onDestroy(InterfaceC0716s interfaceC0716s) {
            super.onDestroy(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onPause(InterfaceC0716s interfaceC0716s) {
            super.onPause(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onResume(InterfaceC0716s interfaceC0716s) {
            super.onResume(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStart(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            SharedPreferences sharedPreferencesM6759U = C1250b1.m6759U(this.f12265a);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesM6759U, "getKeyValues(...)");
            SharedPreferences.Editor editorEdit = sharedPreferencesM6759U.edit();
            editorEdit.putBoolean("ROBLOXCrash", true);
            editorEdit.apply();
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStop(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            SharedPreferences sharedPreferencesM6759U = C1250b1.m6759U(this.f12265a);
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesM6759U, "getKeyValues(...)");
            SharedPreferences.Editor editorEdit = sharedPreferencesM6759U.edit();
            editorEdit.remove("ROBLOXCrash");
            editorEdit.apply();
            if (C1336h.m7066a().mo7078B3()) {
                MainGameActivity mainGameActivity = this.f12266b;
                Context context = this.f12265a;
                Intrinsics.checkNotNull(context);
                mainGameActivity.m15967l2(context);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.startup.MainGameActivity$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.startup.MainGameActivity$updateNativeSettingsBeforeFlags$1", m26366f = "MainGameActivity.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3046b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12267t;

        public C3046b(InterfaceC4681b<? super C3046b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        /* JADX INFO: renamed from: p */
        public static final void m15991p(String str) {
            C9704c.f36514c.mo39975D(str);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return MainGameActivity.this.new C3046b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3046b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12267t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C9704c.m38901g().m38904f(MainGameActivity.this.getApplicationContext(), new AsyncTaskC9700a.a() { // from class: ik.j1
                @Override // p340ok.AsyncTaskC9700a.a
                /* JADX INFO: renamed from: a */
                public final void mo27892a(String str) {
                    MainGameActivity.C3046b.m15991p(str);
                }
            });
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MainGameActivity() {
        AbstractC1003l0 abstractC1003l0 = null;
        this.nativeHelper = new NativeHelper(this, C9696j.m38888a(this), new C1644a(abstractC1003l0, null, null, 7, null), abstractC1003l0, 8, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: A2 */
    public static final void m15925A2(MainGameActivity mainGameActivity, String str, String str2) {
        C1299q.m6871h(mainGameActivity, str, str2, false, true);
    }

    /* JADX INFO: renamed from: C2 */
    public static final CharSequence m15926C2(C13950r c13950r) {
        Intrinsics.checkNotNullParameter(c13950r, "<destruct>");
        return "\n\t" + ((String) c13950r.m52702a()) + " : " + ((Boolean) c13950r.m52703b()).booleanValue() + " => " + ((Boolean) c13950r.m52704c());
    }

    /* JADX INFO: renamed from: E2 */
    public static final void m15927E2(MainGameActivity mainGameActivity) {
        mainGameActivity.m15949e2();
    }

    /* JADX INFO: renamed from: H2 */
    public static final void m15928H2(MainGameActivity mainGameActivity) {
        mainGameActivity.m15970o2().m24232c();
    }

    /* JADX INFO: renamed from: I2 */
    public static final void m15929I2(MainGameActivity mainGameActivity) {
        mainGameActivity.m15961J2();
    }

    /* JADX INFO: renamed from: K2 */
    public static final void m15930K2(final MainGameActivity mainGameActivity) {
        if (mainGameActivity.isDestroyed()) {
            return;
        }
        new C3057d().m16138c(mainGameActivity, new C3057d.a() { // from class: ik.z0
            @Override // com.roblox.client.startup.C3057d.a
            /* JADX INFO: renamed from: a */
            public final void mo6861a() {
                MainGameActivity.m15931L2(this.f25438a);
            }
        });
    }

    /* JADX INFO: renamed from: L2 */
    public static final void m15931L2(MainGameActivity mainGameActivity) {
        mainGameActivity.finish();
    }

    /* JADX INFO: renamed from: N2 */
    public static final void m15932N2() {
        C6560k0.m27896T();
    }

    /* JADX INFO: renamed from: e2 */
    private final void m15949e2() {
        int i10;
        if (C1250b1.m6809q0() || C1250b1.m6797k0()) {
            return;
        }
        if (C1250b1.m6805o0()) {
            i10 = 13;
        } else {
            i10 = C1250b1.m6807p0() ? 7 : 6;
        }
        setRequestedOrientation(i10);
    }

    /* JADX INFO: renamed from: f2 */
    public static final void m15950f2(MainGameActivity mainGameActivity) {
        mainGameActivity.m15959G2();
    }

    /* JADX INFO: renamed from: g2 */
    public static final C6520a0 m15951g2(MainGameActivity mainGameActivity) {
        return new C6520a0(mainGameActivity, C1291n0.f5306u0, null, null, 12, null);
    }

    @Keep
    private static final String getAppUpgradeKey() {
        return INSTANCE.getAppUpgradeKey();
    }

    /* JADX INFO: renamed from: h2 */
    public static final C5218b m15952h2(MainGameActivity mainGameActivity) {
        return new C5218b(mainGameActivity.m15969n2(), new Handler(Looper.getMainLooper()));
    }

    @NotNull
    /* JADX INFO: renamed from: i2 */
    public static final Intent m15953i2(@NotNull Context context, @NotNull StartedForEnum startedForEnum) {
        return INSTANCE.m15984e(context, startedForEnum);
    }

    public static final native void nativeAppBridgeSetInitParams(@Nullable InitParams initParams);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeEnableVersionBFlagCache(boolean z10);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativePreloadFlagOverrides(String str);

    public static final native void nativeRetryInit();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void nativeSetAssetPath(String str);

    /* JADX INFO: renamed from: w2 */
    private final boolean m15954w2() {
        return mo3649a().getState().m3688b(AbstractC0702l.b.RESUMED);
    }

    /* JADX INFO: renamed from: y2 */
    public static final Unit m15955y2(AbstractC3979m0 addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        C9721q.m38942b("MainGameActivity", "onBackPressed: ... notify Lua of this BACK button.");
        NativeGLInterface.nativeHandleBackPressed();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B2 */
    public final void m15956B2() {
        if (f12249d0) {
            return;
        }
        f12249d0 = true;
        List listM30215k = C7220p.m30215k();
        C9721q.m38942b("MainGameActivity", "overrideFlagsAtStartup: count = " + listM30215k.size());
        List<String> list = listM30215k;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        for (String str : list) {
            C2962a c2962aMo7064S0 = C1336h.m7066a().mo7064S0(str);
            if (c2962aMo7064S0 == null) {
                throw new IllegalStateException(("Flag " + str + " is not found.").toString());
            }
            if (c2962aMo7064S0.m15469a()) {
                throw new IllegalStateException(("Flag " + str + " is cached and not supported.").toString());
            }
            C2962a.a aVar = c2962aMo7064S0 instanceof C2962a.a ? (C2962a.a) c2962aMo7064S0 : null;
            if (aVar == null) {
                throw new IllegalStateException(("Flag " + str + " is not a boolean flag.").toString());
            }
            Boolean boolM15479k = aVar.m15479k();
            Intrinsics.checkNotNullExpressionValue(boolM15479k, "valueOf(...)");
            boolM15479k.booleanValue();
            aVar.m15475g(Boolean.TRUE);
            arrayList.add(new C13950r(str, boolM15479k, aVar.m15479k()));
        }
        C9721q.m38948h("MainGameActivity", CollectionsKt.m30042m0(arrayList, null, "overrideFlagsAtStartup:", null, 0, null, new Function1() { // from class: ik.y0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainGameActivity.m15926C2((C13950r) obj);
            }
        }, 29, null));
    }

    /* JADX INFO: renamed from: D2 */
    public final void m15957D2() {
        Bundle bundleM42322i = C10758r.m42311k().m42322i();
        if (bundleM42322i == null) {
            return;
        }
        C9721q.m38948h("MainGameActivity", "processPushNotification: Handle notifications using Linking...");
        if (C10758r.m42311k().m42331t(bundleM42322i)) {
            return;
        }
        C9721q.m38951k("MainGameActivity", "processPushNotification: Handle legacy push notifications...");
    }

    @Override // p105ei.InterfaceC4310q
    /* JADX INFO: renamed from: E */
    public void mo15078E() {
        m15949e2();
    }

    /* JADX INFO: renamed from: F2 */
    public final void m15958F2() {
        m15963O2(true);
        INSTANCE.m15988i();
    }

    /* JADX INFO: renamed from: G2 */
    public final void m15959G2() {
        C9721q.m38948h("MainGameActivity", "Set up context and start to unpack assets:");
        C11748c.INSTANCE.m45491c().m45483r();
        runOnUiThread(new Runnable() { // from class: ik.h1
            @Override // java.lang.Runnable
            public final void run() {
                MainGameActivity.m15928H2(this.f25306a);
            }
        });
        if (!C1336h.m7066a().mo7365q0()) {
            m15961J2();
            return;
        }
        C9721q.m38948h("MainGameActivity", "runAndWaitToUnpackAssets: check for platform emergency...");
        C0209d c0209d = this.platformEmergencyObserver;
        if (c0209d != null) {
            c0209d.m694g(new Runnable() { // from class: ik.i1
                @Override // java.lang.Runnable
                public final void run() {
                    MainGameActivity.m15929I2(this.f25311a);
                }
            });
        } else {
            m15961J2();
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m15960I() {
        if (C1250b1.m6809q0()) {
            C9728x.m38988a(this, C1303r0.f5421S);
            finish();
        } else {
            m15963O2(false);
            if (m15954w2()) {
                m15962M2(C1303r0.f5421S);
            }
        }
    }

    /* JADX INFO: renamed from: J2 */
    public final synchronized void m15961J2() {
        try {
            if (this.initParamsForEngineDone.compareAndSet(false, true)) {
                C9721q.m38948h("MainGameActivity", "setInitParamsForEngine: initializing");
                NativeSettingsInterface.nativeSetDeviceInfo(C4308p.m21195c(this));
                InitParams.AbstractC3100a abstractC3100aBuilder = InitParams.builder();
                C4288f.d dVarM21194b = C4308p.m21194b(this, this);
                abstractC3100aBuilder.mo16213i(dVarM21194b.m21094b());
                InitParams.AbstractC3100a abstractC3100aMo16212h = abstractC3100aBuilder.mo16208d(dVarM21194b.m21093a()).mo16206b(C1250b1.m6788g()).mo16214j(C1250b1.m6773a1()).mo16210f(C1250b1.m6811r0()).mo16209e(C1250b1.m6815t0()).mo16211g(C1250b1.m6809q0()).mo16212h(0L);
                if (C1336h.m7066a().mo7078B3() && C1336h.m7066a().mo7324k1()) {
                    abstractC3100aMo16212h.mo16207c(C9712h.m38927a());
                }
                INSTANCE.m15985f(abstractC3100aMo16212h.mo16205a());
            } else {
                C9721q.m38948h("MainGameActivity", "setInitParamsForEngine: already initialized");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.roblox.client.startup.C3056c.b
    /* JADX INFO: renamed from: M */
    public void mo15088M() {
        m15965j2();
        m15958F2();
    }

    /* JADX INFO: renamed from: M2 */
    public final void m15962M2(int messageResourceId) {
        LoggingProtocol.m16516i("retry_during_splash", 0L, 2, null);
        C3056c.m16134y2(this, messageResourceId);
    }

    /* JADX INFO: renamed from: O2 */
    public final void m15963O2(boolean visible) {
        if (C1250b1.m6809q0()) {
            C9721q.m38942b("MainGameActivity", "updateLoadingView is disabled to disable loading screen for full VR experience.");
            return;
        }
        LoadingBar loadingBar = this.loadingView;
        if (loadingBar != null) {
            loadingBar.setVisibility(visible ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: P2 */
    public final void m15964P2() {
        String strM21253h;
        C0997k.m5804d(C1025q0.m5911a(C0979g1.m5662b()), null, null, new C3046b(null), 3, null);
        boolean zMo7140K2 = C1336h.m7066a().mo7140K2();
        if (zMo7140K2) {
            LoggingProtocol.m16516i("update_native_settings_begin", 0L, 2, null);
        }
        C1250b1.m6764W0();
        if (zMo7140K2) {
            LoggingProtocol.m16516i("update_native_settings_end", 0L, 2, null);
        }
        String strM45483r = C11748c.INSTANCE.m45491c().m45483r();
        Companion companion = INSTANCE;
        companion.m15989j(strM45483r);
        if (C1336h.m7066a().mo7286e6()) {
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            FlagCacheUtils.EnumC3040a versionBCacheChannelMiss = FlagCacheUtils.getVersionBCacheChannelMiss(applicationContext);
            if (versionBCacheChannelMiss == null) {
                companion.m15986g(C1336h.m7066a().mo7083C1());
            } else {
                LoggingProtocol.m16520m("vb_cache_" + versionBCacheChannelMiss.getValue(), null, 2, null);
            }
        }
        if (!C12588b.m48187a() || (strM21253h = new C4331a(getApplicationContext()).m21253h()) == null) {
            return;
        }
        companion.m15987h(strM21253h);
    }

    @Override // p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: T */
    public void mo6934T(int stringResourceId) {
        String string = getString(stringResourceId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        m15977v2(string);
    }

    @Override // p295mj.InterfaceC8086a
    /* JADX INFO: renamed from: V */
    public void mo6935V(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        m15977v2(message);
    }

    @Override // p204j.ActivityC6690b, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(@NotNull Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        Configuration configuration = newBase.getResources().getConfiguration();
        C13278f c13278fM50709d = C13274b.m50707f().m50709d(newBase);
        Intrinsics.checkNotNullExpressionValue(c13278fM50709d, "getDefaultLocaleValue(...)");
        C13278f c13278fM50714j = C13274b.m50707f().m50714j();
        C9721q.m38942b("rbx.locale", configuration.getClass().getSimpleName() + " -> Locale: base = " + configuration.getLocales().get(0) + "; default = " + c13278fM50709d.m50744c() + "; user = " + (c13278fM50714j != null ? c13278fM50714j.m50744c() : null));
        if (c13278fM50714j != null) {
            c13278fM50709d = c13278fM50714j;
        }
        Locale localeM50706b = C13274b.m50706b(c13278fM50709d.m50744c());
        configuration.setLocale(localeM50706b);
        configuration.setLayoutDirection(localeM50706b);
        super.attachBaseContext(newBase.createConfigurationContext(configuration));
        C0194j.m645b(this);
    }

    @Keep
    public final void bootstrapTheApp() {
        C9721q.m38948h("MainGameActivity", "Unpack assets in a background thread.");
        Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: ik.g1
            @Override // java.lang.Runnable
            public final void run() {
                MainGameActivity.m15950f2(this.f25304a);
            }
        });
    }

    @Override // p295mj.InterfaceC8086a
    @NotNull
    /* JADX INFO: renamed from: e0 */
    public Activity mo15538e0() {
        return this;
    }

    @Keep
    @NotNull
    public final NativeHelper getNativeHelper() {
        return this.nativeHelper;
    }

    @Override // com.roblox.client.startup.C3056c.b
    /* JADX INFO: renamed from: i */
    public void mo15118i() {
        m15965j2();
        m15958F2();
    }

    /* JADX INFO: renamed from: j2 */
    public final void m15965j2() {
        C3056c.m16132v2(this);
    }

    /* JADX INFO: renamed from: k2 */
    public final void m15966k2() {
        m15965j2();
    }

    /* JADX INFO: renamed from: l2 */
    public final void m15967l2(Context appContext) {
        NativeReportingInterface.stopPushNotificationSession();
        C4250k.m20893q().m20909s();
        C4250k.m20893q().m20908r();
        C4258o.m20923j(false);
        if (C1336h.m7066a().mo7090D1()) {
            if (C1336h.m7066a().mo7195S2() || C1336h.m7066a().mo7287f()) {
                TelemetryFlushWorker.INSTANCE.m15215a(appContext);
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: m2, reason: from getter */
    public final C11702a getAppInsetManager() {
        return this.appInsetManager;
    }

    /* JADX INFO: renamed from: n2 */
    public final C6520a0 m15969n2() {
        return (C6520a0) this.browserServiceAppAdapter.getValue();
    }

    /* JADX INFO: renamed from: o2 */
    public final C5218b m15970o2() {
        return (C5218b) this.browserServiceBridge.getValue();
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 20124 && C1336h.m7066a().mo7078B3()) {
            C6209a.m26894a();
            C12612a c12612a = new C12612a(true);
            NativeGLInterface.nativeBroadcastEventWithNamespace(c12612a.f46094a, c12612a.f46095b, c12612a.f46096c);
            if (C1336h.m7066a().mo7298g3()) {
                C11006a.m43341k().m43342e(data);
            }
        }
    }

    @Override // com.google.androidgamesdk.GameActivity, p204j.ActivityC6690b, p089e.ActivityC3984p, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C11753h.f43053a.m45545d(newConfig);
        SystemThemeProtocol.f12888a.m16570C();
        if (C1250b1.m6799l0()) {
            this.nativeHelper.m16060k0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.androidgamesdk.GameActivity, p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        C9721q.m38948h("MainGameActivity", "onCreate");
        InterfaceC1021p0 interfaceC1021p0 = null;
        Object[] objArr = 0;
        if (f12250e0) {
            LoggingProtocol.m16516i("process_reuse", 0L, 2, null);
        }
        C12880a.m49322c(this);
        C12880a.m49324j().m49325a(C12880a.a.GAME, savedInstanceState);
        if (C1336h.m7066a().mo7078B3()) {
            if (C1336h.m7066a().mo7183Q3()) {
                if (!f12251f0) {
                    LoggingProtocol.m16516i("activity_recreated", 0L, 2, null);
                }
                f12251f0 = false;
            }
            if (!Intrinsics.m30301c(C9727w.m38985a(this), "foreground")) {
                LoggingProtocol.m16516i("background_process_detected", 0L, 2, null);
            }
        }
        LoggingProtocol.m16516i("main_activity_oncreate", 0L, 2, null);
        m15956B2();
        if (C1336h.m7066a().mo7139K1()) {
            C8729a0.m35777R(this);
        } else {
            C8752m.m35902F0(this);
        }
        C4000x.m20251c(this, null, null, 3, null);
        C3856b.m19640f().m19649k(this);
        m15964P2();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        int i10 = 1;
        m15972q2(intent, "onCreate", savedInstanceState == null);
        if (C1336h.m7066a().mo7323k0()) {
            Toast.makeText(this, "Using GameActivity (for QA)", 0).show();
        }
        if (C3862h.m19727e().m19736i()) {
            String strValueOf = String.valueOf(C3862h.m19727e().m19735g());
            ArrayList arrayList = new ArrayList(C10758r.m42312l());
            arrayList.add(new NameValuePair("recipient_user_id", strValueOf));
            C4258o.m20920c("androidNotificationsSettings", "onAppForeground", arrayList, true);
        }
        if (C1336h.m7066a().mo7365q0()) {
            C9721q.m38948h("MainGameActivity", "Attach platform emergency observer.");
            if (this.platformEmergencyObserver == null) {
                this.platformEmergencyObserver = new C0209d(interfaceC1021p0, i10, objArr == true ? 1 : 0);
            }
            PlatformSystemDialogHandler platformSystemDialogHandler = PlatformSystemDialogHandler.INSTANCE;
            C0209d c0209d = this.platformEmergencyObserver;
            Intrinsics.checkNotNull(c0209d);
            platformSystemDialogHandler.attachObserver(c0209d);
            platformSystemDialogHandler.setActivity(this);
        }
        super.onCreate(savedInstanceState);
        C11753h c11753h = C11753h.f43053a;
        Configuration configuration = getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        c11753h.m45544c(configuration);
        m15974s2();
        GameActivity.C2760d c2760d = this.f10851H;
        if (c2760d == null) {
            throw new IllegalStateException("GameActivity SurfaceView failed to initialize");
        }
        this.nativeHelper.m16063r0(this.f10848E, c2760d, m15976u2(), this.inputAdapter);
        C3987q0.m20225b(mo20180P(), null, false, new Function1() { // from class: ik.d1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainGameActivity.m15955y2((AbstractC3979m0) obj);
            }
        }, 3, null);
        m15975t2();
    }

    @Override // com.google.androidgamesdk.GameActivity, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onDestroy() {
        C9721q.m38948h("MainGameActivity", "onDestroy. isFinishing = " + isFinishing());
        m15970o2().m24234e();
        if (this.platformEmergencyObserver != null) {
            C9721q.m38948h("MainGameActivity", "Detach platform emergency observer.");
            PlatformSystemDialogHandler platformSystemDialogHandler = PlatformSystemDialogHandler.INSTANCE;
            C0209d c0209d = this.platformEmergencyObserver;
            Intrinsics.checkNotNull(c0209d);
            platformSystemDialogHandler.detachObserver(c0209d);
            this.platformEmergencyObserver = null;
        }
        super.onDestroy();
    }

    @Override // com.google.androidgamesdk.GameActivity, p204j.ActivityC6690b, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return C11753h.f43053a.m45546e(event) || super.onKeyDown(keyCode, event);
    }

    @Override // com.google.androidgamesdk.GameActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return C11753h.f43053a.m45547f(event) || super.onKeyUp(keyCode, event);
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (C1336h.m7066a().mo7416x2()) {
            setIntent(intent);
        }
        m15972q2(intent, "onNewIntent", true);
    }

    @Override // com.google.androidgamesdk.GameActivity, p121f4.ActivityC4929v, android.app.Activity
    public void onPause() {
        View view;
        super.onPause();
        if (C1336h.m7066a().mo7183Q3() && (view = this.splashScreen) != null) {
            if (view == null) {
                Intrinsics.m30319u("splashScreen");
                view = null;
            }
            if (view.getVisibility() == 0 && !isFinishing()) {
                C9721q.m38951k("MainGameActivity", "onPause: MainGameActivity backgrounded before becoming interactive.");
                LoggingProtocol.m16516i("startup_interrupted", 0L, 2, null);
            }
        }
        C12880a.m49324j().m49326b(C12880a.a.GAME);
        if (C1336h.m7066a().mo7078B3()) {
            C1312u0.m6898k("onAppBackground");
        }
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        C1326z.m6945h().m6955k().m7489E(requestCode, permissions, grantResults);
    }

    @Override // com.google.androidgamesdk.GameActivity, p121f4.ActivityC4929v, android.app.Activity
    public void onResume() {
        C9721q.m38948h("MainGameActivity", "onResume:");
        super.onResume();
        C10758r.m42311k().m42330s(this);
        m15957D2();
        if (this.startReason == StartedForEnum.PROTOCOL_LAUNCH && C3054a.m16094m()) {
            C13298g.m50776G().m50810w();
        }
        if (C3862h.m19727e().m19734f()) {
            C9721q.m38948h("MainGameActivity", "onResume: ... (Logged in) Try to grant pending purchases.");
            IAPPurchaseManager.m15713M(this, true);
        }
        if (C9724t.m38975f()) {
            C1326z.m6945h().m6950e().m40209x(this);
        }
    }

    @Override // com.google.androidgamesdk.GameActivity, p204j.ActivityC6690b, p121f4.ActivityC4929v, android.app.Activity
    public void onStart() {
        super.onStart();
        f12250e0 = true;
        C12880a.m49324j().m49329f();
    }

    @Keep
    public final void openWebActivity(@NotNull final String url, @NotNull final String title) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        C9721q.m38948h("MainGameActivity", "openWebActivity: url = " + url + ", title = " + title);
        runOnUiThread(new Runnable() { // from class: ik.e1
            @Override // java.lang.Runnable
            public final void run() {
                MainGameActivity.m15925A2(this.f25292a, url, title);
            }
        });
    }

    /* JADX INFO: renamed from: p2 */
    public final StartedForEnum m15971p2(Intent intent) {
        Object objM52691b;
        Object serializableExtra;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.setClassLoader(StartedForEnum.class.getClassLoader());
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                if (Build.VERSION.SDK_INT >= 33) {
                    serializableExtra = intent.getSerializableExtra("STARTED_FOR_INTENT_KEY", StartedForEnum.class);
                } else {
                    Object serializableExtra2 = intent.getSerializableExtra("STARTED_FOR_INTENT_KEY");
                    if (!(serializableExtra2 instanceof StartedForEnum)) {
                        serializableExtra2 = null;
                    }
                    serializableExtra = (StartedForEnum) serializableExtra2;
                }
                objM52691b = C13946n.m52691b((StartedForEnum) serializableExtra);
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            StartedForEnum startedForEnum = (StartedForEnum) (C13946n.m52696g(objM52691b) ? null : objM52691b);
            if (startedForEnum != null) {
                return startedForEnum;
            }
        }
        return StartedForEnum.SYSTEM;
    }

    @Keep
    public final void promptNativePurchase(long userId, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        C9721q.m38948h("MainGameActivity", "promptNativePurchase: userId = " + userId + ", productId = " + productId);
        this.iapPurchaseManager.m15737F(userId, productId);
    }

    @Keep
    public final void promptNativePurchaseWithContext(long userId, @NotNull String productId, @NotNull NativePurchaseContext context) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(context, "context");
        C9721q.m38948h("MainGameActivity", "promptNativePurchaseWithContext: userId = " + userId + ", productId = " + productId);
        if (C1336h.m7066a().mo7078B3()) {
            this.iapPurchaseManager.m15739H(userId, productId, context);
        } else {
            this.iapPurchaseManager.m15737F(userId, productId);
        }
    }

    @Keep
    public final void promptNativePurchaseWithPayload(long userId, @NotNull String robloxNativeProductId, @Nullable String payloadStr) {
        Intrinsics.checkNotNullParameter(robloxNativeProductId, "robloxNativeProductId");
        C9721q.m38948h("MainGameActivity", "promptNativePurchaseWithPayload: userId = " + userId + ", roblox-native-productId = " + robloxNativeProductId);
        this.iapPurchaseManager.m15740I(userId, robloxNativeProductId, payloadStr);
    }

    @Keep
    public final void promptNativePurchaseWithPaymentSessionId(long userId, @NotNull String productId, @NotNull String paymentSessionId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(paymentSessionId, "paymentSessionId");
        C9721q.m38948h("MainGameActivity", "promptNativePurchaseWithPaymentSessionId: userId = " + userId + ", productId = " + productId);
        if (C1336h.m7066a().mo7078B3()) {
            this.iapPurchaseManager.m15741J(userId, productId, paymentSessionId);
        } else {
            this.iapPurchaseManager.m15737F(userId, productId);
        }
    }

    @Override // p295mj.InterfaceC8086a
    @Nullable
    /* JADX INFO: renamed from: q0 */
    public AbstractActivityC2942b mo15558q0() {
        return null;
    }

    /* JADX INFO: renamed from: q2 */
    public final void m15972q2(Intent intent, String tag, boolean isNewIntent) {
        StartedForEnum startedForEnumM15971p2 = m15971p2(intent);
        this.startReason = startedForEnumM15971p2;
        C9721q.m38948h("MainGameActivity", tag + ": Started for: " + startedForEnumM15971p2);
        if (this.startReason == StartedForEnum.LOADED_FROM_PUSH_NOTIFICATION) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                C10758r.m42311k().m42318G(extras);
            }
            if (C1336h.m7066a().mo7078B3() && isNewIntent) {
                m15979z2(intent);
            }
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final void m15973r2() {
        C9721q.m38942b("MainGameActivity", "... Hide the progress bar.");
        View view = this.splashScreen;
        if (view == null) {
            Intrinsics.m30319u("splashScreen");
            view = null;
        }
        view.setVisibility(8);
    }

    @Keep
    public final void requestOrientationAsDefault() {
        C9721q.m38948h("MainGameActivity", "requestOrientationAsDefault");
        runOnUiThread(new Runnable() { // from class: ik.c1
            @Override // java.lang.Runnable
            public final void run() {
                MainGameActivity.m15927E2(this.f25288a);
            }
        });
    }

    /* JADX INFO: renamed from: s2 */
    public final void m15974s2() {
        C9721q.m38948h("MainGameActivity", "Adding our custom loading view...");
        View viewFindViewById = findViewById(this.f10848E);
        if (viewFindViewById == null) {
            throw new IllegalStateException("Surface view not created or expected view hierarchy not matching.");
        }
        View viewInflate = getLayoutInflater().inflate(C1294o0.f5328b, (ViewGroup) viewFindViewById);
        View viewFindViewById2 = viewInflate.findViewById(C1291n0.f5259U);
        if (viewFindViewById2 == null) {
            throw new IllegalStateException("`loading_layout` not found in the `activity_game` layout");
        }
        viewFindViewById2.setVisibility(0);
        this.splashScreen = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C1291n0.f5306u0);
        if (viewFindViewById3 == null) {
            throw new IllegalStateException("`web_overlay_layout` not found in the `activity_game` layout");
        }
        this.webOverlayView = viewFindViewById3;
        ViewStub viewStub = (ViewStub) viewInflate.findViewById(C1291n0.f5258T);
        if (viewStub == null) {
            throw new IllegalStateException("`loading_content_stub` not found in the `activity_game` layout");
        }
        View view = null;
        if (C6594s2.m27952b()) {
            View view2 = this.splashScreen;
            if (view2 == null) {
                Intrinsics.m30319u("splashScreen");
                view2 = null;
            }
            view2.setBackgroundColor(-16777216);
        } else {
            LoadingBar loadingBar = (LoadingBar) viewStub.inflate().findViewById(C1291n0.f5261W);
            if (loadingBar == null) {
                throw new IllegalStateException("`loading_progress_view` not found in `loading_content_roblox`");
            }
            loadingBar.setVisibility(0);
            this.loadingView = loadingBar;
        }
        C11702a c11702a = this.appInsetManager;
        View view3 = this.webOverlayView;
        if (view3 == null) {
            Intrinsics.m30319u("webOverlayView");
        } else {
            view = view3;
        }
        c11702a.m45352g(view);
    }

    @Keep
    public final void showLeaveAppPrompt() {
        runOnUiThread(new Runnable() { // from class: ik.x0
            @Override // java.lang.Runnable
            public final void run() {
                MainGameActivity.m15930K2(this.f25432a);
            }
        });
    }

    @Override // com.google.androidgamesdk.GameActivity, android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NotNull SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.surfaceCreated(holder);
        this.inputAdapter.m27942a(!isDestroyed());
    }

    @Override // com.google.androidgamesdk.GameActivity, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NotNull SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.inputAdapter.m27942a(false);
        super.surfaceDestroyed(holder);
    }

    @Keep
    public final void syncCookiesFromEngine() {
        runOnUiThread(new Runnable() { // from class: ik.f1
            @Override // java.lang.Runnable
            public final void run() {
                MainGameActivity.m15932N2();
            }
        });
    }

    /* JADX INFO: renamed from: t2 */
    public final void m15975t2() {
        if (f12252g0) {
            return;
        }
        f12252g0 = true;
        Context applicationContext = getApplicationContext();
        C3861g.m19667b().m19708i(C1250b1.m6759U(applicationContext).getBoolean("ROBLOXCrash", false));
        C0695h0.INSTANCE.m3658a().mo3649a().mo3678a(new C3045a(applicationContext, this));
    }

    /* JADX INFO: renamed from: u2 */
    public final RbxKeyboard m15976u2() {
        RbxKeyboard rbxKeyboard = (RbxKeyboard) findViewById(C1291n0.f5274e0);
        if (rbxKeyboard == null) {
            throw new IllegalStateException("`rbx_edit_text` not found. Was `inflateOverlayLayout` called?");
        }
        C8720e.m35731d(rbxKeyboard, this, "SourceSansPro-Regular.ttf");
        return rbxKeyboard;
    }

    /* JADX INFO: renamed from: v2 */
    public final void m15977v2(String message) {
        if (isDestroyed()) {
            return;
        }
        new DialogInterfaceC0220a.a(this).m793j(C1303r0.f5497u, null).m791h(message).m801r();
    }

    /* JADX INFO: renamed from: x2 */
    public final boolean m15978x2() {
        return this.startReason == StartedForEnum.PROTOCOL_LAUNCH;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m15979z2(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        String string = extras.getString("EXTRA_NOTIFICATION_TYPE", BuildConfig.FLAVOR);
        String string2 = extras.getString("EXTRA_NOTIFICATION_VERSION", BuildConfig.FLAVOR);
        Intrinsics.checkNotNull(string2);
        if (string2.length() == 0) {
            if (Intrinsics.m30301c(string, "ChatNewMessage")) {
                C10761u.m42345c().m42353i(extras.getString("EXTRA_CATEGORY", BuildConfig.FLAVOR));
            } else {
                C10761u.m42345c().m42348d(string).clear();
                AbstractC12118h.m46719g(intent, this);
            }
        }
        C1312u0.m6905r("clicked", new C10764x().m42357a(this, "GcmPlatform"), string, extras.getString("EXTRA_NOTIFICATION_ID", BuildConfig.FLAVOR), C9727w.m38985a(this), true, string2, "startup", C10763w.m42355a(intent));
        C3003a.m15772a(this, intent, true);
    }
}
