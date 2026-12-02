package mr;

import android.content.Context;
import android.content.res.Resources;
import be.C1206a;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p571xq.C12952u;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mr.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Landroid/content/Context;", "context", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)V", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8366b {
    /* JADX INFO: renamed from: a */
    public static final void m34050a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intrinsics.checkNotNull(context.getResources().getLayout(C12952u.f47540c));
        } catch (Resources.NotFoundException unused) {
            C1206a.m6614b(context);
        }
    }
}
