package p630zp;

import android.content.Context;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import org.jetbrains.annotations.Nullable;
import p143g.AbstractC5477d;
import p253kq.C7334c;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: zp.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C13907v {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC5477d<JpMyNumberNfcReaderConfig>> f50492a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f50493b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C7334c> f50494c;

    public C13907v(InterfaceC12702i<AbstractC5477d<JpMyNumberNfcReaderConfig>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C7334c> interfaceC12702i3) {
        this.f50492a = interfaceC12702i;
        this.f50493b = interfaceC12702i2;
        this.f50494c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C13907v m52602a(InterfaceC12702i<AbstractC5477d<JpMyNumberNfcReaderConfig>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C7334c> interfaceC12702i3) {
        return new C13907v(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C13906u m52603c(AbstractC5477d<JpMyNumberNfcReaderConfig> abstractC5477d, Context context, C7334c c7334c, JpMyNumberNfcValidOperation jpMyNumberNfcValidOperation, JpMyNumberNfcStrings jpMyNumberNfcStrings, @Nullable JpMyNumberNfcScan.TransitionComponents transitionComponents, @Nullable JpMyNumberNfcScan.JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable Integer num, boolean z10) {
        return new C13906u(abstractC5477d, context, c7334c, jpMyNumberNfcValidOperation, jpMyNumberNfcStrings, transitionComponents, jpMyNumberNfcScanStyles, uiStepStyle, num, z10);
    }

    /* JADX INFO: renamed from: b */
    public C13906u m52604b(JpMyNumberNfcValidOperation jpMyNumberNfcValidOperation, JpMyNumberNfcStrings jpMyNumberNfcStrings, @Nullable JpMyNumberNfcScan.TransitionComponents transitionComponents, @Nullable JpMyNumberNfcScan.JpMyNumberNfcScanStyles jpMyNumberNfcScanStyles, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable Integer num, boolean z10) {
        return m52603c(this.f50492a.get(), this.f50493b.get(), this.f50494c.get(), jpMyNumberNfcValidOperation, jpMyNumberNfcStrings, transitionComponents, jpMyNumberNfcScanStyles, uiStepStyle, num, z10);
    }
}
