package p313nn;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.f0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u001aQ\u0010\n\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00028\u0000`\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\u0007*\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0013\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a=\u0010\u0015\u001a\"\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\" \u0010\u001a\u001a\u0004\u0018\u00010\u0004*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\u0018\"F\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u001b*\u00020\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u001b8@@@X\u0081\u000e¢\u0006\u0012\u0012\u0004\b!\u0010\r\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 *6\b\u0007\u0010#\u001a\u0004\b\u0000\u0010\u0001\"\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¨\u0006$"}, m29992d2 = {BuildConfig.FLAVOR, "RenderingT", "Landroid/view/View;", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Lkotlin/Function2;", BuildConfig.FLAVOR, "Lcom/squareup/workflow1/ui/ViewShowRendering;", "showRendering", "a", "(Landroid/view/View;Ljava/lang/Object;Lnn/z;Lkotlin/jvm/functions/Function2;)V", "h", "(Landroid/view/View;)V", "rendering", BuildConfig.FLAVOR, "b", "(Landroid/view/View;Ljava/lang/Object;)Z", "viewEnvironment", "g", "(Landroid/view/View;Ljava/lang/Object;Lnn/z;)V", "d", "(Landroid/view/View;)Lkotlin/jvm/functions/Function2;", "c", "(Landroid/view/View;)Lnn/z;", "getEnvironment$annotations", "environment", "Lkotlin/Function1;", "value", "e", "(Landroid/view/View;)Lkotlin/jvm/functions/Function1;", "f", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "getStarter$annotations", "starter", "ViewShowRendering", "wf1-core-android"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8792f0 {
    /* JADX INFO: renamed from: a */
    public static final <RenderingT> void m36146a(@NotNull View view, @NotNull RenderingT initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Function2<? super RenderingT, ? super ViewEnvironment, Unit> showRendering) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
        Intrinsics.checkNotNullParameter(showRendering, "showRendering");
        C8800j0.m36183e(view, C8800j0.m36182d(view) instanceof AbstractC8798i0.New ? new AbstractC8798i0.New(initialRendering, initialViewEnvironment, showRendering, m36150e(view)) : new AbstractC8798i0.New(initialRendering, initialViewEnvironment, showRendering, null, 8, null));
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m36147b(@NotNull View view, @NotNull Object rendering) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        AbstractC8798i0<?> abstractC8798i0M36182d = C8800j0.m36182d(view);
        Object objMo36169c = abstractC8798i0M36182d == null ? null : abstractC8798i0M36182d.mo36169c();
        Object obj = objMo36169c != null ? objMo36169c : null;
        return obj != null && C8795h.m36156a(obj, rendering);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final ViewEnvironment m36148c(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AbstractC8798i0<?> abstractC8798i0M36182d = C8800j0.m36182d(view);
        if (abstractC8798i0M36182d == null) {
            return null;
        }
        return abstractC8798i0M36182d.getEnvironment();
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final <RenderingT> Function2<RenderingT, ViewEnvironment, Unit> m36149d(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AbstractC8798i0<?> abstractC8798i0M36182d = C8800j0.m36182d(view);
        if (abstractC8798i0M36182d == null) {
            return null;
        }
        return (Function2<RenderingT, ViewEnvironment, Unit>) abstractC8798i0M36182d.mo36168b();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final Function1<View, Unit> m36150e(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return C8800j0.m36180b(view).m36173g();
    }

    /* JADX INFO: renamed from: f */
    public static final void m36151f(@NotNull View view, @NotNull Function1<? super View, Unit> value) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        C8800j0.m36183e(view, AbstractC8798i0.New.m36170e(C8800j0.m36180b(view), null, null, null, value, 7, null));
    }

    /* JADX INFO: renamed from: g */
    public static final <RenderingT> void m36152g(@NotNull View view, @NotNull RenderingT rendering, @NotNull ViewEnvironment viewEnvironment) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        AbstractC8798i0.Started<?> startedM36181c = C8800j0.m36181c(view);
        if (C8795h.m36156a(startedM36181c.mo36169c(), rendering)) {
            C8800j0.m36183e(view, new AbstractC8798i0.Started(rendering, viewEnvironment, startedM36181c.mo36168b()));
            startedM36181c.mo36168b().invoke(rendering, viewEnvironment);
            return;
        }
        throw new IllegalStateException(("Expected " + view + " to be able to show rendering " + rendering + ", but that did not match previous rendering " + startedM36181c.mo36169c() + ". Consider using WorkflowViewStub to display arbitrary types.").toString());
    }

    /* JADX INFO: renamed from: h */
    public static final void m36153h(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AbstractC8798i0.New<?> newM36180b = C8800j0.m36180b(view);
        C8800j0.m36183e(view, new AbstractC8798i0.Started(newM36180b.mo36169c(), newM36180b.getEnvironment(), newM36180b.mo36168b()));
        newM36180b.m36173g().invoke(view);
    }
}
