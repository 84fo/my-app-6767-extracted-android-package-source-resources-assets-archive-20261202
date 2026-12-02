package p113eq;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: eq.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C4465r implements C4463p.a {

    /* JADX INFO: renamed from: a */
    public final C4464q f18163a;

    public C4465r(C4464q c4464q) {
        this.f18163a = c4464q;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C4463p.a> m21640b(C4464q c4464q) {
        return C12698e.m48403a(new C4465r(c4464q));
    }

    @Override // p113eq.C4463p.a
    /* JADX INFO: renamed from: a */
    public C4463p mo21635a(String str, MrzKey mrzKey, PassportNfcStrings passportNfcStrings, List<? extends EnumC4450c> list, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable Integer num, @Nullable GovernmentIdNfcScan.GovernmentIdNfcScanStyles governmentIdNfcScanStyles) {
        return this.f18163a.m21639b(str, mrzKey, passportNfcStrings, list, uiStepStyle, num, governmentIdNfcScanStyles);
    }
}
