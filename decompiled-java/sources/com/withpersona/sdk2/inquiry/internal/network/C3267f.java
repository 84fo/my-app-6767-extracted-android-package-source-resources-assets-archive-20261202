package com.withpersona.sdk2.inquiry.internal.network;

import com.github.luben.zstd.BuildConfig;
import com.squareup.workflow1.p052ui.backstack.BackStackContainer;
import com.withpersona.sdk2.inquiry.governmentid.network.InterfaceC3224b;
import com.withpersona.sdk2.inquiry.internal.fallbackmode.FallbackModeService;
import com.withpersona.sdk2.inquiry.network.core.JsonAdapterBinding;
import com.withpersona.sdk2.inquiry.network.core.NumberAdapter;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.GpsCollectionRequirement;
import com.withpersona.sdk2.inquiry.network.dto.GpsPrecisionRequirement;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import com.withpersona.sdk2.inquiry.network.dto.InquiryFieldMap;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.RgbaHexColorAdapter;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Button;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputFileUpload;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputText;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.upload.UploadService;
import com.withpersona.sdk2.inquiry.p056ui.network.ComponentParam;
import gs.InterfaceC5999c;
import hn.AbstractC6234h;
import java.util.Arrays;
import java.util.Set;
import kr.C7364p;
import org.jetbrains.annotations.NotNull;
import p228js.InterfaceC6916a;
import p313nn.C8790e0;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8788d0;
import p366po.InterfaceC10092c;
import p396qq.InterfaceC10352a;
import p445sw.C11158y;
import p484uo.InterfaceC11842b;
import p485up.InterfaceC11868w;
import p485up.InterfaceC11870y;
import p540wp.C12669c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\fH\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\fH\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b,\u0010-J\u0014\u0010/\u001a\u00070\u0002¢\u0006\u0002\b.H\u0007¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u00101\u001a\u0004\b2\u00100R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u00101\u001a\u0004\b3\u00100R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b4\u00100R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u00105\u001a\u0004\b6\u0010\u000b¨\u00067"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/f;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "serverEndpoint", "webRtcServerEndpoint", "fallbackModeServerEndpoint", BuildConfig.FLAVOR, "redactAppIdentifyingInformation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "i", "()Z", "Lsw/y;", "retrofit", "Lup/w;", "e", "(Lsw/y;)Lup/w;", "Lup/y;", "k", "(Lsw/y;)Lup/y;", "Lgs/c;", "n", "(Lsw/y;)Lgs/c;", "Lcom/withpersona/sdk2/inquiry/governmentid/network/b;", "d", "(Lsw/y;)Lcom/withpersona/sdk2/inquiry/governmentid/network/b;", "Lqq/a;", "l", "(Lsw/y;)Lqq/a;", "Lpo/c;", "a", "(Lsw/y;)Lpo/c;", "webRtcRetrofit", "Ljs/a;", "q", "(Lsw/y;)Ljs/a;", "fallbackModeRetrofit", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;", "b", "(Lsw/y;)Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/FallbackModeService;", "Luo/b;", "c", "(Lsw/y;)Luo/b;", "Lcom/withpersona/sdk2/inquiry/network/upload/UploadService;", "o", "(Lsw/y;)Lcom/withpersona/sdk2/inquiry/network/upload/UploadService;", "Lcom/withpersona/sdk2/inquiry/network/core/ServerEndpoint;", "m", "()Ljava/lang/String;", "Ljava/lang/String;", "getServerEndpoint", "getWebRtcServerEndpoint", "getFallbackModeServerEndpoint", "Z", "getRedactAppIdentifyingInformation", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3267f {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String serverEndpoint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String webRtcServerEndpoint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String fallbackModeServerEndpoint;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean redactAppIdentifyingInformation;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.network.f$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\r\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\f0\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0011\u001a\r\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\f0\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/f$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lnn/b0;", "viewBindings", "Lnn/d0;", "e", "(Ljava/util/Set;)Lnn/d0;", "d", "()Ljava/util/Set;", "Lcom/withpersona/sdk2/inquiry/network/core/MoshiJsonAdapter;", "a", "Lcom/withpersona/sdk2/inquiry/network/core/JsonAdapterBinding;", "b", "Lhn/h$e;", "c", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Set<Object> m17465a() {
            return C7223q0.m30234g(CreateInquiryRequest.Data.INSTANCE, GpsCollectionRequirement.INSTANCE, GpsPrecisionRequirement.INSTANCE, ComponentParam.Adapter.f14896a, InquiryFieldMap.INSTANCE, NextStep.GovernmentId.SelectPage.INSTANCE, NextStep.GovernmentId.PassportNfcOption.INSTANCE, NextStep.GovernmentId.CaptureFileType.INSTANCE, NextStep.GovernmentId.VideoCaptureMethod.INSTANCE, NextStep.Selfie.CaptureFileType.INSTANCE, NextStep.Selfie.VideoCaptureMethod.INSTANCE, Button.ButtonType.INSTANCE, InputText.InputType.INSTANCE, InputText.AutofillHint.INSTANCE, InputFileUpload.PrefillItemAdapter.INSTANCE, RemoteImage.ContentType.INSTANCE, GovernmentIdNfcScan.DataGroupTypes.INSTANCE, GovernmentIdNfcScan.TipsButtonLocation.INSTANCE, UiComponentError.Companion, StyleElements.PositionType.INSTANCE, StyleElements.DPSize.INSTANCE, StyleElements.Size.INSTANCE, StyleElements.FontName.INSTANCE, StyleElements.FontWeight.INSTANCE, StyleElements.FontStyle.INSTANCE, StyleElements.Axis.INSTANCE, JsonLogicBoolean.INSTANCE, NumberAdapter.INSTANCE, RgbaHexColorAdapter.INSTANCE, PendingPageTextPosition.INSTANCE);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final Set<JsonAdapterBinding<?>> m17466b() {
            return C7223q0.m30231d();
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final Set<AbstractC6234h.e> m17467c() {
            return C7221p0.m30227c(InquiryField.INSTANCE.createAdapter());
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final Set<InterfaceC8784b0<?>> m17468d() {
            return C7223q0.m30234g(BackStackContainer.INSTANCE, C12669c.INSTANCE, C7364p.INSTANCE);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final InterfaceC8788d0 m17469e(@NotNull Set<InterfaceC8784b0<?>> viewBindings) {
            Intrinsics.checkNotNullParameter(viewBindings, "viewBindings");
            InterfaceC8784b0[] interfaceC8784b0Arr = (InterfaceC8784b0[]) viewBindings.toArray(new InterfaceC8784b0[0]);
            return C8790e0.m36140b((InterfaceC8784b0[]) Arrays.copyOf(interfaceC8784b0Arr, interfaceC8784b0Arr.length));
        }

        public Companion() {
        }
    }

    public C3267f(@NotNull String serverEndpoint, @NotNull String webRtcServerEndpoint, @NotNull String fallbackModeServerEndpoint, boolean z10) {
        Intrinsics.checkNotNullParameter(serverEndpoint, "serverEndpoint");
        Intrinsics.checkNotNullParameter(webRtcServerEndpoint, "webRtcServerEndpoint");
        Intrinsics.checkNotNullParameter(fallbackModeServerEndpoint, "fallbackModeServerEndpoint");
        this.serverEndpoint = serverEndpoint;
        this.webRtcServerEndpoint = webRtcServerEndpoint;
        this.fallbackModeServerEndpoint = fallbackModeServerEndpoint;
        this.redactAppIdentifyingInformation = z10;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final Set<Object> m17448f() {
        return INSTANCE.m17465a();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final Set<JsonAdapterBinding<?>> m17449g() {
        return INSTANCE.m17466b();
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final Set<AbstractC6234h.e> m17450h() {
        return INSTANCE.m17467c();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final Set<InterfaceC8784b0<?>> m17451j() {
        return INSTANCE.m17468d();
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public static final InterfaceC8788d0 m17452p(@NotNull Set<InterfaceC8784b0<?>> set) {
        return INSTANCE.m17469e(set);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC10092c m17453a(@NotNull C11158y retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objM43930b = retrofit.m43930b(InterfaceC10092c.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (InterfaceC10092c) objM43930b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final FallbackModeService m17454b(@NotNull C11158y fallbackModeRetrofit) {
        Intrinsics.checkNotNullParameter(fallbackModeRetrofit, "fallbackModeRetrofit");
        Object objM43930b = fallbackModeRetrofit.m43932d().m43942c(this.fallbackModeServerEndpoint).m43944e().m43930b(FallbackModeService.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (FallbackModeService) objM43930b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC11842b m17455c(@NotNull C11158y retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objM43930b = retrofit.m43930b(InterfaceC11842b.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (InterfaceC11842b) objM43930b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC3224b m17456d(@NotNull C11158y retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objM43930b = retrofit.m43930b(InterfaceC3224b.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (InterfaceC3224b) objM43930b;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final InterfaceC11868w m17457e(@NotNull C11158y retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objM43930b = retrofit.m43930b(InterfaceC11868w.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (InterfaceC11868w) objM43930b;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getRedactAppIdentifyingInformation() {
        return this.redactAppIdentifyingInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final InterfaceC11870y m17459k(@NotNull C11158y retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objM43930b = retrofit.m43930b(InterfaceC11870y.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (InterfaceC11870y) objM43930b;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public final InterfaceC10352a m17460l(@NotNull C11158y retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objM43930b = retrofit.m43930b(InterfaceC10352a.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (InterfaceC10352a) objM43930b;
    }

    @NotNull
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getServerEndpoint() {
        return this.serverEndpoint;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final InterfaceC5999c m17462n(@NotNull C11158y retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objM43930b = retrofit.m43930b(InterfaceC5999c.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (InterfaceC5999c) objM43930b;
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public final UploadService m17463o(@NotNull C11158y retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objM43930b = retrofit.m43930b(UploadService.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (UploadService) objM43930b;
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public final InterfaceC6916a m17464q(@NotNull C11158y webRtcRetrofit) {
        Intrinsics.checkNotNullParameter(webRtcRetrofit, "webRtcRetrofit");
        Object objM43930b = webRtcRetrofit.m43932d().m43942c(this.webRtcServerEndpoint).m43944e().m43930b(InterfaceC6916a.class);
        Intrinsics.checkNotNullExpressionValue(objM43930b, "create(...)");
        return (InterfaceC6916a) objM43930b;
    }
}
