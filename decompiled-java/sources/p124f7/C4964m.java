package p124f7;

import android.os.StatFs;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: f7.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lew/k;", "Lew/b0;", "directory", BuildConfig.FLAVOR, "a", "(Lew/k;Lew/b0;)J", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4964m {
    /* JADX INFO: renamed from: a */
    public static final long m23775a(@NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 c4717b0) {
        File file = c4717b0.toFile();
        file.mkdir();
        StatFs statFs = new StatFs(file.getAbsolutePath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }
}
