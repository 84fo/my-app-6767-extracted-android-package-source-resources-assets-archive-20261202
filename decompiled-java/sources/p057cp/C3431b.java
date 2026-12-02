package p057cp;

import android.content.Context;
import p509vo.IdConfig;
import p543wt.InterfaceC12702i;
import sn.C11029h0;

/* JADX INFO: renamed from: cp.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C3431b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f15017a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11029h0> f15018b;

    public C3431b(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11029h0> interfaceC12702i2) {
        this.f15017a = interfaceC12702i;
        this.f15018b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C3431b m18272a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11029h0> interfaceC12702i2) {
        return new C3431b(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static GovernmentIdHintWorker m18273c(Context context, C11029h0 c11029h0, IdConfig.e eVar) {
        return new GovernmentIdHintWorker(context, c11029h0, eVar);
    }

    /* JADX INFO: renamed from: b */
    public GovernmentIdHintWorker m18274b(IdConfig.e eVar) {
        return m18273c(this.f15017a.get(), this.f15018b.get(), eVar);
    }
}
