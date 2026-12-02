package p427rp;

import com.withpersona.sdk2.inquiry.FallbackMode;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: rp.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C10791e implements InterfaceC12697d<FallbackMode> {

    /* JADX INFO: renamed from: a */
    public final C10789c f39907a;

    public C10791e(C10789c c10789c) {
        this.f39907a = c10789c;
    }

    /* JADX INFO: renamed from: a */
    public static C10791e m42442a(C10789c c10789c) {
        return new C10791e(c10789c);
    }

    /* JADX INFO: renamed from: b */
    public static FallbackMode m42443b(C10789c c10789c) {
        return (FallbackMode) C12701h.m48415e(c10789c.getFallbackMode());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public FallbackMode get() {
        return m42443b(this.f39907a);
    }
}
