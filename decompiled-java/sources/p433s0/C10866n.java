package p433s0;

import android.graphics.Rect;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p021b1.C1090g;
import p144g0.AbstractC5576w2;
import p144g0.C5526k0;
import p297n0.AbstractC8475g;
import p297n0.AbstractC8548t3;
import p297n0.InterfaceC8482h0;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8510m0;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8520o0;
import p297n0.SurfaceConfig;
import p297n0.SurfaceStreamSpecQueryResult;
import p353p0.C9819a0;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s0.n */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJi\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJQ\u0010\"\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020 0\u001f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00100\u001f0\u001e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\"\u0010#Je\u0010'\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00100\u001f2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020%0\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010)R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010*¨\u0006+"}, m29992d2 = {"Ls0/n;", "Ls0/m;", "Ln0/j4;", "useCaseConfigFactory", "Ln0/m0;", "cameraDeviceSurfaceManager", "<init>", "(Ln0/j4;Ln0/m0;)V", BuildConfig.FLAVOR, "b", "(Ln0/m0;)V", BuildConfig.FLAVOR, "cameraMode", "Ln0/o0;", "cameraInfoInternal", BuildConfig.FLAVOR, "Lg0/w2;", "newUseCases", "attachedUseCases", "Ln0/h0;", "cameraConfig", "sessionType", "Landroid/util/Range;", "targetFrameRate", BuildConfig.FLAVOR, "isFeatureComboInvocation", "findMaxSupportedFrameRate", "Ls0/l;", "a", "(ILn0/o0;Ljava/util/List;Ljava/util/List;Ln0/h0;ILandroid/util/Range;ZZ)Ls0/l;", "Landroid/util/Pair;", BuildConfig.FLAVOR, "Ln0/t3;", "Ln0/g;", "c", "(ILn0/o0;Ljava/util/List;)Landroid/util/Pair;", "attachedSurfaceInfoToUseCaseMap", "Ls0/f$b;", "configPairMap", "d", "(ILn0/o0;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;ZZ)Ls0/l;", "Ln0/j4;", "Ln0/m0;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C10866n implements InterfaceC10865m {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8498j4 useCaseConfigFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public InterfaceC8510m0 cameraDeviceSurfaceManager;

    public C10866n(@NotNull InterfaceC8498j4 useCaseConfigFactory, @Nullable InterfaceC8510m0 interfaceC8510m0) {
        Intrinsics.checkNotNullParameter(useCaseConfigFactory, "useCaseConfigFactory");
        this.useCaseConfigFactory = useCaseConfigFactory;
        this.cameraDeviceSurfaceManager = interfaceC8510m0;
    }

    @Override // p433s0.InterfaceC10865m
    @NotNull
    /* JADX INFO: renamed from: a */
    public StreamSpecQueryResult mo42852a(int cameraMode, @NotNull InterfaceC8520o0 cameraInfoInternal, @NotNull List<? extends AbstractC5576w2> newUseCases, @NotNull List<? extends AbstractC5576w2> attachedUseCases, @NotNull InterfaceC8482h0 cameraConfig, int sessionType, @NotNull Range<Integer> targetFrameRate, boolean isFeatureComboInvocation, boolean findMaxSupportedFrameRate) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(newUseCases, "newUseCases");
        Intrinsics.checkNotNullParameter(attachedUseCases, "attachedUseCases");
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        Intrinsics.checkNotNullParameter(targetFrameRate, "targetFrameRate");
        Pair<Map<AbstractC5576w2, AbstractC8548t3>, Map<AbstractC8475g, AbstractC5576w2>> pairM42854c = m42854c(cameraMode, cameraInfoInternal, attachedUseCases);
        Object second = pairM42854c.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        Map<AbstractC5576w2, C10858f.b> mapM42783L = C10858f.m42783L(newUseCases, cameraConfig.m34851k(), this.useCaseConfigFactory, sessionType, targetFrameRate);
        Intrinsics.checkNotNullExpressionValue(mapM42783L, "getConfigs(...)");
        StreamSpecQueryResult streamSpecQueryResultM42855d = m42855d(cameraMode, cameraInfoInternal, newUseCases, (Map) second, mapM42783L, isFeatureComboInvocation, findMaxSupportedFrameRate);
        Object first = pairM42854c.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        return new StreamSpecQueryResult(C7211k0.m30124q((Map) first, streamSpecQueryResultM42855d.m42851b()), streamSpecQueryResultM42855d.getMaxSupportedFrameRate());
    }

    @Override // p433s0.InterfaceC10865m
    /* JADX INFO: renamed from: b */
    public void mo42853b(@NotNull InterfaceC8510m0 cameraDeviceSurfaceManager) {
        Intrinsics.checkNotNullParameter(cameraDeviceSurfaceManager, "cameraDeviceSurfaceManager");
        this.cameraDeviceSurfaceManager = cameraDeviceSurfaceManager;
    }

    /* JADX INFO: renamed from: c */
    public final Pair<Map<AbstractC5576w2, AbstractC8548t3>, Map<AbstractC8475g, AbstractC5576w2>> m42854c(int cameraMode, InterfaceC8520o0 cameraInfoInternal, List<? extends AbstractC5576w2> attachedUseCases) {
        ArrayList arrayList = new ArrayList();
        String strMo6202e = cameraInfoInternal.mo6202e();
        Intrinsics.checkNotNullExpressionValue(strMo6202e, "getCameraId(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (AbstractC5576w2 abstractC5576w2 : attachedUseCases) {
            AbstractC8548t3 abstractC8548t3M25430g = abstractC5576w2.m25430g();
            if (abstractC8548t3M25430g == null) {
                throw new IllegalArgumentException("Attached stream spec cannot be null for already attached use cases.");
            }
            InterfaceC8510m0 interfaceC8510m0 = this.cameraDeviceSurfaceManager;
            if (interfaceC8510m0 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int iM25438p = abstractC5576w2.m25438p();
            Size sizeM25431h = abstractC5576w2.m25431h();
            if (sizeM25431h == null) {
                throw new IllegalArgumentException("Attached surface resolution cannot be null for already attached use cases.");
            }
            SurfaceConfig surfaceConfigMo34991b = interfaceC8510m0.mo34991b(cameraMode, strMo6202e, iM25438p, sizeM25431h, abstractC5576w2.m25435l().m34920W());
            Intrinsics.checkNotNullExpressionValue(surfaceConfigMo34991b, "transformSurfaceConfig(...)");
            int iM25438p2 = abstractC5576w2.m25438p();
            Size sizeM25431h2 = abstractC5576w2.m25431h();
            Intrinsics.checkNotNull(sizeM25431h2);
            C5526k0 c5526k0Mo35105b = abstractC8548t3M25430g.mo35105b();
            List<InterfaceC8498j4.b> listM6102q0 = C1090g.m6102q0(abstractC5576w2);
            InterfaceC8516n1 interfaceC8516n1Mo35107d = abstractC8548t3M25430g.mo35107d();
            int iM34925o = abstractC5576w2.m25435l().m34925o(0);
            Range<Integer> rangeM34929z = abstractC5576w2.m25435l().m34929z(AbstractC8548t3.f32666a);
            if (rangeM34929z == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            AbstractC8475g abstractC8475gM34808a = AbstractC8475g.m34808a(surfaceConfigMo34991b, iM25438p2, sizeM25431h2, c5526k0Mo35105b, listM6102q0, interfaceC8516n1Mo35107d, iM34925o, rangeM34929z, abstractC5576w2.m25435l().m34916H());
            Intrinsics.checkNotNullExpressionValue(abstractC8475gM34808a, "create(...)");
            arrayList.add(abstractC8475gM34808a);
            linkedHashMap2.put(abstractC8475gM34808a, abstractC5576w2);
            linkedHashMap.put(abstractC5576w2, abstractC8548t3M25430g);
        }
        return new Pair<>(linkedHashMap, linkedHashMap2);
    }

    /* JADX INFO: renamed from: d */
    public final StreamSpecQueryResult m42855d(int cameraMode, InterfaceC8520o0 cameraInfoInternal, List<? extends AbstractC5576w2> newUseCases, Map<AbstractC8475g, ? extends AbstractC5576w2> attachedSurfaceInfoToUseCaseMap, Map<AbstractC5576w2, ? extends C10858f.b> configPairMap, boolean isFeatureComboInvocation, boolean findMaxSupportedFrameRate) {
        int maxSupportedFrameRate;
        Rect rectMo34760h;
        String strMo6202e = cameraInfoInternal.mo6202e();
        Intrinsics.checkNotNullExpressionValue(strMo6202e, "getCameraId(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (newUseCases.isEmpty()) {
            maxSupportedFrameRate = Integer.MAX_VALUE;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            try {
                rectMo34760h = cameraInfoInternal.mo34760h();
            } catch (NullPointerException unused) {
                rectMo34760h = null;
            }
            C10867o c10867o = new C10867o(cameraInfoInternal, rectMo34760h != null ? C9819a0.m39250m(rectMo34760h) : null);
            boolean z10 = false;
            for (AbstractC5576w2 abstractC5576w2 : newUseCases) {
                C10858f.b bVar = configPairMap.get(abstractC5576w2);
                if (bVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                C10858f.b bVar2 = bVar;
                InterfaceC8492i4<?> interfaceC8492i4M25410I = abstractC5576w2.m25410I(cameraInfoInternal, bVar2.f40253a, bVar2.f40254b);
                Intrinsics.checkNotNullExpressionValue(interfaceC8492i4M25410I, "mergeConfigs(...)");
                linkedHashMap2.put(interfaceC8492i4M25410I, abstractC5576w2);
                List<Size> listM42874m = c10867o.m42874m(interfaceC8492i4M25410I);
                Intrinsics.checkNotNullExpressionValue(listM42874m, "getSortedSupportedOutputSizes(...)");
                linkedHashMap3.put(interfaceC8492i4M25410I, listM42874m);
                if (interfaceC8492i4M25410I.m34914E() == 2) {
                    z10 = true;
                }
            }
            InterfaceC8510m0 interfaceC8510m0 = this.cameraDeviceSurfaceManager;
            if (interfaceC8510m0 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            SurfaceStreamSpecQueryResult surfaceStreamSpecQueryResultMo34992g = interfaceC8510m0.mo34992g(cameraMode, strMo6202e, new ArrayList(attachedSurfaceInfoToUseCaseMap.keySet()), linkedHashMap3, z10, C10858f.m42788U(newUseCases), isFeatureComboInvocation, findMaxSupportedFrameRate);
            Intrinsics.checkNotNullExpressionValue(surfaceStreamSpecQueryResultMo34992g, "getSuggestedStreamSpecs(...)");
            Map<InterfaceC8492i4<?>, AbstractC8548t3> mapM35267a = surfaceStreamSpecQueryResultMo34992g.m35267a();
            Map<AbstractC8475g, AbstractC8548t3> mapM35268b = surfaceStreamSpecQueryResultMo34992g.m35268b();
            maxSupportedFrameRate = surfaceStreamSpecQueryResultMo34992g.getMaxSupportedFrameRate();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                Object value = entry.getValue();
                AbstractC8548t3 abstractC8548t3 = mapM35267a.get(entry.getKey());
                if (abstractC8548t3 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                linkedHashMap.put(value, abstractC8548t3);
            }
            for (Map.Entry<AbstractC8475g, AbstractC8548t3> entry2 : mapM35268b.entrySet()) {
                if (attachedSurfaceInfoToUseCaseMap.containsKey(entry2.getKey())) {
                    AbstractC5576w2 abstractC5576w3 = attachedSurfaceInfoToUseCaseMap.get(entry2.getKey());
                    if (abstractC5576w3 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    linkedHashMap.put(abstractC5576w3, entry2.getValue());
                }
            }
        }
        return new StreamSpecQueryResult(linkedHashMap, maxSupportedFrameRate);
    }
}
