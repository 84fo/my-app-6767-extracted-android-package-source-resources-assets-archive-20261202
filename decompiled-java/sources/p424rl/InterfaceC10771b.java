package p424rl;

import android.content.Context;
import android.util.DisplayMetrics;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rl.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\u0007¨\u0006\bÀ\u0006\u0003"}, m29992d2 = {"Lrl/b;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "Landroid/util/DisplayMetrics;", "a", "(Landroid/content/Context;)Landroid/util/DisplayMetrics;", "Lrl/b$a;", "robloxplatform_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC10771b {

    /* JADX INFO: renamed from: rl.b$a */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lrl/b$a;", "Lrl/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/util/DisplayMetrics;", "a", "(Landroid/content/Context;)Landroid/util/DisplayMetrics;", "robloxplatform_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC10771b {
        @Override // p424rl.InterfaceC10771b
        @NotNull
        /* JADX INFO: renamed from: a */
        public DisplayMetrics mo42366a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
            return displayMetrics;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    DisplayMetrics mo42366a(@NotNull Context context);
}
