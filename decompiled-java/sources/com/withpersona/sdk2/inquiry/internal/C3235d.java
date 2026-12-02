package com.withpersona.sdk2.inquiry.internal;

import np.C8934d;
import p485up.InquiryAttributes;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C3235d implements C3234c.a {

    /* JADX INFO: renamed from: a */
    public final C8934d f13232a;

    public C3235d(C8934d c8934d) {
        this.f13232a = c8934d;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C3234c.a> m16844b(C8934d c8934d) {
        return C12698e.m48403a(new C3235d(c8934d));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.C3234c.a
    /* JADX INFO: renamed from: a */
    public C3234c mo16842a(InquiryAttributes inquiryAttributes) {
        return this.f13232a.m36628b(inquiryAttributes);
    }
}
