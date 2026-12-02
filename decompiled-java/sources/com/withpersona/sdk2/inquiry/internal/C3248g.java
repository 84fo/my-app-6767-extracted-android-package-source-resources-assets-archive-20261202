package com.withpersona.sdk2.inquiry.internal;

import np.C8948k;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C3248g implements C3237f.a {

    /* JADX INFO: renamed from: a */
    public final C8948k f13709a;

    public C3248g(C8948k c8948k) {
        this.f13709a = c8948k;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC12702i<C3237f.a> m17012a(C8948k c8948k) {
        return C12698e.m48403a(new C3248g(c8948k));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.C3237f.a
    public C3237f create(String str) {
        return this.f13709a.m36658b(str);
    }
}
