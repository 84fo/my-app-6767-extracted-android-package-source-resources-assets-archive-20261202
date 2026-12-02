package p303n6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: n6.q */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, m29992d2 = {"Ln6/j;", BuildConfig.FLAVOR, "b", "(Ln6/j;)Z", "isSwapped", "a", "isRotated", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8624q {
    /* JADX INFO: renamed from: a */
    public static final boolean m35539a(@NotNull C8617j c8617j) {
        return c8617j.getRotationDegrees() > 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m35540b(@NotNull C8617j c8617j) {
        return c8617j.getRotationDegrees() == 90 || c8617j.getRotationDegrees() == 270;
    }
}
