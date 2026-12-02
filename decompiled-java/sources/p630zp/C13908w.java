package p630zp;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import org.jetbrains.annotations.Nullable;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: zp.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C13908w implements C13906u.a {

    /* JADX INFO: renamed from: a */
    public final C13907v f50495a;

    public C13908w(C13907v c13907v) {
        this.f50495a = c13907v;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C13906u.a> m52605b(C13907v c13907v) {
        return C12698e.m48403a(new C13908w(c13907v));
    }

    @Override // p630zp.C13906u.a
    /* JADX INFO: renamed from: a */
    public C13906u mo52600a(JpMyNumberNfcValidOperation jpMyNumberNfcValidOperation, JpMyNumberNfcStrings jpMyNumberNfcStrings, @Nullable JpMyNumberNfcScan.TransitionComponents transitionComponents, @Nullable JpMyNumberNfcScan.JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable Integer num, boolean z10) {
        return this.f50495a.m52604b(jpMyNumberNfcValidOperation, jpMyNumberNfcStrings, transitionComponents, jpMyNumberNfcScanStyles, uiStepStyle, num, z10);
    }
}
