package p121f4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.C0400o0;
import androidx.core.view.C0410t0;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0363b0;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p089e.BackEventCompat;
import p235k2.AbstractC6966u;
import p467u2.C11582e;
import p519w1.C12396a;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f4.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\b%&'\f()*+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ9\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010#\u001a\u00020\u000b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0 2\u0006\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$¨\u0006,"}, m29992d2 = {"Lf4/f;", "Lf4/c1;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", BuildConfig.FLAVOR, "Lf4/c1$d;", "operations", BuildConfig.FLAVOR, "isPop", BuildConfig.FLAVOR, "d", "(Ljava/util/List;Z)V", "K", "(Ljava/util/List;)V", "Lf4/f$b;", "animationInfos", "F", "Lf4/f$h;", "transitionInfos", "firstOut", "lastIn", "H", "(Ljava/util/List;ZLf4/c1$d;Lf4/c1$d;)V", "Lw1/a;", BuildConfig.FLAVOR, "Landroid/view/View;", BuildConfig.FLAVOR, "names", "J", "(Lw1/a;Ljava/util/Collection;)V", BuildConfig.FLAVOR, "namedViews", "view", "I", "(Ljava/util/Map;Landroid/view/View;)V", "a", "b", "c", "e", "f", "g", "h", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C4897f extends AbstractC4890c1 {

    /* JADX INFO: renamed from: f4.f$a */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lf4/f$a;", "Lf4/c1$b;", "Lf4/f$b;", "animationInfo", "<init>", "(Lf4/f$b;)V", "Landroid/view/ViewGroup;", "container", BuildConfig.FLAVOR, "d", "(Landroid/view/ViewGroup;)V", "c", "Lf4/f$b;", "h", "()Lf4/f$b;", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class a extends AbstractC4890c1.b {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final b animationInfo;

        /* JADX INFO: renamed from: f4.f$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m29992d2 = {"f4/f$a$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", BuildConfig.FLAVOR, "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
        public static final class AnimationAnimationListenerC14079a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC4890c1.d f19722a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ViewGroup f19723b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ View f19724c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a f19725d;

            public AnimationAnimationListenerC14079a(AbstractC4890c1.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f19722a = dVar;
                this.f19723b = viewGroup;
                this.f19724c = view;
                this.f19725d = aVar;
            }

            /* JADX INFO: renamed from: b */
            public static final void m23199b(ViewGroup container, View view, a this$0) {
                Intrinsics.checkNotNullParameter(container, "$container");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                container.endViewTransition(view);
                this$0.getAnimationInfo().getOperation().m23154e(this$0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final ViewGroup viewGroup = this.f19723b;
                final View view = this.f19724c;
                final a aVar = this.f19725d;
                viewGroup.post(new Runnable() { // from class: f4.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4897f.a.AnimationAnimationListenerC14079a.m23199b(viewGroup, view, aVar);
                    }
                });
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f19722a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f19722a + " has reached onAnimationStart.");
                }
            }
        }

        public a(@NotNull b animationInfo) {
            Intrinsics.checkNotNullParameter(animationInfo, "animationInfo");
            this.animationInfo = animationInfo;
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: c */
        public void mo23144c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AbstractC4890c1.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().f19911K;
            view.clearAnimation();
            container.endViewTransition(view);
            this.animationInfo.getOperation().m23154e(this);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
            }
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: d */
        public void mo23145d(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.animationInfo.m23206b()) {
                this.animationInfo.getOperation().m23154e(this);
                return;
            }
            Context context = container.getContext();
            AbstractC4890c1.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().f19911K;
            b bVar = this.animationInfo;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C4931w.a aVarM23200c = bVar.m23200c(context);
            if (aVarM23200c == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarM23200c.f20079a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (operation.getFinalState() != AbstractC4890c1.d.b.REMOVED) {
                view.startAnimation(animation);
                this.animationInfo.getOperation().m23154e(this);
                return;
            }
            container.startViewTransition(view);
            C4931w.b bVar2 = new C4931w.b(animation, container, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC14079a(operation, container, view, this));
            view.startAnimation(bVar2);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has started.");
            }
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final b getAnimationInfo() {
            return this.animationInfo;
        }
    }

    /* JADX INFO: renamed from: f4.f$b */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lf4/f$b;", "Lf4/f$f;", "Lf4/c1$d;", "operation", BuildConfig.FLAVOR, "isPop", "<init>", "(Lf4/c1$d;Z)V", "Landroid/content/Context;", "context", "Lf4/w$a;", "c", "(Landroid/content/Context;)Lf4/w$a;", "b", "Z", "isAnimLoaded", "d", "Lf4/w$a;", "animation", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class b extends f {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean isPop;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean isAnimLoaded;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public C4931w.a animation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull AbstractC4890c1.d operation, boolean z10) {
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.isPop = z10;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final C4931w.a m23200c(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            C4931w.a aVarM23651b = C4931w.m23651b(context, getOperation().getFragment(), getOperation().getFinalState() == AbstractC4890c1.d.b.VISIBLE, this.isPop);
            this.animation = aVarM23651b;
            this.isAnimLoaded = true;
            return aVarM23651b;
        }
    }

    /* JADX INFO: renamed from: f4.f$c */
    @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m29992d2 = {"Lf4/f$c;", "Lf4/c1$b;", "Lf4/f$b;", "animatorInfo", "<init>", "(Lf4/f$b;)V", "Landroid/view/ViewGroup;", "container", BuildConfig.FLAVOR, "f", "(Landroid/view/ViewGroup;)V", "Le/b;", "backEvent", "e", "(Le/b;Landroid/view/ViewGroup;)V", "d", "c", "Lf4/f$b;", "h", "()Lf4/f$b;", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "getAnimator", "()Landroid/animation/AnimatorSet;", "setAnimator", "(Landroid/animation/AnimatorSet;)V", "animator", BuildConfig.FLAVOR, "b", "()Z", "isSeekingSupported", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class c extends AbstractC4890c1.b {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final b animatorInfo;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        public AnimatorSet animator;

        /* JADX INFO: renamed from: f4.f$c$a */
        @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"f4/f$c$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "anim", BuildConfig.FLAVOR, "onAnimationEnd", "(Landroid/animation/Animator;)V", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ViewGroup f19731a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f19732b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ boolean f19733c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AbstractC4890c1.d f19734d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ c f19735e;

            public a(ViewGroup viewGroup, View view, boolean z10, AbstractC4890c1.d dVar, c cVar) {
                this.f19731a = viewGroup;
                this.f19732b = view;
                this.f19733c = z10;
                this.f19734d = dVar;
                this.f19735e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator anim) {
                Intrinsics.checkNotNullParameter(anim, "anim");
                this.f19731a.endViewTransition(this.f19732b);
                if (this.f19733c || this.f19734d.getFinalState() == AbstractC4890c1.d.b.GONE) {
                    AbstractC4890c1.d.b finalState = this.f19734d.getFinalState();
                    View viewToAnimate = this.f19732b;
                    Intrinsics.checkNotNullExpressionValue(viewToAnimate, "viewToAnimate");
                    finalState.m23170b(viewToAnimate, this.f19731a);
                }
                this.f19735e.getAnimatorInfo().getOperation().m23154e(this.f19735e);
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Animator from operation " + this.f19734d + " has ended.");
                }
            }
        }

        public c(@NotNull b animatorInfo) {
            Intrinsics.checkNotNullParameter(animatorInfo, "animatorInfo");
            this.animatorInfo = animatorInfo;
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: b */
        public boolean getIsSeekingSupported() {
            return true;
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: c */
        public void mo23144c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().m23154e(this);
                return;
            }
            AbstractC4890c1.d operation = this.animatorInfo.getOperation();
            if (operation.getIsSeeking()) {
                e.f19737a.m23203a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (AbstractC4908k0.m23245N0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Animator from operation ");
                sb2.append(operation);
                sb2.append(" has been canceled");
                sb2.append(operation.getIsSeeking() ? " with seeking." : ".");
                sb2.append(' ');
                Log.v("FragmentManager", sb2.toString());
            }
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: d */
        public void mo23145d(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AbstractC4890c1.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().m23154e(this);
                return;
            }
            animatorSet.start();
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
            }
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: e */
        public void mo23146e(@NotNull BackEventCompat backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            AbstractC4890c1.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().m23154e(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operation.getFragment().f19944n) {
                return;
            }
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + operation);
            }
            long jM23202a = d.f19736a.m23202a(animatorSet);
            long progress = (long) (backEvent.getProgress() * jM23202a);
            if (progress == 0) {
                progress = 1;
            }
            if (progress == jM23202a) {
                progress = jM23202a - 1;
            }
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + progress + " for Animator " + animatorSet + " on operation " + operation);
            }
            e.f19737a.m23204b(animatorSet, progress);
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: f */
        public void mo23147f(@NotNull ViewGroup container) {
            c cVar;
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.animatorInfo.m23206b()) {
                return;
            }
            Context context = container.getContext();
            b bVar = this.animatorInfo;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C4931w.a aVarM23200c = bVar.m23200c(context);
            this.animator = aVarM23200c != null ? aVarM23200c.f20080b : null;
            AbstractC4890c1.d operation = this.animatorInfo.getOperation();
            ComponentCallbacksC4919q fragment = operation.getFragment();
            boolean z10 = operation.getFinalState() == AbstractC4890c1.d.b.GONE;
            View view = fragment.f19911K;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.animator;
            if (animatorSet != null) {
                cVar = this;
                animatorSet.addListener(new a(container, view, z10, operation, cVar));
            } else {
                cVar = this;
            }
            AnimatorSet animatorSet2 = cVar.animator;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final b getAnimatorInfo() {
            return this.animatorInfo;
        }
    }

    /* JADX INFO: renamed from: f4.f$d */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lf4/f$d;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", BuildConfig.FLAVOR, "a", "(Landroid/animation/AnimatorSet;)J", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final d f19736a = new d();

        /* JADX INFO: renamed from: a */
        public final long m23202a(@NotNull AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: renamed from: f4.f$e */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lf4/f$e;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", BuildConfig.FLAVOR, "a", "(Landroid/animation/AnimatorSet;)V", BuildConfig.FLAVOR, "time", "b", "(Landroid/animation/AnimatorSet;J)V", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class e {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final e f19737a = new e();

        /* JADX INFO: renamed from: a */
        public final void m23203a(@NotNull AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        /* JADX INFO: renamed from: b */
        public final void m23204b(@NotNull AnimatorSet animatorSet, long time) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(time);
        }
    }

    /* JADX INFO: renamed from: f4.f$f */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lf4/f$f;", BuildConfig.FLAVOR, "Lf4/c1$d;", "operation", "<init>", "(Lf4/c1$d;)V", "a", "Lf4/c1$d;", "()Lf4/c1$d;", BuildConfig.FLAVOR, "b", "()Z", "isVisibilityUnchanged", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AbstractC4890c1.d operation;

        public f(@NotNull AbstractC4890c1.d operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.operation = operation;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final AbstractC4890c1.d getOperation() {
            return this.operation;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m23206b() {
            View view = this.operation.getFragment().f19911K;
            AbstractC4890c1.d.b bVarM23171a = view != null ? AbstractC4890c1.d.b.INSTANCE.m23171a(view) : null;
            AbstractC4890c1.d.b finalState = this.operation.getFinalState();
            if (bVarM23171a == finalState) {
                return true;
            }
            AbstractC4890c1.d.b bVar = AbstractC4890c1.d.b.VISIBLE;
            return (bVarM23171a == bVar || finalState == bVar) ? false : true;
        }
    }

    /* JADX INFO: renamed from: f4.f$g */
    @Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001Bß\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010\u001f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0004\u0012\u00020\n0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020#2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020#2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u0010,J\u0017\u00102\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u00106\u001a\u0004\b9\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010ER#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010ER'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010C\u001a\u0004\bO\u0010ER#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b)\u0010I\u001a\u0004\bP\u0010KR#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010I\u001a\u0004\bQ\u0010KR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b\u0019\u0010TR\u001d\u0010\\\u001a\u00020U8\u0006¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bZ\u0010[\u001a\u0004\bX\u0010YR$\u0010a\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010?\u001a\u0004\b^\u0010A\"\u0004\b_\u0010`R\"\u0010e\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010S\u001a\u0004\bb\u0010T\"\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010TR\u0011\u0010i\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bh\u0010T¨\u0006j"}, m29992d2 = {"Lf4/f$g;", "Lf4/c1$b;", BuildConfig.FLAVOR, "Lf4/f$h;", "transitionInfos", "Lf4/c1$d;", "firstOut", "lastIn", "Lf4/w0;", "transitionImpl", BuildConfig.FLAVOR, "sharedElementTransition", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "sharedElementFirstOutViews", "sharedElementLastInViews", "Lw1/a;", BuildConfig.FLAVOR, "sharedElementNameMapping", "enteringNames", "exitingNames", "firstOutViews", "lastInViews", BuildConfig.FLAVOR, "isPop", "<init>", "(Ljava/util/List;Lf4/c1$d;Lf4/c1$d;Lf4/w0;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Lw1/a;Ljava/util/ArrayList;Ljava/util/ArrayList;Lw1/a;Lw1/a;Z)V", "Landroid/view/ViewGroup;", "container", "Lkotlin/Pair;", "o", "(Landroid/view/ViewGroup;Lf4/c1$d;Lf4/c1$d;)Lkotlin/Pair;", "enteringViews", "Lkotlin/Function0;", BuildConfig.FLAVOR, "executeTransition", "B", "(Ljava/util/ArrayList;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;)V", "transitioningViews", "view", "n", "(Ljava/util/ArrayList;Landroid/view/View;)V", "f", "(Landroid/view/ViewGroup;)V", "Le/b;", "backEvent", "e", "(Le/b;Landroid/view/ViewGroup;)V", "d", "c", "Ljava/util/List;", "w", "()Ljava/util/List;", "Lf4/c1$d;", "t", "()Lf4/c1$d;", "u", "g", "Lf4/w0;", "v", "()Lf4/w0;", "h", "Ljava/lang/Object;", "getSharedElementTransition", "()Ljava/lang/Object;", "i", "Ljava/util/ArrayList;", "getSharedElementFirstOutViews", "()Ljava/util/ArrayList;", "j", "getSharedElementLastInViews", "k", "Lw1/a;", "getSharedElementNameMapping", "()Lw1/a;", "l", "getEnteringNames", "m", "getExitingNames", "getFirstOutViews", "getLastInViews", "p", "Z", "()Z", "Lu2/e;", "q", "Lu2/e;", "getTransitionSignal", "()Lu2/e;", "getTransitionSignal$annotations", "()V", "transitionSignal", "r", "s", "C", "(Ljava/lang/Object;)V", "controller", "getNoControllerReturned", "D", "(Z)V", "noControllerReturned", "b", "isSeekingSupported", "x", "transitioning", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class g extends AbstractC4890c1.b {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<h> transitionInfos;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        public final AbstractC4890c1.d firstOut;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        public final AbstractC4890c1.d lastIn;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final AbstractC4932w0 transitionImpl;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        public final Object sharedElementTransition;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<View> sharedElementFirstOutViews;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<View> sharedElementLastInViews;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final C12396a<String, String> sharedElementNameMapping;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<String> enteringNames;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final ArrayList<String> exitingNames;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final C12396a<String, View> firstOutViews;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @NotNull
        public final C12396a<String, View> lastInViews;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final boolean isPop;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @NotNull
        public final C11582e transitionSignal;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @Nullable
        public Object controller;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public boolean noControllerReturned;

        /* JADX INFO: renamed from: f4.f$g$a */
        @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {BuildConfig.FLAVOR, "b", "()V"}, m29993k = 3, m29994mv = {1, 8, 0})
        public static final class a extends AbstractC7267m implements Function0<Unit> {

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ViewGroup f19756j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f19757k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f19756j = viewGroup;
                this.f19757k = obj;
            }

            /* JADX INFO: renamed from: b */
            public final void m23230b() {
                g.this.getTransitionImpl().mo23637e(this.f19756j, this.f19757k);
            }

            @Override // p638kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m23230b();
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: f4.f$g$b */
        @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {BuildConfig.FLAVOR, "b", "()V"}, m29993k = 3, m29994mv = {1, 8, 0})
        public static final class b extends AbstractC7267m implements Function0<Unit> {

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ViewGroup f19759j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f19760k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C7250c0<Function0<Unit>> f19761l;

            /* JADX INFO: renamed from: f4.f$g$b$a */
            @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {BuildConfig.FLAVOR, "d", "()V"}, m29993k = 3, m29994mv = {1, 8, 0})
            public static final class a extends AbstractC7267m implements Function0<Unit> {

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ g f19762i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Object f19763j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ViewGroup f19764k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(g gVar, Object obj, ViewGroup viewGroup) {
                    super(0);
                    this.f19762i = gVar;
                    this.f19763j = obj;
                    this.f19764k = viewGroup;
                }

                /* JADX INFO: renamed from: f */
                public static final void m23234f(g this$0, ViewGroup container) {
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(container, "$container");
                    Iterator<T> it = this$0.m23228w().iterator();
                    while (it.hasNext()) {
                        AbstractC4890c1.d operation = ((h) it.next()).getOperation();
                        View viewM23502j0 = operation.getFragment().m23502j0();
                        if (viewM23502j0 != null) {
                            operation.getFinalState().m23170b(viewM23502j0, container);
                        }
                    }
                }

                /* JADX INFO: renamed from: h */
                public static final void m23235h(g this$0) {
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "Transition for all operations has completed");
                    }
                    Iterator<T> it = this$0.m23228w().iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).getOperation().m23154e(this$0);
                    }
                }

                /* JADX INFO: renamed from: d */
                public final void m23236d() {
                    List<h> listM23228w = this.f19762i.m23228w();
                    if (!(listM23228w instanceof Collection) || !listM23228w.isEmpty()) {
                        Iterator<T> it = listM23228w.iterator();
                        while (it.hasNext()) {
                            if (!((h) it.next()).getOperation().getIsSeeking()) {
                                if (AbstractC4908k0.m23245N0(2)) {
                                    Log.v("FragmentManager", "Completing animating immediately");
                                }
                                C11582e c11582e = new C11582e();
                                AbstractC4932w0 transitionImpl = this.f19762i.getTransitionImpl();
                                ComponentCallbacksC4919q fragment = this.f19762i.m23228w().get(0).getOperation().getFragment();
                                Object obj = this.f19763j;
                                final g gVar = this.f19762i;
                                transitionImpl.mo23648w(fragment, obj, c11582e, new Runnable() { // from class: f4.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C4897f.g.b.a.m23235h(gVar);
                                    }
                                });
                                c11582e.m44979a();
                                return;
                            }
                        }
                    }
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    AbstractC4932w0 transitionImpl2 = this.f19762i.getTransitionImpl();
                    Object controller = this.f19762i.getController();
                    Intrinsics.checkNotNull(controller);
                    final g gVar2 = this.f19762i;
                    final ViewGroup viewGroup = this.f19764k;
                    transitionImpl2.mo23658d(controller, new Runnable() { // from class: f4.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4897f.g.b.a.m23234f(gVar2, viewGroup);
                        }
                    });
                }

                @Override // p638kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    m23236d();
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ViewGroup viewGroup, Object obj, C7250c0<Function0<Unit>> c7250c0) {
                super(0);
                this.f19759j = viewGroup;
                this.f19760k = obj;
                this.f19761l = c7250c0;
            }

            /* JADX WARN: Type inference failed for: r3v2, types: [T, f4.f$g$b$a] */
            /* JADX INFO: renamed from: b */
            public final void m23231b() {
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Attempting to create TransitionSeekController");
                }
                g gVar = g.this;
                gVar.m23220C(gVar.getTransitionImpl().mo23659j(this.f19759j, this.f19760k));
                if (g.this.getController() == null) {
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "TransitionSeekController was not created.");
                    }
                    g.this.m23221D(true);
                    return;
                }
                this.f19761l.f28156a = new a(g.this, this.f19760k, this.f19759j);
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Started executing operations from " + g.this.getFirstOut() + " to " + g.this.getLastIn());
                }
            }

            @Override // p638kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m23231b();
                return Unit.f28062a;
            }
        }

        public g(@NotNull List<h> transitionInfos, @Nullable AbstractC4890c1.d dVar, @Nullable AbstractC4890c1.d dVar2, @NotNull AbstractC4932w0 transitionImpl, @Nullable Object obj, @NotNull ArrayList<View> sharedElementFirstOutViews, @NotNull ArrayList<View> sharedElementLastInViews, @NotNull C12396a<String, String> sharedElementNameMapping, @NotNull ArrayList<String> enteringNames, @NotNull ArrayList<String> exitingNames, @NotNull C12396a<String, View> firstOutViews, @NotNull C12396a<String, View> lastInViews, boolean z10) {
            Intrinsics.checkNotNullParameter(transitionInfos, "transitionInfos");
            Intrinsics.checkNotNullParameter(transitionImpl, "transitionImpl");
            Intrinsics.checkNotNullParameter(sharedElementFirstOutViews, "sharedElementFirstOutViews");
            Intrinsics.checkNotNullParameter(sharedElementLastInViews, "sharedElementLastInViews");
            Intrinsics.checkNotNullParameter(sharedElementNameMapping, "sharedElementNameMapping");
            Intrinsics.checkNotNullParameter(enteringNames, "enteringNames");
            Intrinsics.checkNotNullParameter(exitingNames, "exitingNames");
            Intrinsics.checkNotNullParameter(firstOutViews, "firstOutViews");
            Intrinsics.checkNotNullParameter(lastInViews, "lastInViews");
            this.transitionInfos = transitionInfos;
            this.firstOut = dVar;
            this.lastIn = dVar2;
            this.transitionImpl = transitionImpl;
            this.sharedElementTransition = obj;
            this.sharedElementFirstOutViews = sharedElementFirstOutViews;
            this.sharedElementLastInViews = sharedElementLastInViews;
            this.sharedElementNameMapping = sharedElementNameMapping;
            this.enteringNames = enteringNames;
            this.exitingNames = exitingNames;
            this.firstOutViews = firstOutViews;
            this.lastInViews = lastInViews;
            this.isPop = z10;
            this.transitionSignal = new C11582e();
        }

        /* JADX INFO: renamed from: A */
        public static final void m23207A(AbstractC4890c1.d operation, g this$0) {
            Intrinsics.checkNotNullParameter(operation, "$operation");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.m23154e(this$0);
        }

        /* JADX INFO: renamed from: p */
        public static final void m23214p(AbstractC4890c1.d dVar, AbstractC4890c1.d dVar2, g this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            C4928u0.m23611a(dVar.getFragment(), dVar2.getFragment(), this$0.isPop, this$0.lastInViews, false);
        }

        /* JADX INFO: renamed from: q */
        public static final void m23215q(AbstractC4932w0 impl, View view, Rect lastInEpicenterRect) {
            Intrinsics.checkNotNullParameter(impl, "$impl");
            Intrinsics.checkNotNullParameter(lastInEpicenterRect, "$lastInEpicenterRect");
            impl.m23660k(view, lastInEpicenterRect);
        }

        /* JADX INFO: renamed from: r */
        public static final void m23216r(ArrayList transitioningViews) {
            Intrinsics.checkNotNullParameter(transitioningViews, "$transitioningViews");
            C4928u0.m23614e(transitioningViews, 4);
        }

        /* JADX INFO: renamed from: y */
        public static final void m23217y(AbstractC4890c1.d operation, g this$0) {
            Intrinsics.checkNotNullParameter(operation, "$operation");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.m23154e(this$0);
        }

        /* JADX INFO: renamed from: z */
        public static final void m23218z(C7250c0 seekCancelLambda) {
            Intrinsics.checkNotNullParameter(seekCancelLambda, "$seekCancelLambda");
            Function0 function0 = (Function0) seekCancelLambda.f28156a;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* JADX INFO: renamed from: B */
        public final void m23219B(ArrayList<View> enteringViews, ViewGroup container, Function0<Unit> executeTransition) {
            C4928u0.m23614e(enteringViews, 4);
            ArrayList<String> arrayListM23661q = this.transitionImpl.m23661q(this.sharedElementLastInViews);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                ArrayList<View> arrayList = this.sharedElementFirstOutViews;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    View sharedElementFirstOutViews = arrayList.get(i10);
                    i10++;
                    Intrinsics.checkNotNullExpressionValue(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    View view = sharedElementFirstOutViews;
                    Log.v("FragmentManager", "View: " + view + " Name: " + C0400o0.m2235H(view));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                ArrayList<View> arrayList2 = this.sharedElementLastInViews;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    View sharedElementLastInViews = arrayList2.get(i11);
                    i11++;
                    Intrinsics.checkNotNullExpressionValue(sharedElementLastInViews, "sharedElementLastInViews");
                    View view2 = sharedElementLastInViews;
                    Log.v("FragmentManager", "View: " + view2 + " Name: " + C0400o0.m2235H(view2));
                }
            }
            executeTransition.invoke();
            this.transitionImpl.m23664y(container, this.sharedElementFirstOutViews, this.sharedElementLastInViews, arrayListM23661q, this.sharedElementNameMapping);
            C4928u0.m23614e(enteringViews, 0);
            this.transitionImpl.mo23632A(this.sharedElementTransition, this.sharedElementFirstOutViews, this.sharedElementLastInViews);
        }

        /* JADX INFO: renamed from: C */
        public final void m23220C(@Nullable Object obj) {
            this.controller = obj;
        }

        /* JADX INFO: renamed from: D */
        public final void m23221D(boolean z10) {
            this.noControllerReturned = z10;
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: b */
        public boolean getIsSeekingSupported() {
            if (!this.transitionImpl.mo23640m()) {
                return false;
            }
            List<h> list = this.transitionInfos;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.getTransition() == null || !this.transitionImpl.mo23641n(hVar.getTransition())) {
                        return false;
                    }
                }
            }
            Object obj = this.sharedElementTransition;
            return obj == null || this.transitionImpl.mo23641n(obj);
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: c */
        public void mo23144c(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.transitionSignal.m44979a();
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: d */
        public void mo23145d(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            int i10 = 0;
            if (!container.isLaidOut() || this.noControllerReturned) {
                for (h hVar : this.transitionInfos) {
                    AbstractC4890c1.d operation = hVar.getOperation();
                    if (AbstractC4908k0.m23245N0(2)) {
                        if (this.noControllerReturned) {
                            Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + operation);
                        } else {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + operation);
                        }
                    }
                    hVar.getOperation().m23154e(this);
                }
                this.noControllerReturned = false;
                return;
            }
            Object obj = this.controller;
            if (obj != null) {
                AbstractC4932w0 abstractC4932w0 = this.transitionImpl;
                Intrinsics.checkNotNull(obj);
                abstractC4932w0.mo23657c(obj);
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Ending execution of operations from " + this.firstOut + " to " + this.lastIn);
                    return;
                }
                return;
            }
            Pair<ArrayList<View>, Object> pairM23223o = m23223o(container, this.lastIn, this.firstOut);
            ArrayList<View> arrayListM29998a = pairM23223o.m29998a();
            Object objM29999b = pairM23223o.m29999b();
            List<h> list = this.transitionInfos;
            ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h) it.next()).getOperation());
            }
            int size = arrayList.size();
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                final AbstractC4890c1.d dVar = (AbstractC4890c1.d) obj2;
                this.transitionImpl.mo23648w(dVar.getFragment(), objM29999b, this.transitionSignal, new Runnable() { // from class: f4.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4897f.g.m23217y(dVar, this);
                    }
                });
            }
            m23219B(arrayListM29998a, container, new a(container, objM29999b));
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + this.firstOut + " to " + this.lastIn);
            }
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: e */
        public void mo23146e(@NotNull BackEventCompat backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            Object obj = this.controller;
            if (obj != null) {
                this.transitionImpl.mo23662t(obj, backEvent.getProgress());
            }
        }

        @Override // p121f4.AbstractC4890c1.b
        /* JADX INFO: renamed from: f */
        public void mo23147f(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                Iterator<T> it = this.transitionInfos.iterator();
                while (it.hasNext()) {
                    AbstractC4890c1.d operation = ((h) it.next()).getOperation();
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + operation);
                    }
                }
                return;
            }
            if (m23229x() && this.sharedElementTransition != null && !getIsSeekingSupported()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.sharedElementTransition + " between " + this.firstOut + " and " + this.lastIn + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (getIsSeekingSupported() && m23229x()) {
                final C7250c0 c7250c0 = new C7250c0();
                Pair<ArrayList<View>, Object> pairM23223o = m23223o(container, this.lastIn, this.firstOut);
                ArrayList<View> arrayListM29998a = pairM23223o.m29998a();
                Object objM29999b = pairM23223o.m29999b();
                List<h> list = this.transitionInfos;
                ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((h) it2.next()).getOperation());
                }
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    final AbstractC4890c1.d dVar = (AbstractC4890c1.d) arrayList.get(i10);
                    this.transitionImpl.mo23663x(dVar.getFragment(), objM29999b, this.transitionSignal, new Runnable() { // from class: f4.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4897f.g.m23218z(c7250c0);
                        }
                    }, new Runnable() { // from class: f4.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4897f.g.m23207A(dVar, this);
                        }
                    });
                }
                m23219B(arrayListM29998a, container, new b(container, objM29999b, c7250c0));
            }
        }

        /* JADX INFO: renamed from: n */
        public final void m23222n(ArrayList<View> transitioningViews, View view) {
            if (!(view instanceof ViewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (C0410t0.m2421c(viewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    m23222n(transitioningViews, child);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        public final Pair<ArrayList<View>, Object> m23223o(ViewGroup container, final AbstractC4890c1.d lastIn, final AbstractC4890c1.d firstOut) {
            lastIn = lastIn;
            firstOut = firstOut;
            View view = new View(container.getContext());
            final Rect rect = new Rect();
            Iterator<h> it = this.transitionInfos.iterator();
            boolean z10 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (it.next().m23241g() && firstOut != null && lastIn != null && !this.sharedElementNameMapping.isEmpty() && this.sharedElementTransition != null) {
                    C4928u0.m23611a(lastIn.getFragment(), firstOut.getFragment(), this.isPop, this.firstOutViews, true);
                    ViewTreeObserverOnPreDrawListenerC0363b0.m2057a(container, new Runnable() { // from class: f4.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4897f.g.m23214p(lastIn, firstOut, this);
                        }
                    });
                    this.sharedElementFirstOutViews.addAll(this.firstOutViews.values());
                    if (!this.exitingNames.isEmpty()) {
                        String str = this.exitingNames.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "exitingNames[0]");
                        view2 = this.firstOutViews.get(str);
                        this.transitionImpl.mo23647v(this.sharedElementTransition, view2);
                    }
                    this.sharedElementLastInViews.addAll(this.lastInViews.values());
                    if (!this.enteringNames.isEmpty()) {
                        String str2 = this.enteringNames.get(0);
                        Intrinsics.checkNotNullExpressionValue(str2, "enteringNames[0]");
                        final View view3 = this.lastInViews.get(str2);
                        if (view3 != null) {
                            final AbstractC4932w0 abstractC4932w0 = this.transitionImpl;
                            ViewTreeObserverOnPreDrawListenerC0363b0.m2057a(container, new Runnable() { // from class: f4.k
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C4897f.g.m23215q(abstractC4932w0, view3, rect);
                                }
                            });
                            z10 = true;
                        }
                    }
                    this.transitionImpl.mo23649z(this.sharedElementTransition, view, this.sharedElementFirstOutViews);
                    AbstractC4932w0 abstractC4932w1 = this.transitionImpl;
                    Object obj = this.sharedElementTransition;
                    abstractC4932w1.mo23645s(obj, null, null, null, null, obj, this.sharedElementLastInViews);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<h> it2 = this.transitionInfos.iterator();
            Object objMo23643p = null;
            Object objMo23643p2 = null;
            while (it2.hasNext()) {
                h next = it2.next();
                AbstractC4890c1.d operation = next.getOperation();
                z10 = z10;
                Object objMo23639h = this.transitionImpl.mo23639h(next.getTransition());
                if (objMo23639h != null) {
                    final ArrayList<View> arrayList2 = new ArrayList<>();
                    Iterator<h> it3 = it2;
                    View view4 = operation.getFragment().f19911K;
                    Intrinsics.checkNotNullExpressionValue(view4, "operation.fragment.mView");
                    m23222n(arrayList2, view4);
                    if (this.sharedElementTransition != null && (operation == firstOut || operation == lastIn)) {
                        if (operation == firstOut) {
                            arrayList2.removeAll(CollectionsKt.m30018Q0(this.sharedElementFirstOutViews));
                        } else {
                            arrayList2.removeAll(CollectionsKt.m30018Q0(this.sharedElementLastInViews));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.transitionImpl.mo23635a(objMo23639h, view);
                    } else {
                        this.transitionImpl.mo23636b(objMo23639h, arrayList2);
                        this.transitionImpl.mo23645s(objMo23639h, objMo23639h, arrayList2, null, null, null, null);
                        if (operation.getFinalState() == AbstractC4890c1.d.b.GONE) {
                            operation.m23165q(false);
                            ArrayList<View> arrayList3 = new ArrayList<>(arrayList2);
                            arrayList3.remove(operation.getFragment().f19911K);
                            this.transitionImpl.mo23644r(objMo23639h, operation.getFragment().f19911K, arrayList3);
                            ViewTreeObserverOnPreDrawListenerC0363b0.m2057a(container, new Runnable() { // from class: f4.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C4897f.g.m23216r(arrayList2);
                                }
                            });
                        }
                    }
                    if (operation.getFinalState() == AbstractC4890c1.d.b.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z10) {
                            this.transitionImpl.mo23646u(objMo23639h, rect);
                        }
                        if (AbstractC4908k0.m23245N0(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + objMo23639h);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            int size = arrayList2.size();
                            int i10 = 0;
                            while (i10 < size) {
                                int i11 = size;
                                View transitioningViews = arrayList2.get(i10);
                                i10++;
                                Intrinsics.checkNotNullExpressionValue(transitioningViews, "transitioningViews");
                                Log.v("FragmentManager", "View: " + transitioningViews);
                                size = i11;
                            }
                        }
                    } else {
                        this.transitionImpl.mo23647v(objMo23639h, view2);
                        if (AbstractC4908k0.m23245N0(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + objMo23639h);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            int i12 = 0;
                            for (int size2 = arrayList2.size(); i12 < size2; size2 = size2) {
                                View transitioningViews2 = arrayList2.get(i12);
                                i12++;
                                Intrinsics.checkNotNullExpressionValue(transitioningViews2, "transitioningViews");
                                Log.v("FragmentManager", "View: " + transitioningViews2);
                            }
                        }
                    }
                    if (next.getIsOverlapAllowed()) {
                        objMo23643p = this.transitionImpl.mo23643p(objMo23643p, objMo23639h, null);
                    } else {
                        objMo23643p2 = this.transitionImpl.mo23643p(objMo23643p2, objMo23639h, null);
                    }
                    it2 = it3;
                }
            }
            Object objMo23642o = this.transitionImpl.mo23642o(objMo23643p, objMo23643p2, this.sharedElementTransition);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Final merged transition: " + objMo23642o + " for container " + container);
            }
            return new Pair<>(arrayList, objMo23642o);
        }

        @Nullable
        /* JADX INFO: renamed from: s, reason: from getter */
        public final Object getController() {
            return this.controller;
        }

        @Nullable
        /* JADX INFO: renamed from: t, reason: from getter */
        public final AbstractC4890c1.d getFirstOut() {
            return this.firstOut;
        }

        @Nullable
        /* JADX INFO: renamed from: u, reason: from getter */
        public final AbstractC4890c1.d getLastIn() {
            return this.lastIn;
        }

        @NotNull
        /* JADX INFO: renamed from: v, reason: from getter */
        public final AbstractC4932w0 getTransitionImpl() {
            return this.transitionImpl;
        }

        @NotNull
        /* JADX INFO: renamed from: w */
        public final List<h> m23228w() {
            return this.transitionInfos;
        }

        /* JADX INFO: renamed from: x */
        public final boolean m23229x() {
            List<h> list = this.transitionInfos;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((h) it.next()).getOperation().getFragment().f19944n) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: f4.f$h */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, m29992d2 = {"Lf4/f$h;", "Lf4/f$f;", "Lf4/c1$d;", "operation", BuildConfig.FLAVOR, "isPop", "providesSharedElementTransition", "<init>", "(Lf4/c1$d;ZZ)V", "g", "()Z", BuildConfig.FLAVOR, "transition", "Lf4/w0;", "d", "(Ljava/lang/Object;)Lf4/w0;", "b", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "c", "Z", "h", "isOverlapAllowed", "e", "sharedElementTransition", "()Lf4/w0;", "handlingImpl", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class h extends f {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final Object transition;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean isOverlapAllowed;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Object sharedElementTransition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull AbstractC4890c1.d operation, boolean z10, boolean z11) {
            Object objM23482X;
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            AbstractC4890c1.d.b finalState = operation.getFinalState();
            AbstractC4890c1.d.b bVar = AbstractC4890c1.d.b.VISIBLE;
            if (finalState == bVar) {
                ComponentCallbacksC4919q fragment = operation.getFragment();
                objM23482X = z10 ? fragment.m23468R() : fragment.m23540y();
            } else {
                ComponentCallbacksC4919q fragment2 = operation.getFragment();
                objM23482X = z10 ? fragment2.m23482X() : fragment2.m23433C();
            }
            this.transition = objM23482X;
            this.isOverlapAllowed = operation.getFinalState() == bVar ? z10 ? operation.getFragment().m23521r() : operation.getFragment().m23519q() : true;
            this.sharedElementTransition = z11 ? z10 ? operation.getFragment().m23490a0() : operation.getFragment().m23487Z() : null;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final AbstractC4932w0 m23237c() {
            AbstractC4932w0 abstractC4932w0M23238d = m23238d(this.transition);
            AbstractC4932w0 abstractC4932w0M23238d2 = m23238d(this.sharedElementTransition);
            if (abstractC4932w0M23238d == null || abstractC4932w0M23238d2 == null || abstractC4932w0M23238d == abstractC4932w0M23238d2) {
                return abstractC4932w0M23238d == null ? abstractC4932w0M23238d2 : abstractC4932w0M23238d;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        /* JADX INFO: renamed from: d */
        public final AbstractC4932w0 m23238d(Object transition) {
            if (transition == null) {
                return null;
            }
            AbstractC4932w0 abstractC4932w0 = C4928u0.PLATFORM_IMPL;
            if (abstractC4932w0 != null && abstractC4932w0.mo23638g(transition)) {
                return abstractC4932w0;
            }
            AbstractC4932w0 abstractC4932w1 = C4928u0.SUPPORT_IMPL;
            if (abstractC4932w1 != null && abstractC4932w1.mo23638g(transition)) {
                return abstractC4932w1;
            }
            throw new IllegalArgumentException("Transition " + transition + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final Object getTransition() {
            return this.transition;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m23241g() {
            return this.sharedElementTransition != null;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsOverlapAllowed() {
            return this.isOverlapAllowed;
        }
    }

    /* JADX INFO: renamed from: f4.f$i */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\"\u0010\u0004\u001a\u001e\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00030\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "Landroid/view/View;", "entry", BuildConfig.FLAVOR, "b", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class i extends AbstractC7267m implements Function1<Map.Entry<String, View>, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Collection<String> f19768i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Collection<String> collection) {
            super(1);
            this.f19768i = collection;
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Map.Entry<String, View> entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return Boolean.valueOf(CollectionsKt.m30026W(this.f19768i, C0400o0.m2235H(entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4897f(@NotNull ViewGroup container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
    }

    /* JADX INFO: renamed from: G */
    public static final void m23191G(C4897f this$0, AbstractC4890c1.d operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.m23120c(operation);
    }

    @SuppressLint({"NewApi", "PrereleaseSdkCoreDependency"})
    /* JADX INFO: renamed from: F */
    public final void m23192F(List<b> animationInfos) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = animationInfos.iterator();
        while (it.hasNext()) {
            C7229u.m30254z(arrayList2, ((b) it.next()).getOperation().m23155f());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        int i10 = 0;
        boolean z10 = false;
        for (b bVar : animationInfos) {
            Context context = getContainer().getContext();
            AbstractC4890c1.d operation = bVar.getOperation();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C4931w.a aVarM23200c = bVar.m23200c(context);
            if (aVarM23200c != null) {
                if (aVarM23200c.f20080b == null) {
                    arrayList.add(bVar);
                } else {
                    ComponentCallbacksC4919q fragment = operation.getFragment();
                    if (operation.m23155f().isEmpty()) {
                        if (operation.getFinalState() == AbstractC4890c1.d.b.GONE) {
                            operation.m23165q(false);
                        }
                        operation.m23152b(new c(bVar));
                        z10 = true;
                    } else if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            b bVar2 = (b) obj;
            AbstractC4890c1.d operation2 = bVar2.getOperation();
            ComponentCallbacksC4919q fragment2 = operation2.getFragment();
            if (zIsEmpty) {
                if (!z10) {
                    operation2.m23152b(new a(bVar2));
                } else if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
            } else if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m23193H(List<h> transitionInfos, boolean isPop, AbstractC4890c1.d firstOut, AbstractC4890c1.d lastIn) {
        ArrayList arrayList;
        int i10;
        AbstractC4932w0 abstractC4932w0;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i11;
        String strM23612b;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : transitionInfos) {
            if (!((h) obj).m23206b()) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size = arrayList4.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList4.get(i12);
            i12++;
            if (((h) obj2).m23237c() != null) {
                arrayList5.add(obj2);
            }
        }
        int size2 = arrayList5.size();
        AbstractC4932w0 abstractC4932w1 = null;
        int i13 = 0;
        while (i13 < size2) {
            Object obj3 = arrayList5.get(i13);
            i13++;
            h hVar = (h) obj3;
            AbstractC4932w0 abstractC4932w0M23237c = hVar.m23237c();
            if (abstractC4932w1 != null && abstractC4932w0M23237c != abstractC4932w1) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + hVar.getOperation().getFragment() + " returned Transition " + hVar.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            abstractC4932w1 = abstractC4932w0M23237c;
        }
        if (abstractC4932w1 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        C12396a c12396a = new C12396a();
        ArrayList<String> arrayList8 = new ArrayList<>();
        ArrayList<String> arrayList9 = new ArrayList<>();
        C12396a<String, View> c12396a2 = new C12396a<>();
        C12396a<String, View> c12396a3 = new C12396a<>();
        int size3 = arrayList5.size();
        ArrayList<String> arrayListM23493c0 = arrayList8;
        ArrayList<String> arrayListM23492b0 = arrayList9;
        Object obj4 = null;
        int i14 = 0;
        while (i14 < size3) {
            Object obj5 = arrayList5.get(i14);
            int i15 = i14 + 1;
            h hVar2 = (h) obj5;
            if (!hVar2.m23241g() || firstOut == null || lastIn == null) {
                arrayList5 = arrayList5;
                i10 = i15;
                abstractC4932w0 = abstractC4932w1;
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
                i11 = size3;
                i14 = i10;
                abstractC4932w1 = abstractC4932w0;
                arrayList6 = arrayList2;
                arrayList7 = arrayList3;
                size3 = i11;
                arrayList5 = arrayList5;
            } else {
                Object objMo23633B = abstractC4932w1.mo23633B(abstractC4932w1.mo23639h(hVar2.getSharedElementTransition()));
                arrayListM23492b0 = lastIn.getFragment().m23492b0();
                Intrinsics.checkNotNullExpressionValue(arrayListM23492b0, "lastIn.fragment.sharedElementSourceNames");
                ArrayList<String> arrayListM23492b1 = firstOut.getFragment().m23492b0();
                Intrinsics.checkNotNullExpressionValue(arrayListM23492b1, "firstOut.fragment.sharedElementSourceNames");
                ArrayList<String> arrayListM23493c1 = firstOut.getFragment().m23493c0();
                i10 = i15;
                Intrinsics.checkNotNullExpressionValue(arrayListM23493c1, "firstOut.fragment.sharedElementTargetNames");
                int size4 = arrayListM23493c1.size();
                abstractC4932w0 = abstractC4932w1;
                arrayList2 = arrayList6;
                int i16 = 0;
                while (i16 < size4) {
                    int i17 = size4;
                    int iIndexOf = arrayListM23492b0.indexOf(arrayListM23493c1.get(i16));
                    if (iIndexOf != -1) {
                        arrayListM23492b0.set(iIndexOf, arrayListM23492b1.get(i16));
                    }
                    i16++;
                    size4 = i17;
                }
                arrayListM23493c0 = lastIn.getFragment().m23493c0();
                Intrinsics.checkNotNullExpressionValue(arrayListM23493c0, "lastIn.fragment.sharedElementTargetNames");
                Pair pairM52708a = !isPop ? C13951s.m52708a(firstOut.getFragment().m23435D(), lastIn.getFragment().m23543z()) : C13951s.m52708a(firstOut.getFragment().m23543z(), lastIn.getFragment().m23435D());
                AbstractC6966u abstractC6966u = (AbstractC6966u) pairM52708a.m29998a();
                AbstractC6966u abstractC6966u2 = (AbstractC6966u) pairM52708a.m29999b();
                int size5 = arrayListM23492b0.size();
                arrayList3 = arrayList7;
                int i18 = 0;
                while (true) {
                    i11 = size3;
                    if (i18 >= size5) {
                        break;
                    }
                    int i19 = size5;
                    String str = arrayListM23492b0.get(i18);
                    Intrinsics.checkNotNullExpressionValue(str, "exitingNames[i]");
                    String str2 = arrayListM23493c0.get(i18);
                    Intrinsics.checkNotNullExpressionValue(str2, "enteringNames[i]");
                    c12396a.put(str, str2);
                    i18++;
                    size3 = i11;
                    size5 = i19;
                }
                if (AbstractC4908k0.m23245N0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    int size6 = arrayListM23493c0.size();
                    int i20 = 0;
                    while (i20 < size6) {
                        String str3 = arrayListM23493c0.get(i20);
                        int i21 = i20 + 1;
                        String str4 = str3;
                        Log.v("FragmentManager", "Name: " + str4);
                        size6 = size6;
                        i20 = i21;
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    int i22 = 0;
                    for (int size7 = arrayListM23492b0.size(); i22 < size7; size7 = size7) {
                        String str5 = arrayListM23492b0.get(i22);
                        Log.v("FragmentManager", "Name: " + str5);
                        i22++;
                    }
                }
                View view = firstOut.getFragment().f19911K;
                Intrinsics.checkNotNullExpressionValue(view, "firstOut.fragment.mView");
                m23194I(c12396a2, view);
                c12396a2.m47859n(arrayListM23492b0);
                if (abstractC6966u != null) {
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + firstOut);
                    }
                    abstractC6966u.m29379a(arrayListM23492b0, c12396a2);
                    int size8 = arrayListM23492b0.size() - 1;
                    if (size8 >= 0) {
                        while (true) {
                            int i23 = size8 - 1;
                            String str6 = arrayListM23492b0.get(size8);
                            Intrinsics.checkNotNullExpressionValue(str6, "exitingNames[i]");
                            String str7 = str6;
                            View view2 = c12396a2.get(str7);
                            if (view2 == null) {
                                c12396a.remove(str7);
                            } else if (!Intrinsics.m30301c(str7, C0400o0.m2235H(view2))) {
                                c12396a.put(C0400o0.m2235H(view2), (String) c12396a.remove(str7));
                            }
                            if (i23 < 0) {
                                break;
                            } else {
                                size8 = i23;
                            }
                        }
                    }
                } else {
                    c12396a.m47859n(c12396a2.keySet());
                }
                View view3 = lastIn.getFragment().f19911K;
                Intrinsics.checkNotNullExpressionValue(view3, "lastIn.fragment.mView");
                m23194I(c12396a3, view3);
                c12396a3.m47859n(arrayListM23493c0);
                c12396a3.m47859n(c12396a.values());
                if (abstractC6966u2 != null) {
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + lastIn);
                    }
                    abstractC6966u2.m29379a(arrayListM23493c0, c12396a3);
                    int size9 = arrayListM23493c0.size() - 1;
                    if (size9 >= 0) {
                        while (true) {
                            int i24 = size9 - 1;
                            String str8 = arrayListM23493c0.get(size9);
                            Intrinsics.checkNotNullExpressionValue(str8, "enteringNames[i]");
                            String str9 = str8;
                            View view4 = c12396a3.get(str9);
                            if (view4 == null) {
                                String strM23612b2 = C4928u0.m23612b(c12396a, str9);
                                if (strM23612b2 != null) {
                                    c12396a.remove(strM23612b2);
                                }
                            } else if (!Intrinsics.m30301c(str9, C0400o0.m2235H(view4)) && (strM23612b = C4928u0.m23612b(c12396a, str9)) != null) {
                                c12396a.put(strM23612b, C0400o0.m2235H(view4));
                            }
                            if (i24 < 0) {
                                break;
                            } else {
                                size9 = i24;
                            }
                        }
                    }
                } else {
                    C4928u0.m23613d(c12396a, c12396a3);
                }
                Collection<String> collectionKeySet = c12396a.keySet();
                Intrinsics.checkNotNullExpressionValue(collectionKeySet, "sharedElementNameMapping.keys");
                m23195J(c12396a2, collectionKeySet);
                Collection<String> collectionValues = c12396a.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "sharedElementNameMapping.values");
                m23195J(c12396a3, collectionValues);
                if (c12396a.isEmpty()) {
                    Log.i("FragmentManager", "Ignoring shared elements transition " + objMo23633B + " between " + firstOut + " and " + lastIn + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                    arrayList2.clear();
                    arrayList3.clear();
                    i14 = i10;
                    abstractC4932w1 = abstractC4932w0;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList3;
                    size3 = i11;
                    arrayList5 = arrayList5;
                    obj4 = null;
                } else {
                    obj4 = objMo23633B;
                    i14 = i10;
                    abstractC4932w1 = abstractC4932w0;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList3;
                    size3 = i11;
                    arrayList5 = arrayList5;
                }
            }
        }
        ArrayList arrayList10 = arrayList5;
        AbstractC4932w0 abstractC4932w2 = abstractC4932w1;
        ArrayList arrayList11 = arrayList6;
        ArrayList arrayList12 = arrayList7;
        if (obj4 == null) {
            if (arrayList10.isEmpty()) {
                return;
            }
            int size10 = arrayList10.size();
            int i25 = 0;
            while (i25 < size10) {
                arrayList = arrayList10;
                Object obj6 = arrayList.get(i25);
                i25++;
                if (((h) obj6).getTransition() == null) {
                    arrayList10 = arrayList;
                }
            }
            return;
        }
        arrayList = arrayList10;
        ArrayList arrayList13 = arrayList;
        g gVar = new g(arrayList13, firstOut, lastIn, abstractC4932w2, obj4, arrayList11, arrayList12, c12396a, arrayListM23493c0, arrayListM23492b0, c12396a2, c12396a3, isPop);
        int size11 = arrayList13.size();
        int i26 = 0;
        while (i26 < size11) {
            Object obj7 = arrayList13.get(i26);
            i26++;
            ((h) obj7).getOperation().m23152b(gVar);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m23194I(Map<String, View> namedViews, View view) {
        String strM2235H = C0400o0.m2235H(view);
        if (strM2235H != null) {
            namedViews.put(strM2235H, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    m23194I(namedViews, child);
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m23195J(C12396a<String, View> c12396a, Collection<String> collection) {
        Set<Map.Entry<String, View>> entries = c12396a.entrySet();
        Intrinsics.checkNotNullExpressionValue(entries, "entries");
        C7229u.m30252J(entries, new i(collection));
    }

    /* JADX INFO: renamed from: K */
    public final void m23196K(List<? extends AbstractC4890c1.d> operations) {
        ComponentCallbacksC4919q fragment = ((AbstractC4890c1.d) CollectionsKt.m30044o0(operations)).getFragment();
        for (AbstractC4890c1.d dVar : operations) {
            dVar.getFragment().f19914N.f19975c = fragment.f19914N.f19975c;
            dVar.getFragment().f19914N.f19976d = fragment.f19914N.f19976d;
            dVar.getFragment().f19914N.f19977e = fragment.f19914N.f19977e;
            dVar.getFragment().f19914N.f19978f = fragment.f19914N.f19978f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    @Override // p121f4.AbstractC4890c1
    /* JADX INFO: renamed from: d */
    public void mo23121d(@NotNull List<? extends AbstractC4890c1.d> operations, boolean isPop) {
        AbstractC4890c1.d dVar;
        Object next;
        Intrinsics.checkNotNullParameter(operations, "operations");
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator<T> it = operations.iterator();
        while (true) {
            dVar = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AbstractC4890c1.d dVar2 = (AbstractC4890c1.d) next;
            AbstractC4890c1.d.b.Companion companion = AbstractC4890c1.d.b.INSTANCE;
            View view = dVar2.getFragment().f19911K;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            AbstractC4890c1.d.b bVarM23171a = companion.m23171a(view);
            AbstractC4890c1.d.b bVar = AbstractC4890c1.d.b.VISIBLE;
            if (bVarM23171a == bVar && dVar2.getFinalState() != bVar) {
                break;
            }
        }
        AbstractC4890c1.d dVar3 = (AbstractC4890c1.d) next;
        ListIterator<? extends AbstractC4890c1.d> listIterator = operations.listIterator(operations.size());
        while (listIterator.hasPrevious()) {
            AbstractC4890c1.d dVarPrevious = listIterator.previous();
            AbstractC4890c1.d dVar4 = dVarPrevious;
            AbstractC4890c1.d.b.Companion companion2 = AbstractC4890c1.d.b.INSTANCE;
            View view2 = dVar4.getFragment().f19911K;
            Intrinsics.checkNotNullExpressionValue(view2, "operation.fragment.mView");
            AbstractC4890c1.d.b bVarM23171a2 = companion2.m23171a(view2);
            AbstractC4890c1.d.b bVar2 = AbstractC4890c1.d.b.VISIBLE;
            if (bVarM23171a2 != bVar2 && dVar4.getFinalState() == bVar2) {
                dVar = dVarPrevious;
                break;
            }
        }
        AbstractC4890c1.d dVar5 = dVar;
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Executing operations from " + dVar3 + " to " + dVar5);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m23196K(operations);
        for (final AbstractC4890c1.d dVar6 : operations) {
            arrayList.add(new b(dVar6, isPop));
            boolean z10 = false;
            if (isPop) {
                if (dVar6 == dVar3) {
                    z10 = true;
                }
            } else if (dVar6 == dVar5) {
                z10 = true;
            }
            arrayList2.add(new h(dVar6, isPop, z10));
            dVar6.m23151a(new Runnable() { // from class: f4.d
                @Override // java.lang.Runnable
                public final void run() {
                    C4897f.m23191G(this.f19712a, dVar6);
                }
            });
        }
        m23193H(arrayList2, isPop, dVar3, dVar5);
        m23192F(arrayList);
    }
}
