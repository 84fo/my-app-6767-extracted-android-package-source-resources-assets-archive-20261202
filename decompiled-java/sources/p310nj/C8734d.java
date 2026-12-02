package p310nj;

import p338oi.InterfaceC9697a;
import p524w7.C12462k;

/* JADX INFO: renamed from: nj.d */
/* JADX INFO: loaded from: classes2.dex */
public class C8734d implements InterfaceC9697a {
    private boolean isInApp;
    private boolean isRetry;
    private String orderId;
    private String packageName;
    private String productId;
    private String token;

    public C8734d(C12462k c12462k, boolean z10, boolean z11) {
        this.packageName = c12462k.m48019d();
        this.productId = C8730b.m35834k(c12462k);
        this.orderId = c12462k.m48017b();
        this.isRetry = z10;
        this.token = c12462k.m48022g();
        this.isInApp = z11;
    }
}
