package p486uq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import er.C4468c;
import ir.C6663a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p227jr.C6913a;
import p251ko.InterfaceC7187c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: uq.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J§\u0001\u0010\u001d\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H&¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#À\u0006\u0003"}, m29992d2 = {"Luq/g;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "()V", "Ljr/a;", "systemUiController", "Ler/c;", "sdkFilesManager", BuildConfig.FLAVOR, Title.type, "description", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "pendingPageTextVerticalPosition", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "customLoadingAsset", "navBarTitle", "Lir/a;", "navigationState", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;", "styles", "Lkotlin/Function0;", "onBack", "onCancel", "centerSelfieFilePath", "uploadScanningHintText", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "recoverableSubmitError", "onRetrySubmit", "b", "(Ljr/a;Ler/c;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Ljava/lang/String;Lir/a;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$SelfieStepStyle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "root", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11877g {

    /* JADX INFO: renamed from: uq.g$a */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Luq/g$a;", "Lko/c;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Luq/g;", "a", "(Landroid/content/Context;Landroid/view/ViewGroup;)Luq/g;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a extends InterfaceC7187c {
        @NotNull
        /* JADX INFO: renamed from: a */
        InterfaceC11877g mo43611a(@NotNull Context context, @Nullable ViewGroup container);
    }

    /* JADX INFO: renamed from: a */
    void mo45961a();

    /* JADX INFO: renamed from: b */
    void mo45962b(@Nullable C6913a systemUiController, @NotNull C4468c sdkFilesManager, @NotNull String title, @NotNull String description, @NotNull PendingPageTextPosition pendingPageTextVerticalPosition, @Nullable RemoteImage customLoadingAsset, @Nullable String navBarTitle, @NotNull C6663a navigationState, @Nullable StepStyles.SelfieStepStyle styles, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @Nullable String centerSelfieFilePath, @Nullable String uploadScanningHintText, @Nullable InternalErrorInfo recoverableSubmitError, @NotNull Function0<Unit> onRetrySubmit);

    @NotNull
    View getRoot();
}
