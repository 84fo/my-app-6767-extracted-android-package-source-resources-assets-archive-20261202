package ch;

import ai.C0192h;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.roblox.protocols.nativeadsplatforminterface.generated.INativeAdsCoreListener;
import com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds;
import com.roblox.protocols.nativeadsplatforminterface.generated.InitializeSdkFailureReason;
import com.roblox.protocols.nativeadsplatforminterface.generated.LoadAdFailureReason;
import com.roblox.universalapp.ads.JNINativeAdsProtocol;
import com.roblox.universalapp.ads.NoopGmaSdkController;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import hm.C6216b;
import hm.C6219e;
import hm.C6222h;
import hm.EnumC6215a;
import hm.InterfaceC6217c;
import hm.InterfaceC6220f;
import hm.InterfaceC6223i;
import hm.InterfaceC6224j;
import hm.InterfaceC6225k;
import im.GetQueryInfoError;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import jm.EnumC6895c;
import jm.NativeAdsProgressData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p019av.AbstractC1003l0;
import p019av.C0971e3;
import p019av.C0979g1;
import p019av.C0981g3;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1060z;
import p019av.C1063z2;
import p019av.InterfaceC1008m0;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1052x;
import p140fu.C5447c;
import p340ok.C9721q;
import p369pu.InterfaceC10125n;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.AbstractC7238a;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: renamed from: ch.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ]2\u00020\u0001:\u0001KB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0019H\u0016¢\u0006\u0004\b#\u0010 J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0019H\u0016¢\u0006\u0004\b%\u0010 J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010'J/\u0010(\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010)Jg\u00103\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00192\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b5\u0010\u001cJ\u000f\u00106\u001a\u00020\u000eH\u0016¢\u0006\u0004\b6\u0010\u0012J\u0017\u00107\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b7\u0010'J[\u0010>\u001a\u00020\u000e2\u0006\u00109\u001a\u0002082\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e0\b2\u001e\u0010=\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e0;H\u0002¢\u0006\u0004\b>\u0010?J.\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00190A2\u0006\u00109\u001a\u0002082\u0006\u0010!\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u0019H\u0082@¢\u0006\u0004\bB\u0010CJ-\u0010G\u001a\u00020\u000e2\u001c\u0010F\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0D\u0012\u0006\u0012\u0004\u0018\u00010E0\bH\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR$\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR,\u0010\\\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190A0Y0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006^"}, m29992d2 = {"Lch/i;", "Lcom/roblox/protocols/nativeadsplatforminterface/generated/IPlatformNativeAds;", "Lhm/i;", "moduleInstaller", "Lhm/c;", "gmaSdkController", "Lav/p0;", "scope", "Lkotlin/Function1;", "Lcom/roblox/protocols/nativeadsplatforminterface/generated/INativeAdsCoreListener;", "setPlatformImpl", "<init>", "(Lhm/i;Lhm/c;Lav/p0;Lkotlin/jvm/functions/Function1;)V", "controller", BuildConfig.FLAVOR, "n", "(Lhm/c;)V", "i", "()V", BuildConfig.FLAVOR, "eagerInstall", "install", "(Z)V", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "experimentVariant", "initialize", "(ILjava/lang/String;)V", "requestId", "initializeAdUnitId", "initializeSdk", "(Ljava/lang/String;Ljava/lang/String;)V", "adTracingId", "adUnitId", "loadInterstitialAd", "adResponseJson", "onServeInterstitialAdResponse", "onServeInterstitialAdFailed", "(Ljava/lang/String;)V", "getQueryInfo", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "adString", "durationNeededEnum", BuildConfig.FLAVOR, "durationNeededForRewardMs", "isEuUser", "creativeUrl", "uiExperimentData", "gmaAdType", "isClickable", "setAdString", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "showAd", "cleanupAd", "destroyInterstitialAd", "Lhm/a;", "adFormat", "onSuccess", "Lkotlin/Function3;", "Lcom/roblox/protocols/nativeadsplatforminterface/generated/LoadAdFailureReason;", "onFailure", "k", "(Lhm/a;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lpu/n;)V", "queryInfo", "Lzt/n;", "o", "(Lhm/a;Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Leu/b;", BuildConfig.FLAVOR, "block", "j", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lhm/i;", "b", "Lhm/c;", "c", "Lav/p0;", "d", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "e", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cleanedUp", "f", "Lcom/roblox/protocols/nativeadsplatforminterface/generated/INativeAdsCoreListener;", "nativeAdsCore", "Ljava/util/concurrent/ConcurrentHashMap;", "Lav/x;", "g", "Ljava/util/concurrent/ConcurrentHashMap;", "pendingServeAds", "h", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1652i extends IPlatformNativeAds {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6223i moduleInstaller;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public volatile InterfaceC6217c gmaSdkController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<C1652i, INativeAdsCoreListener> setPlatformImpl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean cleanedUp;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public INativeAdsCoreListener nativeAdsCore;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, InterfaceC1052x<C13946n<String>>> pendingServeAds;

    /* JADX INFO: renamed from: ch.i$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements Function1<IPlatformNativeAds, INativeAdsCoreListener> {

        /* JADX INFO: renamed from: a */
        public static final a f6674a = new a();

        public a() {
            super(1, INativeAdsCoreListener.class, "setPlatformImpl", "setPlatformImpl(Lcom/roblox/protocols/nativeadsplatforminterface/generated/IPlatformNativeAds;)Lcom/roblox/protocols/nativeadsplatforminterface/generated/INativeAdsCoreListener;", 0);
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final INativeAdsCoreListener invoke(IPlatformNativeAds iPlatformNativeAds) {
            return INativeAdsCoreListener.setPlatformImpl(iPlatformNativeAds);
        }
    }

    /* JADX INFO: renamed from: ch.i$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6675a;

        static {
            int[] iArr = new int[EnumC6215a.values().length];
            try {
                iArr[EnumC6215a.Interstitial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6215a.Rewarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6675a = iArr;
        }
    }

    /* JADX INFO: renamed from: ch.i$d */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$cleanupAd$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6676t;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C1652i.this.new d(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f6676t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C1652i.this.gmaSdkController.mo16489f();
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$e */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$destroyInterstitialAd$1", m26366f = "NativeAdsHandler.kt", m26367l = {442}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6678t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f6680v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6680v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C1652i.this.new e(this.f6680v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6678t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC6217c interfaceC6217c = C1652i.this.gmaSdkController;
                EnumC6215a enumC6215a = EnumC6215a.Interstitial;
                String str = this.f6680v;
                this.f6678t = 1;
                if (interfaceC6217c.mo16485a(enumC6215a, str, this) == objM24843e) {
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

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$enqueue$1", m26366f = "NativeAdsHandler.kt", m26367l = {452}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6681t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function1<InterfaceC4681b<? super Unit>, Object> f6682u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> function1, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f6682u = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new f(this.f6682u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6681t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Function1<InterfaceC4681b<? super Unit>, Object> function1 = this.f6682u;
                this.f6681t = 1;
                if (function1.invoke(this) == objM24843e) {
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

    /* JADX INFO: renamed from: ch.i$g */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$getQueryInfo$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class g extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6683t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f6684u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f6685v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C1652i f6686w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ int f6687x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f6688y;

        /* JADX INFO: renamed from: ch.i$g$a */
        @Metadata(m29991d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"ch/i$g$a", "Lhm/j;", BuildConfig.FLAVOR, "queryInfo", BuildConfig.FLAVOR, "onSuccess", "(Ljava/lang/String;)V", "Lim/a;", "error", "a", "(Lim/a;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements InterfaceC6224j {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C1652i f6689a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ boolean f6690b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ int f6691c;

            /* JADX INFO: renamed from: ch.i$g$a$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$getQueryInfo$1$1$onFailure$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class C14002a extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f6692t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ boolean f6693u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ GetQueryInfoError f6694v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ C1652i f6695w;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ int f6696x;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14002a(boolean z10, GetQueryInfoError getQueryInfoError, C1652i c1652i, int i10, InterfaceC4681b<? super C14002a> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f6693u = z10;
                    this.f6694v = getQueryInfoError;
                    this.f6695w = c1652i;
                    this.f6696x = i10;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new C14002a(this.f6693u, this.f6694v, this.f6695w, this.f6696x, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f6692t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    if (this.f6693u) {
                        EnumC1645b enumC1645b = EnumC1645b.TERMINAL;
                        String message = this.f6694v.getMessage();
                        if (message == null) {
                            message = "UNKNOWN";
                        }
                        C1655l.m9064e(enumC1645b, message);
                    }
                    INativeAdsCoreListener iNativeAdsCoreListener = this.f6695w.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        iNativeAdsCoreListener.onGetQueryInfoCompleted(this.f6696x, BuildConfig.FLAVOR);
                    }
                    return Unit.f28062a;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((C14002a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX INFO: renamed from: ch.i$g$a$b */
            @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$getQueryInfo$1$1$onSuccess$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class b extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f6697t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ boolean f6698u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ C1652i f6699v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ int f6700w;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ String f6701x;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(boolean z10, C1652i c1652i, int i10, String str, InterfaceC4681b<? super b> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f6698u = z10;
                    this.f6699v = c1652i;
                    this.f6700w = i10;
                    this.f6701x = str;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new b(this.f6698u, this.f6699v, this.f6700w, this.f6701x, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f6697t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    if (this.f6698u) {
                        C1655l.m9064e(EnumC1645b.TERMINAL, "success");
                    }
                    INativeAdsCoreListener iNativeAdsCoreListener = this.f6699v.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        int i10 = this.f6700w;
                        String str = this.f6701x;
                        if (str == null) {
                            str = BuildConfig.FLAVOR;
                        }
                        iNativeAdsCoreListener.onGetQueryInfoCompleted(i10, str);
                    }
                    return Unit.f28062a;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            public a(C1652i c1652i, boolean z10, int i10) {
                this.f6689a = c1652i;
                this.f6690b = z10;
                this.f6691c = i10;
            }

            @Override // hm.InterfaceC6224j
            /* JADX INFO: renamed from: a */
            public void mo9036a(GetQueryInfoError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C1652i c1652i = this.f6689a;
                c1652i.m9028j(new C14002a(this.f6690b, error, c1652i, this.f6691c, null));
            }

            @Override // hm.InterfaceC6224j
            public void onSuccess(String queryInfo) {
                C1652i c1652i = this.f6689a;
                c1652i.m9028j(new b(this.f6690b, c1652i, this.f6691c, queryInfo, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, C1652i c1652i, int i10, String str3, InterfaceC4681b<? super g> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6684u = str;
            this.f6685v = str2;
            this.f6686w = c1652i;
            this.f6687x = i10;
            this.f6688y = str3;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f6684u, this.f6685v, this.f6686w, this.f6687x, this.f6688y, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f6683t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            boolean z10 = Intrinsics.m30301c(this.f6684u, "IsolatedRewarded") || Intrinsics.m30301c(this.f6684u, "NonIsolatedRewarded");
            if (z10) {
                C1655l.m9065f(EnumC1645b.ATTEMPT, null, 2, null);
            }
            if (this.f6685v.length() != 0) {
                this.f6686w.gmaSdkController.mo16488d(this.f6685v, this.f6688y, this.f6684u, new a(this.f6686w, z10, this.f6687x));
                return Unit.f28062a;
            }
            if (z10) {
                C1655l.m9064e(EnumC1645b.TERMINAL, "MISSING_AD_TRACING_ID");
            }
            INativeAdsCoreListener iNativeAdsCoreListener = this.f6686w.nativeAdsCore;
            if (iNativeAdsCoreListener != null) {
                iNativeAdsCoreListener.onGetQueryInfoCompleted(this.f6687x, BuildConfig.FLAVOR);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$h */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$initialize$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class h extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6702t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f6704v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ int f6705w;

        /* JADX INFO: renamed from: ch.i$h$a */
        @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$initialize$1$1$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f6706t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C1652i f6707u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ int f6708v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ Boolean f6709w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ String f6710x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1652i c1652i, int i10, Boolean bool, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f6707u = c1652i;
                this.f6708v = i10;
                this.f6709w = bool;
                this.f6710x = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f6707u, this.f6708v, this.f6709w, this.f6710x, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f6706t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                INativeAdsCoreListener iNativeAdsCoreListener = this.f6707u.nativeAdsCore;
                if (iNativeAdsCoreListener != null) {
                    int i10 = this.f6708v;
                    Boolean bool = this.f6709w;
                    Intrinsics.checkNotNull(bool);
                    iNativeAdsCoreListener.onInitializeCompleted(i10, bool.booleanValue(), this.f6710x);
                }
                return Unit.f28062a;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, int i10, InterfaceC4681b<? super h> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6704v = str;
            this.f6705w = i10;
        }

        /* JADX INFO: renamed from: q */
        public static final void m9040q(C1652i c1652i, int i10, Boolean bool, String str) {
            c1652i.m9028j(new a(c1652i, i10, bool, str, null));
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C1652i.this.new h(this.f6704v, this.f6705w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f6702t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC6217c interfaceC6217c = C1652i.this.gmaSdkController;
            String str = this.f6704v;
            final C1652i c1652i = C1652i.this;
            final int i10 = this.f6705w;
            interfaceC6217c.mo16491i(str, new BiConsumer() { // from class: ch.j
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj2, Object obj3) {
                    C1652i.h.m9040q(c1652i, i10, (Boolean) obj2, (String) obj3);
                }
            });
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$i */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$initializeSdk$1", m26366f = "NativeAdsHandler.kt", m26367l = {185, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class i extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6711t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f6713v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f6714w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, String str2, InterfaceC4681b<? super i> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6713v = str;
            this.f6714w = str2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C1652i.this.new i(this.f6713v, this.f6714w, interfaceC4681b);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006c  */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        
            if (r5.mo9011b(r1, r4) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00a0, code lost:
        
            if (r5 == r0) goto L34;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo16487c;
            INativeAdsCoreListener iNativeAdsCoreListener;
            InitializeSdkFailureReason initializeSdkFailureReason;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6711t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (C1652i.this.gmaSdkController instanceof NoopGmaSdkController) {
                    if (!JNINativeAdsProtocol.getGmaSdkBackgroundInstallIxpEnabled()) {
                        C9721q.m38948h("NativeAdsHandler", "gmasdk is not installed, trigger the installation");
                        if (C1336h.m7066a().mo7373r1()) {
                            InterfaceC6223i interfaceC6223i = C1652i.this.moduleInstaller;
                            InterfaceC6223i.a aVar = InterfaceC6223i.a.BACKGROUND;
                            this.f6711t = 1;
                        } else {
                            C1652i.this.moduleInstaller.mo9010a(false);
                        }
                    }
                    iNativeAdsCoreListener = C1652i.this.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        iNativeAdsCoreListener.onInitializeSdkFailed(this.f6713v, InitializeSdkFailureReason.NOTINSTALLED, "gmasdk module not installed");
                    }
                    return Unit.f28062a;
                }
                if (C1336h.m7066a().mo7135J4()) {
                    INativeAdsCoreListener iNativeAdsCoreListener2 = C1652i.this.nativeAdsCore;
                    if (iNativeAdsCoreListener2 != null) {
                        iNativeAdsCoreListener2.onInitializeSdkSuccess(this.f6713v);
                    }
                    return Unit.f28062a;
                }
                InterfaceC6217c interfaceC6217c = C1652i.this.gmaSdkController;
                String str = this.f6714w;
                this.f6711t = 2;
                objMo16487c = interfaceC6217c.mo16487c(str, this);
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
                iNativeAdsCoreListener = C1652i.this.nativeAdsCore;
                if (iNativeAdsCoreListener != null) {
                    iNativeAdsCoreListener.onInitializeSdkFailed(this.f6713v, InitializeSdkFailureReason.NOTINSTALLED, "gmasdk module not installed");
                }
                return Unit.f28062a;
            }
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            objMo16487c = ((C13946n) obj).getValue();
            C1652i c1652i = C1652i.this;
            String str2 = this.f6713v;
            if (C13946n.m52697h(objMo16487c)) {
                INativeAdsCoreListener iNativeAdsCoreListener3 = c1652i.nativeAdsCore;
                if (iNativeAdsCoreListener3 != null) {
                    iNativeAdsCoreListener3.onInitializeSdkSuccess(str2);
                }
            }
            C1652i c1652i2 = C1652i.this;
            String str3 = this.f6713v;
            Throwable thM52694e = C13946n.m52694e(objMo16487c);
            if (thM52694e != null) {
                if (thM52694e instanceof C6216b) {
                    initializeSdkFailureReason = InitializeSdkFailureReason.NATIVESHUTTINGDOWN;
                } else {
                    initializeSdkFailureReason = thM52694e instanceof C0971e3 ? InitializeSdkFailureReason.TIMEDOUT : InitializeSdkFailureReason.UNDEFINED;
                }
                INativeAdsCoreListener iNativeAdsCoreListener4 = c1652i2.nativeAdsCore;
                if (iNativeAdsCoreListener4 != null) {
                    String message = thM52694e.getMessage();
                    if (message == null) {
                        message = BuildConfig.FLAVOR;
                    }
                    iNativeAdsCoreListener4.onInitializeSdkFailed(str3, initializeSdkFailureReason, message);
                }
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$j */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$install$1", m26366f = "NativeAdsHandler.kt", m26367l = {157, 159}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class j extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6715t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ boolean f6716u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C1652i f6717v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z10, C1652i c1652i, InterfaceC4681b<? super j> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6716u = z10;
            this.f6717v = c1652i;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new j(this.f6716u, this.f6717v, interfaceC4681b);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        
            if (r6.mo9011b(r1, r5) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
        
            if (r6.mo9011b(r1, r5) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
        
            return r0;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6715t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (JNINativeAdsProtocol.getGmaSdkBackgroundInstallIxpEnabled() && C0192h.m635y()) {
                    C9721q.m38948h("NativeAdsHandler", "engine triggered gmasdk install, eager install: " + this.f6716u);
                    if (this.f6716u) {
                        InterfaceC6223i interfaceC6223i = this.f6717v.moduleInstaller;
                        InterfaceC6223i.a aVar = InterfaceC6223i.a.BACKGROUND;
                        this.f6715t = 1;
                    } else {
                        InterfaceC6223i interfaceC6223i2 = this.f6717v.moduleInstaller;
                        InterfaceC6223i.a aVar2 = InterfaceC6223i.a.DEFERRED;
                        this.f6715t = 2;
                    }
                } else {
                    this.f6717v.moduleInstaller.mo9010a(this.f6716u);
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$k */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$loadAd$1", m26366f = "NativeAdsHandler.kt", m26367l = {239}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class k extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6718t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f6719u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC10125n<String, LoadAdFailureReason, String, Unit> f6720v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C1652i f6721w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ EnumC6215a f6722x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f6723y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Function1<String, Unit> f6724z;

        /* JADX INFO: renamed from: ch.i$k$a */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "queryInfo", "Lzt/n;", "<anonymous>", "(Ljava/lang/String;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$loadAd$1$1", m26366f = "NativeAdsHandler.kt", m26367l = {240}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<String, InterfaceC4681b<? super C13946n<? extends String>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f6725t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f6726u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C1652i f6727v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ EnumC6215a f6728w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ String f6729x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1652i c1652i, EnumC6215a enumC6215a, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f6727v = c1652i;
                this.f6728w = enumC6215a;
                this.f6729x = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(this.f6727v, this.f6728w, this.f6729x, interfaceC4681b);
                aVar.f6726u = obj;
                return aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM9031o;
                String str = (String) this.f6726u;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f6725t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C1652i c1652i = this.f6727v;
                    EnumC6215a enumC6215a = this.f6728w;
                    String str2 = this.f6729x;
                    this.f6726u = C6015l.m26378a(str);
                    this.f6725t = 1;
                    objM9031o = c1652i.m9031o(enumC6215a, str2, str, this);
                    if (objM9031o == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    objM9031o = ((C13946n) obj).getValue();
                }
                return C13946n.m52690a(objM9031o);
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(String str, InterfaceC4681b<? super C13946n<String>> interfaceC4681b) {
                return ((a) create(str, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(String str, InterfaceC10125n<? super String, ? super LoadAdFailureReason, ? super String, Unit> interfaceC10125n, C1652i c1652i, EnumC6215a enumC6215a, String str2, Function1<? super String, Unit> function1, InterfaceC4681b<? super k> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6719u = str;
            this.f6720v = interfaceC10125n;
            this.f6721w = c1652i;
            this.f6722x = enumC6215a;
            this.f6723y = str2;
            this.f6724z = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new k(this.f6719u, this.f6720v, this.f6721w, this.f6722x, this.f6723y, this.f6724z, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            k kVar;
            Object objMo16490g;
            LoadAdFailureReason loadAdFailureReasonM26910a;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6718t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (this.f6719u.length() == 0) {
                    this.f6720v.invoke(this.f6719u, LoadAdFailureReason.ADTRACINGIDABSENT, "adTracingId is empty");
                    return Unit.f28062a;
                }
                InterfaceC6217c interfaceC6217c = this.f6721w.gmaSdkController;
                EnumC6215a enumC6215a = this.f6722x;
                String str = this.f6719u;
                String str2 = this.f6723y;
                a aVar = new a(this.f6721w, enumC6215a, str, null);
                this.f6718t = 1;
                kVar = this;
                objMo16490g = interfaceC6217c.mo16490g(enumC6215a, str, str2, aVar, kVar);
                if (objMo16490g == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objMo16490g = ((C13946n) obj).getValue();
                kVar = this;
            }
            Function1<String, Unit> function1 = kVar.f6724z;
            String str3 = kVar.f6719u;
            if (C13946n.m52697h(objMo16490g)) {
                function1.invoke(str3);
            }
            InterfaceC10125n<String, LoadAdFailureReason, String, Unit> interfaceC10125n = kVar.f6720v;
            String str4 = kVar.f6719u;
            Throwable thM52694e = C13946n.m52694e(objMo16490g);
            if (thM52694e != null) {
                if (thM52694e instanceof C6216b) {
                    loadAdFailureReasonM26910a = LoadAdFailureReason.NATIVESHUTTINGDOWN;
                } else {
                    C6219e c6219e = thM52694e instanceof C6219e ? (C6219e) thM52694e : null;
                    loadAdFailureReasonM26910a = C6222h.m26910a(c6219e != null ? c6219e.getReason() : null);
                }
                String message = thM52694e.getMessage();
                if (message == null) {
                    message = BuildConfig.FLAVOR;
                }
                interfaceC10125n.invoke(str4, loadAdFailureReasonM26910a, message);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((k) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$l */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$replaceNoopGmaSdkController$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class l extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6730t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC6217c f6732v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC6217c interfaceC6217c, InterfaceC4681b<? super l> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6732v = interfaceC6217c;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C1652i.this.new l(this.f6732v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f6730t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C1652i.this.gmaSdkController = this.f6732v;
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((l) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$m */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler", m26366f = "NativeAdsHandler.kt", m26367l = {277}, m26368m = "serveAd-BWLJW6A", m26369v = 1)
    public static final class m extends AbstractC6007d {

        /* JADX INFO: renamed from: B */
        public int f6734B;

        /* JADX INFO: renamed from: t */
        public Object f6735t;

        /* JADX INFO: renamed from: u */
        public Object f6736u;

        /* JADX INFO: renamed from: v */
        public Object f6737v;

        /* JADX INFO: renamed from: w */
        public Object f6738w;

        /* JADX INFO: renamed from: x */
        public Object f6739x;

        /* JADX INFO: renamed from: y */
        public Object f6740y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f6741z;

        public m(InterfaceC4681b<? super m> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f6741z = obj;
            this.f6734B |= Integer.MIN_VALUE;
            Object objM9031o = C1652i.this.m9031o(null, null, null, this);
            return objM9031o == C5447c.m24843e() ? objM9031o : C13946n.m52690a(objM9031o);
        }
    }

    /* JADX INFO: renamed from: ch.i$n */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$serveAd$2", m26366f = "NativeAdsHandler.kt", m26367l = {278}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class n extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends String>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6742t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC1052x<C13946n<String>> f6743u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC1052x<C13946n<String>> interfaceC1052x, InterfaceC4681b<? super n> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f6743u = interfaceC1052x;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new n(this.f6743u, interfaceC4681b);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<String>> interfaceC4681b) {
            return ((n) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f6742t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC1052x<C13946n<String>> interfaceC1052x = this.f6743u;
            this.f6742t = 1;
            Object objMo5954y = interfaceC1052x.mo5954y(this);
            return objMo5954y == objM24843e ? objM24843e : objMo5954y;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends String>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<String>>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: ch.i$o */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$setAdString$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class o extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ String f6744A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ String f6745B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ boolean f6746C;

        /* JADX INFO: renamed from: D */
        public final /* synthetic */ String f6747D;

        /* JADX INFO: renamed from: E */
        public final /* synthetic */ String f6748E;

        /* JADX INFO: renamed from: F */
        public final /* synthetic */ String f6749F;

        /* JADX INFO: renamed from: t */
        public int f6750t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f6751u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C1652i f6752v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ int f6753w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ long f6754x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f6755y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ boolean f6756z;

        /* JADX INFO: renamed from: ch.i$o$a */
        @Metadata(m29991d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ch/i$o$a", "Lhm/f;", BuildConfig.FLAVOR, "onSuccess", "()V", BuildConfig.FLAVOR, "errorMessage", "onFailure", "(Ljava/lang/String;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements InterfaceC6220f {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C1652i f6757a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f6758b;

            /* JADX INFO: renamed from: ch.i$o$a$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$setAdString$1$1$onFailure$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class C14003a extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f6759t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C1652i f6760u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ int f6761v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ String f6762w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14003a(C1652i c1652i, int i10, String str, InterfaceC4681b<? super C14003a> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f6760u = c1652i;
                    this.f6761v = i10;
                    this.f6762w = str;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new C14003a(this.f6760u, this.f6761v, this.f6762w, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f6759t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    INativeAdsCoreListener iNativeAdsCoreListener = this.f6760u.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        iNativeAdsCoreListener.onSetAdStringCompleted(this.f6761v, false, this.f6762w);
                    }
                    return Unit.f28062a;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((C14003a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX INFO: renamed from: ch.i$o$a$b */
            @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$setAdString$1$1$onSuccess$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class b extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f6763t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C1652i f6764u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ int f6765v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C1652i c1652i, int i10, InterfaceC4681b<? super b> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f6764u = c1652i;
                    this.f6765v = i10;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new b(this.f6764u, this.f6765v, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f6763t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    INativeAdsCoreListener iNativeAdsCoreListener = this.f6764u.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        iNativeAdsCoreListener.onSetAdStringCompleted(this.f6765v, true, BuildConfig.FLAVOR);
                    }
                    return Unit.f28062a;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            public a(C1652i c1652i, int i10) {
                this.f6757a = c1652i;
                this.f6758b = i10;
            }

            @Override // hm.InterfaceC6220f
            public void onFailure(String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                C1652i c1652i = this.f6757a;
                c1652i.m9028j(new C14003a(c1652i, this.f6758b, errorMessage, null));
            }

            @Override // hm.InterfaceC6220f
            public void onSuccess() {
                C1652i c1652i = this.f6757a;
                c1652i.m9028j(new b(c1652i, this.f6758b, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, C1652i c1652i, int i10, long j10, String str2, boolean z10, String str3, String str4, boolean z11, String str5, String str6, String str7, InterfaceC4681b<? super o> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6751u = str;
            this.f6752v = c1652i;
            this.f6753w = i10;
            this.f6754x = j10;
            this.f6755y = str2;
            this.f6756z = z10;
            this.f6744A = str3;
            this.f6745B = str4;
            this.f6746C = z11;
            this.f6747D = str5;
            this.f6748E = str6;
            this.f6749F = str7;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new o(this.f6751u, this.f6752v, this.f6753w, this.f6754x, this.f6755y, this.f6756z, this.f6744A, this.f6745B, this.f6746C, this.f6747D, this.f6748E, this.f6749F, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f6750t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            if (this.f6751u.length() == 0) {
                INativeAdsCoreListener iNativeAdsCoreListener = this.f6752v.nativeAdsCore;
                if (iNativeAdsCoreListener != null) {
                    iNativeAdsCoreListener.onSetAdStringCompleted(this.f6753w, false, "adTracingId is empty");
                }
                return Unit.f28062a;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                long j10 = this.f6754x;
                String str = this.f6755y;
                boolean z10 = this.f6756z;
                String str2 = this.f6744A;
                String str3 = this.f6745B;
                boolean z11 = this.f6746C;
                String str4 = this.f6747D;
                String str5 = this.f6748E;
                String str6 = this.f6749F;
                jSONObject.put("durationNeededForRewardMs", j10);
                jSONObject.put("durationNeededEnum", str);
                jSONObject.put("isEUUser", z10);
                jSONObject.put("moderationExternalCreativeUrl", str2);
                jSONObject.put("gmaAdType", str3);
                jSONObject.put("isClickable", z11);
                jSONObject.put("uiExperimentData", new JSONObject(str4));
                jSONObject.put("adString", str5);
                jSONObject.put("adUnitId", str6);
                this.f6752v.gmaSdkController.mo16492j(this.f6751u, jSONObject, new a(this.f6752v, this.f6753w));
                return Unit.f28062a;
            } catch (JSONException e10) {
                INativeAdsCoreListener iNativeAdsCoreListener2 = this.f6752v.nativeAdsCore;
                if (iNativeAdsCoreListener2 != null) {
                    iNativeAdsCoreListener2.onSetAdStringCompleted(this.f6753w, false, "setAdString failed to construct JSON - " + e10);
                }
                return Unit.f28062a;
            }
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((o) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$p */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$showAd$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class p extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6766t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f6767u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C1652i f6768v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ int f6769w;

        /* JADX INFO: renamed from: ch.i$p$a */
        @Metadata(m29991d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"ch/i$p$a", "Lhm/k;", "Ljm/c;", "status", BuildConfig.FLAVOR, "watchDuration", BuildConfig.FLAVOR, "d", "(Ljm/c;F)V", BuildConfig.FLAVOR, "gmaAdType", BuildConfig.FLAVOR, "isEndCardVisible", "c", "(Ljava/lang/String;Z)V", "Ljm/b;", "progressData", "a", "(Ljm/b;)V", "reasonKey", "description", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements InterfaceC6225k {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C1652i f6770a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f6771b;

            /* JADX INFO: renamed from: ch.i$p$a$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$showAd$1$1$onAdProgress$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class C14004a extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f6772t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C1652i f6773u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ NativeAdsProgressData f6774v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14004a(C1652i c1652i, NativeAdsProgressData nativeAdsProgressData, InterfaceC4681b<? super C14004a> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f6773u = c1652i;
                    this.f6774v = nativeAdsProgressData;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new C14004a(this.f6773u, this.f6774v, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f6772t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    INativeAdsCoreListener iNativeAdsCoreListener = this.f6773u.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        iNativeAdsCoreListener.onAdProgress((float) this.f6774v.getAdProgress(), (float) this.f6774v.getVideoDuration(), this.f6774v.getPrice(), this.f6774v.getPricePrecisionType(), this.f6774v.getPriceCurrencyCode());
                    }
                    return Unit.f28062a;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((C14004a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX INFO: renamed from: ch.i$p$a$b */
            @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$showAd$1$1$onCtaClicked$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class b extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f6775t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ String f6776u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ C1652i f6777v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ boolean f6778w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(String str, C1652i c1652i, boolean z10, InterfaceC4681b<? super b> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f6776u = str;
                    this.f6777v = c1652i;
                    this.f6778w = z10;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new b(this.f6776u, this.f6777v, this.f6778w, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f6775t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    C9721q.m38948h("NativeAdsHandler", "cta clicked");
                    String str = this.f6776u;
                    if (str == null) {
                        C9721q.m38945e("NativeAdsHandler", "Invalid ad type, cannot log click");
                        return Unit.f28062a;
                    }
                    String str2 = Intrinsics.m30301c(str, "AppPromo") ? "AppPromo" : "ClickOut";
                    INativeAdsCoreListener iNativeAdsCoreListener = this.f6777v.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        iNativeAdsCoreListener.onCtaClick(str2, this.f6778w);
                    }
                    return Unit.f28062a;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX INFO: renamed from: ch.i$p$a$c */
            @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$showAd$1$1$onPlayBackEnded$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class c extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f6779t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C1652i f6780u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ int f6781v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ EnumC6895c f6782w;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ float f6783x;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C1652i c1652i, int i10, EnumC6895c enumC6895c, float f10, InterfaceC4681b<? super c> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f6780u = c1652i;
                    this.f6781v = i10;
                    this.f6782w = enumC6895c;
                    this.f6783x = f10;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new c(this.f6780u, this.f6781v, this.f6782w, this.f6783x, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f6779t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    INativeAdsCoreListener iNativeAdsCoreListener = this.f6780u.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        iNativeAdsCoreListener.onShowAdCompleted(this.f6781v, this.f6782w.getValue(), this.f6783x);
                    }
                    return Unit.f28062a;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((c) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX INFO: renamed from: ch.i$p$a$d */
            @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.client.ads.NativeAdsHandler$showAd$1$1$onUserReportAd$1", m26366f = "NativeAdsHandler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
            public static final class d extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f6784t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C1652i f6785u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ String f6786v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ String f6787w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(C1652i c1652i, String str, String str2, InterfaceC4681b<? super d> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f6785u = c1652i;
                    this.f6786v = str;
                    this.f6787w = str2;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new d(this.f6785u, this.f6786v, this.f6787w, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f6784t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    INativeAdsCoreListener iNativeAdsCoreListener = this.f6785u.nativeAdsCore;
                    if (iNativeAdsCoreListener != null) {
                        iNativeAdsCoreListener.onReportAd(this.f6786v, this.f6787w);
                    }
                    return Unit.f28062a;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((d) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            public a(C1652i c1652i, int i10) {
                this.f6770a = c1652i;
                this.f6771b = i10;
            }

            @Override // hm.InterfaceC6225k
            /* JADX INFO: renamed from: a */
            public void mo9052a(NativeAdsProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                C1652i c1652i = this.f6770a;
                c1652i.m9028j(new C14004a(c1652i, progressData, null));
            }

            @Override // hm.InterfaceC6225k
            /* JADX INFO: renamed from: b */
            public void mo9053b(String reasonKey, String description) {
                Intrinsics.checkNotNullParameter(reasonKey, "reasonKey");
                Intrinsics.checkNotNullParameter(description, "description");
                C1652i c1652i = this.f6770a;
                c1652i.m9028j(new d(c1652i, reasonKey, description, null));
            }

            @Override // hm.InterfaceC6225k
            /* JADX INFO: renamed from: c */
            public void mo9054c(String gmaAdType, boolean isEndCardVisible) {
                C1652i c1652i = this.f6770a;
                c1652i.m9028j(new b(gmaAdType, c1652i, isEndCardVisible, null));
            }

            @Override // hm.InterfaceC6225k
            /* JADX INFO: renamed from: d */
            public void mo9055d(EnumC6895c status, float watchDuration) {
                Intrinsics.checkNotNullParameter(status, "status");
                C1652i c1652i = this.f6770a;
                c1652i.m9028j(new c(c1652i, this.f6771b, status, watchDuration, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, C1652i c1652i, int i10, InterfaceC4681b<? super p> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f6767u = str;
            this.f6768v = c1652i;
            this.f6769w = i10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new p(this.f6767u, this.f6768v, this.f6769w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f6766t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            if (this.f6767u.length() != 0) {
                this.f6768v.gmaSdkController.mo16486b(this.f6767u, new a(this.f6768v, this.f6769w));
                return Unit.f28062a;
            }
            INativeAdsCoreListener iNativeAdsCoreListener = this.f6768v.nativeAdsCore;
            if (iNativeAdsCoreListener != null) {
                iNativeAdsCoreListener.onShowAdCompleted(this.f6769w, EnumC6895c.INTERNAL_ERROR.getValue(), 0.0f);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((p) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: ch.i$q */
    @Metadata(m29991d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"ch/i$q", "Lkotlin/coroutines/a;", "Lav/m0;", "Lkotlin/coroutines/CoroutineContext;", "context", BuildConfig.FLAVOR, "exception", BuildConfig.FLAVOR, "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class q extends AbstractC7238a implements InterfaceC1008m0 {
        public q(InterfaceC1008m0.Companion companion) {
            super(companion);
        }

        @Override // p019av.InterfaceC1008m0
        public void handleException(CoroutineContext context, Throwable exception) {
            C9721q.m38946f("NativeAdsHandler", "Uncaught exception in ads task", exception);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1652i(@NotNull InterfaceC6223i moduleInstaller, @NotNull InterfaceC6217c gmaSdkController, @NotNull InterfaceC1021p0 scope, @NotNull Function1<? super C1652i, ? extends INativeAdsCoreListener> setPlatformImpl) {
        Intrinsics.checkNotNullParameter(moduleInstaller, "moduleInstaller");
        Intrinsics.checkNotNullParameter(gmaSdkController, "gmaSdkController");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(setPlatformImpl, "setPlatformImpl");
        this.moduleInstaller = moduleInstaller;
        this.gmaSdkController = gmaSdkController;
        this.scope = scope;
        this.setPlatformImpl = setPlatformImpl;
        this.cleanedUp = new AtomicBoolean(false);
        this.pendingServeAds = new ConcurrentHashMap<>();
        this.nativeAdsCore = (INativeAdsCoreListener) setPlatformImpl.invoke(this);
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m9025l(C1652i c1652i, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INativeAdsCoreListener iNativeAdsCoreListener = c1652i.nativeAdsCore;
        if (iNativeAdsCoreListener != null) {
            iNativeAdsCoreListener.onLoadInterstitialAdSuccess(it);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m9026m(C1652i c1652i, String id2, LoadAdFailureReason reason, String message) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(message, "message");
        INativeAdsCoreListener iNativeAdsCoreListener = c1652i.nativeAdsCore;
        if (iNativeAdsCoreListener != null) {
            iNativeAdsCoreListener.onLoadInterstitialAdFailed(id2, reason, message);
        }
        return Unit.f28062a;
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void cleanupAd() {
        m9028j(new d(null));
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void destroyInterstitialAd(@NotNull String adTracingId) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        m9028j(new e(adTracingId, null));
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void getQueryInfo(int id2, @NotNull String adTracingId, @NotNull String adUnitId, @NotNull String experimentVariant) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(experimentVariant, "experimentVariant");
        m9028j(new g(experimentVariant, adTracingId, this, id2, adUnitId, null));
    }

    /* JADX INFO: renamed from: i */
    public final void m9027i() {
        if (!this.cleanedUp.compareAndSet(false, true)) {
            C9721q.m38945e("NativeAdsHandler", "cleanup() called more than once");
            return;
        }
        C9721q.m38948h("NativeAdsHandler", "cleanup");
        this.setPlatformImpl.invoke(null);
        this.nativeAdsCore = null;
        this.gmaSdkController.destroy();
        C1025q0.m5916f(this.scope, null, 1, null);
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void initialize(int id2, @NotNull String experimentVariant) {
        Intrinsics.checkNotNullParameter(experimentVariant, "experimentVariant");
        m9028j(new h(experimentVariant, id2, null));
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void initializeSdk(@NotNull String requestId, @NotNull String initializeAdUnitId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(initializeAdUnitId, "initializeAdUnitId");
        m9028j(new i(requestId, initializeAdUnitId, null));
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void install(boolean eagerInstall) {
        m9028j(new j(eagerInstall, this, null));
    }

    /* JADX INFO: renamed from: j */
    public final void m9028j(Function1<? super InterfaceC4681b<? super Unit>, ? extends Object> block) {
        if (C1025q0.m5919i(this.scope)) {
            C0997k.m5804d(this.scope, null, null, new f(block, null), 3, null);
        } else {
            C9721q.m38945e("NativeAdsHandler", "Failed to enqueue ads task");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m9029k(EnumC6215a adFormat, String adTracingId, String adUnitId, Function1<? super String, Unit> onSuccess, InterfaceC10125n<? super String, ? super LoadAdFailureReason, ? super String, Unit> onFailure) {
        m9028j(new k(adTracingId, onFailure, this, adFormat, adUnitId, onSuccess, null));
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void loadInterstitialAd(@NotNull String adTracingId, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        m9029k(EnumC6215a.Interstitial, adTracingId, adUnitId, new Function1() { // from class: ch.g
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C1652i.m9025l(this.f6664a, (String) obj);
            }
        }, new InterfaceC10125n() { // from class: ch.h
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C1652i.m9026m(this.f6665a, (String) obj, (LoadAdFailureReason) obj2, (String) obj3);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public final void m9030n(@NotNull InterfaceC6217c controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        InterfaceC6217c interfaceC6217c = this.gmaSdkController;
        if ((interfaceC6217c instanceof NoopGmaSdkController) && !(controller instanceof NoopGmaSdkController)) {
            m9028j(new l(controller, null));
            return;
        }
        C9721q.m38945e("NativeAdsHandler", "replaceNoopGmaSdkController must swap a no-op for a real controller but was " + interfaceC6217c.getClass().getSimpleName() + " -> " + controller.getClass().getSimpleName());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m9031o(EnumC6215a enumC6215a, String str, String str2, InterfaceC4681b<? super C13946n<String>> interfaceC4681b) {
        m mVar;
        if (interfaceC4681b instanceof m) {
            mVar = (m) interfaceC4681b;
            int i10 = mVar.f6734B;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f6734B = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(interfaceC4681b);
            }
        } else {
            mVar = new m(interfaceC4681b);
        }
        Object objM5681d = mVar.f6741z;
        Object objM24843e = C5447c.m24843e();
        int i11 = mVar.f6734B;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM5681d);
                INativeAdsCoreListener iNativeAdsCoreListener = this.nativeAdsCore;
                if (iNativeAdsCoreListener == null) {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    return C13946n.m52691b(C13947o.m52700a(new IllegalStateException("nativeAdsCore is null")));
                }
                InterfaceC1052x<C13946n<String>> interfaceC1052xM5961c = C1060z.m5961c(null, 1, null);
                InterfaceC1052x<C13946n<String>> interfaceC1052xPutIfAbsent = this.pendingServeAds.putIfAbsent(str, interfaceC1052xM5961c);
                if (interfaceC1052xPutIfAbsent != null) {
                    String str3 = "serveAd already in flight for adTracingId " + str + "; ignoring newer request";
                    C9721q.m38945e("NativeAdsHandler", str3);
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    return C13946n.m52691b(C13947o.m52700a(new IllegalStateException(str3)));
                }
                int i12 = c.f6675a[enumC6215a.ordinal()];
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new C13944l();
                    }
                    this.pendingServeAds.remove(str);
                    C9721q.m38945e("NativeAdsHandler", "serveAd not supported for rewarded ads");
                    C13946n.Companion companion3 = C13946n.INSTANCE;
                    return C13946n.m52691b(C13947o.m52700a(new IllegalStateException("serveAd not supported for rewarded ads")));
                }
                iNativeAdsCoreListener.onServeInterstitialAd(str, str2);
                C7321a.Companion companion4 = C7321a.INSTANCE;
                long jM30699p = C7322b.m30699p(C1336h.m7066a().mo7204T4(), EnumC13960b.SECONDS);
                n nVar = new n(interfaceC1052xM5961c, null);
                mVar.f6735t = C6015l.m26378a(enumC6215a);
                mVar.f6736u = str;
                mVar.f6737v = C6015l.m26378a(str2);
                mVar.f6738w = C6015l.m26378a(iNativeAdsCoreListener);
                mVar.f6739x = C6015l.m26378a(interfaceC1052xM5961c);
                mVar.f6740y = C6015l.m26378a(interfaceC1052xPutIfAbsent);
                mVar.f6734B = 1;
                objM5681d = C0981g3.m5681d(jM30699p, nVar, mVar);
                if (objM5681d == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) mVar.f6736u;
                C13947o.m52701b(objM5681d);
            }
            return ((C13946n) objM5681d).getValue();
        } catch (C0971e3 e10) {
            this.pendingServeAds.remove(str);
            C13946n.Companion companion5 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(e10));
        }
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void onServeInterstitialAdFailed(@NotNull String adTracingId) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        InterfaceC1052x<C13946n<String>> interfaceC1052xRemove = this.pendingServeAds.remove(adTracingId);
        if (interfaceC1052xRemove != null) {
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1052xRemove.mo5956s(C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(new RuntimeException("serveAd failed")))));
        }
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void onServeInterstitialAdResponse(@NotNull String adTracingId, @NotNull String adResponseJson) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        Intrinsics.checkNotNullParameter(adResponseJson, "adResponseJson");
        InterfaceC1052x<C13946n<String>> interfaceC1052xRemove = this.pendingServeAds.remove(adTracingId);
        if (interfaceC1052xRemove != null) {
            interfaceC1052xRemove.mo5956s(C13946n.m52690a(C13946n.m52691b(adResponseJson)));
        }
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void setAdString(int id2, @NotNull String adTracingId, @NotNull String adUnitId, @NotNull String adString, @NotNull String durationNeededEnum, long durationNeededForRewardMs, boolean isEuUser, @NotNull String creativeUrl, @NotNull String uiExperimentData, @NotNull String gmaAdType, boolean isClickable) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adString, "adString");
        Intrinsics.checkNotNullParameter(durationNeededEnum, "durationNeededEnum");
        Intrinsics.checkNotNullParameter(creativeUrl, "creativeUrl");
        Intrinsics.checkNotNullParameter(uiExperimentData, "uiExperimentData");
        Intrinsics.checkNotNullParameter(gmaAdType, "gmaAdType");
        m9028j(new o(adTracingId, this, id2, durationNeededForRewardMs, durationNeededEnum, isEuUser, creativeUrl, gmaAdType, isClickable, uiExperimentData, adString, adUnitId, null));
    }

    @Override // com.roblox.protocols.nativeadsplatforminterface.generated.IPlatformNativeAds
    public void showAd(int id2, @NotNull String adTracingId) {
        Intrinsics.checkNotNullParameter(adTracingId, "adTracingId");
        m9028j(new p(adTracingId, this, id2, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C1652i(InterfaceC6223i interfaceC6223i, InterfaceC6217c interfaceC6217c, InterfaceC1021p0 interfaceC1021p0, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6223i, (i10 & 2) != 0 ? new NoopGmaSdkController(null, 1, 0 == true ? 1 : 0) : interfaceC6217c, (i10 & 4) != 0 ? C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(AbstractC1003l0.m5815T(C0979g1.m5661a(), 1, null, 2, null)).plus(new q(InterfaceC1008m0.INSTANCE))) : interfaceC1021p0, (i10 & 8) != 0 ? a.f6674a : function1);
    }
}
