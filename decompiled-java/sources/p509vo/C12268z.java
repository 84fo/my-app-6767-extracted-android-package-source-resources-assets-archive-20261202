package p509vo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import as.C0933c;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.ClickableConstraintLayout;
import gr.InquiryTheme;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import mr.C8365a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0882f;
import p226jq.C6904a;
import p226jq.C6910g;
import p232k.C6936a;
import p438s5.InterfaceC10880a;
import p571xq.C12934j;
import p571xq.C12935j0;
import p571xq.C12937k0;
import p571xq.C12957z;
import p603yr.C13381h0;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vo.z */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u001b\u001a\r\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b\u001a0\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J3\u0010.\u001a\u00020'2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u00162\b\u0010,\u001a\u0004\u0018\u00010\u00162\u0006\u0010-\u001a\u00020'H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b2\u00103R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u00108\u001a\u0004\b9\u0010:R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR0\u0010I\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020'0Ej\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020'`F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR*\u0010P\u001a\u00020J2\u0006\u0010N\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010L\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006T"}, m29992d2 = {"Lvo/z;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "Lvo/l;", "data", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "styles", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$SelectPage;", "assetConfig", "Lgr/a$c;", "iconStyle", "Lkotlin/Function1;", "Lvo/d3;", BuildConfig.FLAVOR, "onClick", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$SelectPage;Lgr/a$c;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", BuildConfig.FLAVOR, "viewType", "Lxq/j0;", "Lap/f;", "Lkotlin/jvm/internal/EnhancedNullability;", "H", "(Landroid/view/ViewGroup;I)Lxq/j0;", "e", "()I", "holder", "position", "r", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "viewHolder", "D", "(Lap/f;)V", "binding", "Landroid/graphics/drawable/Drawable;", "drawableRes", "J", "(Lap/f;Landroid/graphics/drawable/Drawable;)V", "strokeColor", "fillColor", "iconDrawable", "F", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "pressedColor", "Landroid/content/res/ColorStateList;", "E", "(I)Landroid/content/res/ColorStateList;", "d", "Ljava/util/List;", "getData", "()Ljava/util/List;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "getStyles", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$GovernmentIdStepStyle;", "f", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$AssetConfig$SelectPage;", "g", "Lgr/a$c;", "getIconStyle", "()Lgr/a$c;", "h", "Lkotlin/jvm/functions/Function1;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "i", "Ljava/util/HashMap;", "cachedImages", BuildConfig.FLAVOR, "j", "Z", "useIcons", "value", "k", "isEnabled", "()Z", "I", "(Z)V", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12268z extends RecyclerView.AbstractC0761h<RecyclerView.AbstractC0760g0> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<EnabledIdClass> data;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final StepStyles.GovernmentIdStepStyle styles;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final NextStep.GovernmentId.AssetConfig.SelectPage assetConfig;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InquiryTheme.c iconStyle;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<IdConfig, Unit> onClick;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Integer, Drawable> cachedImages;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean useIcons;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isEnabled;

    /* JADX INFO: renamed from: vo.z$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45206a;

        static {
            int[] iArr = new int[EnumC12182h3.values().length];
            try {
                iArr[EnumC12182h3.World.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12182h3.Card.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12182h3.Flag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12182h3.House.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f45206a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12268z(@NotNull Context context, @NotNull List<EnabledIdClass> data, @Nullable StepStyles.GovernmentIdStepStyle governmentIdStepStyle, @Nullable NextStep.GovernmentId.AssetConfig.SelectPage selectPage, @NotNull InquiryTheme.c iconStyle, @NotNull Function1<? super IdConfig, Unit> onClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(iconStyle, "iconStyle");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.data = data;
        this.styles = governmentIdStepStyle;
        this.assetConfig = selectPage;
        this.iconStyle = iconStyle;
        this.onClick = onClick;
        this.cachedImages = new HashMap<>();
        this.useIcons = !C12957z.m49555b(context, C6904a.f27185d, null, false, false, 14, null);
        this.isEnabled = true;
    }

    /* JADX INFO: renamed from: G */
    public static final void m47588G(C12268z c12268z, EnabledIdClass enabledIdClass, View view) {
        c12268z.onClick.invoke(enabledIdClass.getIdConfig());
    }

    /* JADX INFO: renamed from: D */
    public final void m47589D(C0882f viewHolder) {
        Double governmentIdSelectOptionMinRowHeight;
        Integer backgroundColorValue;
        Integer chevronColor;
        TextBasedComponentStyle governmentIdVerticalOptionTextStyle;
        StepStyles.GovernmentIdStepStyle governmentIdStepStyle = this.styles;
        if (governmentIdStepStyle != null && (governmentIdVerticalOptionTextStyle = governmentIdStepStyle.getGovernmentIdVerticalOptionTextStyle()) != null) {
            TextView label = viewHolder.f4127e;
            Intrinsics.checkNotNullExpressionValue(label, "label");
            C13381h0.m51043l(label, governmentIdVerticalOptionTextStyle, null, 2, null);
        }
        StepStyles.GovernmentIdStepStyle governmentIdStepStyle2 = this.styles;
        if (governmentIdStepStyle2 != null && (chevronColor = governmentIdStepStyle2.getChevronColor()) != null) {
            viewHolder.f4124b.setColorFilter(chevronColor.intValue());
        }
        StepStyles.GovernmentIdStepStyle governmentIdStepStyle3 = this.styles;
        if (governmentIdStepStyle3 != null && (backgroundColorValue = governmentIdStepStyle3.getBackgroundColorValue()) != null) {
            int iIntValue = backgroundColorValue.intValue();
            Integer activeOptionBackgroundColorValue = this.styles.getActiveOptionBackgroundColorValue();
            if (activeOptionBackgroundColorValue != null) {
                viewHolder.getRoot().setBackground(new RippleDrawable(m47590E(activeOptionBackgroundColorValue.intValue()), new ColorDrawable(iIntValue), null));
            }
        }
        StepStyles.GovernmentIdStepStyle governmentIdStepStyle4 = this.styles;
        if (governmentIdStepStyle4 == null || (governmentIdSelectOptionMinRowHeight = governmentIdStepStyle4.getGovernmentIdSelectOptionMinRowHeight()) == null) {
            return;
        }
        viewHolder.f4128f.setMinHeight((int) C12934j.m49514a(governmentIdSelectOptionMinRowHeight.doubleValue()));
    }

    /* JADX INFO: renamed from: E */
    public final ColorStateList m47590E(int pressedColor) {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{pressedColor});
    }

    /* JADX INFO: renamed from: F */
    public final Drawable m47591F(Context context, Integer strokeColor, Integer fillColor, Drawable iconDrawable) {
        Drawable drawableMutate;
        ArrayList arrayList = new ArrayList();
        if (strokeColor != null) {
            iconDrawable.mutate().setTint(strokeColor.intValue());
        }
        Drawable drawableM29095b = C6936a.m29095b(context, C12207m3.f44729e);
        if (fillColor != null && drawableM29095b != null && (drawableMutate = drawableM29095b.mutate()) != null) {
            drawableMutate.setTint(fillColor.intValue());
        }
        if (drawableM29095b != null) {
            arrayList.add(drawableM29095b);
        }
        arrayList.add(iconDrawable);
        return new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0]));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    @NotNull
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public C12935j0<C0882f> mo4231t(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C0882f c0882fM5334c = C0882f.m5334c(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(c0882fM5334c, "inflate(...)");
        C12935j0<C0882f> c12935j0 = new C12935j0<>(c0882fM5334c);
        InterfaceC10880a interfaceC10880aM49521N = c12935j0.m49521N();
        Intrinsics.checkNotNullExpressionValue(interfaceC10880aM49521N, "<get-binding>(...)");
        m47589D((C0882f) interfaceC10880aM49521N);
        return c12935j0;
    }

    /* JADX INFO: renamed from: I */
    public final void m47593I(boolean z10) {
        if (this.isEnabled == z10) {
            return;
        }
        this.isEnabled = z10;
        m4221j();
    }

    /* JADX INFO: renamed from: J */
    public final void m47594J(C0882f binding, Drawable drawableRes) {
        Integer governmentIdIconFillColor;
        Integer governmentIdIconStrokeColor;
        StepStyles.GovernmentIdStepStyle governmentIdStepStyle = this.styles;
        Integer numValueOf = null;
        Integer numValueOf2 = (governmentIdStepStyle == null || (governmentIdIconStrokeColor = governmentIdStepStyle.getGovernmentIdIconStrokeColor()) == null) ? null : Integer.valueOf(governmentIdIconStrokeColor.intValue());
        StepStyles.GovernmentIdStepStyle governmentIdStepStyle2 = this.styles;
        if (governmentIdStepStyle2 != null && (governmentIdIconFillColor = governmentIdStepStyle2.getGovernmentIdIconFillColor()) != null) {
            numValueOf = Integer.valueOf(governmentIdIconFillColor.intValue());
        }
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableMutate = m47591F(context, numValueOf2, numValueOf, drawableRes).mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        binding.f4125c.setImageDrawable(drawableMutate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: e */
    public int mo4216e() {
        return this.data.size();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: r */
    public void mo4229r(@NotNull RecyclerView.AbstractC0760g0 holder, int position) {
        RemoteImage iconPassport;
        int i10;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final EnabledIdClass enabledIdClass = this.data.get(position);
        C0882f c0882f = (C0882f) C12937k0.m49523a(holder);
        c0882f.f4127e.setText(enabledIdClass.getName());
        EnumC12182h3 icon = enabledIdClass.getIcon();
        int[] iArr = a.f45206a;
        int i11 = iArr[icon.ordinal()];
        if (i11 == 1) {
            NextStep.GovernmentId.AssetConfig.SelectPage selectPage = this.assetConfig;
            if (selectPage != null) {
                iconPassport = selectPage.getIconPassport();
            } else {
                iconPassport = null;
            }
        } else if (i11 == 2) {
            NextStep.GovernmentId.AssetConfig.SelectPage selectPage2 = this.assetConfig;
            if (selectPage2 != null) {
                iconPassport = selectPage2.getIconGovernmentId();
            } else {
                iconPassport = null;
            }
        } else if (i11 == 3) {
            NextStep.GovernmentId.AssetConfig.SelectPage selectPage3 = this.assetConfig;
            if (selectPage3 != null) {
                iconPassport = selectPage3.getIconDriversLicense();
            } else {
                iconPassport = null;
            }
        } else {
            if (i11 != 4) {
                throw new C13944l();
            }
            NextStep.GovernmentId.AssetConfig.SelectPage selectPage4 = this.assetConfig;
            if (selectPage4 == null || (iconPassport = selectPage4.getIconNationalId()) == null) {
                NextStep.GovernmentId.AssetConfig.SelectPage selectPage5 = this.assetConfig;
                if (selectPage5 != null) {
                    iconPassport = selectPage5.getIconGovernmentId();
                } else {
                    iconPassport = null;
                }
            }
        }
        Object tag = c0882f.f4126d.getTag(C12212n3.f44828m0);
        View view = tag instanceof View ? (View) tag : null;
        if (view != null) {
            c0882f.f4126d.removeView(view);
        }
        if (!this.useIcons || this.iconStyle == InquiryTheme.c.None) {
            c0882f.f4126d.setVisibility(8);
            TextView label = c0882f.f4127e;
            Intrinsics.checkNotNullExpressionValue(label, "label");
            label.setPaddingRelative(0, label.getPaddingTop(), label.getPaddingEnd(), label.getPaddingBottom());
        } else if (iconPassport != null) {
            ConstraintLayout iconContainer = c0882f.f4126d;
            Intrinsics.checkNotNullExpressionValue(iconContainer, "iconContainer");
            c0882f.f4126d.setTag(C12212n3.f44828m0, C0933c.m5438e(iconPassport, iconContainer, true));
            c0882f.f4125c.setVisibility(8);
            TextView label2 = c0882f.f4127e;
            Intrinsics.checkNotNullExpressionValue(label2, "label");
            label2.setPaddingRelative((int) C12934j.m49514a(8.0d), label2.getPaddingTop(), label2.getPaddingEnd(), label2.getPaddingBottom());
        } else {
            c0882f.f4125c.setVisibility(0);
            if (this.cachedImages.get(Integer.valueOf(position)) != null) {
                c0882f.f4125c.setImageDrawable(this.cachedImages.get(Integer.valueOf(position)));
            } else {
                int i12 = iArr[enabledIdClass.getIcon().ordinal()];
                if (i12 == 1) {
                    i10 = C12207m3.f44735k;
                } else if (i12 == 2) {
                    i10 = C12207m3.f44728d;
                } else if (i12 == 3) {
                    i10 = C12207m3.f44732h;
                } else {
                    if (i12 != 4) {
                        throw new C13944l();
                    }
                    i10 = C12207m3.f44733i;
                }
                Drawable drawableM29095b = C6936a.m29095b(c0882f.getRoot().getContext(), i10);
                if (drawableM29095b != null) {
                    m47594J(c0882f, drawableM29095b);
                    this.cachedImages.put(Integer.valueOf(position), c0882f.f4125c.getDrawable());
                }
            }
            TextView label3 = c0882f.f4127e;
            Intrinsics.checkNotNullExpressionValue(label3, "label");
            label3.setPaddingRelative((int) C12934j.m49514a(8.0d), label3.getPaddingTop(), label3.getPaddingEnd(), label3.getPaddingBottom());
        }
        ClickableConstraintLayout root = c0882f.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C8365a.m34049a(root, C6910g.f27256a);
        c0882f.getRoot().setOnClickListener(new View.OnClickListener() { // from class: vo.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C12268z.m47588G(this.f45001a, enabledIdClass, view2);
            }
        });
        c0882f.getRoot().setEnabled(this.isEnabled);
    }
}
