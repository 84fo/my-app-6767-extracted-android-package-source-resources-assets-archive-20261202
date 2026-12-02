package p396qq;

import android.content.Context;
import ar.InterfaceC0925a;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import fr.InterfaceC5419a;
import java.util.List;
import mq.AbstractC8181b0;
import mq.InterfaceC8359z0;
import org.jetbrains.annotations.Nullable;
import p368pq.C10102a;
import p428rq.C10799b;
import p543wt.InterfaceC12702i;
import p599yn.InterfaceC13301a;
import sn.C11060v;
import so.InterfaceC11070a;

/* JADX INFO: renamed from: qq.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C10355d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f39086a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC10352a> f39087b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC0925a> f39088c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<InterfaceC11070a> f39089d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<InterfaceC5419a> f39090e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<InterfaceC13301a> f39091f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<TrackingEventsLogger> f39092g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC12702i<C10102a> f39093h;

    public C10355d(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC10352a> interfaceC12702i2, InterfaceC12702i<InterfaceC0925a> interfaceC12702i3, InterfaceC12702i<InterfaceC11070a> interfaceC12702i4, InterfaceC12702i<InterfaceC5419a> interfaceC12702i5, InterfaceC12702i<InterfaceC13301a> interfaceC12702i6, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i7, InterfaceC12702i<C10102a> interfaceC12702i8) {
        this.f39086a = interfaceC12702i;
        this.f39087b = interfaceC12702i2;
        this.f39088c = interfaceC12702i3;
        this.f39089d = interfaceC12702i4;
        this.f39090e = interfaceC12702i5;
        this.f39091f = interfaceC12702i6;
        this.f39092g = interfaceC12702i7;
        this.f39093h = interfaceC12702i8;
    }

    /* JADX INFO: renamed from: a */
    public static C10355d m41393a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC10352a> interfaceC12702i2, InterfaceC12702i<InterfaceC0925a> interfaceC12702i3, InterfaceC12702i<InterfaceC11070a> interfaceC12702i4, InterfaceC12702i<InterfaceC5419a> interfaceC12702i5, InterfaceC12702i<InterfaceC13301a> interfaceC12702i6, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i7, InterfaceC12702i<C10102a> interfaceC12702i8) {
        return new C10355d(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7, interfaceC12702i8);
    }

    /* JADX INFO: renamed from: c */
    public static C10354c m41394c(Context context, String str, String str2, InterfaceC8359z0 interfaceC8359z0, List<? extends AbstractC8181b0> list, InterfaceC10352a interfaceC10352a, String str3, String str4, String str5, InterfaceC0925a interfaceC0925a, InterfaceC11070a interfaceC11070a, InterfaceC5419a interfaceC5419a, @Nullable String str6, C11060v c11060v, InterfaceC13301a interfaceC13301a, long j10, TrackingEventsLogger trackingEventsLogger, @Nullable String str7, C10102a c10102a, C10799b c10799b) {
        return new C10354c(context, str, str2, interfaceC8359z0, list, interfaceC10352a, str3, str4, str5, interfaceC0925a, interfaceC11070a, interfaceC5419a, str6, c11060v, interfaceC13301a, j10, trackingEventsLogger, str7, c10102a, c10799b);
    }

    /* JADX INFO: renamed from: b */
    public C10354c m41395b(String str, String str2, InterfaceC8359z0 interfaceC8359z0, List<? extends AbstractC8181b0> list, String str3, String str4, String str5, @Nullable String str6, C11060v c11060v, long j10, @Nullable String str7, C10799b c10799b) {
        return m41394c(this.f39086a.get(), str, str2, interfaceC8359z0, list, this.f39087b.get(), str3, str4, str5, this.f39088c.get(), this.f39089d.get(), this.f39090e.get(), str6, c11060v, this.f39091f.get(), j10, this.f39092g.get(), str7, this.f39093h.get(), c10799b);
    }
}
