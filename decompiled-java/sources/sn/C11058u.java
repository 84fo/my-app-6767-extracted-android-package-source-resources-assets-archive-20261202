package sn;

import er.C4468c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: sn.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C11058u implements InterfaceC12697d<C11056t> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C4468c> f40952a;

    public C11058u(InterfaceC12702i<C4468c> interfaceC12702i) {
        this.f40952a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C11058u m43548a(InterfaceC12702i<C4468c> interfaceC12702i) {
        return new C11058u(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C11056t m43549c(C4468c c4468c) {
        return new C11056t(c4468c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11056t get() {
        return m43549c(this.f40952a.get());
    }
}
