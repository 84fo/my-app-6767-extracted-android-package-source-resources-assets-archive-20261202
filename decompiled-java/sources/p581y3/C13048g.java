package p581y3;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y3.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0005\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Ly3/f;", "a", "()Ly3/f;", BuildConfig.FLAVOR, "Ly3/f$b;", "pairs", "Ly3/c;", "b", "([Ly3/f$b;)Ly3/c;", "datastore-preferences-core_release"}, m29993k = 2, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C13048g {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final AbstractC13047f m49851a() {
        return new C13044c(null, true, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C13044c m49852b(@NotNull AbstractC13047f.b<?>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        C13044c c13044c = new C13044c(null, false, 1, null);
        c13044c.m49837g((AbstractC13047f.b[]) Arrays.copyOf(pairs, pairs.length));
        return c13044c;
    }
}
