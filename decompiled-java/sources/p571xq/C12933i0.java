package p571xq;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.github.luben.zstd.BuildConfig;
import kr.EnumC7360l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p358p5.C9912b0;
import p358p5.C9935n;
import p358p5.C9939p;
import p358p5.C9949y;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xq.i0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Landroid/view/ViewGroup;", "Landroid/view/View;", "oldViewMaybe", "newView", "Lkr/l;", "transition", BuildConfig.FLAVOR, "a", "(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/View;Lkr/l;)V", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12933i0 {

    /* JADX INFO: renamed from: xq.i0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47477a;

        static {
            int[] iArr = new int[EnumC7360l.values().length];
            try {
                iArr[EnumC7360l.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7360l.SLIDE_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7360l.SLIDE_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47477a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m49513a(@NotNull ViewGroup viewGroup, @Nullable View view, @NotNull View newView, @NotNull EnumC7360l transition) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(newView, "newView");
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (view != null) {
            int i10 = a.f47477a[transition.ordinal()];
            if (i10 == 1) {
                C9949y.m39761f(new C9935n(viewGroup, newView), null);
                return;
            }
            if (i10 == 2) {
                C9912b0 c9912b0Mo39603z0 = new C9912b0().m39574H0(new C9939p(8388611).mo39588e(view)).m39574H0(new C9939p(8388613).mo39588e(newView)).mo39603z0(new AccelerateDecelerateInterpolator());
                Intrinsics.checkNotNullExpressionValue(c9912b0Mo39603z0, "setInterpolator(...)");
                C9949y.m39759d(viewGroup);
                C9949y.m39761f(new C9935n(viewGroup, newView), c9912b0Mo39603z0);
                return;
            }
            if (i10 != 3) {
                throw new C13944l();
            }
            C9912b0 c9912b0Mo39603z1 = new C9912b0().m39574H0(new C9939p(8388613).mo39588e(view)).m39574H0(new C9939p(8388611).mo39588e(newView)).mo39603z0(new AccelerateDecelerateInterpolator());
            Intrinsics.checkNotNullExpressionValue(c9912b0Mo39603z1, "setInterpolator(...)");
            C9949y.m39759d(viewGroup);
            C9949y.m39761f(new C9935n(viewGroup, newView), c9912b0Mo39603z1);
        }
    }
}
