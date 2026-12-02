package com.withpersona.sdk2.inquiry.internal;

import hr.InquirySessionConfig;
import np.C8959p0;
import org.jetbrains.annotations.Nullable;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C3279v implements C3278u.a {

    /* JADX INFO: renamed from: a */
    public final C8959p0 f14272a;

    public C3279v(C8959p0 c8959p0) {
        this.f14272a = c8959p0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C3278u.a> m17507b(C8959p0 c8959p0) {
        return C12698e.m48403a(new C3279v(c8959p0));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.C3278u.a
    /* JADX INFO: renamed from: a */
    public C3278u mo17505a(String str, @Nullable String str2, String str3, String str4, InquirySessionConfig inquirySessionConfig) {
        return this.f14272a.m36691b(str, str2, str3, str4, inquirySessionConfig);
    }
}
