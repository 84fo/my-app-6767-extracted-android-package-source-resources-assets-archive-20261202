package androidx.p637lifecycle;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p039c3.C1456b;
import p237k4.C6981a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.d1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Landroid/view/View;", "Landroidx/lifecycle/s;", "lifecycleOwner", BuildConfig.FLAVOR, "b", "(Landroid/view/View;Landroidx/lifecycle/s;)V", "a", "(Landroid/view/View;)Landroidx/lifecycle/s;", "lifecycle-runtime"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class View {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0716s m3641a(@NotNull android.view.View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(C6981a.f27600a);
            InterfaceC0716s interfaceC0716s = tag instanceof InterfaceC0716s ? (InterfaceC0716s) tag : null;
            if (interfaceC0716s != null) {
                return interfaceC0716s;
            }
            Object objM8010a = C1456b.m8010a(view);
            view = objM8010a instanceof android.view.View ? (android.view.View) objM8010a : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m3642b(@NotNull android.view.View view, @Nullable InterfaceC0716s interfaceC0716s) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(C6981a.f27600a, interfaceC0716s);
    }
}
