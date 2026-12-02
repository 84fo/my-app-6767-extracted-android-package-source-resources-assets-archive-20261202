package kr;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kr.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\"\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006#"}, m29992d2 = {"Lkr/d;", "Landroidx/recyclerview/widget/RecyclerView$p;", BuildConfig.FLAVOR, "space", BuildConfig.FLAVOR, "spaceAboveFirstAndBelowLastItem", "horizontalSpaceOnFirstAndLastItem", "hasSameSpans", "<init>", "(IZZZ)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", BuildConfig.FLAVOR, "e", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "a", "Z", "b", "c", "d", "I", "getVerticalSpace", "()I", "setVerticalSpace", "(I)V", "verticalSpace", "getHorizontalSpace", "setHorizontalSpace", "horizontalSpace", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7352d extends RecyclerView.AbstractC0769p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean spaceAboveFirstAndBelowLastItem;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean horizontalSpaceOnFirstAndLastItem;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean hasSameSpans;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int verticalSpace;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int horizontalSpace;

    public /* synthetic */ C7352d(int i10, boolean z10, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? true : z10, (i11 & 4) != 0 ? true : z11, (i11 & 8) != 0 ? true : z12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0769p
    /* JADX INFO: renamed from: e */
    public void mo4280e(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.C0752c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.AbstractC0770q layoutManager = parent.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager == null) {
            return;
        }
        int iM3859l3 = gridLayoutManager.m3859l3();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.m30302d(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.C0771r c0771r = (RecyclerView.C0771r) layoutParams;
        int iM4391a = c0771r.m4391a();
        if (iM4391a == -1) {
            iM4391a = c0771r.m4392b();
        }
        if (iM4391a == -1) {
            return;
        }
        int i10 = iM4391a % iM3859l3;
        boolean z10 = this.hasSameSpans;
        if (z10) {
            outRect.top = this.verticalSpace;
        }
        outRect.bottom = 0;
        if (this.spaceAboveFirstAndBelowLastItem) {
            if (z10) {
                RecyclerView.AbstractC0761h adapter = parent.getAdapter();
                if (((adapter != null ? adapter.mo4216e() : 0) - 1) / iM3859l3 == iM4391a / iM3859l3) {
                    outRect.bottom = this.verticalSpace;
                }
            }
        } else if (iM4391a < iM3859l3) {
            outRect.top = 0;
        }
        int i11 = this.horizontalSpace;
        outRect.left = i11 / 2;
        outRect.right = i11 / 2;
        if (i10 == 0 && !this.horizontalSpaceOnFirstAndLastItem && this.hasSameSpans) {
            outRect.left = 0;
        }
        if (i10 == iM3859l3 - 1 && !this.horizontalSpaceOnFirstAndLastItem && this.hasSameSpans) {
            outRect.right = 0;
        }
    }

    public C7352d(int i10, boolean z10, boolean z11, boolean z12) {
        this.spaceAboveFirstAndBelowLastItem = z10;
        this.horizontalSpaceOnFirstAndLastItem = z11;
        this.hasSameSpans = z12;
        this.verticalSpace = i10;
        this.horizontalSpace = i10;
    }
}
