package p044c8;

import p098e8.InterfaceC4097b;
import p192i8.InterfaceC6453e;
import p213j8.C6769r;
import p213j8.C6773v;
import p290m8.InterfaceC7899a;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: c8.v */
/* JADX INFO: loaded from: classes.dex */
public final class C1516v implements InterfaceC4097b<C1514t> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<InterfaceC7899a> f6401a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<InterfaceC7899a> f6402b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406a<InterfaceC6453e> f6403c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13406a<C6769r> f6404d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13406a<C6773v> f6405e;

    public C1516v(InterfaceC13406a<InterfaceC7899a> interfaceC13406a, InterfaceC13406a<InterfaceC7899a> interfaceC13406a2, InterfaceC13406a<InterfaceC6453e> interfaceC13406a3, InterfaceC13406a<C6769r> interfaceC13406a4, InterfaceC13406a<C6773v> interfaceC13406a5) {
        this.f6401a = interfaceC13406a;
        this.f6402b = interfaceC13406a2;
        this.f6403c = interfaceC13406a3;
        this.f6404d = interfaceC13406a4;
        this.f6405e = interfaceC13406a5;
    }

    /* JADX INFO: renamed from: a */
    public static C1516v m8234a(InterfaceC13406a<InterfaceC7899a> interfaceC13406a, InterfaceC13406a<InterfaceC7899a> interfaceC13406a2, InterfaceC13406a<InterfaceC6453e> interfaceC13406a3, InterfaceC13406a<C6769r> interfaceC13406a4, InterfaceC13406a<C6773v> interfaceC13406a5) {
        return new C1516v(interfaceC13406a, interfaceC13406a2, interfaceC13406a3, interfaceC13406a4, interfaceC13406a5);
    }

    /* JADX INFO: renamed from: c */
    public static C1514t m8235c(InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2, InterfaceC6453e interfaceC6453e, C6769r c6769r, C6773v c6773v) {
        return new C1514t(interfaceC7899a, interfaceC7899a2, interfaceC6453e, c6769r, c6773v);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1514t get() {
        return m8235c(this.f6401a.get(), this.f6402b.get(), this.f6403c.get(), this.f6404d.get(), this.f6405e.get());
    }
}
