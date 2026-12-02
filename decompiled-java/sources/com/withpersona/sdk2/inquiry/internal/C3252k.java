package com.withpersona.sdk2.inquiry.internal;

import com.withpersona.sdk2.inquiry.InquiryField;
import com.withpersona.sdk2.inquiry.tracking.model.InquiryConfigData;
import com.withpersona.sdk2.inquiry.tracking.model.UiFramework;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.k */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/m;", "Lcom/withpersona/sdk2/inquiry/tracking/model/UiFramework;", "uiFramework", "Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryConfigData;", "a", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/tracking/model/UiFramework;)Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryConfigData;", "inquiry-internal_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3252k {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InquiryConfigData m17227a(@NotNull InterfaceC3254m interfaceC3254m, @NotNull UiFramework uiFramework) {
        Intrinsics.checkNotNullParameter(interfaceC3254m, "<this>");
        Intrinsics.checkNotNullParameter(uiFramework, "uiFramework");
        if (interfaceC3254m instanceof InterfaceC3254m.TemplateProps) {
            InterfaceC3254m.TemplateProps templateProps = (InterfaceC3254m.TemplateProps) interfaceC3254m;
            boolean z10 = false;
            String templateId = templateProps.getTemplateId();
            String templateVersion = templateProps.getTemplateVersion();
            String lowerCase = templateProps.getEnvironment().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String environmentId = templateProps.getEnvironmentId();
            String themeSetId = templateProps.getThemeSetId();
            boolean z11 = templateProps.getAccountId() != null;
            Map<String, InquiryField> mapM17271g = templateProps.m17271g();
            boolean z12 = mapM17271g != null && (mapM17271g.isEmpty() ^ true);
            boolean z13 = templateProps.getReferenceId() != null;
            boolean z14 = templateProps.getRedirectUri() != null;
            if (templateProps.getTheme() != null) {
                z10 = true;
            }
            return new InquiryConfigData(templateId, templateVersion, lowerCase, environmentId, null, uiFramework, themeSetId, Boolean.valueOf(z11), Boolean.valueOf(z12), null, null, Boolean.valueOf(z14), Boolean.valueOf(z13), Boolean.TRUE, Boolean.valueOf(z10), 1552, null);
        }
        if (interfaceC3254m instanceof InterfaceC3254m.InquiryProps) {
            InterfaceC3254m.InquiryProps inquiryProps = (InterfaceC3254m.InquiryProps) interfaceC3254m;
            String lowerCase2 = inquiryProps.getEnvironment().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            boolean z15 = inquiryProps.getTheme() != null;
            Boolean bool = Boolean.TRUE;
            return new InquiryConfigData(null, null, lowerCase2, null, null, uiFramework, null, null, null, bool, null, null, null, bool, Boolean.valueOf(z15), 7643, null);
        }
        if (interfaceC3254m instanceof InterfaceC3254m.OneTimeCodeProps) {
            InterfaceC3254m.OneTimeCodeProps oneTimeCodeProps = (InterfaceC3254m.OneTimeCodeProps) interfaceC3254m;
            String lowerCase3 = oneTimeCodeProps.getEnvironment().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            boolean z16 = oneTimeCodeProps.getTheme() != null;
            Boolean bool2 = Boolean.TRUE;
            return new InquiryConfigData(null, null, lowerCase3, null, null, uiFramework, null, null, null, null, bool2, null, null, bool2, Boolean.valueOf(z16), 7131, null);
        }
        if (!(interfaceC3254m instanceof InterfaceC3254m.RelaySessionProps)) {
            throw new C13944l();
        }
        InterfaceC3254m.RelaySessionProps relaySessionProps = (InterfaceC3254m.RelaySessionProps) interfaceC3254m;
        String lowerCase4 = relaySessionProps.getEnvironment().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        return new InquiryConfigData(null, null, lowerCase4, null, null, uiFramework, null, null, null, null, null, null, null, Boolean.TRUE, Boolean.valueOf(relaySessionProps.getTheme() != null), 8155, null);
    }
}
