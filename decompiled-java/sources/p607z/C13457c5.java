package p607z;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p001a0.C0008c0;
import p021b1.C1092i;
import p144g0.C5555r1;
import p297n0.AbstractC8475g;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.C8478g2;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8516n1;
import p297n0.SurfaceConfig;
import p549x2.C12778g;
import p577y.C12985a;
import p638kotlin.Metadata;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.C7258g0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z.c5 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000e\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010#\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0016\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020 0\t2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020 0\tH\u0007¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001dH\u0007¢\u0006\u0004\b'\u0010(JK\u0010/\u001a\u00020\u00162\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0006\u0012\u0004\u0018\u00010\u001e0)2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070)2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020%0-H\u0007¢\u0006\u0004\b/\u00100Ju\u00101\u001a\u00020\r2\u0016\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020 0\t2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020 0\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001e0)2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070)2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020%0-H\u0007¢\u0006\u0004\b1\u00102J/\u00104\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0-2\u0010\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070-H\u0007¢\u0006\u0004\b4\u00105J-\u0010:\u001a\u00020\u00162\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u000b2\f\u00109\u001a\b\u0012\u0004\u0012\u0002060-H\u0002¢\u0006\u0004\b:\u0010;J#\u0010>\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020<2\b\u00108\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00162\u0006\u0010@\u001a\u00020<2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bA\u0010BJ+\u0010F\u001a\u00020\u00162\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000b0CH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\rH\u0002¢\u0006\u0004\bH\u0010\u0003J=\u0010J\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0-2\u0010\u00103\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070-2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0CH\u0002¢\u0006\u0004\bJ\u0010KR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000b0L8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010MR&\u0010P\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002060C0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010OR&\u0010Q\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002060C0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010O¨\u0006R"}, m29992d2 = {"Lz/c5;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Ln0/o3;", "sessionConfigs", "Ln0/i4;", "useCaseConfigs", BuildConfig.FLAVOR, "Ln0/u1;", BuildConfig.FLAVOR, "streamUseCaseMap", BuildConfig.FLAVOR, "m", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Map;)V", "useCaseConfig", "Ly/a;", "e", "(Ln0/i4;)Ly/a;", "La0/c0;", "characteristicsCompat", BuildConfig.FLAVOR, "h", "(La0/c0;)Z", "Lz/g5$d;", "featureSettings", "n", "(Lz/g5$d;)Z", BuildConfig.FLAVOR, "Ln0/g;", "attachedSurfaces", "Ln0/t3;", "suggestedStreamSpecMap", "attachedSurfaceStreamSpecMap", "k", "(La0/c0;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)Z", "Ln0/w3;", "surfaceConfigs", "c", "(La0/c0;Ljava/util/List;)Z", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "surfaceConfigIndexAttachedSurfaceInfoMap", "surfaceConfigIndexUseCaseConfigMap", BuildConfig.FLAVOR, "surfaceConfigsWithStreamUseCase", "a", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)Z", "l", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", "newUseCaseConfigs", "d", "(Ljava/util/List;Ljava/util/List;)Z", "Ln0/j4$b;", "captureType", "streamUseCase", "streamSharingTypes", "g", "(Ln0/j4$b;JLjava/util/List;)Z", "Ln0/n1;", "oldImplementationOptions", "f", "(Ln0/n1;Ljava/lang/Long;)Ln0/n1;", "config", "j", "(Ln0/n1;Ln0/j4$b;)Z", BuildConfig.FLAVOR, "availableStreamUseCasesSet", "streamUseCases", "b", "(Ljava/util/Set;Ljava/util/Set;)Z", "o", "availableStreamUseCases", "i", "(Ljava/util/List;Ljava/util/List;Ljava/util/Set;)Z", "Ln0/n1$a;", "Ln0/n1$a;", "STREAM_USE_CASE_STREAM_SPEC_OPTION", "Ljava/util/Map;", "STREAM_USE_CASE_TO_ELIGIBLE_CAPTURE_TYPES_MAP", "STREAM_USE_CASE_TO_ELIGIBLE_STREAM_SHARING_CHILDREN_TYPES_MAP", "camera-camera2_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C13457c5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13457c5 f49050a = new C13457c5();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC8516n1.a<Long> STREAM_USE_CASE_STREAM_SPEC_OPTION;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<Long, Set<InterfaceC8498j4.b>> STREAM_USE_CASE_TO_ELIGIBLE_CAPTURE_TYPES_MAP;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Map<Long, Set<InterfaceC8498j4.b>> STREAM_USE_CASE_TO_ELIGIBLE_STREAM_SHARING_CHILDREN_TYPES_MAP;

    static {
        Class cls = Long.TYPE;
        Intrinsics.checkNotNull(cls);
        InterfaceC8516n1.a<Long> aVarM35005a = InterfaceC8516n1.a.m35005a("camera2.streamSpec.streamUseCase", cls);
        Intrinsics.checkNotNullExpressionValue(aVarM35005a, "create(...)");
        STREAM_USE_CASE_STREAM_SPEC_OPTION = aVarM35005a;
        Map mapM30110d = C7209j0.m30110d();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            InterfaceC8498j4.b bVar = InterfaceC8498j4.b.PREVIEW;
            InterfaceC8498j4.b bVar2 = InterfaceC8498j4.b.METERING_REPEATING;
            InterfaceC8498j4.b bVar3 = InterfaceC8498j4.b.IMAGE_ANALYSIS;
            mapM30110d.put(4L, C7223q0.m30234g(bVar, bVar2, bVar3));
            mapM30110d.put(1L, C7223q0.m30234g(bVar, bVar2, bVar3));
            mapM30110d.put(2L, C7221p0.m30227c(InterfaceC8498j4.b.IMAGE_CAPTURE));
            mapM30110d.put(3L, C7221p0.m30227c(InterfaceC8498j4.b.VIDEO_CAPTURE));
        }
        STREAM_USE_CASE_TO_ELIGIBLE_CAPTURE_TYPES_MAP = C7209j0.m30109c(mapM30110d);
        Map mapM30110d2 = C7209j0.m30110d();
        if (i10 >= 33) {
            InterfaceC8498j4.b bVar4 = InterfaceC8498j4.b.PREVIEW;
            InterfaceC8498j4.b bVar5 = InterfaceC8498j4.b.IMAGE_CAPTURE;
            InterfaceC8498j4.b bVar6 = InterfaceC8498j4.b.VIDEO_CAPTURE;
            mapM30110d2.put(4L, C7223q0.m30234g(bVar4, bVar5, bVar6));
            mapM30110d2.put(3L, C7223q0.m30234g(bVar4, bVar6));
        }
        STREAM_USE_CASE_TO_ELIGIBLE_STREAM_SHARING_CHILDREN_TYPES_MAP = C7209j0.m30109c(mapM30110d2);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m51195a(@NotNull Map<Integer, ? extends AbstractC8475g> surfaceConfigIndexAttachedSurfaceInfoMap, @NotNull Map<Integer, ? extends InterfaceC8492i4<?>> surfaceConfigIndexUseCaseConfigMap, @NotNull List<SurfaceConfig> surfaceConfigsWithStreamUseCase) {
        List<InterfaceC8498j4.b> listM30215k;
        Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
        Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
        Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
        int size = surfaceConfigsWithStreamUseCase.size();
        for (int i10 = 0; i10 < size; i10++) {
            long value = surfaceConfigsWithStreamUseCase.get(i10).getStreamUseCase().getValue();
            if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i10))) {
                AbstractC8475g abstractC8475g = surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i10));
                C13457c5 c13457c5 = f49050a;
                Intrinsics.checkNotNull(abstractC8475g);
                InterfaceC8498j4.b bVar = abstractC8475g.mo34809b().size() == 1 ? abstractC8475g.mo34809b().get(0) : InterfaceC8498j4.b.STREAM_SHARING;
                Intrinsics.checkNotNull(bVar);
                List<InterfaceC8498j4.b> listMo34809b = abstractC8475g.mo34809b();
                Intrinsics.checkNotNullExpressionValue(listMo34809b, "getCaptureTypes(...)");
                if (!c13457c5.m51206g(bVar, value, listMo34809b)) {
                    return false;
                }
            } else {
                if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                InterfaceC8492i4<?> interfaceC8492i4 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i10));
                Intrinsics.checkNotNull(interfaceC8492i4);
                InterfaceC8492i4<?> interfaceC8492i5 = interfaceC8492i4;
                C13457c5 c13457c6 = f49050a;
                InterfaceC8498j4.b bVarMo34921X = interfaceC8492i5.mo34921X();
                Intrinsics.checkNotNullExpressionValue(bVarMo34921X, "getCaptureType(...)");
                if (interfaceC8492i5.mo34921X() == InterfaceC8498j4.b.STREAM_SHARING) {
                    listM30215k = ((C1092i) interfaceC8492i5).m6142h0();
                    Intrinsics.checkNotNullExpressionValue(listM30215k, "getCaptureTypes(...)");
                } else {
                    listM30215k = C7220p.m30215k();
                }
                if (!c13457c6.m51206g(bVarMo34921X, value, listM30215k)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m51196c(@NotNull C0008c0 characteristicsCompat, @NotNull List<SurfaceConfig> surfaceConfigs) {
        long[] jArr;
        Intrinsics.checkNotNullParameter(characteristicsCompat, "characteristicsCompat");
        Intrinsics.checkNotNullParameter(surfaceConfigs, "surfaceConfigs");
        if (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) characteristicsCompat.m9a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j10 : jArr) {
            hashSet.add(Long.valueOf(j10));
        }
        Iterator<SurfaceConfig> it = surfaceConfigs.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(Long.valueOf(it.next().getStreamUseCase().getValue()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m51197d(@NotNull List<? extends AbstractC8475g> attachedSurfaces, @NotNull List<? extends InterfaceC8492i4<?>> newUseCaseConfigs) {
        Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
        Intrinsics.checkNotNullParameter(newUseCaseConfigs, "newUseCaseConfigs");
        for (AbstractC8475g abstractC8475g : attachedSurfaces) {
            List<InterfaceC8498j4.b> listMo34809b = abstractC8475g.mo34809b();
            Intrinsics.checkNotNullExpressionValue(listMo34809b, "getCaptureTypes(...)");
            InterfaceC8498j4.b bVar = listMo34809b.get(0);
            C13457c5 c13457c5 = f49050a;
            InterfaceC8516n1 interfaceC8516n1Mo34812e = abstractC8475g.mo34812e();
            Intrinsics.checkNotNull(interfaceC8516n1Mo34812e);
            Intrinsics.checkNotNull(bVar);
            if (c13457c5.m51208j(interfaceC8516n1Mo34812e, bVar)) {
                return true;
            }
        }
        for (InterfaceC8492i4<?> interfaceC8492i4 : newUseCaseConfigs) {
            C13457c5 c13457c6 = f49050a;
            InterfaceC8498j4.b bVarMo34921X = interfaceC8492i4.mo34921X();
            Intrinsics.checkNotNullExpressionValue(bVarMo34921X, "getCaptureType(...)");
            if (c13457c6.m51208j(interfaceC8492i4, bVarMo34921X)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final C12985a m51198e(@NotNull InterfaceC8492i4<?> useCaseConfig) {
        Intrinsics.checkNotNullParameter(useCaseConfig, "useCaseConfig");
        C8567x2 c8567x2M35219k0 = C8567x2.m35219k0();
        Intrinsics.checkNotNullExpressionValue(c8567x2M35219k0, "create(...)");
        InterfaceC8516n1.a<?> aVar = C12985a.f47608R;
        if (useCaseConfig.mo34737a(aVar)) {
            c8567x2M35219k0.mo35187G(aVar, useCaseConfig.mo34741e(aVar));
        }
        InterfaceC8516n1.a<?> aVar2 = InterfaceC8492i4.f32462E;
        if (useCaseConfig.mo34737a(aVar2)) {
            c8567x2M35219k0.mo35187G(aVar2, useCaseConfig.mo34741e(aVar2));
        }
        InterfaceC8516n1.a<?> aVar3 = C8478g2.f32393Q;
        if (useCaseConfig.mo34737a(aVar3)) {
            c8567x2M35219k0.mo35187G(aVar3, useCaseConfig.mo34741e(aVar3));
        }
        InterfaceC8516n1.a<?> aVar4 = InterfaceC8484h2.f32425j;
        if (useCaseConfig.mo34737a(aVar4)) {
            c8567x2M35219k0.mo35187G(aVar4, useCaseConfig.mo34741e(aVar4));
        }
        return new C12985a(c8567x2M35219k0);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m51199h(@NotNull C0008c0 characteristicsCompat) {
        long[] jArr;
        Intrinsics.checkNotNullParameter(characteristicsCompat, "characteristicsCompat");
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) characteristicsCompat.m9a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m51200k(@NotNull C0008c0 characteristicsCompat, @NotNull List<AbstractC8475g> attachedSurfaces, @NotNull Map<InterfaceC8492i4<?>, AbstractC8548t3> suggestedStreamSpecMap, @NotNull Map<AbstractC8475g, AbstractC8548t3> attachedSurfaceStreamSpecMap) {
        Intrinsics.checkNotNullParameter(characteristicsCompat, "characteristicsCompat");
        Intrinsics.checkNotNullParameter(attachedSurfaces, "attachedSurfaces");
        Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
        int i10 = 0;
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList arrayList = new ArrayList(suggestedStreamSpecMap.keySet());
        Iterator<AbstractC8475g> it = attachedSurfaces.iterator();
        while (it.hasNext()) {
            C12778g.m48587g(it.next().mo34812e());
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            C12778g.m48587g(((AbstractC8548t3) C12778g.m48587g(suggestedStreamSpecMap.get((InterfaceC8492i4) obj))).mo35107d());
        }
        long[] jArr = (long[]) characteristicsCompat.m9a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j10 : jArr) {
                hashSet.add(Long.valueOf(j10));
            }
            if (f49050a.m51207i(attachedSurfaces, arrayList, hashSet)) {
                for (AbstractC8475g abstractC8475g : attachedSurfaces) {
                    InterfaceC8516n1 interfaceC8516n1Mo34812e = abstractC8475g.mo34812e();
                    C13457c5 c13457c5 = f49050a;
                    Intrinsics.checkNotNull(interfaceC8516n1Mo34812e);
                    InterfaceC8516n1 interfaceC8516n1M51205f = c13457c5.m51205f(interfaceC8516n1Mo34812e, (Long) interfaceC8516n1Mo34812e.mo34741e(C12985a.f47608R));
                    if (interfaceC8516n1M51205f != null) {
                        attachedSurfaceStreamSpecMap.put(abstractC8475g, abstractC8475g.m34818k(interfaceC8516n1M51205f));
                    }
                }
                int size2 = arrayList.size();
                while (i10 < size2) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    InterfaceC8492i4<?> interfaceC8492i4 = (InterfaceC8492i4) obj2;
                    AbstractC8548t3 abstractC8548t3 = suggestedStreamSpecMap.get(interfaceC8492i4);
                    Intrinsics.checkNotNull(abstractC8548t3);
                    InterfaceC8516n1 interfaceC8516n1Mo35107d = abstractC8548t3.mo35107d();
                    C13457c5 c13457c6 = f49050a;
                    Intrinsics.checkNotNull(interfaceC8516n1Mo35107d);
                    InterfaceC8516n1 interfaceC8516n1M51205f2 = c13457c6.m51205f(interfaceC8516n1Mo35107d, (Long) interfaceC8516n1Mo35107d.mo34741e(C12985a.f47608R));
                    if (interfaceC8516n1M51205f2 != null) {
                        suggestedStreamSpecMap.put(interfaceC8492i4, abstractC8548t3.mo35112i().mo35116d(interfaceC8516n1M51205f2).mo35113a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static final void m51201l(@NotNull Map<InterfaceC8492i4<?>, AbstractC8548t3> suggestedStreamSpecMap, @NotNull Map<AbstractC8475g, AbstractC8548t3> attachedSurfaceStreamSpecMap, @NotNull Map<Integer, ? extends AbstractC8475g> surfaceConfigIndexAttachedSurfaceInfoMap, @NotNull Map<Integer, ? extends InterfaceC8492i4<?>> surfaceConfigIndexUseCaseConfigMap, @NotNull List<SurfaceConfig> surfaceConfigsWithStreamUseCase) {
        Intrinsics.checkNotNullParameter(suggestedStreamSpecMap, "suggestedStreamSpecMap");
        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecMap, "attachedSurfaceStreamSpecMap");
        Intrinsics.checkNotNullParameter(surfaceConfigIndexAttachedSurfaceInfoMap, "surfaceConfigIndexAttachedSurfaceInfoMap");
        Intrinsics.checkNotNullParameter(surfaceConfigIndexUseCaseConfigMap, "surfaceConfigIndexUseCaseConfigMap");
        Intrinsics.checkNotNullParameter(surfaceConfigsWithStreamUseCase, "surfaceConfigsWithStreamUseCase");
        int size = surfaceConfigsWithStreamUseCase.size();
        for (int i10 = 0; i10 < size; i10++) {
            long value = surfaceConfigsWithStreamUseCase.get(i10).getStreamUseCase().getValue();
            if (surfaceConfigIndexAttachedSurfaceInfoMap.containsKey(Integer.valueOf(i10))) {
                AbstractC8475g abstractC8475g = surfaceConfigIndexAttachedSurfaceInfoMap.get(Integer.valueOf(i10));
                Intrinsics.checkNotNull(abstractC8475g);
                InterfaceC8516n1 interfaceC8516n1Mo34812e = abstractC8475g.mo34812e();
                C13457c5 c13457c5 = f49050a;
                Intrinsics.checkNotNull(interfaceC8516n1Mo34812e);
                InterfaceC8516n1 interfaceC8516n1M51205f = c13457c5.m51205f(interfaceC8516n1Mo34812e, Long.valueOf(value));
                if (interfaceC8516n1M51205f != null) {
                    attachedSurfaceStreamSpecMap.put(abstractC8475g, abstractC8475g.m34818k(interfaceC8516n1M51205f));
                }
            } else {
                if (!surfaceConfigIndexUseCaseConfigMap.containsKey(Integer.valueOf(i10))) {
                    throw new AssertionError("SurfaceConfig does not map to any use case");
                }
                InterfaceC8492i4<?> interfaceC8492i4 = surfaceConfigIndexUseCaseConfigMap.get(Integer.valueOf(i10));
                Intrinsics.checkNotNull(interfaceC8492i4);
                InterfaceC8492i4<?> interfaceC8492i5 = interfaceC8492i4;
                AbstractC8548t3 abstractC8548t3 = suggestedStreamSpecMap.get(interfaceC8492i5);
                Intrinsics.checkNotNull(abstractC8548t3);
                InterfaceC8516n1 interfaceC8516n1Mo35107d = abstractC8548t3.mo35107d();
                C13457c5 c13457c6 = f49050a;
                Intrinsics.checkNotNull(interfaceC8516n1Mo35107d);
                InterfaceC8516n1 interfaceC8516n1M51205f2 = c13457c6.m51205f(interfaceC8516n1Mo35107d, Long.valueOf(value));
                if (interfaceC8516n1M51205f2 != null) {
                    AbstractC8548t3 abstractC8548t3Mo35113a = abstractC8548t3.mo35112i().mo35116d(interfaceC8516n1M51205f2).mo35113a();
                    Intrinsics.checkNotNullExpressionValue(abstractC8548t3Mo35113a, "build(...)");
                    suggestedStreamSpecMap.put(interfaceC8492i5, abstractC8548t3Mo35113a);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public static final void m51202m(@NotNull Collection<C8523o3> sessionConfigs, @NotNull Collection<? extends InterfaceC8492i4<?>> useCaseConfigs, @NotNull Map<AbstractC8551u1, Long> streamUseCaseMap) {
        Intrinsics.checkNotNullParameter(sessionConfigs, "sessionConfigs");
        Intrinsics.checkNotNullParameter(useCaseConfigs, "useCaseConfigs");
        Intrinsics.checkNotNullParameter(streamUseCaseMap, "streamUseCaseMap");
        ArrayList arrayList = new ArrayList(useCaseConfigs);
        for (C8523o3 c8523o3 : sessionConfigs) {
            InterfaceC8516n1 interfaceC8516n1M35015g = c8523o3.m35015g();
            InterfaceC8516n1.a<Long> aVar = STREAM_USE_CASE_STREAM_SPEC_OPTION;
            if (interfaceC8516n1M35015g.mo34737a(aVar) && c8523o3.m35024p().size() != 1) {
                C7258g0 c7258g0 = C7258g0.f28165a;
                String str = String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Arrays.copyOf(new Object[]{Integer.valueOf(c8523o3.m35024p().size())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                C5555r1.m25291c("StreamUseCaseUtil", str);
                return;
            }
            if (c8523o3.m35015g().mo34737a(aVar)) {
                int i10 = 0;
                for (C8523o3 c8523o4 : sessionConfigs) {
                    if (((InterfaceC8492i4) arrayList.get(i10)).mo34921X() == InterfaceC8498j4.b.METERING_REPEATING) {
                        List<AbstractC8551u1> listM35024p = c8523o4.m35024p();
                        Intrinsics.checkNotNullExpressionValue(listM35024p, "getSurfaces(...)");
                        C12778g.m48590j(!listM35024p.isEmpty(), "MeteringRepeating should contain a surface");
                        streamUseCaseMap.put(c8523o4.m35024p().get(0), 1L);
                    } else {
                        InterfaceC8516n1 interfaceC8516n1M35015g2 = c8523o4.m35015g();
                        InterfaceC8516n1.a<Long> aVar2 = STREAM_USE_CASE_STREAM_SPEC_OPTION;
                        if (interfaceC8516n1M35015g2.mo34737a(aVar2)) {
                            List<AbstractC8551u1> listM35024p2 = c8523o4.m35024p();
                            Intrinsics.checkNotNullExpressionValue(listM35024p2, "getSurfaces(...)");
                            if (!listM35024p2.isEmpty()) {
                                AbstractC8551u1 abstractC8551u1 = c8523o4.m35024p().get(0);
                                Object objMo34741e = c8523o4.m35015g().mo34741e(aVar2);
                                Intrinsics.checkNotNull(objMo34741e);
                                streamUseCaseMap.put(abstractC8551u1, objMo34741e);
                            }
                        }
                    }
                    i10++;
                }
                break;
            }
        }
        C5555r1.m25289a("StreamUseCaseUtil", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + streamUseCaseMap);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m51203n(@NotNull C13489g5.d featureSettings) {
        Intrinsics.checkNotNullParameter(featureSettings, "featureSettings");
        return featureSettings.mo51226a() == 0 && featureSettings.mo51227b() == 8 && !featureSettings.mo51231f();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m51204b(Set<Long> availableStreamUseCasesSet, Set<Long> streamUseCases) {
        Iterator<Long> it = streamUseCases.iterator();
        while (it.hasNext()) {
            if (!availableStreamUseCasesSet.contains(Long.valueOf(it.next().longValue()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC8516n1 m51205f(InterfaceC8516n1 oldImplementationOptions, Long streamUseCase) {
        InterfaceC8516n1.a<Long> aVar = STREAM_USE_CASE_STREAM_SPEC_OPTION;
        if (oldImplementationOptions.mo34737a(aVar) && Intrinsics.m30301c(oldImplementationOptions.mo34741e(aVar), streamUseCase)) {
            return null;
        }
        C8567x2 c8567x2M35220l0 = C8567x2.m35220l0(oldImplementationOptions);
        Intrinsics.checkNotNullExpressionValue(c8567x2M35220l0, "from(...)");
        c8567x2M35220l0.mo35187G(aVar, streamUseCase);
        return new C12985a(c8567x2M35220l0);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m51206g(InterfaceC8498j4.b captureType, long streamUseCase, List<? extends InterfaceC8498j4.b> streamSharingTypes) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (captureType != InterfaceC8498j4.b.STREAM_SHARING) {
            Map<Long, Set<InterfaceC8498j4.b>> map = STREAM_USE_CASE_TO_ELIGIBLE_CAPTURE_TYPES_MAP;
            if (map.containsKey(Long.valueOf(streamUseCase))) {
                Set<InterfaceC8498j4.b> set = map.get(Long.valueOf(streamUseCase));
                Intrinsics.checkNotNull(set);
                if (set.contains(captureType)) {
                    return true;
                }
            }
            return false;
        }
        Map<Long, Set<InterfaceC8498j4.b>> map2 = STREAM_USE_CASE_TO_ELIGIBLE_STREAM_SHARING_CHILDREN_TYPES_MAP;
        if (!map2.containsKey(Long.valueOf(streamUseCase))) {
            return false;
        }
        Set<InterfaceC8498j4.b> set2 = map2.get(Long.valueOf(streamUseCase));
        Intrinsics.checkNotNull(set2);
        Set<InterfaceC8498j4.b> set3 = set2;
        if (streamSharingTypes.size() != set3.size()) {
            return false;
        }
        Iterator<? extends InterfaceC8498j4.b> it = streamSharingTypes.iterator();
        while (it.hasNext()) {
            if (!set3.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0028  */
    /* JADX INFO: renamed from: i */
    public final boolean m51207i(List<? extends AbstractC8475g> attachedSurfaces, List<? extends InterfaceC8492i4<?>> newUseCaseConfigs, Set<Long> availableStreamUseCases) {
        boolean z10;
        boolean z11;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<? extends AbstractC8475g> it = attachedSurfaces.iterator();
        if (it.hasNext()) {
            AbstractC8475g next = it.next();
            InterfaceC8516n1 interfaceC8516n1Mo34812e = next.mo34812e();
            Intrinsics.checkNotNull(interfaceC8516n1Mo34812e);
            InterfaceC8516n1.a<Long> aVar = C12985a.f47608R;
            if (interfaceC8516n1Mo34812e.mo34737a(aVar)) {
                InterfaceC8516n1 interfaceC8516n1Mo34812e2 = next.mo34812e();
                Intrinsics.checkNotNull(interfaceC8516n1Mo34812e2);
                Object objMo34741e = interfaceC8516n1Mo34812e2.mo34741e(aVar);
                Intrinsics.checkNotNull(objMo34741e);
                if (((Number) objMo34741e).longValue() == 0) {
                    z11 = true;
                    z10 = false;
                } else {
                    z10 = true;
                    z11 = false;
                }
            } else {
                z11 = true;
                z10 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        for (InterfaceC8492i4<?> interfaceC8492i4 : newUseCaseConfigs) {
            InterfaceC8516n1.a<?> aVar2 = C12985a.f47608R;
            if (interfaceC8492i4.mo34737a(aVar2)) {
                Object objMo34741e2 = interfaceC8492i4.mo34741e(aVar2);
                Intrinsics.checkNotNull(objMo34741e2);
                long jLongValue = ((Number) objMo34741e2).longValue();
                if (jLongValue != 0) {
                    if (z11) {
                        m51209o();
                    }
                    linkedHashSet.add(Long.valueOf(jLongValue));
                    z10 = true;
                } else if (z10) {
                    m51209o();
                }
            } else if (z10) {
                m51209o();
            }
            z11 = true;
        }
        return !z11 && m51204b(availableStreamUseCases, linkedHashSet);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m51208j(InterfaceC8516n1 config, InterfaceC8498j4.b captureType) {
        Object objMo34744h = config.mo34744h(InterfaceC8492i4.f32462E, Boolean.FALSE);
        Intrinsics.checkNotNull(objMo34744h);
        if (((Boolean) objMo34744h).booleanValue()) {
            return false;
        }
        InterfaceC8516n1.a<Integer> aVar = C8478g2.f32393Q;
        if (!config.mo34737a(aVar)) {
            return false;
        }
        Object objMo34741e = config.mo34741e(aVar);
        Intrinsics.checkNotNull(objMo34741e);
        return C13589t5.m51628b(captureType, ((Number) objMo34741e).intValue()) == 5;
    }

    /* JADX INFO: renamed from: o */
    public final void m51209o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
