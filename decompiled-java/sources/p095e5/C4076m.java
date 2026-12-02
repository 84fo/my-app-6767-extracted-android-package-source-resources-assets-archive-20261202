package p095e5;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p039c3.C1456b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e5.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Landroid/view/View;", "Le5/i;", "owner", BuildConfig.FLAVOR, "b", "(Landroid/view/View;Le5/i;)V", "a", "(Landroid/view/View;)Le5/i;", "savedstate"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C4076m {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4072i m20418a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(C4064a.f17040a);
            InterfaceC4072i interfaceC4072i = tag instanceof InterfaceC4072i ? (InterfaceC4072i) tag : null;
            if (interfaceC4072i != null) {
                return interfaceC4072i;
            }
            Object objM8010a = C1456b.m8010a(view);
            view = objM8010a instanceof View ? (View) objM8010a : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m20419b(@NotNull View view, @Nullable InterfaceC4072i interfaceC4072i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(C4064a.f17040a, interfaceC4072i);
    }
}
