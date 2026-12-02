package p395qp;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qp.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u0004\"\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Landroid/content/Context;", "context", "Lqp/b;", "c", "(Landroid/content/Context;)Lqp/b;", BuildConfig.FLAVOR, "Ljava/io/File;", "directoriesToDeleteOnError", BuildConfig.FLAVOR, "d", "(Landroid/content/Context;Ljava/util/List;)V", "e", "(Landroid/content/Context;)V", "a", "b", "Lqp/b;", "errorHandler", "inquiry-internal_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10351c {

    /* JADX INFO: renamed from: a */
    @Nullable
    public static C10350b f39021a;

    /* JADX INFO: renamed from: a */
    public static final void m41355a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        m41357c(context).m41350b();
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized C10350b m41356b(Context context) {
        C10350b c10350b = f39021a;
        if (c10350b != null) {
            return c10350b;
        }
        C10350b c10350b2 = new C10350b(context);
        f39021a = c10350b2;
        return c10350b2;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final C10350b m41357c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C10350b c10350b = f39021a;
        return c10350b == null ? m41356b(context) : c10350b;
    }

    /* JADX INFO: renamed from: d */
    public static final void m41358d(@NotNull Context context, @NotNull List<? extends File> directoriesToDeleteOnError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(directoriesToDeleteOnError, "directoriesToDeleteOnError");
        C10350b c10350bM41357c = m41357c(context);
        c10350bM41357c.m41352d();
        c10350bM41357c.m41353f(directoriesToDeleteOnError);
    }

    /* JADX INFO: renamed from: e */
    public static final void m41359e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        m41357c(context).m41354g();
    }
}
