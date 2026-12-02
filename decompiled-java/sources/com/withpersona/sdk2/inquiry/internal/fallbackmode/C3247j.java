package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import java.util.List;
import p427rp.C10797k;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C3247j implements C3246i.a {

    /* JADX INFO: renamed from: a */
    public final C10797k f13708a;

    public C3247j(C10797k c10797k) {
        this.f13708a = c10797k;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C3246i.a> m17011b(C10797k c10797k) {
        return C12698e.m48403a(new C3247j(c10797k));
    }

    @Override // com.withpersona.sdk2.inquiry.internal.fallbackmode.C3246i.a
    /* JADX INFO: renamed from: a */
    public C3246i mo17010a(List<? extends NextStep> list, String str) {
        return this.f13708a.m42463b(list, str);
    }
}
