package p113eq;

import android.content.Context;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import er.C4468c;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import p143g.AbstractC5477d;
import p253kq.C7334c;
import p543wt.InterfaceC12702i;
import to.C11430e;

/* JADX INFO: renamed from: eq.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C4464q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC5477d<PassportNfcReaderConfig>> f18158a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f18159b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C7334c> f18160c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C4468c> f18161d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C11430e> f18162e;

    public C4464q(InterfaceC12702i<AbstractC5477d<PassportNfcReaderConfig>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C7334c> interfaceC12702i3, InterfaceC12702i<C4468c> interfaceC12702i4, InterfaceC12702i<C11430e> interfaceC12702i5) {
        this.f18158a = interfaceC12702i;
        this.f18159b = interfaceC12702i2;
        this.f18160c = interfaceC12702i3;
        this.f18161d = interfaceC12702i4;
        this.f18162e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C4464q m21637a(InterfaceC12702i<AbstractC5477d<PassportNfcReaderConfig>> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C7334c> interfaceC12702i3, InterfaceC12702i<C4468c> interfaceC12702i4, InterfaceC12702i<C11430e> interfaceC12702i5) {
        return new C4464q(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C4463p m21638c(AbstractC5477d<PassportNfcReaderConfig> abstractC5477d, Context context, C7334c c7334c, C4468c c4468c, C11430e c11430e, String str, MrzKey mrzKey, PassportNfcStrings passportNfcStrings, List<? extends EnumC4450c> list, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable Integer num, @Nullable GovernmentIdNfcScan.GovernmentIdNfcScanStyles governmentIdNfcScanStyles) {
        return new C4463p(abstractC5477d, context, c7334c, c4468c, c11430e, str, mrzKey, passportNfcStrings, list, uiStepStyle, num, governmentIdNfcScanStyles);
    }

    /* JADX INFO: renamed from: b */
    public C4463p m21639b(String str, MrzKey mrzKey, PassportNfcStrings passportNfcStrings, List<? extends EnumC4450c> list, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable Integer num, @Nullable GovernmentIdNfcScan.GovernmentIdNfcScanStyles governmentIdNfcScanStyles) {
        return m21638c(this.f18158a.get(), this.f18159b.get(), this.f18160c.get(), this.f18161d.get(), this.f18162e.get(), str, mrzKey, passportNfcStrings, list, uiStepStyle, num, governmentIdNfcScanStyles);
    }
}
