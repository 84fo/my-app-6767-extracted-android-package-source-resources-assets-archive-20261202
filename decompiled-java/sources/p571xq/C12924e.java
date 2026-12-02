package p571xq;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0788c;
import androidx.recyclerview.widget.C0789d;
import androidx.recyclerview.widget.C0792g;
import androidx.recyclerview.widget.RecyclerView;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p369pu.InterfaceC10125n;
import p438s5.InterfaceC10880a;
import p551x4.InterfaceC12791b;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xq.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u00013B[\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0093\u0001\u0010\u0019\u001a\u00020\u0015\"\b\b\u0001\u0010\n*\u00028\u0000\"\b\b\u0002\u0010\f*\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\r2\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00102\u001e\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00102\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b$\u0010%J9\u0010,\u001a\u00020\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b/\u00100R&\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R(\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u001c\u0010)\u001a\b\u0012\u0002\b\u0003\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\"\u0010;\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00018\u00008\u0000078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000.0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R*\u0010C\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000.0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR&\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000.0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000&8F¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0011\u0010O\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006P"}, m29992d2 = {"Lxq/e;", BuildConfig.FLAVOR, "T", "Lkotlin/Function2;", BuildConfig.FLAVOR, "areItemsTheSame", "areContentsTheSame", "getChangePayload", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "R", "Ls5/a;", "VB", "Lxu/c;", "clazz", "viewBindingClass", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "inflateFn", "Landroidx/recyclerview/widget/RecyclerView$g0;", BuildConfig.FLAVOR, "bindViewHolder", "Lkotlin/Function1;", "onViewCreated", "j", "(Lxu/c;Lxu/c;Lpu/n;Lpu/n;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "position", "o", "(I)I", "parent", "viewType", "r", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "q", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", BuildConfig.FLAVOR, "newItems", "Landroidx/recyclerview/widget/RecyclerView$h;", "adapter", "Lkotlin/Function0;", "cb", "s", "(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView$h;Lkotlin/jvm/functions/Function0;)V", "Lxq/e$b;", "n", "(I)Lxq/e$b;", "a", "Lkotlin/jvm/functions/Function2;", "b", "c", "d", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/d;", "kotlin.jvm.PlatformType", "e", "Landroidx/recyclerview/widget/d;", "differ", BuildConfig.FLAVOR, "f", "Ljava/util/List;", "itemInfos", BuildConfig.FLAVOR, "g", "Ljava/util/Map;", "itemInfoByItemType", "h", "itemInfoByViewType", "Lxq/n0;", "i", "Lxq/n0;", "viewTypeGenerator", "p", "()Ljava/util/List;", "items", "m", "()I", "itemCount", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12924e<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, T, Boolean> areItemsTheSame;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, T, Boolean> areContentsTheSame;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, T, Object> getChangePayload;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public RecyclerView.AbstractC0761h<?> adapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0789d<T> differ;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<ItemInfo<T>> itemInfos;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC12969c<?>, ItemInfo<T>> itemInfoByItemType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, ItemInfo<T>> itemInfoByViewType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C12943n0 viewTypeGenerator;

    /* JADX INFO: renamed from: xq.e$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final a f47457a = new a();

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(T old, T t8) {
            Intrinsics.checkNotNullParameter(old, "old");
            Intrinsics.checkNotNullParameter(t8, "new");
            return null;
        }
    }

    /* JADX INFO: renamed from: xq.e$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002Bu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\b\u0012\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\b\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0018R\u001f\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R/\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R/\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b\u001c\u0010%R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(¨\u0006)"}, m29992d2 = {"Lxq/e$b;", "T", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "viewType", "Lxu/c;", "Ls5/a;", "viewBindingClass", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", BuildConfig.FLAVOR, "inflateFn", "Landroidx/recyclerview/widget/RecyclerView$g0;", BuildConfig.FLAVOR, "bindViewHolder", "Lkotlin/Function1;", "onViewCreated", "<init>", "(ILxu/c;Lpu/n;Lpu/n;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "d", "b", "Lxu/c;", "getViewBindingClass", "()Lxu/c;", "c", "Lpu/n;", "()Lpu/n;", "e", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class ItemInfo<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int viewType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC12969c<? extends InterfaceC10880a> viewBindingClass;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, InterfaceC10880a> inflateFn;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC10125n<T, InterfaceC10880a, RecyclerView.AbstractC0760g0, Unit> bindViewHolder;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final Function1<InterfaceC10880a, Unit> onViewCreated;

        /* JADX WARN: Multi-variable type inference failed */
        public ItemInfo(int i10, @NotNull InterfaceC12969c<? extends InterfaceC10880a> viewBindingClass, @NotNull InterfaceC10125n<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends InterfaceC10880a> inflateFn, @NotNull InterfaceC10125n<? super T, ? super InterfaceC10880a, ? super RecyclerView.AbstractC0760g0, Unit> bindViewHolder, @Nullable Function1<? super InterfaceC10880a, Unit> function1) {
            Intrinsics.checkNotNullParameter(viewBindingClass, "viewBindingClass");
            Intrinsics.checkNotNullParameter(inflateFn, "inflateFn");
            Intrinsics.checkNotNullParameter(bindViewHolder, "bindViewHolder");
            this.viewType = i10;
            this.viewBindingClass = viewBindingClass;
            this.inflateFn = inflateFn;
            this.bindViewHolder = bindViewHolder;
            this.onViewCreated = function1;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC10125n<T, InterfaceC10880a, RecyclerView.AbstractC0760g0, Unit> m49480a() {
            return this.bindViewHolder;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, InterfaceC10880a> m49481b() {
            return this.inflateFn;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final Function1<InterfaceC10880a, Unit> m49482c() {
            return this.onViewCreated;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getViewType() {
            return this.viewType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemInfo)) {
                return false;
            }
            ItemInfo itemInfo = (ItemInfo) other;
            return this.viewType == itemInfo.viewType && Intrinsics.m30301c(this.viewBindingClass, itemInfo.viewBindingClass) && Intrinsics.m30301c(this.inflateFn, itemInfo.inflateFn) && Intrinsics.m30301c(this.bindViewHolder, itemInfo.bindViewHolder) && Intrinsics.m30301c(this.onViewCreated, itemInfo.onViewCreated);
        }

        public int hashCode() {
            int iHashCode = ((((((Integer.hashCode(this.viewType) * 31) + this.viewBindingClass.hashCode()) * 31) + this.inflateFn.hashCode()) * 31) + this.bindViewHolder.hashCode()) * 31;
            Function1<InterfaceC10880a, Unit> function1 = this.onViewCreated;
            return iHashCode + (function1 == null ? 0 : function1.hashCode());
        }

        @NotNull
        public String toString() {
            return "ItemInfo(viewType=" + this.viewType + ", viewBindingClass=" + this.viewBindingClass + ", inflateFn=" + this.inflateFn + ", bindViewHolder=" + this.bindViewHolder + ", onViewCreated=" + this.onViewCreated + ")";
        }
    }

    /* JADX INFO: renamed from: xq.e$c */
    @Metadata(m29991d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J)\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"xq/e$c", "Lx4/b;", BuildConfig.FLAVOR, "position", "count", BuildConfig.FLAVOR, "a", "(II)V", "b", "fromPosition", "toPosition", "d", BuildConfig.FLAVOR, "payload", "c", "(IILjava/lang/Object;)V", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC12791b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12924e<T> f47463a;

        public c(C12924e<T> c12924e) {
            this.f47463a = c12924e;
        }

        @Override // p551x4.InterfaceC12791b
        /* JADX INFO: renamed from: a */
        public void mo4599a(int position, int count) {
            RecyclerView.AbstractC0761h abstractC0761h = this.f47463a.adapter;
            if (abstractC0761h != null) {
                abstractC0761h.m4226o(position, count);
            }
        }

        @Override // p551x4.InterfaceC12791b
        /* JADX INFO: renamed from: b */
        public void mo4600b(int position, int count) {
            RecyclerView.AbstractC0761h abstractC0761h = this.f47463a.adapter;
            if (abstractC0761h != null) {
                abstractC0761h.m4227p(position, count);
            }
        }

        @Override // p551x4.InterfaceC12791b
        /* JADX INFO: renamed from: c */
        public void mo4601c(int position, int count, Object payload) {
            RecyclerView.AbstractC0761h abstractC0761h = this.f47463a.adapter;
            if (abstractC0761h != null) {
                abstractC0761h.m4225n(position, count, payload);
            }
        }

        @Override // p551x4.InterfaceC12791b
        /* JADX INFO: renamed from: d */
        public void mo4602d(int fromPosition, int toPosition) {
            RecyclerView.AbstractC0761h abstractC0761h = this.f47463a.adapter;
            if (abstractC0761h != null) {
                abstractC0761h.m4224m(fromPosition, toPosition);
            }
        }
    }

    /* JADX INFO: renamed from: xq.e$d */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"xq/e$d", "Landroidx/recyclerview/widget/g$f;", "oldItem", "newItem", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "a", BuildConfig.FLAVOR, "c", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d extends C0792g.f<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12924e<T> f47464a;

        public d(C12924e<T> c12924e) {
            this.f47464a = c12924e;
        }

        @Override // androidx.recyclerview.widget.C0792g.f
        /* JADX INFO: renamed from: a */
        public boolean mo4678a(T oldItem, T newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return ((Boolean) this.f47464a.areContentsTheSame.invoke(oldItem, newItem)).booleanValue();
        }

        @Override // androidx.recyclerview.widget.C0792g.f
        /* JADX INFO: renamed from: b */
        public boolean mo4679b(T oldItem, T newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return ((Boolean) this.f47464a.areItemsTheSame.invoke(oldItem, newItem)).booleanValue();
        }

        @Override // androidx.recyclerview.widget.C0792g.f
        /* JADX INFO: renamed from: c */
        public Object mo4680c(T oldItem, T newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return this.f47464a.getChangePayload.invoke(oldItem, newItem);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12924e(@NotNull Function2<? super T, ? super T, Boolean> areItemsTheSame, @NotNull Function2<? super T, ? super T, Boolean> areContentsTheSame, @NotNull Function2<? super T, ? super T, ? extends Object> getChangePayload) {
        Intrinsics.checkNotNullParameter(areItemsTheSame, "areItemsTheSame");
        Intrinsics.checkNotNullParameter(areContentsTheSame, "areContentsTheSame");
        Intrinsics.checkNotNullParameter(getChangePayload, "getChangePayload");
        this.areItemsTheSame = areItemsTheSame;
        this.areContentsTheSame = areContentsTheSame;
        this.getChangePayload = getChangePayload;
        this.differ = new C0789d<>(new c(this), new C0788c.a(new d(this)).m4606a());
        this.itemInfos = new ArrayList();
        this.itemInfoByItemType = new LinkedHashMap();
        this.itemInfoByViewType = new LinkedHashMap();
        this.viewTypeGenerator = C12945o0.f47482a.m49546a();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m49462e(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.m30301c(oldItem, newItem);
    }

    /* JADX INFO: renamed from: k */
    public static final Unit m49467k(InterfaceC10125n interfaceC10125n, Object item, InterfaceC10880a b, RecyclerView.AbstractC0760g0 h10) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(h10, "h");
        interfaceC10125n.invoke(item, b, h10);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l */
    public static final <VB extends InterfaceC10880a> Unit m49468l(Function1<? super VB, Unit> function1, InterfaceC10880a interfaceC10880a) {
        Intrinsics.m30302d(interfaceC10880a, "null cannot be cast to non-null type VB of com.withpersona.sdk2.inquiry.shared.AdapterHelper.addItemTypeInternal");
        function1.invoke(interfaceC10880a);
        return Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m49469t(C12924e c12924e, List list, RecyclerView.AbstractC0761h abstractC0761h, Function0 function0, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function0 = null;
        }
        c12924e.m49478s(list, abstractC0761h, function0);
    }

    /* JADX INFO: renamed from: u */
    public static final void m49470u(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: j */
    public final <R extends T, VB extends InterfaceC10880a> void m49471j(@NotNull InterfaceC12969c<?> clazz, @NotNull InterfaceC12969c<VB> viewBindingClass, @NotNull InterfaceC10125n<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends InterfaceC10880a> inflateFn, @NotNull final InterfaceC10125n<? super R, ? super VB, ? super RecyclerView.AbstractC0760g0, Unit> bindViewHolder, @Nullable final Function1<? super VB, Unit> onViewCreated) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(viewBindingClass, "viewBindingClass");
        Intrinsics.checkNotNullParameter(inflateFn, "inflateFn");
        Intrinsics.checkNotNullParameter(bindViewHolder, "bindViewHolder");
        if (this.itemInfoByItemType.get(clazz) == null) {
            ItemInfo<T> itemInfo = new ItemInfo<>(this.viewTypeGenerator.m49545a(), viewBindingClass, inflateFn, new InterfaceC10125n() { // from class: xq.a
                @Override // p369pu.InterfaceC10125n
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C12924e.m49467k(bindViewHolder, obj, (InterfaceC10880a) obj2, (RecyclerView.AbstractC0760g0) obj3);
                }
            }, onViewCreated != null ? new Function1() { // from class: xq.b
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12924e.m49468l(onViewCreated, (InterfaceC10880a) obj);
                }
            } : null);
            this.itemInfos.add(itemInfo);
            this.itemInfoByItemType.put(clazz, itemInfo);
            this.itemInfoByViewType.put(Integer.valueOf(itemInfo.getViewType()), itemInfo);
            return;
        }
        throw new IllegalArgumentException(("Item type " + clazz + " has already been added.").toString());
    }

    /* JADX INFO: renamed from: m */
    public final int m49472m() {
        return this.differ.m4607a().size();
    }

    /* JADX INFO: renamed from: n */
    public final ItemInfo<T> m49473n(int position) {
        T t8 = m49475p().get(position);
        ItemInfo<T> itemInfo = this.itemInfoByItemType.get(C7252d0.m30323b(t8.getClass()));
        if (itemInfo != null) {
            return itemInfo;
        }
        throw new IllegalArgumentException(("No item info for type '" + t8.getClass() + "'. Ensure this type is added.").toString());
    }

    /* JADX INFO: renamed from: o */
    public final int m49474o(int position) {
        return m49473n(position).getViewType();
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public final List<T> m49475p() {
        List<T> listM4607a = this.differ.m4607a();
        Intrinsics.checkNotNullExpressionValue(listM4607a, "getCurrentList(...)");
        return listM4607a;
    }

    /* JADX INFO: renamed from: q */
    public final void m49476q(@NotNull RecyclerView.AbstractC0760g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ItemInfo<T> itemInfoM49473n = m49473n(position);
        itemInfoM49473n.m49480a().invoke(m49475p().get(position), C12937k0.m49523a(holder), holder);
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public final RecyclerView.AbstractC0760g0 m49477r(@NotNull ViewGroup parent, int viewType) {
        ItemInfo<T> itemInfo;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.itemInfos.size() == 1) {
            itemInfo = (ItemInfo) CollectionsKt.m30033d0(this.itemInfos);
        } else {
            ItemInfo<T> itemInfo2 = this.itemInfoByViewType.get(Integer.valueOf(viewType));
            if (itemInfo2 == null) {
                throw new IllegalArgumentException(("No item for layout id '" + viewType + "'. Ensure this item is added. Maybe you forgot 'override fun getItemViewType(position: Int): Int = ...'?").toString());
            }
            itemInfo = itemInfo2;
        }
        InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, InterfaceC10880a> interfaceC10125nM49481b = itemInfo.m49481b();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        C12935j0 c12935j0 = new C12935j0(interfaceC10125nM49481b.invoke(layoutInflaterFrom, parent, Boolean.FALSE));
        Function1<InterfaceC10880a, Unit> function1M49482c = itemInfo.m49482c();
        if (function1M49482c != null) {
            function1M49482c.invoke(c12935j0.m49521N());
        }
        return c12935j0;
    }

    /* JADX INFO: renamed from: s */
    public final void m49478s(@NotNull List<? extends T> newItems, @NotNull RecyclerView.AbstractC0761h<?> adapter, @Nullable final Function0<Unit> cb2) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
        this.differ.m4611e(newItems, cb2 != null ? new Runnable() { // from class: xq.d
            @Override // java.lang.Runnable
            public final void run() {
                C12924e.m49470u(cb2);
            }
        } : null);
    }

    public /* synthetic */ C12924e(Function2 function2, Function2 function3, Function2 function4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i10 & 2) != 0 ? new Function2() { // from class: xq.c
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C12924e.m49462e(obj, obj2));
            }
        } : function3, (i10 & 4) != 0 ? a.f47457a : function4);
    }
}
