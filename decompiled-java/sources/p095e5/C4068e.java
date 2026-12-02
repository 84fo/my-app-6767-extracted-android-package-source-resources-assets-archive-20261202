package p095e5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e5.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)Ljava/lang/Void;", "savedstate"}, m29993k = 5, m29994mv = {2, 0, 0}, m29996xi = 48, m29997xs = "androidx/savedstate/SavedStateReaderKt")
public final /* synthetic */ class C4068e {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Void m20397a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        throw new IllegalArgumentException("No valid saved state was found for the key '" + key + "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly.");
    }
}
