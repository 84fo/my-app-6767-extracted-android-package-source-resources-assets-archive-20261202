package p485up;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.network.CreateInquiryRequest;
import com.withpersona.sdk2.inquiry.internal.network.CreateInquirySessionRequest;
import com.withpersona.sdk2.inquiry.internal.network.CreateInquirySessionResponse;
import com.withpersona.sdk2.inquiry.internal.network.ErrorRequest;
import com.withpersona.sdk2.inquiry.internal.network.ExchangeOneTimeLinkCodeRequest;
import com.withpersona.sdk2.inquiry.internal.network.ExchangeOneTimeLinkCodeResponse;
import com.withpersona.sdk2.inquiry.internal.network.TransitionBackRequest;
import com.withpersona.sdk2.inquiry.internal.network.UpdateInquirySessionRequest;
import com.withpersona.sdk2.inquiry.internal.network.VerifyDeviceIntegrityRequest;
import com.withpersona.sdk2.inquiry.network.dto.CheckInquiryResponse;
import com.withpersona.sdk2.inquiry.p056ui.network.TransitionInquiryRequest;
import eu.InterfaceC4681b;
import java.util.List;
import mv.AbstractC8403i0;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12367i;
import p516vw.InterfaceC12369k;
import p516vw.InterfaceC12370l;
import p516vw.InterfaceC12372n;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12375q;
import p516vw.InterfaceC12377s;
import p516vw.InterfaceC12378t;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: up.w */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J,\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\b\u0010\tJ,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\n2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\r\u0010\u000eJ@\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00042\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0014H§@¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0018H§@¢\u0006\u0004\b\u0019\u0010\u001aJ4\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u001bH§@¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u00042\u000e\b\u0001\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH§@¢\u0006\u0004\b!\u0010\"J4\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020#H§@¢\u0006\u0004\b$\u0010%J \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0004\b&\u0010'J*\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020(H§@¢\u0006\u0004\b)\u0010*J \u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00062\b\b\u0001\u0010\u0003\u001a\u00020+H§@¢\u0006\u0004\b-\u0010.¨\u0006/À\u0006\u0003"}, m29992d2 = {"Lup/w;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/internal/network/CreateInquiryRequest;", "request", BuildConfig.FLAVOR, "fallbackMode", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/network/dto/CheckInquiryResponse;", "c", "(Lcom/withpersona/sdk2/inquiry/internal/network/CreateInquiryRequest;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/network/CreateInquirySessionRequest;", "deviceId", "Lcom/withpersona/sdk2/inquiry/internal/network/CreateInquirySessionResponse;", "k", "(Lcom/withpersona/sdk2/inquiry/internal/network/CreateInquirySessionRequest;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "sessionToken", "inquiryId", "include", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;", "Lmv/i0;", "e", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/network/UpdateInquirySessionRequest;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityRequest;", "a", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/network/VerifyDeviceIntegrityRequest;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest;", "i", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/ui/network/TransitionInquiryRequest;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lmv/c0$c;", "body", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/network/TransitionBackRequest;", "h", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/network/TransitionBackRequest;Leu/b;)Ljava/lang/Object;", "f", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/network/ErrorRequest;", "b", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/network/ErrorRequest;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeLinkCodeRequest;", "Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeLinkCodeResponse;", "d", "(Lcom/withpersona/sdk2/inquiry/internal/network/ExchangeOneTimeLinkCodeRequest;Leu/b;)Ljava/lang/Object;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11868w {
    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/current-inquiry-session/verify-device-integrity")
    /* JADX INFO: renamed from: a */
    Object m45942a(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12359a @NotNull VerifyDeviceIntegrityRequest verifyDeviceIntegrityRequest, @NotNull InterfaceC4681b<? super C11157x<AbstractC8403i0>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/current-inquiry-session/error")
    /* JADX INFO: renamed from: b */
    Object m45943b(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12359a @NotNull ErrorRequest errorRequest, @NotNull InterfaceC4681b<? super C11157x<AbstractC8403i0>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries")
    /* JADX INFO: renamed from: c */
    Object m45944c(@InterfaceC12359a @NotNull CreateInquiryRequest createInquiryRequest, @InterfaceC12367i("Persona-Fallback-Mode") @Nullable String str, @NotNull InterfaceC4681b<? super C11157x<CheckInquiryResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiry-sessions/exchange-one-time-link-code")
    /* JADX INFO: renamed from: d */
    Object m45945d(@InterfaceC12359a @NotNull ExchangeOneTimeLinkCodeRequest exchangeOneTimeLinkCodeRequest, @NotNull InterfaceC4681b<? super C11157x<ExchangeOneTimeLinkCodeResponse>> interfaceC4681b);

    @InterfaceC12372n("/api/internal/verify/v1/current-inquiry-session")
    @Nullable
    /* JADX INFO: renamed from: e */
    Object m45946e(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12359a @NotNull UpdateInquirySessionRequest updateInquirySessionRequest, @NotNull InterfaceC4681b<? super C11157x<AbstractC8403i0>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/current-inquiry-session/cancel")
    /* JADX INFO: renamed from: f */
    Object m45947f(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull InterfaceC4681b<? super C11157x<AbstractC8403i0>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/transition")
    @InterfaceC12370l
    @InterfaceC12369k({"Accept: multipart/form-data"})
    /* JADX INFO: renamed from: g */
    Object m45948g(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("inquiryId") String str2, @InterfaceC12375q @NotNull List<C8391c0.c> list, @NotNull InterfaceC4681b<? super C11157x<CheckInquiryResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/transition-back")
    /* JADX INFO: renamed from: h */
    Object m45949h(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("inquiryId") String str2, @InterfaceC12359a @NotNull TransitionBackRequest transitionBackRequest, @NotNull InterfaceC4681b<? super C11157x<CheckInquiryResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/transition")
    /* JADX INFO: renamed from: i */
    Object m45950i(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("inquiryId") String str2, @InterfaceC12359a @NotNull TransitionInquiryRequest transitionInquiryRequest, @NotNull InterfaceC4681b<? super C11157x<CheckInquiryResponse>> interfaceC4681b);

    @InterfaceC12364f("/api/internal/verify/v1/inquiries/{inquiryId}")
    @Nullable
    /* JADX INFO: renamed from: j */
    Object m45951j(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12367i("Persona-Device-Id") @Nullable String str2, @NotNull @InterfaceC12377s("inquiryId") String str3, @InterfaceC12378t("include") @NotNull String str4, @NotNull InterfaceC4681b<? super C11157x<CheckInquiryResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiry-sessions")
    /* JADX INFO: renamed from: k */
    Object m45952k(@InterfaceC12359a @NotNull CreateInquirySessionRequest createInquirySessionRequest, @InterfaceC12367i("Persona-Device-Id") @Nullable String str, @NotNull InterfaceC4681b<? super C11157x<CreateInquirySessionResponse>> interfaceC4681b);
}
