package p033bq;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: bq.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C1385d implements InterfaceC12697d<C1383b> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f5866a;

    public C1385d(InterfaceC12702i<Context> interfaceC12702i) {
        this.f5866a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C1385d m7596a(InterfaceC12702i<Context> interfaceC12702i) {
        return new C1385d(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C1383b m7597c(Context context) {
        return new C1383b(context);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1383b get() {
        return m7597c(this.f5866a.get());
    }
}
