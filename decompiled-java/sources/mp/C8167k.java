package mp;

import android.content.Context;
import androidx.p637lifecycle.C0703l0;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import ir.C6664b;
import p019av.InterfaceC1021p0;
import p279lp.C7650c;
import p279lp.C7669v;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mp.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C8167k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f30489a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C6664b> f30490b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C7650c.a> f30491c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<TrackingEventsLogger> f30492d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<InterfaceC1021p0> f30493e;

    public C8167k(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C6664b> interfaceC12702i2, InterfaceC12702i<C7650c.a> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i5) {
        this.f30489a = interfaceC12702i;
        this.f30490b = interfaceC12702i2;
        this.f30491c = interfaceC12702i3;
        this.f30492d = interfaceC12702i4;
        this.f30493e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C8167k m33167a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C6664b> interfaceC12702i2, InterfaceC12702i<C7650c.a> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i5) {
        return new C8167k(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C8166j m33168c(C7669v.Input input, C0703l0 c0703l0, Context context, C6664b c6664b, C7650c.a aVar, TrackingEventsLogger trackingEventsLogger, InterfaceC1021p0 interfaceC1021p0) {
        return new C8166j(input, c0703l0, context, c6664b, aVar, trackingEventsLogger, interfaceC1021p0);
    }

    /* JADX INFO: renamed from: b */
    public C8166j m33169b(C7669v.Input input, C0703l0 c0703l0) {
        return m33168c(input, c0703l0, this.f30489a.get(), this.f30490b.get(), this.f30491c.get(), this.f30492d.get(), this.f30493e.get());
    }
}
