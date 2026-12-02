package mq;

import p428rq.PoseInfo;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mq.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8205e0 implements C8189c0.b {

    /* JADX INFO: renamed from: a */
    public final C8197d0 f30629a;

    public C8205e0(C8197d0 c8197d0) {
        this.f30629a = c8197d0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C8189c0.b> m33228b(C8197d0 c8197d0) {
        return C12698e.m48403a(new C8205e0(c8197d0));
    }

    @Override // mq.C8189c0.b
    /* JADX INFO: renamed from: a */
    public C8189c0 mo33215a(C8213f0 c8213f0, PoseInfo poseInfo, boolean z10) {
        return this.f30629a.m33227b(poseInfo, z10, c8213f0);
    }
}
