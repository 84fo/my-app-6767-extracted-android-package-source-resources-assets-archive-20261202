package p427rp;

import np.EnumC8942h;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: rp.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C10790d implements InterfaceC12697d<EnumC8942h> {

    /* JADX INFO: renamed from: a */
    public final C10789c f39906a;

    public C10790d(C10789c c10789c) {
        this.f39906a = c10789c;
    }

    /* JADX INFO: renamed from: a */
    public static C10790d m42439a(C10789c c10789c) {
        return new C10790d(c10789c);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC8942h m42440b(C10789c c10789c) {
        return (EnumC8942h) C12701h.m48415e(c10789c.getEnvironment());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public EnumC8942h get() {
        return m42440b(this.f39906a);
    }
}
