package p582y4;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.z */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Ly4/z;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "hash", "a", "(Ljava/lang/String;)Ljava/lang/String;", "room-common"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13089z {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13089z f48031a = new C13089z();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m50063a(@NotNull String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')";
    }
}
