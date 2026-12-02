package p401qv;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7258g0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Ljava/util/logging/Logger;", "Lqv/a;", "task", "Lqv/c;", "queue", BuildConfig.FLAVOR, "message", BuildConfig.FLAVOR, "c", "(Ljava/util/logging/Logger;Lqv/a;Lqv/c;Ljava/lang/String;)V", BuildConfig.FLAVOR, "ns", "b", "(J)Ljava/lang/String;", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10555b {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m41754b(long j10) {
        String str;
        if (j10 <= -999500000) {
            str = ((j10 - ((long) 500000000)) / ((long) 1000000000)) + " s ";
        } else if (j10 <= -999500) {
            str = ((j10 - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j10 <= 0) {
            str = ((j10 - ((long) 500)) / ((long) 1000)) + " µs";
        } else if (j10 < 999500) {
            str = ((j10 + ((long) 500)) / ((long) 1000)) + " µs";
        } else if (j10 < 999500000) {
            str = ((j10 + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j10 + ((long) 500000000)) / ((long) 1000000000)) + " s ";
        }
        C7258g0 c7258g0 = C7258g0.f28165a;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    /* JADX INFO: renamed from: c */
    public static final void m41755c(Logger logger, AbstractC10554a abstractC10554a, C10556c c10556c, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c10556c.m41764h());
        sb2.append(' ');
        C7258g0 c7258g0 = C7258g0.f28165a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb2.append(str2);
        sb2.append(": ");
        sb2.append(abstractC10554a.getName());
        logger.fine(sb2.toString());
    }
}
