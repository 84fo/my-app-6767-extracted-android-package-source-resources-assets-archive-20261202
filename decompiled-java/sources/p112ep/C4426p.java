package p112ep;

import android.graphics.Rect;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.C1390b;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import p509vo.InterfaceC12267y3;
import p572xr.C12960c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: renamed from: ep.p */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Lbr/b;", "Lvo/y3$g;", "rendering", BuildConfig.FLAVOR, "d", "(Lbr/b;Lvo/y3$g;)V", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4426p {
    /* JADX INFO: renamed from: d */
    public static final void m21576d(C1390b c1390b, final InterfaceC12267y3.g gVar) {
        C6663a navigationState = gVar.getNavigationState();
        Function0 function0 = new Function0() { // from class: ep.n
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4426p.m21577e(gVar);
            }
        };
        Function0 function1 = new Function0() { // from class: ep.o
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4426p.m21578f(gVar);
            }
        };
        Pi2NavigationBar navigationBar = c1390b.f5880e;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        ConstraintLayout root = c1390b.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        StepStyles.GovernmentIdStepStyle styles = gVar.getStyles();
        Rect rectM43719h = styles != null ? C11100h.m43719h(styles) : null;
        String navBarTitle = gVar.getNavBarTitle();
        StepStyles.GovernmentIdStepStyle styles2 = gVar.getStyles();
        C12960c.m49565e(navigationState, function0, function1, null, navigationBar, root, rectM43719h, navBarTitle, styles2 != null ? styles2.getNavBarTitleStyleValue() : null, 8, null);
    }

    /* JADX INFO: renamed from: e */
    public static final Unit m21577e(InterfaceC12267y3.g gVar) {
        gVar.m47530e().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m21578f(InterfaceC12267y3.g gVar) {
        gVar.m47531f().invoke();
        return Unit.f28062a;
    }
}
