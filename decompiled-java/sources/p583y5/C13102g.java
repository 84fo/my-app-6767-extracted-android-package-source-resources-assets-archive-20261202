package p583y5;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.WorkerParameters;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y5.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Ly5/g;", "Ly5/u0;", "<init>", "()V", "Landroid/content/Context;", "appContext", BuildConfig.FLAVOR, "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", BuildConfig.FLAVOR, "e", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Ljava/lang/Void;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13102g extends AbstractC13131u0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13102g f48080a = new C13102g();

    @Override // p583y5.AbstractC13131u0
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC0839c mo50114a(Context context, String str, WorkerParameters workerParameters) {
        return (AbstractC0839c) m50115e(context, str, workerParameters);
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public Void m50115e(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        return null;
    }
}
