package p265l6;

import android.content.Context;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0980g2;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1049w0;
import p043c7.InterfaceC1493c;
import p097e7.C4093c;
import p097e7.InterfaceC4094d;
import p097e7.InterfaceC4095e;
import p124f7.C4952e0;
import p124f7.C4958h0;
import p124f7.InterfaceC4950d0;
import p124f7.InterfaceC4972u;
import p140fu.C5447c;
import p303n6.EnumC8613f;
import p326o6.InterfaceC9093a;
import p378q6.C10234a;
import p378q6.C10238e;
import p453t6.InterfaceC11185d;
import p584y6.C13151j;
import p584y6.C13154m;
import p584y6.C13155n;
import p584y6.C13160s;
import p584y6.ErrorResult;
import p584y6.ImageRequest;
import p584y6.InterfaceC13145d;
import p584y6.InterfaceC13152k;
import p584y6.InterfaceC13158q;
import p584y6.InterfaceC13159r;
import p584y6.SuccessResult;
import p614z6.InterfaceC13739i;
import p614z6.Size;
import p634zt.C13944l;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l6.w */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u001a\u00106\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u00108R\u001d\u0010>\u001a\u0004\u0018\u00010:8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b2\u0010;*\u0004\b<\u0010=R\u001d\u0010B\u001a\u0004\u0018\u00010?8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b+\u0010@*\u0004\bA\u0010=R\u000b\u0010\u000f\u001a\u00020C8\u0002X\u0082\u0004¨\u0006D"}, m29992d2 = {"Ll6/w;", "Ll6/s;", "Ll6/w$a;", "options", "<init>", "(Ll6/w$a;)V", "Ly6/g;", "request", "Ly6/d;", "d", "(Ly6/g;)Ly6/d;", "Ly6/k;", "a", "(Ly6/g;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "shutdown", "()V", "initialRequest", BuildConfig.FLAVOR, Payload.TYPE, "g", "(Ly6/g;ILeu/b;)Ljava/lang/Object;", "Ly6/t;", "result", "Lc7/c;", "target", "Ll6/j;", "eventListener", "l", "(Ly6/t;Lc7/c;Ll6/j;)V", "Ly6/e;", "k", "(Ly6/e;Lc7/c;Ll6/j;)V", "j", "(Ly6/g;Ll6/j;)V", "Ll6/w$a;", "h", "()Ll6/w$a;", "Lav/p0;", "b", "Lav/p0;", "scope", "Lf7/d0;", "c", "Lf7/d0;", "systemCallbacks", "Ly6/r;", "Ly6/r;", "requestService", "Ll6/h;", "e", "Ll6/h;", "getComponents", "()Ll6/h;", "components", "Ly6/g$b;", "()Ly6/g$b;", "defaults", "Lt6/d;", "()Lt6/d;", "getMemoryCache$delegate", "(Ll6/w;)Ljava/lang/Object;", "memoryCache", "Lo6/a;", "()Lo6/a;", "getDiskCache$delegate", "diskCache", "Lkotlinx/atomicfu/AtomicBoolean;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7472w implements InterfaceC7468s {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f28627g = AtomicIntegerFieldUpdater.newUpdater(C7472w.class, "f");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4950d0 systemCallbacks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13159r requestService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C7454h components;

    /* JADX INFO: renamed from: f */
    public volatile /* synthetic */ int f28633f;

    /* JADX INFO: renamed from: l6.w$a, reason: from toString */
    @Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b,\u0010/R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b#\u00101R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b-\u00103¨\u00064"}, m29992d2 = {"Ll6/w$a;", BuildConfig.FLAVOR, "Landroid/content/Context;", "Lcoil3/PlatformContext;", "application", "Ly6/g$b;", "defaults", "Lzt/h;", "Lkotlin/coroutines/CoroutineContext;", "mainCoroutineContextLazy", "Lt6/d;", "memoryCacheLazy", "Lo6/a;", "diskCacheLazy", "Ll6/j$c;", "eventListenerFactory", "Ll6/h;", "componentRegistry", "Lf7/u;", "logger", "<init>", "(Landroid/content/Context;Ly6/g$b;Lzt/h;Lzt/h;Lzt/h;Ll6/j$c;Ll6/h;Lf7/u;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Ly6/g$b;", "c", "()Ly6/g$b;", "Lzt/h;", "g", "()Lzt/h;", "d", "h", "e", "f", "Ll6/j$c;", "()Ll6/j$c;", "Ll6/h;", "()Ll6/h;", "Lf7/u;", "()Lf7/u;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Options {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Context application;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImageRequest.Defaults defaults;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC13940h<CoroutineContext> mainCoroutineContextLazy;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC13940h<InterfaceC11185d> memoryCacheLazy;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC13940h<InterfaceC9093a> diskCacheLazy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC7458j.c eventListenerFactory;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final C7454h componentRegistry;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final InterfaceC4972u logger;

        /* JADX WARN: Multi-variable type inference failed */
        public Options(@NotNull Context context, @NotNull ImageRequest.Defaults defaults, @NotNull InterfaceC13940h<? extends CoroutineContext> interfaceC13940h, @NotNull InterfaceC13940h<? extends InterfaceC11185d> interfaceC13940h2, @NotNull InterfaceC13940h<? extends InterfaceC9093a> interfaceC13940h3, @NotNull AbstractC7458j.c cVar, @NotNull C7454h c7454h, @Nullable InterfaceC4972u interfaceC4972u) {
            this.application = context;
            this.defaults = defaults;
            this.mainCoroutineContextLazy = interfaceC13940h;
            this.memoryCacheLazy = interfaceC13940h2;
            this.diskCacheLazy = interfaceC13940h3;
            this.eventListenerFactory = cVar;
            this.componentRegistry = c7454h;
            this.logger = interfaceC4972u;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Context getApplication() {
            return this.application;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final C7454h getComponentRegistry() {
            return this.componentRegistry;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ImageRequest.Defaults getDefaults() {
            return this.defaults;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final InterfaceC13940h<InterfaceC9093a> m31160d() {
            return this.diskCacheLazy;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final AbstractC7458j.c getEventListenerFactory() {
            return this.eventListenerFactory;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return Intrinsics.m30301c(this.application, options.application) && Intrinsics.m30301c(this.defaults, options.defaults) && Intrinsics.m30301c(this.mainCoroutineContextLazy, options.mainCoroutineContextLazy) && Intrinsics.m30301c(this.memoryCacheLazy, options.memoryCacheLazy) && Intrinsics.m30301c(this.diskCacheLazy, options.diskCacheLazy) && Intrinsics.m30301c(this.eventListenerFactory, options.eventListenerFactory) && Intrinsics.m30301c(this.componentRegistry, options.componentRegistry) && Intrinsics.m30301c(this.logger, options.logger);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final InterfaceC4972u getLogger() {
            return this.logger;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final InterfaceC13940h<CoroutineContext> m31163g() {
            return this.mainCoroutineContextLazy;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final InterfaceC13940h<InterfaceC11185d> m31164h() {
            return this.memoryCacheLazy;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.application.hashCode() * 31) + this.defaults.hashCode()) * 31) + this.mainCoroutineContextLazy.hashCode()) * 31) + this.memoryCacheLazy.hashCode()) * 31) + this.diskCacheLazy.hashCode()) * 31) + this.eventListenerFactory.hashCode()) * 31) + this.componentRegistry.hashCode()) * 31;
            InterfaceC4972u interfaceC4972u = this.logger;
            return iHashCode + (interfaceC4972u == null ? 0 : interfaceC4972u.hashCode());
        }

        @NotNull
        public String toString() {
            return "Options(application=" + this.application + ", defaults=" + this.defaults + ", mainCoroutineContextLazy=" + this.mainCoroutineContextLazy + ", memoryCacheLazy=" + this.memoryCacheLazy + ", diskCacheLazy=" + this.diskCacheLazy + ", eventListenerFactory=" + this.eventListenerFactory + ", componentRegistry=" + this.componentRegistry + ", logger=" + this.logger + ')';
        }
    }

    /* JADX INFO: renamed from: l6.w$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly6/k;", "<anonymous>", "(Lav/p0;)Ly6/k;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.RealImageLoader$enqueue$job$1", m26366f = "RealImageLoader.kt", m26367l = {67}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28642t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ ImageRequest f28644v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ImageRequest imageRequest, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28644v = imageRequest;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C7472w.this.new b(this.f28644v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28642t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            C7472w c7472w = C7472w.this;
            ImageRequest imageRequest = this.f28644v;
            this.f28642t = 1;
            Object objM31152g = c7472w.m31152g(imageRequest, 0, this);
            return objM31152g == objM24843e ? objM24843e : objM31152g;
        }
    }

    /* JADX INFO: renamed from: l6.w$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly6/k;", "<anonymous>", "(Lav/p0;)Ly6/k;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.RealImageLoader$execute$2", m26366f = "RealImageLoader.kt", m26367l = {87}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f28645t;

        /* JADX INFO: renamed from: u */
        public int f28646u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f28647v;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ ImageRequest f28649x;

        /* JADX INFO: renamed from: l6.w$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly6/k;", "<anonymous>", "(Lav/p0;)Ly6/k;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "coil3.RealImageLoader$execute$2$job$1", m26366f = "RealImageLoader.kt", m26367l = {83}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k>, Object> {

            /* JADX INFO: renamed from: t */
            public int f28650t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C7472w f28651u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ ImageRequest f28652v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C7472w c7472w, ImageRequest imageRequest, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f28651u = c7472w;
                this.f28652v = imageRequest;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f28651u, this.f28652v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f28650t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                C7472w c7472w = this.f28651u;
                ImageRequest imageRequest = this.f28652v;
                this.f28650t = 1;
                Object objM31152g = c7472w.m31152g(imageRequest, 1, this);
                return objM31152g == objM24843e ? objM24843e : objM31152g;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ImageRequest imageRequest, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28649x = imageRequest;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C7472w.this.new c(this.f28649x, interfaceC4681b);
            cVar.f28647v = obj;
            return cVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f28647v;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28646u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC1049w0 interfaceC1049w0M5802b = C0997k.m5802b(interfaceC1021p0, C7472w.this.getOptions().m31163g().getValue(), null, new a(C7472w.this, this.f28649x, null), 2, null);
            InterfaceC1049w0<InterfaceC13152k> interfaceC1049w0Mo50232b = C7441a0.m31031c(this.f28649x, interfaceC1049w0M5802b).mo50232b();
            this.f28647v = C6015l.m26378a(interfaceC1021p0);
            this.f28645t = C6015l.m26378a(interfaceC1049w0M5802b);
            this.f28646u = 1;
            Object objMo5954y = interfaceC1049w0Mo50232b.mo5954y(this);
            return objMo5954y == objM24843e ? objM24843e : objMo5954y;
        }
    }

    /* JADX INFO: renamed from: l6.w$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.RealImageLoader", m26366f = "RealImageLoader.kt", m26367l = {117, 129, 133}, m26368m = "execute")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f28653A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f28654B;

        /* JADX INFO: renamed from: D */
        public int f28656D;

        /* JADX INFO: renamed from: t */
        public Object f28657t;

        /* JADX INFO: renamed from: u */
        public Object f28658u;

        /* JADX INFO: renamed from: v */
        public Object f28659v;

        /* JADX INFO: renamed from: w */
        public Object f28660w;

        /* JADX INFO: renamed from: x */
        public Object f28661x;

        /* JADX INFO: renamed from: y */
        public Object f28662y;

        /* JADX INFO: renamed from: z */
        public Object f28663z;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f28654B = obj;
            this.f28656D |= Integer.MIN_VALUE;
            return C7472w.this.m31152g(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: l6.w$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly6/k;", "<anonymous>", "(Lav/p0;)Ly6/k;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.RealImageLoader$execute$result$1", m26366f = "RealImageLoader.kt", m26367l = {142}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k>, Object> {

        /* JADX INFO: renamed from: t */
        public int f28664t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ ImageRequest f28665u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7472w f28666v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Size f28667w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AbstractC7458j f28668x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ InterfaceC7463n f28669y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ImageRequest imageRequest, C7472w c7472w, Size size, AbstractC7458j abstractC7458j, InterfaceC7463n interfaceC7463n, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f28665u = imageRequest;
            this.f28666v = c7472w;
            this.f28667w = size;
            this.f28668x = abstractC7458j;
            this.f28669y = interfaceC7463n;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f28665u, this.f28666v, this.f28667w, this.f28668x, this.f28669y, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f28664t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            C10238e c10238e = new C10238e(this.f28665u, this.f28666v.getComponents().m31048g(), 0, this.f28665u, this.f28667w, this.f28668x, this.f28669y != null);
            this.f28664t = 1;
            Object objM41053g = c10238e.m41053g(this);
            return objM41053g == objM24843e ? objM24843e : objM41053g;
        }
    }

    public C7472w(@NotNull Options options) {
        this.options = options;
        this.scope = C7475z.m31167c(options.getLogger());
        InterfaceC4950d0 interfaceC4950d0M23734a = C4952e0.m23734a(this);
        this.systemCallbacks = interfaceC4950d0M23734a;
        InterfaceC13159r interfaceC13159rM50362a = C13160s.m50362a(this, interfaceC4950d0M23734a, options.getLogger());
        this.requestService = interfaceC13159rM50362a;
        options.m31164h();
        options.m31160d();
        this.components = C7475z.m31169e(C7445c0.m31034a(C7443b0.m31033a(C7441a0.m31029a(C7475z.m31170f(options.getComponentRegistry().m31052k(), options), options), options), options)).m31065i(new C10234a(this, interfaceC4950d0M23734a, interfaceC13159rM50362a, options.getLogger())).m31070p();
    }

    @Override // p265l6.InterfaceC7468s
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo31122a(@NotNull ImageRequest imageRequest, @NotNull InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) {
        return !C7441a0.m31032d(imageRequest) ? m31152g(imageRequest, 1, interfaceC4681b) : C1025q0.m5917g(new c(imageRequest, null), interfaceC4681b);
    }

    @Override // p265l6.InterfaceC7468s
    @NotNull
    /* JADX INFO: renamed from: b */
    public ImageRequest.Defaults mo31123b() {
        return this.options.getDefaults();
    }

    @Override // p265l6.InterfaceC7468s
    @Nullable
    /* JADX INFO: renamed from: c */
    public InterfaceC9093a mo31124c() {
        return this.options.m31160d().getValue();
    }

    @Override // p265l6.InterfaceC7468s
    @NotNull
    /* JADX INFO: renamed from: d */
    public InterfaceC13145d mo31125d(@NotNull ImageRequest request) {
        return C7441a0.m31031c(request, C0997k.m5802b(this.scope, this.options.m31163g().getValue(), null, new b(request, null), 2, null));
    }

    @Override // p265l6.InterfaceC7468s
    @Nullable
    /* JADX INFO: renamed from: e */
    public InterfaceC11185d mo31126e() {
        return this.options.m31164h().getValue();
    }

    /* JADX WARN: Code duplicated, block: B:70:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ae A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01b9 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01bd A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cb A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: g */
    public final Object m31152g(ImageRequest imageRequest, int i10, InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) {
        d dVar;
        InterfaceC13158q interfaceC13158qMo50210b;
        ImageRequest imageRequestMo50212d;
        AbstractC7458j abstractC7458jMo31109b;
        InterfaceC13158q interfaceC13158q;
        AbstractC7458j abstractC7458j;
        InterfaceC13158q interfaceC13158q2;
        int i11;
        ImageRequest imageRequest2;
        AbstractC7458j abstractC7458j2;
        ImageRequest imageRequest3;
        InterfaceC13158q interfaceC13158q3;
        InterfaceC7463n interfaceC7463n;
        InterfaceC13739i interfaceC13739i;
        InterfaceC11185d interfaceC11185dMo31126e;
        InterfaceC11185d.Value valueMo43997a;
        InterfaceC13152k interfaceC13152k;
        ImageRequest imageRequest4 = imageRequest;
        int i12 = i10;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i13 = dVar.f28656D;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                dVar.f28656D = i13 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        d dVar2 = dVar;
        Object objM5707g = dVar2.f28654B;
        Object objM24843e = C5447c.m24843e();
        int i14 = dVar2.f28656D;
        if (i14 != 0) {
            if (i14 == 1) {
                int i15 = dVar2.f28653A;
                abstractC7458j = (AbstractC7458j) dVar2.f28660w;
                imageRequestMo50212d = (ImageRequest) dVar2.f28659v;
                interfaceC13158q2 = (InterfaceC13158q) dVar2.f28658u;
                ImageRequest imageRequest5 = (ImageRequest) dVar2.f28657t;
                try {
                    C13947o.m52701b(objM5707g);
                    i12 = i15;
                    imageRequest4 = imageRequest5;
                    abstractC7458jMo31109b = abstractC7458j;
                    interfaceC13158qMo50210b = interfaceC13158q2;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC13158q = interfaceC13158q2;
                }
            } else if (i14 == 2) {
                int i16 = dVar2.f28653A;
                InterfaceC13739i interfaceC13739i2 = (InterfaceC13739i) dVar2.f28662y;
                InterfaceC7463n interfaceC7463n2 = (InterfaceC7463n) dVar2.f28661x;
                AbstractC7458j abstractC7458j3 = (AbstractC7458j) dVar2.f28660w;
                ImageRequest imageRequest6 = (ImageRequest) dVar2.f28659v;
                InterfaceC13158q interfaceC13158q4 = (InterfaceC13158q) dVar2.f28658u;
                ImageRequest imageRequest7 = (ImageRequest) dVar2.f28657t;
                try {
                    C13947o.m52701b(objM5707g);
                    interfaceC7463n = interfaceC7463n2;
                    abstractC7458j2 = abstractC7458j3;
                    interfaceC13158q3 = interfaceC13158q4;
                    imageRequest3 = imageRequest7;
                    i11 = i16;
                    interfaceC13739i = interfaceC13739i2;
                    imageRequest2 = imageRequest6;
                    try {
                        Size size = (Size) objM5707g;
                        abstractC7458j2.m31101m(imageRequest2, size);
                        CoroutineContext interceptorCoroutineContext = imageRequest2.getInterceptorCoroutineContext();
                        e eVar = new e(imageRequest2, this, size, abstractC7458j2, interfaceC7463n, null);
                        dVar2.f28657t = C6015l.m26378a(imageRequest3);
                        dVar2.f28658u = interfaceC13158q3;
                        dVar2.f28659v = imageRequest2;
                        dVar2.f28660w = abstractC7458j2;
                        dVar2.f28661x = C6015l.m26378a(interfaceC7463n);
                        dVar2.f28662y = C6015l.m26378a(interfaceC13739i);
                        dVar2.f28663z = C6015l.m26378a(size);
                        dVar2.f28653A = i11;
                        dVar2.f28656D = 3;
                        objM5707g = C0987i.m5707g(interceptorCoroutineContext, eVar, dVar2);
                        if (objM5707g != objM24843e) {
                            AbstractC7458j abstractC7458j4 = abstractC7458j2;
                            imageRequestMo50212d = imageRequest2;
                            abstractC7458j = abstractC7458j4;
                            interfaceC13158q = interfaceC13158q3;
                            interfaceC13152k = (InterfaceC13152k) objM5707g;
                            if (interfaceC13152k instanceof SuccessResult) {
                                m31156l((SuccessResult) interfaceC13152k, imageRequestMo50212d.getTarget(), abstractC7458j);
                            } else {
                                if (!(interfaceC13152k instanceof ErrorResult)) {
                                    throw new C13944l();
                                }
                                m31155k((ErrorResult) interfaceC13152k, imageRequestMo50212d.getTarget(), abstractC7458j);
                            }
                            interfaceC13158q.mo50347e();
                            return interfaceC13152k;
                        }
                        return objM24843e;
                    } catch (Throwable th3) {
                        th = th3;
                        AbstractC7458j abstractC7458j5 = abstractC7458j2;
                        imageRequestMo50212d = imageRequest2;
                        abstractC7458j = abstractC7458j5;
                        interfaceC13158q = interfaceC13158q3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    abstractC7458j = abstractC7458j3;
                    imageRequestMo50212d = imageRequest6;
                    interfaceC13158q = interfaceC13158q4;
                }
            } else {
                if (i14 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                abstractC7458j = (AbstractC7458j) dVar2.f28660w;
                imageRequestMo50212d = (ImageRequest) dVar2.f28659v;
                interfaceC13158q = (InterfaceC13158q) dVar2.f28658u;
                try {
                    C13947o.m52701b(objM5707g);
                    interfaceC13152k = (InterfaceC13152k) objM5707g;
                    if (interfaceC13152k instanceof SuccessResult) {
                        m31156l((SuccessResult) interfaceC13152k, imageRequestMo50212d.getTarget(), abstractC7458j);
                    } else {
                        if (!(interfaceC13152k instanceof ErrorResult)) {
                            throw new C13944l();
                        }
                        m31155k((ErrorResult) interfaceC13152k, imageRequestMo50212d.getTarget(), abstractC7458j);
                    }
                    interfaceC13158q.mo50347e();
                    return interfaceC13152k;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            try {
                if (th instanceof CancellationException) {
                    m31154j(imageRequestMo50212d, abstractC7458j);
                    throw th;
                }
                ErrorResult errorResultM23738c = C4958h0.m23738c(imageRequestMo50212d, th);
                m31155k(errorResultM23738c, imageRequestMo50212d.getTarget(), abstractC7458j);
                interfaceC13158q.mo50347e();
                return errorResultM23738c;
            } catch (Throwable th6) {
                interfaceC13158q.mo50347e();
                throw th6;
            }
        }
        C13947o.m52701b(objM5707g);
        interfaceC13158qMo50210b = this.requestService.mo50210b(imageRequest4, C0980g2.m5674j(dVar2.getContext()), i12 == 0);
        interfaceC13158qMo50210b.mo50361b();
        imageRequestMo50212d = this.requestService.mo50212d(imageRequest4);
        abstractC7458jMo31109b = this.options.getEventListenerFactory().mo31109b(imageRequestMo50212d);
        try {
            if (Intrinsics.m30301c(imageRequestMo50212d.getData(), C13154m.f48293a)) {
                throw new C13155n();
            }
            interfaceC13158qMo50210b.start();
            if (i12 == 0) {
                dVar2.f28657t = C6015l.m26378a(imageRequest4);
                dVar2.f28658u = interfaceC13158qMo50210b;
                dVar2.f28659v = imageRequestMo50212d;
                dVar2.f28660w = abstractC7458jMo31109b;
                dVar2.f28653A = i12;
                dVar2.f28656D = 1;
                if (interfaceC13158qMo50210b.mo50345c(dVar2) != objM24843e) {
                    interfaceC13158q2 = interfaceC13158qMo50210b;
                    interfaceC13158qMo50210b = interfaceC13158q2;
                }
            }
            return objM24843e;
        } catch (Throwable th7) {
            th = th7;
            interfaceC13158q = interfaceC13158qMo50210b;
            abstractC7458j = abstractC7458jMo31109b;
        }
        InterfaceC11185d.Key placeholderMemoryCacheKey = imageRequestMo50212d.getPlaceholderMemoryCacheKey();
        InterfaceC7463n image = null;
        if (placeholderMemoryCacheKey != null && (interfaceC11185dMo31126e = mo31126e()) != null && (valueMo43997a = interfaceC11185dMo31126e.mo43997a(placeholderMemoryCacheKey)) != null) {
            image = valueMo43997a.getImage();
        }
        InterfaceC1493c target = imageRequestMo50212d.getTarget();
        if (target != null) {
            target.mo5444b(image == null ? imageRequestMo50212d.m50237B() : image);
        }
        abstractC7458jMo31109b.mo31091c(imageRequestMo50212d);
        ImageRequest.d listener = imageRequestMo50212d.getListener();
        if (listener != null) {
            listener.mo31091c(imageRequestMo50212d);
        }
        InterfaceC13739i sizeResolver = imageRequestMo50212d.getSizeResolver();
        abstractC7458jMo31109b.m31102n(imageRequestMo50212d, sizeResolver);
        dVar2.f28657t = C6015l.m26378a(imageRequest4);
        dVar2.f28658u = interfaceC13158qMo50210b;
        dVar2.f28659v = imageRequestMo50212d;
        dVar2.f28660w = abstractC7458jMo31109b;
        dVar2.f28661x = image;
        dVar2.f28662y = C6015l.m26378a(sizeResolver);
        dVar2.f28653A = i12;
        dVar2.f28656D = 2;
        Object objMo52258a = sizeResolver.mo52258a(dVar2);
        if (objMo52258a != objM24843e) {
            AbstractC7458j abstractC7458j6 = abstractC7458jMo31109b;
            i11 = i12;
            imageRequest2 = imageRequestMo50212d;
            abstractC7458j2 = abstractC7458j6;
            imageRequest3 = imageRequest4;
            interfaceC13158q3 = interfaceC13158qMo50210b;
            objM5707g = objMo52258a;
            interfaceC7463n = image;
            interfaceC13739i = sizeResolver;
            Size size2 = (Size) objM5707g;
            abstractC7458j2.m31101m(imageRequest2, size2);
            CoroutineContext interceptorCoroutineContext2 = imageRequest2.getInterceptorCoroutineContext();
            e eVar2 = new e(imageRequest2, this, size2, abstractC7458j2, interfaceC7463n, null);
            dVar2.f28657t = C6015l.m26378a(imageRequest3);
            dVar2.f28658u = interfaceC13158q3;
            dVar2.f28659v = imageRequest2;
            dVar2.f28660w = abstractC7458j2;
            dVar2.f28661x = C6015l.m26378a(interfaceC7463n);
            dVar2.f28662y = C6015l.m26378a(interfaceC13739i);
            dVar2.f28663z = C6015l.m26378a(size2);
            dVar2.f28653A = i11;
            dVar2.f28656D = 3;
            objM5707g = C0987i.m5707g(interceptorCoroutineContext2, eVar2, dVar2);
            if (objM5707g != objM24843e) {
                AbstractC7458j abstractC7458j7 = abstractC7458j2;
                imageRequestMo50212d = imageRequest2;
                abstractC7458j = abstractC7458j7;
                interfaceC13158q = interfaceC13158q3;
                interfaceC13152k = (InterfaceC13152k) objM5707g;
                if (interfaceC13152k instanceof SuccessResult) {
                    m31156l((SuccessResult) interfaceC13152k, imageRequestMo50212d.getTarget(), abstractC7458j);
                } else {
                    if (!(interfaceC13152k instanceof ErrorResult)) {
                        throw new C13944l();
                    }
                    m31155k((ErrorResult) interfaceC13152k, imageRequestMo50212d.getTarget(), abstractC7458j);
                }
                interfaceC13158q.mo50347e();
                return interfaceC13152k;
            }
        }
        return objM24843e;
    }

    @Override // p265l6.InterfaceC7468s
    @NotNull
    public C7454h getComponents() {
        return this.components;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Options getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: j */
    public final void m31154j(ImageRequest request, AbstractC7458j eventListener) {
        InterfaceC4972u logger = this.options.getLogger();
        if (logger != null) {
            InterfaceC4972u.a aVar = InterfaceC4972u.a.Info;
            if (logger.m23786a().compareTo(aVar) <= 0) {
                logger.m23787b("RealImageLoader", aVar, "🏗 Cancelled - " + request.getData(), null);
            }
        }
        eventListener.mo31090b(request);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.mo31090b(request);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    /* JADX INFO: renamed from: k */
    public final void m31155k(ErrorResult result, InterfaceC1493c target, AbstractC7458j eventListener) {
        ImageRequest request = result.getRequest();
        InterfaceC4972u logger = this.options.getLogger();
        if (logger != null) {
            Throwable throwable = result.getThrowable();
            InterfaceC4972u.a aVarM23786a = logger.m23786a();
            InterfaceC4972u.a aVar = InterfaceC4972u.a.Error;
            if (aVarM23786a.compareTo(aVar) <= 0) {
                logger.m23787b("RealImageLoader", aVar, "🚨 Failed - " + request.getData(), throwable);
            }
        }
        if (target instanceof InterfaceC4095e) {
            InterfaceC4094d interfaceC4094dMo20459a = C13151j.m50340o(result.getRequest()).mo20459a((InterfaceC4095e) target, result);
            if (interfaceC4094dMo20459a instanceof C4093c) {
                target.mo5445c(result.getImage());
            } else {
                eventListener.m31106r(result.getRequest(), interfaceC4094dMo20459a);
                interfaceC4094dMo20459a.mo20458a();
                eventListener.m31105q(result.getRequest(), interfaceC4094dMo20459a);
            }
        } else if (target != null) {
            target.mo5445c(result.getImage());
        }
        eventListener.mo31092d(request, result);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.mo31092d(request, result);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    /* JADX INFO: renamed from: l */
    public final void m31156l(SuccessResult result, InterfaceC1493c target, AbstractC7458j eventListener) {
        ImageRequest request = result.getRequest();
        EnumC8613f dataSource = result.getDataSource();
        InterfaceC4972u logger = this.options.getLogger();
        if (logger != null) {
            InterfaceC4972u.a aVar = InterfaceC4972u.a.Info;
            if (logger.m23786a().compareTo(aVar) <= 0) {
                logger.m23787b("RealImageLoader", aVar, C4958h0.m23747l(dataSource) + " Successful (" + dataSource.name() + ") - " + request.getData(), null);
            }
        }
        if (target instanceof InterfaceC4095e) {
            InterfaceC4094d interfaceC4094dMo20459a = C13151j.m50340o(result.getRequest()).mo20459a((InterfaceC4095e) target, result);
            if (interfaceC4094dMo20459a instanceof C4093c) {
                target.mo5443a(result.getImage());
            } else {
                eventListener.m31106r(result.getRequest(), interfaceC4094dMo20459a);
                interfaceC4094dMo20459a.mo20458a();
                eventListener.m31105q(result.getRequest(), interfaceC4094dMo20459a);
            }
        } else if (target != null) {
            target.mo5443a(result.getImage());
        }
        eventListener.mo31089a(request, result);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.mo31089a(request, result);
        }
    }

    @Override // p265l6.InterfaceC7468s
    public void shutdown() {
        if (f28627g.getAndSet(this, 1) == 1) {
            return;
        }
        C1025q0.m5916f(this.scope, null, 1, null);
        this.systemCallbacks.shutdown();
        InterfaceC11185d interfaceC11185dMo31126e = mo31126e();
        if (interfaceC11185dMo31126e != null) {
            interfaceC11185dMo31126e.clear();
        }
    }
}
