package ch;

import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.ads.NoopGmaSdkController;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import hm.InterfaceC6217c;
import hm.InterfaceC6223i;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p340ok.C9721q;
import p634zt.C13933d;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7245a;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ch.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0018B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R&\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lch/a;", BuildConfig.FLAVOR, "Lav/l0;", "dispatcher", BuildConfig.FLAVOR, "controllerClassName", "Lkotlin/Function2;", "Lhm/i;", "Lhm/c;", "Lch/i;", "nativeAdsHandlerFactory", "<init>", "(Lav/l0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Lj/b;", "activity", BuildConfig.FLAVOR, "d", "(Lj/b;)V", "e", "()V", "c", "(Lj/b;)Lhm/c;", "a", "Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function2;", "Lav/p0;", "Lav/p0;", "scope", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1644a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String controllerClassName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC6223i, InterfaceC6217c, C1652i> nativeAdsHandlerFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: ch.a$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7245a implements Function2<InterfaceC6223i, InterfaceC6217c, C1652i> {

        /* JADX INFO: renamed from: h */
        public static final a f6633h = new a();

        public a() {
            super(2, C1652i.class, "<init>", "<init>(Lcom/roblox/universalapp/ads/ModuleInstaller;Lcom/roblox/universalapp/ads/GmaSdkController;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1652i invoke(InterfaceC6223i p8, InterfaceC6217c p10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            return new C1652i(p8, p10, null, null, 12, null);
        }
    }

    /* JADX INFO: renamed from: ch.a$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.AdsHelper$onCreate$1", m26366f = "AdsHelper.kt", m26367l = {39, 49}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f6634t;

        /* JADX INFO: renamed from: u */
        public Object f6635u;

        /* JADX INFO: renamed from: v */
        public int f6636v;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ ActivityC6690b f6638x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActivityC6690b activityC6690b, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f6638x = activityC6690b;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C1644a.this.new c(this.f6638x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0095 A[Catch: all -> 0x0034, PHI: r1 r8
          0x0095: PHI (r1v7 ??) = (r1v15 ??), (r1v16 ??), (r1v17 ??) binds: [B:20:0x0059, B:22:0x005d, B:31:0x0094] A[DONT_GENERATE, DONT_INLINE]
          0x0095: PHI (r8v5 hm.c) = (r8v4 hm.c), (r8v4 hm.c), (r8v12 hm.c) binds: [B:20:0x0059, B:22:0x005d, B:31:0x0094] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:14:0x0030, B:27:0x0076, B:29:0x0082, B:32:0x0095, B:30:0x008b, B:19:0x0051, B:21:0x005b, B:23:0x005f), top: B:40:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [ch.i] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v7, types: [ch.i] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r10;
            InterfaceC6217c interfaceC6217cM8996c;
            InterfaceC6217c interfaceC6217c;
            C1652i c1652i;
            Object objM24843e = C5447c.m24843e();
            ?? r11 = this.f6636v;
            try {
                if (r11 == 0) {
                    C13947o.m52701b(obj);
                    interfaceC6217cM8996c = C1644a.this.m8996c(this.f6638x);
                    Function2 function2 = C1644a.this.nativeAdsHandlerFactory;
                    C1649f c1649f = C1649f.f6650a;
                    C1652i c1652i2 = (C1652i) function2.invoke(c1649f, interfaceC6217cM8996c);
                    r11 = c1652i2;
                    if (C1336h.m7066a().mo7316j0()) {
                        r11 = c1652i2;
                        if (interfaceC6217cM8996c instanceof NoopGmaSdkController) {
                            C9721q.m38948h("rbx.AdsHelper", "gmasdk not installed; awaiting in-session install to activate ads");
                            this.f6634t = C6015l.m26378a(interfaceC6217cM8996c);
                            this.f6635u = c1652i2;
                            this.f6636v = 1;
                            if (c1649f.m9012d(this) != objM24843e) {
                                interfaceC6217c = interfaceC6217cM8996c;
                                c1652i = c1652i2;
                            }
                        } else {
                            this.f6634t = C6015l.m26378a(interfaceC6217cM8996c);
                            this.f6635u = r11;
                            this.f6636v = 2;
                            if (C1061z0.m5963a(this) != objM24843e) {
                                r10 = r11;
                                throw new C13933d();
                            }
                        }
                    } else {
                        this.f6634t = C6015l.m26378a(interfaceC6217cM8996c);
                        this.f6635u = r11;
                        this.f6636v = 2;
                        if (C1061z0.m5963a(this) != objM24843e) {
                            r10 = r11;
                            throw new C13933d();
                        }
                    }
                    return objM24843e;
                }
                if (r11 != 1) {
                    if (r11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r10 = (C1652i) this.f6635u;
                    try {
                        C13947o.m52701b(obj);
                        r10 = r10;
                        throw new C13933d();
                    } catch (Throwable th2) {
                        th = th2;
                        r10.m9027i();
                        throw th;
                    }
                }
                C1652i c1652i3 = (C1652i) this.f6635u;
                interfaceC6217c = (InterfaceC6217c) this.f6634t;
                C13947o.m52701b(obj);
                c1652i = c1652i3;
                InterfaceC6217c interfaceC6217cM8996c2 = C1644a.this.m8996c(this.f6638x);
                if (interfaceC6217cM8996c2 instanceof NoopGmaSdkController) {
                    C6005b.m26363c(C9721q.m38951k("rbx.AdsHelper", "gmasdk installed but controller still unavailable; keeping no-op protocol"));
                } else {
                    C9721q.m38948h("rbx.AdsHelper", "Activated real LegacyGmaSdkController in-session; swapping into ads protocol");
                    c1652i.m9030n(interfaceC6217cM8996c2);
                }
                interfaceC6217cM8996c = interfaceC6217c;
                r11 = c1652i;
                this.f6634t = C6015l.m26378a(interfaceC6217cM8996c);
                this.f6635u = r11;
                this.f6636v = 2;
                if (C1061z0.m5963a(this) != objM24843e) {
                    r10 = r11;
                    throw new C13933d();
                }
                return objM24843e;
            } catch (Throwable th3) {
                th = th3;
                r10 = r11;
            }
        }
    }

    public C1644a() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC6217c m8996c(ActivityC6690b activity) {
        Object objM52691b;
        String str;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Object objNewInstance = Class.forName(this.controllerClassName).getConstructor(ActivityC6690b.class).newInstance(activity);
            Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type com.roblox.universalapp.ads.GmaSdkController");
            objM52691b = C13946n.m52691b((InterfaceC6217c) objNewInstance);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            if (thM52694e instanceof ClassNotFoundException) {
                str = "GmaSdkController not found. Ensure the GMA SDK module is included.";
            } else if (thM52694e instanceof NoSuchMethodException) {
                str = "Constructor GmaSdkController(AppCompatActivity) not found. Check class definition.";
            } else if ((thM52694e instanceof IllegalAccessException) || (thM52694e instanceof InstantiationException) || (thM52694e instanceof InvocationTargetException)) {
                str = "Failed to instantiate GmaSdkController: " + thM52694e.getClass().getSimpleName();
            } else {
                str = "An unexpected error occurred while trying to create GmaSdkController";
            }
            C9721q.m38946f("rbx.AdsHelper", str, thM52694e);
        }
        Throwable thM52694e2 = C13946n.m52694e(objM52691b);
        if (thM52694e2 != null) {
            objM52691b = new NoopGmaSdkController(thM52694e2 instanceof ClassNotFoundException ? "MODULE_NOT_INSTALLED" : "CONTROLLER_UNAVAILABLE");
        }
        return (InterfaceC6217c) objM52691b;
    }

    /* JADX INFO: renamed from: d */
    public final void m8997d(@NotNull ActivityC6690b activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0997k.m5804d(this.scope, null, null, new c(activity, null), 3, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m8998e() {
        C1025q0.m5916f(this.scope, null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1644a(@NotNull AbstractC1003l0 dispatcher, @NotNull String controllerClassName, @NotNull Function2<? super InterfaceC6223i, ? super InterfaceC6217c, C1652i> nativeAdsHandlerFactory) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(controllerClassName, "controllerClassName");
        Intrinsics.checkNotNullParameter(nativeAdsHandlerFactory, "nativeAdsHandlerFactory");
        this.controllerClassName = controllerClassName;
        this.nativeAdsHandlerFactory = nativeAdsHandlerFactory;
        this.scope = C1025q0.m5911a(dispatcher);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1644a(AbstractC1003l0 abstractC1003l0, String str, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        abstractC1003l0 = (i10 & 1) != 0 ? C0979g1.m5662b() : abstractC1003l0;
        if ((i10 & 2) != 0) {
            str = C1336h.m7066a().mo7227X() ? "com.roblox.client.gmasdk.GmaSdkControllerImpl" : "com.roblox.client.gmasdk.LegacyGmaSdkController";
        }
        this(abstractC1003l0, str, (i10 & 4) != 0 ? a.f6633h : function2);
    }
}
