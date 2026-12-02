package p279lp;

import android.content.Context;
import aq.InterfaceC0892b;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import p143g.AbstractC5477d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: lp.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C7651d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f29162a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> f29163b;

    public C7651d(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> interfaceC12702i2) {
        this.f29162a = interfaceC12702i;
        this.f29163b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C7651d m31659a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> interfaceC12702i2) {
        return new C7651d(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C7650c m31660c(Context context, AbstractC5477d<InterfaceC0892b> abstractC5477d, String str, String str2, BrowserSelection browserSelection, NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType) {
        return new C7650c(context, abstractC5477d, str, str2, browserSelection, integrationStepBrowserType);
    }

    /* JADX INFO: renamed from: b */
    public C7650c m31661b(String str, String str2, BrowserSelection browserSelection, NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType) {
        return m31660c(this.f29162a.get(), this.f29163b.get(), str, str2, browserSelection, integrationStepBrowserType);
    }
}
