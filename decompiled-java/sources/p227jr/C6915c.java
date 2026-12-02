package p227jr;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p313nn.ViewEnvironment;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jr.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\"\u001d\u0010\r\u001a\u0004\u0018\u00010\b*\u00020\u00008F¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m29992d2 = {"Lnn/z;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "backgroundColor", BuildConfig.FLAVOR, "b", "(Lnn/z;Landroid/content/Context;I)V", "Ljr/a;", "a", "(Lnn/z;)Ljr/a;", "getSystemUiController$annotations", "(Lnn/z;)V", "systemUiController", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6915c {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final C6913a m29018a(@NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(viewEnvironment, "<this>");
        Object obj = viewEnvironment.m36207b().get(C6914b.f27299b);
        if (obj instanceof C6913a) {
            return (C6913a) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m29019b(@NotNull ViewEnvironment viewEnvironment, @NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(viewEnvironment, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = viewEnvironment.m36207b().get(C6914b.f27299b);
        C6913a c6913a = obj instanceof C6913a ? (C6913a) obj : null;
        if (c6913a != null) {
            c6913a.m29014a(context, i10);
        }
    }
}
