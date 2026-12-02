package p136fp;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p483un.C11801c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11008a0;

/* JADX INFO: renamed from: fp.w0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5333w0 implements InterfaceC12697d<C5331v0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f21010a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11008a0.a> f21011b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C11801c.a> f21012c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C6664b> f21013d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<TrackingEventsLogger> f21014e;

    public C5333w0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i5) {
        this.f21010a = interfaceC12702i;
        this.f21011b = interfaceC12702i2;
        this.f21012c = interfaceC12702i3;
        this.f21013d = interfaceC12702i4;
        this.f21014e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C5333w0 m24557a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i5) {
        return new C5333w0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C5331v0 m24558c(Context context, C11008a0.a aVar, C11801c.a aVar2, C6664b c6664b, TrackingEventsLogger trackingEventsLogger) {
        return new C5331v0(context, aVar, aVar2, c6664b, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5331v0 get() {
        return m24558c(this.f21010a.get(), this.f21011b.get(), this.f21012c.get(), this.f21013d.get(), this.f21014e.get());
    }
}
