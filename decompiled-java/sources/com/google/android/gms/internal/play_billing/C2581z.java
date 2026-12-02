package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z */
/* JADX INFO: loaded from: classes.dex */
public final class C2581z {

    /* JADX INFO: renamed from: a */
    public final AbstractC2329c0 f9595a;

    /* JADX INFO: renamed from: b */
    public boolean f9596b;

    /* JADX INFO: renamed from: c */
    public long f9597c;

    /* JADX INFO: renamed from: d */
    public long f9598d;

    public C2581z(AbstractC2329c0 abstractC2329c0) {
        C2559x.m12196c(abstractC2329c0, "ticker");
        this.f9595a = abstractC2329c0;
    }

    /* JADX INFO: renamed from: b */
    public static C2581z m12228b(AbstractC2329c0 abstractC2329c0) {
        C2581z c2581z = new C2581z(abstractC2329c0);
        c2581z.m12232e();
        return c2581z;
    }

    /* JADX INFO: renamed from: c */
    public static C2581z m12229c(AbstractC2329c0 abstractC2329c0) {
        return new C2581z(abstractC2329c0);
    }

    /* JADX INFO: renamed from: a */
    public final long m12230a(TimeUnit timeUnit) {
        return timeUnit.convert(m12235h(), TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: d */
    public final C2581z m12231d() {
        this.f9597c = 0L;
        this.f9596b = false;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C2581z m12232e() {
        C2559x.m12198e(!this.f9596b, "This stopwatch is already running.");
        this.f9596b = true;
        this.f9598d = this.f9595a.mo11650a();
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C2581z m12233f() {
        long jMo11650a = this.f9595a.mo11650a();
        C2559x.m12198e(this.f9596b, "This stopwatch is already stopped.");
        this.f9596b = false;
        this.f9597c += jMo11650a - this.f9598d;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12234g() {
        return this.f9596b;
    }

    /* JADX INFO: renamed from: h */
    public final long m12235h() {
        return this.f9596b ? (this.f9595a.mo11650a() - this.f9598d) + this.f9597c : this.f9597c;
    }

    public final String toString() {
        String str;
        long jM12235h = m12235h();
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jM12235h, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jM12235h, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jM12235h, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jM12235h, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jM12235h, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jM12235h, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jM12235h / timeUnit2.convert(1L, timeUnit)));
        switch (C2570y.f9588a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return str2 + " " + str;
    }
}
