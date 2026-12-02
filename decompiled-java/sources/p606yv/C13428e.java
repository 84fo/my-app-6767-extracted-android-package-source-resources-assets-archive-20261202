package p606yv;

import com.github.luben.zstd.BuildConfig;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: yv.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m29992d2 = {"Ljava/util/logging/LogRecord;", BuildConfig.FLAVOR, "b", "(Ljava/util/logging/LogRecord;)I", "androidLevel", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13428e {
    /* JADX INFO: renamed from: b */
    public static final int m51147b(LogRecord logRecord) {
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            return 5;
        }
        return logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
    }
}
