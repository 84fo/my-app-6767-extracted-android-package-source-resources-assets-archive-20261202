package mq;

import er.C4468c;
import p428rq.PoseInfo;
import p543wt.C12696c;
import p543wt.InterfaceC12702i;
import sn.C11012b1;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: mq.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8197d0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C11012b1> f30610a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C4468c> f30611b;

    public C8197d0(InterfaceC12702i<C11012b1> interfaceC12702i, InterfaceC12702i<C4468c> interfaceC12702i2) {
        this.f30610a = interfaceC12702i;
        this.f30611b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C8197d0 m33225a(InterfaceC12702i<C11012b1> interfaceC12702i, InterfaceC12702i<C4468c> interfaceC12702i2) {
        return new C8197d0(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C8189c0 m33226c(InterfaceC11562a<C11012b1> interfaceC11562a, PoseInfo poseInfo, boolean z10, C8213f0 c8213f0, C4468c c4468c) {
        return new C8189c0(interfaceC11562a, poseInfo, z10, c8213f0, c4468c);
    }

    /* JADX INFO: renamed from: b */
    public C8189c0 m33227b(PoseInfo poseInfo, boolean z10, C8213f0 c8213f0) {
        return m33226c(C12696c.m48399b(this.f30610a), poseInfo, z10, c8213f0, this.f30611b.get());
    }
}
