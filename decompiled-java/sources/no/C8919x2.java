package no;

import android.content.Context;
import com.withpersona.sdk2.inquiry.document.network.C3204a;
import com.withpersona.sdk2.inquiry.document.network.C3206c;
import com.withpersona.sdk2.inquiry.document.network.C3208e;
import com.withpersona.sdk2.inquiry.document.network.C3210g;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p083dr.C3888c;
import p137fq.C5382n1;
import p265l6.InterfaceC7468s;
import p366po.C10090a;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: no.x2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8919x2 implements InterfaceC12697d<C8907u2> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC7468s> f33998a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<Context> f33999b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C5382n1> f34000c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C8828c> f34001d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C8923y2.b> f34002e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<C3204a.a> f34003f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<C3208e.a> f34004g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC12702i<C3206c.a> f34005h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC12702i<C10090a.a> f34006i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC12702i<C3210g.a> f34007j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC12702i<C6664b> f34008k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC12702i<C3888c> f34009l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC12702i<TrackingEventsLogger> f34010m;

    public C8919x2(InterfaceC12702i<InterfaceC7468s> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C5382n1> interfaceC12702i3, InterfaceC12702i<C8828c> interfaceC12702i4, InterfaceC12702i<C8923y2.b> interfaceC12702i5, InterfaceC12702i<C3204a.a> interfaceC12702i6, InterfaceC12702i<C3208e.a> interfaceC12702i7, InterfaceC12702i<C3206c.a> interfaceC12702i8, InterfaceC12702i<C10090a.a> interfaceC12702i9, InterfaceC12702i<C3210g.a> interfaceC12702i10, InterfaceC12702i<C6664b> interfaceC12702i11, InterfaceC12702i<C3888c> interfaceC12702i12, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i13) {
        this.f33998a = interfaceC12702i;
        this.f33999b = interfaceC12702i2;
        this.f34000c = interfaceC12702i3;
        this.f34001d = interfaceC12702i4;
        this.f34002e = interfaceC12702i5;
        this.f34003f = interfaceC12702i6;
        this.f34004g = interfaceC12702i7;
        this.f34005h = interfaceC12702i8;
        this.f34006i = interfaceC12702i9;
        this.f34007j = interfaceC12702i10;
        this.f34008k = interfaceC12702i11;
        this.f34009l = interfaceC12702i12;
        this.f34010m = interfaceC12702i13;
    }

    /* JADX INFO: renamed from: a */
    public static C8919x2 m36574a(InterfaceC12702i<InterfaceC7468s> interfaceC12702i, InterfaceC12702i<Context> interfaceC12702i2, InterfaceC12702i<C5382n1> interfaceC12702i3, InterfaceC12702i<C8828c> interfaceC12702i4, InterfaceC12702i<C8923y2.b> interfaceC12702i5, InterfaceC12702i<C3204a.a> interfaceC12702i6, InterfaceC12702i<C3208e.a> interfaceC12702i7, InterfaceC12702i<C3206c.a> interfaceC12702i8, InterfaceC12702i<C10090a.a> interfaceC12702i9, InterfaceC12702i<C3210g.a> interfaceC12702i10, InterfaceC12702i<C6664b> interfaceC12702i11, InterfaceC12702i<C3888c> interfaceC12702i12, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i13) {
        return new C8919x2(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7, interfaceC12702i8, interfaceC12702i9, interfaceC12702i10, interfaceC12702i11, interfaceC12702i12, interfaceC12702i13);
    }

    /* JADX INFO: renamed from: c */
    public static C8907u2 m36575c(InterfaceC7468s interfaceC7468s, Context context, C5382n1 c5382n1, C8828c c8828c, C8923y2.b bVar, C3204a.a aVar, C3208e.a aVar2, C3206c.a aVar3, C10090a.a aVar4, C3210g.a aVar5, C6664b c6664b, C3888c c3888c, TrackingEventsLogger trackingEventsLogger) {
        return new C8907u2(interfaceC7468s, context, c5382n1, c8828c, bVar, aVar, aVar2, aVar3, aVar4, aVar5, c6664b, c3888c, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8907u2 get() {
        return m36575c(this.f33998a.get(), this.f33999b.get(), this.f34000c.get(), this.f34001d.get(), this.f34002e.get(), this.f34003f.get(), this.f34004g.get(), this.f34005h.get(), this.f34006i.get(), this.f34007j.get(), this.f34008k.get(), this.f34009l.get(), this.f34010m.get());
    }
}
