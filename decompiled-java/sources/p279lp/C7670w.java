package p279lp;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: lp.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C7670w implements InterfaceC12697d<C7669v> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f29230a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C6664b> f29231b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C7650c.a> f29232c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<TrackingEventsLogger> f29233d;

    public C7670w(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C6664b> interfaceC12702i2, InterfaceC12702i<C7650c.a> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        this.f29230a = interfaceC12702i;
        this.f29231b = interfaceC12702i2;
        this.f29232c = interfaceC12702i3;
        this.f29233d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C7670w m31723a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C6664b> interfaceC12702i2, InterfaceC12702i<C7650c.a> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        return new C7670w(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C7669v m31724c(Context context, C6664b c6664b, C7650c.a aVar, TrackingEventsLogger trackingEventsLogger) {
        return new C7669v(context, c6664b, aVar, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C7669v get() {
        return m31724c(this.f29230a.get(), this.f29231b.get(), this.f29232c.get(), this.f29233d.get());
    }
}
