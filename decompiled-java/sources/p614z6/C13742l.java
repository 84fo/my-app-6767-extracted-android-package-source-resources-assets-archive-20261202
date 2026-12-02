package p614z6;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: z6.l */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Landroid/view/View;", "T", "view", BuildConfig.FLAVOR, "subtractPadding", "Lz6/k;", "a", "(Landroid/view/View;Z)Lz6/k;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13742l {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T extends View> InterfaceC13741k<T> m52275a(@NotNull T t8, boolean z10) {
        return new RealViewSizeResolver(t8, z10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC13741k m52276b(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return m52275a(view, z10);
    }
}
