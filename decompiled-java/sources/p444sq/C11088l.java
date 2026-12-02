package p444sq;

import android.graphics.Rect;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.C1390b;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import mq.C8301q5;
import p572xr.C12960c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: sq.l */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lbr/b;", "Lmq/q5$d$d;", "rendering", BuildConfig.FLAVOR, "d", "(Lbr/b;Lmq/q5$d$d;)V", "selfie_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11088l {
    /* JADX INFO: renamed from: d */
    public static final void m43660d(C1390b c1390b, final C8301q5.d.C14161d c14161d) {
        C6663a navigationState = c14161d.getNavigationState();
        Function0 function0 = new Function0() { // from class: sq.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11088l.m43661e(c14161d);
            }
        };
        Function0 function1 = new Function0() { // from class: sq.k
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11088l.m43662f(c14161d);
            }
        };
        Pi2NavigationBar navigationBar = c1390b.f5880e;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout root = c1390b.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        StepStyles.SelfieStepStyle styles = c14161d.getStyles();
        Rect rectM43719h = styles != null ? C11100h.m43719h(styles) : null;
        String navBarTitle = c14161d.getNavBarTitle();
        StepStyles.SelfieStepStyle styles2 = c14161d.getStyles();
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, root, rectM43719h, navBarTitle, styles2 != null ? styles2.getNavBarTitleStyleValue() : null, 8, null);
    }

    /* JADX INFO: renamed from: e */
    public static final Unit m43661e(C8301q5.d.C14161d c14161d) {
        c14161d.m33836c().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m43662f(C8301q5.d.C14161d c14161d) {
        c14161d.m33837d().invoke();
        return Unit.f28062a;
    }
}
