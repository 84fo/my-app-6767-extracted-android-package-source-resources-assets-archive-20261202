package p471u6;

import android.content.Context;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p115ew.C4722e;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p124f7.C4975x;
import p140fu.C5447c;
import p265l6.C7455h0;
import p265l6.InterfaceC7468s;
import p303n6.C8627t;
import p303n6.EnumC8613f;
import p303n6.InterfaceC8626s;
import p326o6.InterfaceC9093a;
import p359p6.InterfaceC9959i;
import p359p6.InterfaceC9960j;
import p359p6.SourceFetchResult;
import p499v6.C11989b;
import p499v6.C11990c;
import p499v6.C11992e;
import p499v6.C11993f;
import p584y6.Options;
import p634zt.C13927a;
import p634zt.C13941i;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: u6.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0012BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J6\u0010 \u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010#JB\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010$2\u0006\u0010%\u001a\u00020\u001d2\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000'\u0012\u0006\u0012\u0004\u0018\u00010(0&H\u0082@¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u0004\u0018\u00010\u001b*\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020.*\u00020\u0017H\u0002¢\u0006\u0004\b/\u00100J\u0014\u00102\u001a\u00020.*\u000201H\u0082@¢\u0006\u0004\b2\u00103J\u0013\u00105\u001a\u00020.*\u000204H\u0002¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, m29992d2 = {"Lu6/m;", "Lp6/j;", BuildConfig.FLAVOR, "url", "Ly6/p;", "options", "Lzt/h;", "Lu6/i;", "networkClient", "Lo6/a;", "diskCache", "Lu6/b;", "cacheStrategy", "Lu6/d;", "connectivityChecker", "<init>", "(Ljava/lang/String;Ly6/p;Lzt/h;Lzt/h;Lzt/h;Lu6/d;)V", "Lp6/i;", "a", "(Leu/b;)Ljava/lang/Object;", "contentType", "k", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lo6/a$c;", "m", "()Lo6/a$c;", "snapshot", "Lu6/q;", "cacheResponse", "Lu6/o;", "networkRequest", "networkResponse", "r", "(Lo6/a$c;Lu6/q;Lu6/o;Lu6/q;Leu/b;)Ljava/lang/Object;", "l", "()Lu6/o;", "T", "request", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "block", "h", "(Lu6/o;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "q", "(Lo6/a$c;)Lu6/q;", "Ln6/s;", "p", "(Lo6/a$c;)Ln6/s;", "Lu6/r;", "n", "(Lu6/r;Leu/b;)Ljava/lang/Object;", "Lew/e;", "o", "(Lew/e;)Ln6/s;", "Ljava/lang/String;", "b", "Ly6/p;", "c", "Lzt/h;", "d", "e", "f", "Lu6/d;", "i", "()Ljava/lang/String;", "diskCacheKey", "Lew/k;", "j", "()Lew/k;", "fileSystem", "coil-network-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11663m implements InterfaceC9960j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC11659i> networkClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC9093a> diskCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<InterfaceC11652b> cacheStrategy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11654d connectivityChecker;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: u6.m$b */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m29992d2 = {"T", "Lu6/q;", Payload.RESPONSE, "<anonymous>"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.network.NetworkFetcher$executeNetworkRequest$2", m26366f = "NetworkFetcher.kt", m26367l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m26368m = "invokeSuspend")
    public static final class b<T> extends AbstractC6016m implements Function2<NetworkResponse, InterfaceC4681b<? super T>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42723t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42724u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function2<NetworkResponse, InterfaceC4681b<? super T>, Object> f42725v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super NetworkResponse, ? super InterfaceC4681b<? super T>, ? extends Object> function2, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42725v = function2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f42725v, interfaceC4681b);
            bVar.f42724u = obj;
            return bVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            NetworkResponse networkResponse = (NetworkResponse) this.f42724u;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42723t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            int code = networkResponse.getCode();
            if ((200 > code || code >= 300) && networkResponse.getCode() != 304) {
                throw new C11657g(networkResponse);
            }
            Function2<NetworkResponse, InterfaceC4681b<? super T>, Object> function2 = this.f42725v;
            this.f42724u = C6015l.m26378a(networkResponse);
            this.f42723t = 1;
            Object objInvoke = function2.invoke(networkResponse, this);
            return objInvoke == objM24843e ? objM24843e : objInvoke;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, InterfaceC4681b<? super T> interfaceC4681b) {
            return ((b) create(networkResponse, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u6.m$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.network.NetworkFetcher", m26366f = "NetworkFetcher.kt", m26367l = {61, 74, MlKitException.MODEL_HASH_MISMATCH}, m26368m = "fetch")
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f42726A;

        /* JADX INFO: renamed from: t */
        public Object f42727t;

        /* JADX INFO: renamed from: u */
        public Object f42728u;

        /* JADX INFO: renamed from: v */
        public Object f42729v;

        /* JADX INFO: renamed from: w */
        public Object f42730w;

        /* JADX INFO: renamed from: x */
        public Object f42731x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f42732y;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42732y = obj;
            this.f42726A |= Integer.MIN_VALUE;
            return C11663m.this.mo39765a(this);
        }
    }

    /* JADX INFO: renamed from: u6.m$d */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lu6/q;", Payload.RESPONSE, "Lp6/o;", "<anonymous>", "(Lu6/q;)Lp6/o;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.network.NetworkFetcher$fetch$2", m26366f = "NetworkFetcher.kt", m26367l = {104}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<NetworkResponse, InterfaceC4681b<? super SourceFetchResult>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42734t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f42735u;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = C11663m.this.new d(interfaceC4681b);
            dVar.f42735u = obj;
            return dVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            NetworkResponse networkResponse = (NetworkResponse) this.f42735u;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42734t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11663m c11663m = C11663m.this;
                InterfaceC11668r interfaceC11668rM46523f = C11992e.m46523f(networkResponse);
                this.f42735u = networkResponse;
                this.f42734t = 1;
                obj = c11663m.m45185n(interfaceC11668rM46523f, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C11663m c11663m2 = C11663m.this;
            return new SourceFetchResult((InterfaceC8626s) obj, c11663m2.m45182k(c11663m2.url, networkResponse.getHeaders().m45202c("Content-Type")), EnumC8613f.NETWORK);
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, InterfaceC4681b<? super SourceFetchResult> interfaceC4681b) {
            return ((d) create(networkResponse, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u6.m$e */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lu6/q;", Payload.RESPONSE, "Lp6/o;", "<anonymous>", "(Lu6/q;)Lp6/o;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.network.NetworkFetcher$fetch$fetchResult$1", m26366f = "NetworkFetcher.kt", m26367l = {76, 87}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<NetworkResponse, InterfaceC4681b<? super SourceFetchResult>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f42737t;

        /* JADX INFO: renamed from: u */
        public int f42738u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42739v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C7250c0<InterfaceC9093a.c> f42740w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C11663m f42741x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C7250c0<NetworkResponse> f42742y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ NetworkRequest f42743z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C7250c0<InterfaceC9093a.c> c7250c0, C11663m c11663m, C7250c0<NetworkResponse> c7250c1, NetworkRequest networkRequest, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42740w = c7250c0;
            this.f42741x = c11663m;
            this.f42742y = c7250c1;
            this.f42743z = networkRequest;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = new e(this.f42740w, this.f42741x, this.f42742y, this.f42743z, interfaceC4681b);
            eVar.f42739v = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x00ac, code lost:
        
            if (r12 == r0) goto L25;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v9, types: [T, u6.q] */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            e eVar;
            C7250c0<InterfaceC9093a.c> c7250c0;
            T t8;
            NetworkHeaders headers;
            Object obj2;
            NetworkResponse networkResponse = (NetworkResponse) this.f42739v;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42738u;
            String strM45202c = null;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C7250c0<InterfaceC9093a.c> c7250c1 = this.f42740w;
                C11663m c11663m = this.f42741x;
                InterfaceC9093a.c cVar = c7250c1.f28156a;
                NetworkResponse networkResponse2 = this.f42742y.f28156a;
                NetworkRequest networkRequest = this.f42743z;
                this.f42739v = networkResponse;
                this.f42737t = c7250c1;
                this.f42738u = 1;
                eVar = this;
                Object objM45189r = c11663m.m45189r(cVar, networkResponse2, networkRequest, networkResponse, eVar);
                if (objM45189r != objM24843e) {
                    c7250c0 = c7250c1;
                    t8 = objM45189r;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                c7250c0 = (C7250c0) this.f42737t;
                C13947o.m52701b(obj);
                eVar = this;
                t8 = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                eVar = this;
                obj2 = obj;
            }
            C4722e c4722e = (C4722e) obj2;
            if (c4722e.getSize() <= 0) {
                return null;
            }
            InterfaceC8626s interfaceC8626sM45186o = eVar.f42741x.m45186o(c4722e);
            C11663m c11663m2 = eVar.f42741x;
            return new SourceFetchResult(interfaceC8626sM45186o, c11663m2.m45182k(c11663m2.url, networkResponse.getHeaders().m45202c("Content-Type")), EnumC8613f.NETWORK);
            c7250c0.f28156a = t8;
            InterfaceC9093a.c cVar2 = eVar.f42740w.f28156a;
            if (cVar2 != null) {
                C7250c0<NetworkResponse> c7250c2 = eVar.f42742y;
                C11663m c11663m3 = eVar.f42741x;
                Intrinsics.checkNotNull(cVar2);
                c7250c2.f28156a = c11663m3.m45188q(cVar2);
                C11663m c11663m4 = eVar.f42741x;
                InterfaceC9093a.c cVar3 = eVar.f42740w.f28156a;
                Intrinsics.checkNotNull(cVar3);
                InterfaceC8626s interfaceC8626sM45187p = c11663m4.m45187p(cVar3);
                C11663m c11663m5 = eVar.f42741x;
                String str = c11663m5.url;
                NetworkResponse networkResponse3 = eVar.f42742y.f28156a;
                if (networkResponse3 != null && (headers = networkResponse3.getHeaders()) != null) {
                    strM45202c = headers.m45202c("Content-Type");
                }
                return new SourceFetchResult(interfaceC8626sM45187p, c11663m5.m45182k(str, strM45202c), EnumC8613f.NETWORK);
            }
            InterfaceC11668r interfaceC11668rM46523f = C11992e.m46523f(networkResponse);
            eVar.f42739v = networkResponse;
            eVar.f42737t = null;
            eVar.f42738u = 2;
            Object objM46522e = C11992e.m46522e(interfaceC11668rM46523f, this);
            obj2 = objM46522e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(NetworkResponse networkResponse, InterfaceC4681b<? super SourceFetchResult> interfaceC4681b) {
            return ((e) create(networkResponse, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: u6.m$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.network.NetworkFetcher", m26366f = "NetworkFetcher.kt", m26367l = {245}, m26368m = "toImageSource")
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42744t;

        /* JADX INFO: renamed from: u */
        public Object f42745u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42746v;

        /* JADX INFO: renamed from: x */
        public int f42748x;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42746v = obj;
            this.f42748x |= Integer.MIN_VALUE;
            return C11663m.this.m45185n(null, this);
        }
    }

    /* JADX INFO: renamed from: u6.m$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.network.NetworkFetcher", m26366f = "NetworkFetcher.kt", m26367l = {138, 153}, m26368m = "writeToDiskCache")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f42749A;

        /* JADX INFO: renamed from: C */
        public int f42751C;

        /* JADX INFO: renamed from: t */
        public Object f42752t;

        /* JADX INFO: renamed from: u */
        public Object f42753u;

        /* JADX INFO: renamed from: v */
        public Object f42754v;

        /* JADX INFO: renamed from: w */
        public Object f42755w;

        /* JADX INFO: renamed from: x */
        public Object f42756x;

        /* JADX INFO: renamed from: y */
        public Object f42757y;

        /* JADX INFO: renamed from: z */
        public Object f42758z;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42749A = obj;
            this.f42751C |= Integer.MIN_VALUE;
            return C11663m.this.m45189r(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C11663m(@NotNull String str, @NotNull Options options, @NotNull InterfaceC13940h<? extends InterfaceC11659i> interfaceC13940h, @NotNull InterfaceC13940h<? extends InterfaceC9093a> interfaceC13940h2, @NotNull InterfaceC13940h<? extends InterfaceC11652b> interfaceC13940h3, @NotNull InterfaceC11654d interfaceC11654d) {
        this.url = str;
        this.options = options;
        this.networkClient = interfaceC13940h;
        this.diskCache = interfaceC13940h2;
        this.cacheStrategy = interfaceC13940h3;
        this.connectivityChecker = interfaceC11654d;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x017b A[Catch: Exception -> 0x01ae, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ae, blocks: (B:72:0x0177, B:74:0x017b), top: B:93:0x0177 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x01bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, o6.a$c] */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, u6.q] */
    @Override // p359p6.InterfaceC9960j
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo39765a(@NotNull InterfaceC4681b<? super InterfaceC9959i> interfaceC4681b) throws Exception {
        c cVar;
        C7250c0 c7250c0;
        C7250c0 c7250c1;
        C7250c0 c7250c2;
        InterfaceC11652b.ReadResult readResult;
        C7250c0 c7250c3;
        Exception exc;
        C7250c0 c7250c4;
        NetworkRequest request;
        NetworkRequest networkRequest;
        C7250c0 c7250c5;
        C7250c0 c7250c6;
        NetworkRequest networkRequest2;
        SourceFetchResult sourceFetchResult;
        InterfaceC9093a.c cVar2;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f42726A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f42726A = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object objM45179h = cVar.f42732y;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f42726A;
        if (i11 == 0) {
            C13947o.m52701b(objM45179h);
            C7250c0 c7250c7 = new C7250c0();
            c7250c7.f28156a = m45184m();
            try {
                c7250c1 = new C7250c0();
                if (c7250c7.f28156a != 0) {
                    Long size = m45181j().m22514o(((InterfaceC9093a.c) c7250c7.f28156a).getMetadata()).getSize();
                    if (size != null && size.longValue() == 0) {
                        return new SourceFetchResult(m45187p((InterfaceC9093a.c) c7250c7.f28156a), m45182k(this.url, null), EnumC8613f.DISK);
                    }
                    ?? M45188q = m45188q((InterfaceC9093a.c) c7250c7.f28156a);
                    c7250c1.f28156a = M45188q;
                    if (M45188q != 0) {
                        InterfaceC11652b value = this.cacheStrategy.getValue();
                        NetworkResponse networkResponse = (NetworkResponse) c7250c1.f28156a;
                        NetworkRequest networkRequestM45183l = m45183l();
                        Options options = this.options;
                        cVar.f42727t = c7250c7;
                        cVar.f42728u = c7250c1;
                        cVar.f42726A = 1;
                        Object objMo45159a = value.mo45159a(networkResponse, networkRequestM45183l, options, cVar);
                        if (objMo45159a != objM24843e) {
                            c7250c3 = c7250c7;
                            objM45179h = objMo45159a;
                        }
                    }
                    return objM24843e;
                }
                c7250c2 = c7250c7;
                readResult = null;
                c7250c4 = c7250c1;
                if (readResult != null) {
                    request = m45183l();
                    networkRequest = request;
                    e eVar = new e(c7250c2, this, c7250c4, networkRequest, null);
                    cVar.f42727t = c7250c2;
                    cVar.f42728u = C6015l.m26378a(readResult);
                    cVar.f42729v = C6015l.m26378a(c7250c4);
                    cVar.f42730w = C6015l.m26378a(networkRequest);
                    cVar.f42726A = 2;
                    objM45179h = m45179h(networkRequest, eVar, cVar);
                    if (objM45179h != objM24843e) {
                        c7250c5 = c7250c2;
                        c7250c6 = c7250c4;
                        networkRequest2 = networkRequest;
                        sourceFetchResult = (SourceFetchResult) objM45179h;
                        if (sourceFetchResult != null) {
                            return sourceFetchResult;
                        }
                        NetworkRequest networkRequestM45183l2 = m45183l();
                        d dVar = new d(null);
                        cVar.f42727t = c7250c5;
                        cVar.f42728u = C6015l.m26378a(readResult);
                        cVar.f42729v = C6015l.m26378a(c7250c6);
                        cVar.f42730w = C6015l.m26378a(networkRequest2);
                        cVar.f42731x = C6015l.m26378a(sourceFetchResult);
                        cVar.f42726A = 3;
                        objM45179h = m45179h(networkRequestM45183l2, dVar, cVar);
                        if (objM45179h != objM24843e) {
                            c7250c0 = c7250c5;
                            return (SourceFetchResult) objM45179h;
                        }
                    }
                    return objM24843e;
                }
                try {
                    request = readResult.getRequest();
                    if (request == null) {
                        try {
                            request = m45183l();
                        } catch (Exception e10) {
                            e = e10;
                            exc = e;
                            c7250c0 = c7250c2;
                            cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
                            if (cVar2 == null) {
                                throw exc;
                            }
                            C11992e.m46520c(cVar2);
                            throw exc;
                        }
                    }
                    networkRequest = request;
                    try {
                        e eVar2 = new e(c7250c2, this, c7250c4, networkRequest, null);
                        cVar.f42727t = c7250c2;
                        cVar.f42728u = C6015l.m26378a(readResult);
                        cVar.f42729v = C6015l.m26378a(c7250c4);
                        cVar.f42730w = C6015l.m26378a(networkRequest);
                        cVar.f42726A = 2;
                        objM45179h = m45179h(networkRequest, eVar2, cVar);
                        if (objM45179h != objM24843e) {
                            c7250c5 = c7250c2;
                            c7250c6 = c7250c4;
                            networkRequest2 = networkRequest;
                            sourceFetchResult = (SourceFetchResult) objM45179h;
                            if (sourceFetchResult != null) {
                                return sourceFetchResult;
                            }
                            NetworkRequest networkRequestM45183l3 = m45183l();
                            d dVar2 = new d(null);
                            cVar.f42727t = c7250c5;
                            cVar.f42728u = C6015l.m26378a(readResult);
                            cVar.f42729v = C6015l.m26378a(c7250c6);
                            cVar.f42730w = C6015l.m26378a(networkRequest2);
                            cVar.f42731x = C6015l.m26378a(sourceFetchResult);
                            cVar.f42726A = 3;
                            objM45179h = m45179h(networkRequestM45183l3, dVar2, cVar);
                            if (objM45179h != objM24843e) {
                                c7250c0 = c7250c5;
                                return (SourceFetchResult) objM45179h;
                            }
                        }
                        return objM24843e;
                    } catch (Exception e11) {
                        e = e11;
                        exc = e;
                        c7250c0 = c7250c2;
                        cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
                        if (cVar2 == null) {
                            throw exc;
                        }
                        C11992e.m46520c(cVar2);
                        throw exc;
                    }
                } catch (Exception e12) {
                    exc = e12;
                    c7250c0 = c7250c2;
                    cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
                    if (cVar2 == null) {
                        throw exc;
                    }
                    C11992e.m46520c(cVar2);
                    throw exc;
                }
            } catch (Exception e13) {
                e = e13;
                c7250c0 = c7250c7;
                exc = e;
                cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
                if (cVar2 == null) {
                    throw exc;
                }
                C11992e.m46520c(cVar2);
                throw exc;
            }
            cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
            if (cVar2 == null) {
                throw exc;
            }
            C11992e.m46520c(cVar2);
            throw exc;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                networkRequest2 = (NetworkRequest) cVar.f42730w;
                c7250c6 = (C7250c0) cVar.f42729v;
                readResult = (InterfaceC11652b.ReadResult) cVar.f42728u;
                c7250c5 = (C7250c0) cVar.f42727t;
                try {
                    C13947o.m52701b(objM45179h);
                    try {
                        sourceFetchResult = (SourceFetchResult) objM45179h;
                        if (sourceFetchResult != null) {
                            return sourceFetchResult;
                        }
                        NetworkRequest networkRequestM45183l4 = m45183l();
                        d dVar3 = new d(null);
                        cVar.f42727t = c7250c5;
                        cVar.f42728u = C6015l.m26378a(readResult);
                        cVar.f42729v = C6015l.m26378a(c7250c6);
                        cVar.f42730w = C6015l.m26378a(networkRequest2);
                        cVar.f42731x = C6015l.m26378a(sourceFetchResult);
                        cVar.f42726A = 3;
                        objM45179h = m45179h(networkRequestM45183l4, dVar3, cVar);
                        if (objM45179h != objM24843e) {
                            c7250c0 = c7250c5;
                        }
                        return objM24843e;
                    } catch (Exception e14) {
                        exc = e14;
                        c7250c0 = c7250c5;
                        cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
                        if (cVar2 == null) {
                            throw exc;
                        }
                        C11992e.m46520c(cVar2);
                        throw exc;
                    }
                } catch (Exception e15) {
                    exc = e15;
                    c7250c0 = c7250c5;
                    cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
                    if (cVar2 == null) {
                        throw exc;
                    }
                    C11992e.m46520c(cVar2);
                    throw exc;
                }
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7250c0 = (C7250c0) cVar.f42727t;
            try {
                C13947o.m52701b(objM45179h);
            } catch (Exception e16) {
                exc = e16;
            }
            try {
                return (SourceFetchResult) objM45179h;
            } catch (Exception e17) {
                e = e17;
                exc = e;
                cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
                if (cVar2 == null) {
                    throw exc;
                }
                C11992e.m46520c(cVar2);
                throw exc;
            }
        }
        c7250c1 = (C7250c0) cVar.f42728u;
        c7250c3 = (C7250c0) cVar.f42727t;
        try {
            C13947o.m52701b(objM45179h);
        } catch (Exception e18) {
            exc = e18;
            c7250c0 = c7250c3;
        }
        InterfaceC11652b.ReadResult readResult2 = (InterfaceC11652b.ReadResult) objM45179h;
        if (readResult2.getResponse() != null) {
            return new SourceFetchResult(m45187p((InterfaceC9093a.c) c7250c3.f28156a), m45182k(this.url, readResult2.getResponse().getHeaders().m45202c("Content-Type")), EnumC8613f.DISK);
        }
        c7250c2 = c7250c3;
        readResult = readResult2;
        c7250c4 = c7250c1;
        if (readResult != null) {
            request = m45183l();
            networkRequest = request;
            e eVar3 = new e(c7250c2, this, c7250c4, networkRequest, null);
            cVar.f42727t = c7250c2;
            cVar.f42728u = C6015l.m26378a(readResult);
            cVar.f42729v = C6015l.m26378a(c7250c4);
            cVar.f42730w = C6015l.m26378a(networkRequest);
            cVar.f42726A = 2;
            objM45179h = m45179h(networkRequest, eVar3, cVar);
            if (objM45179h != objM24843e) {
                c7250c5 = c7250c2;
                c7250c6 = c7250c4;
                networkRequest2 = networkRequest;
                sourceFetchResult = (SourceFetchResult) objM45179h;
                if (sourceFetchResult != null) {
                    return sourceFetchResult;
                }
                NetworkRequest networkRequestM45183l5 = m45183l();
                d dVar4 = new d(null);
                cVar.f42727t = c7250c5;
                cVar.f42728u = C6015l.m26378a(readResult);
                cVar.f42729v = C6015l.m26378a(c7250c6);
                cVar.f42730w = C6015l.m26378a(networkRequest2);
                cVar.f42731x = C6015l.m26378a(sourceFetchResult);
                cVar.f42726A = 3;
                objM45179h = m45179h(networkRequestM45183l5, dVar4, cVar);
                if (objM45179h != objM24843e) {
                    c7250c0 = c7250c5;
                    return (SourceFetchResult) objM45179h;
                }
            }
            return objM24843e;
        }
        request = readResult.getRequest();
        if (request == null) {
            request = m45183l();
        }
        networkRequest = request;
        e eVar4 = new e(c7250c2, this, c7250c4, networkRequest, null);
        cVar.f42727t = c7250c2;
        cVar.f42728u = C6015l.m26378a(readResult);
        cVar.f42729v = C6015l.m26378a(c7250c4);
        cVar.f42730w = C6015l.m26378a(networkRequest);
        cVar.f42726A = 2;
        objM45179h = m45179h(networkRequest, eVar4, cVar);
        if (objM45179h != objM24843e) {
            c7250c5 = c7250c2;
            c7250c6 = c7250c4;
            networkRequest2 = networkRequest;
            sourceFetchResult = (SourceFetchResult) objM45179h;
            if (sourceFetchResult != null) {
                return sourceFetchResult;
            }
            NetworkRequest networkRequestM45183l6 = m45183l();
            d dVar5 = new d(null);
            cVar.f42727t = c7250c5;
            cVar.f42728u = C6015l.m26378a(readResult);
            cVar.f42729v = C6015l.m26378a(c7250c6);
            cVar.f42730w = C6015l.m26378a(networkRequest2);
            cVar.f42731x = C6015l.m26378a(sourceFetchResult);
            cVar.f42726A = 3;
            objM45179h = m45179h(networkRequestM45183l6, dVar5, cVar);
            if (objM45179h != objM24843e) {
                c7250c0 = c7250c5;
                return (SourceFetchResult) objM45179h;
            }
        }
        return objM24843e;
        cVar2 = (InterfaceC9093a.c) c7250c0.f28156a;
        if (cVar2 == null) {
            throw exc;
        }
        C11992e.m46520c(cVar2);
        throw exc;
    }

    /* JADX INFO: renamed from: h */
    public final <T> Object m45179h(NetworkRequest networkRequest, Function2<? super NetworkResponse, ? super InterfaceC4681b<? super T>, ? extends Object> function2, InterfaceC4681b<? super T> interfaceC4681b) {
        if (this.options.getNetworkCachePolicy().getReadEnabled()) {
            C11993f.m46524a();
        }
        return this.networkClient.getValue().mo45171a(networkRequest, new b(function2, null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: i */
    public final String m45180i() {
        String diskCacheKey = this.options.getDiskCacheKey();
        return diskCacheKey == null ? this.url : diskCacheKey;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC4734k m45181j() {
        AbstractC4734k fileSystem;
        InterfaceC9093a value = this.diskCache.getValue();
        return (value == null || (fileSystem = value.getFileSystem()) == null) ? this.options.getFileSystem() : fileSystem;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final String m45182k(@NotNull String url, @Nullable String contentType) {
        String strM23803b;
        if ((contentType == null || C7318x.m30637T(contentType, "text/plain", false, 2, null)) && (strM23803b = C4975x.f20162a.m23803b(url)) != null) {
            return strM23803b;
        }
        if (contentType != null) {
            return StringsKt.m30495g1(contentType, ';', null, 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final NetworkRequest m45183l() {
        NetworkHeaders.a aVarM45203d = C11658h.m45169b(this.options).m45203d();
        boolean readEnabled = this.options.getDiskCachePolicy().getReadEnabled();
        boolean z10 = this.options.getNetworkCachePolicy().getReadEnabled() && this.connectivityChecker.mo45164c();
        if (!z10 && readEnabled) {
            aVarM45203d.m45206c("Cache-Control", "only-if-cached, max-stale=2147483647");
        } else if (!z10 || readEnabled) {
            if (!z10 && !readEnabled) {
                aVarM45203d.m45206c("Cache-Control", "no-cache, only-if-cached");
            }
        } else if (this.options.getDiskCachePolicy().getWriteEnabled()) {
            aVarM45203d.m45206c("Cache-Control", "no-cache");
        } else {
            aVarM45203d.m45206c("Cache-Control", "no-cache, no-store");
        }
        return new NetworkRequest(this.url, C11658h.m45170c(this.options), aVarM45203d.m45205b(), C11658h.m45168a(this.options), this.options.getExtras());
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC9093a.c m45184m() {
        InterfaceC9093a value;
        if (!this.options.getDiskCachePolicy().getReadEnabled() || (value = this.diskCache.getValue()) == null) {
            return null;
        }
        return value.mo37206b(m45180i());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m45185n(InterfaceC11668r interfaceC11668r, InterfaceC4681b<? super InterfaceC8626s> interfaceC4681b) {
        f fVar;
        C4722e c4722e;
        if (interfaceC4681b instanceof f) {
            fVar = (f) interfaceC4681b;
            int i10 = fVar.f42748x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f42748x = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC4681b);
            }
        } else {
            fVar = new f(interfaceC4681b);
        }
        Object obj = fVar.f42746v;
        Object objM24843e = C5447c.m24843e();
        int i11 = fVar.f42748x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C4722e c4722e2 = new C4722e();
            fVar.f42744t = C6015l.m26378a(interfaceC11668r);
            fVar.f42745u = c4722e2;
            fVar.f42748x = 1;
            if (interfaceC11668r.mo45220D(c4722e2, fVar) == objM24843e) {
                return objM24843e;
            }
            c4722e = c4722e2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4722e = (C4722e) fVar.f42745u;
            C13947o.m52701b(obj);
        }
        return m45186o(c4722e);
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC8626s m45186o(C4722e c4722e) {
        return C8627t.m35548c(c4722e, m45181j(), null, 4, null);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC8626s m45187p(InterfaceC9093a.c cVar) {
        return C8627t.m35549d(cVar.getData(), m45181j(), m45180i(), cVar, null, 16, null);
    }

    /* JADX INFO: renamed from: q */
    public final NetworkResponse m45188q(InterfaceC9093a.c cVar) throws Throwable {
        Throwable th2;
        NetworkResponse networkResponseM45157a;
        try {
            InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(m45181j().mo22519w(cVar.getMetadata()));
            try {
                networkResponseM45157a = C11651a.f42695a.m45157a(interfaceC4726gM22556c);
                if (interfaceC4726gM22556c != null) {
                    try {
                        interfaceC4726gM22556c.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                th2 = null;
            } catch (Throwable th4) {
                if (interfaceC4726gM22556c != null) {
                    try {
                        interfaceC4726gM22556c.close();
                    } catch (Throwable th5) {
                        C13927a.m52660a(th4, th5);
                    }
                }
                th2 = th4;
                networkResponseM45157a = null;
            }
            if (th2 == null) {
                return networkResponseM45157a;
            }
            throw th2;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x010e A[Catch: Exception -> 0x0105, TryCatch #4 {Exception -> 0x0105, blocks: (B:42:0x00d7, B:59:0x010e, B:61:0x0114, B:67:0x014b, B:55:0x0101, B:52:0x00fc, B:43:0x00e8), top: B:83:0x00d7, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0114 A[Catch: Exception -> 0x0105, TRY_LEAVE, TryCatch #4 {Exception -> 0x0105, blocks: (B:42:0x00d7, B:59:0x010e, B:61:0x0114, B:67:0x014b, B:55:0x0101, B:52:0x00fc, B:43:0x00e8), top: B:83:0x00d7, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x014b A[Catch: Exception -> 0x0105, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0105, blocks: (B:42:0x00d7, B:59:0x010e, B:61:0x0114, B:67:0x014b, B:55:0x0101, B:52:0x00fc, B:43:0x00e8), top: B:83:0x00d7, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0140, code lost:
    
        if (r0.mo45221P(r3, r4, r6) == r7) goto L63;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m45189r(InterfaceC9093a.c cVar, NetworkResponse networkResponse, NetworkRequest networkRequest, NetworkResponse networkResponse2, InterfaceC4681b<? super InterfaceC9093a.c> interfaceC4681b) throws Exception {
        g gVar;
        NetworkResponse networkResponse3;
        NetworkRequest networkRequest2;
        NetworkResponse networkResponse4;
        InterfaceC9093a.b bVar;
        InterfaceC9093a.b bVarMo37205a;
        NetworkResponse networkResponse5;
        NetworkResponse networkResponse6;
        Exception exc;
        InterfaceC9093a.b bVar2;
        InterfaceC4724f interfaceC4724fM22555b;
        InterfaceC11668r body;
        InterfaceC11668r body2;
        InterfaceC11668r body3;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f42751C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f42751C = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        g gVar2 = gVar;
        Object objMo45160b = gVar2.f42749A;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar2.f42751C;
        Throwable th2 = null;
        if (i11 == 0) {
            C13947o.m52701b(objMo45160b);
            if (!this.options.getDiskCachePolicy().getWriteEnabled()) {
                if (cVar != null) {
                    C11992e.m46520c(cVar);
                }
                return null;
            }
            InterfaceC11652b value = this.cacheStrategy.getValue();
            Options options = this.options;
            gVar2.f42752t = cVar;
            gVar2.f42753u = C6015l.m26378a(networkResponse);
            gVar2.f42754v = C6015l.m26378a(networkRequest);
            gVar2.f42755w = networkResponse2;
            gVar2.f42751C = 1;
            objMo45160b = value.mo45160b(networkResponse, networkRequest, networkResponse2, options, gVar2);
            if (objMo45160b != objM24843e) {
                networkResponse3 = networkResponse;
                networkRequest2 = networkRequest;
                networkResponse4 = networkResponse2;
            }
            return objM24843e;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = (InterfaceC9093a.b) gVar2.f42758z;
            networkResponse6 = (NetworkResponse) gVar2.f42757y;
            networkResponse5 = (NetworkResponse) gVar2.f42755w;
            try {
                C13947o.m52701b(objMo45160b);
                return bVar2.mo37211b();
            } catch (Exception e10) {
                exc = e10;
                C11992e.m46518a(bVar2);
                body2 = networkResponse5.getBody();
                if (body2 != null) {
                    C11992e.m46520c(body2);
                }
                body3 = networkResponse6.getBody();
                if (body3 != null) {
                    throw exc;
                }
                C11992e.m46520c(body3);
                throw exc;
            }
        }
        networkResponse4 = (NetworkResponse) gVar2.f42755w;
        networkRequest2 = (NetworkRequest) gVar2.f42754v;
        networkResponse3 = (NetworkResponse) gVar2.f42753u;
        cVar = (InterfaceC9093a.c) gVar2.f42752t;
        C13947o.m52701b(objMo45160b);
        InterfaceC11652b.WriteResult writeResult = (InterfaceC11652b.WriteResult) objMo45160b;
        NetworkResponse response = writeResult.getResponse();
        if (response == null) {
            return null;
        }
        if (cVar == null) {
            InterfaceC9093a value2 = this.diskCache.getValue();
            if (value2 != null) {
                bVarMo37205a = value2.mo37205a(m45180i());
            } else {
                bVar = null;
            }
            if (bVar == null) {
                return null;
            }
            try {
                interfaceC4724fM22555b = C4751v.m22555b(m45181j().mo22518u(bVar.getMetadata(), false));
                try {
                    C11651a.f42695a.m45158b(response, interfaceC4724fM22555b);
                    Unit unit = Unit.f28062a;
                    if (interfaceC4724fM22555b != null) {
                        try {
                            interfaceC4724fM22555b.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    if (interfaceC4724fM22555b != null) {
                        try {
                            interfaceC4724fM22555b.close();
                        } catch (Throwable th5) {
                            C13927a.m52660a(th2, th5);
                        }
                    }
                }
                if (th2 == null) {
                    throw th2;
                }
                body = response.getBody();
                if (body != null) {
                    AbstractC4734k abstractC4734kM45181j = m45181j();
                    C4717b0 data = bVar.getData();
                    gVar2.f42752t = C6015l.m26378a(cVar);
                    gVar2.f42753u = C6015l.m26378a(networkResponse3);
                    gVar2.f42754v = C6015l.m26378a(networkRequest2);
                    gVar2.f42755w = networkResponse4;
                    gVar2.f42756x = C6015l.m26378a(writeResult);
                    gVar2.f42757y = response;
                    gVar2.f42758z = bVar;
                    gVar2.f42751C = 2;
                }
                networkResponse5 = networkResponse4;
                networkResponse6 = response;
                bVar2 = bVar;
                return bVar2.mo37211b();
            } catch (Exception e11) {
                networkResponse5 = networkResponse4;
                networkResponse6 = response;
                exc = e11;
                bVar2 = bVar;
                C11992e.m46518a(bVar2);
                body2 = networkResponse5.getBody();
                if (body2 != null) {
                    C11992e.m46520c(body2);
                }
                body3 = networkResponse6.getBody();
                if (body3 != null) {
                    throw exc;
                }
                C11992e.m46520c(body3);
                throw exc;
            }
        }
        bVarMo37205a = cVar.mo37212v2();
        bVar = bVarMo37205a;
        if (bVar == null) {
            return null;
        }
        interfaceC4724fM22555b = C4751v.m22555b(m45181j().mo22518u(bVar.getMetadata(), false));
        C11651a.f42695a.m45158b(response, interfaceC4724fM22555b);
        Unit unit2 = Unit.f28062a;
        if (interfaceC4724fM22555b != null) {
            interfaceC4724fM22555b.close();
        }
        if (th2 == null) {
            throw th2;
        }
        body = response.getBody();
        if (body != null) {
            AbstractC4734k abstractC4734kM45181j2 = m45181j();
            C4717b0 data2 = bVar.getData();
            gVar2.f42752t = C6015l.m26378a(cVar);
            gVar2.f42753u = C6015l.m26378a(networkResponse3);
            gVar2.f42754v = C6015l.m26378a(networkRequest2);
            gVar2.f42755w = networkResponse4;
            gVar2.f42756x = C6015l.m26378a(writeResult);
            gVar2.f42757y = response;
            gVar2.f42758z = bVar;
            gVar2.f42751C = 2;
        }
        networkResponse5 = networkResponse4;
        networkResponse6 = response;
        bVar2 = bVar;
        return bVar2.mo37211b();
    }

    /* JADX INFO: renamed from: u6.m$a */
    @Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR$\u0010#\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m29992d2 = {"Lu6/m$a;", "Lp6/j$a;", "Ll6/h0;", "Lkotlin/Function0;", "Lu6/i;", "networkClient", "Lu6/b;", "cacheStrategy", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "Lu6/d;", "connectivityChecker", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "data", BuildConfig.FLAVOR, "g", "(Ll6/h0;)Z", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Lp6/j;", "e", "(Ll6/h0;Ly6/p;Ll6/s;)Lp6/j;", "Lzt/h;", "a", "Lzt/h;", "networkClientLazy", "b", "cacheStrategyLazy", "Lv6/b;", "c", "Lv6/b;", "connectivityCheckerLazy", "coil-network-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC9960j.a<C7455h0> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC13940h<InterfaceC11659i> networkClientLazy;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC13940h<InterfaceC11652b> cacheStrategyLazy;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final C11989b<Context, InterfaceC11654d> connectivityCheckerLazy;

        /* JADX INFO: renamed from: u6.m$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14235a extends C7265k implements Function1<Context, InterfaceC11654d> {

            /* JADX INFO: renamed from: a */
            public static final C14235a f42722a = new C14235a();

            public C14235a() {
                super(1, C11656f.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final InterfaceC11654d invoke(Context context) {
                return C11656f.m45167a(context);
            }
        }

        public a(@NotNull Function0<? extends InterfaceC11659i> function0, @NotNull Function0<? extends InterfaceC11652b> function1, @NotNull Function1<? super Context, ? extends InterfaceC11654d> function2) {
            this.networkClientLazy = C13941i.m52686a(function0);
            this.cacheStrategyLazy = C13941i.m52686a(function1);
            this.connectivityCheckerLazy = C11990c.m46517a(function2);
        }

        /* JADX INFO: renamed from: d */
        public static final InterfaceC11652b m45192d() {
            return InterfaceC11652b.f42697b;
        }

        /* JADX INFO: renamed from: f */
        public static final InterfaceC9093a m45193f(InterfaceC7468s interfaceC7468s) {
            return interfaceC7468s.mo31124c();
        }

        /* JADX INFO: renamed from: g */
        private final boolean m45194g(C7455h0 data) {
            return Intrinsics.m30301c(data.getScheme(), "http") || Intrinsics.m30301c(data.getScheme(), "https");
        }

        @Override // p359p6.InterfaceC9960j.a
        @Nullable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InterfaceC9960j mo39766a(@NotNull C7455h0 data, @NotNull Options options, @NotNull final InterfaceC7468s imageLoader) {
            if (m45194g(data)) {
                return new C11663m(data.getData(), options, this.networkClientLazy, C13941i.m52686a(new Function0() { // from class: u6.k
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C11663m.a.m45193f(imageLoader);
                    }
                }), this.cacheStrategyLazy, this.connectivityCheckerLazy.m46516a(options.getContext()));
            }
            return null;
        }

        public /* synthetic */ a(Function0 function0, Function0 function1, Function1 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, (i10 & 2) != 0 ? new Function0() { // from class: u6.l
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11663m.a.m45192d();
                }
            } : function1, (i10 & 4) != 0 ? C14235a.f42722a : function2);
        }
    }
}
