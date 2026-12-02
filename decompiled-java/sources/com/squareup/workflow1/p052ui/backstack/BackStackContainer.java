package com.squareup.workflow1.p052ui.backstack;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.squareup.workflow1.p052ui.backstack.BackStackContainer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.InterfaceC4072i;
import p313nn.AbstractC8798i0;
import p313nn.C8790e0;
import p313nn.C8791f;
import p313nn.C8792f0;
import p313nn.C8795h;
import p313nn.C8800j0;
import p313nn.C8804m;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8788d0;
import p313nn.InterfaceC8793g;
import p313nn.InterfaceC8794g0;
import p313nn.ViewEnvironment;
import p342on.C9742c;
import p342on.InterfaceC9743d;
import p358p5.C9912b0;
import p358p5.C9935n;
import p358p5.C9939p;
import p358p5.C9949y;
import p369pu.InterfaceC10126o;
import p393qn.C10286a;
import p575xu.InterfaceC12969c;
import p634zt.C13944l;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import pn.C10085c;
import pn.C10087e;
import pn.EnumC10083a;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00102\u00020\u0001:\u0002#\u0017B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000fH\u0014¢\u0006\u0004\b!\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010(\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030&\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0016\u0010+\u001a\u0004\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, m29992d2 = {"Lcom/squareup/workflow1/ui/backstack/BackStackContainer;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", BuildConfig.FLAVOR, "defStyle", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lpn/c;", "newRendering", "Lnn/z;", "newViewEnvironment", BuildConfig.FLAVOR, "c", "(Lpn/c;Lnn/z;)V", "Landroid/view/View;", "oldViewMaybe", "newView", BuildConfig.FLAVOR, "popped", "b", "(Landroid/view/View;Landroid/view/View;Z)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Lpn/e;", "a", "Lpn/e;", "viewStateCache", "Lnn/m;", "Lpn/c;", "currentRendering", "getCurrentView", "()Landroid/view/View;", "currentView", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public class BackStackContainer extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C10087e viewStateCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public C10085c<C8804m<?>> currentRendering;

    /* JADX INFO: renamed from: com.squareup.workflow1.ui.backstack.BackStackContainer$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J8\u0010\r\u001a\u00020\f2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\n\b\u0000\u0012\u0006\u0012\u0002\b\u00030\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lcom/squareup/workflow1/ui/backstack/BackStackContainer$a;", "Lnn/b0;", "Lpn/c;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "b", "(Lpn/c;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<C10085c<?>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8791f<C10085c<?>> f12933a;

        /* JADX INFO: renamed from: com.squareup.workflow1.ui.backstack.BackStackContainer$a$a */
        @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m29992d2 = {"Lpn/c;", "initialRendering", "Lnn/z;", "initialEnv", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "<anonymous parameter 3>", "Landroid/view/View;", "a", "(Lpn/c;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class a extends AbstractC7267m implements InterfaceC10126o<C10085c<?>, ViewEnvironment, Context, ViewGroup, View> {

            /* JADX INFO: renamed from: i */
            public static final a f12934i = new a();

            /* JADX INFO: renamed from: com.squareup.workflow1.ui.backstack.BackStackContainer$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
            public /* synthetic */ class C14011a extends C7265k implements Function2<C10085c<?>, ViewEnvironment, Unit> {
                public C14011a(Object obj) {
                    super(2, obj, BackStackContainer.class, "update", "update(Lcom/squareup/workflow1/ui/backstack/BackStackScreen;Lcom/squareup/workflow1/ui/ViewEnvironment;)V", 0);
                }

                /* JADX INFO: renamed from: d */
                public final void m16604d(@NotNull C10085c<?> p8, @NotNull ViewEnvironment p10) {
                    Intrinsics.checkNotNullParameter(p8, "p0");
                    Intrinsics.checkNotNullParameter(p10, "p1");
                    ((BackStackContainer) this.receiver).m16599c(p8, p10);
                }

                @Override // p638kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C10085c<?> c10085c, ViewEnvironment viewEnvironment) {
                    m16604d(c10085c, viewEnvironment);
                    return Unit.f28062a;
                }
            }

            public a() {
                super(4);
            }

            @Override // p369pu.InterfaceC10126o
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final View mo16603e(@NotNull C10085c<?> initialRendering, @NotNull ViewEnvironment initialEnv, @NotNull Context context, @Nullable ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
                Intrinsics.checkNotNullParameter(initialEnv, "initialEnv");
                Intrinsics.checkNotNullParameter(context, "context");
                BackStackContainer backStackContainer = new BackStackContainer(context, null, 0, 0, 14, null);
                backStackContainer.setId(C10286a.f38872c);
                backStackContainer.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                C8792f0.m36146a(backStackContainer, initialRendering, initialEnv, new C14011a(backStackContainer));
                return backStackContainer;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull C10085c<?> initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f12933a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super C10085c<?>> getType() {
            return this.f12933a.getType();
        }

        public Companion() {
            this.f12933a = new C8791f<>(C7252d0.m30323b(C10085c.class), a.f12934i);
        }
    }

    /* JADX INFO: renamed from: com.squareup.workflow1.ui.backstack.BackStackContainer$c */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "it", "Lnn/m;", "a", "(Ljava/lang/Object;)Lnn/m;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class C3199c extends AbstractC7267m implements Function1<Object, C8804m<?>> {

        /* JADX INFO: renamed from: i */
        public static final C3199c f12936i = new C3199c();

        public C3199c() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C8804m<?> invoke(@NotNull Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new C8804m<>(it, "backstack");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BackStackContainer(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: d */
    public static final void m16597d(View view, Function0 doStart) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(doStart, "doStart");
        InterfaceC9743d.Companion.m39045e(InterfaceC9743d.INSTANCE, view, null, 2, null);
        doStart.invoke();
    }

    private final View getCurrentView() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m16598b(@Nullable View oldViewMaybe, @NotNull View newView, boolean popped) {
        Pair pairM52708a;
        Intrinsics.checkNotNullParameter(newView, "newView");
        if (oldViewMaybe == null) {
            addView(newView);
            return;
        }
        View viewFindViewById = oldViewMaybe.findViewById(C10286a.f38870a);
        View viewFindViewById2 = newView.findViewById(C10286a.f38870a);
        if (viewFindViewById == null || viewFindViewById2 == null) {
            viewFindViewById2 = newView;
        } else {
            oldViewMaybe = viewFindViewById;
        }
        if (!popped) {
            pairM52708a = C13951s.m52708a(8388611, 8388613);
        } else {
            if (!popped) {
                throw new C13944l();
            }
            pairM52708a = C13951s.m52708a(8388613, 8388611);
        }
        C9912b0 c9912b0M39582P0 = new C9912b0().m39574H0(new C9939p(((Number) pairM52708a.m29998a()).intValue()).mo39588e(oldViewMaybe)).m39574H0(new C9939p(((Number) pairM52708a.m29999b()).intValue()).mo39588e(viewFindViewById2)).mo39603z0(new AccelerateDecelerateInterpolator());
        Intrinsics.checkNotNullExpressionValue(c9912b0M39582P0, "TransitionSet()\n        …DecelerateInterpolator())");
        C9949y.m39759d(this);
        C9949y.m39761f(new C9935n(this, newView), c9912b0M39582P0);
    }

    /* JADX INFO: renamed from: c */
    public final void m16599c(@NotNull C10085c<?> newRendering, @NotNull ViewEnvironment newViewEnvironment) {
        InterfaceC9743d interfaceC9743dM39047c;
        List<C8804m<?>> listM40234a;
        Intrinsics.checkNotNullParameter(newRendering, "newRendering");
        Intrinsics.checkNotNullParameter(newViewEnvironment, "newViewEnvironment");
        ViewEnvironment viewEnvironmentM36208c = newViewEnvironment.m36208c(C13951s.m52708a(EnumC10083a.INSTANCE, newRendering.m40234a().isEmpty() ? EnumC10083a.First : EnumC10083a.Other));
        C10085c c10085cM40237d = newRendering.m40237d(C3199c.f12936i);
        View currentView = getCurrentView();
        if (currentView != null) {
            View view = C8792f0.m36147b(currentView, c10085cM40237d.m40236c()) ? currentView : null;
            if (view != null) {
                this.viewStateCache.m40242d(c10085cM40237d.m40235b());
                C8792f0.m36152g(view, c10085cM40237d.m40236c(), viewEnvironmentM36208c);
                return;
            }
        }
        InterfaceC8788d0 interfaceC8788d0 = (InterfaceC8788d0) viewEnvironmentM36208c.m36206a(InterfaceC8788d0.INSTANCE);
        Object objM40236c = c10085cM40237d.m40236c();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "this.context");
        View viewM36141c = C8790e0.m36141c(interfaceC8788d0, objM40236c, viewEnvironmentM36208c, context, this, new InterfaceC8794g0() { // from class: pn.b
            @Override // p313nn.InterfaceC8794g0
            /* JADX INFO: renamed from: a */
            public final void mo30822a(View view2, Function0 function0) {
                BackStackContainer.m16597d(view2, function0);
            }
        });
        C8792f0.m36153h(viewM36141c);
        this.viewStateCache.m40246h(c10085cM40237d.m40234a(), currentView, viewM36141c);
        C10085c<C8804m<?>> c10085c = this.currentRendering;
        boolean z10 = false;
        if (c10085c != null && (listM40234a = c10085c.m40234a()) != null) {
            List<C8804m<?>> list = listM40234a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (C8795h.m36156a((C8804m) it.next(), c10085cM40237d.m40236c())) {
                        z10 = true;
                        break;
                    }
                }
            }
        }
        m16598b(currentView, viewM36141c, z10);
        if (currentView != null && (interfaceC9743dM39047c = InterfaceC9743d.INSTANCE.m39047c(currentView)) != null) {
            interfaceC9743dM39047c.mo39038K();
        }
        this.currentRendering = c10085cM40237d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC4072i interfaceC4072iM39042c = C9742c.f36566a.m39042c(this);
        InterfaceC8793g.Companion companion = InterfaceC8793g.INSTANCE;
        AbstractC8798i0<?> abstractC8798i0M36182d = C8800j0.m36182d(this);
        Object objMo36169c = abstractC8798i0M36182d == null ? null : abstractC8798i0M36182d.mo36169c();
        if (objMo36169c == null) {
            objMo36169c = null;
        }
        Intrinsics.checkNotNull(objMo36169c);
        this.viewStateCache.m40239a(InterfaceC8793g.Companion.m36154b(companion, objMo36169c, null, 2, null), interfaceC4072iM39042c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.viewStateCache.m40240b();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@NotNull Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Unit unit = null;
        C3198b c3198b = state instanceof C3198b ? (C3198b) state : null;
        if (c3198b != null) {
            this.viewStateCache.m40244f(c3198b.getSavedViewState());
            super.onRestoreInstanceState(((C3198b) state).getSuperState());
            unit = Unit.f28062a;
        }
        if (unit == null) {
            super.onRestoreInstanceState(super.onSaveInstanceState());
        }
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            return null;
        }
        return new C3198b(parcelableOnSaveInstanceState, this.viewStateCache.m40245g());
    }

    /* JADX INFO: renamed from: com.squareup.workflow1.ui.backstack.BackStackContainer$b */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0011B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, m29992d2 = {"Lcom/squareup/workflow1/ui/backstack/BackStackContainer$b;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "superState", "Lpn/e$a;", "savedViewState", "<init>", "(Landroid/os/Parcelable;Lpn/e$a;)V", "Landroid/os/Parcel;", Payload.SOURCE, "(Landroid/os/Parcel;)V", "out", BuildConfig.FLAVOR, "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Lpn/e$a;", "()Lpn/e$a;", "CREATOR", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class C3198b extends View.BaseSavedState {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C10087e.a savedViewState;

        /* JADX INFO: renamed from: com.squareup.workflow1.ui.backstack.BackStackContainer$b$a, reason: from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lcom/squareup/workflow1/ui/backstack/BackStackContainer$b$a;", "Landroid/os/Parcelable$Creator;", "Lcom/squareup/workflow1/ui/backstack/BackStackContainer$b;", "<init>", "()V", "Landroid/os/Parcel;", Payload.SOURCE, "a", "(Landroid/os/Parcel;)Lcom/squareup/workflow1/ui/backstack/BackStackContainer$b;", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "b", "(I)[Lcom/squareup/workflow1/ui/backstack/BackStackContainer$b;", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
        public static final class Companion implements Parcelable.Creator<C3198b> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3198b createFromParcel(@NotNull Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new C3198b(source);
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3198b[] newArray(int size) {
                return new C3198b[size];
            }

            public Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3198b(@NotNull Parcelable superState, @NotNull C10087e.a savedViewState) {
            super(superState);
            Intrinsics.checkNotNullParameter(superState, "superState");
            Intrinsics.checkNotNullParameter(savedViewState, "savedViewState");
            this.savedViewState = savedViewState;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C10087e.a getSavedViewState() {
            return this.savedViewState;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int flags) {
            Intrinsics.checkNotNullParameter(out, "out");
            super.writeToParcel(out, flags);
            out.writeParcelable(this.savedViewState, flags);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3198b(@NotNull Parcel source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
            Parcelable parcelable = source.readParcelable(C10087e.a.class.getClassLoader());
            Intrinsics.checkNotNull(parcelable);
            Intrinsics.checkNotNullExpressionValue(parcelable, "source.readParcelable(Vi…class.java.classLoader)!!");
            this.savedViewState = (C10087e.a) parcelable;
        }
    }

    public /* synthetic */ BackStackContainer(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackStackContainer(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewStateCache = new C10087e();
    }
}
