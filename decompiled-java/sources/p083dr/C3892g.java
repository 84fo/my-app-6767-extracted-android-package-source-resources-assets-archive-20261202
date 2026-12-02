package p083dr;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: dr.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C3892g implements InterfaceC12697d<InterfaceC3890e> {

    /* JADX INFO: renamed from: a */
    public final C3891f f16395a;

    public C3892g(C3891f c3891f) {
        this.f16395a = c3891f;
    }

    /* JADX INFO: renamed from: a */
    public static C3892g m19871a(C3891f c3891f) {
        return new C3892g(c3891f);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC3890e m19872b(C3891f c3891f) {
        return (InterfaceC3890e) C12701h.m48415e(c3891f.getExternalInquiryController());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC3890e get() {
        return m19872b(this.f16395a);
    }
}
