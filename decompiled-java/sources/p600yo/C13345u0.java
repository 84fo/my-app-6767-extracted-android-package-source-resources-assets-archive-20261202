package p600yo;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p057cp.GovernmentIdHintWorker;
import p137fq.C5382n1;
import p228js.C6917b;
import p483un.C11801c;
import p509vo.GovernmentIdAnalyzeWorker;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11008a0;

/* JADX INFO: renamed from: yo.u0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C13345u0 implements InterfaceC12697d<C13343t0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f48790a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C5382n1> f48791b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<GovernmentIdAnalyzeWorker.a> f48792c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<GovernmentIdHintWorker.b> f48793d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C6917b.a> f48794e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<C11008a0.a> f48795f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<C11801c.a> f48796g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC12702i<C6664b> f48797h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC12702i<TrackingEventsLogger> f48798i;

    public C13345u0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C5382n1> interfaceC12702i2, InterfaceC12702i<GovernmentIdAnalyzeWorker.a> interfaceC12702i3, InterfaceC12702i<GovernmentIdHintWorker.b> interfaceC12702i4, InterfaceC12702i<C6917b.a> interfaceC12702i5, InterfaceC12702i<C11008a0.a> interfaceC12702i6, InterfaceC12702i<C11801c.a> interfaceC12702i7, InterfaceC12702i<C6664b> interfaceC12702i8, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i9) {
        this.f48790a = interfaceC12702i;
        this.f48791b = interfaceC12702i2;
        this.f48792c = interfaceC12702i3;
        this.f48793d = interfaceC12702i4;
        this.f48794e = interfaceC12702i5;
        this.f48795f = interfaceC12702i6;
        this.f48796g = interfaceC12702i7;
        this.f48797h = interfaceC12702i8;
        this.f48798i = interfaceC12702i9;
    }

    /* JADX INFO: renamed from: a */
    public static C13345u0 m50924a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C5382n1> interfaceC12702i2, InterfaceC12702i<GovernmentIdAnalyzeWorker.a> interfaceC12702i3, InterfaceC12702i<GovernmentIdHintWorker.b> interfaceC12702i4, InterfaceC12702i<C6917b.a> interfaceC12702i5, InterfaceC12702i<C11008a0.a> interfaceC12702i6, InterfaceC12702i<C11801c.a> interfaceC12702i7, InterfaceC12702i<C6664b> interfaceC12702i8, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i9) {
        return new C13345u0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7, interfaceC12702i8, interfaceC12702i9);
    }

    /* JADX INFO: renamed from: c */
    public static C13343t0 m50925c(Context context, C5382n1 c5382n1, GovernmentIdAnalyzeWorker.a aVar, GovernmentIdHintWorker.b bVar, C6917b.a aVar2, C11008a0.a aVar3, C11801c.a aVar4, C6664b c6664b, TrackingEventsLogger trackingEventsLogger) {
        return new C13343t0(context, c5382n1, aVar, bVar, aVar2, aVar3, aVar4, c6664b, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13343t0 get() {
        return m50925c(this.f48790a.get(), this.f48791b.get(), this.f48792c.get(), this.f48793d.get(), this.f48794e.get(), this.f48795f.get(), this.f48796g.get(), this.f48797h.get(), this.f48798i.get());
    }
}
