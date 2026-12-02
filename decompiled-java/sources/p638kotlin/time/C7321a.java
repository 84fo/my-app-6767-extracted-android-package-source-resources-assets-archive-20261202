package p638kotlin.time;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p635zu.C13959a;
import p635zu.C13961c;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7284c;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.StringsKt;
import su.C11119b;

/* JADX INFO: renamed from: kotlin.time.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b&\b\u0087@\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00017B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0018\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001cH\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\u000fJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010\u000fJ\r\u0010!\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\u000fJ\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u000fJ\u0018\u0010#\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J?\u00105\u001a\u000204*\u00060.j\u0002`/2\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u0010&\u001a\u00020+2\u0006\u00103\u001a\u00020\u000bH\u0002¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u001fR\u0014\u00109\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0005R\u0014\u0010<\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0011\u0010>\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b=\u0010\u0005R\u001a\u0010C\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bA\u0010B\u001a\u0004\b?\u0010@R\u001a\u0010F\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bE\u0010B\u001a\u0004\bD\u0010@R\u001a\u0010I\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bH\u0010B\u001a\u0004\bG\u0010@R\u001a\u0010L\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bK\u0010B\u001a\u0004\bJ\u0010@R\u0011\u0010N\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bM\u0010\u0005R\u0011\u0010P\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bO\u0010\u0005R\u0011\u0010R\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bQ\u0010\u0005R\u0011\u0010T\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bS\u0010\u0005R\u0011\u0010V\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bU\u0010\u0005R\u0011\u0010X\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bW\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006Z"}, m29992d2 = {"Lkotlin/time/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "rawValue", "m", "(J)J", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "H", "(J)Z", "G", "S", "M", "(JJ)J", "thisMillis", "otherNanos", "c", "(JJJ)J", "L", "scale", "O", "(JI)J", BuildConfig.FLAVOR, "N", "(JD)J", "J", "K", "I", "F", "k", "(JJ)I", "Lzu/b;", "unit", "P", "(JLzu/b;)D", "Q", "(JLzu/b;)J", BuildConfig.FLAVOR, "R", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", BuildConfig.FLAVOR, "d", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "a", "D", "value", "C", "(J)Lzu/b;", "storageUnit", "q", "absoluteValue", "r", "(J)I", "getHoursComponent$annotations", "()V", "hoursComponent", "z", "getMinutesComponent$annotations", "minutesComponent", "B", "getSecondsComponent$annotations", "secondsComponent", "A", "getNanosecondsComponent$annotations", "nanosecondsComponent", "s", "inWholeDays", "u", "inWholeHours", "x", "inWholeMinutes", "y", "inWholeSeconds", "w", "inWholeMilliseconds", "v", "inWholeMicroseconds", "b", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7321a implements Comparable<C7321a> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    public static final long f28316c = m30668m(0);

    /* JADX INFO: renamed from: d */
    public static final long f28317d = C7322b.m30692i(4611686018427387903L);

    /* JADX INFO: renamed from: e */
    public static final long f28318e = C7322b.m30692i(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long rawValue;

    /* JADX INFO: renamed from: kotlin.time.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, m29992d2 = {"Lkotlin/time/a$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lkotlin/time/a;", "ZERO", "J", "b", "()J", "INFINITE", "a", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m30682a() {
            return C7321a.f28317d;
        }

        /* JADX INFO: renamed from: b */
        public final long m30683b() {
            return C7321a.f28316c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C7321a(long j10) {
        this.rawValue = j10;
    }

    /* JADX INFO: renamed from: A */
    public static final int m30643A(long j10) {
        if (m30651I(j10)) {
            return 0;
        }
        return (int) (m30649G(j10) ? C7322b.m30696m(m30646D(j10) % ((long) 1000)) : m30646D(j10) % ((long) 1000000000));
    }

    /* JADX INFO: renamed from: B */
    public static final int m30644B(long j10) {
        if (m30651I(j10)) {
            return 0;
        }
        return (int) (m30678y(j10) % ((long) 60));
    }

    /* JADX INFO: renamed from: C */
    public static final EnumC13960b m30645C(long j10) {
        return m30650H(j10) ? EnumC13960b.NANOSECONDS : EnumC13960b.MILLISECONDS;
    }

    /* JADX INFO: renamed from: D */
    public static final long m30646D(long j10) {
        return j10 >> 1;
    }

    /* JADX INFO: renamed from: E */
    public static int m30647E(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m30648F(long j10) {
        return !m30651I(j10);
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m30649G(long j10) {
        return (((int) j10) & 1) == 1;
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m30650H(long j10) {
        return (((int) j10) & 1) == 0;
    }

    /* JADX INFO: renamed from: I */
    public static final boolean m30651I(long j10) {
        return j10 == f28317d || j10 == f28318e;
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m30652J(long j10) {
        return j10 < 0;
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m30653K(long j10) {
        return j10 > 0;
    }

    /* JADX INFO: renamed from: L */
    public static final long m30654L(long j10, long j11) {
        return m30655M(j10, m30661S(j11));
    }

    /* JADX INFO: renamed from: M */
    public static final long m30655M(long j10, long j11) {
        if (m30651I(j10)) {
            if (m30648F(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m30651I(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return m30649G(j10) ? m30664c(j10, m30646D(j10), m30646D(j11)) : m30664c(j10, m30646D(j11), m30646D(j10));
        }
        long jM30646D = m30646D(j10) + m30646D(j11);
        return m30650H(j10) ? C7322b.m30695l(jM30646D) : C7322b.m30693j(jM30646D);
    }

    /* JADX INFO: renamed from: N */
    public static final long m30656N(long j10, double d10) {
        int iM43760c = C11119b.m43760c(d10);
        if (iM43760c == d10) {
            return m30657O(j10, iM43760c);
        }
        EnumC13960b enumC13960bM30645C = m30645C(j10);
        return C7322b.m30698o(m30658P(j10, enumC13960bM30645C) * d10, enumC13960bM30645C);
    }

    /* JADX INFO: renamed from: O */
    public static final long m30657O(long j10, int i10) {
        if (m30651I(j10)) {
            if (i10 != 0) {
                return i10 > 0 ? j10 : m30661S(j10);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i10 == 0) {
            return f28316c;
        }
        long jM30646D = m30646D(j10);
        long j11 = i10;
        long j12 = jM30646D * j11;
        if (!m30650H(j10)) {
            if (j12 / j11 == jM30646D) {
                return C7322b.m30692i(C7285d.m30417l(j12, new C7284c(-4611686018427387903L, 4611686018427387903L)));
            }
            return C11119b.m43759b(jM30646D) * C11119b.m43758a(i10) > 0 ? f28317d : f28318e;
        }
        if (-2147483647L <= jM30646D && jM30646D < 2147483648L) {
            return C7322b.m30694k(j12);
        }
        if (j12 / j11 == jM30646D) {
            return C7322b.m30695l(j12);
        }
        long jM30697n = C7322b.m30697n(jM30646D);
        long j13 = jM30697n * j11;
        long jM30697n2 = C7322b.m30697n((jM30646D - C7322b.m30696m(jM30697n)) * j11) + j13;
        if (j13 / j11 != jM30697n || (jM30697n2 ^ j13) < 0) {
            return C11119b.m43759b(jM30646D) * C11119b.m43758a(i10) > 0 ? f28317d : f28318e;
        }
        return C7322b.m30692i(C7285d.m30417l(jM30697n2, new C7284c(-4611686018427387903L, 4611686018427387903L)));
    }

    /* JADX INFO: renamed from: P */
    public static final double m30658P(long j10, @NotNull EnumC13960b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 == f28317d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j10 == f28318e) {
            return Double.NEGATIVE_INFINITY;
        }
        return C13961c.m52766a(m30646D(j10), m30645C(j10), unit);
    }

    /* JADX INFO: renamed from: Q */
    public static final long m30659Q(long j10, @NotNull EnumC13960b unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 == f28317d) {
            return Long.MAX_VALUE;
        }
        if (j10 == f28318e) {
            return Long.MIN_VALUE;
        }
        return C13961c.m52767b(m30646D(j10), m30645C(j10), unit);
    }

    @NotNull
    /* JADX INFO: renamed from: R */
    public static String m30660R(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f28317d) {
            return "Infinity";
        }
        if (j10 == f28318e) {
            return "-Infinity";
        }
        boolean zM30652J = m30652J(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zM30652J) {
            sb2.append('-');
        }
        long jM30671q = m30671q(j10);
        long jM30673s = m30673s(jM30671q);
        int iM30672r = m30672r(jM30671q);
        int iM30679z = m30679z(jM30671q);
        int iM30644B = m30644B(jM30671q);
        int iM30643A = m30643A(jM30671q);
        int i10 = 0;
        boolean z10 = jM30673s != 0;
        boolean z11 = iM30672r != 0;
        boolean z12 = iM30679z != 0;
        boolean z13 = (iM30644B == 0 && iM30643A == 0) ? false : true;
        if (z10) {
            sb2.append(jM30673s);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM30672r);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM30679z);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iM30644B != 0 || z10 || z11 || z12) {
                m30665d(j10, sb2, iM30644B, iM30643A, 9, "s", false);
            } else if (iM30643A >= 1000000) {
                m30665d(j10, sb2, iM30643A / 1000000, iM30643A % 1000000, 6, "ms", false);
            } else if (iM30643A >= 1000) {
                m30665d(j10, sb2, iM30643A / 1000, iM30643A % 1000, 3, "us", false);
            } else {
                sb2.append(iM30643A);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zM30652J && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: S */
    public static final long m30661S(long j10) {
        return C7322b.m30691h(-m30646D(j10), ((int) j10) & 1);
    }

    /* JADX INFO: renamed from: c */
    public static final long m30664c(long j10, long j11, long j12) {
        long jM30697n = C7322b.m30697n(j12);
        long j13 = j11 + jM30697n;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return C7322b.m30692i(C7285d.m30416k(j13, -4611686018427387903L, 4611686018427387903L));
        }
        return C7322b.m30694k(C7322b.m30696m(j13) + (j12 - C7322b.m30696m(jM30697n)));
    }

    /* JADX INFO: renamed from: d */
    public static final void m30665d(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strY0 = StringsKt.m30523y0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strY0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strY0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strY0, 0, ((i13 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strY0, 0, i15);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C7321a m30666e(long j10) {
        return new C7321a(j10);
    }

    /* JADX INFO: renamed from: k */
    public static int m30667k(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return Intrinsics.m30305g(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return m30652J(j10) ? -i10 : i10;
    }

    /* JADX INFO: renamed from: m */
    public static long m30668m(long j10) {
        if (!C13959a.m52763a()) {
            return j10;
        }
        if (m30650H(j10)) {
            long jM30646D = m30646D(j10);
            if (-4611686018426999999L <= jM30646D && jM30646D < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(m30646D(j10) + " ns is out of nanoseconds range");
        }
        long jM30646D2 = m30646D(j10);
        if (-4611686018427387903L > jM30646D2 || jM30646D2 >= 4611686018427387904L) {
            throw new AssertionError(m30646D(j10) + " ms is out of milliseconds range");
        }
        long jM30646D3 = m30646D(j10);
        if (-4611686018426L > jM30646D3 || jM30646D3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(m30646D(j10) + " ms is denormalized");
    }

    /* JADX INFO: renamed from: o */
    public static boolean m30669o(long j10, Object obj) {
        return (obj instanceof C7321a) && j10 == ((C7321a) obj).getRawValue();
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m30670p(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: q */
    public static final long m30671q(long j10) {
        return m30652J(j10) ? m30661S(j10) : j10;
    }

    /* JADX INFO: renamed from: r */
    public static final int m30672r(long j10) {
        if (m30651I(j10)) {
            return 0;
        }
        return (int) (m30674u(j10) % ((long) 24));
    }

    /* JADX INFO: renamed from: s */
    public static final long m30673s(long j10) {
        return m30659Q(j10, EnumC13960b.DAYS);
    }

    /* JADX INFO: renamed from: u */
    public static final long m30674u(long j10) {
        return m30659Q(j10, EnumC13960b.HOURS);
    }

    /* JADX INFO: renamed from: v */
    public static final long m30675v(long j10) {
        return m30659Q(j10, EnumC13960b.MICROSECONDS);
    }

    /* JADX INFO: renamed from: w */
    public static final long m30676w(long j10) {
        return (m30649G(j10) && m30648F(j10)) ? m30646D(j10) : m30659Q(j10, EnumC13960b.MILLISECONDS);
    }

    /* JADX INFO: renamed from: x */
    public static final long m30677x(long j10) {
        return m30659Q(j10, EnumC13960b.MINUTES);
    }

    /* JADX INFO: renamed from: y */
    public static final long m30678y(long j10) {
        return m30659Q(j10, EnumC13960b.SECONDS);
    }

    /* JADX INFO: renamed from: z */
    public static final int m30679z(long j10) {
        if (m30651I(j10)) {
            return 0;
        }
        return (int) (m30677x(j10) % ((long) 60));
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final /* synthetic */ long getRawValue() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C7321a c7321a) {
        return m30681h(c7321a.getRawValue());
    }

    public boolean equals(Object other) {
        return m30669o(this.rawValue, other);
    }

    /* JADX INFO: renamed from: h */
    public int m30681h(long j10) {
        return m30667k(this.rawValue, j10);
    }

    public int hashCode() {
        return m30647E(this.rawValue);
    }

    @NotNull
    public String toString() {
        return m30660R(this.rawValue);
    }
}
