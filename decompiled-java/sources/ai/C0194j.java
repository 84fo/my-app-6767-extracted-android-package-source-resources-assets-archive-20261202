package ai;

import android.content.Context;
import be.C1206a;
import com.github.luben.zstd.BuildConfig;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p047ce.C1539c;
import p047ce.InterfaceC1536b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ai.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lai/j;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)V", "b", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "c", "(Landroid/content/Context;)Ljava/util/Set;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0194j {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C0194j f603a = new C0194j();

    /* JADX INFO: renamed from: a */
    public static final void m644a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1206a.m6613a(context);
    }

    /* JADX INFO: renamed from: b */
    public static final void m645b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1206a.m6614b(context);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final Set<String> m646c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1536b interfaceC1536bM8276a = C1539c.m8276a(context);
        Intrinsics.checkNotNullExpressionValue(interfaceC1536bM8276a, "create(...)");
        Set<String> setMo8271b = interfaceC1536bM8276a.mo8271b();
        Intrinsics.checkNotNullExpressionValue(setMo8271b, "getInstalledModules(...)");
        return setMo8271b;
    }
}
