package androidx.p637lifecycle;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p264l5.C7436a;
import p264l5.InterfaceC7437b;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Ll5/b;", "Landroidx/lifecycle/s;", "<init>", "()V", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Landroidx/lifecycle/s;", BuildConfig.FLAVOR, "Ljava/lang/Class;", "a", "()Ljava/util/List;", "lifecycle-process"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class ProcessLifecycleInitializer implements InterfaceC7437b<InterfaceC0716s> {
    @Override // p264l5.InterfaceC7437b
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<Class<? extends InterfaceC7437b<?>>> mo3485a() {
        return C7220p.m30215k();
    }

    @Override // p264l5.InterfaceC7437b
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC0716s create(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C7436a c7436aM31021e = C7436a.m31021e(context);
        Intrinsics.checkNotNullExpressionValue(c7436aM31021e, "getInstance(...)");
        if (!c7436aM31021e.m31027g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        C0708o.m3706a(context);
        C0695h0.Companion companion = C0695h0.INSTANCE;
        companion.m3659b(context);
        return companion.m3658a();
    }
}
