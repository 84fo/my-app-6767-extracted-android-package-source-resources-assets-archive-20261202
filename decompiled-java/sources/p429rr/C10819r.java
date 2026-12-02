package p429rr;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.C1393e;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.HelpBottomSheetComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextViewStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p369pu.InterfaceC10125n;
import p571xq.C12924e;
import p603yr.C13378g;
import p603yr.C13381h0;
import p603yr.EnumC13375e0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rr.r */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m29992d2 = {"Lrr/r;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/HelpBottomSheetComponentStyle;", "helpBottomSheetComponentStyle", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/HelpBottomSheetComponentStyle;)V", BuildConfig.FLAVOR, "Lrr/s;", "tips", BuildConfig.FLAVOR, "G", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", BuildConfig.FLAVOR, "viewType", "t", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "r", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "e", "()I", "Lxq/e;", "d", "Lxq/e;", "adapterHelper", "a", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10819r extends RecyclerView.AbstractC0761h<RecyclerView.AbstractC0760g0> {

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final String[] f40027f = {"#02099C", "#030A9C", "#020A9B", "#02089B"};

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final String[] f40028g = {"#D3D5FF", "#D4D6FF", "#D3D6FF", "#D2D4FF", "#7379FC"};

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final String[] f40029h = {"#7379FD"};

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C12924e<HelpPagerItem> adapterHelper;

    /* JADX INFO: renamed from: rr.r$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C1393e> {

        /* JADX INFO: renamed from: a */
        public static final b f40031a = new b();

        public b() {
            super(3, C1393e.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2NavigationTroubleshootingTipsPageItemBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C1393e m42535d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C1393e.m7617c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C1393e invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m42535d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public C10819r(@Nullable final HelpBottomSheetComponentStyle helpBottomSheetComponentStyle) {
        C12924e<HelpPagerItem> c12924e = new C12924e<>(new Function2() { // from class: rr.p
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C10819r.m42532E((HelpPagerItem) obj, (HelpPagerItem) obj2));
            }
        }, null, null, 6, null);
        c12924e.m49471j(C7252d0.m30323b(HelpPagerItem.class), C7252d0.m30323b(C1393e.class), b.f40031a, new InterfaceC10125n() { // from class: rr.q
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C10819r.m42533F(helpBottomSheetComponentStyle, (HelpPagerItem) obj, (C1393e) obj2, (RecyclerView.AbstractC0760g0) obj3);
            }
        }, null);
        this.adapterHelper = c12924e;
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m42532E(HelpPagerItem old, HelpPagerItem helpPagerItem) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(helpPagerItem, "new");
        return Intrinsics.m30301c(old.getDescription(), helpPagerItem.getDescription()) && Intrinsics.m30301c(old.getLocalAsset(), helpPagerItem.getLocalAsset());
    }

    /* JADX INFO: renamed from: F */
    public static final Unit m42533F(HelpBottomSheetComponentStyle helpBottomSheetComponentStyle, HelpPagerItem item, C1393e viewBinding, RecyclerView.AbstractC0760g0 viewHolder) {
        TextViewStyle helpTextviewStyle;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewBinding.f5899b.setText(item.getDescription());
        if (helpBottomSheetComponentStyle != null && (helpTextviewStyle = helpBottomSheetComponentStyle.getHelpTextviewStyle()) != null) {
            TextView description = viewBinding.f5899b;
            Intrinsics.checkNotNullExpressionValue(description, "description");
            C13381h0.m51042k(description, helpTextviewStyle, C7221p0.m30227c(EnumC13375e0.Margin));
        }
        Integer localAsset = item.getLocalAsset();
        if (localAsset != null) {
            int iIntValue = localAsset.intValue();
            ThemeableLottieAnimationView themeableLottieAnimationView = viewBinding.f5900c;
            themeableLottieAnimationView.setAnimation(iIntValue);
            if (helpBottomSheetComponentStyle != null) {
                Intrinsics.checkNotNull(themeableLottieAnimationView);
                C13378g.m51031m(themeableLottieAnimationView, helpBottomSheetComponentStyle.getStrokeColorValue(), helpBottomSheetComponentStyle.getFillColorValue(), null, helpBottomSheetComponentStyle.getBackgroundColorValue(), f40027f, f40028g, null, f40029h, 68, null);
            }
            themeableLottieAnimationView.m9154v();
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G */
    public final void m42534G(@NotNull List<HelpPagerItem> tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        C12924e.m49469t(this.adapterHelper, tips, this, null, 4, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: e */
    public int mo4216e() {
        return this.adapterHelper.m49472m();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: r */
    public void mo4229r(@NotNull RecyclerView.AbstractC0760g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.adapterHelper.m49476q(holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    @NotNull
    /* JADX INFO: renamed from: t */
    public RecyclerView.AbstractC0760g0 mo4231t(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.adapterHelper.m49477r(parent, viewType);
    }
}
