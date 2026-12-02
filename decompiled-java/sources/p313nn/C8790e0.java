package p313nn;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.e0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0004\u001a\u00020\u00032\u001a\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000\"\u0006\u0012\u0002\b\u00030\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\t*\u00020\b*\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aM\u0010\u0017\u001a\u00020\u0016\"\b\b\u0000\u0010\t*\u00020\b*\u00020\u00032\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m29992d2 = {BuildConfig.FLAVOR, "Lnn/b0;", "bindings", "Lnn/d0;", "b", "([Lnn/b0;)Lnn/d0;", "a", "()Lnn/d0;", BuildConfig.FLAVOR, "RenderingT", "rendering", "e", "(Lnn/d0;Ljava/lang/Object;)Lnn/b0;", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Lnn/g0;", "viewStarter", "Landroid/view/View;", "c", "(Lnn/d0;Ljava/lang/Object;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;Lnn/g0;)Landroid/view/View;", "wf1-core-android"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8790e0 {

    /* JADX INFO: renamed from: nn.e0$a */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {BuildConfig.FLAVOR, "RenderingT", "Landroid/view/View;", "newView", BuildConfig.FLAVOR, "a", "(Landroid/view/View;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class a extends AbstractC7267m implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC8794g0 f33516i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<View, Unit> f33517j;

        /* JADX INFO: renamed from: nn.e0$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "RenderingT", BuildConfig.FLAVOR, "b", "()V"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class C14175a extends AbstractC7267m implements Function0<Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<View, Unit> f33518i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f33519j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14175a(Function1<? super View, Unit> function1, View view) {
                super(0);
                this.f33518i = function1;
                this.f33519j = view;
            }

            /* JADX INFO: renamed from: b */
            public final void m36145b() {
                this.f33518i.invoke(this.f33519j);
            }

            @Override // p638kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m36145b();
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC8794g0 interfaceC8794g0, Function1<? super View, Unit> function1) {
            super(1);
            this.f33516i = interfaceC8794g0;
            this.f33517j = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m36144a(@NotNull View newView) {
            Intrinsics.checkNotNullParameter(newView, "newView");
            this.f33516i.mo30822a(newView, new C14175a(this.f33517j, newView));
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m36144a(view);
            return Unit.f28062a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8788d0 m36139a() {
        return new C8815x((InterfaceC8784b0<?>[]) new InterfaceC8784b0[0]);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final InterfaceC8788d0 m36140b(@NotNull InterfaceC8784b0<?>... bindings) {
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        return new C8815x((InterfaceC8784b0<?>[]) Arrays.copyOf(bindings, bindings.length));
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <RenderingT> View m36141c(@NotNull InterfaceC8788d0 interfaceC8788d0, @NotNull RenderingT initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup viewGroup, @Nullable InterfaceC8794g0 interfaceC8794g0) {
        Intrinsics.checkNotNullParameter(interfaceC8788d0, "<this>");
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
        View viewMo16600a = m36143e(interfaceC8788d0, initialRendering).mo16600a(initialRendering, initialViewEnvironment, contextForNewView, viewGroup);
        if (C8800j0.m36182d(viewMo16600a) != null) {
            if (interfaceC8794g0 == null) {
                return viewMo16600a;
            }
            C8792f0.m36151f(viewMo16600a, new a(interfaceC8794g0, C8792f0.m36150e(viewMo16600a)));
            return viewMo16600a;
        }
        throw new IllegalStateException(("View.bindShowRendering should have been called for " + viewMo16600a + ", typically by the " + ((Object) InterfaceC8784b0.class.getName()) + " that created it.").toString());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ View m36142d(InterfaceC8788d0 interfaceC8788d0, Object obj, ViewEnvironment viewEnvironment, Context context, ViewGroup viewGroup, InterfaceC8794g0 interfaceC8794g0, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            viewGroup = null;
        }
        if ((i10 & 16) != 0) {
            interfaceC8794g0 = null;
        }
        return m36141c(interfaceC8788d0, obj, viewEnvironment, context, viewGroup, interfaceC8794g0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: e */
    public static final <RenderingT> InterfaceC8784b0<RenderingT> m36143e(@NotNull InterfaceC8788d0 interfaceC8788d0, @NotNull RenderingT rendering) {
        Intrinsics.checkNotNullParameter(interfaceC8788d0, "<this>");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        InterfaceC8784b0<RenderingT> interfaceC8784b0Mo36134a = interfaceC8788d0.mo36134a(C7252d0.m30323b(rendering.getClass()));
        if (interfaceC8784b0Mo36134a == null) {
            InterfaceC8783b interfaceC8783b = rendering instanceof InterfaceC8783b ? (InterfaceC8783b) rendering : null;
            interfaceC8784b0Mo36134a = interfaceC8783b == null ? null : interfaceC8783b.mo24609a();
            if (interfaceC8784b0Mo36134a == null) {
                interfaceC8784b0Mo36134a = null;
            }
            if (interfaceC8784b0Mo36134a == null) {
                C8805n c8805n = (rendering instanceof C8804m ? (C8804m) rendering : null) != null ? C8805n.f33565b : null;
                if (c8805n != null) {
                    return c8805n;
                }
                throw new IllegalArgumentException("A " + ((Object) C7252d0.m30323b(InterfaceC8784b0.class).mo30347f()) + " should have been registered to display " + ((Object) C7252d0.m30323b(rendering.getClass()).mo30347f()) + " instances, or that class should implement " + ((Object) C7252d0.m30323b(InterfaceC8783b.class).mo30348h()) + '<' + ((Object) C7252d0.m30323b(rendering.getClass()).mo30348h()) + ">.");
            }
        }
        return interfaceC8784b0Mo36134a;
    }
}
