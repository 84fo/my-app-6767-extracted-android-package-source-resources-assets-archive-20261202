package com.withpersona.sdk2.inquiry.governmentid.captureTips;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import as.C0933c;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0888l;
import p571xq.C12934j;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sr.C11100h;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0012\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/captureTips/StaticCaptureTipsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", BuildConfig.FLAVOR, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", BuildConfig.FLAVOR, Title.type, "subtext", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$CapturePage;", "iconAsset", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$CapturePage;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;)V", "Lap/l;", "Lap/l;", "binding", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class StaticCaptureTipsView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C0888l binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StaticCaptureTipsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public final void m16744a(@Nullable String title, @Nullable String subtext, @Nullable NextStep.GovernmentId.AssetConfig.CapturePage iconAsset, @Nullable StepStyles.GovernmentIdStepStyle styles) {
        Double staticCaptureTipsBorderRadius;
        Integer staticCaptureTipsBackgroundColor;
        TextBasedComponentStyle staticCaptureTipsSubtextStyle;
        TextBasedComponentStyle staticCaptureTipsTitleStyle;
        RemoteImage staticCaptureTipsIconPictograph;
        TextView title2 = this.binding.f4195e;
        Intrinsics.checkNotNullExpressionValue(title2, "title");
        if (title == null) {
            title = BuildConfig.FLAVOR;
        }
        C11100h.m43716e(title2, title);
        TextView subtext2 = this.binding.f4194d;
        Intrinsics.checkNotNullExpressionValue(subtext2, "subtext");
        if (subtext == null) {
            subtext = BuildConfig.FLAVOR;
        }
        C11100h.m43716e(subtext2, subtext);
        if (iconAsset != null && (staticCaptureTipsIconPictograph = iconAsset.getStaticCaptureTipsIconPictograph()) != null) {
            ConstraintLayout iconContainer = this.binding.f4193c;
            Intrinsics.checkNotNullExpressionValue(iconContainer, "iconContainer");
            C0933c.m5439f(staticCaptureTipsIconPictograph, iconContainer, false, 2, null);
            this.binding.f4192b.setVisibility(8);
        }
        if (styles != null && (staticCaptureTipsTitleStyle = styles.getStaticCaptureTipsTitleStyle()) != null) {
            TextView title3 = this.binding.f4195e;
            Intrinsics.checkNotNullExpressionValue(title3, "title");
            C13381h0.m51043l(title3, staticCaptureTipsTitleStyle, null, 2, null);
        }
        if (styles != null && (staticCaptureTipsSubtextStyle = styles.getStaticCaptureTipsSubtextStyle()) != null) {
            TextView subtext3 = this.binding.f4194d;
            Intrinsics.checkNotNullExpressionValue(subtext3, "subtext");
            C13381h0.m51043l(subtext3, staticCaptureTipsSubtextStyle, null, 2, null);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-3355444);
        gradientDrawable.setCornerRadius(8.0f);
        if (styles != null && (staticCaptureTipsBackgroundColor = styles.getStaticCaptureTipsBackgroundColor()) != null) {
            gradientDrawable.setColor(staticCaptureTipsBackgroundColor.intValue());
        }
        if (styles != null && (staticCaptureTipsBorderRadius = styles.getStaticCaptureTipsBorderRadius()) != null) {
            gradientDrawable.setCornerRadius((float) C12934j.m49514a(staticCaptureTipsBorderRadius.doubleValue()));
        }
        this.binding.getRoot().setBackground(gradientDrawable);
    }

    public /* synthetic */ StaticCaptureTipsView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticCaptureTipsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        C0888l c0888lM5352c = C0888l.m5352c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c0888lM5352c, "inflate(...)");
        this.binding = c0888lM5352c;
    }
}
