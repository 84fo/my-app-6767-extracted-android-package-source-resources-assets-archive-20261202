package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.C3249h;
import com.withpersona.sdk2.inquiry.network.core.ErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.NetworkCallResult;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.network.dto.InquiryFieldMap;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import hn.C6249w;
import java.util.List;
import mv.AbstractC8399g0;
import mv.AbstractC8403i0;
import mv.C8389b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p427rp.C10788b;
import p427rp.EnumC10794h;
import p427rp.InterfaceC10787a;
import p445sw.C11157x;
import p485up.C11846a;
import p485up.C11847b;
import p485up.InquiryAttributes;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ,\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/d;", "Lrp/a;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;", "service", "Lhn/w;", "moshi", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", "staticTemplateSessionFactory", "<init>", "(Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;Lhn/w;Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;)V", "Lup/e;", "attributes", "Lzt/n;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "b", "(Lup/e;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "sessionToken", "Lmv/g0;", "body", "Lsw/x;", "a", "(Ljava/lang/String;Lmv/g0;Leu/b;)Ljava/lang/Object;", "c", BuildConfig.FLAVOR, "f", "()I", "Lrp/h;", "endpoint", "h", "(Ljava/lang/String;Lmv/g0;Lrp/h;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;", "g", "()Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;", "Lhn/w;", "getMoshi", "()Lhn/w;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", "getStaticTemplateSessionFactory", "()Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", "d", "I", "requestCount", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3241d implements InterfaceC10787a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FallbackModeService service;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6249w moshi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C3246i.a staticTemplateSessionFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int requestCount;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController", m26366f = "ApiController.kt", m26367l = {84, 120}, m26368m = "createSession-gIAlu-s")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f13648t;

        /* JADX INFO: renamed from: u */
        public Object f13649u;

        /* JADX INFO: renamed from: v */
        public Object f13650v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f13651w;

        /* JADX INFO: renamed from: y */
        public int f13653y;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13651w = obj;
            this.f13653y |= Integer.MIN_VALUE;
            Object objMo16985b = C3241d.this.mo16985b(null, this);
            return objMo16985b == C5447c.m24843e() ? objMo16985b : C13946n.m52690a(objMo16985b);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$StatusResponse;", "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$createSession$response$1", m26366f = "ApiController.kt", m26367l = {85}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<FallbackModeService.StatusResponse>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f13654t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InquiryAttributes f13655u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C3241d f13656v;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$b$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$StatusResponse;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$createSession$response$1$1", m26366f = "ApiController.kt", m26367l = {88}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<FallbackModeService.StatusResponse>>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f13657t;

            /* JADX INFO: renamed from: u */
            public int f13658u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InquiryAttributes f13659v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ C3241d f13660w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InquiryAttributes inquiryAttributes, C3241d c3241d, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f13659v = inquiryAttributes;
                this.f13660w = c3241d;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f13659v, this.f13660w, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                String str;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f13658u;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                String sessionToken = this.f13659v.getSessionToken();
                if (sessionToken == null || sessionToken.length() == 0) {
                    str = null;
                } else {
                    str = "Bearer " + C3249h.INSTANCE.m17047a(this.f13659v.getSessionToken());
                }
                FallbackModeService service = this.f13660w.getService();
                FallbackModeService.StatusRequest statusRequest = new FallbackModeService.StatusRequest(this.f13659v.getTemplateId());
                this.f13657t = C6015l.m26378a(str);
                this.f13658u = 1;
                Object objM16945c = service.m16945c(str, statusRequest, this);
                return objM16945c == objM24843e ? objM24843e : objM16945c;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<FallbackModeService.StatusResponse>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InquiryAttributes inquiryAttributes, C3241d c3241d, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f13655u = inquiryAttributes;
            this.f13656v = c3241d;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f13655u, this.f13656v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<FallbackModeService.StatusResponse>> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13654t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            a aVar = new a(this.f13655u, this.f13656v, null);
            this.f13654t = 1;
            Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
            return objEnqueueRetriableRequestWithRetry == objM24843e ? objM24843e : objEnqueueRetriableRequestWithRetry;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$SessionIdResponse;", "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$createSession$sessionIdResponse$1", m26366f = "ApiController.kt", m26367l = {121}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<FallbackModeService.SessionIdResponse>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f13661t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InquiryAttributes f13663v;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$SessionIdResponse;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$createSession$sessionIdResponse$1$1", m26366f = "ApiController.kt", m26367l = {122}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<FallbackModeService.SessionIdResponse>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f13664t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C3241d f13665u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InquiryAttributes f13666v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3241d c3241d, InquiryAttributes inquiryAttributes, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f13665u = c3241d;
                this.f13666v = inquiryAttributes;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f13665u, this.f13666v, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f13664t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                FallbackModeService service = this.f13665u.getService();
                FallbackModeService.SessionIdRequest sessionIdRequest = new FallbackModeService.SessionIdRequest(this.f13666v.getTemplateId(), this.f13666v.getTemplateVersion(), this.f13666v.getInquiryId(), this.f13666v.getReferenceId(), this.f13666v.getAccountId(), C11847b.m45875a(this.f13666v.getEnvironment()), this.f13666v.getEnvironmentId(), this.f13666v.m45883d() != null ? new InquiryFieldMap(C11846a.m45868t(this.f13666v.m45883d())) : null, this.f13666v.getThemeSetId());
                this.f13664t = 1;
                Object objM16944b = service.m16944b(sessionIdRequest, this);
                return objM16944b == objM24843e ? objM24843e : objM16944b;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<FallbackModeService.SessionIdResponse>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InquiryAttributes inquiryAttributes, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f13663v = inquiryAttributes;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C3241d.this.new c(this.f13663v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<FallbackModeService.SessionIdResponse>> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13661t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            a aVar = new a(C3241d.this, this.f13663v, null);
            this.f13661t = 1;
            Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
            return objEnqueueRetriableRequestWithRetry == objM24843e ? objM24843e : objEnqueueRetriableRequestWithRetry;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController", m26366f = "ApiController.kt", m26367l = {175, 210}, m26368m = "transition")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f13667A;

        /* JADX INFO: renamed from: t */
        public Object f13668t;

        /* JADX INFO: renamed from: u */
        public Object f13669u;

        /* JADX INFO: renamed from: v */
        public Object f13670v;

        /* JADX INFO: renamed from: w */
        public Object f13671w;

        /* JADX INFO: renamed from: x */
        public Object f13672x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f13673y;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13673y = obj;
            this.f13667A |= Integer.MIN_VALUE;
            return C3241d.this.m16989h(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$e */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$UploadUrlResponse;", "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$transition$result$1", m26366f = "ApiController.kt", m26367l = {176}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<FallbackModeService.UploadUrlResponse>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f13675t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f13677v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ EnumC10794h f13678w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AbstractC8399g0 f13679x;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$e$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService$UploadUrlResponse;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$transition$result$1$1", m26366f = "ApiController.kt", m26367l = {177}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<FallbackModeService.UploadUrlResponse>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f13680t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C3241d f13681u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f13682v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ EnumC10794h f13683w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ AbstractC8399g0 f13684x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3241d c3241d, String str, EnumC10794h enumC10794h, AbstractC8399g0 abstractC8399g0, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f13681u = c3241d;
                this.f13682v = str;
                this.f13683w = enumC10794h;
                this.f13684x = abstractC8399g0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f13681u, this.f13682v, this.f13683w, this.f13684x, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                String mediaType;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f13680t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                FallbackModeService service = this.f13681u.getService();
                String str = this.f13682v;
                EnumC10794h enumC10794h = this.f13683w;
                int iM16987f = this.f13681u.m16987f();
                long jMo34225a = this.f13684x.mo34225a();
                C8389b0 f31932c = this.f13684x.getF31932c();
                if (f31932c == null || (mediaType = f31932c.getMediaType()) == null) {
                    mediaType = "application/json";
                }
                FallbackModeService.UploadUrlRequest uploadUrlRequest = new FallbackModeService.UploadUrlRequest(jMo34225a, mediaType);
                this.f13680t = 1;
                Object objM16943a = service.m16943a(str, enumC10794h, iM16987f, uploadUrlRequest, this);
                return objM16943a == objM24843e ? objM24843e : objM16943a;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<FallbackModeService.UploadUrlResponse>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, EnumC10794h enumC10794h, AbstractC8399g0 abstractC8399g0, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f13677v = str;
            this.f13678w = enumC10794h;
            this.f13679x = abstractC8399g0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C3241d.this.new e(this.f13677v, this.f13678w, this.f13679x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<FallbackModeService.UploadUrlResponse>> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13675t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            a aVar = new a(C3241d.this, this.f13677v, this.f13678w, this.f13679x, null);
            this.f13675t = 1;
            Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
            return objEnqueueRetriableRequestWithRetry == objM24843e ? objM24843e : objEnqueueRetriableRequestWithRetry;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$f */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$transition$uploadResult$1", m26366f = "ApiController.kt", m26367l = {211}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<Object>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f13685t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f13687v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC8399g0 f13688w;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.d$f$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", BuildConfig.FLAVOR, "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeApiController$transition$uploadResult$1$1", m26366f = "ApiController.kt", m26367l = {212}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<Object>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f13689t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C3241d f13690u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f13691v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ AbstractC8399g0 f13692w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3241d c3241d, String str, AbstractC8399g0 abstractC8399g0, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f13690u = c3241d;
                this.f13691v = str;
                this.f13692w = abstractC8399g0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f13690u, this.f13691v, this.f13692w, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f13689t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                FallbackModeService service = this.f13690u.getService();
                String str = this.f13691v;
                AbstractC8399g0 abstractC8399g0 = this.f13692w;
                this.f13689t = 1;
                Object objM16946d = service.m16946d(str, abstractC8399g0, this);
                return objM16946d == objM24843e ? objM24843e : objM16946d;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<Object>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, AbstractC8399g0 abstractC8399g0, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f13687v = str;
            this.f13688w = abstractC8399g0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C3241d.this.new f(this.f13687v, this.f13688w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<Object>> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13685t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            a aVar = new a(C3241d.this, this.f13687v, this.f13688w, null);
            this.f13685t = 1;
            Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
            return objEnqueueRetriableRequestWithRetry == objM24843e ? objM24843e : objEnqueueRetriableRequestWithRetry;
        }
    }

    public C3241d(@NotNull FallbackModeService service, @NotNull C6249w moshi, @NotNull C3246i.a staticTemplateSessionFactory) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        Intrinsics.checkNotNullParameter(staticTemplateSessionFactory, "staticTemplateSessionFactory");
        this.service = service;
        this.moshi = moshi;
        this.staticTemplateSessionFactory = staticTemplateSessionFactory;
    }

    @Override // p427rp.InterfaceC10787a
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo16984a(@NotNull String str, @NotNull AbstractC8399g0 abstractC8399g0, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b) {
        return m16989h(str, abstractC8399g0, EnumC10794h.Transition, interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0111  */
    /* JADX WARN: Code duplicated, block: B:65:0x0115  */
    /* JADX WARN: Code duplicated, block: B:67:0x011f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0125  */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p427rp.InterfaceC10787a
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo16985b(@NotNull InquiryAttributes inquiryAttributes, @NotNull InterfaceC4681b<? super C13946n<C3246i>> interfaceC4681b) {
        a aVar;
        String sessionToken;
        List<NextStep> list;
        FallbackModeService.StaticTemplate staticInquiryTemplate;
        NetworkCallResult networkCallResult;
        FallbackModeService.SessionIdResponse sessionIdResponse;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f13653y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13653y = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object objM5707g = aVar.f13651w;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f13653y;
        String token = null;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            String templateId = inquiryAttributes.getTemplateId();
            if ((templateId == null || templateId.length() == 0) && ((sessionToken = inquiryAttributes.getSessionToken()) == null || sessionToken.length() == 0)) {
                C13946n.Companion companion = C13946n.INSTANCE;
                return C13946n.m52691b(C13947o.m52700a(new C10788b("Expected templateId or session token to be non-null")));
            }
            AbstractC1003l0 abstractC1003l0M5661a = C0979g1.m5661a();
            b bVar = new b(inquiryAttributes, this, null);
            aVar.f13648t = inquiryAttributes;
            aVar.f13653y = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5661a, bVar, aVar);
            if (objM5707g != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 == 1) {
            inquiryAttributes = (InquiryAttributes) aVar.f13648t;
            C13947o.m52701b(objM5707g);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) aVar.f13650v;
            C13947o.m52701b(objM5707g);
        }
        networkCallResult = (NetworkCallResult) objM5707g;
        if (!(networkCallResult instanceof NetworkCallResult.Failure)) {
            if (networkCallResult instanceof NetworkCallResult.Success) {
                throw new C13944l();
            }
            sessionIdResponse = (FallbackModeService.SessionIdResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
            if (sessionIdResponse != null) {
                token = sessionIdResponse.getToken();
            }
        }
        if (token == null) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new C10788b("Failed to create session")));
        }
        C13946n.Companion companion3 = C13946n.INSTANCE;
        return C13946n.m52691b(this.staticTemplateSessionFactory.mo17010a(list, token));
        NetworkCallResult networkCallResult2 = (NetworkCallResult) objM5707g;
        if (networkCallResult2 instanceof NetworkCallResult.Failure) {
            C13946n.Companion companion4 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new C10788b("Failed to check status")));
        }
        if (!(networkCallResult2 instanceof NetworkCallResult.Success)) {
            throw new C13944l();
        }
        FallbackModeService.StatusResponse statusResponse = (FallbackModeService.StatusResponse) ((NetworkCallResult.Success) networkCallResult2).getResponse();
        List<NextStep> listM16957a = (statusResponse == null || (staticInquiryTemplate = statusResponse.getStaticInquiryTemplate()) == null) ? null : staticInquiryTemplate.m16957a();
        if (listM16957a == null || listM16957a.isEmpty()) {
            C13946n.Companion companion5 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new C10788b("Expected steps to contain at least one step")));
        }
        if (inquiryAttributes.getSessionToken() != null) {
            String strM17047a = C3249h.INSTANCE.m17047a(inquiryAttributes.getSessionToken());
            if (strM17047a == null) {
                strM17047a = inquiryAttributes.getSessionToken();
            }
            C13946n.Companion companion6 = C13946n.INSTANCE;
            return C13946n.m52691b(this.staticTemplateSessionFactory.mo17010a(listM16957a, strM17047a));
        }
        String templateId2 = inquiryAttributes.getTemplateId();
        if (templateId2 == null || templateId2.length() == 0) {
            C13946n.Companion companion7 = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new C10788b("Template ID is required to create a fallback session without an existing session token")));
        }
        AbstractC1003l0 abstractC1003l0M5661a2 = C0979g1.m5661a();
        c cVar = new c(inquiryAttributes, null);
        aVar.f13648t = C6015l.m26378a(inquiryAttributes);
        aVar.f13649u = C6015l.m26378a(networkCallResult2);
        aVar.f13650v = listM16957a;
        aVar.f13653y = 2;
        objM5707g = C0987i.m5707g(abstractC1003l0M5661a2, cVar, aVar);
        if (objM5707g != objM24843e) {
            list = listM16957a;
            networkCallResult = (NetworkCallResult) objM5707g;
            if (!(networkCallResult instanceof NetworkCallResult.Failure)) {
                if (networkCallResult instanceof NetworkCallResult.Success) {
                    throw new C13944l();
                }
                sessionIdResponse = (FallbackModeService.SessionIdResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
                if (sessionIdResponse != null) {
                    token = sessionIdResponse.getToken();
                }
            }
            if (token == null) {
                C13946n.Companion companion8 = C13946n.INSTANCE;
                return C13946n.m52691b(C13947o.m52700a(new C10788b("Failed to create session")));
            }
            C13946n.Companion companion9 = C13946n.INSTANCE;
            return C13946n.m52691b(this.staticTemplateSessionFactory.mo17010a(list, token));
        }
        return objM24843e;
    }

    @Override // p427rp.InterfaceC10787a
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo16986c(@NotNull String str, @NotNull AbstractC8399g0 abstractC8399g0, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b) {
        return m16989h(str, abstractC8399g0, EnumC10794h.TransitionBack, interfaceC4681b);
    }

    /* JADX INFO: renamed from: f */
    public final int m16987f() {
        int i10 = this.requestCount + 1;
        this.requestCount = i10;
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final FallbackModeService getService() {
        return this.service;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0136, code lost:
    
        if (r0 == r7) goto L36;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16989h(String str, AbstractC8399g0 abstractC8399g0, EnumC10794h enumC10794h, InterfaceC4681b<? super C11157x<?>> interfaceC4681b) {
        d dVar;
        EnumC10794h enumC10794h2;
        AbstractC8399g0 abstractC8399g1;
        String str2;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f13667A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f13667A = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        d dVar2 = dVar;
        Object objM5707g = dVar2.f13673y;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar2.f13667A;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5661a = C0979g1.m5661a();
            e eVar = new e(str, enumC10794h, abstractC8399g0, null);
            dVar2.f13668t = C6015l.m26378a(str);
            dVar2.f13669u = abstractC8399g0;
            dVar2.f13670v = C6015l.m26378a(enumC10794h);
            dVar2.f13667A = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5661a, eVar, dVar2);
            if (objM5707g != objM24843e) {
                enumC10794h2 = enumC10794h;
                abstractC8399g1 = abstractC8399g0;
                str2 = str;
            }
            return objM24843e;
        }
        if (i11 == 1) {
            enumC10794h2 = (EnumC10794h) dVar2.f13670v;
            abstractC8399g1 = (AbstractC8399g0) dVar2.f13669u;
            str2 = (String) dVar2.f13668t;
            C13947o.m52701b(objM5707g);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        NetworkCallResult networkCallResult = (NetworkCallResult) objM5707g;
        if (!(networkCallResult instanceof NetworkCallResult.Failure)) {
            if (!(networkCallResult instanceof NetworkCallResult.Success)) {
                throw new C13944l();
            }
            C11157x c11157xM43921i = C11157x.m43921i(null);
            Intrinsics.checkNotNull(c11157xM43921i);
            return c11157xM43921i;
        }
        AbstractC8403i0.Companion companion = AbstractC8403i0.INSTANCE;
        String json = this.moshi.m27071c(ErrorResponse.class).toJson(ErrorResponse.Companion.create("Fallback mode API error."));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C11157x c11157xM43919c = C11157x.m43919c(0, companion.m34488c(json, C8389b0.INSTANCE.m34189a("application/json")));
        Intrinsics.checkNotNull(c11157xM43919c);
        return c11157xM43919c;
        NetworkCallResult networkCallResult2 = (NetworkCallResult) objM5707g;
        if (networkCallResult2 instanceof NetworkCallResult.Failure) {
            AbstractC8403i0.Companion companion2 = AbstractC8403i0.INSTANCE;
            String json2 = this.moshi.m27071c(ErrorResponse.class).toJson(ErrorResponse.Companion.create("Fallback mode API error."));
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            C11157x c11157xM43919c2 = C11157x.m43919c(0, companion2.m34488c(json2, C8389b0.INSTANCE.m34189a("application/json")));
            Intrinsics.checkNotNullExpressionValue(c11157xM43919c2, "error(...)");
            return c11157xM43919c2;
        }
        if (!(networkCallResult2 instanceof NetworkCallResult.Success)) {
            throw new C13944l();
        }
        FallbackModeService.UploadUrlResponse uploadUrlResponse = (FallbackModeService.UploadUrlResponse) ((NetworkCallResult.Success) networkCallResult2).getResponse();
        String location = uploadUrlResponse != null ? uploadUrlResponse.getLocation() : null;
        if (location == null) {
            AbstractC8403i0.Companion companion3 = AbstractC8403i0.INSTANCE;
            String json3 = this.moshi.m27071c(ErrorResponse.class).toJson(ErrorResponse.Companion.create("Fallback mode API error."));
            Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
            C11157x c11157xM43919c3 = C11157x.m43919c(0, companion3.m34488c(json3, C8389b0.INSTANCE.m34189a("application/json")));
            Intrinsics.checkNotNullExpressionValue(c11157xM43919c3, "error(...)");
            return c11157xM43919c3;
        }
        AbstractC1003l0 abstractC1003l0M5661a2 = C0979g1.m5661a();
        f fVar = new f(location, abstractC8399g1, null);
        dVar2.f13668t = C6015l.m26378a(str2);
        dVar2.f13669u = C6015l.m26378a(abstractC8399g1);
        dVar2.f13670v = C6015l.m26378a(enumC10794h2);
        dVar2.f13671w = C6015l.m26378a(networkCallResult2);
        dVar2.f13672x = C6015l.m26378a(location);
        dVar2.f13667A = 2;
        objM5707g = C0987i.m5707g(abstractC1003l0M5661a2, fVar, dVar2);
    }
}
