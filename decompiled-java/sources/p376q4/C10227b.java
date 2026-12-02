package p376q4;

import android.content.Context;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q4.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lq4/b;", BuildConfig.FLAVOR, "<init>", "()V", "T", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "tag", "Lkotlin/Function1;", "manager", "a", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C10227b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C10227b f38554a = new C10227b();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final <T> T m40979a(@NotNull Context context, @NotNull String tag, @NotNull Function1<? super Context, ? extends T> manager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            return manager.invoke(context);
        } catch (NoClassDefFoundError unused) {
            Log.d(tag, "Unable to find adservices code, check manifest for uses-library tag, versionS=" + C10226a.f38551a.m40976b());
            return null;
        }
    }
}
