package p378q6;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p124f7.C4958h0;
import p124f7.C4960i0;
import p124f7.InterfaceC4950d0;
import p124f7.InterfaceC4972u;
import p140fu.C5447c;
import p265l6.AbstractC7458j;
import p265l6.C7454h;
import p265l6.InterfaceC7463n;
import p265l6.InterfaceC7468s;
import p303n6.EnumC8613f;
import p303n6.InterfaceC8626s;
import p359p6.ImageFetchResult;
import p359p6.InterfaceC9959i;
import p359p6.SourceFetchResult;
import p453t6.C11186e;
import p453t6.InterfaceC11185d;
import p584y6.ImageRequest;
import p584y6.InterfaceC13152k;
import p584y6.InterfaceC13159r;
import p584y6.Options;
import p584y6.SuccessResult;
import p614z6.EnumC13736f;
import p614z6.Size;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q6.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 02\u00020\u0001:\u0002&\u000fB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ8\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u001f\u0010 J@\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, m29992d2 = {"Lq6/a;", "Lq6/d;", "Ll6/s;", "imageLoader", "Lf7/d0;", "systemCallbacks", "Ly6/r;", "requestService", "Lf7/u;", "logger", "<init>", "(Ll6/s;Lf7/d0;Ly6/r;Lf7/u;)V", "Lq6/d$a;", "chain", "Ly6/k;", "a", "(Lq6/d$a;Leu/b;)Ljava/lang/Object;", "Ly6/g;", "request", BuildConfig.FLAVOR, "mappedData", "Ly6/p;", "options", "Ll6/j;", "eventListener", "Lq6/a$b;", "h", "(Ly6/g;Ljava/lang/Object;Ly6/p;Ll6/j;Leu/b;)Ljava/lang/Object;", "Ll6/h;", "components", "Lp6/i;", "i", "(Ll6/h;Ly6/g;Ljava/lang/Object;Ly6/p;Ll6/j;Leu/b;)Ljava/lang/Object;", "Lp6/o;", "fetchResult", "g", "(Lp6/o;Ll6/h;Ly6/g;Ljava/lang/Object;Ly6/p;Ll6/j;Leu/b;)Ljava/lang/Object;", "Ll6/s;", "b", "Lf7/d0;", "c", "Ly6/r;", "d", "Lf7/u;", "Lt6/e;", "e", "Lt6/e;", "memoryCacheService", "f", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10234a implements InterfaceC10237d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4950d0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13159r requestService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC4972u logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C11186e memoryCacheService;

    /* JADX INFO: renamed from: q6.a$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ:\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u000f¨\u0006\""}, m29992d2 = {"Lq6/a$b;", BuildConfig.FLAVOR, "Ll6/n;", "image", BuildConfig.FLAVOR, "isSampled", "Ln6/f;", "dataSource", BuildConfig.FLAVOR, "diskCacheKey", "<init>", "(Ll6/n;ZLn6/f;Ljava/lang/String;)V", "a", "(Ll6/n;ZLn6/f;Ljava/lang/String;)Lq6/a$b;", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ll6/n;", "e", "()Ll6/n;", "b", "Z", "f", "()Z", "c", "Ln6/f;", "()Ln6/f;", "d", "Ljava/lang/String;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class ExecuteResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC7463n image;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isSampled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC8613f dataSource;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String diskCacheKey;

        public ExecuteResult(@NotNull InterfaceC7463n interfaceC7463n, boolean z10, @NotNull EnumC8613f enumC8613f, @Nullable String str) {
            this.image = interfaceC7463n;
            this.isSampled = z10;
            this.dataSource = enumC8613f;
            this.diskCacheKey = str;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ ExecuteResult m41038b(ExecuteResult executeResult, InterfaceC7463n interfaceC7463n, boolean z10, EnumC8613f enumC8613f, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                interfaceC7463n = executeResult.image;
            }
            if ((i10 & 2) != 0) {
                z10 = executeResult.isSampled;
            }
            if ((i10 & 4) != 0) {
                enumC8613f = executeResult.dataSource;
            }
            if ((i10 & 8) != 0) {
                str = executeResult.diskCacheKey;
            }
            return executeResult.m41039a(interfaceC7463n, z10, enumC8613f, str);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final ExecuteResult m41039a(@NotNull InterfaceC7463n image, boolean isSampled, @NotNull EnumC8613f dataSource, @Nullable String diskCacheKey) {
            return new ExecuteResult(image, isSampled, dataSource, diskCacheKey);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final EnumC8613f getDataSource() {
            return this.dataSource;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final InterfaceC7463n getImage() {
            return this.image;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecuteResult)) {
                return false;
            }
            ExecuteResult executeResult = (ExecuteResult) other;
            return Intrinsics.m30301c(this.image, executeResult.image) && this.isSampled == executeResult.isSampled && this.dataSource == executeResult.dataSource && Intrinsics.m30301c(this.diskCacheKey, executeResult.diskCacheKey);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSampled() {
            return this.isSampled;
        }

        public int hashCode() {
            int iHashCode = ((((this.image.hashCode() * 31) + Boolean.hashCode(this.isSampled)) * 31) + this.dataSource.hashCode()) * 31;
            String str = this.diskCacheKey;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ExecuteResult(image=" + this.image + ", isSampled=" + this.isSampled + ", dataSource=" + this.dataSource + ", diskCacheKey=" + this.diskCacheKey + ')';
        }
    }

    /* JADX INFO: renamed from: q6.a$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.intercept.EngineInterceptor", m26366f = "EngineInterceptor.kt", m26367l = {MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE}, m26368m = "decode")
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f38664A;

        /* JADX INFO: renamed from: B */
        public int f38665B;

        /* JADX INFO: renamed from: C */
        public /* synthetic */ Object f38666C;

        /* JADX INFO: renamed from: E */
        public int f38668E;

        /* JADX INFO: renamed from: t */
        public Object f38669t;

        /* JADX INFO: renamed from: u */
        public Object f38670u;

        /* JADX INFO: renamed from: v */
        public Object f38671v;

        /* JADX INFO: renamed from: w */
        public Object f38672w;

        /* JADX INFO: renamed from: x */
        public Object f38673x;

        /* JADX INFO: renamed from: y */
        public Object f38674y;

        /* JADX INFO: renamed from: z */
        public Object f38675z;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38666C = obj;
            this.f38668E |= Integer.MIN_VALUE;
            return C10234a.this.m41035g(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: q6.a$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.intercept.EngineInterceptor", m26366f = "EngineInterceptor.kt", m26367l = {126, 130, 148}, m26368m = "execute")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f38676A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f38677B;

        /* JADX INFO: renamed from: D */
        public int f38679D;

        /* JADX INFO: renamed from: t */
        public Object f38680t;

        /* JADX INFO: renamed from: u */
        public Object f38681u;

        /* JADX INFO: renamed from: v */
        public Object f38682v;

        /* JADX INFO: renamed from: w */
        public Object f38683w;

        /* JADX INFO: renamed from: x */
        public Object f38684x;

        /* JADX INFO: renamed from: y */
        public Object f38685y;

        /* JADX INFO: renamed from: z */
        public Object f38686z;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38677B = obj;
            this.f38679D |= Integer.MIN_VALUE;
            return C10234a.this.m41036h(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: q6.a$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Lq6/a$b;", "<anonymous>", "(Lav/p0;)Lq6/a$b;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.intercept.EngineInterceptor$execute$executeResult$1", m26366f = "EngineInterceptor.kt", m26367l = {131}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super ExecuteResult>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ AbstractC7458j f38687A;

        /* JADX INFO: renamed from: t */
        public int f38688t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7250c0<InterfaceC9959i> f38690v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C7250c0<C7454h> f38691w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ ImageRequest f38692x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Object f38693y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ C7250c0<Options> f38694z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C7250c0<InterfaceC9959i> c7250c0, C7250c0<C7454h> c7250c1, ImageRequest imageRequest, Object obj, C7250c0<Options> c7250c2, AbstractC7458j abstractC7458j, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f38690v = c7250c0;
            this.f38691w = c7250c1;
            this.f38692x = imageRequest;
            this.f38693y = obj;
            this.f38694z = c7250c2;
            this.f38687A = abstractC7458j;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10234a.this.new e(this.f38690v, this.f38691w, this.f38692x, this.f38693y, this.f38694z, this.f38687A, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super ExecuteResult> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f38688t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            C10234a c10234a = C10234a.this;
            SourceFetchResult sourceFetchResult = (SourceFetchResult) this.f38690v.f28156a;
            C7454h c7454h = this.f38691w.f28156a;
            ImageRequest imageRequest = this.f38692x;
            Object obj2 = this.f38693y;
            Options options = this.f38694z.f28156a;
            AbstractC7458j abstractC7458j = this.f38687A;
            this.f38688t = 1;
            Object objM41035g = c10234a.m41035g(sourceFetchResult, c7454h, imageRequest, obj2, options, abstractC7458j, this);
            return objM41035g == objM24843e ? objM24843e : objM41035g;
        }
    }

    /* JADX INFO: renamed from: q6.a$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.intercept.EngineInterceptor", m26366f = "EngineInterceptor.kt", m26367l = {169}, m26368m = "fetch")
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f38695A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f38696B;

        /* JADX INFO: renamed from: D */
        public int f38698D;

        /* JADX INFO: renamed from: t */
        public Object f38699t;

        /* JADX INFO: renamed from: u */
        public Object f38700u;

        /* JADX INFO: renamed from: v */
        public Object f38701v;

        /* JADX INFO: renamed from: w */
        public Object f38702w;

        /* JADX INFO: renamed from: x */
        public Object f38703x;

        /* JADX INFO: renamed from: y */
        public Object f38704y;

        /* JADX INFO: renamed from: z */
        public Object f38705z;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38696B = obj;
            this.f38698D |= Integer.MIN_VALUE;
            return C10234a.this.m41037i(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: q6.a$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.intercept.EngineInterceptor", m26366f = "EngineInterceptor.kt", m26367l = {75}, m26368m = "intercept")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f38706A;

        /* JADX INFO: renamed from: B */
        public Object f38707B;

        /* JADX INFO: renamed from: C */
        public Object f38708C;

        /* JADX INFO: renamed from: D */
        public /* synthetic */ Object f38709D;

        /* JADX INFO: renamed from: F */
        public int f38711F;

        /* JADX INFO: renamed from: t */
        public Object f38712t;

        /* JADX INFO: renamed from: u */
        public Object f38713u;

        /* JADX INFO: renamed from: v */
        public Object f38714v;

        /* JADX INFO: renamed from: w */
        public Object f38715w;

        /* JADX INFO: renamed from: x */
        public Object f38716x;

        /* JADX INFO: renamed from: y */
        public Object f38717y;

        /* JADX INFO: renamed from: z */
        public Object f38718z;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38709D = obj;
            this.f38711F |= Integer.MIN_VALUE;
            return C10234a.this.mo41034a(null, this);
        }
    }

    /* JADX INFO: renamed from: q6.a$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly6/t;", "<anonymous>", "(Lav/p0;)Ly6/t;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.intercept.EngineInterceptor$intercept$2", m26366f = "EngineInterceptor.kt", m26367l = {77}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super SuccessResult>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ InterfaceC10237d.a f38719A;

        /* JADX INFO: renamed from: t */
        public int f38720t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ ImageRequest f38722v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Object f38723w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Options f38724x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ AbstractC7458j f38725y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ InterfaceC11185d.Key f38726z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ImageRequest imageRequest, Object obj, Options options, AbstractC7458j abstractC7458j, InterfaceC11185d.Key key, InterfaceC10237d.a aVar, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f38722v = imageRequest;
            this.f38723w = obj;
            this.f38724x = options;
            this.f38725y = abstractC7458j;
            this.f38726z = key;
            this.f38719A = aVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10234a.this.new h(this.f38722v, this.f38723w, this.f38724x, this.f38725y, this.f38726z, this.f38719A, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super SuccessResult> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM41036h;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f38720t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C10234a c10234a = C10234a.this;
                ImageRequest imageRequest = this.f38722v;
                Object obj2 = this.f38723w;
                Options options = this.f38724x;
                AbstractC7458j abstractC7458j = this.f38725y;
                this.f38720t = 1;
                objM41036h = c10234a.m41036h(imageRequest, obj2, options, abstractC7458j, this);
                if (objM41036h == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                objM41036h = obj;
            }
            ExecuteResult executeResult = (ExecuteResult) objM41036h;
            C10234a.this.systemCallbacks.mo23706a();
            boolean zM44019h = C10234a.this.memoryCacheService.m44019h(this.f38726z, this.f38722v, executeResult);
            InterfaceC7463n image = executeResult.getImage();
            ImageRequest imageRequest2 = this.f38722v;
            EnumC8613f dataSource = executeResult.getDataSource();
            InterfaceC11185d.Key key = this.f38726z;
            if (!zM44019h) {
                key = null;
            }
            return new SuccessResult(image, imageRequest2, dataSource, key, executeResult.getDiskCacheKey(), executeResult.getIsSampled(), C4958h0.m23751p(this.f38719A));
        }
    }

    public C10234a(@NotNull InterfaceC7468s interfaceC7468s, @NotNull InterfaceC4950d0 interfaceC4950d0, @NotNull InterfaceC13159r interfaceC13159r, @Nullable InterfaceC4972u interfaceC4972u) {
        this.imageLoader = interfaceC7468s;
        this.systemCallbacks = interfaceC4950d0;
        this.requestService = interfaceC13159r;
        this.logger = interfaceC4972u;
        this.memoryCacheService = new C11186e(interfaceC7468s, interfaceC13159r, interfaceC4972u);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // p378q6.InterfaceC10237d
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo41034a(@NotNull InterfaceC10237d.a aVar, @NotNull InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) throws Throwable {
        g gVar;
        InterfaceC10237d.a aVar2 = aVar;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f38711F;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f38711F = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        g gVar2 = gVar;
        Object obj = gVar2.f38709D;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar2.f38711F;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            try {
                ImageRequest imageRequestMo41046a = aVar2.getRequest();
                Object data = imageRequestMo41046a.getData();
                Size sizeMo41047i = aVar2.getSize();
                AbstractC7458j abstractC7458jM23748m = C4958h0.m23748m(aVar2);
                Options optionsMo50211c = this.requestService.mo50211c(imageRequestMo41046a, sizeMo41047i);
                EnumC13736f scale = optionsMo50211c.getScale();
                abstractC7458jM23748m.m31100l(imageRequestMo41046a, data);
                Object objM31051j = this.imageLoader.getComponents().m31051j(data, optionsMo50211c);
                abstractC7458jM23748m.m31099k(imageRequestMo41046a, objM31051j);
                InterfaceC11185d.Key keyM44017f = this.memoryCacheService.m44017f(imageRequestMo41046a, objM31051j, optionsMo50211c, abstractC7458jM23748m);
                InterfaceC11185d.Value valueM44012a = keyM44017f != null ? this.memoryCacheService.m44012a(imageRequestMo41046a, keyM44017f, sizeMo41047i, scale) : null;
                if (valueM44012a != null) {
                    return this.memoryCacheService.m44018g(aVar2, imageRequestMo41046a, keyM44017f, valueM44012a);
                }
                CoroutineContext fetcherCoroutineContext = imageRequestMo41046a.getFetcherCoroutineContext();
                h hVar = new h(imageRequestMo41046a, objM31051j, optionsMo50211c, abstractC7458jM23748m, keyM44017f, aVar2, null);
                gVar2.f38712t = aVar2;
                gVar2.f38713u = C6015l.m26378a(imageRequestMo41046a);
                gVar2.f38714v = C6015l.m26378a(data);
                gVar2.f38715w = C6015l.m26378a(sizeMo41047i);
                gVar2.f38716x = C6015l.m26378a(abstractC7458jM23748m);
                gVar2.f38717y = C6015l.m26378a(optionsMo50211c);
                gVar2.f38718z = C6015l.m26378a(scale);
                gVar2.f38706A = C6015l.m26378a(objM31051j);
                gVar2.f38707B = C6015l.m26378a(keyM44017f);
                gVar2.f38708C = C6015l.m26378a(valueM44012a);
                gVar2.f38711F = 1;
                Object objM5707g = C0987i.m5707g(fetcherCoroutineContext, hVar, gVar2);
                return objM5707g == objM24843e ? objM24843e : objM5707g;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC10237d.a aVar3 = (InterfaceC10237d.a) gVar2.f38712t;
            try {
                C13947o.m52701b(obj);
                return obj;
            } catch (Throwable th3) {
                th = th3;
                aVar2 = aVar3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return C4958h0.m23738c(aVar2.getRequest(), th);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:21:0x009c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m41035g(p359p6.SourceFetchResult r7, p265l6.C7454h r8, p584y6.ImageRequest r9, java.lang.Object r10, p584y6.Options r11, p265l6.AbstractC7458j r12, eu.InterfaceC4681b<? super p378q6.C10234a.ExecuteResult> r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p378q6.C10234a.m41035g(p6.o, l6.h, y6.g, java.lang.Object, y6.p, l6.j, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x023f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0244  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0226, code lost:
    
        if (r0 == r9) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, l6.h] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, l6.h] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, y6.p] */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m41036h(ImageRequest imageRequest, Object obj, Options options, AbstractC7458j abstractC7458j, InterfaceC4681b<? super ExecuteResult> interfaceC4681b) throws Throwable {
        d dVar;
        C7250c0 c7250c0;
        ImageRequest imageRequest2;
        Object obj2;
        AbstractC7458j abstractC7458j2;
        C7250c0 c7250c1;
        T t8;
        C7250c0 c7250c2;
        C7250c0 c7250c3;
        C7250c0 c7250c4;
        Object obj3;
        C10234a c10234a;
        ImageRequest imageRequest3;
        C7250c0 c7250c5;
        Object obj4;
        C7250c0 c7250c6;
        AbstractC7458j abstractC7458j3;
        Object obj5;
        ImageRequest imageRequest4;
        C7250c0 c7250c7;
        ExecuteResult executeResult;
        SourceFetchResult sourceFetchResult;
        InterfaceC8626s source;
        Object obj6;
        InterfaceC8626s source2;
        Object obj7;
        Object obj8;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f38679D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f38679D = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        d dVar2 = dVar;
        Object obj9 = dVar2.f38677B;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar2.f38679D;
        if (i11 == 0) {
            C13947o.m52701b(obj9);
            C7250c0 c7250c8 = new C7250c0();
            T t10 = options;
            c7250c8.f28156a = t10;
            C7250c0 c7250c9 = new C7250c0();
            c7250c9.f28156a = this.imageLoader.getComponents();
            C7250c0 c7250c10 = new C7250c0();
            try {
                c7250c8.f28156a = this.requestService.mo50209a((Options) c7250c8.f28156a);
                if (imageRequest.m50250m() != null || imageRequest.getDecoderFactory() != null) {
                    c7250c9.f28156a = C4958h0.m23740e(C4958h0.m23739d(((C7454h) c7250c9.f28156a).m31052k(), imageRequest.m50250m()), imageRequest.getDecoderFactory()).m31070p();
                }
                C7454h c7454h = (C7454h) c7250c9.f28156a;
                Options options2 = (Options) c7250c8.f28156a;
                dVar2.f38680t = imageRequest;
                dVar2.f38681u = obj;
                dVar2.f38682v = C6015l.m26378a(t10);
                dVar2.f38683w = abstractC7458j;
                dVar2.f38684x = c7250c8;
                dVar2.f38685y = c7250c9;
                dVar2.f38686z = c7250c10;
                dVar2.f38676A = c7250c10;
                dVar2.f38679D = 1;
                Object objM41037i = m41037i(c7454h, imageRequest, obj, options2, abstractC7458j, dVar2);
                if (objM41037i != objM24843e) {
                    imageRequest2 = imageRequest;
                    obj2 = obj;
                    abstractC7458j2 = abstractC7458j;
                    c7250c1 = c7250c8;
                    t8 = objM41037i;
                    c7250c2 = c7250c9;
                    c7250c3 = c7250c10;
                    c7250c4 = c7250c3;
                    obj3 = t10;
                }
                return objM24843e;
            } catch (Throwable th2) {
                th = th2;
                c7250c0 = c7250c10;
                T t11 = c7250c0.f28156a;
                if (t11 instanceof SourceFetchResult) {
                }
                if (sourceFetchResult != null && (source = sourceFetchResult.getSource()) != null) {
                    C4958h0.m23744i(source);
                }
                throw th;
            }
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c7250c0 = (C7250c0) dVar2.f38686z;
                c7250c5 = (C7250c0) dVar2.f38685y;
                c7250c6 = (C7250c0) dVar2.f38684x;
                abstractC7458j3 = (AbstractC7458j) dVar2.f38683w;
                Object obj10 = (Options) dVar2.f38682v;
                Object obj11 = dVar2.f38681u;
                imageRequest3 = (ImageRequest) dVar2.f38680t;
                try {
                    C13947o.m52701b(obj9);
                    c10234a = this;
                    obj4 = obj11;
                    dVar2 = dVar2;
                    obj7 = obj9;
                    obj5 = obj10;
                    abstractC7458j2 = abstractC7458j3;
                    obj6 = obj5;
                    obj2 = obj4;
                    c7250c7 = c7250c5;
                    c7250c1 = c7250c6;
                    imageRequest4 = imageRequest3;
                    executeResult = (ExecuteResult) obj7;
                    T t12 = c7250c0.f28156a;
                    sourceFetchResult = t12 instanceof SourceFetchResult ? (SourceFetchResult) t12 : null;
                    if (sourceFetchResult != null && (source2 = sourceFetchResult.getSource()) != null) {
                        C4958h0.m23744i(source2);
                    }
                    Options options3 = (Options) c7250c1.f28156a;
                    C7250c0 c7250c11 = c7250c1;
                    AbstractC7458j abstractC7458j4 = abstractC7458j2;
                    InterfaceC4972u interfaceC4972u = c10234a.logger;
                    dVar2.f38680t = C6015l.m26378a(imageRequest4);
                    dVar2.f38681u = C6015l.m26378a(obj2);
                    dVar2.f38682v = C6015l.m26378a(obj6);
                    dVar2.f38683w = C6015l.m26378a(abstractC7458j4);
                    dVar2.f38684x = C6015l.m26378a(c7250c11);
                    dVar2.f38685y = C6015l.m26378a(c7250c7);
                    dVar2.f38686z = C6015l.m26378a(c7250c0);
                    dVar2.f38676A = C6015l.m26378a(executeResult);
                    dVar2.f38679D = 3;
                    Object objM41044a = C10235b.m41044a(executeResult, imageRequest4, options3, abstractC7458j4, interfaceC4972u, dVar2);
                    obj8 = objM41044a;
                } catch (Throwable th3) {
                    th = th3;
                    T t13 = c7250c0.f28156a;
                    sourceFetchResult = t13 instanceof SourceFetchResult ? (SourceFetchResult) t13 : null;
                    if (sourceFetchResult != null) {
                        C4958h0.m23744i(source);
                    }
                    throw th;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj9);
                obj8 = obj9;
            }
            ExecuteResult executeResult2 = (ExecuteResult) obj8;
            C4960i0.m23767k(executeResult2.getImage());
            return executeResult2;
        }
        c7250c3 = (C7250c0) dVar2.f38676A;
        c7250c4 = (C7250c0) dVar2.f38686z;
        C7250c0 c7250c12 = (C7250c0) dVar2.f38685y;
        C7250c0 c7250c13 = (C7250c0) dVar2.f38684x;
        AbstractC7458j abstractC7458j5 = (AbstractC7458j) dVar2.f38683w;
        Object obj12 = (Options) dVar2.f38682v;
        Object obj13 = dVar2.f38681u;
        ImageRequest imageRequest5 = (ImageRequest) dVar2.f38680t;
        try {
            C13947o.m52701b(obj9);
            c7250c2 = c7250c12;
            imageRequest2 = imageRequest5;
            abstractC7458j2 = abstractC7458j5;
            c7250c1 = c7250c13;
            obj2 = obj13;
            t8 = obj9;
            obj3 = obj12;
        } catch (Throwable th4) {
            th = th4;
            c7250c0 = c7250c4;
            T t14 = c7250c0.f28156a;
            if (t14 instanceof SourceFetchResult) {
            }
            if (sourceFetchResult != null) {
                C4958h0.m23744i(source);
            }
            throw th;
        }
        Object obj14 = obj3;
        c7250c3.f28156a = t8;
        T t15 = c7250c4.f28156a;
        InterfaceC9959i interfaceC9959i = (InterfaceC9959i) t15;
        if (interfaceC9959i instanceof SourceFetchResult) {
            try {
                CoroutineContext decoderCoroutineContext = imageRequest2.getDecoderCoroutineContext();
                c7250c0 = c7250c4;
                C7250c0 c7250c14 = c7250c2;
                try {
                    e eVar = new e(c7250c0, c7250c14, imageRequest2, obj2, c7250c1, abstractC7458j2, null);
                    c10234a = this;
                    ImageRequest imageRequest6 = imageRequest2;
                    dVar2.f38680t = imageRequest6;
                    dVar2.f38681u = C6015l.m26378a(obj2);
                    dVar2.f38682v = C6015l.m26378a(obj14);
                    dVar2.f38683w = abstractC7458j2;
                    dVar2.f38684x = c7250c1;
                    dVar2.f38685y = C6015l.m26378a(c7250c14);
                    dVar2.f38686z = c7250c0;
                    dVar2.f38676A = null;
                    dVar2.f38679D = 2;
                    Object objM5707g = C0987i.m5707g(decoderCoroutineContext, eVar, dVar2);
                    if (objM5707g != objM24843e) {
                        imageRequest3 = imageRequest6;
                        c7250c0 = c7250c0;
                        c7250c5 = c7250c14;
                        obj4 = obj2;
                        c7250c6 = c7250c1;
                        abstractC7458j3 = abstractC7458j2;
                        obj5 = obj14;
                        obj7 = objM5707g;
                        abstractC7458j2 = abstractC7458j3;
                        obj6 = obj5;
                        obj2 = obj4;
                        c7250c7 = c7250c5;
                        c7250c1 = c7250c6;
                        imageRequest4 = imageRequest3;
                        executeResult = (ExecuteResult) obj7;
                        T t16 = c7250c0.f28156a;
                        if (t16 instanceof SourceFetchResult) {
                        }
                        if (sourceFetchResult != null) {
                            C4958h0.m23744i(source2);
                        }
                        Options options4 = (Options) c7250c1.f28156a;
                        C7250c0 c7250c15 = c7250c1;
                        AbstractC7458j abstractC7458j6 = abstractC7458j2;
                        InterfaceC4972u interfaceC4972u2 = c10234a.logger;
                        dVar2.f38680t = C6015l.m26378a(imageRequest4);
                        dVar2.f38681u = C6015l.m26378a(obj2);
                        dVar2.f38682v = C6015l.m26378a(obj6);
                        dVar2.f38683w = C6015l.m26378a(abstractC7458j6);
                        dVar2.f38684x = C6015l.m26378a(c7250c15);
                        dVar2.f38685y = C6015l.m26378a(c7250c7);
                        dVar2.f38686z = C6015l.m26378a(c7250c0);
                        dVar2.f38676A = C6015l.m26378a(executeResult);
                        dVar2.f38679D = 3;
                        Object objM41044a2 = C10235b.m41044a(executeResult, imageRequest4, options4, abstractC7458j6, interfaceC4972u2, dVar2);
                        obj8 = objM41044a2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    T t17 = c7250c0.f28156a;
                    if (t17 instanceof SourceFetchResult) {
                    }
                    if (sourceFetchResult != null) {
                        C4958h0.m23744i(source);
                    }
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                c7250c0 = c7250c4;
                T t18 = c7250c0.f28156a;
                if (t18 instanceof SourceFetchResult) {
                }
                if (sourceFetchResult != null) {
                    C4958h0.m23744i(source);
                }
                throw th;
            }
        } else {
            ImageRequest imageRequest7 = imageRequest2;
            C7250c0 c7250c16 = c7250c2;
            c10234a = this;
            if (!(interfaceC9959i instanceof ImageFetchResult)) {
                throw new C13944l();
            }
            imageRequest4 = imageRequest7;
            c7250c7 = c7250c16;
            C7250c0 c7250c17 = c7250c4;
            executeResult = new ExecuteResult(((ImageFetchResult) t15).getImage(), ((ImageFetchResult) c7250c4.f28156a).getIsSampled(), ((ImageFetchResult) c7250c4.f28156a).getDataSource(), null);
            c7250c0 = c7250c17;
            obj6 = obj14;
            T t19 = c7250c0.f28156a;
            if (t19 instanceof SourceFetchResult) {
            }
            if (sourceFetchResult != null) {
                C4958h0.m23744i(source2);
            }
            Options options5 = (Options) c7250c1.f28156a;
            C7250c0 c7250c18 = c7250c1;
            AbstractC7458j abstractC7458j7 = abstractC7458j2;
            InterfaceC4972u interfaceC4972u3 = c10234a.logger;
            dVar2.f38680t = C6015l.m26378a(imageRequest4);
            dVar2.f38681u = C6015l.m26378a(obj2);
            dVar2.f38682v = C6015l.m26378a(obj6);
            dVar2.f38683w = C6015l.m26378a(abstractC7458j7);
            dVar2.f38684x = C6015l.m26378a(c7250c18);
            dVar2.f38685y = C6015l.m26378a(c7250c7);
            dVar2.f38686z = C6015l.m26378a(c7250c0);
            dVar2.f38676A = C6015l.m26378a(executeResult);
            dVar2.f38679D = 3;
            Object objM41044a3 = C10235b.m41044a(executeResult, imageRequest4, options5, abstractC7458j7, interfaceC4972u3, dVar2);
            obj8 = objM41044a3;
        }
        return objM24843e;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0090 -> B:20:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: i */
    public final java.lang.Object m41037i(p265l6.C7454h r7, p584y6.ImageRequest r8, java.lang.Object r9, p584y6.Options r10, p265l6.AbstractC7458j r11, eu.InterfaceC4681b<? super p359p6.InterfaceC9959i> r12) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p378q6.C10234a.m41037i(l6.h, y6.g, java.lang.Object, y6.p, l6.j, eu.b):java.lang.Object");
    }
}
