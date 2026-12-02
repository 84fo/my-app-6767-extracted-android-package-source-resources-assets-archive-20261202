package p489uu;

import com.github.luben.zstd.BuildConfig;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import p202iu.C6675b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: uu.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\b\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Luu/d;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "bitCount", "b", "(I)I", "f", "()I", "until", "g", "from", "h", "(II)I", BuildConfig.FLAVOR, "c", "()D", "d", "(D)D", "e", "(DD)D", "a", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC11917d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final AbstractC11917d f43651b = C6675b.f25632a.mo28202b();

    /* JADX INFO: renamed from: uu.d$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Luu/d$a;", "Luu/d;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", BuildConfig.FLAVOR, "bitCount", "b", "(I)I", "f", "()I", "until", "g", "from", "h", "(II)I", BuildConfig.FLAVOR, "c", "()D", "d", "(D)D", "e", "(DD)D", "defaultRandom", "Luu/d;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion extends AbstractC11917d implements Serializable {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p489uu.AbstractC11917d
        /* JADX INFO: renamed from: b */
        public int mo46086b(int bitCount) {
            return AbstractC11917d.f43651b.mo46086b(bitCount);
        }

        @Override // p489uu.AbstractC11917d
        /* JADX INFO: renamed from: c */
        public double mo46087c() {
            return AbstractC11917d.f43651b.mo46087c();
        }

        @Override // p489uu.AbstractC11917d
        /* JADX INFO: renamed from: d */
        public double mo46094d(double until) {
            return AbstractC11917d.f43651b.mo46094d(until);
        }

        @Override // p489uu.AbstractC11917d
        /* JADX INFO: renamed from: e */
        public double mo46095e(double from, double until) {
            return AbstractC11917d.f43651b.mo46095e(from, until);
        }

        @Override // p489uu.AbstractC11917d
        /* JADX INFO: renamed from: f */
        public int mo46088f() {
            return AbstractC11917d.f43651b.mo46088f();
        }

        @Override // p489uu.AbstractC11917d
        /* JADX INFO: renamed from: g */
        public int mo46089g(int until) {
            return AbstractC11917d.f43651b.mo46089g(until);
        }

        @Override // p489uu.AbstractC11917d
        /* JADX INFO: renamed from: h */
        public int mo46096h(int from, int until) {
            return AbstractC11917d.f43651b.mo46096h(from, until);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo46086b(int bitCount);

    /* JADX INFO: renamed from: c */
    public double mo46087c() {
        return C11916c.m46092a(mo46086b(26), mo46086b(27));
    }

    /* JADX INFO: renamed from: d */
    public double mo46094d(double until) {
        return mo46095e(0.0d, until);
    }

    /* JADX INFO: renamed from: e */
    public double mo46095e(double from, double until) {
        double dMo46087c;
        C11918e.m46098b(from, until);
        double d10 = until - from;
        if (!Double.isInfinite(d10) || Math.abs(from) > Double.MAX_VALUE || Math.abs(until) > Double.MAX_VALUE) {
            dMo46087c = from + (mo46087c() * d10);
        } else {
            double d11 = 2;
            double dMo46087c2 = mo46087c() * ((until / d11) - (from / d11));
            dMo46087c = from + dMo46087c2 + dMo46087c2;
        }
        return dMo46087c >= until ? Math.nextAfter(until, Double.NEGATIVE_INFINITY) : dMo46087c;
    }

    /* JADX INFO: renamed from: f */
    public int mo46088f() {
        return mo46086b(32);
    }

    /* JADX INFO: renamed from: g */
    public int mo46089g(int until) {
        return mo46096h(0, until);
    }

    /* JADX INFO: renamed from: h */
    public int mo46096h(int from, int until) {
        int iMo46088f;
        int i10;
        int iMo46086b;
        C11918e.m46099c(from, until);
        int i11 = until - from;
        if (i11 > 0 || i11 == Integer.MIN_VALUE) {
            if (((-i11) & i11) == i11) {
                iMo46086b = mo46086b(C11918e.m46100d(i11));
            } else {
                do {
                    iMo46088f = mo46088f() >>> 1;
                    i10 = iMo46088f % i11;
                } while ((iMo46088f - i10) + (i11 - 1) < 0);
                iMo46086b = i10;
            }
            return from + iMo46086b;
        }
        while (true) {
            int iMo46088f2 = mo46088f();
            if (from <= iMo46088f2 && iMo46088f2 < until) {
                return iMo46088f2;
            }
        }
    }
}
