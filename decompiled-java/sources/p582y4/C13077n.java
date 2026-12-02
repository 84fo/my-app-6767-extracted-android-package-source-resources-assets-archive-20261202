package p582y4;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: y4.n */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Ly4/n;", BuildConfig.FLAVOR, "<init>", "()V", "Ly4/u;", "T", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "klass", "Ly4/u$a;", "b", "(Landroid/content/Context;Ljava/lang/Class;)Ly4/u$a;", BuildConfig.FLAVOR, "name", "a", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Ly4/u$a;", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13077n {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13077n f47958a = new C13077n();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T extends AbstractC13084u> AbstractC13084u.a<T> m49970a(@NotNull Context context, @NotNull Class<T> klass, @Nullable String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(klass, "klass");
        if (name == null || StringsKt.m30512p0(name)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (Intrinsics.m30301c(name, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new AbstractC13084u.a<>(context, klass, name);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T extends AbstractC13084u> AbstractC13084u.a<T> m49971b(@NotNull Context context, @NotNull Class<T> klass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(klass, "klass");
        return new AbstractC13084u.a<>(context, klass, null);
    }
}
