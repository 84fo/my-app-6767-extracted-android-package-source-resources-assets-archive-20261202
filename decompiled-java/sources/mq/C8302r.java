package mq;

import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import p483un.C11814i0;
import p543wt.C12696c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11012b1;
import sn.C11056t;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: mq.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C8302r implements InterfaceC12697d<C8288p> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C11056t> f31251a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11012b1> f31252b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C11814i0> f31253c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<TrackingEventsLogger> f31254d;

    public C8302r(InterfaceC12702i<C11056t> interfaceC12702i, InterfaceC12702i<C11012b1> interfaceC12702i2, InterfaceC12702i<C11814i0> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        this.f31251a = interfaceC12702i;
        this.f31252b = interfaceC12702i2;
        this.f31253c = interfaceC12702i3;
        this.f31254d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C8302r m33890a(InterfaceC12702i<C11056t> interfaceC12702i, InterfaceC12702i<C11012b1> interfaceC12702i2, InterfaceC12702i<C11814i0> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        return new C8302r(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C8288p m33891c(C11056t c11056t, InterfaceC11562a<C11012b1> interfaceC11562a, C11814i0 c11814i0, TrackingEventsLogger trackingEventsLogger) {
        return new C8288p(c11056t, interfaceC11562a, c11814i0, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8288p get() {
        return m33891c(this.f31251a.get(), C12696c.m48399b(this.f31252b), this.f31253c.get(), this.f31254d.get());
    }
}
