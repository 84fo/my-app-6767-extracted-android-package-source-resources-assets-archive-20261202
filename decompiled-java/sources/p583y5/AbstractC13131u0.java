package p583y5;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.WorkerParameters;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y5.u0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m29992d2 = {"Ly5/u0;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "appContext", BuildConfig.FLAVOR, "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "Landroidx/work/c;", "a", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/c;", "b", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC13131u0 {
    /* JADX INFO: renamed from: c */
    public static final AbstractC0839c m50179c(Context context, String str, WorkerParameters workerParameters) {
        try {
            AbstractC0839c abstractC0839cNewInstance = m50180d(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            Intrinsics.checkNotNull(abstractC0839cNewInstance);
            return abstractC0839cNewInstance;
        } catch (Throwable th2) {
            AbstractC13134w.m50183e().mo50189d(C13133v0.f48160a, "Could not instantiate " + str, th2);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Class<? extends AbstractC0839c> m50180d(String str) {
        try {
            Class clsAsSubclass = Class.forName(str).asSubclass(AbstractC0839c.class);
            Intrinsics.checkNotNull(clsAsSubclass);
            return clsAsSubclass;
        } catch (Throwable th2) {
            AbstractC13134w.m50183e().mo50189d(C13133v0.f48160a, "Invalid class: " + str, th2);
            throw th2;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract AbstractC0839c mo50114a(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters);

    @NotNull
    /* JADX INFO: renamed from: b */
    public final AbstractC0839c m50181b(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        AbstractC0839c abstractC0839cMo50114a = mo50114a(appContext, workerClassName, workerParameters);
        if (abstractC0839cMo50114a == null) {
            abstractC0839cMo50114a = m50179c(appContext, workerClassName, workerParameters);
        }
        if (!abstractC0839cMo50114a.isUsed()) {
            return abstractC0839cMo50114a;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
