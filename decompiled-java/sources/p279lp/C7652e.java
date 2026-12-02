package p279lp;

import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: lp.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C7652e implements C7650c.a {

    /* JADX INFO: renamed from: a */
    public final C7651d f29164a;

    public C7652e(C7651d c7651d) {
        this.f29164a = c7651d;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C7650c.a> m31662b(C7651d c7651d) {
        return C12698e.m48403a(new C7652e(c7651d));
    }

    @Override // p279lp.C7650c.a
    /* JADX INFO: renamed from: a */
    public C7650c mo31656a(String str, String str2, BrowserSelection browserSelection, NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType) {
        return this.f29164a.m31661b(str, str2, browserSelection, integrationStepBrowserType);
    }
}
