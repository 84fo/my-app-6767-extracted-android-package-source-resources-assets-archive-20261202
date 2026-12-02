package p638kotlin.time;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p635zu.C13961c;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import su.C11119b;

/* JADX INFO: renamed from: kotlin.time.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0012\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000e\u001a\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000e\u001a\u001f\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u000e\u001a\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, m29992d2 = {BuildConfig.FLAVOR, "Lzu/b;", "unit", "Lkotlin/time/a;", "p", "(ILzu/b;)J", BuildConfig.FLAVOR, "q", "(JLzu/b;)J", BuildConfig.FLAVOR, "o", "(DLzu/b;)J", "nanos", "n", "(J)J", "millis", "m", "normalNanos", "k", "normalMillis", "i", "normalValue", "unitDiscriminator", "h", "(JI)J", "l", "j", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7322b {
    /* JADX INFO: renamed from: h */
    public static final long m30691h(long j10, int i10) {
        return C7321a.m30668m((j10 << 1) + ((long) i10));
    }

    /* JADX INFO: renamed from: i */
    public static final long m30692i(long j10) {
        return C7321a.m30668m((j10 << 1) + 1);
    }

    /* JADX INFO: renamed from: j */
    public static final long m30693j(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? m30692i(C7285d.m30416k(j10, -4611686018427387903L, 4611686018427387903L)) : m30694k(m30696m(j10));
    }

    /* JADX INFO: renamed from: k */
    public static final long m30694k(long j10) {
        return C7321a.m30668m(j10 << 1);
    }

    /* JADX INFO: renamed from: l */
    public static final long m30695l(long j10) {
        return (-4611686018426999999L > j10 || j10 >= 4611686018427000000L) ? m30692i(m30697n(j10)) : m30694k(j10);
    }

    /* JADX INFO: renamed from: m */
    public static final long m30696m(long j10) {
        return j10 * ((long) 1000000);
    }

    /* JADX INFO: renamed from: n */
    public static final long m30697n(long j10) {
        return j10 / ((long) 1000000);
    }

    /* JADX INFO: renamed from: o */
    public static final long m30698o(double d10, @NotNull EnumC13960b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        double dM52766a = C13961c.m52766a(d10, unit, EnumC13960b.NANOSECONDS);
        if (Double.isNaN(dM52766a)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jM43762e = C11119b.m43762e(dM52766a);
        return (-4611686018426999999L > jM43762e || jM43762e >= 4611686018427000000L) ? m30693j(C11119b.m43762e(C13961c.m52766a(d10, unit, EnumC13960b.MILLISECONDS))) : m30694k(jM43762e);
    }

    /* JADX INFO: renamed from: p */
    public static final long m30699p(int i10, @NotNull EnumC13960b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return unit.compareTo(EnumC13960b.SECONDS) <= 0 ? m30694k(C13961c.m52768c(i10, unit, EnumC13960b.NANOSECONDS)) : m30700q(i10, unit);
    }

    /* JADX INFO: renamed from: q */
    public static final long m30700q(long j10, @NotNull EnumC13960b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        EnumC13960b enumC13960b = EnumC13960b.NANOSECONDS;
        long jM52768c = C13961c.m52768c(4611686018426999999L, enumC13960b, unit);
        return ((-jM52768c) > j10 || j10 > jM52768c) ? m30692i(C7285d.m30416k(C13961c.m52767b(j10, unit, EnumC13960b.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : m30694k(C13961c.m52768c(j10, unit, enumC13960b));
    }
}
