package es;

import com.withpersona.sdk2.inquiry.steps.p055ui.components.ClickableStackComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.GovernmentIdNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.MdocComponent;
import com.withpersona.sdk2.inquiry.tracking.model.UiStepButtonType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p397qr.ActionButtonComponent;
import p397qr.C10388d6;
import p397qr.CancelButtonComponent;
import p397qr.CompleteButtonComponent;
import p397qr.InterfaceC10529x5;
import p397qr.SubmitButtonComponent;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: es.m4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lqr/x5;", "Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonType;", "a", "(Lqr/x5;)Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonType;", "ui_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4570m4 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final UiStepButtonType m21994a(@NotNull InterfaceC10529x5 interfaceC10529x5) {
        Intrinsics.checkNotNullParameter(interfaceC10529x5, "<this>");
        if (interfaceC10529x5 instanceof ActionButtonComponent) {
            return UiStepButtonType.Action;
        }
        if (interfaceC10529x5 instanceof CompleteButtonComponent) {
            return UiStepButtonType.Complete;
        }
        if (interfaceC10529x5 instanceof SubmitButtonComponent) {
            return UiStepButtonType.Submit;
        }
        if (interfaceC10529x5 instanceof CancelButtonComponent) {
            return UiStepButtonType.Cancel;
        }
        if (interfaceC10529x5 instanceof ClickableStackComponent) {
            return UiStepButtonType.ClickableStack;
        }
        if (interfaceC10529x5 instanceof C10388d6) {
            return UiStepButtonType.ReusablePersona;
        }
        if (interfaceC10529x5 instanceof GovernmentIdNfcScanComponent) {
            return UiStepButtonType.Nfc;
        }
        if (interfaceC10529x5 instanceof MdocComponent) {
            return UiStepButtonType.Mdoc;
        }
        return null;
    }
}
