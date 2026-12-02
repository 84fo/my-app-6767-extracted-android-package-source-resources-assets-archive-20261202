package p089e;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p039c3.C1456b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.w0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Landroid/view/View;", "Le/r0;", "onBackPressedDispatcherOwner", BuildConfig.FLAVOR, "b", "(Landroid/view/View;Le/r0;)V", "a", "(Landroid/view/View;)Le/r0;", "activity"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C3999w0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final InterfaceC3989r0 m20247a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(C3991s0.f16878b);
            InterfaceC3989r0 interfaceC3989r0 = tag instanceof InterfaceC3989r0 ? (InterfaceC3989r0) tag : null;
            if (interfaceC3989r0 != null) {
                return interfaceC3989r0;
            }
            Object objM8010a = C1456b.m8010a(view);
            view = objM8010a instanceof View ? (View) objM8010a : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m20248b(@NotNull View view, @NotNull InterfaceC3989r0 onBackPressedDispatcherOwner) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(C3991s0.f16878b, onBackPressedDispatcherOwner);
    }
}
