package com.withpersona.sdk2.inquiry.internal;

import hr.InquirySessionConfig;
import np.C8937e0;
import np.EnumC8933c0;
import org.jetbrains.annotations.Nullable;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C3272o implements C3255n.b {

    /* JADX INFO: renamed from: a */
    public final C8937e0 f14232a;

    public C3272o(C8937e0 c8937e0) {
        this.f14232a = c8937e0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C3255n.b> m17478b(C8937e0 c8937e0) {
        return C12698e.m48403a(new C3272o(c8937e0));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.C3255n.b
    /* JADX INFO: renamed from: a */
    public C3255n mo17294a(String str, @Nullable String str2, String str3, EnumC8933c0 enumC8933c0, InquirySessionConfig inquirySessionConfig, boolean z10) {
        return this.f14232a.m36632b(str, str2, str3, enumC8933c0, inquirySessionConfig, z10);
    }
}
