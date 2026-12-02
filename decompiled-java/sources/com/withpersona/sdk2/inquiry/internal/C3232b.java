package com.withpersona.sdk2.inquiry.internal;

import com.withpersona.sdk2.inquiry.network.dto.InquirySessionDataWrapper;
import np.C8932c;
import org.jetbrains.annotations.Nullable;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C3232b implements C3230a.a {

    /* JADX INFO: renamed from: a */
    public final C8932c f13224a;

    public C3232b(C8932c c8932c) {
        this.f13224a = c8932c;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C3230a.a> m16838b(C8932c c8932c) {
        return C12698e.m48403a(new C3232b(c8932c));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.C3230a.a
    /* JADX INFO: renamed from: a */
    public C3230a mo16831a(String str, @Nullable InquirySessionDataWrapper inquirySessionDataWrapper) {
        return this.f13224a.m36624b(str, inquirySessionDataWrapper);
    }
}
