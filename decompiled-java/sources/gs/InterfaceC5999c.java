package gs;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.p056ui.network.AddressAutocompleteRequest;
import com.withpersona.sdk2.inquiry.p056ui.network.AddressDetailsResponse;
import com.withpersona.sdk2.inquiry.p056ui.network.OneTimeLinkCodeForPersonasRequest;
import com.withpersona.sdk2.inquiry.p056ui.network.OneTimeLinkCodeResponse;
import com.withpersona.sdk2.inquiry.steps.p055ui.network.AddressAutocompleteResponse;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12367i;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12377s;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: gs.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u000fH§@¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0013\u0010\r¨\u0006\u0014À\u0006\u0003"}, m29992d2 = {"Lgs/c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "Lcom/withpersona/sdk2/inquiry/ui/network/AddressAutocompleteRequest;", "request", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/steps/ui/network/AddressAutocompleteResponse;", "b", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/ui/network/AddressAutocompleteRequest;Leu/b;)Ljava/lang/Object;", "addressId", "Lcom/withpersona/sdk2/inquiry/ui/network/AddressDetailsResponse;", "c", "(Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "inquiryId", "Lcom/withpersona/sdk2/inquiry/ui/network/OneTimeLinkCodeForPersonasRequest;", "Lcom/withpersona/sdk2/inquiry/ui/network/OneTimeLinkCodeResponse;", "d", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/ui/network/OneTimeLinkCodeForPersonasRequest;Leu/b;)Ljava/lang/Object;", "a", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC5999c {
    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/generate-reusable-persona-create-popup-one-time-link-code")
    /* JADX INFO: renamed from: a */
    Object m26347a(@NotNull @InterfaceC12377s("inquiryId") String str, @InterfaceC12367i("Authorization") @NotNull String str2, @NotNull InterfaceC4681b<? super C11157x<OneTimeLinkCodeResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/address/autocomplete")
    /* JADX INFO: renamed from: b */
    Object m26348b(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12359a @NotNull AddressAutocompleteRequest addressAutocompleteRequest, @NotNull InterfaceC4681b<? super C11157x<AddressAutocompleteResponse>> interfaceC4681b);

    @InterfaceC12364f("/api/internal/verify/v1/address/{addressId}")
    @Nullable
    /* JADX INFO: renamed from: c */
    Object m26349c(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("addressId") String str2, @NotNull InterfaceC4681b<? super C11157x<AddressDetailsResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/generate-reusable-persona-verify-popup-one-time-link-code")
    /* JADX INFO: renamed from: d */
    Object m26350d(@NotNull @InterfaceC12377s("inquiryId") String str, @InterfaceC12367i("Authorization") @NotNull String str2, @InterfaceC12359a @NotNull OneTimeLinkCodeForPersonasRequest oneTimeLinkCodeForPersonasRequest, @NotNull InterfaceC4681b<? super C11157x<OneTimeLinkCodeResponse>> interfaceC4681b);
}
