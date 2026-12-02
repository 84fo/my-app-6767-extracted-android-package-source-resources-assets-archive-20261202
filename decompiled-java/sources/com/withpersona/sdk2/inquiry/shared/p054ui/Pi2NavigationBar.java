package com.withpersona.sdk2.inquiry.shared.p054ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.C1391c;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import ir.C6663a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p571xq.C12934j;
import p571xq.C12949r;
import p571xq.C12950s;
import p571xq.C12954w;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\b\b\u0001\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010!\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010.\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0011\u00102\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u00106\u001a\u0002038F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ui/Pi2NavigationBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", BuildConfig.FLAVOR, "onFinishInflate", "()V", "Landroid/graphics/Rect;", "padding", "setPreferredPadding", "(Landroid/graphics/Rect;)V", "Lir/a;", "state", "Lkotlin/Function0;", "back", "cancel", "launchHelp", "G", "(Lir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", BuildConfig.FLAVOR, Title.type, "setTitle", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "controlsColor", "setControlsColor", "(I)V", "defStyleAttr", "defStyleRes", "s", "(Landroid/util/AttributeSet;II)V", "Lbr/c;", "z", "Lbr/c;", "binding", "A", "I", "defaultPadding", "B", "minPadding", "C", "Landroid/graphics/Rect;", "preferredPadding", "Landroid/view/View;", "getBackButton", "()Landroid/view/View;", "backButton", "Landroid/widget/TextView;", "getNavBarTitleView", "()Landroid/widget/TextView;", "navBarTitleView", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class Pi2NavigationBar extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final int defaultPadding;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final int minPadding;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    public Rect preferredPadding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final C1391c binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pi2NavigationBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C1391c c1391cM7612b = C1391c.m7612b(LayoutInflater.from(getContext()), this);
        Intrinsics.checkNotNullExpressionValue(c1391cM7612b, "inflate(...)");
        this.binding = c1391cM7612b;
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(C12949r.f47488b);
        this.defaultPadding = dimensionPixelOffset;
        this.minPadding = (int) C12934j.m49514a(12.0d);
        this.preferredPadding = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        m17760s(attributeSet, 0, 0);
    }

    /* JADX INFO: renamed from: H */
    public static final void m17756H(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: I */
    public static final void m17757I(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: J */
    public static final void m17758J(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: G */
    public final void m17759G(@NotNull C6663a state, @NotNull final Function0<Unit> back, @NotNull final Function0<Unit> cancel, @NotNull final Function0<Unit> launchHelp) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(back, "back");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(launchHelp, "launchHelp");
        if (!state.getShowNavBar()) {
            this.binding.f5882b.setVisibility(8);
            this.binding.f5883c.setVisibility(8);
            this.binding.f5884d.setVisibility(8);
            return;
        }
        this.binding.f5882b.setVisibility(state.getShowBackButton() ? 0 : 4);
        this.binding.f5882b.setOnClickListener(new View.OnClickListener() { // from class: kr.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Pi2NavigationBar.m17756H(back, view);
            }
        });
        this.binding.f5883c.setVisibility(state.getShowCancelButton() ? 0 : 4);
        this.binding.f5883c.setOnClickListener(new View.OnClickListener() { // from class: kr.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Pi2NavigationBar.m17757I(cancel, view);
            }
        });
        this.binding.f5884d.setVisibility(state.getShowHelpButton() ? 0 : 4);
        this.binding.f5884d.setOnClickListener(new View.OnClickListener() { // from class: kr.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Pi2NavigationBar.m17758J(launchHelp, view);
            }
        });
        this.binding.f5882b.setEnabled(state.getIsNavigationEnabled());
        this.binding.f5883c.setEnabled(state.getIsNavigationEnabled());
        this.binding.f5884d.setEnabled(state.getIsNavigationEnabled());
    }

    @NotNull
    public final View getBackButton() {
        ImageView navBarBackButton = this.binding.f5882b;
        Intrinsics.checkNotNullExpressionValue(navBarBackButton, "navBarBackButton");
        return navBarBackButton;
    }

    @NotNull
    public final TextView getNavBarTitleView() {
        TextView navBarTitle = this.binding.f5885e;
        Intrinsics.checkNotNullExpressionValue(navBarTitle, "navBarTitle");
        return navBarTitle;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(C12949r.f47487a);
        setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
    }

    /* JADX INFO: renamed from: s */
    public final void m17760s(AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C12954w.f47579f, defStyleAttr, defStyleRes);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C12954w.f47580g) {
                    this.binding.f5882b.setImageResource(typedArrayObtainStyledAttributes.getResourceId(index, C12950s.f47508t));
                } else if (index == C12954w.f47581h) {
                    this.binding.f5883c.setImageResource(typedArrayObtainStyledAttributes.getResourceId(index, C12950s.f47509u));
                } else if (index == C12954w.f47582i) {
                    this.binding.f5884d.setImageResource(typedArrayObtainStyledAttributes.getResourceId(index, C12950s.f47510v));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setControlsColor(int controlsColor) {
        this.binding.f5882b.setColorFilter(controlsColor);
        this.binding.f5883c.setColorFilter(controlsColor);
        this.binding.f5884d.setColorFilter(controlsColor);
        this.binding.f5885e.setTextColor(controlsColor);
    }

    public final void setPreferredPadding(@NotNull Rect padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        if (Intrinsics.m30301c(padding, this.preferredPadding)) {
            return;
        }
        this.preferredPadding = padding;
        int i10 = padding.left;
        int i11 = this.minPadding;
        int iM30408c = i10 - i11;
        int iM30408c2 = padding.top - i11;
        int iM30408c3 = padding.right - i11;
        int iM30408c4 = padding.bottom - i11;
        if (iM30408c < 0) {
            iM30408c = C7285d.m30408c(this.defaultPadding - i11, 0);
        }
        if (iM30408c2 < 0) {
            iM30408c2 = C7285d.m30408c(this.defaultPadding - this.minPadding, 0);
        }
        if (iM30408c3 < 0) {
            iM30408c3 = C7285d.m30408c(this.defaultPadding - this.minPadding, 0);
        }
        if (iM30408c4 < 0) {
            iM30408c4 = C7285d.m30408c(this.defaultPadding - this.minPadding, 0);
        }
        setPadding(iM30408c, iM30408c2, iM30408c3, iM30408c4);
    }

    public final void setTitle(@Nullable String title) {
        if (title == null || StringsKt.m30512p0(title)) {
            this.binding.f5885e.setVisibility(8);
        } else {
            this.binding.f5885e.setText(title);
            this.binding.f5885e.setVisibility(0);
        }
    }
}
