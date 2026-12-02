package p136fp;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p057cp.GovernmentIdHintWorker;
import p180hq.C6286i;
import p228js.C6917b;
import p483un.C11801c;
import p509vo.GovernmentIdAnalyzeWorker;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11008a0;

/* JADX INFO: renamed from: fp.n0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5315n0 implements InterfaceC12697d<C5313m0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f20953a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<GovernmentIdAnalyzeWorker.a> f20954b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<GovernmentIdHintWorker.b> f20955c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C6917b.a> f20956d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C11008a0.a> f20957e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<C11801c.a> f20958f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<C6664b> f20959g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC12702i<TrackingEventsLogger> f20960h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC12702i<C6286i.a> f20961i;

    public C5315n0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<GovernmentIdAnalyzeWorker.a> interfaceC12702i2, InterfaceC12702i<GovernmentIdHintWorker.b> interfaceC12702i3, InterfaceC12702i<C6917b.a> interfaceC12702i4, InterfaceC12702i<C11008a0.a> interfaceC12702i5, InterfaceC12702i<C11801c.a> interfaceC12702i6, InterfaceC12702i<C6664b> interfaceC12702i7, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i8, InterfaceC12702i<C6286i.a> interfaceC12702i9) {
        this.f20953a = interfaceC12702i;
        this.f20954b = interfaceC12702i2;
        this.f20955c = interfaceC12702i3;
        this.f20956d = interfaceC12702i4;
        this.f20957e = interfaceC12702i5;
        this.f20958f = interfaceC12702i6;
        this.f20959g = interfaceC12702i7;
        this.f20960h = interfaceC12702i8;
        this.f20961i = interfaceC12702i9;
    }

    /* JADX INFO: renamed from: a */
    public static C5315n0 m24537a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<GovernmentIdAnalyzeWorker.a> interfaceC12702i2, InterfaceC12702i<GovernmentIdHintWorker.b> interfaceC12702i3, InterfaceC12702i<C6917b.a> interfaceC12702i4, InterfaceC12702i<C11008a0.a> interfaceC12702i5, InterfaceC12702i<C11801c.a> interfaceC12702i6, InterfaceC12702i<C6664b> interfaceC12702i7, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i8, InterfaceC12702i<C6286i.a> interfaceC12702i9) {
        return new C5315n0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7, interfaceC12702i8, interfaceC12702i9);
    }

    /* JADX INFO: renamed from: c */
    public static C5313m0 m24538c(Context context, GovernmentIdAnalyzeWorker.a aVar, GovernmentIdHintWorker.b bVar, C6917b.a aVar2, C11008a0.a aVar3, C11801c.a aVar4, C6664b c6664b, TrackingEventsLogger trackingEventsLogger, C6286i.a aVar5) {
        return new C5313m0(context, aVar, bVar, aVar2, aVar3, aVar4, c6664b, trackingEventsLogger, aVar5);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5313m0 get() {
        return m24538c(this.f20953a.get(), this.f20954b.get(), this.f20955c.get(), this.f20956d.get(), this.f20957e.get(), this.f20958f.get(), this.f20959g.get(), this.f20960h.get(), this.f20961i.get());
    }
}
