package p366po;

import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: po.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C10091b implements InterfaceC12697d<C10090a.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC10092c> f37901a;

    public C10091b(InterfaceC12702i<InterfaceC10092c> interfaceC12702i) {
        this.f37901a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C10091b m40263a(InterfaceC12702i<InterfaceC10092c> interfaceC12702i) {
        return new C10091b(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C10090a.a m40264c(InterfaceC10092c interfaceC10092c) {
        return new C10090a.a(interfaceC10092c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C10090a.a get() {
        return m40264c(this.f37901a.get());
    }
}
