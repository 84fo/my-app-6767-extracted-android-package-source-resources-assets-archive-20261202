package com.roblox.protocols.calling;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.startup.C3054a;
import com.roblox.protocols.calling.CallingHandler;
import com.roblox.protocols.callingplatforminterface.generated.CallingState;
import com.roblox.protocols.callingplatforminterface.generated.CallingStatus;
import com.roblox.protocols.callingplatforminterface.generated.ICallingCoreListener;
import com.roblox.protocols.callingplatforminterface.generated.IPlatformCalling;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0981g3;
import p019av.C0985h2;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1061z0;
import p019av.C1063z2;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1049w0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p340ok.C9721q;
import p369pu.InterfaceC10125n;
import p422rj.C10742b0;
import p481ul.ActiveCall;
import p481ul.C11762d;
import p481ul.C11772i;
import p481ul.EnumC11764e;
import p481ul.EnumC11774j;
import p481ul.EnumC11783n0;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u000bJ\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u001d\u0010\"\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010(\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 H\u0002¢\u0006\u0004\b&\u0010'J:\u00102\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\u001e\u0010/\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010-0,\u0012\u0006\u0012\u0004\u0018\u00010.0+H\u0081@¢\u0006\u0004\b0\u00101J\u001f\u00107\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u00104\u001a\u000203H\u0001¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u00020\t2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010@\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010=\u001a\u00020<H\u0000¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010\u001aJ\u0017\u0010C\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bB\u0010\u001aJ\u0017\u0010E\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bD\u0010\u001aJ!\u0010I\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010-H\u0001¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bJ\u0010\u001aJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bL\u0010\u001aJ\u0017\u0010O\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\rH\u0000¢\u0006\u0004\bN\u0010\u001aJ\u000f\u0010Q\u001a\u00020\tH\u0001¢\u0006\u0004\bP\u0010\u0003R\u0014\u0010R\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bT\u0010SR\u0014\u0010U\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010SR \u0010V\u001a\u00020$8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bZ\u0010\u0003\u001a\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010e\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010h\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010b\u001a\u0004\bg\u0010dR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR6\u0010l\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010^0+8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bl\u0010m\u0012\u0004\br\u0010\u0003\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qRN\u0010u\u001a(\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020t\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0004\u0012\u00020\t0+\u0012\u0004\u0012\u00020\t0s8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bu\u0010v\u0012\u0004\b{\u0010\u0003\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR0\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0000@\u0000X\u0081\u000e¢\u0006\u001a\n\u0004\b|\u0010}\u0012\u0005\b\u0081\u0001\u0010\u0003\u001a\u0004\b~\u0010\u007f\"\u0005\b\u0080\u0001\u0010#R(\u0010\u0082\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010\u0006\"\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0087\u0001"}, m29992d2 = {"Lcom/roblox/protocols/calling/CallingHandler;", "Lcom/roblox/protocols/callingplatforminterface/generated/IPlatformCalling;", "<init>", "()V", BuildConfig.FLAVOR, "isCallingEnabled", "()Z", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "setup", "(Landroid/content/Context;)V", "setupAsync", BuildConfig.FLAVOR, "callData", "callerName", "onIncomingCallPush", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "callId", "ring", "(Landroid/content/Context;Ljava/lang/String;)V", BuildConfig.FLAVOR, "record", "onTelecomTimeout", "(Ljava/lang/String;I)V", "alertIfReady", "(Ljava/lang/String;)V", "startOngoingCall", "cause", "endCall", "followCalls", "loadAvatar", "Lkotlin/Function0;", "block", "onMainThread", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/time/a;", "after", "postToMain-VtjQ1oo", "(JLkotlin/jvm/functions/Function0;)V", "postToMain", "Lav/p0;", "scope", "Lkotlin/Function1;", "Leu/b;", "Landroid/graphics/Bitmap;", BuildConfig.FLAVOR, "load", "loadAvatarWithTimeout$NativeShell_googleProdRelease", "(Lav/p0;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "loadAvatarWithTimeout", "Lcom/roblox/protocols/calling/b;", "call", "forwardIncomingCallToEngine$NativeShell_googleProdRelease", "(Landroid/content/Context;Lcom/roblox/protocols/calling/b;)V", "forwardIncomingCallToEngine", "Lcom/roblox/protocols/callingplatforminterface/generated/CallingState;", "state", "onCallingStateChange", "(Lcom/roblox/protocols/callingplatforminterface/generated/CallingState;)V", "Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;", "status", "onCallingStatus$NativeShell_googleProdRelease", "(Ljava/lang/String;Lcom/roblox/protocols/callingplatforminterface/generated/CallingStatus;)V", "onCallingStatus", "onCallingRemoved", "showRing$NativeShell_googleProdRelease", "showRing", "onTelecomRefused$NativeShell_googleProdRelease", "onTelecomRefused", "avatar", "onAvatarLoaded$NativeShell_googleProdRelease", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onAvatarLoaded", "answerCall$NativeShell_googleProdRelease", "answerCall", "declineCall$NativeShell_googleProdRelease", "declineCall", "failCall$NativeShell_googleProdRelease", "failCall", "resetForTest$NativeShell_googleProdRelease", "resetForTest", "TAG", "Ljava/lang/String;", "END_REASON_USER", "END_REASON_FAILED", "AVATAR_TIMEOUT", "J", "getAVATAR_TIMEOUT-UwyO8pc$NativeShell_googleProdRelease", "()J", "getAVATAR_TIMEOUT-UwyO8pc$NativeShell_googleProdRelease$annotations", "TELECOM_TIMEOUT", "appContext", "Landroid/content/Context;", "Lcom/roblox/protocols/callingplatforminterface/generated/ICallingCoreListener;", "coreListener", "Lcom/roblox/protocols/callingplatforminterface/generated/ICallingCoreListener;", "mainScope$delegate", "Lzt/h;", "getMainScope", "()Lav/p0;", "mainScope", "ioScope$delegate", "getIoScope", "ioScope", "Lav/d2;", "surfaces", "Lav/d2;", "coreListenerFactory", "Lkotlin/jvm/functions/Function1;", "getCoreListenerFactory$NativeShell_googleProdRelease", "()Lkotlin/jvm/functions/Function1;", "setCoreListenerFactory$NativeShell_googleProdRelease", "(Lkotlin/jvm/functions/Function1;)V", "getCoreListenerFactory$NativeShell_googleProdRelease$annotations", "Lkotlin/Function3;", BuildConfig.FLAVOR, "fetchAvatar", "Lpu/n;", "getFetchAvatar$NativeShell_googleProdRelease", "()Lpu/n;", "setFetchAvatar$NativeShell_googleProdRelease", "(Lpu/n;)V", "getFetchAvatar$NativeShell_googleProdRelease$annotations", "engineFlagsLoaded", "Lkotlin/jvm/functions/Function0;", "getEngineFlagsLoaded$NativeShell_googleProdRelease", "()Lkotlin/jvm/functions/Function0;", "setEngineFlagsLoaded$NativeShell_googleProdRelease", "getEngineFlagsLoaded$NativeShell_googleProdRelease$annotations", "debugForceCallingEnabled", "Z", "getDebugForceCallingEnabled", "setDebugForceCallingEnabled", "(Z)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class CallingHandler extends IPlatformCalling {
    private static final long AVATAR_TIMEOUT;

    @NotNull
    private static final String END_REASON_FAILED = "NativeTransitFailure";

    @NotNull
    private static final String END_REASON_USER = "NativeEndAction";

    @NotNull
    public static final CallingHandler INSTANCE = new CallingHandler();

    @NotNull
    private static final String TAG = "CallingHandler";
    private static final long TELECOM_TIMEOUT;

    @Nullable
    private static volatile Context appContext;

    @Nullable
    private static volatile ICallingCoreListener coreListener;

    @NotNull
    private static Function1<? super IPlatformCalling, ? extends ICallingCoreListener> coreListenerFactory;
    private static volatile boolean debugForceCallingEnabled;

    @NotNull
    private static Function0<Boolean> engineFlagsLoaded;

    @NotNull
    private static InterfaceC10125n<? super Context, ? super Long, ? super Function1<? super Bitmap, Unit>, Unit> fetchAvatar;

    /* JADX INFO: renamed from: ioScope$delegate, reason: from kotlin metadata */
    @NotNull
    private static final InterfaceC13940h ioScope;

    /* JADX INFO: renamed from: mainScope$delegate, reason: from kotlin metadata */
    @NotNull
    private static final InterfaceC13940h mainScope;

    @Nullable
    private static InterfaceC0965d2 surfaces;

    /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C3130a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12707a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f12708b;

        static {
            int[] iArr = new int[CallingStatus.values().length];
            try {
                iArr[CallingStatus.RINGING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallingStatus.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallingStatus.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CallingStatus.MISSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CallingStatus.DECLINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CallingStatus.CANCELED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CallingStatus.ENDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CallingStatus.SUPPRESSED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CallingStatus.FAILED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CallingStatus.ANSWERED_ELSEWHERE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CallingStatus.DIALING_ELSEWHERE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CallingStatus.DECLINED_ELSEWHERE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CallingStatus.MISSED_ELSEWHERE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CallingStatus.CANCELED_ELSEWHERE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            f12707a = iArr;
            int[] iArr2 = new int[C3138a.a.values().length];
            try {
                iArr2[C3138a.a.WAITING.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[C3138a.a.REFUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[C3138a.a.UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            f12708b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingHandler$fetchAvatar$1$1", m26366f = "CallingHandler.kt", m26367l = {69}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3131b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12709t;

        /* JADX INFO: renamed from: u */
        public int f12710u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function1<Bitmap, Unit> f12711v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Context f12712w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ long f12713x;

        /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$b$a */
        @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m29992d2 = {"<anonymous>", "Landroid/graphics/Bitmap;"}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingHandler$fetchAvatar$1$1$1", m26366f = "CallingHandler.kt", m26367l = {69}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super Bitmap>, Object> {

            /* JADX INFO: renamed from: t */
            public int f12714t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Context f12715u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ long f12716v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, long j10, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f12715u = context;
                this.f12716v = j10;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f12715u, this.f12716v, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f12714t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                C10742b0 c10742b0 = C10742b0.f39781a;
                Context context = this.f12715u;
                long j10 = this.f12716v;
                this.f12714t = 1;
                Object objM42249d = c10742b0.m42249d(context, j10, this);
                return objM42249d == objM24843e ? objM24843e : objM42249d;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super Bitmap> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3131b(Function1<? super Bitmap, Unit> function1, Context context, long j10, InterfaceC4681b<? super C3131b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12711v = function1;
            this.f12712w = context;
            this.f12713x = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3131b(this.f12711v, this.f12712w, this.f12713x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3131b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12710u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Function1<Bitmap, Unit> function2 = this.f12711v;
                CallingHandler callingHandler = CallingHandler.INSTANCE;
                InterfaceC1021p0 ioScope = callingHandler.getIoScope();
                a aVar = new a(this.f12712w, this.f12713x, null);
                this.f12709t = function2;
                this.f12710u = 1;
                Object objLoadAvatarWithTimeout$NativeShell_googleProdRelease = callingHandler.loadAvatarWithTimeout$NativeShell_googleProdRelease(ioScope, aVar, this);
                if (objLoadAvatarWithTimeout$NativeShell_googleProdRelease == objM24843e) {
                    return objM24843e;
                }
                function1 = function2;
                obj = objLoadAvatarWithTimeout$NativeShell_googleProdRelease;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function1 = (Function1) this.f12709t;
                C13947o.m52701b(obj);
            }
            function1.invoke(obj);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingHandler$followCalls$1", m26366f = "CallingHandler.kt", m26367l = {278}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3132c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12717t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f12718u;

        /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Context f12719a;

            public a(Context context) {
                this.f12719a = context;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(ActiveCall activeCall, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C11772i.f43130a.m45607j(this.f12719a, activeCall);
                C3138a.f12734a.m16365i(activeCall);
                if (activeCall.m45573n()) {
                    C11762d.f43084a.m45582e(activeCall.getCallId());
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3132c(Context context, InterfaceC4681b<? super C3132c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12718u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3132c(this.f12718u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3132c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12717t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<ActiveCall> interfaceC3920hM45586i = C11762d.f43084a.m45586i();
                a aVar = new a(this.f12718u);
                this.f12717t = 1;
                if (interfaceC3920hM45586i.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Landroid/graphics/Bitmap;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingHandler$loadAvatarWithTimeout$2", m26366f = "CallingHandler.kt", m26367l = {79}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3133d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12720t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC1049w0<Bitmap> f12721u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3133d(InterfaceC1049w0<Bitmap> interfaceC1049w0, InterfaceC4681b<? super C3133d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12721u = interfaceC1049w0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3133d(this.f12721u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Bitmap> interfaceC4681b) {
            return ((C3133d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12720t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC1049w0<Bitmap> interfaceC1049w0 = this.f12721u;
            this.f12720t = 1;
            Object objMo5954y = interfaceC1049w0.mo5954y(this);
            return objMo5954y == objM24843e ? objM24843e : objMo5954y;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Landroid/graphics/Bitmap;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingHandler$loadAvatarWithTimeout$avatar$1", m26366f = "CallingHandler.kt", m26367l = {78}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3134e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Bitmap>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12722t;

        /* JADX INFO: renamed from: u */
        public int f12723u;

        /* JADX INFO: renamed from: v */
        public int f12724v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f12725w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Function1<InterfaceC4681b<? super Bitmap>, Object> f12726x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3134e(Function1<? super InterfaceC4681b<? super Bitmap>, ? extends Object> function1, InterfaceC4681b<? super C3134e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12726x = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            C3134e c3134e = new C3134e(this.f12726x, interfaceC4681b);
            c3134e.f12725w = obj;
            return c3134e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Bitmap> interfaceC4681b) {
            return ((C3134e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f12725w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12724v;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    Function1<InterfaceC4681b<? super Bitmap>, Object> function1 = this.f12726x;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    this.f12725w = C6015l.m26378a(interfaceC1021p0);
                    this.f12722t = C6015l.m26378a(interfaceC1021p0);
                    this.f12723u = 0;
                    this.f12724v = 1;
                    obj = function1.invoke(this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                objM52691b = C13946n.m52691b((Bitmap) obj);
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            if (C13946n.m52696g(objM52691b)) {
                return null;
            }
            return objM52691b;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingHandler$onMainThread$1", m26366f = "CallingHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3135f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12727t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function0<Unit> f12728u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3135f(Function0<Unit> function0, InterfaceC4681b<? super C3135f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12728u = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3135f(this.f12728u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3135f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12727t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f12728u.invoke();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingHandler$postToMain$1", m26366f = "CallingHandler.kt", m26367l = {335}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3136g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12729t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ long f12730u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function0<Unit> f12731v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3136g(long j10, Function0<Unit> function0, InterfaceC4681b<? super C3136g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12730u = j10;
            this.f12731v = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3136g(this.f12730u, this.f12731v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3136g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12729t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long j10 = this.f12730u;
                this.f12729t = 1;
                if (C1061z0.m5965c(j10, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            this.f12731v.invoke();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.CallingHandler$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.calling.CallingHandler$setupAsync$1", m26366f = "CallingHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3137h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12732t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f12733u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3137h(Context context, InterfaceC4681b<? super C3137h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12733u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3137h(this.f12733u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3137h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12732t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Context context = this.f12733u;
            Intrinsics.checkNotNull(context);
            CallingHandler.setup(context);
            return Unit.f28062a;
        }
    }

    static {
        C7321a.Companion aVar = C7321a.INSTANCE;
        EnumC13960b enumC13960b = EnumC13960b.SECONDS;
        AVATAR_TIMEOUT = C7322b.m30699p(2, enumC13960b);
        TELECOM_TIMEOUT = C7322b.m30699p(5, enumC13960b);
        mainScope = C13941i.m52686a(new Function0() { // from class: ul.v
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.mainScope_delegate$lambda$0();
            }
        });
        ioScope = C13941i.m52686a(new Function0() { // from class: ul.w
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.ioScope_delegate$lambda$0();
            }
        });
        coreListenerFactory = new Function1() { // from class: ul.x
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.coreListenerFactory$lambda$0((IPlatformCalling) obj);
            }
        };
        fetchAvatar = new InterfaceC10125n() { // from class: ul.z
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CallingHandler.fetchAvatar$lambda$0((Context) obj, ((Long) obj2).longValue(), (Function1) obj3);
            }
        };
        engineFlagsLoaded = new Function0() { // from class: ul.a0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C3054a.m16094m());
            }
        };
        debugForceCallingEnabled = true;
    }

    private CallingHandler() {
    }

    private final void alertIfReady(String callId) {
        C11762d.f43084a.m45590n(callId, new Function1() { // from class: ul.g0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.alertIfReady$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.h0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.alertIfReady$lambda$1((ActiveCall) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean alertIfReady$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m45572m(EnumC11783n0.WAITING_FOR_AVATAR) && it.getAvatarLoad() == EnumC11764e.DONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall alertIfReady$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.m45560b(it, null, 0, 0, null, null, null, EnumC11783n0.ALERTING, 0, null, null, 959, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ICallingCoreListener coreListenerFactory$lambda$0(IPlatformCalling it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ICallingCoreListener.setPlatformImpl(it);
    }

    private final void endCall(String callId, final int cause) {
        C11762d.f43084a.m45583f(callId, new Function1() { // from class: ul.f0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.endCall$lambda$0(cause, (ActiveCall) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall endCall$lambda$0(int i10, ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.m45560b(it, null, 0, 0, null, null, (i10 != 5 || it.getPhase() == EnumC11774j.ONGOING) ? EnumC11774j.ENDED : EnumC11774j.MISSED, null, i10, null, null, 863, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchAvatar$lambda$0(Context context, long j10, Function1 onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        C0997k.m5804d(INSTANCE.getIoScope(), null, null, new C3131b(onResult, context, j10, null), 3, null);
        return Unit.f28062a;
    }

    private final void followCalls(Context context) {
        InterfaceC0965d2 interfaceC0965d2 = surfaces;
        if (interfaceC0965d2 == null || !interfaceC0965d2.mo5574b()) {
            surfaces = C0997k.m5804d(getMainScope(), null, null, new C3132c(context, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: getAVATAR_TIMEOUT-UwyO8pc$NativeShell_googleProdRelease$annotations */
    public static /* synthetic */ void m16338x38eccc24() {
    }

    public static /* synthetic */ void getCoreListenerFactory$NativeShell_googleProdRelease$annotations() {
    }

    public static /* synthetic */ void getEngineFlagsLoaded$NativeShell_googleProdRelease$annotations() {
    }

    public static /* synthetic */ void getFetchAvatar$NativeShell_googleProdRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1021p0 getIoScope() {
        return (InterfaceC1021p0) ioScope.getValue();
    }

    private final InterfaceC1021p0 getMainScope() {
        return (InterfaceC1021p0) mainScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1021p0 ioScope_delegate$lambda$0() {
        return C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5662b()));
    }

    @Keep
    public static final boolean isCallingEnabled() {
        return false;
    }

    private final void loadAvatar(Context context, final String callId) {
        Long callerUserId;
        ActiveCall activeCallM45590n = C11762d.f43084a.m45590n(callId, new Function1() { // from class: ul.i0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.loadAvatar$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.j0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.loadAvatar$lambda$1((ActiveCall) obj);
            }
        });
        if (activeCallM45590n == null || (callerUserId = activeCallM45590n.getCallerUserId()) == null) {
            return;
        }
        fetchAvatar.invoke(context, callerUserId, new Function1() { // from class: ul.o
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.loadAvatar$lambda$2(callId, (Bitmap) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loadAvatar$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAvatarLoad() == EnumC11764e.NOT_STARTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall loadAvatar$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.m45560b(it, null, 0, 0, null, null, null, null, 0, null, it.getCallerUserId() != null ? EnumC11764e.LOADING : EnumC11764e.DONE, 511, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadAvatar$lambda$2(final String str, final Bitmap bitmap) {
        INSTANCE.onMainThread(new Function0() { // from class: ul.b0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.loadAvatar$lambda$2$0(str, bitmap);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadAvatar$lambda$2$0(String str, Bitmap bitmap) {
        INSTANCE.onAvatarLoaded$NativeShell_googleProdRelease(str, bitmap);
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1021p0 mainScope_delegate$lambda$0() {
        return C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5663c().getImmediate()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall onAvatarLoaded$lambda$0(Bitmap bitmap, ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.m45560b(it, null, 0, 0, null, null, null, null, 0, bitmap, EnumC11764e.DONE, 255, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCallingRemoved$lambda$0(String str) {
        INSTANCE.endCall(str, 2);
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCallingStatus$lambda$0(CallingStatus callingStatus, String str) {
        Context context = appContext;
        if (context == null) {
            return Unit.f28062a;
        }
        switch (C3130a.f12707a[callingStatus.ordinal()]) {
            case 1:
                INSTANCE.ring(context, C11762d.f43084a.m45587j(str).getCallId());
                break;
            case 2:
            case 3:
                INSTANCE.startOngoingCall(C11762d.f43084a.m45587j(str).getCallId());
                break;
            case 4:
                INSTANCE.endCall(str, 5);
                break;
            case 5:
                INSTANCE.endCall(str, 6);
                break;
            case 6:
                INSTANCE.endCall(str, 4);
                break;
            case 7:
            case 8:
            case 9:
                INSTANCE.endCall(str, 3);
                break;
            case 10:
            case 11:
                INSTANCE.endCall(str, 11);
                break;
            case 12:
                INSTANCE.endCall(str, 6);
                break;
            case 13:
            case 14:
                INSTANCE.endCall(str, 4);
                break;
        }
        return Unit.f28062a;
    }

    public static final void onIncomingCallPush(@NotNull Context context, @Nullable String callData, @Nullable String callerName) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isCallingEnabled()) {
            C9721q.m38948h(TAG, "calling is off; dropping call push");
            return;
        }
        IncomingCall c3139bM16376b = callData != null ? IncomingCall.INSTANCE.m16376b(StringsKt.m30509n1(callData).toString(), callerName) : null;
        if (c3139bM16376b == null) {
            C9721q.m38945e(TAG, "call push has no callId; dropping");
        } else if (engineFlagsLoaded.invoke().booleanValue()) {
            INSTANCE.forwardIncomingCallToEngine$NativeShell_googleProdRelease(context, c3139bM16376b);
        } else {
            C9721q.m38951k(TAG, "engine flags not loaded; dropping call push");
        }
    }

    private final void onMainThread(Function0<Unit> block) {
        C0997k.m5804d(getMainScope(), null, null, new C3135f(block, null), 3, null);
    }

    private final void onTelecomTimeout(String callId, int record) {
        ActiveCall activeCallM45585h = C11762d.f43084a.m45585h(callId);
        if (activeCallM45585h == null) {
            C9721q.m38948h(TAG, "Telecom timeout: " + callId + " is gone");
            return;
        }
        if (activeCallM45585h.getRecord() != record) {
            C9721q.m38948h(TAG, "Telecom timeout: " + callId + " was placed again since");
            return;
        }
        if (!activeCallM45585h.m45572m(EnumC11783n0.WAITING_FOR_TELECOM)) {
            C9721q.m38948h(TAG, "Telecom timeout: " + callId + " is past waiting for Telecom");
            return;
        }
        C3138a c3138a = C3138a.f12734a;
        if (c3138a.m16360d(callId)) {
            C9721q.m38948h(TAG, "Telecom timeout: Telecom has " + callId + "'s connection; leaving it on Telecom");
            return;
        }
        C9721q.m38951k(TAG, "Telecom didn't ask for " + callId + "'s ring; ringing it app-managed");
        c3138a.m16357a(callId);
        showRing$NativeShell_googleProdRelease(callId);
    }

    /* JADX INFO: renamed from: postToMain-VtjQ1oo, reason: not valid java name */
    private final void m52835postToMainVtjQ1oo(long after, Function0<Unit> block) {
        C0997k.m5804d(getMainScope(), C0979g1.m5663c(), null, new C3136g(after, block, null), 2, null);
    }

    /* JADX INFO: renamed from: postToMain-VtjQ1oo$default, reason: not valid java name */
    public static /* synthetic */ void m52836postToMainVtjQ1oo$default(CallingHandler callingHandler, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = C7321a.INSTANCE.m30683b();
        }
        callingHandler.m52835postToMainVtjQ1oo(j10, function0);
    }

    private final void ring(Context context, final String callId) {
        final ActiveCall activeCallM45590n = C11762d.f43084a.m45590n(callId, new Function1() { // from class: ul.p
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.ring$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.q
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.ring$lambda$1((ActiveCall) obj);
            }
        });
        if (activeCallM45590n == null) {
            return;
        }
        loadAvatar(context, callId);
        int i10 = C3130a.f12708b[C3138a.f12734a.m16363g(context, activeCallM45590n).ordinal()];
        if (i10 == 1) {
            m52835postToMainVtjQ1oo(TELECOM_TIMEOUT, new Function0() { // from class: ul.r
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallingHandler.ring$lambda$2(callId, activeCallM45590n);
                }
            });
        } else if (i10 == 2) {
            m52836postToMainVtjQ1oo$default(this, 0L, new Function0() { // from class: ul.s
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallingHandler.ring$lambda$3(callId);
                }
            }, 1, null);
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            showRing$NativeShell_googleProdRelease(callId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ring$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m45572m(EnumC11783n0.WAITING_FOR_TURN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall ring$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.m45560b(it, null, 0, 0, null, null, null, EnumC11783n0.WAITING_FOR_TELECOM, 0, null, null, 959, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ring$lambda$2(String str, ActiveCall activeCall) {
        INSTANCE.onTelecomTimeout(str, activeCall.getRecord());
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ring$lambda$3(String str) {
        INSTANCE.failCall$NativeShell_googleProdRelease(str);
        return Unit.f28062a;
    }

    public static final synchronized void setup(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isCallingEnabled()) {
            Context applicationContext = context.getApplicationContext();
            appContext = applicationContext;
            C11772i c11772i = C11772i.f43130a;
            Intrinsics.checkNotNull(applicationContext);
            c11772i.m45601d(applicationContext);
            C3138a.f12734a.m16364h(applicationContext);
            CallingHandler callingHandler = INSTANCE;
            callingHandler.followCalls(applicationContext);
            if (coreListener == null) {
                coreListener = coreListenerFactory.invoke(callingHandler);
            }
        }
    }

    public static final void setupAsync(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0997k.m5804d(INSTANCE.getIoScope(), null, null, new C3137h(context.getApplicationContext(), null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showRing$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m45572m(EnumC11783n0.WAITING_FOR_TELECOM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall showRing$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.m45560b(it, null, 0, 0, null, null, null, EnumC11783n0.WAITING_FOR_AVATAR, 0, null, null, 959, null);
    }

    private final void startOngoingCall(String callId) {
        C11762d.f43084a.m45590n(callId, new Function1() { // from class: ul.c0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.startOngoingCall$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.d0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.startOngoingCall$lambda$1((ActiveCall) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startOngoingCall$lambda$0(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPhase() == EnumC11774j.RINGING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActiveCall startOngoingCall$lambda$1(ActiveCall it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ActiveCall.m45560b(it, null, 0, 0, null, null, EnumC11774j.ONGOING, null, 0, null, null, 991, null);
    }

    public final void answerCall$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        ICallingCoreListener iCallingCoreListener = coreListener;
        if (iCallingCoreListener == null) {
            return;
        }
        iCallingCoreListener.answerIncomingCall(callId);
        startOngoingCall(callId);
    }

    public final void declineCall$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        ICallingCoreListener iCallingCoreListener = coreListener;
        if (iCallingCoreListener != null) {
            iCallingCoreListener.endCall(callId, END_REASON_USER);
        }
    }

    public final void failCall$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        endCall(callId, 1);
        ICallingCoreListener iCallingCoreListener = coreListener;
        if (iCallingCoreListener == null) {
            return;
        }
        C9721q.m38951k(TAG, "failCall(" + callId + "): reporting FAILED to the engine");
        iCallingCoreListener.endCall(callId, END_REASON_FAILED);
    }

    public final void forwardIncomingCallToEngine$NativeShell_googleProdRelease(@NotNull Context context, @NotNull IncomingCall call) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(call, "call");
        setup(context);
        ICallingCoreListener iCallingCoreListener = coreListener;
        if (iCallingCoreListener == null) {
            return;
        }
        C11762d c11762d = C11762d.f43084a;
        ActiveCall activeCallM45579b = c11762d.m45579b(c11762d.m45588k(call.getCallId(), call.getCallerUserId(), call.getCallerName()));
        if (activeCallM45579b == null) {
            C9721q.m38948h(TAG, "duplicate push for live call " + call.getCallId() + "; dropping");
            return;
        }
        try {
            iCallingCoreListener.receiveIncomingCall(call.getCallData());
        } catch (RuntimeException e10) {
            C9721q.m38945e(TAG, "engine didn't take call " + call.getCallId() + ": " + e10.getMessage());
            C11762d.f43084a.m45581d(activeCallM45579b);
        }
    }

    /* JADX INFO: renamed from: getAVATAR_TIMEOUT-UwyO8pc$NativeShell_googleProdRelease, reason: not valid java name */
    public final long m52837getAVATAR_TIMEOUTUwyO8pc$NativeShell_googleProdRelease() {
        return AVATAR_TIMEOUT;
    }

    @NotNull
    public final Function1<IPlatformCalling, ICallingCoreListener> getCoreListenerFactory$NativeShell_googleProdRelease() {
        return coreListenerFactory;
    }

    public final boolean getDebugForceCallingEnabled() {
        return debugForceCallingEnabled;
    }

    @NotNull
    public final Function0<Boolean> getEngineFlagsLoaded$NativeShell_googleProdRelease() {
        return engineFlagsLoaded;
    }

    @NotNull
    public final InterfaceC10125n<Context, Long, Function1<? super Bitmap, Unit>, Unit> getFetchAvatar$NativeShell_googleProdRelease() {
        return fetchAvatar;
    }

    @Nullable
    public final Object loadAvatarWithTimeout$NativeShell_googleProdRelease(@NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull Function1<? super InterfaceC4681b<? super Bitmap>, ? extends Object> function1, @NotNull InterfaceC4681b<? super Bitmap> interfaceC4681b) {
        return C0981g3.m5683f(AVATAR_TIMEOUT, new C3133d(C0997k.m5802b(interfaceC1021p0, null, null, new C3134e(function1, null), 3, null), null), interfaceC4681b);
    }

    public final void onAvatarLoaded$NativeShell_googleProdRelease(@NotNull String callId, @Nullable final Bitmap avatar) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (C11762d.m45577o(C11762d.f43084a, callId, null, new Function1() { // from class: ul.n
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.onAvatarLoaded$lambda$0(avatar, (ActiveCall) obj);
            }
        }, 2, null) == null) {
            return;
        }
        alertIfReady(callId);
    }

    @Override // com.roblox.protocols.callingplatforminterface.generated.IPlatformCalling
    public void onCallingRemoved(@NotNull final String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        onMainThread(new Function0() { // from class: ul.e0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.onCallingRemoved$lambda$0(callId);
            }
        });
    }

    @Override // com.roblox.protocols.callingplatforminterface.generated.IPlatformCalling
    public void onCallingStateChange(@NotNull CallingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        String callId = state.getCallId();
        Intrinsics.checkNotNullExpressionValue(callId, "getCallId(...)");
        CallingStatus status = state.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        onCallingStatus$NativeShell_googleProdRelease(callId, status);
    }

    public final void onCallingStatus$NativeShell_googleProdRelease(@NotNull final String callId, @NotNull final CallingStatus status) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(status, "status");
        onMainThread(new Function0() { // from class: ul.y
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallingHandler.onCallingStatus$lambda$0(status, callId);
            }
        });
    }

    public final void onTelecomRefused$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        ActiveCall activeCallM45585h = C11762d.f43084a.m45585h(callId);
        if (activeCallM45585h == null || !activeCallM45585h.m45572m(EnumC11783n0.WAITING_FOR_TELECOM)) {
            return;
        }
        failCall$NativeShell_googleProdRelease(callId);
    }

    public final void resetForTest$NativeShell_googleProdRelease() {
        appContext = null;
        coreListener = null;
        C0985h2.m5691f(getMainScope().getCoroutineContext(), null, 1, null);
        surfaces = null;
        C11762d.f43084a.m45580c();
        C11772i.f43130a.m45606i();
        debugForceCallingEnabled = true;
    }

    public final void setCoreListenerFactory$NativeShell_googleProdRelease(@NotNull Function1<? super IPlatformCalling, ? extends ICallingCoreListener> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        coreListenerFactory = function1;
    }

    public final void setDebugForceCallingEnabled(boolean z10) {
        debugForceCallingEnabled = z10;
    }

    public final void setEngineFlagsLoaded$NativeShell_googleProdRelease(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        engineFlagsLoaded = function0;
    }

    public final void setFetchAvatar$NativeShell_googleProdRelease(@NotNull InterfaceC10125n<? super Context, ? super Long, ? super Function1<? super Bitmap, Unit>, Unit> interfaceC10125n) {
        Intrinsics.checkNotNullParameter(interfaceC10125n, "<set-?>");
        fetchAvatar = interfaceC10125n;
    }

    public final void showRing$NativeShell_googleProdRelease(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (C11762d.f43084a.m45590n(callId, new Function1() { // from class: ul.t
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CallingHandler.showRing$lambda$0((ActiveCall) obj));
            }
        }, new Function1() { // from class: ul.u
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallingHandler.showRing$lambda$1((ActiveCall) obj);
            }
        }) == null) {
            return;
        }
        alertIfReady(callId);
    }
}
