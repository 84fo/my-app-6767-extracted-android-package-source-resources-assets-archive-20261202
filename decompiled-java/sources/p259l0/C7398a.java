package p259l0;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p144g0.AbstractC5576w2;
import p144g0.C5488a2;
import p144g0.C5507f1;
import p144g0.C5512g2;
import p144g0.C5555r1;
import p184i0.AbstractC6377b;
import p205j0.EnumC6711c;
import p205j0.ResolvedFeatureGroup;
import p233k0.EnumC6938b;
import p297n0.InterfaceC8520o0;
import p433s0.C10858f;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7225r0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l0.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Ll0/a;", "Ll0/c;", "Ln0/o0;", "cameraInfoInternal", "<init>", "(Ln0/o0;)V", "Lg0/g2;", "sessionConfig", "Ll0/b;", "a", "(Lg0/g2;)Ll0/b;", "Li0/b;", BuildConfig.FLAVOR, "Lg0/w2;", "useCases", "Ll0/b$d;", "d", "(Li0/b;Ljava/util/List;)Ll0/b$d;", "orderedPreferredFeatures", BuildConfig.FLAVOR, "index", "currentOptionalFeatures", "b", "(Lg0/g2;Ljava/util/List;ILjava/util/List;)Ll0/b;", "Ln0/o0;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C7398a implements InterfaceC7400c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8520o0 cameraInfoInternal;

    /* JADX INFO: renamed from: l0.a$b */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28478a;

        static {
            int[] iArr = new int[EnumC6938b.values().length];
            try {
                iArr[EnumC6938b.IMAGE_FORMAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6938b.DYNAMIC_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6938b.FPS_RANGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6938b.VIDEO_STABILIZATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f28478a = iArr;
        }
    }

    public C7398a(@NotNull InterfaceC8520o0 cameraInfoInternal) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        this.cameraInfoInternal = cameraInfoInternal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC7399b m30930c(C7398a c7398a, C5512g2 c5512g2, List list, int i10, List list2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        if ((i11 & 8) != 0) {
            list2 = C7220p.m30215k();
        }
        return c7398a.m30932b(c5512g2, list, i10, list2);
    }

    @Override // p259l0.InterfaceC7400c
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC7399b mo30931a(@NotNull C5512g2 sessionConfig) {
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        List<AbstractC5576w2> listM25202k = sessionConfig.m25202k();
        Set<AbstractC6377b> setM25199h = sessionConfig.m25199h();
        List<AbstractC6377b> listM25198g = sessionConfig.m25198g();
        if (setM25199h.isEmpty() && listM25198g.isEmpty()) {
            throw new IllegalArgumentException("Must have at least one required or preferred feature");
        }
        for (AbstractC5576w2 abstractC5576w2 : listM25202k) {
            if (EnumC6711c.INSTANCE.m28537b(abstractC5576w2) == EnumC6711c.UNDEFINED) {
                return new InterfaceC7399b.UnsupportedUseCase(abstractC5576w2);
            }
        }
        Iterator<T> it = setM25199h.iterator();
        while (it.hasNext()) {
            InterfaceC7399b.UseCaseMissing useCaseMissingM30933d = m30933d((AbstractC6377b) it.next(), listM25202k);
            if (useCaseMissingM30933d != null) {
                return useCaseMissingM30933d;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM25198g) {
            InterfaceC7399b.UseCaseMissing useCaseMissingM30933d2 = m30933d((AbstractC6377b) obj, listM25202k);
            if (useCaseMissingM30933d2 != null) {
                C5555r1.m25289a("DefaultFeatureGroupResolver", "resolveFeatureGroup: filtered out preferred feature due to " + useCaseMissingM30933d2);
            } else {
                useCaseMissingM30933d2 = null;
            }
            if (useCaseMissingM30933d2 == null) {
                arrayList.add(obj);
            }
        }
        C5555r1.m25289a("DefaultFeatureGroupResolver", "resolveFeatureGroup: filteredPreferredFeatures = " + arrayList);
        return m30930c(this, sessionConfig, arrayList, 0, null, 12, null);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC7399b m30932b(C5512g2 sessionConfig, List<? extends AbstractC6377b> orderedPreferredFeatures, int index, List<? extends AbstractC6377b> currentOptionalFeatures) {
        if (index < orderedPreferredFeatures.size()) {
            int i10 = index + 1;
            InterfaceC7399b interfaceC7399bM30932b = m30932b(sessionConfig, orderedPreferredFeatures, i10, CollectionsKt.m30053x0(currentOptionalFeatures, orderedPreferredFeatures.get(index)));
            return interfaceC7399bM30932b instanceof InterfaceC7399b.Supported ? interfaceC7399bM30932b : m30932b(sessionConfig, orderedPreferredFeatures, i10, currentOptionalFeatures);
        }
        Set setM30236i = C7225r0.m30236i(sessionConfig.m25199h(), currentOptionalFeatures);
        C5555r1.m25289a("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + setM30236i + ", useCases = " + sessionConfig.m25202k());
        return this.cameraInfoInternal.m35008A(new ResolvedFeatureGroup(setM30236i), sessionConfig) ? new InterfaceC7399b.Supported(new ResolvedFeatureGroup(setM30236i)) : InterfaceC7399b.b.f28480a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX INFO: renamed from: d */
    public final InterfaceC7399b.UseCaseMissing m30933d(AbstractC6377b abstractC6377b, List<? extends AbstractC5576w2> list) {
        boolean z10;
        String string;
        List<? extends AbstractC5576w2> list2 = list;
        boolean z11 = list2 instanceof Collection;
        boolean z12 = false;
        if (!z11 || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (((AbstractC5576w2) it.next()) instanceof C5507f1) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (!z11 || !list2.isEmpty()) {
            for (AbstractC5576w2 abstractC5576w2 : list2) {
                if ((abstractC5576w2 instanceof C5488a2) || C10858f.m42796e0(abstractC5576w2)) {
                    z12 = true;
                    break;
                }
            }
        }
        int i10 = b.f28478a[abstractC6377b.getFeatureTypeInternal().ordinal()];
        if (i10 == 1) {
            string = EnumC6711c.IMAGE_CAPTURE.toString();
            if (z10) {
                string = null;
            }
        } else {
            if (i10 != 2 && i10 != 3 && i10 != 4) {
                throw new C13944l();
            }
            string = EnumC6711c.PREVIEW + " or " + EnumC6711c.VIDEO_CAPTURE;
            if (z12) {
                string = null;
            }
        }
        if (string != null) {
            return new InterfaceC7399b.UseCaseMissing(string, abstractC6377b);
        }
        return null;
    }
}
