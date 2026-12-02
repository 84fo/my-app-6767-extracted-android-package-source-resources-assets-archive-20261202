package p509vo;

import android.content.Context;
import er.C4468c;
import p543wt.InterfaceC12702i;
import sn.C11029h0;

/* JADX INFO: renamed from: vo.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C12218p {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f44899a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11029h0> f44900b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C4468c> f44901c;

    public C12218p(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11029h0> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3) {
        this.f44899a = interfaceC12702i;
        this.f44900b = interfaceC12702i2;
        this.f44901c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C12218p m47368a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11029h0> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3) {
        return new C12218p(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static GovernmentIdAnalyzeWorker m47369c(Context context, C11029h0 c11029h0, C4468c c4468c, IdConfig.e eVar, String str) {
        return new GovernmentIdAnalyzeWorker(context, c11029h0, c4468c, eVar, str);
    }

    /* JADX INFO: renamed from: b */
    public GovernmentIdAnalyzeWorker m47370b(IdConfig.e eVar, String str) {
        return m47369c(this.f44899a.get(), this.f44900b.get(), this.f44901c.get(), eVar, str);
    }
}
