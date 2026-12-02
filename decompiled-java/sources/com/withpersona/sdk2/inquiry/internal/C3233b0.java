package com.withpersona.sdk2.inquiry.internal;

import hr.InquirySessionConfig;
import np.C8965s0;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.b0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3233b0 implements C3231a0.a {

    /* JADX INFO: renamed from: a */
    public final C8965s0 f13225a;

    public C3233b0(C8965s0 c8965s0) {
        this.f13225a = c8965s0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C3231a0.a> m16839b(C8965s0 c8965s0) {
        return C12698e.m48403a(new C3233b0(c8965s0));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.C3231a0.a
    /* JADX INFO: renamed from: a */
    public C3231a0 mo16836a(String str, String str2, InquirySessionConfig inquirySessionConfig) {
        return this.f13225a.m36714b(str, str2, inquirySessionConfig);
    }
}
