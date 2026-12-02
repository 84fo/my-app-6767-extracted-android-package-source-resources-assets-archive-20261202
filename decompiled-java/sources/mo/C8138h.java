package mo;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C8138h implements InterfaceC12697d<InterfaceC8129b> {

    /* JADX INFO: renamed from: a */
    public final C8135e f30416a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C8148r> f30417b;

    public C8138h(C8135e c8135e, InterfaceC12702i<C8148r> interfaceC12702i) {
        this.f30416a = c8135e;
        this.f30417b = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8138h m33086a(C8135e c8135e, InterfaceC12702i<C8148r> interfaceC12702i) {
        return new C8138h(c8135e, interfaceC12702i);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8129b m33087b(C8135e c8135e, C8148r c8148r) {
        return (InterfaceC8129b) C12701h.m48415e(c8135e.m33077c(c8148r));
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8129b get() {
        return m33087b(this.f30416a, this.f30417b.get());
    }
}
