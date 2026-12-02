package p157gv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: gv.h0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {BuildConfig.FLAVOR, "propertyName", BuildConfig.FLAVOR, "defaultValue", "d", "(Ljava/lang/String;Z)Z", BuildConfig.FLAVOR, "minValue", "maxValue", "a", "(Ljava/lang/String;III)I", BuildConfig.FLAVOR, "b", "(Ljava/lang/String;JJJ)J", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/internal/SystemPropsKt")
public final /* synthetic */ class C6032h0 {
    /* JADX INFO: renamed from: a */
    public static final int m26420a(@NotNull String str, int i10, int i11, int i12) {
        return (int) C6028f0.m26411c(str, i10, i11, i12);
    }

    /* JADX INFO: renamed from: b */
    public static final long m26421b(@NotNull String str, long j10, long j11, long j12) {
        String strM26412d = C6028f0.m26412d(str);
        if (strM26412d == null) {
            return j10;
        }
        Long lT = StringsKt.m30448t(strM26412d);
        if (lT == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM26412d + '\'').toString());
        }
        long jLongValue = lT.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j11 + ".." + j12 + ", but is '" + jLongValue + '\'').toString());
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m26422c(@NotNull String str, @NotNull String str2) {
        String strM26412d = C6028f0.m26412d(str);
        return strM26412d == null ? str2 : strM26412d;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m26423d(@NotNull String str, boolean z10) {
        String strM26412d = C6028f0.m26412d(str);
        return strM26412d != null ? Boolean.parseBoolean(strM26412d) : z10;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m26424e(String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 1;
        }
        if ((i13 & 8) != 0) {
            i12 = Integer.MAX_VALUE;
        }
        return C6028f0.m26410b(str, i10, i11, i12);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m26425f(String str, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = 1;
        }
        long j13 = j11;
        if ((i10 & 8) != 0) {
            j12 = Long.MAX_VALUE;
        }
        return C6028f0.m26411c(str, j10, j13, j12);
    }
}
