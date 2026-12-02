package com.withpersona.sdk2.inquiry.internal.fallbackmode;

import android.content.Context;
import hn.C6249w;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.fallbackmode.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C3244g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C6249w> f13700a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f13701b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C3246i.a> f13702c;

    public C3244g(InterfaceC12702i<C6249w> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C3246i.a> interfaceC12702i3) {
        this.f13700a = interfaceC12702i;
        this.f13701b = interfaceC12702i2;
        this.f13702c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C3244g m16998a(InterfaceC12702i<C6249w> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C3246i.a> interfaceC12702i3) {
        return new C3244g(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C3243f m16999c(C6249w c6249w, Context context, C3246i.a aVar, int i10) {
        return new C3243f(c6249w, context, aVar, i10);
    }

    /* JADX INFO: renamed from: b */
    public C3243f m17000b(int i10) {
        return m16999c(this.f13700a.get(), this.f13701b.get(), this.f13702c.get(), i10);
    }
}
