package p613z5;

import androidx.work.WorkerParameters;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.b1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m29992d2 = {"Lz5/b1;", BuildConfig.FLAVOR, "Lz5/y;", "workSpecId", BuildConfig.FLAVOR, "e", "(Lz5/y;)V", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "b", "(Lz5/y;Landroidx/work/WorkerParameters$a;)V", "d", BuildConfig.FLAVOR, "reason", "a", "(Lz5/y;I)V", "c", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC13665b1 {
    /* JADX INFO: renamed from: a */
    void mo52103a(@NotNull C13727y workSpecId, int reason);

    /* JADX INFO: renamed from: b */
    void mo52104b(@NotNull C13727y workSpecId, @Nullable WorkerParameters.C0836a runtimeExtras);

    /* JADX INFO: renamed from: c */
    default void m52105c(@NotNull C13727y workSpecId, int reason) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        mo52103a(workSpecId, reason);
    }

    /* JADX INFO: renamed from: d */
    default void m52106d(@NotNull C13727y workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        mo52103a(workSpecId, -512);
    }

    /* JADX INFO: renamed from: e */
    default void m52107e(@NotNull C13727y workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        mo52104b(workSpecId, null);
    }
}
