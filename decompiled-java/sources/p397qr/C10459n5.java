package p397qr;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0320c;
import bs.C1398b;
import bs.InterfaceC1397a;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p346or.ComponentView;
import p638kotlin.Metadata;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.n5 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aa\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aW\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Landroid/view/ViewGroup;", "root", "Landroidx/constraintlayout/widget/c;", "constraintSet", BuildConfig.FLAVOR, "Lor/a;", "componentViews", BuildConfig.FLAVOR, "childrenIds", BuildConfig.FLAVOR, "childSizes", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;", "alignment", "justify", "gap", BuildConfig.FLAVOR, "a", "(Landroid/view/ViewGroup;Landroidx/constraintlayout/widget/c;Ljava/util/List;Ljava/util/List;[ILcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;I)V", "b", "(Landroid/view/ViewGroup;Landroidx/constraintlayout/widget/c;Ljava/util/List;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;I)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10459n5 {

    /* JADX INFO: renamed from: qr.n5$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39281a;

        static {
            int[] iArr = new int[StyleElements.PositionType.values().length];
            try {
                iArr[StyleElements.PositionType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleElements.PositionType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleElements.PositionType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39281a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m41637a(@NotNull ViewGroup viewGroup, @NotNull C0320c constraintSet, @NotNull List<ComponentView> componentViews, @NotNull List<Integer> childrenIds, @Nullable int[] iArr, @Nullable StyleElements.PositionType positionType, @Nullable StyleElements.PositionType positionType2, int i10) {
        Integer num;
        int i11;
        Integer numM30168N;
        Object next;
        Object next2;
        List<InterfaceC1397a> listMo17819i;
        ViewGroup root = viewGroup;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(constraintSet, "constraintSet");
        Intrinsics.checkNotNullParameter(componentViews, "componentViews");
        Intrinsics.checkNotNullParameter(childrenIds, "childrenIds");
        double dM30187g0 = iArr != null ? C7214m.m30187g0(iArr) : 0.0d;
        ArrayList arrayList = new ArrayList();
        List<Integer> list = childrenIds;
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C7220p.m30224t();
            }
            int iIntValue = ((Number) obj).intValue();
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1398b c1398b = new C1398b(context);
            c1398b.setId(View.generateViewId());
            c1398b.setSaveEnabled(false);
            if (i12 != C7220p.m30217m(childrenIds)) {
                Iterator<T> it = componentViews.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (((ComponentView) next2).m39123d().getId() != iIntValue);
                ComponentView componentView = (ComponentView) next2;
                InterfaceC10529x5 interfaceC10529x5M39122c = componentView != null ? componentView.m39122c() : null;
                InterfaceC10412h0 interfaceC10412h0 = interfaceC10529x5M39122c instanceof InterfaceC10412h0 ? (InterfaceC10412h0) interfaceC10529x5M39122c : null;
                if (interfaceC10412h0 != null && (listMo17819i = interfaceC10412h0.mo17819i()) != null) {
                    listMo17819i.add(c1398b);
                }
                root.addView(c1398b);
                constraintSet.m1760m(c1398b.getId(), i10);
                constraintSet.m1762o(c1398b.getId(), true);
                constraintSet.m1759l(c1398b.getId(), 1);
                constraintSet.m1761n(c1398b.getId(), true);
                arrayList.add(Integer.valueOf(c1398b.getId()));
            }
            i12 = i13;
        }
        int i14 = 0;
        for (Object obj2 : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C7220p.m30224t();
            }
            int iIntValue2 = ((Number) obj2).intValue();
            Integer num2 = i14 > 0 ? (Integer) arrayList.get(i14 - 1) : null;
            if (i14 == C7220p.m30217m(childrenIds)) {
                constraintSet.m1755h(iIntValue2, 7, 0, 7);
                Iterator<T> it2 = componentViews.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((ComponentView) next).m39123d().getId() != iIntValue2);
                ComponentView componentView2 = (ComponentView) next;
                if ((componentView2 != null ? componentView2.m39122c() : null) != null && num2 != null) {
                    ((C1398b) root.findViewById(num2.intValue())).getAssociatedComponents().add(new WeakReference<>(componentView2.m39122c()));
                }
                num = null;
                i11 = 6;
            } else {
                num = (Integer) arrayList.get(i14);
                i11 = 6;
                constraintSet.m1755h(iIntValue2, 7, num.intValue(), 6);
                constraintSet.m1755h(num.intValue(), 6, iIntValue2, 7);
                constraintSet.m1755h(num.intValue(), 7, childrenIds.get(i15).intValue(), 6);
                constraintSet.m1755h(childrenIds.get(i15).intValue(), 6, num.intValue(), 7);
            }
            if (i14 == 0) {
                constraintSet.m1755h(iIntValue2, i11, 0, i11);
            }
            constraintSet.m1759l(iIntValue2, -2);
            constraintSet.m1761n(iIntValue2, true);
            if (dM30187g0 > 0.0d) {
                double dIntValue = ((double) ((iArr == null || (numM30168N = C7214m.m30168N(iArr, i14)) == null) ? 0 : numM30168N.intValue())) / dM30187g0;
                if (dIntValue > 0.0d) {
                    constraintSet.m1745D(iIntValue2, (float) dIntValue);
                } else {
                    constraintSet.m1760m(iIntValue2, -2);
                }
            } else {
                constraintSet.m1760m(iIntValue2, -2);
                constraintSet.m1762o(iIntValue2, true);
            }
            constraintSet.m1755h(iIntValue2, 3, 0, 3);
            constraintSet.m1755h(iIntValue2, 4, 0, 4);
            if (num != null) {
                constraintSet.m1755h(num.intValue(), 3, 0, 3);
                constraintSet.m1755h(num.intValue(), 4, 0, 4);
            }
            int i16 = positionType == null ? -1 : a.f39281a[positionType.ordinal()];
            if (i16 == 1) {
                constraintSet.m1747F(iIntValue2, 0.0f);
            } else if (i16 != 2) {
                constraintSet.m1747F(iIntValue2, 0.5f);
            } else {
                constraintSet.m1747F(iIntValue2, 1.0f);
            }
            if (i14 == 0) {
                int i17 = positionType2 == null ? -1 : a.f39281a[positionType2.ordinal()];
                if (i17 == 1) {
                    constraintSet.m1744C(iIntValue2, 2);
                    constraintSet.m1743B(iIntValue2, 0.0f);
                } else if (i17 == 2) {
                    constraintSet.m1744C(iIntValue2, 2);
                    constraintSet.m1743B(iIntValue2, 1.0f);
                } else if (i17 == 3) {
                    constraintSet.m1744C(iIntValue2, 2);
                    constraintSet.m1743B(iIntValue2, 0.5f);
                }
            }
            root = viewGroup;
            i14 = i15;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m41638b(@NotNull ViewGroup root, @NotNull C0320c constraintSet, @NotNull List<ComponentView> componentViews, @NotNull List<Integer> childrenIds, @Nullable StyleElements.PositionType positionType, @Nullable StyleElements.PositionType positionType2, int i10) {
        Integer num;
        boolean z10;
        Object next;
        Object next2;
        List<InterfaceC1397a> listMo17819i;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(constraintSet, "constraintSet");
        Intrinsics.checkNotNullParameter(componentViews, "componentViews");
        Intrinsics.checkNotNullParameter(childrenIds, "childrenIds");
        ArrayList arrayList = new ArrayList();
        List<Integer> list = childrenIds;
        int i11 = 0;
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C7220p.m30224t();
            }
            int iIntValue = ((Number) obj).intValue();
            Context context = root.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1398b c1398b = new C1398b(context);
            c1398b.setId(View.generateViewId());
            c1398b.setSaveEnabled(false);
            if (i12 != C7220p.m30217m(childrenIds)) {
                Iterator<T> it = componentViews.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (((ComponentView) next2).m39123d().getId() != iIntValue);
                ComponentView componentView = (ComponentView) next2;
                InterfaceC10529x5 interfaceC10529x5M39122c = componentView != null ? componentView.m39122c() : null;
                InterfaceC10412h0 interfaceC10412h0 = interfaceC10529x5M39122c instanceof InterfaceC10412h0 ? (InterfaceC10412h0) interfaceC10529x5M39122c : null;
                if (interfaceC10412h0 != null && (listMo17819i = interfaceC10412h0.mo17819i()) != null) {
                    listMo17819i.add(c1398b);
                }
                root.addView(c1398b);
                constraintSet.m1760m(c1398b.getId(), 1);
                constraintSet.m1762o(c1398b.getId(), true);
                constraintSet.m1759l(c1398b.getId(), i10);
                constraintSet.m1761n(c1398b.getId(), true);
                arrayList.add(Integer.valueOf(c1398b.getId()));
            }
            i12 = i13;
        }
        int i14 = 0;
        for (Object obj2 : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C7220p.m30224t();
            }
            int iIntValue2 = ((Number) obj2).intValue();
            Integer num2 = i14 > 0 ? (Integer) arrayList.get(i14 - 1) : null;
            if (i14 == C7220p.m30217m(childrenIds)) {
                constraintSet.m1755h(iIntValue2, 4, i11, 4);
                Iterator<T> it2 = componentViews.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((ComponentView) next).m39123d().getId() != iIntValue2);
                ComponentView componentView2 = (ComponentView) next;
                if ((componentView2 != null ? componentView2.m39122c() : null) != null && num2 != null) {
                    ((C1398b) root.findViewById(num2.intValue())).getAssociatedComponents().add(new WeakReference<>(componentView2.m39122c()));
                }
                num = null;
            } else {
                num = (Integer) arrayList.get(i14);
                constraintSet.m1755h(num.intValue(), 3, iIntValue2, 4);
                constraintSet.m1755h(iIntValue2, 4, num.intValue(), 3);
            }
            if (i14 == 0) {
                constraintSet.m1755h(iIntValue2, 3, i11, 3);
            }
            if (num2 != null) {
                constraintSet.m1755h(num2.intValue(), 4, iIntValue2, 3);
                constraintSet.m1755h(iIntValue2, 3, num2.intValue(), 4);
            }
            constraintSet.m1755h(iIntValue2, 6, i11, 6);
            constraintSet.m1755h(iIntValue2, 7, i11, 7);
            if (num != null) {
                constraintSet.m1755h(num.intValue(), 6, i11, 6);
                constraintSet.m1755h(num.intValue(), 7, i11, 7);
            }
            constraintSet.m1759l(iIntValue2, -2);
            constraintSet.m1760m(iIntValue2, i11);
            int i16 = positionType == null ? -1 : a.f39281a[positionType.ordinal()];
            if (i16 == 1) {
                constraintSet.m1743B(iIntValue2, 0.0f);
            } else if (i16 != 2) {
                constraintSet.m1743B(iIntValue2, 0.5f);
            } else {
                constraintSet.m1743B(iIntValue2, 1.0f);
            }
            if (i14 == 0) {
                int i17 = positionType2 == null ? -1 : a.f39281a[positionType2.ordinal()];
                z10 = true;
                if (i17 == 1) {
                    constraintSet.m1748G(iIntValue2, 2);
                    constraintSet.m1747F(iIntValue2, 0.0f);
                } else if (i17 == 2) {
                    constraintSet.m1748G(iIntValue2, 2);
                    constraintSet.m1747F(iIntValue2, 1.0f);
                } else if (i17 == 3) {
                    constraintSet.m1748G(iIntValue2, 2);
                    constraintSet.m1747F(iIntValue2, 0.5f);
                }
            } else {
                z10 = true;
            }
            i14 = i15;
            i11 = 0;
        }
    }
}
