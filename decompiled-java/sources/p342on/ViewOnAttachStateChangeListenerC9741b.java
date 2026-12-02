package p342on;

import android.view.View;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0720u;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: on.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B%\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\tH\u0001¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010&¨\u0006-"}, m29992d2 = {"Lon/b;", "Lon/d;", "Landroidx/lifecycle/s;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/lifecycle/p;", "Lkotlin/Function1;", "Landroid/view/View;", "Landroidx/lifecycle/l;", "findParentLifecycle", BuildConfig.FLAVOR, "enforceMainThread", "<init>", "(Lkotlin/jvm/functions/Function1;Z)V", "v", BuildConfig.FLAVOR, "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", Payload.SOURCE, "Landroidx/lifecycle/l$a;", "event", "g", "(Landroidx/lifecycle/s;Landroidx/lifecycle/l$a;)V", "K", "()V", "a", "()Landroidx/lifecycle/l;", "isAttached", "b", "(Z)V", "Lkotlin/jvm/functions/Function1;", "Landroid/view/View;", "view", "Landroidx/lifecycle/u;", "c", "Landroidx/lifecycle/u;", "localLifecycle", "d", "Z", "hasBeenDestroyed", "e", "Landroidx/lifecycle/l;", "parentLifecycle", "f", "destroyOnDetach", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class ViewOnAttachStateChangeListenerC9741b implements InterfaceC9743d, InterfaceC0716s, View.OnAttachStateChangeListener, InterfaceC0710p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<View, AbstractC0702l> findParentLifecycle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public View view;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0720u localLifecycle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean hasBeenDestroyed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public AbstractC0702l parentLifecycle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean destroyOnDetach;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnAttachStateChangeListenerC9741b(@NotNull Function1<? super View, ? extends AbstractC0702l> findParentLifecycle, boolean z10) {
        C0720u c0720uM3724g;
        Intrinsics.checkNotNullParameter(findParentLifecycle, "findParentLifecycle");
        this.findParentLifecycle = findParentLifecycle;
        if (z10) {
            c0720uM3724g = new C0720u(this);
        } else {
            c0720uM3724g = C0720u.m3724g(this);
            Intrinsics.checkNotNullExpressionValue(c0720uM3724g, "createUnsafe(this)");
        }
        this.localLifecycle = c0720uM3724g;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m39037c(ViewOnAttachStateChangeListenerC9741b viewOnAttachStateChangeListenerC9741b, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            View view = viewOnAttachStateChangeListenerC9741b.view;
            z10 = view == null ? false : view.isAttachedToWindow();
        }
        viewOnAttachStateChangeListenerC9741b.m39039b(z10);
    }

    @Override // p342on.InterfaceC9743d
    /* JADX INFO: renamed from: K */
    public void mo39038K() {
        if (this.destroyOnDetach) {
            return;
        }
        this.destroyOnDetach = true;
        m39037c(this, false, 1, null);
    }

    @Override // androidx.p637lifecycle.InterfaceC0716s
    @NotNull
    /* JADX INFO: renamed from: a */
    public AbstractC0702l mo3649a() {
        return this.localLifecycle;
    }

    /* JADX INFO: renamed from: b */
    public final void m39039b(boolean isAttached) {
        AbstractC0702l abstractC0702l = this.parentLifecycle;
        AbstractC0702l.b state = abstractC0702l == null ? null : abstractC0702l.getState();
        AbstractC0702l.b state2 = this.localLifecycle.getState();
        Intrinsics.checkNotNullExpressionValue(state2, "localLifecycle.currentState");
        AbstractC0702l.b bVar = AbstractC0702l.b.DESTROYED;
        if (state2 == bVar || this.hasBeenDestroyed) {
            this.view = null;
            return;
        }
        C0720u c0720u = this.localLifecycle;
        if (this.destroyOnDetach && !isAttached) {
            state = bVar;
        } else if (state == null && state2 != (state = AbstractC0702l.b.INITIALIZED)) {
            throw new AssertionError("Must have a parent lifecycle after attaching and until being destroyed.");
        }
        if (state == bVar) {
            this.hasBeenDestroyed = true;
            AbstractC0702l abstractC0702l2 = this.parentLifecycle;
            if (abstractC0702l2 != null) {
                abstractC0702l2.mo3681d(this);
            }
            this.parentLifecycle = null;
            View view = this.view;
            if (view != null) {
                this.view = null;
                view.removeOnAttachStateChangeListener(this);
            }
            AbstractC0702l.b bVar2 = AbstractC0702l.b.INITIALIZED;
            if (state2 == bVar2) {
                bVar = bVar2;
            }
        } else {
            bVar = state;
        }
        c0720u.m3734o(bVar);
    }

    @Override // androidx.p637lifecycle.InterfaceC0710p
    /* JADX INFO: renamed from: g */
    public void mo3605g(@NotNull InterfaceC0716s source, @NotNull AbstractC0702l.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        m39037c(this, false, 1, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View v8) {
        Intrinsics.checkNotNullParameter(v8, "v");
        if (this.localLifecycle.getState() == AbstractC0702l.b.DESTROYED || this.hasBeenDestroyed) {
            return;
        }
        this.view = v8;
        AbstractC0702l abstractC0702l = this.parentLifecycle;
        AbstractC0702l abstractC0702lInvoke = this.findParentLifecycle.invoke(v8);
        this.parentLifecycle = abstractC0702lInvoke;
        if (abstractC0702lInvoke != abstractC0702l) {
            if (abstractC0702l != null) {
                abstractC0702l.mo3681d(this);
            }
            AbstractC0702l abstractC0702l2 = this.parentLifecycle;
            if (abstractC0702l2 != null) {
                abstractC0702l2.mo3678a(this);
            }
        }
        m39039b(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View v8) {
        Intrinsics.checkNotNullParameter(v8, "v");
        m39039b(false);
    }

    public /* synthetic */ ViewOnAttachStateChangeListenerC9741b(Function1 function1, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i10 & 2) != 0 ? true : z10);
    }
}
