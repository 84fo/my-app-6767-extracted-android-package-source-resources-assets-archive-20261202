package np;

import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.ErrorLog;
import com.withpersona.sdk2.inquiry.internal.network.C3264c;
import com.withpersona.sdk2.inquiry.internal.network.ErrorRequest;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p033bq.C1383b;
import p033bq.EnumC1382a;
import p140fu.C5447c;
import p485up.InterfaceC11868w;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: np.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J2\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m29992d2 = {"Lnp/i;", BuildConfig.FLAVOR, "Lup/w;", "inquiryService", "Lhn/w;", "moshi", "Lbq/b;", "logger", "Lav/p0;", "coroutineScope", "<init>", "(Lup/w;Lhn/w;Lbq/b;Lav/p0;)V", BuildConfig.FLAVOR, "sessionToken", "Lav/d2;", "i", "(Ljava/lang/String;)Lav/d2;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "errorInfo", "e", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)Lav/d2;", "h", "subsystem", "Lcom/withpersona/sdk2/inquiry/internal/network/ErrorRequest$a;", "errorType", "Lbq/a;", "level", BuildConfig.FLAVOR, "f", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/network/ErrorRequest$a;Lbq/a;Leu/b;)Ljava/lang/Object;", "a", "Lup/w;", "b", "Lhn/w;", "c", "Lbq/b;", "d", "Lav/p0;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8944i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11868w inquiryService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6249w moshi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C1383b logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: np.i$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.ErrorReportingManager$reportError$1", m26366f = "ErrorReportingManager.kt", m26367l = {37}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34126t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f34128v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InternalErrorInfo f34129w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InternalErrorInfo internalErrorInfo, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34128v = str;
            this.f34129w = internalErrorInfo;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8944i.this.new a(this.f34128v, this.f34129w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34126t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11868w interfaceC11868w = C8944i.this.inquiryService;
                String str = this.f34128v;
                ErrorRequest errorRequest = new ErrorRequest(C3264c.m17417a(this.f34129w), C8944i.this.moshi.m27071c(InternalErrorInfo.class).toJsonValue(this.f34129w));
                this.f34126t = 1;
                if (interfaceC11868w.m45943b(str, errorRequest, this) == objM24843e) {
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

    /* JADX INFO: renamed from: np.i$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.ErrorReportingManager", m26366f = "ErrorReportingManager.kt", m26367l = {61, 70}, m26368m = "reportError")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f34130A;

        /* JADX INFO: renamed from: t */
        public Object f34131t;

        /* JADX INFO: renamed from: u */
        public Object f34132u;

        /* JADX INFO: renamed from: v */
        public Object f34133v;

        /* JADX INFO: renamed from: w */
        public Object f34134w;

        /* JADX INFO: renamed from: x */
        public Object f34135x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f34136y;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34136y = obj;
            this.f34130A |= Integer.MIN_VALUE;
            return C8944i.this.m36647f(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: np.i$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.ErrorReportingManager$reportErrors$1", m26366f = "ErrorReportingManager.kt", m26367l = {47, 48, 49, 51}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34138t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f34140v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34140v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8944i.this.new c(this.f34140v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0075 A[PHI: r10
          0x0075: PHI (r10v3 np.i$c) = (r10v2 np.i$c), (r10v6 np.i$c) binds: [B:21:0x0072, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
        
            if (r14.m7589f(r13) == r0) goto L25;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            c cVar;
            C8944i c8944i;
            String str;
            ErrorRequest.EnumC3259a enumC3259a;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34138t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C8944i c8944i2 = C8944i.this;
                String str2 = this.f34140v;
                ErrorRequest.EnumC3259a enumC3259a2 = ErrorRequest.EnumC3259a.Nfc;
                this.f34138t = 1;
                cVar = this;
                if (C8944i.m36645g(c8944i2, str2, "com.withpersona.sdk2.inquiry.nfc", enumC3259a2, null, cVar, 8, null) != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
                cVar = this;
            } else {
                if (i10 == 2) {
                    C13947o.m52701b(obj);
                    cVar = this;
                    c8944i = C8944i.this;
                    str = cVar.f34140v;
                    enumC3259a = ErrorRequest.EnumC3259a.Other;
                    cVar.f34138t = 3;
                    if (C8944i.m36645g(c8944i, str, "com.withpersona.sdk2.inquiry.integrity", enumC3259a, null, cVar, 8, null) != objM24843e) {
                        C1383b c1383b = C8944i.this.logger;
                        cVar.f34138t = 4;
                    }
                    return objM24843e;
                }
                if (i10 == 3) {
                    C13947o.m52701b(obj);
                    cVar = this;
                    C1383b c1383b2 = C8944i.this.logger;
                    cVar.f34138t = 4;
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
            }
            return Unit.f28062a;
            C8944i c8944i3 = C8944i.this;
            String str3 = cVar.f34140v;
            ErrorRequest.EnumC3259a enumC3259a3 = ErrorRequest.EnumC3259a.Network;
            cVar.f34138t = 2;
            if (C8944i.m36645g(c8944i3, str3, NetworkUtilsKt.SUBSYSTEM, enumC3259a3, null, cVar, 8, null) != objM24843e) {
                c8944i = C8944i.this;
                str = cVar.f34140v;
                enumC3259a = ErrorRequest.EnumC3259a.Other;
                cVar.f34138t = 3;
                if (C8944i.m36645g(c8944i, str, "com.withpersona.sdk2.inquiry.integrity", enumC3259a, null, cVar, 8, null) != objM24843e) {
                    C1383b c1383b3 = C8944i.this.logger;
                    cVar.f34138t = 4;
                }
            }
            return objM24843e;
        }
    }

    /* JADX INFO: renamed from: np.i$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.ErrorReportingManager$reportSessionCancelled$1", m26366f = "ErrorReportingManager.kt", m26367l = {BacktraceMetrics.defaultTimeIntervalInMin}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34141t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f34143v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34143v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8944i.this.new d(this.f34143v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34141t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11868w interfaceC11868w = C8944i.this.inquiryService;
                String str = this.f34143v;
                this.f34141t = 1;
                if (interfaceC11868w.m45947f(str, this) == objM24843e) {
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

    public C8944i(@NotNull InterfaceC11868w inquiryService, @NotNull C6249w moshi, @NotNull C1383b logger, @NotNull InterfaceC1021p0 coroutineScope) {
        Intrinsics.checkNotNullParameter(inquiryService, "inquiryService");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.inquiryService = inquiryService;
        this.moshi = moshi;
        this.logger = logger;
        this.coroutineScope = coroutineScope;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m36645g(C8944i c8944i, String str, String str2, ErrorRequest.EnumC3259a enumC3259a, EnumC1382a enumC1382a, InterfaceC4681b interfaceC4681b, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            enumC1382a = EnumC1382a.Error;
        }
        return c8944i.m36647f(str, str2, enumC3259a, enumC1382a, interfaceC4681b);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final InterfaceC0965d2 m36646e(@NotNull String sessionToken, @NotNull InternalErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return C0997k.m5804d(this.coroutineScope, C0979g1.m5662b(), null, new a(sessionToken, errorInfo, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ca, code lost:
    
        if (r2.m45943b(r8, r4, r0) == r1) goto L29;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m36647f(String str, String str2, ErrorRequest.EnumC3259a enumC3259a, EnumC1382a enumC1382a, InterfaceC4681b<? super Unit> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f34130A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f34130A = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM7593j = bVar.f34136y;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f34130A;
        if (i11 == 0) {
            C13947o.m52701b(objM7593j);
            C1383b c1383b = this.logger;
            bVar.f34131t = str;
            bVar.f34132u = C6015l.m26378a(str2);
            bVar.f34133v = enumC3259a;
            bVar.f34134w = C6015l.m26378a(enumC1382a);
            bVar.f34130A = 1;
            objM7593j = c1383b.m7593j(str2, enumC1382a, bVar);
            if (objM7593j != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 == 1) {
            enumC1382a = (EnumC1382a) bVar.f34134w;
            enumC3259a = (ErrorRequest.EnumC3259a) bVar.f34133v;
            str2 = (String) bVar.f34132u;
            str = (String) bVar.f34131t;
            C13947o.m52701b(objM7593j);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM7593j);
        }
        return Unit.f28062a;
        String str3 = (String) objM7593j;
        if (str3 != null && !StringsKt.m30512p0(str3)) {
            InterfaceC11868w interfaceC11868w = this.inquiryService;
            ErrorRequest errorRequest = new ErrorRequest(enumC3259a, this.moshi.m27071c(ErrorLog.class).toJsonValue(new ErrorLog(str3)));
            bVar.f34131t = C6015l.m26378a(str);
            bVar.f34132u = C6015l.m26378a(str2);
            bVar.f34133v = C6015l.m26378a(enumC3259a);
            bVar.f34134w = C6015l.m26378a(enumC1382a);
            bVar.f34135x = C6015l.m26378a(str3);
            bVar.f34130A = 2;
        }
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final InterfaceC0965d2 m36648h(@NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        return C0997k.m5804d(this.coroutineScope, C0979g1.m5662b(), null, new c(sessionToken, null), 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final InterfaceC0965d2 m36649i(@NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        return C0997k.m5804d(this.coroutineScope, C0979g1.m5662b(), null, new d(sessionToken, null), 2, null);
    }
}
