package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.AbstractC3251j;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import hr.InquirySessionConfig;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p485up.C11846a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB+\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0012\u0010\u0017R$\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010!\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\f¨\u0006\""}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep;", "steps", BuildConfig.FLAVOR, "sessionToken", "Landroidx/lifecycle/l0;", "savedStateHandle", "<init>", "(Ljava/util/List;Ljava/lang/String;Landroidx/lifecycle/l0;)V", "f", "()Lcom/withpersona/sdk2/inquiry/network/dto/NextStep;", "g", "Lcom/withpersona/sdk2/inquiry/internal/j;", "a", "()Lcom/withpersona/sdk2/inquiry/internal/j;", "Ljava/util/List;", "b", "Landroidx/lifecycle/l0;", "c", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "inquiryId", "d", "authorization", BuildConfig.FLAVOR, "value", "()I", "h", "(I)V", "currentStepIndex", "currentStep", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3246i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<NextStep> steps;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String inquiryId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String authorization;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.i$a */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep;", "steps", BuildConfig.FLAVOR, "sessionToken", "Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "a", "(Ljava/util/List;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/internal/fallbackmode/i;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C3246i mo17010a(@NotNull List<? extends NextStep> steps, @NotNull String sessionToken);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3246i(@NotNull List<? extends NextStep> steps, @NotNull String sessionToken, @NotNull C0703l0 savedStateHandle) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.steps = steps;
        this.savedStateHandle = savedStateHandle;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.inquiryId = string;
        this.authorization = "Bearer " + sessionToken;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC3251j m17002a() {
        NextStep nextStepM17004c = m17004c();
        if (nextStepM17004c instanceof NextStep.C3313Ui) {
            return C11846a.m45839I((NextStep.C3313Ui) nextStepM17004c, this.authorization, this.inquiryId, "fake_status", null, InquirySessionConfig.INSTANCE.m27221a(), null, null, 96, null);
        }
        if (nextStepM17004c instanceof NextStep.GovernmentId) {
            return C11846a.m45836F((NextStep.GovernmentId) nextStepM17004c, this.authorization, this.inquiryId, null, InquirySessionConfig.INSTANCE.m27221a(), null, null, 48, null);
        }
        if (nextStepM17004c instanceof NextStep.Selfie) {
            return C11846a.m45838H((NextStep.Selfie) nextStepM17004c, this.authorization, this.inquiryId, InquirySessionConfig.INSTANCE.m27221a(), null, null, 24, null);
        }
        if (nextStepM17004c instanceof NextStep.Document) {
            return C11846a.m45835E((NextStep.Document) nextStepM17004c, this.authorization, this.inquiryId, InquirySessionConfig.INSTANCE.m27221a(), null, null, 24, null);
        }
        if (nextStepM17004c instanceof NextStep.Complete) {
            return C11846a.m45834D((NextStep.Complete) nextStepM17004c, this.authorization, this.inquiryId, "fake_status", null, InquirySessionConfig.INSTANCE.m27221a(), null, null, 32, null);
        }
        if (nextStepM17004c instanceof NextStep.Integration) {
            return C11846a.m45837G((NextStep.Integration) nextStepM17004c, this.authorization, this.inquiryId, "fake_status", InquirySessionConfig.INSTANCE.m27221a(), null, null, 48, null);
        }
        if (!Intrinsics.m30301c(nextStepM17004c, NextStep.Unknown.INSTANCE)) {
            throw new C13944l();
        }
        throw new IllegalArgumentException("Unknown type for step " + nextStepM17004c.getName());
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAuthorization() {
        return this.authorization;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final NextStep m17004c() {
        return this.steps.get(m17005d());
    }

    /* JADX INFO: renamed from: d */
    public final int m17005d() {
        Integer num = (Integer) this.savedStateHandle.m3690b("current_fallback_mode_step_index");
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getInquiryId() {
        return this.inquiryId;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final NextStep m17007f() {
        if (m17005d() == C7220p.m30217m(this.steps)) {
            return null;
        }
        m17009h(m17005d() + 1);
        return this.steps.get(m17005d());
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final NextStep m17008g() {
        if (m17005d() == 0) {
            return null;
        }
        m17009h(m17005d() - 1);
        return this.steps.get(m17005d());
    }

    /* JADX INFO: renamed from: h */
    public final void m17009h(int i10) {
        this.savedStateHandle.m3697i("current_fallback_mode_step_index", Integer.valueOf(i10));
    }
}
