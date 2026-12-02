package androidx.p637lifecycle;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p286m4.C7884g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.x0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0003J!\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\u0010\u000b\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u000e*\u00060\tj\u0002`\n2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Landroidx/lifecycle/x0;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "d", "b", BuildConfig.FLAVOR, "key", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "a", "(Ljava/lang/String;Ljava/lang/AutoCloseable;)V", "T", "c", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "Lm4/g;", "Lm4/g;", "impl", "lifecycle-viewmodel"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public abstract class AbstractC0727x0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final C7884g impl = new C7884g();

    /* JADX INFO: renamed from: a */
    public final void m3752a(@NotNull String key, @NotNull AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        C7884g c7884g = this.impl;
        if (c7884g != null) {
            c7884g.m32358d(key, closeable);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3753b() {
        C7884g c7884g = this.impl;
        if (c7884g != null) {
            c7884g.m32359e();
        }
        mo3755d();
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final <T extends AutoCloseable> T m3754c(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C7884g c7884g = this.impl;
        if (c7884g != null) {
            return (T) c7884g.m32361g(key);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void mo3755d() {
    }
}
