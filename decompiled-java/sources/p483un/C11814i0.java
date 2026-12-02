package p483un;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: un.i0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lun/i0;", BuildConfig.FLAVOR, "<init>", "()V", "Lun/h0;", "choice", BuildConfig.FLAVOR, "a", "(Lun/h0;)V", BuildConfig.FLAVOR, "b", "(Lun/h0;)Z", BuildConfig.FLAVOR, "Ljava/util/List;", "badCameraChoices", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11814i0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<C11812h0> badCameraChoices = C7220p.m30215k();

    /* JADX INFO: renamed from: a */
    public final void m45697a(@NotNull C11812h0 choice) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        this.badCameraChoices = CollectionsKt.m30053x0(this.badCameraChoices, choice);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m45698b(@NotNull C11812h0 choice) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        return this.badCameraChoices.contains(choice);
    }
}
