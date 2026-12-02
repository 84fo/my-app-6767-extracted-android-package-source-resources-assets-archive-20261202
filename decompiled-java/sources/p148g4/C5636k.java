package p148g4;

import android.view.ViewGroup;
import org.jetbrains.annotations.NotNull;
import p121f4.ComponentCallbacksC4919q;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g4.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lg4/k;", "Lg4/j;", "Lf4/q;", "fragment", "Landroid/view/ViewGroup;", "container", "<init>", "(Lf4/q;Landroid/view/ViewGroup;)V", "b", "Landroid/view/ViewGroup;", "getContainer", "()Landroid/view/ViewGroup;", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C5636k extends AbstractC5635j {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup container;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5636k(@NotNull ComponentCallbacksC4919q fragment, @NotNull ViewGroup container) {
        super(fragment, "Attempting to add fragment " + fragment + " to container " + container + " which is not a FragmentContainerView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
    }
}
