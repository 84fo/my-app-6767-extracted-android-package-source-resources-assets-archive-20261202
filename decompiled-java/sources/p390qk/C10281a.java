package p390qk;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import lu.C7721k;
import org.jetbrains.annotations.NotNull;
import p265l6.InterfaceC7468s;
import p326o6.C9094b;
import p326o6.InterfaceC9093a;
import p453t6.InterfaceC11185d;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qk.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lqk/a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Ll6/s;", "a", "(Landroid/content/Context;)Ll6/s;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10281a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C10281a f38864a = new C10281a();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC7468s m41189a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC7468s.a aVarM31137k = new InterfaceC7468s.a(context).m31137k(new InterfaceC11185d.a().m44008c(context, 0.15d).m44007b());
        InterfaceC9093a.a aVarM37209c = new InterfaceC9093a.a().m37209c(10485760L);
        File cacheDir = context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        return aVarM31137k.m31135i(C9094b.m37213a(aVarM37209c, C7721k.m31881s(cacheDir, "img_cache")).m37207a()).m31133d();
    }
}
