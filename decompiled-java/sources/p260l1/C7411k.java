package p260l1;

import android.util.Rational;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.Nullable;
import p144g0.C5555r1;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import su.C11119b;

/* JADX INFO: renamed from: l1.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {BuildConfig.FLAVOR, "captureRate", "Landroid/util/Rational;", "captureToEncodeRatio", "c", "(ILandroid/util/Rational;)I", "encodeRate", "b", "ratio", BuildConfig.FLAVOR, "a", "(Landroid/util/Rational;)Z", "camera-video_release"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C7411k {
    /* JADX INFO: renamed from: a */
    public static final boolean m30967a(Rational rational) {
        return Intrinsics.m30301c(rational, Rational.NaN) || Intrinsics.m30301c(rational, Rational.ZERO) || Intrinsics.m30301c(rational, Rational.NEGATIVE_INFINITY) || Intrinsics.m30301c(rational, Rational.POSITIVE_INFINITY);
    }

    /* JADX INFO: renamed from: b */
    public static final int m30968b(int i10, @Nullable Rational rational) {
        if (rational == null) {
            return i10;
        }
        if (!m30967a(rational)) {
            return C11119b.m43761d(i10 * rational.floatValue());
        }
        C5555r1.m25300l("CaptureEncodeRates", "Invalid capture-to-encode ratio: " + rational);
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static final int m30969c(int i10, @Nullable Rational rational) {
        if (rational == null) {
            return i10;
        }
        if (!m30967a(rational)) {
            return C11119b.m43761d(i10 / rational.floatValue());
        }
        C5555r1.m25300l("CaptureEncodeRates", "Invalid capture-to-encode ratio: " + rational);
        return i10;
    }
}
