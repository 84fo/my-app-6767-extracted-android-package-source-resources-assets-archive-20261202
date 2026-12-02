package p313nn;

import android.content.Context;
import android.view.View;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p089e.AbstractC3979m0;
import p089e.InterfaceC3989r0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004*\u0001\u001b\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R!\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Lnn/j;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/lifecycle/f;", "Landroid/view/View;", "view", "Lkotlin/Function0;", BuildConfig.FLAVOR, "Lcom/squareup/workflow1/ui/BackPressHandler;", "handler", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "b", "()V", "c", "attachedView", "onViewAttachedToWindow", "(Landroid/view/View;)V", "detachedView", "onViewDetachedFromWindow", "Landroidx/lifecycle/s;", "owner", "onDestroy", "(Landroidx/lifecycle/s;)V", "a", "Landroid/view/View;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "nn/j$a", "Lnn/j$a;", "onBackPressedCallback", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class ViewOnAttachStateChangeListenerC8799j implements View.OnAttachStateChangeListener, InterfaceC0690f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> handler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final a onBackPressedCallback;

    /* JADX INFO: renamed from: nn.j$a */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"nn/j$a", "Le/m0;", BuildConfig.FLAVOR, "handleOnBackPressed", "()V", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class a extends AbstractC3979m0 {
        public a() {
            super(false);
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackPressed() {
            ViewOnAttachStateChangeListenerC8799j.this.m36176a().invoke();
        }
    }

    public ViewOnAttachStateChangeListenerC8799j(@NotNull View view, @NotNull Function0<Unit> handler) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.view = view;
        this.handler = handler;
        this.onBackPressedCallback = new a();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Function0<Unit> m36176a() {
        return this.handler;
    }

    /* JADX INFO: renamed from: b */
    public final void m36177b() {
        AbstractC0702l abstractC0702lMo3649a;
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        InterfaceC3989r0 interfaceC3989r0M36137b = C8789e.m36137b(context);
        if (interfaceC3989r0M36137b == null) {
            return;
        }
        interfaceC3989r0M36137b.mo20180P().m20216d(interfaceC3989r0M36137b, this.onBackPressedCallback);
        this.view.addOnAttachStateChangeListener(this);
        if (this.view.isAttachedToWindow()) {
            onViewAttachedToWindow(this.view);
        }
        InterfaceC0716s interfaceC0716sM3641a = androidx.p637lifecycle.View.m3641a(this.view);
        if (interfaceC0716sM3641a == null || (abstractC0702lMo3649a = interfaceC0716sM3641a.mo3649a()) == null) {
            return;
        }
        abstractC0702lMo3649a.mo3678a(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m36178c() {
        AbstractC0702l abstractC0702lMo3649a;
        this.onBackPressedCallback.remove();
        this.view.removeOnAttachStateChangeListener(this);
        InterfaceC0716s interfaceC0716sM3641a = androidx.p637lifecycle.View.m3641a(this.view);
        if (interfaceC0716sM3641a == null || (abstractC0702lMo3649a = interfaceC0716sM3641a.mo3649a()) == null) {
            return;
        }
        abstractC0702lMo3649a.mo3681d(this);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        m36178c();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View attachedView) {
        Intrinsics.checkNotNullParameter(attachedView, "attachedView");
        if (this.view != attachedView) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.onBackPressedCallback.setEnabled(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View detachedView) {
        Intrinsics.checkNotNullParameter(detachedView, "detachedView");
        if (this.view != detachedView) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.onBackPressedCallback.setEnabled(false);
    }
}
