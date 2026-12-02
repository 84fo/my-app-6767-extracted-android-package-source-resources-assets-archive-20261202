package p313nn;

import android.view.View;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.j0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"$\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u00008@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"6\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00002\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00018@@@X\u0081\u000e¢\u0006\u0012\u0012\u0004\b\u000b\u0010\u0005\u001a\u0004\b\b\u0010\u0003\"\u0004\b\t\u0010\n\"\"\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\r*\u00020\u00008@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0005\u001a\u0004\b\u000e\u0010\u000f\"\"\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0012*\u00020\u00008@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0005\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m29992d2 = {"Landroid/view/View;", "Lnn/i0;", "d", "(Landroid/view/View;)Lnn/i0;", "getWorkflowViewStateOrNull$annotations", "(Landroid/view/View;)V", "workflowViewStateOrNull", "value", "a", "e", "(Landroid/view/View;Lnn/i0;)V", "getWorkflowViewState$annotations", "workflowViewState", "Lnn/i0$a;", "b", "(Landroid/view/View;)Lnn/i0$a;", "getWorkflowViewStateAsNew$annotations", "workflowViewStateAsNew", "Lnn/i0$b;", "c", "(Landroid/view/View;)Lnn/i0$b;", "getWorkflowViewStateAsStarted$annotations", "workflowViewStateAsStarted", "wf1-core-android"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8800j0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final AbstractC8798i0<?> m36179a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AbstractC8798i0<?> abstractC8798i0M36182d = m36182d(view);
        if (abstractC8798i0M36182d != null) {
            return abstractC8798i0M36182d;
        }
        throw new IllegalStateException(("Expected " + view + " to have been built by a ViewFactory. Perhaps the factory did not call View.bindShowRendering.").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final AbstractC8798i0.New<?> m36180b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AbstractC8798i0<?> abstractC8798i0M36179a = m36179a(view);
        AbstractC8798i0.New<?> aVar = abstractC8798i0M36179a instanceof AbstractC8798i0.New ? (AbstractC8798i0.New) abstractC8798i0M36179a : null;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Expected " + view + " to be un-started, but View.start() has been called").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final AbstractC8798i0.Started<?> m36181c(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        AbstractC8798i0<?> abstractC8798i0M36179a = m36179a(view);
        AbstractC8798i0.Started<?> bVar = abstractC8798i0M36179a instanceof AbstractC8798i0.Started ? (AbstractC8798i0.Started) abstractC8798i0M36179a : null;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException(("Expected " + view + " to have been started, but View.start() has not been called").toString());
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final AbstractC8798i0<?> m36182d(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(C8807p.f33573e);
        if (tag instanceof AbstractC8798i0) {
            return (AbstractC8798i0) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final void m36183e(@NotNull View view, @NotNull AbstractC8798i0<?> value) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        view.setTag(C8807p.f33573e, value);
    }
}
