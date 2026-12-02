package p201ip;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p483un.C11801c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11008a0;

/* JADX INFO: renamed from: ip.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C6647w implements InterfaceC12697d<C6646v> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f25506a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11008a0.a> f25507b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C11801c.a> f25508c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C6664b> f25509d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<TrackingEventsLogger> f25510e;

    public C6647w(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i5) {
        this.f25506a = interfaceC12702i;
        this.f25507b = interfaceC12702i2;
        this.f25508c = interfaceC12702i3;
        this.f25509d = interfaceC12702i4;
        this.f25510e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C6647w m28084a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C11008a0.a> interfaceC12702i2, InterfaceC12702i<C11801c.a> interfaceC12702i3, InterfaceC12702i<C6664b> interfaceC12702i4, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i5) {
        return new C6647w(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C6646v m28085c(Context context, C11008a0.a aVar, C11801c.a aVar2, C6664b c6664b, TrackingEventsLogger trackingEventsLogger) {
        return new C6646v(context, aVar, aVar2, c6664b, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6646v get() {
        return m28085c(this.f25506a.get(), this.f25507b.get(), this.f25508c.get(), this.f25509d.get(), this.f25510e.get());
    }
}
