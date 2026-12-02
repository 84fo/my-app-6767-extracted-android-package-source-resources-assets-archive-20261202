package p134fl;

import mv.C8401h0;
import mv.InterfaceC8387a0;
import p340ok.C9721q;

/* JADX INFO: renamed from: fl.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5241a implements InterfaceC8387a0 {

    /* JADX INFO: renamed from: a */
    public final String f20759a;

    public C5241a(String str) {
        this.f20759a = str;
    }

    @Override // mv.InterfaceC8387a0
    public C8401h0 intercept(InterfaceC8387a0.a aVar) {
        C9721q.m38942b("rbx.platform", "UserAgentInterceptor.intercept()");
        return aVar.mo34176a(aVar.mo34178h().m34379j().m34395m("User-Agent", this.f20759a).m34384b());
    }
}
