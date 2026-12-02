package p375q3;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0412u0;
import androidx.core.view.C0414v0;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q3.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\b\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b\"(\u0010\r\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"Landroid/view/View;", BuildConfig.FLAVOR, "a", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "b", "(Landroid/view/ViewGroup;)V", BuildConfig.FLAVOR, "I", "PoolingContainerListenerHolderTag", "IsPoolingContainerTag", BuildConfig.FLAVOR, "value", "isPoolingContainer", "(Landroid/view/View;)Z", "d", "(Landroid/view/View;Z)V", "Lq3/c;", "c", "(Landroid/view/View;)Lq3/c;", "poolingContainerListenerHolder", "customview-poolingcontainer_release"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C10222a {

    /* JADX INFO: renamed from: a */
    public static final int f38546a = C10225d.f38550b;

    /* JADX INFO: renamed from: b */
    public static final int f38547b = C10225d.f38549a;

    /* JADX INFO: renamed from: a */
    public static final void m40969a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Iterator<View> it = C0414v0.m2446a(view).iterator();
        while (it.hasNext()) {
            m40971c(it.next()).m40974a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m40970b(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Iterator<View> it = C0412u0.m2441a(viewGroup).iterator();
        while (it.hasNext()) {
            m40971c(it.next()).m40974a();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C10224c m40971c(View view) {
        int i10 = f38546a;
        C10224c c10224c = (C10224c) view.getTag(i10);
        if (c10224c != null) {
            return c10224c;
        }
        C10224c c10224c2 = new C10224c();
        view.setTag(i10, c10224c2);
        return c10224c2;
    }

    /* JADX INFO: renamed from: d */
    public static final void m40972d(@NotNull View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(f38547b, Boolean.valueOf(z10));
    }
}
