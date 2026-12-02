package p303n6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p124f7.C4958h0;
import p124f7.C4969r;
import p614z6.C13738h;
import p614z6.EnumC13736f;
import p614z6.InterfaceC13731a;
import p614z6.Size;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: n6.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m29992d2 = {"Ln6/h;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "srcWidth", "srcHeight", "dstWidth", "dstHeight", "Lz6/f;", "scale", "a", "(IIIILz6/f;)I", BuildConfig.FLAVOR, "d", "(IIIILz6/f;)D", BuildConfig.FLAVOR, "e", "(FFFFLz6/f;)F", "c", "(DDDDLz6/f;)D", "Lz6/g;", "targetSize", "maxSize", "Lf7/r;", "b", "(IILz6/g;Lz6/f;Lz6/g;)J", "Lz6/a;", "f", "(Lz6/a;Lz6/f;)I", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8615h {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C8615h f33017a = new C8615h();

    /* JADX INFO: renamed from: n6.h$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33018a;

        static {
            int[] iArr = new int[EnumC13736f.values().length];
            try {
                iArr[EnumC13736f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13736f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33018a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m35521a(int srcWidth, int srcHeight, int dstWidth, int dstHeight, @NotNull EnumC13736f scale) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(srcWidth / dstWidth);
        int iHighestOneBit2 = Integer.highestOneBit(srcHeight / dstHeight);
        int i10 = a.f33018a[scale.ordinal()];
        if (i10 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i10 != 2) {
                throw new C13944l();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return C7285d.m30408c(iMin, 1);
    }

    /* JADX INFO: renamed from: b */
    public static final long m35522b(int srcWidth, int srcHeight, @NotNull Size targetSize, @NotNull EnumC13736f scale, @NotNull Size maxSize) {
        if (!C13738h.m52266b(targetSize)) {
            C8615h c8615h = f33017a;
            int iM35526f = c8615h.m35526f(targetSize.m52264d(), scale);
            srcHeight = c8615h.m35526f(targetSize.m52263c(), scale);
            srcWidth = iM35526f;
        }
        if ((maxSize.m52264d() instanceof InterfaceC13731a.a) && !C4958h0.m23750o(srcWidth)) {
            srcWidth = C7285d.m30411f(srcWidth, ((InterfaceC13731a.a) maxSize.m52264d()).getPx());
        }
        if ((maxSize.m52263c() instanceof InterfaceC13731a.a) && !C4958h0.m23750o(srcHeight)) {
            srcHeight = C7285d.m30411f(srcHeight, ((InterfaceC13731a.a) maxSize.m52263c()).getPx());
        }
        return C4969r.m23780a(srcWidth, srcHeight);
    }

    /* JADX INFO: renamed from: c */
    public static final double m35523c(double srcWidth, double srcHeight, double dstWidth, double dstHeight, @NotNull EnumC13736f scale) {
        double d10 = dstWidth / srcWidth;
        double d11 = dstHeight / srcHeight;
        int i10 = a.f33018a[scale.ordinal()];
        if (i10 == 1) {
            return Math.max(d10, d11);
        }
        if (i10 == 2) {
            return Math.min(d10, d11);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: d */
    public static final double m35524d(int srcWidth, int srcHeight, int dstWidth, int dstHeight, @NotNull EnumC13736f scale) {
        double d10 = ((double) dstWidth) / ((double) srcWidth);
        double d11 = ((double) dstHeight) / ((double) srcHeight);
        int i10 = a.f33018a[scale.ordinal()];
        if (i10 == 1) {
            return Math.max(d10, d11);
        }
        if (i10 == 2) {
            return Math.min(d10, d11);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: e */
    public static final float m35525e(float srcWidth, float srcHeight, float dstWidth, float dstHeight, @NotNull EnumC13736f scale) {
        float f10 = dstWidth / srcWidth;
        float f11 = dstHeight / srcHeight;
        int i10 = a.f33018a[scale.ordinal()];
        if (i10 == 1) {
            return Math.max(f10, f11);
        }
        if (i10 == 2) {
            return Math.min(f10, f11);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: f */
    public final int m35526f(InterfaceC13731a interfaceC13731a, EnumC13736f enumC13736f) {
        if (interfaceC13731a instanceof InterfaceC13731a.a) {
            return ((InterfaceC13731a.a) interfaceC13731a).getPx();
        }
        int i10 = a.f33018a[enumC13736f.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new C13944l();
    }
}
