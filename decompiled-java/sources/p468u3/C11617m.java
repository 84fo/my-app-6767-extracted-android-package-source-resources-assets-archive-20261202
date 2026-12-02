package p468u3;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Ljava/io/File;", "toFile", BuildConfig.FLAVOR, "a", "(Ljava/io/File;Ljava/io/File;)Z", "datastore-core_release"}, m29993k = 2, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11617m {
    /* JADX INFO: renamed from: a */
    public static final boolean m45103a(@NotNull File file, @NotNull File toFile) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(toFile, "toFile");
        return C11594a.f42411a.m45008a(file, toFile);
    }
}
