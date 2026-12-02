package p121f4;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p089e.BackEventCompat;
import p094e4.C4062b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f4.c1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0013\b \u0018\u0000 42\u00020\u0001:\u0004=A %B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010\u0019J%\u0010%\u001a\u00020\r2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0#2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\r2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0#H\u0010¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\r¢\u0006\u0004\b-\u0010\u0019J\u0019\u00100\u001a\u0004\u0018\u00010\u001e2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u0004\u0018\u00010\u001e2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00101J'\u00104\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u00020\u00142\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001e06H\u0002¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020\u00142\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001e06H\u0002¢\u0006\u0004\b:\u00109J\u000f\u0010;\u001a\u00020\rH\u0002¢\u0006\u0004\b;\u0010\u0019J\u001d\u0010<\u001a\u00020\r2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0#H\u0002¢\u0006\u0004\b<\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001e068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001e068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010BR\u0016\u0010F\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010ER\u0016\u0010G\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010ER\u0016\u0010H\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010E¨\u0006I"}, m29992d2 = {"Lf4/c1;", BuildConfig.FLAVOR, "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "Lf4/r0;", "fragmentStateManager", "Lf4/c1$d$a;", "s", "(Lf4/r0;)Lf4/c1$d$a;", "Lf4/c1$d$b;", "finalState", BuildConfig.FLAVOR, "j", "(Lf4/c1$d$b;Lf4/r0;)V", "m", "(Lf4/r0;)V", "k", "l", BuildConfig.FLAVOR, "isPop", "D", "(Z)V", "z", "()V", "y", "()Z", "r", "n", "Lf4/c1$d;", "operation", "c", "(Lf4/c1$d;)V", "q", BuildConfig.FLAVOR, "operations", "d", "(Ljava/util/List;Z)V", "e", "(Ljava/util/List;)V", "Le/b;", "backEvent", "A", "(Le/b;)V", "f", "Lf4/q;", "fragment", "o", "(Lf4/q;)Lf4/c1$d;", "p", "lifecycleImpact", "g", "(Lf4/c1$d$b;Lf4/c1$d$a;Lf4/r0;)V", BuildConfig.FLAVOR, "newPendingOperations", "x", "(Ljava/util/List;)Z", "w", "C", "B", "a", "Landroid/view/ViewGroup;", "t", "()Landroid/view/ViewGroup;", "b", "Ljava/util/List;", "pendingOperations", "runningOperations", "Z", "runningNonSeekableTransition", "operationDirectionIsPop", "isContainerPostponed", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public abstract class AbstractC4890c1 {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup container;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<d> pendingOperations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<d> runningOperations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean runningNonSeekableTransition;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean operationDirectionIsPop;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isContainerPostponed;

    /* JADX INFO: renamed from: f4.c1$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lf4/c1$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/view/ViewGroup;", "container", "Lf4/k0;", "fragmentManager", "Lf4/c1;", "a", "(Landroid/view/ViewGroup;Lf4/k0;)Lf4/c1;", "Lf4/d1;", "factory", "b", "(Landroid/view/ViewGroup;Lf4/d1;)Lf4/c1;", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC4890c1 m23140a(@NotNull ViewGroup container, @NotNull AbstractC4908k0 fragmentManager) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            InterfaceC4893d1 interfaceC4893d1M23272F0 = fragmentManager.m23272F0();
            Intrinsics.checkNotNullExpressionValue(interfaceC4893d1M23272F0, "fragmentManager.specialEffectsControllerFactory");
            return m23141b(container, interfaceC4893d1M23272F0);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AbstractC4890c1 m23141b(@NotNull ViewGroup container, @NotNull InterfaceC4893d1 factory) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Object tag = container.getTag(C4062b.f17031b);
            if (tag instanceof AbstractC4890c1) {
                return (AbstractC4890c1) tag;
            }
            AbstractC4890c1 abstractC4890c1Mo23189a = factory.mo23189a(container);
            Intrinsics.checkNotNullExpressionValue(abstractC4890c1Mo23189a, "factory.createController(container)");
            container.setTag(C4062b.f17031b, abstractC4890c1Mo23189a);
            return abstractC4890c1Mo23189a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: f4.c1$b */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0018"}, m29992d2 = {"Lf4/c1$b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/view/ViewGroup;", "container", BuildConfig.FLAVOR, "g", "(Landroid/view/ViewGroup;)V", "f", "Le/b;", "backEvent", "e", "(Le/b;Landroid/view/ViewGroup;)V", "d", "a", "c", BuildConfig.FLAVOR, "Z", "b", "()Z", "isSeekingSupported", "isStarted", "isCancelled", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean isSeekingSupported;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean isStarted;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean isCancelled;

        /* JADX INFO: renamed from: a */
        public final void m23142a(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.isCancelled) {
                mo23144c(container);
            }
            this.isCancelled = true;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public boolean getIsSeekingSupported() {
            return this.isSeekingSupported;
        }

        /* JADX INFO: renamed from: c */
        public void mo23144c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* JADX INFO: renamed from: d */
        public void mo23145d(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* JADX INFO: renamed from: e */
        public void mo23146e(@NotNull BackEventCompat backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* JADX INFO: renamed from: f */
        public void mo23147f(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        /* JADX INFO: renamed from: g */
        public final void m23148g(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.isStarted) {
                mo23147f(container);
            }
            this.isStarted = true;
        }
    }

    /* JADX INFO: renamed from: f4.c1$c */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0010¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lf4/c1$c;", "Lf4/c1$d;", "Lf4/c1$d$b;", "finalState", "Lf4/c1$d$a;", "lifecycleImpact", "Lf4/r0;", "fragmentStateManager", "<init>", "(Lf4/c1$d$b;Lf4/c1$d$a;Lf4/r0;)V", BuildConfig.FLAVOR, "p", "()V", "d", "l", "Lf4/r0;", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class c extends d {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final C4922r0 fragmentStateManager;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull d.b finalState, @NotNull d.a lifecycleImpact, @NotNull C4922r0 fragmentStateManager) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
            ComponentCallbacksC4919q componentCallbacksC4919qM23560k = fragmentStateManager.m23560k();
            Intrinsics.checkNotNullExpressionValue(componentCallbacksC4919qM23560k, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, componentCallbacksC4919qM23560k);
            this.fragmentStateManager = fragmentStateManager;
        }

        @Override // p121f4.AbstractC4890c1.d
        /* JADX INFO: renamed from: d */
        public void mo23149d() {
            super.mo23149d();
            getFragment().f19944n = false;
            this.fragmentStateManager.m23562m();
        }

        @Override // p121f4.AbstractC4890c1.d
        /* JADX INFO: renamed from: p */
        public void mo23150p() {
            if (getIsStarted()) {
                return;
            }
            super.mo23150p();
            if (getLifecycleImpact() != d.a.ADDING) {
                if (getLifecycleImpact() == d.a.REMOVING) {
                    ComponentCallbacksC4919q componentCallbacksC4919qM23560k = this.fragmentStateManager.m23560k();
                    Intrinsics.checkNotNullExpressionValue(componentCallbacksC4919qM23560k, "fragmentStateManager.fragment");
                    View viewM23453J1 = componentCallbacksC4919qM23560k.m23453J1();
                    Intrinsics.checkNotNullExpressionValue(viewM23453J1, "fragment.requireView()");
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewM23453J1.findFocus() + " on view " + viewM23453J1 + " for Fragment " + componentCallbacksC4919qM23560k);
                    }
                    viewM23453J1.clearFocus();
                    return;
                }
                return;
            }
            ComponentCallbacksC4919q componentCallbacksC4919qM23560k2 = this.fragmentStateManager.m23560k();
            Intrinsics.checkNotNullExpressionValue(componentCallbacksC4919qM23560k2, "fragmentStateManager.fragment");
            View viewFindFocus = componentCallbacksC4919qM23560k2.f19911K.findFocus();
            if (viewFindFocus != null) {
                componentCallbacksC4919qM23560k2.m23470R1(viewFindFocus);
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + componentCallbacksC4919qM23560k2);
                }
            }
            View viewM23453J2 = getFragment().m23453J1();
            Intrinsics.checkNotNullExpressionValue(viewM23453J2, "this.fragment.requireView()");
            if (viewM23453J2.getParent() == null) {
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Adding fragment " + componentCallbacksC4919qM23560k2 + " view " + viewM23453J2 + " to container in onStart");
                }
                this.fragmentStateManager.m23551b();
                viewM23453J2.setAlpha(0.0f);
            }
            if (viewM23453J2.getAlpha() == 0.0f && viewM23453J2.getVisibility() == 0) {
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Making view " + viewM23453J2 + " INVISIBLE in onStart");
                }
                viewM23453J2.setVisibility(4);
            }
            viewM23453J2.setAlpha(componentCallbacksC4919qM23560k2.m23465Q());
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Setting view alpha to " + componentCallbacksC4919qM23560k2.m23465Q() + " in onStart");
            }
        }
    }

    /* JADX INFO: renamed from: f4.c1$d */
    @Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0011¢\u0006\u0004\b\u001f\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010.R$\u00105\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u00102\u001a\u0004\b3\u00104R$\u00108\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R*\u0010<\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u0010;R$\u0010>\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b=\u00104R\"\u0010A\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00102\u001a\u0004\b?\u00104\"\u0004\b@\u0010;R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010.R \u0010E\u001a\b\u0012\u0004\u0012\u00020\u00180C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b6\u0010D¨\u0006F"}, m29992d2 = {"Lf4/c1$d;", BuildConfig.FLAVOR, "Lf4/c1$d$b;", "finalState", "Lf4/c1$d$a;", "lifecycleImpact", "Lf4/q;", "fragment", "<init>", "(Lf4/c1$d$b;Lf4/c1$d$a;Lf4/q;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Landroid/view/ViewGroup;", "container", BuildConfig.FLAVOR, "c", "(Landroid/view/ViewGroup;)V", "o", "(Lf4/c1$d$b;Lf4/c1$d$a;)V", "Ljava/lang/Runnable;", "listener", "a", "(Ljava/lang/Runnable;)V", "Lf4/c1$b;", "effect", "b", "(Lf4/c1$b;)V", "e", "p", "()V", "d", "Lf4/c1$d$b;", "g", "()Lf4/c1$d$b;", "setFinalState", "(Lf4/c1$d$b;)V", "Lf4/c1$d$a;", "i", "()Lf4/c1$d$a;", "setLifecycleImpact", "(Lf4/c1$d$a;)V", "Lf4/q;", "h", "()Lf4/q;", BuildConfig.FLAVOR, "Ljava/util/List;", "completionListeners", BuildConfig.FLAVOR, "<set-?>", "Z", "k", "()Z", "isCanceled", "f", "l", "isComplete", "m", "r", "(Z)V", "isSeeking", "n", "isStarted", "j", "q", "isAwaitingContainerChanges", "_effects", BuildConfig.FLAVOR, "()Ljava/util/List;", "effects", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public b finalState;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public a lifecycleImpact;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final ComponentCallbacksC4919q fragment;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<Runnable> completionListeners;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean isCanceled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean isComplete;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public boolean isSeeking;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public boolean isStarted;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public boolean isAwaitingContainerChanges;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final List<b> _effects;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final List<b> effects;

        /* JADX INFO: renamed from: f4.c1$d$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m29992d2 = {"Lf4/c1$d$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: renamed from: f4.c1$d$b */
        @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nj\u0002\b\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m29992d2 = {"Lf4/c1$d$b;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "container", BuildConfig.FLAVOR, "b", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "a", "c", "d", "e", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: f4.c1$d$b$a, reason: from kotlin metadata */
            @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lf4/c1$d$b$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/view/View;", "Lf4/c1$d$b;", "a", "(Landroid/view/View;)Lf4/c1$d$b;", BuildConfig.FLAVOR, "visibility", "b", "(I)Lf4/c1$d$b;", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                /* JADX INFO: renamed from: a */
                public final b m23171a(@NotNull View view) {
                    Intrinsics.checkNotNullParameter(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : m23172b(view.getVisibility());
                }

                @NotNull
                /* JADX INFO: renamed from: b */
                public final b m23172b(int visibility) {
                    if (visibility == 0) {
                        return b.VISIBLE;
                    }
                    if (visibility == 4) {
                        return b.INVISIBLE;
                    }
                    if (visibility == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + visibility);
                }

                public Companion() {
                }
            }

            /* JADX INFO: renamed from: f4.c1$d$b$b, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
            public /* synthetic */ class C14078b {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f19709a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f19709a = iArr;
                }
            }

            @NotNull
            /* JADX INFO: renamed from: c */
            public static final b m23169c(int i10) {
                return INSTANCE.m23172b(i10);
            }

            /* JADX INFO: renamed from: b */
            public final void m23170b(@NotNull View view, @NotNull ViewGroup container) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(container, "container");
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Calling apply state");
                }
                int i10 = C14078b.f19709a[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (AbstractC4908k0.m23245N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (AbstractC4908k0.m23245N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + container);
                        }
                        container.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* JADX INFO: renamed from: f4.c1$d$c */
        @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f19710a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f19710a = iArr;
            }
        }

        public d(@NotNull b finalState, @NotNull a lifecycleImpact, @NotNull ComponentCallbacksC4919q fragment) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.finalState = finalState;
            this.lifecycleImpact = lifecycleImpact;
            this.fragment = fragment;
            this.completionListeners = new ArrayList();
            this.isAwaitingContainerChanges = true;
            ArrayList arrayList = new ArrayList();
            this._effects = arrayList;
            this.effects = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final void m23151a(@NotNull Runnable listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.completionListeners.add(listener);
        }

        /* JADX INFO: renamed from: b */
        public final void m23152b(@NotNull b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            this._effects.add(effect);
        }

        /* JADX INFO: renamed from: c */
        public final void m23153c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.isStarted = false;
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            if (this._effects.isEmpty()) {
                mo23149d();
                return;
            }
            Iterator it = CollectionsKt.m30014M0(this.effects).iterator();
            while (it.hasNext()) {
                ((b) it.next()).m23142a(container);
            }
        }

        /* JADX INFO: renamed from: d */
        public void mo23149d() {
            this.isStarted = false;
            if (this.isComplete) {
                return;
            }
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.isComplete = true;
            Iterator<T> it = this.completionListeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m23154e(@NotNull b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            if (this._effects.remove(effect) && this._effects.isEmpty()) {
                mo23149d();
            }
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final List<b> m23155f() {
            return this.effects;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final b getFinalState() {
            return this.finalState;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final ComponentCallbacksC4919q getFragment() {
            return this.fragment;
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final a getLifecycleImpact() {
            return this.lifecycleImpact;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getIsAwaitingContainerChanges() {
            return this.isAwaitingContainerChanges;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getIsCanceled() {
            return this.isCanceled;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getIsComplete() {
            return this.isComplete;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getIsSeeking() {
            return this.isSeeking;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getIsStarted() {
            return this.isStarted;
        }

        /* JADX INFO: renamed from: o */
        public final void m23164o(@NotNull b finalState, @NotNull a lifecycleImpact) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            int i10 = c.f19710a[lifecycleImpact.ordinal()];
            if (i10 == 1) {
                if (this.finalState == b.REMOVED) {
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.lifecycleImpact + " to ADDING.");
                    }
                    this.finalState = b.VISIBLE;
                    this.lifecycleImpact = a.ADDING;
                    this.isAwaitingContainerChanges = true;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> REMOVED. mLifecycleImpact  = " + this.lifecycleImpact + " to REMOVING.");
                }
                this.finalState = b.REMOVED;
                this.lifecycleImpact = a.REMOVING;
                this.isAwaitingContainerChanges = true;
                return;
            }
            if (i10 == 3 && this.finalState != b.REMOVED) {
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.fragment + " mFinalState = " + this.finalState + " -> " + finalState + '.');
                }
                this.finalState = finalState;
            }
        }

        /* JADX INFO: renamed from: p */
        public void mo23150p() {
            this.isStarted = true;
        }

        /* JADX INFO: renamed from: q */
        public final void m23165q(boolean z10) {
            this.isAwaitingContainerChanges = z10;
        }

        /* JADX INFO: renamed from: r */
        public final void m23166r(boolean z10) {
            this.isSeeking = z10;
        }

        @NotNull
        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.finalState + " lifecycleImpact = " + this.lifecycleImpact + " fragment = " + this.fragment + '}';
        }
    }

    /* JADX INFO: renamed from: f4.c1$e */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19711a;

        static {
            int[] iArr = new int[d.a.values().length];
            try {
                iArr[d.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f19711a = iArr;
        }
    }

    public AbstractC4890c1(@NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
        this.pendingOperations = new ArrayList();
        this.runningOperations = new ArrayList();
    }

    /* JADX INFO: renamed from: h */
    public static final void m23112h(AbstractC4890c1 this$0, c operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        if (this$0.pendingOperations.contains(operation)) {
            d.b finalState = operation.getFinalState();
            View view = operation.getFragment().f19911K;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            finalState.m23170b(view, this$0.container);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m23113i(AbstractC4890c1 this$0, c operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.pendingOperations.remove(operation);
        this$0.runningOperations.remove(operation);
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public static final AbstractC4890c1 m23114u(@NotNull ViewGroup viewGroup, @NotNull AbstractC4908k0 abstractC4908k0) {
        return INSTANCE.m23140a(viewGroup, abstractC4908k0);
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public static final AbstractC4890c1 m23115v(@NotNull ViewGroup viewGroup, @NotNull InterfaceC4893d1 interfaceC4893d1) {
        return INSTANCE.m23141b(viewGroup, interfaceC4893d1);
    }

    /* JADX INFO: renamed from: A */
    public final void m23116A(@NotNull BackEventCompat backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.getProgress());
        }
        List<d> list = this.runningOperations;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C7229u.m30254z(arrayList, ((d) it.next()).m23155f());
        }
        List listM0 = CollectionsKt.m30014M0(CollectionsKt.m30018Q0(arrayList));
        int size = listM0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listM0.get(i10)).mo23146e(backEvent, this.container);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m23117B(List<d> operations) {
        int size = operations.size();
        for (int i10 = 0; i10 < size; i10++) {
            operations.get(i10).mo23150p();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            C7229u.m30254z(arrayList, ((d) it.next()).m23155f());
        }
        List listM0 = CollectionsKt.m30014M0(CollectionsKt.m30018Q0(arrayList));
        int size2 = listM0.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((b) listM0.get(i11)).m23148g(this.container);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m23118C() {
        for (d dVar : this.pendingOperations) {
            if (dVar.getLifecycleImpact() == d.a.ADDING) {
                View viewM23453J1 = dVar.getFragment().m23453J1();
                Intrinsics.checkNotNullExpressionValue(viewM23453J1, "fragment.requireView()");
                dVar.m23164o(d.b.INSTANCE.m23172b(viewM23453J1.getVisibility()), d.a.NONE);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m23119D(boolean isPop) {
        this.operationDirectionIsPop = isPop;
    }

    /* JADX INFO: renamed from: c */
    public final void m23120c(@NotNull d operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (operation.getIsAwaitingContainerChanges()) {
            d.b finalState = operation.getFinalState();
            View viewM23453J1 = operation.getFragment().m23453J1();
            Intrinsics.checkNotNullExpressionValue(viewM23453J1, "operation.fragment.requireView()");
            finalState.m23170b(viewM23453J1, this.container);
            operation.m23165q(false);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo23121d(@NotNull List<d> operations, boolean isPop);

    /* JADX INFO: renamed from: e */
    public void m23122e(@NotNull List<d> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            C7229u.m30254z(arrayList, ((d) it.next()).m23155f());
        }
        List listM0 = CollectionsKt.m30014M0(CollectionsKt.m30018Q0(arrayList));
        int size = listM0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) listM0.get(i10)).mo23145d(this.container);
        }
        int size2 = operations.size();
        for (int i11 = 0; i11 < size2; i11++) {
            m23120c(operations.get(i11));
        }
        List listM1 = CollectionsKt.m30014M0(operations);
        int size3 = listM1.size();
        for (int i12 = 0; i12 < size3; i12++) {
            d dVar = (d) listM1.get(i12);
            if (dVar.m23155f().isEmpty()) {
                dVar.mo23149d();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m23123f() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        m23117B(this.runningOperations);
        m23122e(this.runningOperations);
    }

    /* JADX INFO: renamed from: g */
    public final void m23124g(d.b finalState, d.a lifecycleImpact, C4922r0 fragmentStateManager) {
        synchronized (this.pendingOperations) {
            try {
                ComponentCallbacksC4919q componentCallbacksC4919qM23560k = fragmentStateManager.m23560k();
                Intrinsics.checkNotNullExpressionValue(componentCallbacksC4919qM23560k, "fragmentStateManager.fragment");
                d dVarM23130o = m23130o(componentCallbacksC4919qM23560k);
                if (dVarM23130o == null) {
                    if (fragmentStateManager.m23560k().f19944n || fragmentStateManager.m23560k().f19943m) {
                        ComponentCallbacksC4919q componentCallbacksC4919qM23560k2 = fragmentStateManager.m23560k();
                        Intrinsics.checkNotNullExpressionValue(componentCallbacksC4919qM23560k2, "fragmentStateManager.fragment");
                        dVarM23130o = m23131p(componentCallbacksC4919qM23560k2);
                    } else {
                        dVarM23130o = null;
                    }
                }
                if (dVarM23130o != null) {
                    dVarM23130o.m23164o(finalState, lifecycleImpact);
                    return;
                }
                final c cVar = new c(finalState, lifecycleImpact, fragmentStateManager);
                this.pendingOperations.add(cVar);
                cVar.m23151a(new Runnable() { // from class: f4.a1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4890c1.m23112h(this.f19654a, cVar);
                    }
                });
                cVar.m23151a(new Runnable() { // from class: f4.b1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4890c1.m23113i(this.f19670a, cVar);
                    }
                });
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m23125j(@NotNull d.b finalState, @NotNull C4922r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.m23560k());
        }
        m23124g(finalState, d.a.ADDING, fragmentStateManager);
    }

    /* JADX INFO: renamed from: k */
    public final void m23126k(@NotNull C4922r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.m23560k());
        }
        m23124g(d.b.GONE, d.a.NONE, fragmentStateManager);
    }

    /* JADX INFO: renamed from: l */
    public final void m23127l(@NotNull C4922r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.m23560k());
        }
        m23124g(d.b.REMOVED, d.a.REMOVING, fragmentStateManager);
    }

    /* JADX INFO: renamed from: m */
    public final void m23128m(@NotNull C4922r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.m23560k());
        }
        m23124g(d.b.VISIBLE, d.a.NONE, fragmentStateManager);
    }

    /* JADX INFO: renamed from: n */
    public final void m23129n() {
        boolean z10;
        if (this.isContainerPostponed) {
            return;
        }
        if (!this.container.isAttachedToWindow()) {
            m23132q();
            this.operationDirectionIsPop = false;
            return;
        }
        synchronized (this.pendingOperations) {
            try {
                List<d> listO0 = CollectionsKt.m30016O0(this.runningOperations);
                this.runningOperations.clear();
                Iterator it = listO0.iterator();
                while (true) {
                    z10 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    d dVar = (d) it.next();
                    if (this.pendingOperations.isEmpty() || !dVar.getFragment().f19944n) {
                        z10 = false;
                    }
                    dVar.m23166r(z10);
                }
                for (d dVar2 : listO0) {
                    if (this.runningNonSeekableTransition) {
                        if (AbstractC4908k0.m23245N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + dVar2);
                        }
                        dVar2.mo23149d();
                    } else {
                        if (AbstractC4908k0.m23245N0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + dVar2);
                        }
                        dVar2.m23153c(this.container);
                    }
                    this.runningNonSeekableTransition = false;
                    if (!dVar2.getIsComplete()) {
                        this.runningOperations.add(dVar2);
                    }
                }
                if (!this.pendingOperations.isEmpty()) {
                    m23118C();
                    List<d> listO1 = CollectionsKt.m30016O0(this.pendingOperations);
                    if (listO1.isEmpty()) {
                        return;
                    }
                    this.pendingOperations.clear();
                    this.runningOperations.addAll(listO1);
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    mo23121d(listO1, this.operationDirectionIsPop);
                    boolean zM23136w = m23136w(listO1);
                    boolean zM23137x = m23137x(listO1);
                    if (!zM23137x || zM23136w) {
                        z10 = false;
                    }
                    this.runningNonSeekableTransition = z10;
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zM23136w + " \ntransition = " + zM23137x);
                    }
                    if (!zM23137x) {
                        m23117B(listO1);
                        m23122e(listO1);
                    } else if (zM23136w) {
                        m23117B(listO1);
                        int size = listO1.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            m23120c(listO1.get(i10));
                        }
                    }
                    this.operationDirectionIsPop = false;
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final d m23130o(ComponentCallbacksC4919q fragment) {
        Object next;
        Iterator<T> it = this.pendingOperations.iterator();
        while (it.hasNext()) {
            next = it.next();
            d dVar = (d) next;
            if (Intrinsics.m30301c(dVar.getFragment(), fragment) && !dVar.getIsCanceled()) {
                return (d) next;
            }
        }
        next = null;
        return (d) next;
    }

    /* JADX INFO: renamed from: p */
    public final d m23131p(ComponentCallbacksC4919q fragment) {
        Object next;
        Iterator<T> it = this.runningOperations.iterator();
        while (it.hasNext()) {
            next = it.next();
            d dVar = (d) next;
            if (Intrinsics.m30301c(dVar.getFragment(), fragment) && !dVar.getIsCanceled()) {
                return (d) next;
            }
        }
        next = null;
        return (d) next;
    }

    /* JADX INFO: renamed from: q */
    public final void m23132q() {
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.container.isAttachedToWindow();
        synchronized (this.pendingOperations) {
            try {
                m23118C();
                m23117B(this.pendingOperations);
                List<d> listO0 = CollectionsKt.m30016O0(this.runningOperations);
                Iterator it = listO0.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).m23166r(false);
                }
                for (d dVar : listO0) {
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? BuildConfig.FLAVOR : "Container " + this.container + " is not attached to window. ") + "Cancelling running operation " + dVar);
                    }
                    dVar.m23153c(this.container);
                }
                List<d> listO1 = CollectionsKt.m30016O0(this.pendingOperations);
                Iterator it2 = listO1.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).m23166r(false);
                }
                for (d dVar2 : listO1) {
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? BuildConfig.FLAVOR : "Container " + this.container + " is not attached to window. ") + "Cancelling pending operation " + dVar2);
                    }
                    dVar2.m23153c(this.container);
                }
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m23133r() {
        if (this.isContainerPostponed) {
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.isContainerPostponed = false;
            m23129n();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: s */
    public final d.a m23134s(@NotNull C4922r0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        ComponentCallbacksC4919q componentCallbacksC4919qM23560k = fragmentStateManager.m23560k();
        Intrinsics.checkNotNullExpressionValue(componentCallbacksC4919qM23560k, "fragmentStateManager.fragment");
        d dVarM23130o = m23130o(componentCallbacksC4919qM23560k);
        d.a lifecycleImpact = dVarM23130o != null ? dVarM23130o.getLifecycleImpact() : null;
        d dVarM23131p = m23131p(componentCallbacksC4919qM23560k);
        d.a lifecycleImpact2 = dVarM23131p != null ? dVarM23131p.getLifecycleImpact() : null;
        int i10 = lifecycleImpact == null ? -1 : e.f19711a[lifecycleImpact.ordinal()];
        return (i10 == -1 || i10 == 1) ? lifecycleImpact2 : lifecycleImpact;
    }

    @NotNull
    /* JADX INFO: renamed from: t, reason: from getter */
    public final ViewGroup getContainer() {
        return this.container;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m23136w(List<d> newPendingOperations) {
        boolean z10;
        List<d> list = newPendingOperations;
        Iterator<T> it = list.iterator();
        loop0: while (true) {
            z10 = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                d dVar = (d) it.next();
                if (!dVar.m23155f().isEmpty()) {
                    List<b> listM23155f = dVar.m23155f();
                    if (!(listM23155f instanceof Collection) || !listM23155f.isEmpty()) {
                        Iterator<T> it2 = listM23155f.iterator();
                        do {
                            if (!it2.hasNext()) {
                                break;
                            }
                        } while (((b) it2.next()).getIsSeekingSupported());
                    } else {
                        break;
                    }
                }
                z10 = false;
            }
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                C7229u.m30254z(arrayList, ((d) it3.next()).m23155f());
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m23137x(List<d> newPendingOperations) {
        Iterator<T> it = newPendingOperations.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            if (!((d) it.next()).getFragment().f19944n) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m23138y() {
        return !this.pendingOperations.isEmpty();
    }

    /* JADX INFO: renamed from: z */
    public final void m23139z() {
        d dVarPrevious;
        synchronized (this.pendingOperations) {
            try {
                m23118C();
                List<d> list = this.pendingOperations;
                ListIterator<d> listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        dVarPrevious = null;
                        break;
                    }
                    dVarPrevious = listIterator.previous();
                    d dVar = dVarPrevious;
                    d.b.Companion companion = d.b.INSTANCE;
                    View view = dVar.getFragment().f19911K;
                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                    d.b bVarM23171a = companion.m23171a(view);
                    d.b finalState = dVar.getFinalState();
                    d.b bVar = d.b.VISIBLE;
                    if (finalState == bVar && bVarM23171a != bVar) {
                        break;
                    }
                }
                d dVar2 = dVarPrevious;
                ComponentCallbacksC4919q fragment = dVar2 != null ? dVar2.getFragment() : null;
                this.isContainerPostponed = fragment != null ? fragment.m23531u0() : false;
                Unit unit = Unit.f28062a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
