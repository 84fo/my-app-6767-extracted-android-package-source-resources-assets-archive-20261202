package es;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p083dr.C3888c;
import p113eq.C4463p;
import p137fq.C5382n1;
import p253kq.C7334c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import p630zp.C13906u;
import to.C11430e;

/* JADX INFO: renamed from: es.w6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4652w6 implements InterfaceC12697d<C4620s6> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f18791a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C4463p.a> f18792b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C13906u.a> f18793c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C7334c> f18794d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C4583o1.a> f18795e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<C4660x6.a> f18796f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<C6664b> f18797g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC12702i<C5382n1> f18798h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC12702i<C4551k1> f18799i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC12702i<C3888c> f18800j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC12702i<C11430e> f18801k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC12702i<TrackingEventsLogger> f18802l;

    public C4652w6(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C4463p.a> interfaceC12702i2, InterfaceC12702i<C13906u.a> interfaceC12702i3, InterfaceC12702i<C7334c> interfaceC12702i4, InterfaceC12702i<C4583o1.a> interfaceC12702i5, InterfaceC12702i<C4660x6.a> interfaceC12702i6, InterfaceC12702i<C6664b> interfaceC12702i7, InterfaceC12702i<C5382n1> interfaceC12702i8, InterfaceC12702i<C4551k1> interfaceC12702i9, InterfaceC12702i<C3888c> interfaceC12702i10, InterfaceC12702i<C11430e> interfaceC12702i11, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i12) {
        this.f18791a = interfaceC12702i;
        this.f18792b = interfaceC12702i2;
        this.f18793c = interfaceC12702i3;
        this.f18794d = interfaceC12702i4;
        this.f18795e = interfaceC12702i5;
        this.f18796f = interfaceC12702i6;
        this.f18797g = interfaceC12702i7;
        this.f18798h = interfaceC12702i8;
        this.f18799i = interfaceC12702i9;
        this.f18800j = interfaceC12702i10;
        this.f18801k = interfaceC12702i11;
        this.f18802l = interfaceC12702i12;
    }

    /* JADX INFO: renamed from: a */
    public static C4652w6 m22217a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C4463p.a> interfaceC12702i2, InterfaceC12702i<C13906u.a> interfaceC12702i3, InterfaceC12702i<C7334c> interfaceC12702i4, InterfaceC12702i<C4583o1.a> interfaceC12702i5, InterfaceC12702i<C4660x6.a> interfaceC12702i6, InterfaceC12702i<C6664b> interfaceC12702i7, InterfaceC12702i<C5382n1> interfaceC12702i8, InterfaceC12702i<C4551k1> interfaceC12702i9, InterfaceC12702i<C3888c> interfaceC12702i10, InterfaceC12702i<C11430e> interfaceC12702i11, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i12) {
        return new C4652w6(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7, interfaceC12702i8, interfaceC12702i9, interfaceC12702i10, interfaceC12702i11, interfaceC12702i12);
    }

    /* JADX INFO: renamed from: c */
    public static C4620s6 m22218c(Context context, C4463p.a aVar, C13906u.a aVar2, C7334c c7334c, C4583o1.a aVar3, C4660x6.a aVar4, C6664b c6664b, C5382n1 c5382n1, C4551k1 c4551k1, C3888c c3888c, C11430e c11430e, TrackingEventsLogger trackingEventsLogger) {
        return new C4620s6(context, aVar, aVar2, c7334c, aVar3, aVar4, c6664b, c5382n1, c4551k1, c3888c, c11430e, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4620s6 get() {
        return m22218c(this.f18791a.get(), this.f18792b.get(), this.f18793c.get(), this.f18794d.get(), this.f18795e.get(), this.f18796f.get(), this.f18797g.get(), this.f18798h.get(), this.f18799i.get(), this.f18800j.get(), this.f18801k.get(), this.f18802l.get());
    }
}
