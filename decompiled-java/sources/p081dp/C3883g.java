package p081dp;

import android.content.Context;
import ar.InterfaceC0925a;
import com.withpersona.sdk2.inquiry.governmentid.network.InterfaceC3224b;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import fr.InterfaceC5419a;
import org.jetbrains.annotations.Nullable;
import p543wt.InterfaceC12702i;
import p599yn.InterfaceC13301a;
import sn.C11060v;
import so.InterfaceC11070a;

/* JADX INFO: renamed from: dp.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C3883g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f16372a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC3224b> f16373b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC0925a> f16374c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<InterfaceC11070a> f16375d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<InterfaceC5419a> f16376e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<InterfaceC13301a> f16377f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<TrackingEventsLogger> f16378g;

    public C3883g(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC3224b> interfaceC12702i2, InterfaceC12702i<InterfaceC0925a> interfaceC12702i3, InterfaceC12702i<InterfaceC11070a> interfaceC12702i4, InterfaceC12702i<InterfaceC5419a> interfaceC12702i5, InterfaceC12702i<InterfaceC13301a> interfaceC12702i6, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i7) {
        this.f16372a = interfaceC12702i;
        this.f16373b = interfaceC12702i2;
        this.f16374c = interfaceC12702i3;
        this.f16375d = interfaceC12702i4;
        this.f16376e = interfaceC12702i5;
        this.f16377f = interfaceC12702i6;
        this.f16378g = interfaceC12702i7;
    }

    /* JADX INFO: renamed from: a */
    public static C3883g m19858a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC3224b> interfaceC12702i2, InterfaceC12702i<InterfaceC0925a> interfaceC12702i3, InterfaceC12702i<InterfaceC11070a> interfaceC12702i4, InterfaceC12702i<InterfaceC5419a> interfaceC12702i5, InterfaceC12702i<InterfaceC13301a> interfaceC12702i6, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i7) {
        return new C3883g(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7);
    }

    /* JADX INFO: renamed from: c */
    public static C3882f m19859c(Context context, String str, String str2, String str3, String str4, InterfaceC3224b interfaceC3224b, @Nullable GovernmentIdRequestArguments governmentIdRequestArguments, InterfaceC0925a interfaceC0925a, InterfaceC11070a interfaceC11070a, InterfaceC5419a interfaceC5419a, @Nullable String str5, C11060v c11060v, InterfaceC13301a interfaceC13301a, TrackingEventsLogger trackingEventsLogger) {
        return new C3882f(context, str, str2, str3, str4, interfaceC3224b, governmentIdRequestArguments, interfaceC0925a, interfaceC11070a, interfaceC5419a, str5, c11060v, interfaceC13301a, trackingEventsLogger);
    }

    /* JADX INFO: renamed from: b */
    public C3882f m19860b(String str, String str2, String str3, String str4, @Nullable GovernmentIdRequestArguments governmentIdRequestArguments, @Nullable String str5, C11060v c11060v) {
        return m19859c(this.f16372a.get(), str, str2, str3, str4, this.f16373b.get(), governmentIdRequestArguments, this.f16374c.get(), this.f16375d.get(), this.f16376e.get(), str5, c11060v, this.f16377f.get(), this.f16378g.get());
    }
}
