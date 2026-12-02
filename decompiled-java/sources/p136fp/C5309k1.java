package p136fp;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p483un.C11801c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11008a0;

/* JADX INFO: renamed from: fp.k1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5309k1 implements InterfaceC12697d<C5306j1> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f20919a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11008a0.a> f20920b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C11801c.a> f20921c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C6664b> f20922d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<TrackingEventsLogger> f20923e;

    public C5309k1(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i5) {
        this.f20919a = interfaceC12702i;
        this.f20920b = interfaceC12702i2;
        this.f20921c = interfaceC12702i3;
        this.f20922d = interfaceC12702i4;
        this.f20923e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C5309k1 m24472a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i5) {
        return new C5309k1(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C5306j1 m24473c(Context context, C11008a0.a aVar, C11801c.a aVar2, C6664b c6664b, TrackingEventsLogger trackingEventsLogger) {
        return new C5306j1(context, aVar, aVar2, c6664b, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5306j1 get() {
        return m24473c(this.f20919a.get(), this.f20920b.get(), this.f20921c.get(), this.f20922d.get(), this.f20923e.get());
    }
}
