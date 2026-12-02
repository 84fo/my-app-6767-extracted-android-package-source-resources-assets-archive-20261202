package p607z;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001a0.C0008c0;
import p144g0.C5555r1;
import p297n0.AbstractC8475g;
import p297n0.InterfaceC8492i4;
import p518w0.C12393d;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z.m4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 \u00192\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\"\u0004\b\u0000\u0010\u00062\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0016\u0018\u00010\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0006*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00160\b2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010'\u001a\u0004\u0018\u00010\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010&R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b(\u0010)¨\u0006+"}, m29992d2 = {"Lz/m4;", BuildConfig.FLAVOR, "La0/c0;", "characteristics", "<init>", "(La0/c0;)V", "T", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Landroid/util/Size;", "sizesMap", "d", "(Ljava/util/Map;)Ljava/util/Map;", "size", BuildConfig.FLAVOR, "h", "(Landroid/util/Size;)I", "sizesList", "j", "(Ljava/util/List;)Ljava/util/List;", "surfaceSizes", BuildConfig.FLAVOR, "Landroid/util/Range;", "f", "(Ljava/util/List;)[Landroid/util/Range;", "e", "g", "(Landroid/util/Size;)Ljava/util/List;", "a", "La0/c0;", BuildConfig.FLAVOR, "b", "Lzt/h;", "m", "()Z", "isHighSpeedSupported", "c", "i", "()Landroid/util/Size;", "maxSize", "k", "()Ljava/util/List;", "supportedSizes", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C13536m4 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final Range<Integer> f49339f = new Range<>(120, 120);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C0008c0 characteristics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h isHighSpeedSupported;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h maxSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h supportedSizes;

    /* JADX INFO: renamed from: z.m4$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lz/m4$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Ln0/g;", "attachedSurfaces", "Ln0/i4;", "newUseCaseConfigs", BuildConfig.FLAVOR, "a", "(Ljava/util/Collection;Ljava/util/Collection;)Z", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "Landroid/util/Range;", BuildConfig.FLAVOR, "DEFAULT_FPS", "Landroid/util/Range;", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m51527a(@NotNull Collection<? extends AbstractC8475g> attachedSurfaces, @NotNull Collection<? extends InterfaceC8492i4<?>> newUseCaseConfigs) {
            boolean z10;
            Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
            Intrinsics.checkNotNullParameter(newUseCaseConfigs, "newUseCaseConfigs");
            Collection<? extends AbstractC8475g> collection = attachedSurfaces;
            ArrayList arrayList = new ArrayList(C7222q.m30228u(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((AbstractC8475g) it.next()).mo34813f()));
            }
            Collection<? extends InterfaceC8492i4<?>> collection2 = newUseCaseConfigs;
            ArrayList arrayList2 = new ArrayList(C7222q.m30228u(collection2, 10));
            Iterator<T> it2 = collection2.iterator();
            while (true) {
                z10 = false;
                if (!it2.hasNext()) {
                    break;
                }
                arrayList2.add(Integer.valueOf(((InterfaceC8492i4) it2.next()).m34925o(0)));
            }
            List listW0 = CollectionsKt.m30052w0(arrayList, arrayList2);
            boolean z11 = listW0 instanceof Collection;
            if (!z11 || !listW0.isEmpty()) {
                Iterator it3 = listW0.iterator();
                while (it3.hasNext()) {
                    if (((Number) it3.next()).intValue() == 1) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (!z10 || (z11 && listW0.isEmpty())) {
                return z10;
            }
            Iterator it4 = listW0.iterator();
            while (it4.hasNext()) {
                if (((Number) it4.next()).intValue() != 1) {
                    throw new IllegalArgumentException("All sessionTypes should be high-speed when any of them is high-speed");
                }
            }
            return z10;
        }

        public Companion() {
        }
    }

    public C13536m4(@NotNull C0008c0 characteristics) {
        Intrinsics.checkNotNullParameter(characteristics, "characteristics");
        this.characteristics = characteristics;
        this.isHighSpeedSupported = C13941i.m52686a(new Function0() { // from class: z.j4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C13536m4.m51515n(this.f49272a));
            }
        });
        this.maxSize = C13941i.m52686a(new Function0() { // from class: z.k4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13536m4.m51516o(this.f49311a);
            }
        });
        this.supportedSizes = C13941i.m52686a(new Function0() { // from class: z.l4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13536m4.m51517p(this.f49324a);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m51514l(@NotNull Collection<? extends AbstractC8475g> collection, @NotNull Collection<? extends InterfaceC8492i4<?>> collection2) {
        return INSTANCE.m51527a(collection, collection2);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m51515n(C13536m4 c13536m4) {
        int[] iArr = (int[]) c13536m4.characteristics.m9a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 9) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static final Size m51516o(C13536m4 c13536m4) {
        List<Size> listM51525k = c13536m4.m51525k();
        if (listM51525k.isEmpty()) {
            listM51525k = null;
        }
        if (listM51525k == null) {
            return null;
        }
        Iterator<T> it = listM51525k.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            int iM47851c = C12393d.m47851c((Size) next);
            do {
                Object next2 = it.next();
                int iM47851c2 = C12393d.m47851c((Size) next2);
                if (iM47851c < iM47851c2) {
                    next = next2;
                    iM47851c = iM47851c2;
                }
            } while (it.hasNext());
        }
        return (Size) next;
    }

    /* JADX INFO: renamed from: p */
    public static final List m51517p(C13536m4 c13536m4) {
        List listM30163I;
        Size[] sizeArrM91c = c13536m4.characteristics.m13e().m91c();
        return (sizeArrM91c == null || (listM30163I = C7214m.m30163I(sizeArrM91c)) == null) ? C7220p.m30215k() : listM30163I;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final <T> Map<T, List<Size>> m51518d(@NotNull Map<T, ? extends List<Size>> sizesMap) {
        Intrinsics.checkNotNullParameter(sizesMap, "sizesMap");
        List<T> listM51519e = m51519e(CollectionsKt.m30014M0(sizesMap.values()));
        ArrayList arrayList = new ArrayList();
        for (T t8 : listM51519e) {
            if (m51525k().contains((Size) t8)) {
                arrayList.add(t8);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7209j0.m30112f(sizesMap.size()));
        Iterator<T> it = sizesMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (arrayList.contains((Size) obj)) {
                    arrayList2.add(obj);
                }
            }
            linkedHashMap.put(key, arrayList2);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public final <T> List<T> m51519e(List<? extends List<? extends T>> list) {
        if (list.isEmpty()) {
            return C7220p.m30215k();
        }
        List<T> listO0 = CollectionsKt.m30016O0((Collection) CollectionsKt.m30033d0(list));
        Iterator<T> it = CollectionsKt.m30028Y(list, 1).iterator();
        while (it.hasNext()) {
            listO0.retainAll((List) it.next());
        }
        return listO0;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Range<Integer>[] m51520f(@NotNull List<Size> surfaceSizes) {
        Intrinsics.checkNotNullParameter(surfaceSizes, "surfaceSizes");
        int size = surfaceSizes.size();
        if (1 > size || size >= 3 || CollectionsKt.m30027X(surfaceSizes).size() != 1) {
            return null;
        }
        List<Range<Integer>> listM51521g = m51521g(surfaceSizes.get(0));
        if (listM51521g.isEmpty()) {
            listM51521g = null;
        }
        if (listM51521g == null) {
            return null;
        }
        if (surfaceSizes.size() == 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM51521g) {
                Range range = (Range) obj;
                if (Intrinsics.m30301c(range.getLower(), range.getUpper())) {
                    arrayList.add(obj);
                }
            }
            listM51521g = arrayList;
        }
        return (Range[]) listM51521g.toArray(new Range[0]);
    }

    /* JADX INFO: renamed from: g */
    public final List<Range<Integer>> m51521g(Size size) {
        Object objM52691b;
        List listM30163I;
        List<Range<Integer>> listM0;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(this.characteristics.m13e().m90b(size));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = null;
        }
        Range[] rangeArr = (Range[]) objM52691b;
        return (rangeArr == null || (listM30163I = C7214m.m30163I(rangeArr)) == null || (listM0 = CollectionsKt.m30014M0(listM30163I)) == null) ? C7220p.m30215k() : listM0;
    }

    /* JADX INFO: renamed from: h */
    public final int m51522h(@NotNull Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        List<Range<Integer>> listM51521g = m51521g(size);
        if (listM51521g.isEmpty()) {
            listM51521g = null;
        }
        if (listM51521g == null) {
            C5555r1.m25300l("HighSpeedResolver", "No supported high speed  fps for " + size);
            return 0;
        }
        Iterator<T> it = listM51521g.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Integer num = (Integer) ((Range) it.next()).getUpper();
        while (it.hasNext()) {
            Integer num2 = (Integer) ((Range) it.next()).getUpper();
            if (num.compareTo(num2) < 0) {
                num = num2;
            }
        }
        Intrinsics.checkNotNullExpressionValue(num, "maxOf(...)");
        return num.intValue();
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final Size m51523i() {
        return (Size) this.maxSize.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final List<List<Size>> m51524j(@NotNull List<? extends List<Size>> sizesList) {
        Intrinsics.checkNotNullParameter(sizesList, "sizesList");
        if (sizesList.isEmpty()) {
            return C7220p.m30215k();
        }
        List<Size> listM51519e = m51519e(sizesList);
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM51519e, 10));
        for (Size size : listM51519e) {
            int size2 = sizesList.size();
            ArrayList arrayList2 = new ArrayList(size2);
            for (int i10 = 0; i10 < size2; i10++) {
                arrayList2.add(size);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final List<Size> m51525k() {
        return (List) this.supportedSizes.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m51526m() {
        return ((Boolean) this.isHighSpeedSupported.getValue()).booleanValue();
    }
}
