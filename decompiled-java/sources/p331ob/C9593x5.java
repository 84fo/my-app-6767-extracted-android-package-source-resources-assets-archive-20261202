package p331ob;

import android.content.Context;
import backtraceio.library.services.BacktraceMetrics;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import p329o9.C9168p;
import p329o9.C9189w;
import p329o9.C9192x;
import p329o9.C9198z;
import p329o9.InterfaceC9195y;
import p457tb.InterfaceC11282f;

/* JADX INFO: renamed from: ob.x5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9593x5 {

    /* JADX INFO: renamed from: d */
    public static C9593x5 f36134d;

    /* JADX INFO: renamed from: a */
    public final C9397l7 f36135a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9195y f36136b;

    /* JADX INFO: renamed from: c */
    public final AtomicLong f36137c = new AtomicLong(-1);

    public C9593x5(Context context, C9397l7 c9397l7) {
        this.f36136b = C9192x.m37537b(context, C9198z.m37545a().m37548b("measurement:api").m37547a());
        this.f36135a = c9397l7;
    }

    /* JADX INFO: renamed from: a */
    public static C9593x5 m38478a(C9397l7 c9397l7) {
        if (f36134d == null) {
            f36134d = new C9593x5(c9397l7.mo38004d(), c9397l7);
        }
        return f36134d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m38479b(int i10, int i11, long j10, long j11, int i12) {
        final long jMo46535b = this.f36135a.mo38005e().mo46535b();
        AtomicLong atomicLong = this.f36137c;
        if (atomicLong.get() != -1 && jMo46535b - atomicLong.get() <= BacktraceMetrics.defaultTimeIntervalMs) {
            return;
        }
        this.f36136b.mo37543g(new C9189w(0, Arrays.asList(new C9168p(36301, i11, 0, j10, j11, null, null, 0, i12)))).mo12261e(new InterfaceC11282f() { // from class: ob.w5
            @Override // p457tb.InterfaceC11282f
            public final /* synthetic */ void onFailure(Exception exc) {
                this.f36112a.m38480c(jMo46535b, exc);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m38480c(long j10, Exception exc) {
        this.f36137c.set(j10);
    }
}
