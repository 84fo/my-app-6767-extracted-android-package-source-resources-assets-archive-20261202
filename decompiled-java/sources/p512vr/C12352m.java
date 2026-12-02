package p512vr;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0789d;
import androidx.recyclerview.widget.C0792g;
import androidx.recyclerview.widget.RecyclerView;
import as.C0933c;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.InputSelectBoxComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p397qr.Option;
import p438s5.InterfaceC10880a;
import p487ur.C11895r;
import p571xq.C12935j0;
import p571xq.C12937k0;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: vr.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001MB[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0010¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R.\u0010<\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u0001048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010A\u001a\n >*\u0004\u0018\u00010=0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010I\u001a\u0010\u0012\f\u0012\n >*\u0004\u0018\u00010\u00060\u00060F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006N"}, m29992d2 = {"Lvr/m;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "Lqr/l4;", "options", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/InputSelectBoxComponentStyle;", "styles", BuildConfig.FLAVOR, "canSelectMultipleValues", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "leadingImageTemplate", "initialSelectedOptions", "Lkotlin/Function1;", BuildConfig.FLAVOR, "onClick", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/InputSelectBoxComponentStyle;ZLcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", BuildConfig.FLAVOR, "viewType", "t", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "e", "()I", "holder", "position", "r", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "K", "()V", "Lur/r;", "binding", "option", "E", "(Lur/r;Lqr/l4;)V", "I", "(I)V", "d", "Ljava/util/List;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/InputSelectBoxComponentStyle;", "f", "Z", "g", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "h", "Lkotlin/jvm/functions/Function1;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", BuildConfig.FLAVOR, "value", "i", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "J", "(Ljava/lang/String;)V", "query", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "j", "Landroid/view/LayoutInflater;", "inflater", BuildConfig.FLAVOR, "k", "Ljava/util/Set;", "_selectedValues", "Landroidx/recyclerview/widget/d;", "l", "Landroidx/recyclerview/widget/d;", "asyncListDiffer", "F", "()Ljava/util/List;", "selectedOptions", "a", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12352m extends RecyclerView.AbstractC0761h<RecyclerView.AbstractC0760g0> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Option> options;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final InputSelectBoxComponentStyle styles;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean canSelectMultipleValues;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final RemoteImage leadingImageTemplate;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<Option, Unit> onClick;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String query;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final LayoutInflater inflater;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Set<Option> _selectedValues;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C0789d<Option> asyncListDiffer;

    /* JADX INFO: renamed from: vr.m$a */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m29992d2 = {"Lvr/m$a;", "Landroidx/recyclerview/widget/g$f;", "Lqr/l4;", "<init>", "()V", "oldItem", "newItem", BuildConfig.FLAVOR, "e", "(Lqr/l4;Lqr/l4;)Z", "d", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends C0792g.f<Option> {
        @Override // androidx.recyclerview.widget.C0792g.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo4678a(@NotNull Option oldItem, @NotNull Option newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.m30301c(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.C0792g.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo4679b(@NotNull Option oldItem, @NotNull Option newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.m30301c(oldItem, newItem);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12352m(@NotNull Context context, @NotNull List<Option> options, @Nullable InputSelectBoxComponentStyle inputSelectBoxComponentStyle, boolean z10, @Nullable RemoteImage remoteImage, @NotNull List<Option> initialSelectedOptions, @NotNull Function1<? super Option, Unit> onClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(initialSelectedOptions, "initialSelectedOptions");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.options = options;
        this.styles = inputSelectBoxComponentStyle;
        this.canSelectMultipleValues = z10;
        this.leadingImageTemplate = remoteImage;
        this.onClick = onClick;
        this.inflater = LayoutInflater.from(context);
        this.asyncListDiffer = new C0789d<>(this, new a());
        List<Option> list = options;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Option) it.next()).getValue());
        }
        Set setQ0 = CollectionsKt.m30018Q0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : initialSelectedOptions) {
            if (setQ0.contains(((Option) obj).getValue())) {
                arrayList2.add(obj);
            }
        }
        this._selectedValues = CollectionsKt.m30017P0(arrayList2);
        m47779K();
    }

    /* JADX INFO: renamed from: G */
    public static final void m47773G(C12352m c12352m, RecyclerView.AbstractC0760g0 abstractC0760g0, View view) {
        c12352m.m47777I(abstractC0760g0.m4194k());
    }

    /* JADX INFO: renamed from: H */
    public static final void m47774H(C12352m c12352m, RecyclerView.AbstractC0760g0 abstractC0760g0, View view) {
        c12352m.m47777I(abstractC0760g0.m4194k());
    }

    /* JADX INFO: renamed from: E */
    public final void m47775E(C11895r binding, Option option) {
        binding.f43617d.removeAllViews();
        RemoteImage remoteImage = this.leadingImageTemplate;
        String leadingImageUrl = option.getLeadingImageUrl();
        if (remoteImage == null || leadingImageUrl == null || StringsKt.m30512p0(leadingImageUrl)) {
            binding.f43617d.setVisibility(8);
            return;
        }
        binding.f43617d.setVisibility(0);
        RemoteImage remoteImageM5442i = C0933c.m5442i(remoteImage, leadingImageUrl);
        ConstraintLayout leadingImageContainer = binding.f43617d;
        Intrinsics.checkNotNullExpressionValue(leadingImageContainer, "leadingImageContainer");
        C0933c.m5438e(remoteImageM5442i, leadingImageContainer, true);
    }

    @NotNull
    /* JADX INFO: renamed from: F */
    public final List<Option> m47776F() {
        return CollectionsKt.m30014M0(this._selectedValues);
    }

    /* JADX INFO: renamed from: I */
    public final void m47777I(int position) {
        if (!this.canSelectMultipleValues) {
            this._selectedValues.clear();
        }
        Option option = this.asyncListDiffer.m4607a().get(position);
        if (this._selectedValues.contains(option)) {
            this._selectedValues.remove(option);
        } else {
            Set<Option> set = this._selectedValues;
            Intrinsics.checkNotNull(option);
            set.add(option);
        }
        m4222k(position);
        Function1<Option, Unit> function1 = this.onClick;
        Intrinsics.checkNotNull(option);
        function1.invoke(option);
    }

    /* JADX INFO: renamed from: J */
    public final void m47778J(@Nullable String str) {
        this.query = str;
        m47779K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: K */
    public final void m47779K() {
        Collection arrayList;
        String str = this.query;
        if (str == null || StringsKt.m30512p0(str)) {
            arrayList = this.options;
        } else {
            List<Option> list = this.options;
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (StringsKt.m30478Y(((Option) obj).getText(), str, true)) {
                    arrayList.add(obj);
                }
            }
        }
        this.asyncListDiffer.m4610d(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: e */
    public int mo4216e() {
        return this.asyncListDiffer.m4607a().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: r */
    public void mo4229r(@NotNull final RecyclerView.AbstractC0760g0 holder, int position) {
        Integer focusedBackgroundColorValue;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Option option = this.asyncListDiffer.m4607a().get(position);
        C11895r c11895r = (C11895r) C12937k0.m49523a(holder);
        c11895r.f43616c.setText(option.getText());
        Intrinsics.checkNotNull(option);
        m47775E(c11895r, option);
        c11895r.getRoot().setOnClickListener(new View.OnClickListener() { // from class: vr.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12352m.m47773G(this.f45482a, holder, view);
            }
        });
        c11895r.f43615b.setOnClickListener(new View.OnClickListener() { // from class: vr.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12352m.m47774H(this.f45484a, holder, view);
            }
        });
        boolean zContains = this._selectedValues.contains(option);
        c11895r.f43615b.setChecked(zContains);
        InputSelectBoxComponentStyle inputSelectBoxComponentStyle = this.styles;
        if (inputSelectBoxComponentStyle == null || (focusedBackgroundColorValue = inputSelectBoxComponentStyle.getFocusedBackgroundColorValue()) == null) {
            return;
        }
        int iIntValue = focusedBackgroundColorValue.intValue();
        if (this.canSelectMultipleValues) {
            return;
        }
        if (zContains) {
            c11895r.getRoot().setBackgroundColor(iIntValue);
            return;
        }
        TypedValue typedValue = new TypedValue();
        c11895r.getRoot().getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        c11895r.getRoot().setBackgroundResource(typedValue.resourceId);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    @NotNull
    /* JADX INFO: renamed from: t */
    public RecyclerView.AbstractC0760g0 mo4231t(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C11895r c11895rM46039c = C11895r.m46039c(this.inflater, parent, false);
        Intrinsics.checkNotNullExpressionValue(c11895rM46039c, "inflate(...)");
        C12935j0 c12935j0 = new C12935j0(c11895rM46039c);
        InterfaceC10880a interfaceC10880aM49521N = c12935j0.m49521N();
        Intrinsics.checkNotNullExpressionValue(interfaceC10880aM49521N, "<get-binding>(...)");
        C11895r c11895r = (C11895r) interfaceC10880aM49521N;
        InputSelectBoxComponentStyle inputSelectBoxComponentStyle = this.styles;
        if (inputSelectBoxComponentStyle != null) {
            TextView label = c11895r.f43616c;
            Intrinsics.checkNotNullExpressionValue(label, "label");
            C13381h0.m51043l(label, inputSelectBoxComponentStyle.getTextBasedStyle(), null, 2, null);
        }
        if (!this.canSelectMultipleValues) {
            c11895r.f43615b.setVisibility(8);
            return c12935j0;
        }
        c11895r.f43615b.setVisibility(0);
        c11895r.f43615b.setButtonTintList(ColorStateList.valueOf(c11895r.f43616c.getCurrentTextColor()));
        return c12935j0;
    }
}
