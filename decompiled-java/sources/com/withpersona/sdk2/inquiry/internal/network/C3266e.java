package com.withpersona.sdk2.inquiry.internal.network;

import android.content.Context;
import android.location.Location;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.FallbackMode;
import com.withpersona.sdk2.inquiry.internal.fallbackmode.C3246i;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.network.dto.CheckInquiryResponse;
import com.withpersona.sdk2.inquiry.network.dto.Included;
import com.withpersona.sdk2.inquiry.network.dto.InquirySessionData;
import com.withpersona.sdk2.inquiry.network.dto.InquirySessionDataWrapper;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.Relationship;
import com.withpersona.sdk2.inquiry.network.dto.RelationshipData;
import com.withpersona.sdk2.inquiry.network.dto.Relationships;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import hr.C6295d;
import hr.C6297f;
import hr.EnumC6292a;
import hr.EnumC6294c;
import hr.GpsData;
import hr.InquirySessionConfig;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mo.DeviceMetrics;
import mo.EnumC8144n;
import mo.InterfaceC8127a;
import mv.AbstractC8403i0;
import np.EnumC8942h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1061z0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p253kq.C7334c;
import p278lo.C7647c;
import p278lo.ThreatEventState;
import p427rp.C10795i;
import p443sp.C11071a;
import p445sw.C11157x;
import p485up.C11846a;
import p485up.C11847b;
import p485up.C11848c;
import p485up.InquiryAttributes;
import p485up.InterfaceC11868w;
import p485up.InterfaceC11870y;
import p571xq.C12919b0;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\"\u0010#J\u0018\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b&\u0010#J \u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0086@¢\u0006\u0004\b+\u0010,J \u0010/\u001a\u00020*2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010.\u001a\u00020-H\u0086@¢\u0006\u0004\b/\u00100J:\u00104\u001a\u0002032\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\b\u00102\u001a\u0004\u0018\u00010\u0019H\u0080@¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0000¢\u0006\u0004\b9\u0010:J \u0010<\u001a\u00020;2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0082@¢\u0006\u0004\b<\u0010,J\"\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0082@¢\u0006\u0004\b>\u0010,J6\u0010D\u001a\u0004\u0018\u00010=2\"\u0010C\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0A0@\u0012\u0006\u0012\u0004\u0018\u00010\u00010?H\u0082@¢\u0006\u0004\bD\u0010EJ:\u0010F\u001a\u0002032\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\b\u00102\u001a\u0004\u0018\u00010\u0019H\u0082@¢\u0006\u0004\bF\u00105J \u0010G\u001a\u0002032\u0006\u0010'\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u0019H\u0082@¢\u0006\u0004\bG\u0010HJ\u0019\u0010K\u001a\u0004\u0018\u00010\u001b2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010[¨\u0006\\"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/e;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lup/w;", "service", "Lup/y;", "relayService", "Lrp/i;", "fallbackModeManager", "Lkq/c;", "sandboxFlags", "Lmo/a;", "deviceIdProvider", "Lsp/a;", "playIntegrityHelper", BuildConfig.FLAVOR, "redactAppIdentifyingInformation", "<init>", "(Landroid/content/Context;Lup/w;Lup/y;Lrp/i;Lkq/c;Lmo/a;Lsp/a;Z)V", "Lup/e;", "attributes", "Lcom/withpersona/sdk2/inquiry/internal/network/a;", "h", "(Lup/e;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "inquiryId", "Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionDataWrapper;", "inquirySessionDataWrapper", "Lcom/withpersona/sdk2/inquiry/internal/network/b;", "i", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionDataWrapper;Leu/b;)Ljava/lang/Object;", "oneTimeLinkCode", "Lcom/withpersona/sdk2/inquiry/internal/network/d;", "k", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "relaySessionToken", "Lcom/withpersona/sdk2/inquiry/internal/network/g;", "m", "sessionToken", "Lhr/g;", "inquirySessionConfig", "Lcom/withpersona/sdk2/inquiry/internal/network/i;", "r", "(Ljava/lang/String;Lhr/g;Leu/b;)Ljava/lang/Object;", "Lmo/c;", "metrics", "s", "(Ljava/lang/String;Lmo/c;Leu/b;)Ljava/lang/Object;", "fromStep", "trackingEventsUrl", "Lcom/withpersona/sdk2/inquiry/internal/network/h;", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lhr/g;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionData;", "inquirySessionData", BuildConfig.FLAVOR, "q", "(Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionData;)V", "Lcom/withpersona/sdk2/inquiry/internal/network/j;", "u", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "t", "Lkotlin/Function1;", "Leu/b;", "Lsw/x;", "Lmv/i0;", "inquiryCall", "l", "(Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "o", "n", "(Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/network/dto/CheckInquiryResponse;", "checkInquiryResponse", "j", "(Lcom/withpersona/sdk2/inquiry/network/dto/CheckInquiryResponse;)Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionDataWrapper;", "a", "Landroid/content/Context;", "b", "Lup/w;", "c", "Lup/y;", "d", "Lrp/i;", "e", "Lkq/c;", "f", "Lmo/a;", "g", "Lsp/a;", "Z", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3266e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11868w service;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11870y relayService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C10795i fallbackModeManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C7334c sandboxFlags;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8127a deviceIdProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C11071a playIntegrityHelper;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean redactAppIdentifyingInformation;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {Barcode.FORMAT_EAN_8, 80}, m26368m = "createInquiry")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14139t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f14140u;

        /* JADX INFO: renamed from: w */
        public int f14142w;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14140u = obj;
            this.f14142w |= Integer.MIN_VALUE;
            return C3266e.this.m17430h(null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {138}, m26368m = "createInquirySession")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14143t;

        /* JADX INFO: renamed from: u */
        public Object f14144u;

        /* JADX INFO: renamed from: v */
        public Object f14145v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f14146w;

        /* JADX INFO: renamed from: y */
        public int f14148y;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14146w = obj;
            this.f14148y |= Integer.MIN_VALUE;
            return C3266e.this.m17431i(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {162}, m26368m = "exchangeOneTimeLinkCode")
    public static final class c extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14149t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f14150u;

        /* JADX INFO: renamed from: w */
        public int f14152w;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14150u = obj;
            this.f14152w |= Integer.MIN_VALUE;
            return C3266e.this.m17433k(null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {397}, m26368m = "makeInquiryCallWithRetry")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14153t;

        /* JADX INFO: renamed from: u */
        public Object f14154u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f14155v;

        /* JADX INFO: renamed from: x */
        public int f14157x;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14155v = obj;
            this.f14157x |= Integer.MIN_VALUE;
            return C3266e.this.m17434l(null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "attempt", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper$makeInquiryCallWithRetry$2", m26366f = "InquiryApiHelper.kt", m26367l = {399, 403}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<Integer, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f14158t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ int f14159u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function1<InterfaceC4681b<? super C11157x<AbstractC8403i0>>, Object> f14160v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C7250c0<InternalErrorInfo> f14161w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> function1, C7250c0<InternalErrorInfo> c7250c0, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f14160v = function1;
            this.f14161w = c7250c0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = new e(this.f14160v, this.f14161w, interfaceC4681b);
            eVar.f14159u = ((Number) obj).intValue();
            return eVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return m17444m(num.intValue(), interfaceC4681b);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        
            if (r13 == r1) goto L20;
         */
        /* JADX WARN: Type inference failed for: r13v11, types: [T, com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo$NetworkErrorInfo] */
        /* JADX WARN: Type inference failed for: r5v0, types: [T, com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo$NetworkErrorInfo] */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i10 = this.f14159u;
            Object objM24843e = C5447c.m24843e();
            int i11 = this.f14158t;
            try {
                if (i11 == 0) {
                    C13947o.m52701b(obj);
                    if (i10 > 0) {
                        this.f14159u = i10;
                        this.f14158t = 1;
                        if (C1061z0.m5964b(1000L, this) != objM24843e) {
                        }
                    }
                    return objM24843e;
                }
                if (i11 == 1) {
                    C13947o.m52701b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                C11157x c11157x = (C11157x) obj;
                if (c11157x.m43927g()) {
                    this.f14161w.f28156a = null;
                    return C6005b.m26361a(false);
                }
                ?? errorInfo = NetworkUtilsKt.toErrorInfo(c11157x);
                this.f14161w.f28156a = errorInfo;
                return C6005b.m26361a(errorInfo.isRecoverable());
                Function1<InterfaceC4681b<? super C11157x<AbstractC8403i0>>, Object> function1 = this.f14160v;
                this.f14159u = i10;
                this.f14158t = 2;
                obj = function1.invoke(this);
            } catch (IOException e10) {
                this.f14161w.f28156a = new InternalErrorInfo.NetworkErrorInfo(0, e10.getMessage(), true, null, 8, null);
                return C6005b.m26361a(true);
            }
        }

        /* JADX INFO: renamed from: m */
        public final Object m17444m(int i10, InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((e) create(Integer.valueOf(i10), interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {211}, m26368m = "redeemRelaySession")
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14162t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f14163u;

        /* JADX INFO: renamed from: w */
        public int f14165w;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14163u = obj;
            this.f14165w |= Integer.MIN_VALUE;
            return C3266e.this.m17435m(null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {465}, m26368m = "runFallbackTransitionBack")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14166t;

        /* JADX INFO: renamed from: u */
        public Object f14167u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f14168v;

        /* JADX INFO: renamed from: x */
        public int f14170x;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14168v = obj;
            this.f14170x |= Integer.MIN_VALUE;
            return C3266e.this.m17436n(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {435}, m26368m = "runTransitionBack")
    public static final class h extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f14171A;

        /* JADX INFO: renamed from: t */
        public Object f14172t;

        /* JADX INFO: renamed from: u */
        public Object f14173u;

        /* JADX INFO: renamed from: v */
        public Object f14174v;

        /* JADX INFO: renamed from: w */
        public Object f14175w;

        /* JADX INFO: renamed from: x */
        public Object f14176x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f14177y;

        public h(InterfaceC4681b<? super h> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14177y = obj;
            this.f14171A |= Integer.MIN_VALUE;
            return C3266e.this.m17437o(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$i */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {243, 251}, m26368m = "updateInquiry")
    public static final class i extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14179t;

        /* JADX INFO: renamed from: u */
        public Object f14180u;

        /* JADX INFO: renamed from: v */
        public Object f14181v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f14182w;

        /* JADX INFO: renamed from: y */
        public int f14184y;

        public i(InterfaceC4681b<? super i> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14182w = obj;
            this.f14184y |= Integer.MIN_VALUE;
            return C3266e.this.m17440r(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$j */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {269}, m26368m = "updateInquiryDeviceMetrics")
    public static final class j extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14185t;

        /* JADX INFO: renamed from: u */
        public Object f14186u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f14187v;

        /* JADX INFO: renamed from: x */
        public int f14189x;

        public j(InterfaceC4681b<? super j> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14187v = obj;
            this.f14189x |= Integer.MIN_VALUE;
            return C3266e.this.m17441s(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$k */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lmv/i0;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper$updateInquiryDeviceMetrics$updateInquiryError$1", m26366f = "InquiryApiHelper.kt", m26367l = {270}, m26368m = "invokeSuspend")
    public static final class k extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<AbstractC8403i0>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f14190t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f14192v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ DeviceMetrics f14193w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, DeviceMetrics deviceMetrics, InterfaceC4681b<? super k> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f14192v = str;
            this.f14193w = deviceMetrics;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C3266e.this.new k(this.f14192v, this.f14193w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f14190t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC11868w interfaceC11868w = C3266e.this.service;
            String str = this.f14192v;
            UpdateInquirySessionRequest.Companion companion = UpdateInquirySessionRequest.INSTANCE;
            Long timeSinceBootMs = this.f14193w.getTimeSinceBootMs();
            Long totalMemoryBytes = this.f14193w.getTotalMemoryBytes();
            Long availableStorageBytes = this.f14193w.getAvailableStorageBytes();
            EnumC8144n phoneCallStatus = this.f14193w.getPhoneCallStatus();
            UpdateInquirySessionRequest updateInquirySessionRequestM17389a = companion.m17389a(timeSinceBootMs, totalMemoryBytes, availableStorageBytes, phoneCallStatus != null ? phoneCallStatus.getSerializedValue() : null);
            this.f14190t = 1;
            Object objM45946e = interfaceC11868w.m45946e(str, updateInquirySessionRequestM17389a, this);
            return objM45946e == objM24843e ? objM24843e : objM45946e;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super C11157x<AbstractC8403i0>> interfaceC4681b) {
            return ((k) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$l */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {362, 367, 373}, m26368m = "updateInquiryInternal")
    public static final class l extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14194t;

        /* JADX INFO: renamed from: u */
        public Object f14195u;

        /* JADX INFO: renamed from: v */
        public Object f14196v;

        /* JADX INFO: renamed from: w */
        public Object f14197w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f14198x;

        /* JADX INFO: renamed from: z */
        public int f14200z;

        public l(InterfaceC4681b<? super l> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14198x = obj;
            this.f14200z |= Integer.MIN_VALUE;
            return C3266e.this.m17442t(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$m */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lmv/i0;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper$updateInquiryInternal$updateInquiryError$1", m26366f = "InquiryApiHelper.kt", m26367l = {374}, m26368m = "invokeSuspend")
    public static final class m extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<AbstractC8403i0>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f14201t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f14203v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ GpsData f14204w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ ThreatEventState f14205x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, GpsData gpsData, ThreatEventState threatEventState, InterfaceC4681b<? super m> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f14203v = str;
            this.f14204w = gpsData;
            this.f14205x = threatEventState;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C3266e.this.new m(this.f14203v, this.f14204w, this.f14205x, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Map<String, ThreatEventState.EventMetadata> mapM31635b;
            EnumC6294c precision;
            Location location;
            Location location2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f14201t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC11868w interfaceC11868w = C3266e.this.service;
            String str = this.f14203v;
            UpdateInquirySessionRequest.Companion companion = UpdateInquirySessionRequest.INSTANCE;
            GpsData gpsData = this.f14204w;
            ArrayList arrayList = null;
            Double dM26362b = (gpsData == null || (location2 = gpsData.getLocation()) == null) ? null : C6005b.m26362b(location2.getLatitude());
            GpsData gpsData2 = this.f14204w;
            Double dM26362b2 = (gpsData2 == null || (location = gpsData2.getLocation()) == null) ? null : C6005b.m26362b(location.getLongitude());
            GpsData gpsData3 = this.f14204w;
            String strM27209a = (gpsData3 == null || (precision = gpsData3.getPrecision()) == null) ? null : C6295d.m27209a(precision);
            ThreatEventState threatEventState = this.f14205x;
            if (threatEventState != null && (mapM31635b = threatEventState.m31635b()) != null) {
                arrayList = new ArrayList(mapM31635b.size());
                for (Map.Entry<String, ThreatEventState.EventMetadata> entry : mapM31635b.entrySet()) {
                    String key = entry.getKey();
                    String timestamp = entry.getValue().getTimestamp();
                    String str2 = BuildConfig.FLAVOR;
                    if (timestamp == null) {
                        timestamp = BuildConfig.FLAVOR;
                    }
                    String reasonData = entry.getValue().getReasonData();
                    if (reasonData != null) {
                        str2 = reasonData;
                    }
                    arrayList.add(new UpdateInquirySessionRequest.AppdomeThreatEvent(key, timestamp, str2));
                }
            }
            UpdateInquirySessionRequest updateInquirySessionRequestM17391d = companion.m17391d(dM26362b2, dM26362b, strM27209a, arrayList);
            this.f14201t = 1;
            Object objM45946e = interfaceC11868w.m45946e(str, updateInquirySessionRequestM17391d, this);
            return objM45946e == objM24843e ? objM24843e : objM45946e;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super C11157x<AbstractC8403i0>> interfaceC4681b) {
            return ((m) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$n */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper", m26366f = "InquiryApiHelper.kt", m26367l = {332, 335, 349}, m26368m = "verifyDeviceIntegrity")
    public static final class n extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f14206t;

        /* JADX INFO: renamed from: u */
        public Object f14207u;

        /* JADX INFO: renamed from: v */
        public Object f14208v;

        /* JADX INFO: renamed from: w */
        public Object f14209w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f14210x;

        /* JADX INFO: renamed from: z */
        public int f14212z;

        public n(InterfaceC4681b<? super n> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14210x = obj;
            this.f14212z |= Integer.MIN_VALUE;
            return C3266e.this.m17443u(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.e$o */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lmv/i0;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.network.InquiryApiHelper$verifyDeviceIntegrity$verifyDeviceIntegrityError$1", m26366f = "InquiryApiHelper.kt", m26367l = {336}, m26368m = "invokeSuspend")
    public static final class o extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<AbstractC8403i0>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f14213t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f14215v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f14216w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, String str2, InterfaceC4681b<? super o> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f14215v = str;
            this.f14216w = str2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C3266e.this.new o(this.f14215v, this.f14216w, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f14213t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC11868w interfaceC11868w = C3266e.this.service;
            String str = this.f14215v;
            VerifyDeviceIntegrityRequest verifyDeviceIntegrityRequest = new VerifyDeviceIntegrityRequest(new VerifyDeviceIntegrityRequest.Meta(C3266e.this.applicationContext.getPackageName(), this.f14216w));
            this.f14213t = 1;
            Object objM45942a = interfaceC11868w.m45942a(str, verifyDeviceIntegrityRequest, this);
            return objM45942a == objM24843e ? objM24843e : objM45942a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super C11157x<AbstractC8403i0>> interfaceC4681b) {
            return ((o) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C3266e(@NotNull Context applicationContext, @NotNull InterfaceC11868w service, @NotNull InterfaceC11870y relayService, @NotNull C10795i fallbackModeManager, @NotNull C7334c sandboxFlags, @NotNull InterfaceC8127a deviceIdProvider, @NotNull C11071a playIntegrityHelper, boolean z10) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(relayService, "relayService");
        Intrinsics.checkNotNullParameter(fallbackModeManager, "fallbackModeManager");
        Intrinsics.checkNotNullParameter(sandboxFlags, "sandboxFlags");
        Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(playIntegrityHelper, "playIntegrityHelper");
        this.applicationContext = applicationContext;
        this.service = service;
        this.relayService = relayService;
        this.fallbackModeManager = fallbackModeManager;
        this.sandboxFlags = sandboxFlags;
        this.deviceIdProvider = deviceIdProvider;
        this.playIntegrityHelper = playIntegrityHelper;
        this.redactAppIdentifyingInformation = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a7, code lost:
    
        if (r0 == r3) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012f, code lost:
    
        if (r0 == r3) goto L54;
     */
    @Nullable
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17430h(@NotNull InquiryAttributes inquiryAttributes, @NotNull InterfaceC4681b<? super AbstractC3262a> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f14142w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f14142w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object objM45944c = aVar.f14140u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f14142w;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM45944c);
                if (inquiryAttributes.getTemplateId() != null && !C7318x.m30637T(inquiryAttributes.getTemplateId(), "itmpl_", false, 2, null)) {
                    return new AbstractC3262a.Error("The SDK needs a template ID that starts with `itmpl_`. If your template ID starts with `tmpl_`, you should use version v1.x of the Persona Android SDK. https://docs.withpersona.com/docs/mobile-sdks-v1", new InternalErrorInfo.IntegrationErrorInfo("Invalid template format: " + inquiryAttributes.getTemplateId()));
                }
                if (this.fallbackModeManager.mo42453b()) {
                    this.sandboxFlags.m30756e(inquiryAttributes.getEnvironment() == EnumC8942h.SANDBOX);
                    C10795i c10795i = this.fallbackModeManager;
                    aVar.f14139t = C6015l.m26378a(inquiryAttributes);
                    aVar.f14142w = 1;
                    objM45944c = c10795i.m42454c(inquiryAttributes, aVar);
                } else {
                    InterfaceC11868w interfaceC11868w = this.service;
                    CreateInquiryRequest createInquiryRequestM17310a = CreateInquiryRequest.INSTANCE.m17310a(inquiryAttributes.getTemplateId(), inquiryAttributes.getTemplateVersion(), C11847b.m45875a(inquiryAttributes.getEnvironment()), inquiryAttributes.getEnvironmentId(), inquiryAttributes.getAccountId(), inquiryAttributes.getReferenceId(), inquiryAttributes.m45883d(), inquiryAttributes.getThemeSetId(), inquiryAttributes.getRedirectUri());
                    String str = this.fallbackModeManager.getFallbackMode() == FallbackMode.DEFER ? "defer" : null;
                    aVar.f14139t = C6015l.m26378a(inquiryAttributes);
                    aVar.f14142w = 2;
                    objM45944c = interfaceC11868w.m45944c(createInquiryRequestM17310a, str, aVar);
                }
                return objM24843e;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM45944c);
                C11157x c11157x = (C11157x) objM45944c;
                if (!c11157x.m43927g()) {
                    InternalErrorInfo.NetworkErrorInfo errorInfo = NetworkUtilsKt.toErrorInfo(c11157x);
                    return new AbstractC3262a.Error(errorInfo.getMessage(), errorInfo);
                }
                Object objM43923a = c11157x.m43923a();
                Intrinsics.checkNotNull(objM43923a);
                CheckInquiryResponse checkInquiryResponse = (CheckInquiryResponse) objM43923a;
                return new AbstractC3262a.Success(checkInquiryResponse.getData().getId(), checkInquiryResponse.getData().getAttributes().getNextStep(), checkInquiryResponse.getToken(), m17432j(checkInquiryResponse), checkInquiryResponse.getData().getAttributes().getRedirectUri());
            }
            C13947o.m52701b(objM45944c);
            InternalErrorInfo.NetworkErrorInfo networkErrorInfo = (InternalErrorInfo.NetworkErrorInfo) objM45944c;
            if (networkErrorInfo != null) {
                return new AbstractC3262a.Error(networkErrorInfo.getMessage(), networkErrorInfo);
            }
            C3246i currentSession = this.fallbackModeManager.getCurrentSession();
            if (currentSession == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String strM17006e = currentSession.getInquiryId();
            NextStep nextStepM17004c = currentSession.m17004c();
            if (nextStepM17004c != null) {
                return new AbstractC3262a.Success(strM17006e, nextStepM17004c, null, null, null, 28, null);
            }
            throw new IllegalArgumentException("Required value was null.");
        } catch (SocketTimeoutException e10) {
            return new AbstractC3262a.Error("There was a problem reaching the server.", NetworkUtilsKt.toSocketTimeoutErrorInfo(e10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: i */
    public final Object m17431i(@NotNull String str, @Nullable InquirySessionDataWrapper inquirySessionDataWrapper, @NotNull InterfaceC4681b<? super AbstractC3263b> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f14148y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f14148y = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM45952k = bVar.f14146w;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f14148y;
        if (i11 == 0) {
            C13947o.m52701b(objM45952k);
            C3246i currentSession = this.fallbackModeManager.getCurrentSession();
            if (currentSession != null) {
                return new AbstractC3263b.Success(currentSession.getAuthorization(), InquirySessionConfig.INSTANCE.m27221a(), null, 4, null);
            }
            if (inquirySessionDataWrapper != null) {
                m17439q(inquirySessionDataWrapper.getInquirySessionData());
                return new AbstractC3263b.Success("Bearer " + inquirySessionDataWrapper.getAccessToken(), C11848c.m45876a(inquirySessionDataWrapper.getInquirySessionData().getAttributes()), inquirySessionDataWrapper.getTrackingEventsUrl());
            }
            InterfaceC11868w interfaceC11868w = this.service;
            CreateInquirySessionRequest createInquirySessionRequestM17317a = CreateInquirySessionRequest.INSTANCE.m17317a(str);
            String strMo33044b = this.deviceIdProvider.mo33044b();
            bVar.f14143t = C6015l.m26378a(str);
            bVar.f14144u = C6015l.m26378a(inquirySessionDataWrapper);
            bVar.f14145v = C6015l.m26378a(currentSession);
            bVar.f14148y = 1;
            objM45952k = interfaceC11868w.m45952k(createInquirySessionRequestM17317a, strMo33044b, bVar);
            if (objM45952k == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM45952k);
        }
        C11157x c11157x = (C11157x) objM45952k;
        if (!c11157x.m43927g()) {
            return new AbstractC3263b.Error(NetworkUtilsKt.toErrorInfo(c11157x));
        }
        String strM34572a = c11157x.m43926f().m34572a("persona-device-id");
        if (strM34572a != null) {
            this.deviceIdProvider.mo33043a(strM34572a);
        }
        Object objM43923a = c11157x.m43923a();
        Intrinsics.checkNotNull(objM43923a);
        CreateInquirySessionResponse createInquirySessionResponse = (CreateInquirySessionResponse) objM43923a;
        m17439q(createInquirySessionResponse.getData());
        return new AbstractC3263b.Success("Bearer " + createInquirySessionResponse.getMeta().getAccessToken(), C11848c.m45876a(createInquirySessionResponse.getData().getAttributes()), createInquirySessionResponse.getMeta().getTrackingEventsUrl());
    }

    /* JADX INFO: renamed from: j */
    public final InquirySessionDataWrapper m17432j(CheckInquiryResponse checkInquiryResponse) {
        String accessToken;
        List<Included> included;
        CheckInquiryResponse.Meta meta = checkInquiryResponse.getMeta();
        if (meta == null || (accessToken = meta.getAccessToken()) == null || (included = checkInquiryResponse.getIncluded()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : included) {
            if (obj instanceof InquirySessionData) {
                arrayList.add(obj);
            }
        }
        InquirySessionData inquirySessionData = (InquirySessionData) CollectionsKt.firstOrNull(arrayList);
        if (inquirySessionData != null) {
            return new InquirySessionDataWrapper(accessToken, inquirySessionData, meta.getTrackingEventsUrl());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: k */
    public final Object m17433k(@NotNull String str, @NotNull InterfaceC4681b<? super AbstractC3265d> interfaceC4681b) {
        c cVar;
        Relationships relationships;
        Relationship inquiry;
        RelationshipData data;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f14152w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f14152w = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object objM45945d = cVar.f14150u;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f14152w;
        if (i11 == 0) {
            C13947o.m52701b(objM45945d);
            InterfaceC11868w interfaceC11868w = this.service;
            ExchangeOneTimeLinkCodeRequest exchangeOneTimeLinkCodeRequest = new ExchangeOneTimeLinkCodeRequest(new ExchangeOneTimeLinkCodeRequest.Data(new ExchangeOneTimeLinkCodeRequest.Attributes(str), null, 2, null));
            cVar.f14149t = str;
            cVar.f14152w = 1;
            objM45945d = interfaceC11868w.m45945d(exchangeOneTimeLinkCodeRequest, cVar);
            if (objM45945d == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) cVar.f14149t;
            C13947o.m52701b(objM45945d);
        }
        C11157x c11157x = (C11157x) objM45945d;
        if (!c11157x.m43927g()) {
            return NetworkUtilsKt.toErrorInfo(c11157x).getCode() == 404 ? new AbstractC3265d.Error(new InternalErrorInfo.InvalidOneTimeLinkCode(str)) : new AbstractC3265d.Error(NetworkUtilsKt.toErrorInfo(c11157x));
        }
        String strM34572a = c11157x.m43926f().m34572a("persona-device-id");
        if (strM34572a != null) {
            this.deviceIdProvider.mo33043a(strM34572a);
        }
        Object objM43923a = c11157x.m43923a();
        Intrinsics.checkNotNull(objM43923a);
        ExchangeOneTimeLinkCodeResponse exchangeOneTimeLinkCodeResponse = (ExchangeOneTimeLinkCodeResponse) objM43923a;
        InquirySessionData data2 = exchangeOneTimeLinkCodeResponse.getData();
        String id2 = (data2 == null || (relationships = data2.getRelationships()) == null || (inquiry = relationships.getInquiry()) == null || (data = inquiry.getData()) == null) ? null : data.getId();
        if (data2 != null) {
            m17439q(data2);
        }
        if (id2 == null) {
            return new AbstractC3265d.Error(new InternalErrorInfo.UnknownErrorInfo("Error exchanging one-time-code."));
        }
        ExchangeOneTimeLinkCodeResponse.Metadata meta = exchangeOneTimeLinkCodeResponse.getMeta();
        String str2 = "Bearer " + (meta != null ? meta.getAccessToken() : null);
        InquirySessionConfig inquirySessionConfigM45876a = C11848c.m45876a(data2.getAttributes());
        ExchangeOneTimeLinkCodeResponse.Metadata meta2 = exchangeOneTimeLinkCodeResponse.getMeta();
        return new AbstractC3265d.Success(id2, str2, inquirySessionConfigM45876a, meta2 != null ? meta2.getTrackingEventsUrl() : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m17434l(Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> function1, InterfaceC4681b<? super InternalErrorInfo> interfaceC4681b) {
        d dVar;
        C7250c0 c7250c0;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f14157x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f14157x = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object obj = dVar.f14155v;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f14157x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C7250c0 c7250c1 = new C7250c0();
            e eVar = new e(function1, c7250c1, null);
            dVar.f14153t = C6015l.m26378a(function1);
            dVar.f14154u = c7250c1;
            dVar.f14157x = 1;
            if (C12919b0.m49451a(5, eVar, dVar) == objM24843e) {
                return objM24843e;
            }
            c7250c0 = c7250c1;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7250c0 = (C7250c0) dVar.f14154u;
            C13947o.m52701b(obj);
        }
        return c7250c0.f28156a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: m */
    public final Object m17435m(@NotNull String str, @NotNull InterfaceC4681b<? super InterfaceC3268g> interfaceC4681b) {
        f fVar;
        CurrentRelaySessionResponse.Metadata meta;
        CurrentRelaySessionResponse.Data data;
        Relationships relationships;
        Relationship inquiry;
        RelationshipData data2;
        if (interfaceC4681b instanceof f) {
            fVar = (f) interfaceC4681b;
            int i10 = fVar.f14165w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f14165w = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC4681b);
            }
        } else {
            fVar = new f(interfaceC4681b);
        }
        Object objM45956a = fVar.f14163u;
        Object objM24843e = C5447c.m24843e();
        int i11 = fVar.f14165w;
        if (i11 == 0) {
            C13947o.m52701b(objM45956a);
            fVar.f14162t = C6015l.m26378a(str);
            fVar.f14165w = 1;
            objM45956a = this.relayService.m45956a("Bearer " + str, fVar);
            if (objM45956a == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM45956a);
        }
        C11157x c11157x = (C11157x) objM45956a;
        if (!c11157x.m43927g()) {
            return new InterfaceC3268g.Error(NetworkUtilsKt.toErrorInfo(c11157x));
        }
        String strM34572a = c11157x.m43926f().m34572a("persona-device-id");
        if (strM34572a != null) {
            this.deviceIdProvider.mo33043a(strM34572a);
        }
        CurrentRelaySessionResponse currentRelaySessionResponse = (CurrentRelaySessionResponse) c11157x.m43923a();
        String inquirySessionToken = null;
        String id2 = (currentRelaySessionResponse == null || (data = currentRelaySessionResponse.getData()) == null || (relationships = data.getRelationships()) == null || (inquiry = relationships.getInquiry()) == null || (data2 = inquiry.getData()) == null) ? null : data2.getId();
        if (currentRelaySessionResponse != null && (meta = currentRelaySessionResponse.getMeta()) != null) {
            inquirySessionToken = meta.getInquirySessionToken();
        }
        if (id2 == null || inquirySessionToken == null) {
            return new InterfaceC3268g.Error(new InternalErrorInfo.UnknownErrorInfo("Error resolving relay session."));
        }
        return new InterfaceC3268g.Success(id2, "Bearer " + inquirySessionToken, InquirySessionConfig.INSTANCE.m27221a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m17436n(String str, String str2, InterfaceC4681b<? super AbstractC3269h> interfaceC4681b) {
        g gVar;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f14170x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f14170x = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        Object objM42457f = gVar.f14168v;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar.f14170x;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM42457f);
                C10795i c10795i = this.fallbackModeManager;
                TransitionBackRequest transitionBackRequestM17367a = TransitionBackRequest.INSTANCE.m17367a(str2);
                gVar.f14166t = C6015l.m26378a(str);
                gVar.f14167u = C6015l.m26378a(str2);
                gVar.f14170x = 1;
                objM42457f = c10795i.m42457f(str, transitionBackRequestM17367a, gVar);
                if (objM42457f == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM42457f);
            }
            C11157x c11157x = (C11157x) objM42457f;
            C3246i currentSession = this.fallbackModeManager.getCurrentSession();
            if (c11157x.m43927g()) {
                return currentSession == null ? new AbstractC3269h.Error(new InternalErrorInfo.UnknownErrorInfo("Current fallback session is unexpectedly null.")) : new AbstractC3269h.Success(currentSession.m17002a());
            }
            return new AbstractC3269h.Error(NetworkUtilsKt.toErrorInfo(c11157x));
        } catch (SocketTimeoutException e10) {
            return new AbstractC3269h.Error(NetworkUtilsKt.toSocketTimeoutErrorInfo(e10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m17437o(String str, String str2, String str3, InquirySessionConfig inquirySessionConfig, String str4, InterfaceC4681b<? super AbstractC3269h> interfaceC4681b) {
        h hVar;
        if (interfaceC4681b instanceof h) {
            hVar = (h) interfaceC4681b;
            int i10 = hVar.f14171A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f14171A = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC4681b);
            }
        } else {
            hVar = new h(interfaceC4681b);
        }
        Object objM45949h = hVar.f14177y;
        Object objM24843e = C5447c.m24843e();
        int i11 = hVar.f14171A;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM45949h);
                InterfaceC11868w interfaceC11868w = this.service;
                TransitionBackRequest transitionBackRequestM17367a = TransitionBackRequest.INSTANCE.m17367a(str3);
                hVar.f14172t = str;
                hVar.f14173u = C6015l.m26378a(str2);
                hVar.f14174v = C6015l.m26378a(str3);
                hVar.f14175w = inquirySessionConfig;
                hVar.f14176x = str4;
                hVar.f14171A = 1;
                objM45949h = interfaceC11868w.m45949h(str, str2, transitionBackRequestM17367a, hVar);
                if (objM45949h == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) hVar.f14176x;
                inquirySessionConfig = (InquirySessionConfig) hVar.f14175w;
                str = (String) hVar.f14172t;
                C13947o.m52701b(objM45949h);
            }
            C11157x c11157x = (C11157x) objM45949h;
            if (!c11157x.m43927g()) {
                return new AbstractC3269h.Error(NetworkUtilsKt.toErrorInfo(c11157x));
            }
            Object objM43923a = c11157x.m43923a();
            Intrinsics.checkNotNull(objM43923a);
            return new AbstractC3269h.Success(C11846a.m45871w((CheckInquiryResponse) objM43923a, str, inquirySessionConfig, str4));
        } catch (SocketTimeoutException e10) {
            return new AbstractC3269h.Error(NetworkUtilsKt.toSocketTimeoutErrorInfo(e10));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: p */
    public final Object m17438p(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull InquirySessionConfig inquirySessionConfig, @Nullable String str4, @NotNull InterfaceC4681b<? super AbstractC3269h> interfaceC4681b) {
        return this.fallbackModeManager.mo42453b() ? m17436n(str, str3, interfaceC4681b) : m17437o(str, str2, str3, inquirySessionConfig, str4, interfaceC4681b);
    }

    /* JADX INFO: renamed from: q */
    public final void m17439q(@NotNull InquirySessionData inquirySessionData) {
        Relationship device;
        RelationshipData data;
        String id2;
        Intrinsics.checkNotNullParameter(inquirySessionData, "inquirySessionData");
        Relationships relationships = inquirySessionData.getRelationships();
        if (relationships != null && (device = relationships.getDevice()) != null && (data = device.getData()) != null && (id2 = data.getId()) != null) {
            this.deviceIdProvider.mo33043a(id2);
        }
        String playIntegrityProjectId = inquirySessionData.getAttributes().getPlayIntegrityProjectId();
        if (playIntegrityProjectId != null) {
            this.playIntegrityHelper.m43598h(playIntegrityProjectId);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: r */
    public final Object m17440r(@NotNull String str, @NotNull InquirySessionConfig inquirySessionConfig, @NotNull InterfaceC4681b<? super AbstractC3270i> interfaceC4681b) {
        i iVar;
        InquirySessionConfig inquirySessionConfig2;
        if (interfaceC4681b instanceof i) {
            iVar = (i) interfaceC4681b;
            int i10 = iVar.f14184y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f14184y = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC4681b);
            }
        } else {
            iVar = new i(interfaceC4681b);
        }
        Object objM17443u = iVar.f14182w;
        Object objM24843e = C5447c.m24843e();
        int i11 = iVar.f14184y;
        if (i11 == 0) {
            C13947o.m52701b(objM17443u);
            iVar.f14179t = str;
            iVar.f14180u = inquirySessionConfig;
            iVar.f14184y = 1;
            objM17443u = m17443u(str, inquirySessionConfig, iVar);
            if (objM17443u != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 == 1) {
            inquirySessionConfig = (InquirySessionConfig) iVar.f14180u;
            str = (String) iVar.f14179t;
            C13947o.m52701b(objM17443u);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            inquirySessionConfig2 = (InquirySessionConfig) iVar.f14180u;
            C13947o.m52701b(objM17443u);
        }
        InternalErrorInfo internalErrorInfo = (InternalErrorInfo) objM17443u;
        return (internalErrorInfo == null && inquirySessionConfig2.m27220k()) ? new AbstractC3270i.Error(internalErrorInfo) : AbstractC3270i.b.f14229a;
        AbstractC3271j abstractC3271j = (AbstractC3271j) objM17443u;
        if (abstractC3271j instanceof AbstractC3271j.Error) {
            return new AbstractC3270i.Error(((AbstractC3271j.Error) abstractC3271j).getCause());
        }
        iVar.f14179t = C6015l.m26378a(str);
        iVar.f14180u = inquirySessionConfig;
        iVar.f14181v = C6015l.m26378a(abstractC3271j);
        iVar.f14184y = 2;
        objM17443u = m17442t(str, inquirySessionConfig, iVar);
        if (objM17443u != objM24843e) {
            inquirySessionConfig2 = inquirySessionConfig;
            InternalErrorInfo internalErrorInfo2 = (InternalErrorInfo) objM17443u;
            if (internalErrorInfo2 == null) {
            }
        }
        return objM24843e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: s */
    public final Object m17441s(@NotNull String str, @NotNull DeviceMetrics deviceMetrics, @NotNull InterfaceC4681b<? super AbstractC3270i> interfaceC4681b) {
        j jVar;
        if (interfaceC4681b instanceof j) {
            jVar = (j) interfaceC4681b;
            int i10 = jVar.f14189x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f14189x = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC4681b);
            }
        } else {
            jVar = new j(interfaceC4681b);
        }
        Object objM17434l = jVar.f14187v;
        Object objM24843e = C5447c.m24843e();
        int i11 = jVar.f14189x;
        if (i11 == 0) {
            C13947o.m52701b(objM17434l);
            Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> kVar = new k(str, deviceMetrics, null);
            jVar.f14185t = C6015l.m26378a(str);
            jVar.f14186u = C6015l.m26378a(deviceMetrics);
            jVar.f14189x = 1;
            objM17434l = m17434l(kVar, jVar);
            if (objM17434l == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM17434l);
        }
        InternalErrorInfo internalErrorInfo = (InternalErrorInfo) objM17434l;
        return internalErrorInfo == null ? AbstractC3270i.b.f14229a : new AbstractC3270i.Error(internalErrorInfo);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f5, code lost:
    
        if (r0 == r7) goto L45;
     */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17442t(String str, InquirySessionConfig inquirySessionConfig, InterfaceC4681b<? super InternalErrorInfo> interfaceC4681b) {
        l lVar;
        String str2;
        InquirySessionConfig inquirySessionConfig2;
        GpsData gpsData;
        Object obj;
        InterfaceC3920h<ThreatEventState> interfaceC3920hM31640b;
        InquirySessionConfig inquirySessionConfig3;
        GpsData gpsData2;
        ThreatEventState threatEventState;
        Object objM20021v;
        InquirySessionConfig inquirySessionConfig4;
        String str3;
        GpsData gpsData3;
        Map<String, ThreatEventState.EventMetadata> mapM31635b;
        if (interfaceC4681b instanceof l) {
            lVar = (l) interfaceC4681b;
            int i10 = lVar.f14200z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f14200z = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(interfaceC4681b);
            }
        } else {
            lVar = new l(interfaceC4681b);
        }
        l lVar2 = lVar;
        Object objM17434l = lVar2.f14198x;
        Object objM24843e = C5447c.m24843e();
        int i11 = lVar2.f14200z;
        if (i11 != 0) {
            if (i11 == 1) {
                InquirySessionConfig inquirySessionConfig5 = (InquirySessionConfig) lVar2.f14195u;
                String str4 = (String) lVar2.f14194t;
                C13947o.m52701b(objM17434l);
                obj = objM17434l;
                inquirySessionConfig2 = inquirySessionConfig5;
                str2 = str4;
            } else if (i11 == 2) {
                gpsData3 = (GpsData) lVar2.f14196v;
                inquirySessionConfig4 = (InquirySessionConfig) lVar2.f14195u;
                str3 = (String) lVar2.f14194t;
                C13947o.m52701b(objM17434l);
                inquirySessionConfig3 = inquirySessionConfig4;
                gpsData2 = gpsData3;
                str2 = str3;
                threatEventState = (ThreatEventState) objM17434l;
                if (gpsData2 == null) {
                    if (threatEventState != null) {
                        mapM31635b = threatEventState.m31635b();
                    } else {
                        mapM31635b = null;
                    }
                    if (mapM31635b != null || mapM31635b.isEmpty()) {
                        return null;
                    }
                }
                Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> mVar = new m(str2, gpsData2, threatEventState, null);
                lVar2.f14194t = C6015l.m26378a(str2);
                lVar2.f14195u = C6015l.m26378a(inquirySessionConfig3);
                lVar2.f14196v = C6015l.m26378a(gpsData2);
                lVar2.f14197w = C6015l.m26378a(threatEventState);
                lVar2.f14200z = 3;
                objM17434l = m17434l(mVar, lVar2);
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM17434l);
            }
            return (InternalErrorInfo) objM17434l;
        }
        C13947o.m52701b(objM17434l);
        if (inquirySessionConfig.getGpsCollectionRequirement() != EnumC6292a.NONE) {
            Context context = this.applicationContext;
            lVar2.f14194t = str;
            lVar2.f14195u = C6015l.m26378a(inquirySessionConfig);
            lVar2.f14200z = 1;
            Object objM27213a = C6297f.m27213a(context, lVar2);
            if (objM27213a != objM24843e) {
                str2 = str;
                obj = objM27213a;
                inquirySessionConfig2 = inquirySessionConfig;
            }
        } else {
            str2 = str;
            inquirySessionConfig2 = inquirySessionConfig;
            gpsData = null;
            interfaceC3920hM31640b = C7647c.m31640b();
            if (interfaceC3920hM31640b != null) {
                lVar2.f14194t = str2;
                lVar2.f14195u = C6015l.m26378a(inquirySessionConfig2);
                lVar2.f14196v = gpsData;
                lVar2.f14200z = 2;
                objM20021v = C3924j.m20021v(interfaceC3920hM31640b, lVar2);
                if (objM20021v != objM24843e) {
                    inquirySessionConfig4 = inquirySessionConfig2;
                    objM17434l = objM20021v;
                    GpsData gpsData4 = gpsData;
                    str3 = str2;
                    gpsData3 = gpsData4;
                    inquirySessionConfig3 = inquirySessionConfig4;
                    gpsData2 = gpsData3;
                    str2 = str3;
                    threatEventState = (ThreatEventState) objM17434l;
                    if (gpsData2 == null) {
                        if (threatEventState != null) {
                            mapM31635b = threatEventState.m31635b();
                        } else {
                            mapM31635b = null;
                        }
                        if (mapM31635b != null) {
                        }
                        return null;
                    }
                    Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> mVar2 = new m(str2, gpsData2, threatEventState, null);
                    lVar2.f14194t = C6015l.m26378a(str2);
                    lVar2.f14195u = C6015l.m26378a(inquirySessionConfig3);
                    lVar2.f14196v = C6015l.m26378a(gpsData2);
                    lVar2.f14197w = C6015l.m26378a(threatEventState);
                    lVar2.f14200z = 3;
                    objM17434l = m17434l(mVar2, lVar2);
                }
            } else {
                inquirySessionConfig3 = inquirySessionConfig2;
                gpsData2 = gpsData;
                threatEventState = null;
                if (gpsData2 == null) {
                    if (threatEventState != null) {
                        mapM31635b = threatEventState.m31635b();
                    } else {
                        mapM31635b = null;
                    }
                    if (mapM31635b != null) {
                    }
                    return null;
                }
                Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> mVar3 = new m(str2, gpsData2, threatEventState, null);
                lVar2.f14194t = C6015l.m26378a(str2);
                lVar2.f14195u = C6015l.m26378a(inquirySessionConfig3);
                lVar2.f14196v = C6015l.m26378a(gpsData2);
                lVar2.f14197w = C6015l.m26378a(threatEventState);
                lVar2.f14200z = 3;
                objM17434l = m17434l(mVar3, lVar2);
            }
        }
        return objM24843e;
        gpsData = (GpsData) obj;
        interfaceC3920hM31640b = C7647c.m31640b();
        if (interfaceC3920hM31640b != null) {
            lVar2.f14194t = str2;
            lVar2.f14195u = C6015l.m26378a(inquirySessionConfig2);
            lVar2.f14196v = gpsData;
            lVar2.f14200z = 2;
            objM20021v = C3924j.m20021v(interfaceC3920hM31640b, lVar2);
            if (objM20021v != objM24843e) {
                inquirySessionConfig4 = inquirySessionConfig2;
                objM17434l = objM20021v;
                GpsData gpsData5 = gpsData;
                str3 = str2;
                gpsData3 = gpsData5;
                inquirySessionConfig3 = inquirySessionConfig4;
                gpsData2 = gpsData3;
                str2 = str3;
                threatEventState = (ThreatEventState) objM17434l;
                if (gpsData2 == null) {
                    if (threatEventState != null) {
                        mapM31635b = threatEventState.m31635b();
                    } else {
                        mapM31635b = null;
                    }
                    if (mapM31635b != null) {
                    }
                    return null;
                }
                Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> mVar4 = new m(str2, gpsData2, threatEventState, null);
                lVar2.f14194t = C6015l.m26378a(str2);
                lVar2.f14195u = C6015l.m26378a(inquirySessionConfig3);
                lVar2.f14196v = C6015l.m26378a(gpsData2);
                lVar2.f14197w = C6015l.m26378a(threatEventState);
                lVar2.f14200z = 3;
                objM17434l = m17434l(mVar4, lVar2);
            }
        } else {
            inquirySessionConfig3 = inquirySessionConfig2;
            gpsData2 = gpsData;
            threatEventState = null;
            if (gpsData2 == null) {
                if (threatEventState != null) {
                    mapM31635b = threatEventState.m31635b();
                } else {
                    mapM31635b = null;
                }
                if (mapM31635b != null) {
                }
                return null;
            }
            Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> mVar5 = new m(str2, gpsData2, threatEventState, null);
            lVar2.f14194t = C6015l.m26378a(str2);
            lVar2.f14195u = C6015l.m26378a(inquirySessionConfig3);
            lVar2.f14196v = C6015l.m26378a(gpsData2);
            lVar2.f14197w = C6015l.m26378a(threatEventState);
            lVar2.f14200z = 3;
            objM17434l = m17434l(mVar5, lVar2);
        }
        return objM24843e;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00db, code lost:
    
        if (r4.m43599i(r0) == r1) goto L41;
     */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17443u(String str, InquirySessionConfig inquirySessionConfig, InterfaceC4681b<? super AbstractC3271j> interfaceC4681b) {
        n nVar;
        String str2;
        String str3;
        InternalErrorInfo internalErrorInfo;
        if (interfaceC4681b instanceof n) {
            nVar = (n) interfaceC4681b;
            int i10 = nVar.f14212z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f14212z = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(interfaceC4681b);
            }
        } else {
            nVar = new n(interfaceC4681b);
        }
        Object objM43597g = nVar.f14210x;
        Object objM24843e = C5447c.m24843e();
        int i11 = nVar.f14212z;
        if (i11 == 0) {
            C13947o.m52701b(objM43597g);
            if (!this.redactAppIdentifyingInformation && inquirySessionConfig.getUsePlayIntegrity()) {
                C11071a c11071a = this.playIntegrityHelper;
                nVar.f14206t = str;
                nVar.f14207u = C6015l.m26378a(inquirySessionConfig);
                nVar.f14212z = 1;
                objM43597g = c11071a.m43597g(nVar);
                if (objM43597g != objM24843e) {
                }
                return objM24843e;
            }
            return AbstractC3271j.b.f14231a;
        }
        if (i11 == 1) {
            inquirySessionConfig = (InquirySessionConfig) nVar.f14207u;
            str = (String) nVar.f14206t;
            C13947o.m52701b(objM43597g);
        } else if (i11 == 2) {
            str3 = (String) nVar.f14208v;
            inquirySessionConfig = (InquirySessionConfig) nVar.f14207u;
            str2 = (String) nVar.f14206t;
            C13947o.m52701b(objM43597g);
            internalErrorInfo = (InternalErrorInfo) objM43597g;
            if (internalErrorInfo == null) {
                return new AbstractC3271j.Error(internalErrorInfo);
            }
            C11071a c11071a2 = this.playIntegrityHelper;
            nVar.f14206t = C6015l.m26378a(str2);
            nVar.f14207u = C6015l.m26378a(inquirySessionConfig);
            nVar.f14208v = C6015l.m26378a(str3);
            nVar.f14209w = C6015l.m26378a(internalErrorInfo);
            nVar.f14212z = 3;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM43597g);
        }
        return AbstractC3271j.b.f14231a;
        String str4 = (String) objM43597g;
        if (str4 == null) {
            return AbstractC3271j.b.f14231a;
        }
        Function1<? super InterfaceC4681b<? super C11157x<AbstractC8403i0>>, ? extends Object> oVar = new o(str, str4, null);
        nVar.f14206t = C6015l.m26378a(str);
        nVar.f14207u = C6015l.m26378a(inquirySessionConfig);
        nVar.f14208v = C6015l.m26378a(str4);
        nVar.f14212z = 2;
        Object objM17434l = m17434l(oVar, nVar);
        if (objM17434l != objM24843e) {
            str2 = str;
            str3 = str4;
            objM43597g = objM17434l;
            internalErrorInfo = (InternalErrorInfo) objM43597g;
            if (internalErrorInfo == null) {
                return new AbstractC3271j.Error(internalErrorInfo);
            }
            C11071a c11071a3 = this.playIntegrityHelper;
            nVar.f14206t = C6015l.m26378a(str2);
            nVar.f14207u = C6015l.m26378a(inquirySessionConfig);
            nVar.f14208v = C6015l.m26378a(str3);
            nVar.f14209w = C6015l.m26378a(internalErrorInfo);
            nVar.f14212z = 3;
        }
        return objM24843e;
    }
}
