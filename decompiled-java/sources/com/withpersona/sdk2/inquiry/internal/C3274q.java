package com.withpersona.sdk2.inquiry.internal;

import np.C8947j0;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C3274q implements C3273p.a {

    /* JADX INFO: renamed from: a */
    public final C8947j0 f14239a;

    public C3274q(C8947j0 c8947j0) {
        this.f14239a = c8947j0;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC12702i<C3273p.a> m17482a(C8947j0 c8947j0) {
        return C12698e.m48403a(new C3274q(c8947j0));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.C3273p.a
    public C3273p create(String str) {
        return this.f14239a.m36655b(str);
    }
}
