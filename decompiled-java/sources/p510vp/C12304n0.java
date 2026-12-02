package p510vp;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import is.C6668c;
import kr.C7355g;
import mp.C8159c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p112ep.C4420m;
import p121f4.AbstractC4908k0;
import p121f4.AbstractC4926t0;
import p121f4.ComponentCallbacksC4919q;
import p217jc.C6841j;
import p253kq.C7334c;
import p280lq.C7671a;
import p358p5.C9939p;
import p367pp.C10097c;
import p394qo.C10305g;
import p444sq.C11084h;
import p460tp.C11457f;
import p570xp.C12913b;
import p571xq.C12934j;
import p571xq.C12950s;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vp.n0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m29992d2 = {"Lvp/n0;", BuildConfig.FLAVOR, "Lkq/c;", "sandboxFlags", "<init>", "(Lkq/c;)V", "Lvp/s0;", "rendering", "Lpp/c;", "binding", "Lf4/k0;", "fragmentManager", BuildConfig.FLAVOR, "h", "(Lvp/s0;Lpp/c;Lf4/k0;)V", "i", "(Lpp/c;)V", "Landroid/content/Context;", "context", "m", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "containerViewId", "Lvp/z0;", "g", "(Lvp/s0;Lf4/k0;I)Lvp/z0;", "a", "Lkq/c;", "Landroid/app/Dialog;", "b", "Landroid/app/Dialog;", "optionsDialog", "c", "Lvp/z0;", "currentStepRendering", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12304n0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C7334c sandboxFlags;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Dialog optionsDialog;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public InterfaceC12328z0 currentStepRendering;

    public C12304n0(@NotNull C7334c sandboxFlags) {
        Intrinsics.checkNotNullParameter(sandboxFlags, "sandboxFlags");
        this.sandboxFlags = sandboxFlags;
    }

    /* JADX INFO: renamed from: j */
    public static final void m47700j(C12304n0 c12304n0, C10097c c10097c, View view) {
        c12304n0.sandboxFlags.m30758g();
        Toast.makeText(c10097c.f37918b.getRootView().getContext(), "Setting the debug flag to: " + C7334c.INSTANCE.m30759a(c12304n0.sandboxFlags.getDebugForcedStatus()), 0).show();
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m47701k(C12304n0 c12304n0, Context context, View view) {
        Intrinsics.checkNotNull(context);
        c12304n0.m47709m(context);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static final Unit m47702l(C10097c c10097c, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        FloatingActionButton floatingActionButton = c10097c.f37918b;
        Intrinsics.checkNotNullExpressionValue(floatingActionButton, "floatingActionButton");
        ViewGroup.LayoutParams layoutParams = floatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = (int) (((double) insetsIgnoringVisibility.bottom) + C12934j.m49516c(16.0d));
        floatingActionButton.setLayoutParams(marginLayoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n */
    public static final void m47703n(Dialog dialog, View view) {
        dialog.dismiss();
    }

    /* JADX INFO: renamed from: o */
    public static final void m47704o(C12304n0 c12304n0, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        c12304n0.sandboxFlags.m30757f(z10);
    }

    /* JADX INFO: renamed from: p */
    public static final void m47705p(C12304n0 c12304n0, DialogInterface dialogInterface) {
        c12304n0.optionsDialog = null;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC12328z0 m47706g(InterfaceC12314s0 rendering, AbstractC4908k0 fragmentManager, int containerViewId) {
        if (rendering instanceof InterfaceC12286e1) {
            InterfaceC12286e1 interfaceC12286e1 = (InterfaceC12286e1) rendering;
            String key = interfaceC12286e1.getKey();
            boolean didGoBack = interfaceC12286e1.getDidGoBack();
            ComponentCallbacksC4919q componentCallbacksC4919qM23337m0 = fragmentManager.m23337m0(containerViewId);
            ComponentCallbacksC4919q componentCallbacksC4919qM49446a = ((componentCallbacksC4919qM23337m0 instanceof C12913b) && Intrinsics.m30301c(componentCallbacksC4919qM23337m0.m23497h0(), key)) ? componentCallbacksC4919qM23337m0 : C12913b.INSTANCE.m49446a();
            if (didGoBack) {
                if (componentCallbacksC4919qM23337m0 != null) {
                    C9939p c9939p = new C9939p(8388613);
                    c9939p.mo39569B0(null);
                    c9939p.mo39570C0(30L);
                    c9939p.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m0.m23467Q1(c9939p);
                }
                C9939p c9939p2 = new C9939p(8388611);
                c9939p2.mo39569B0(null);
                c9939p2.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM49446a.m23464P1(c9939p2);
            } else {
                if (componentCallbacksC4919qM23337m0 != null) {
                    C9939p c9939p3 = new C9939p(8388611);
                    c9939p3.mo39569B0(null);
                    c9939p3.mo39570C0(30L);
                    c9939p3.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m0.m23467Q1(c9939p3);
                }
                C9939p c9939p4 = new C9939p(8388613);
                c9939p4.mo39569B0(null);
                c9939p4.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM49446a.m23464P1(c9939p4);
            }
            AbstractC4926t0 abstractC4926t0M23348r = fragmentManager.m23348r();
            abstractC4926t0M23348r.m23606o(containerViewId, componentCallbacksC4919qM49446a, key);
            abstractC4926t0M23348r.mo23082j();
            C12913b c12913b = (C12913b) componentCallbacksC4919qM49446a;
            c12913b.m49443k2(interfaceC12286e1);
            if (interfaceC12286e1 instanceof C12281d) {
                return new C12284e(((C12281d) rendering).getKey(), c12913b);
            }
            if (interfaceC12286e1 instanceof C12291h) {
                return new C12293i(((C12291h) rendering).getKey(), c12913b);
            }
            if (interfaceC12286e1 instanceof C12310q0) {
                return new C12312r0(((C12310q0) rendering).getKey(), c12913b);
            }
            if (interfaceC12286e1 instanceof C12324x0) {
                return new C12326y0(((C12324x0) rendering).getKey(), c12913b);
            }
            if (interfaceC12286e1 instanceof C12280c1) {
                return new C12283d1(((C12280c1) rendering).getKey(), c12913b);
            }
            throw new C13944l();
        }
        if (rendering instanceof C12318u0) {
            C11457f c11457fM44675a = C11457f.INSTANCE.m44675a();
            AbstractC4926t0 abstractC4926t0M23348r2 = fragmentManager.m23348r();
            abstractC4926t0M23348r2.m23605n(containerViewId, c11457fM44675a);
            abstractC4926t0M23348r2.mo23080h();
            return new C12316t0(((C12318u0) rendering).getKey(), c11457fM44675a);
        }
        if (rendering instanceof C12274a1) {
            C12274a1 c12274a1 = (C12274a1) rendering;
            String key2 = c12274a1.getKey();
            boolean didGoBack2 = c12274a1.getDidGoBack();
            ComponentCallbacksC4919q componentCallbacksC4919qM23337m1 = fragmentManager.m23337m0(containerViewId);
            ComponentCallbacksC4919q componentCallbacksC4919qM28181a = ((componentCallbacksC4919qM23337m1 instanceof C6668c) && Intrinsics.m30301c(componentCallbacksC4919qM23337m1.m23497h0(), key2)) ? componentCallbacksC4919qM23337m1 : C6668c.INSTANCE.m28181a(c12274a1.getProps());
            if (didGoBack2) {
                if (componentCallbacksC4919qM23337m1 != null) {
                    C9939p c9939p5 = new C9939p(8388613);
                    c9939p5.mo39569B0(null);
                    c9939p5.mo39570C0(30L);
                    c9939p5.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m1.m23467Q1(c9939p5);
                }
                C9939p c9939p6 = new C9939p(8388611);
                c9939p6.mo39569B0(null);
                c9939p6.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM28181a.m23464P1(c9939p6);
            } else {
                if (componentCallbacksC4919qM23337m1 != null) {
                    C9939p c9939p7 = new C9939p(8388611);
                    c9939p7.mo39569B0(null);
                    c9939p7.mo39570C0(30L);
                    c9939p7.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m1.m23467Q1(c9939p7);
                }
                C9939p c9939p8 = new C9939p(8388613);
                c9939p8.mo39569B0(null);
                c9939p8.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM28181a.m23464P1(c9939p8);
            }
            AbstractC4926t0 abstractC4926t0M23348r3 = fragmentManager.m23348r();
            abstractC4926t0M23348r3.m23606o(containerViewId, componentCallbacksC4919qM28181a, key2);
            abstractC4926t0M23348r3.mo23082j();
            return new C12277b1(c12274a1.getKey(), (C6668c) componentCallbacksC4919qM28181a);
        }
        if (rendering instanceof C12306o0) {
            C12306o0 c12306o0 = (C12306o0) rendering;
            String key3 = c12306o0.getKey();
            boolean didGoBack3 = c12306o0.getDidGoBack();
            ComponentCallbacksC4919q componentCallbacksC4919qM23337m2 = fragmentManager.m23337m0(containerViewId);
            ComponentCallbacksC4919q componentCallbacksC4919qM33136a = ((componentCallbacksC4919qM23337m2 instanceof C8159c) && Intrinsics.m30301c(componentCallbacksC4919qM23337m2.m23497h0(), key3)) ? componentCallbacksC4919qM23337m2 : C8159c.INSTANCE.m33136a(c12306o0.getProps());
            if (didGoBack3) {
                if (componentCallbacksC4919qM23337m2 != null) {
                    C9939p c9939p9 = new C9939p(8388613);
                    c9939p9.mo39569B0(null);
                    c9939p9.mo39570C0(30L);
                    c9939p9.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m2.m23467Q1(c9939p9);
                }
                C9939p c9939p10 = new C9939p(8388611);
                c9939p10.mo39569B0(null);
                c9939p10.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM33136a.m23464P1(c9939p10);
            } else {
                if (componentCallbacksC4919qM23337m2 != null) {
                    C9939p c9939p11 = new C9939p(8388611);
                    c9939p11.mo39569B0(null);
                    c9939p11.mo39570C0(30L);
                    c9939p11.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m2.m23467Q1(c9939p11);
                }
                C9939p c9939p12 = new C9939p(8388613);
                c9939p12.mo39569B0(null);
                c9939p12.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM33136a.m23464P1(c9939p12);
            }
            AbstractC4926t0 abstractC4926t0M23348r4 = fragmentManager.m23348r();
            abstractC4926t0M23348r4.m23606o(containerViewId, componentCallbacksC4919qM33136a, key3);
            abstractC4926t0M23348r4.mo23082j();
            return new C12308p0(c12306o0.getKey(), (C8159c) componentCallbacksC4919qM33136a);
        }
        if (rendering instanceof C12287f) {
            C12287f c12287f = (C12287f) rendering;
            String key4 = c12287f.getKey();
            boolean didGoBack4 = c12287f.getDidGoBack();
            ComponentCallbacksC4919q componentCallbacksC4919qM23337m3 = fragmentManager.m23337m0(containerViewId);
            ComponentCallbacksC4919q componentCallbacksC4919qM21560a = ((componentCallbacksC4919qM23337m3 instanceof C4420m) && Intrinsics.m30301c(componentCallbacksC4919qM23337m3.m23497h0(), key4)) ? componentCallbacksC4919qM23337m3 : C4420m.INSTANCE.m21560a(c12287f.getProps());
            if (didGoBack4) {
                if (componentCallbacksC4919qM23337m3 != null) {
                    C9939p c9939p13 = new C9939p(8388613);
                    c9939p13.mo39569B0(null);
                    c9939p13.mo39570C0(30L);
                    c9939p13.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m3.m23467Q1(c9939p13);
                }
                C9939p c9939p14 = new C9939p(8388611);
                c9939p14.mo39569B0(null);
                c9939p14.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM21560a.m23464P1(c9939p14);
            } else {
                if (componentCallbacksC4919qM23337m3 != null) {
                    C9939p c9939p15 = new C9939p(8388611);
                    c9939p15.mo39569B0(null);
                    c9939p15.mo39570C0(30L);
                    c9939p15.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m3.m23467Q1(c9939p15);
                }
                C9939p c9939p16 = new C9939p(8388613);
                c9939p16.mo39569B0(null);
                c9939p16.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM21560a.m23464P1(c9939p16);
            }
            AbstractC4926t0 abstractC4926t0M23348r5 = fragmentManager.m23348r();
            abstractC4926t0M23348r5.m23606o(containerViewId, componentCallbacksC4919qM21560a, key4);
            abstractC4926t0M23348r5.mo23082j();
            return new C12289g(c12287f.getKey(), (C4420m) componentCallbacksC4919qM21560a);
        }
        if (rendering instanceof C12320v0) {
            C12320v0 c12320v0 = (C12320v0) rendering;
            String key5 = c12320v0.getKey();
            boolean didGoBack5 = c12320v0.getDidGoBack();
            ComponentCallbacksC4919q componentCallbacksC4919qM23337m4 = fragmentManager.m23337m0(containerViewId);
            ComponentCallbacksC4919q componentCallbacksC4919qM43644a = ((componentCallbacksC4919qM23337m4 instanceof C11084h) && Intrinsics.m30301c(componentCallbacksC4919qM23337m4.m23497h0(), key5)) ? componentCallbacksC4919qM23337m4 : C11084h.INSTANCE.m43644a(c12320v0.getProps());
            if (didGoBack5) {
                if (componentCallbacksC4919qM23337m4 != null) {
                    C9939p c9939p17 = new C9939p(8388613);
                    c9939p17.mo39569B0(null);
                    c9939p17.mo39570C0(30L);
                    c9939p17.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m4.m23467Q1(c9939p17);
                }
                C9939p c9939p18 = new C9939p(8388611);
                c9939p18.mo39569B0(null);
                c9939p18.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM43644a.m23464P1(c9939p18);
            } else {
                if (componentCallbacksC4919qM23337m4 != null) {
                    C9939p c9939p19 = new C9939p(8388611);
                    c9939p19.mo39569B0(null);
                    c9939p19.mo39570C0(30L);
                    c9939p19.mo39603z0(new DecelerateInterpolator());
                    componentCallbacksC4919qM23337m4.m23467Q1(c9939p19);
                }
                C9939p c9939p20 = new C9939p(8388613);
                c9939p20.mo39569B0(null);
                c9939p20.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM43644a.m23464P1(c9939p20);
            }
            AbstractC4926t0 abstractC4926t0M23348r6 = fragmentManager.m23348r();
            abstractC4926t0M23348r6.m23606o(containerViewId, componentCallbacksC4919qM43644a, key5);
            abstractC4926t0M23348r6.mo23082j();
            return new C12322w0(c12320v0.getKey(), (C11084h) componentCallbacksC4919qM43644a);
        }
        if (!(rendering instanceof C12275b)) {
            if ((rendering instanceof C12272a) || rendering == null) {
                return null;
            }
            throw new C13944l();
        }
        C12275b c12275b = (C12275b) rendering;
        String key6 = c12275b.getKey();
        boolean didGoBack6 = c12275b.getDidGoBack();
        ComponentCallbacksC4919q componentCallbacksC4919qM23337m5 = fragmentManager.m23337m0(containerViewId);
        ComponentCallbacksC4919q componentCallbacksC4919qM41320a = ((componentCallbacksC4919qM23337m5 instanceof C10305g) && Intrinsics.m30301c(componentCallbacksC4919qM23337m5.m23497h0(), key6)) ? componentCallbacksC4919qM23337m5 : C10305g.INSTANCE.m41320a(c12275b.getProps());
        if (didGoBack6) {
            if (componentCallbacksC4919qM23337m5 != null) {
                C9939p c9939p21 = new C9939p(8388613);
                c9939p21.mo39569B0(null);
                c9939p21.mo39570C0(30L);
                c9939p21.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM23337m5.m23467Q1(c9939p21);
            }
            C9939p c9939p22 = new C9939p(8388611);
            c9939p22.mo39569B0(null);
            c9939p22.mo39603z0(new DecelerateInterpolator());
            componentCallbacksC4919qM41320a.m23464P1(c9939p22);
        } else {
            if (componentCallbacksC4919qM23337m5 != null) {
                C9939p c9939p23 = new C9939p(8388611);
                c9939p23.mo39569B0(null);
                c9939p23.mo39570C0(30L);
                c9939p23.mo39603z0(new DecelerateInterpolator());
                componentCallbacksC4919qM23337m5.m23467Q1(c9939p23);
            }
            C9939p c9939p24 = new C9939p(8388613);
            c9939p24.mo39569B0(null);
            c9939p24.mo39603z0(new DecelerateInterpolator());
            componentCallbacksC4919qM41320a.m23464P1(c9939p24);
        }
        AbstractC4926t0 abstractC4926t0M23348r7 = fragmentManager.m23348r();
        abstractC4926t0M23348r7.m23606o(containerViewId, componentCallbacksC4919qM41320a, key6);
        abstractC4926t0M23348r7.mo23082j();
        return new C12278c(c12275b.getKey(), (C10305g) componentCallbacksC4919qM41320a);
    }

    /* JADX INFO: renamed from: h */
    public final void m47707h(@Nullable InterfaceC12314s0 rendering, @NotNull C10097c binding, @NotNull AbstractC4908k0 fragmentManager) {
        InterfaceC12328z0 interfaceC12328z0M47706g;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (rendering == null) {
            return;
        }
        if (this.sandboxFlags.getIsSandboxModeEnabled()) {
            m47708i(binding);
        } else {
            binding.f37918b.setVisibility(8);
        }
        InterfaceC12328z0 interfaceC12328z0 = this.currentStepRendering;
        if (Intrinsics.m30301c(interfaceC12328z0 != null ? interfaceC12328z0.getName() : null, rendering.getKey())) {
            interfaceC12328z0M47706g = this.currentStepRendering;
        } else {
            interfaceC12328z0M47706g = m47706g(rendering, fragmentManager, binding.f37919c.getId());
            this.currentStepRendering = interfaceC12328z0M47706g;
        }
        if (rendering instanceof C12280c1) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.UiStepWorkflowRendering");
            ((C12283d1) interfaceC12328z0M47706g).getFragment().m49444m2((InterfaceC12286e1) rendering);
            return;
        }
        if (rendering instanceof C12274a1) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.UiStepRendering");
            C12274a1 c12274a1 = (C12274a1) rendering;
            ((C12277b1) interfaceC12328z0M47706g).getFragment().m28178q2(c12274a1.getProps(), c12274a1.getHandler());
            return;
        }
        if (rendering instanceof C12318u0) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.LoadingRendering");
            ((C12316t0) interfaceC12328z0M47706g).getFragment().m44672s2((C12318u0) rendering);
            return;
        }
        if (rendering instanceof C12272a) {
            return;
        }
        if (rendering instanceof C12281d) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.DocumentWorkflowRendering");
            ((C12284e) interfaceC12328z0M47706g).getFragment().m49444m2((InterfaceC12286e1) rendering);
            return;
        }
        if (rendering instanceof C12275b) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.DocumentStepRendering");
            C12275b c12275b = (C12275b) rendering;
            ((C12278c) interfaceC12328z0M47706g).getFragment().m41317w2(c12275b.getProps(), c12275b.getHandler());
            return;
        }
        if (rendering instanceof C12291h) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.GovernmentIdWorkflowRendering");
            ((C12293i) interfaceC12328z0M47706g).getFragment().m49444m2((InterfaceC12286e1) rendering);
            return;
        }
        if (rendering instanceof C12287f) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.GovernmentIdStepRendering");
            C12287f c12287f = (C12287f) rendering;
            ((C12289g) interfaceC12328z0M47706g).getFragment().m21554R2(c12287f.getProps(), c12287f.getHandler());
            return;
        }
        if (rendering instanceof C12306o0) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.IntegrationStepRendering");
            C12306o0 c12306o0 = (C12306o0) rendering;
            ((C12308p0) interfaceC12328z0M47706g).getFragment().m33134r2(c12306o0.getProps(), c12306o0.getHandler());
        } else if (rendering instanceof C12310q0) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.IntegrationWorkflowRendering");
            ((C12312r0) interfaceC12328z0M47706g).getFragment().m49444m2((InterfaceC12286e1) rendering);
        } else if (rendering instanceof C12324x0) {
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.SelfieWorkflowRendering");
            ((C12326y0) interfaceC12328z0M47706g).getFragment().m49444m2((InterfaceC12286e1) rendering);
        } else {
            if (!(rendering instanceof C12320v0)) {
                throw new C13944l();
            }
            Intrinsics.m30302d(interfaceC12328z0M47706g, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.state.SelfieStepRendering");
            C12320v0 c12320v0 = (C12320v0) rendering;
            ((C12322w0) interfaceC12328z0M47706g).getFragment().m43634J2(c12320v0.getProps(), c12320v0.getHandler());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m47708i(final C10097c binding) {
        final Context context = binding.getRoot().getContext();
        binding.f37918b.setVisibility(0);
        binding.f37918b.setOnClickListener(new View.OnClickListener() { // from class: vp.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12304n0.m47700j(this.f45329a, binding, view);
            }
        });
        binding.f37918b.setOnLongClickListener(new View.OnLongClickListener() { // from class: vp.i0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return C12304n0.m47701k(this.f45333a, context, view);
            }
        });
        FloatingActionButton floatingActionButton = binding.f37918b;
        Intrinsics.checkNotNullExpressionValue(floatingActionButton, "floatingActionButton");
        C7355g.m30814g(floatingActionButton, new Function1() { // from class: vp.j0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12304n0.m47702l(binding, (WindowInsetsCompat) obj);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final void m47709m(Context context) {
        if (this.optionsDialog != null) {
            return;
        }
        final Dialog dialog = new Dialog(context, C6841j.f26528d);
        C7671a c7671aM31727c = C7671a.m31727c(LayoutInflater.from(dialog.getContext()));
        Intrinsics.checkNotNullExpressionValue(c7671aM31727c, "inflate(...)");
        dialog.setContentView(c7671aM31727c.getRoot());
        c7671aM31727c.f29236c.setTitle("Sandbox options");
        c7671aM31727c.f29236c.setNavigationIcon(C12950s.f47509u);
        c7671aM31727c.f29236c.setNavigationOnClickListener(new View.OnClickListener() { // from class: vp.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12304n0.m47703n(dialog, view);
            }
        });
        c7671aM31727c.f29235b.setChecked(this.sandboxFlags.m30753b());
        c7671aM31727c.f29235b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: vp.l0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                C12304n0.m47704o(this.f45342a, compoundButton, z10);
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: vp.m0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C12304n0.m47705p(this.f45345a, dialogInterface);
            }
        });
        this.optionsDialog = dialog;
        dialog.show();
    }
}
