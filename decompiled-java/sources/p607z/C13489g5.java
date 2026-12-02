package p607z;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p001a0.C0008c0;
import p001a0.C0013f;
import p001a0.C0034p0;
import p001a0.C0044u0;
import p062d0.C3496f;
import p062d0.C3510t;
import p062d0.C3514x;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.C5577x;
import p205j0.InterfaceC6709a;
import p233k0.FpsRangeFeature;
import p297n0.AbstractC8475g;
import p297n0.AbstractC8548t3;
import p297n0.AbstractC8551u1;
import p297n0.AbstractC8568x3;
import p297n0.C8523o3;
import p297n0.C8530q0;
import p297n0.C8558v3;
import p297n0.EnumC8553u3;
import p297n0.InterfaceC8492i4;
import p297n0.SurfaceConfig;
import p297n0.SurfaceStreamSpecQueryResult;
import p353p0.C9818a;
import p353p0.C9823e;
import p518w0.C12393d;
import p549x2.C12778g;
import p634zt.C13936e0;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: z.g5 */
/* JADX INFO: loaded from: classes.dex */
public final class C13489g5 {

    /* JADX INFO: renamed from: B */
    public final C13573r3 f49167B;

    /* JADX INFO: renamed from: C */
    public final C13536m4 f49168C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC6709a f49169D;

    /* JADX INFO: renamed from: k */
    public final String f49180k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC13483g f49181l;

    /* JADX INFO: renamed from: m */
    public final C0008c0 f49182m;

    /* JADX INFO: renamed from: n */
    public final C3496f f49183n;

    /* JADX INFO: renamed from: o */
    public final int f49184o;

    /* JADX INFO: renamed from: p */
    public boolean f49185p;

    /* JADX INFO: renamed from: q */
    public boolean f49186q;

    /* JADX INFO: renamed from: r */
    public final boolean f49187r;

    /* JADX INFO: renamed from: s */
    public final boolean f49188s;

    /* JADX INFO: renamed from: t */
    public boolean f49189t;

    /* JADX INFO: renamed from: u */
    public boolean f49190u;

    /* JADX INFO: renamed from: v */
    public final boolean f49191v;

    /* JADX INFO: renamed from: w */
    public AbstractC8568x3 f49192w;

    /* JADX INFO: renamed from: y */
    public final C13566q3 f49194y;

    /* JADX INFO: renamed from: a */
    public final List<C8558v3> f49170a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List<C8558v3> f49171b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List<C8558v3> f49172c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final List<C8558v3> f49173d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final List<C8558v3> f49174e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final List<C8558v3> f49175f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final Map<d, List<C8558v3>> f49176g = new HashMap();

    /* JADX INFO: renamed from: h */
    public final List<C8558v3> f49177h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final List<C8558v3> f49178i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final List<C8558v3> f49179j = new ArrayList();

    /* JADX INFO: renamed from: x */
    public List<Integer> f49193x = new ArrayList();

    /* JADX INFO: renamed from: z */
    public final C3514x f49195z = new C3514x();

    /* JADX INFO: renamed from: A */
    public final C3510t f49166A = new C3510t();

    /* JADX INFO: renamed from: z.g5$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Size[] m51349a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    /* JADX INFO: renamed from: z.g5$b */
    public static abstract class b {
        /* JADX INFO: renamed from: f */
        public static b m51350f(List<Size> list, List<Size> list2, int i10, int i11, int i12) {
            return new C13467e(list, list2, i10, i11, i12);
        }

        /* JADX INFO: renamed from: a */
        public abstract List<Size> mo51220a();

        /* JADX INFO: renamed from: b */
        public abstract List<Size> mo51221b();

        /* JADX INFO: renamed from: c */
        public abstract int mo51222c();

        /* JADX INFO: renamed from: d */
        public abstract int mo51223d();

        /* JADX INFO: renamed from: e */
        public abstract int mo51224e();
    }

    /* JADX INFO: renamed from: z.g5$c */
    public enum c {
        WITHOUT_FEATURE_COMBO,
        WITH_FEATURE_COMBO,
        WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT
    }

    /* JADX INFO: renamed from: z.g5$d */
    public static abstract class d {
        /* JADX INFO: renamed from: j */
        public static d m51352j(int i10, boolean z10, int i11, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range<Integer> range, boolean z16) {
            return new C13475f(i10, z10, i11, z11, z12, z13, z14, z15, range, z16);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo51226a();

        /* JADX INFO: renamed from: b */
        public abstract int mo51227b();

        /* JADX INFO: renamed from: c */
        public abstract Range<Integer> mo51228c();

        /* JADX INFO: renamed from: d */
        public abstract boolean mo51229d();

        /* JADX INFO: renamed from: e */
        public abstract boolean mo51230e();

        /* JADX INFO: renamed from: f */
        public abstract boolean mo51231f();

        /* JADX INFO: renamed from: g */
        public abstract boolean mo51232g();

        /* JADX INFO: renamed from: h */
        public abstract boolean mo51233h();

        /* JADX INFO: renamed from: i */
        public abstract boolean mo51234i();

        /* JADX INFO: renamed from: k */
        public abstract boolean mo51235k();
    }

    public C13489g5(Context context, String str, C0034p0 c0034p0, InterfaceC13483g interfaceC13483g, InterfaceC6709a interfaceC6709a) throws C5577x {
        this.f49185p = false;
        this.f49186q = false;
        this.f49189t = false;
        this.f49190u = false;
        String str2 = (String) C12778g.m48587g(str);
        this.f49180k = str2;
        this.f49181l = (InterfaceC13483g) C12778g.m48587g(interfaceC13483g);
        this.f49183n = new C3496f();
        this.f49194y = C13566q3.m51579c(context);
        try {
            C0008c0 c0008c0M64c = c0034p0.m64c(str2);
            this.f49182m = c0008c0M64c;
            Integer num = (Integer) c0008c0M64c.m9a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f49184o = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) c0008c0M64c.m9a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.f49185p = true;
                    } else if (i10 == 6) {
                        this.f49186q = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i10 == 16) {
                        this.f49189t = true;
                    } else if (i10 == 1) {
                        this.f49190u = true;
                    }
                }
            }
            C13573r3 c13573r3 = new C13573r3(this.f49182m);
            this.f49167B = c13573r3;
            this.f49168C = new C13536m4(this.f49182m);
            m51339q();
            if (this.f49189t) {
                m51342t();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f49187r = zHasSystemFeature;
            if (zHasSystemFeature) {
                m51334l();
            }
            if (c13573r3.m51600d()) {
                m51333k();
            }
            boolean zM51199h = C13457c5.m51199h(this.f49182m);
            this.f49188s = zM51199h;
            if (zM51199h) {
                m51338p();
            }
            boolean zM51819a = C13624y5.m51819a(this.f49182m);
            this.f49191v = zM51819a;
            if (zM51819a) {
                m51337o();
            }
            m51340r();
            m51326d();
            this.f49169D = interfaceC6709a;
        } catch (C0013f e10) {
            throw C13439a3.m51174a(e10);
        }
    }

    /* JADX INFO: renamed from: D */
    public static Size[] m51293D(StreamConfigurationMap streamConfigurationMap, int i10, Rational rational) {
        Size[] outputSizes;
        try {
            outputSizes = i10 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i10);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        if (rational == null) {
            return outputSizes;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : outputSizes) {
            if (C9818a.m39229a(size, rational)) {
                arrayList.add(size);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    /* JADX INFO: renamed from: E */
    public static int m51294E(Range<Integer> range, Range<Integer> range2) {
        C12778g.m48590j((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    /* JADX INFO: renamed from: F */
    public static int m51295F(Range<Integer> range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    /* JADX INFO: renamed from: J */
    public static int m51296J(Map<InterfaceC8492i4<?>, C5526k0> map) {
        Iterator<C5526k0> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().m25244a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    /* JADX INFO: renamed from: R */
    public static List<Integer> m51297R(List<InterfaceC8492i4<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC8492i4<?>> it = list.iterator();
        while (it.hasNext()) {
            int iM34913B = it.next().m34913B(0);
            if (!arrayList2.contains(Integer.valueOf(iM34913B))) {
                arrayList2.add(Integer.valueOf(iM34913B));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            int iIntValue = ((Integer) obj).intValue();
            for (InterfaceC8492i4<?> interfaceC8492i4 : list) {
                if (iIntValue == interfaceC8492i4.m34913B(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(interfaceC8492i4)));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m51298S(int i10, Range<Integer> range, int i11) {
        return AbstractC8548t3.f32666a.equals(range) || i11 >= i10 || i11 >= ((Integer) range.getUpper()).intValue();
    }

    /* JADX INFO: renamed from: U */
    public static boolean m51299U(List<AbstractC8475g> list, Map<InterfaceC8492i4<?>, List<Size>> map) {
        Iterator<AbstractC8475g> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().mo34811d() == 4101) {
                return true;
            }
        }
        Iterator<InterfaceC8492i4<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().mo25495p() == 4101) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static Range<Integer> m51302f(Range<Integer> range, Range<Integer> range2, Range<Integer> range3) {
        double dM51295F = m51295F(range2.intersect(range));
        double dM51295F2 = m51295F(range3.intersect(range));
        double dM51295F3 = dM51295F2 / ((double) m51295F(range3));
        double dM51295F4 = dM51295F / ((double) m51295F(range2));
        return (dM51295F2 <= dM51295F ? dM51295F2 != dM51295F ? dM51295F4 >= 0.5d || dM51295F3 <= dM51295F4 : dM51295F3 <= dM51295F4 && (dM51295F3 != dM51295F4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dM51295F3 < 0.5d && dM51295F3 < dM51295F4) ? range2 : range3;
    }

    /* JADX INFO: renamed from: A */
    public final Size m51303A(StreamConfigurationMap streamConfigurationMap, int i10, boolean z10, Rational rational) {
        Size[] sizeArrM51349a;
        Size[] sizeArrM51293D = m51293D(streamConfigurationMap, i10, rational);
        if (sizeArrM51293D == null || sizeArrM51293D.length == 0) {
            return null;
        }
        C9823e c9823e = new C9823e();
        Size size = (Size) Collections.max(Arrays.asList(sizeArrM51293D), c9823e);
        Size size2 = C12393d.f45576a;
        if (z10 && (sizeArrM51349a = a.m51349a(streamConfigurationMap, i10)) != null && sizeArrM51349a.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrM51349a), c9823e);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), c9823e);
    }

    /* JADX INFO: renamed from: B */
    public final int m51304B(List<AbstractC8475g> list, boolean z10) {
        int iM51313O = Integer.MAX_VALUE;
        for (AbstractC8475g abstractC8475g : list) {
            iM51313O = m51313O(iM51313O, abstractC8475g.mo34811d(), abstractC8475g.mo34814g(), z10);
        }
        return iM51313O;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public List<SurfaceConfig> m51305C(d dVar, List<SurfaceConfig> list, Map<Integer, AbstractC8475g> map, Map<Integer, InterfaceC8492i4<?>> map2) {
        if (!C13457c5.m51203n(dVar)) {
            return null;
        }
        Iterator<C8558v3> it = this.f49179j.iterator();
        while (it.hasNext()) {
            final List<SurfaceConfig> listM35183d = it.next().m35183d(list);
            if (listM35183d != null) {
                boolean zM51195a = C13457c5.m51195a(map, map2, listM35183d);
                C13936e0 c13936e0 = new C13936e0(new Function0() { // from class: z.e5
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C13457c5.m51196c(this.f49087a.f49182m, listM35183d));
                    }
                });
                if (zM51195a && ((Boolean) c13936e0.getValue()).booleanValue()) {
                    return listM35183d;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final Size m51306G() {
        try {
            Size sizeM51307H = m51307H(Integer.parseInt(this.f49180k));
            if (sizeM51307H != null) {
                return sizeM51307H;
            }
        } catch (NumberFormatException unused) {
        }
        Size sizeM51308I = m51308I();
        return sizeM51308I != null ? sizeM51308I : C12393d.f45579d;
    }

    /* JADX INFO: renamed from: H */
    public final Size m51307H(int i10) {
        CamcorderProfile camcorderProfileMo51237a;
        int[] iArr = {1, 13, 10, 8, 12, 6, 5, 4};
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = iArr[i11];
            if (this.f49181l.mo51238b(i10, i12) && (camcorderProfileMo51237a = this.f49181l.mo51237a(i10, i12)) != null) {
                return new Size(camcorderProfileMo51237a.videoFrameWidth, camcorderProfileMo51237a.videoFrameHeight);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    public final Size m51308I() {
        Size[] outputSizes;
        try {
            outputSizes = this.f49182m.m13e().m96h().getOutputSizes(MediaRecorder.class);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null) {
            return null;
        }
        Arrays.sort(outputSizes, new C9823e(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = C12393d.f45581f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public SurfaceStreamSpecQueryResult m51309K(int i10, List<AbstractC8475g> list, Map<InterfaceC8492i4<?>, List<Size>> map, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean zM51316T;
        Range<Integer> rangeM51312N;
        m51319X();
        boolean zM51514l = C13536m4.m51514l(list, map.keySet());
        Map<InterfaceC8492i4<?>, List<Size>> mapM51518d = zM51514l ? this.f49168C.m51518d(map) : map;
        ArrayList arrayList = new ArrayList(mapM51518d.keySet());
        List<Integer> listM51297R = m51297R(arrayList);
        Map<InterfaceC8492i4<?>, C5526k0> mapM51601g = this.f49167B.m51601g(list, arrayList, listM51297R);
        C5555r1.m25289a("SupportedSurfaceCombination", "resolvedDynamicRanges = " + mapM51601g);
        boolean zM51299U = m51299U(list, mapM51518d);
        if (z13) {
            rangeM51312N = AbstractC8548t3.f32666a;
            zM51316T = false;
        } else {
            zM51316T = m51316T(list, arrayList);
            rangeM51312N = m51312N(list, arrayList, listM51297R, zM51316T);
        }
        Range<Integer> range = rangeM51312N;
        boolean z14 = zM51316T;
        C5555r1.m25289a("SupportedSurfaceCombination", "getSuggestedStreamSpecifications: isPreviewStabilizationOn = " + z10 + ", mIsPreviewStabilizationSupported = " + this.f49191v + ", isFeatureComboInvocation = " + z12);
        if (z10 && !this.f49191v && z12) {
            throw new IllegalArgumentException("Preview stabilization is not supported by the camera.");
        }
        return m51320Y(m51345w(mapM51601g.values(), range, z10, zM51299U, z12), m51330h(i10, z11, mapM51601g, z10, zM51299U, zM51514l, z12, false, range, z14), list, mapM51518d, arrayList, listM51297R, mapM51601g, z13);
    }

    /* JADX INFO: renamed from: L */
    public final List<C8558v3> m51310L(d dVar) {
        if (this.f49176g.containsKey(dVar)) {
            return this.f49176g.get(dVar);
        }
        List<C8558v3> arrayList = new ArrayList<>();
        if (dVar.mo51235k()) {
            if (this.f49175f.isEmpty()) {
                m51335m();
            }
            arrayList.addAll(this.f49175f);
        } else if (dVar.mo51234i()) {
            if (this.f49178i.isEmpty()) {
                m51341s();
            }
            if (dVar.mo51226a() == 0) {
                arrayList.addAll(this.f49178i);
            }
        } else if (dVar.mo51231f()) {
            if (this.f49174e.isEmpty()) {
                m51336n();
            }
            arrayList.addAll(this.f49174e);
        } else if (dVar.mo51227b() == 8) {
            int iMo51226a = dVar.mo51226a();
            if (iMo51226a == 1) {
                arrayList = this.f49172c;
            } else if (iMo51226a != 2) {
                arrayList.addAll(dVar.mo51232g() ? this.f49173d : this.f49170a);
            } else {
                arrayList.addAll(this.f49171b);
                arrayList.addAll(this.f49170a);
            }
        } else if (dVar.mo51227b() == 10 && dVar.mo51226a() == 0) {
            arrayList.addAll(this.f49177h);
        }
        this.f49176g.put(dVar, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: M */
    public final Pair<List<SurfaceConfig>, Integer> m51311M(d dVar, List<AbstractC8475g> list, List<Size> list2, List<InterfaceC8492i4<?>> list3, List<Integer> list4, int i10, Map<Integer, AbstractC8475g> map, Map<Integer, InterfaceC8492i4<?>> map2) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC8475g abstractC8475g : list) {
            arrayList.add(abstractC8475g.mo34815h());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), abstractC8475g);
            }
        }
        for (int i11 = 0; i11 < list2.size(); i11++) {
            Size size = list2.get(i11);
            InterfaceC8492i4<?> interfaceC8492i4 = list3.get(list4.get(i11).intValue());
            int iMo25495p = interfaceC8492i4.mo25495p();
            arrayList.add(SurfaceConfig.m35194l(iMo25495p, size, m51314P(iMo25495p), dVar.mo51226a(), dVar.mo51235k() ? SurfaceConfig.c.FEATURE_COMBINATION_TABLE : SurfaceConfig.c.CAPTURE_SESSION_TABLES, interfaceC8492i4.m34920W()));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), interfaceC8492i4);
            }
            i10 = m51313O(i10, interfaceC8492i4.mo25495p(), size, dVar.mo51231f());
        }
        return new Pair<>(arrayList, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: N */
    public final Range<Integer> m51312N(List<AbstractC8475g> list, List<InterfaceC8492i4<?>> list2, List<Integer> list3, boolean z10) {
        Range<Integer> rangeM51315Q = AbstractC8548t3.f32666a;
        Iterator<AbstractC8475g> it = list.iterator();
        while (it.hasNext()) {
            rangeM51315Q = m51315Q(it.next().mo34816i(), rangeM51315Q, z10);
        }
        Iterator<Integer> it2 = list3.iterator();
        while (it2.hasNext()) {
            Range<Integer> rangeM34929z = list2.get(it2.next().intValue()).m34929z(AbstractC8548t3.f32666a);
            Objects.requireNonNull(rangeM34929z);
            rangeM51315Q = m51315Q(rangeM34929z, rangeM51315Q, z10);
        }
        return rangeM51315Q;
    }

    /* JADX INFO: renamed from: O */
    public final int m51313O(int i10, int i11, Size size, boolean z10) {
        return Math.min(i10, m51347y(i11, size, z10));
    }

    /* JADX INFO: renamed from: P */
    public AbstractC8568x3 m51314P(int i10) {
        if (!this.f49193x.contains(Integer.valueOf(i10))) {
            m51325c0(this.f49192w.mo35136n(), C12393d.f45580e, i10);
            m51325c0(this.f49192w.mo35135l(), C12393d.f45582g, i10);
            m51323b0(this.f49192w.mo35132h(), i10, null);
            m51323b0(this.f49192w.mo35131f(), i10, C9818a.f36961a);
            m51323b0(this.f49192w.mo35130d(), i10, C9818a.f36963c);
            m51327d0(this.f49192w.mo35137p(), i10);
            this.f49193x.add(Integer.valueOf(i10));
        }
        return this.f49192w;
    }

    /* JADX INFO: renamed from: Q */
    public final Range<Integer> m51315Q(Range<Integer> range, Range<Integer> range2, boolean z10) {
        Range<Integer> range3 = AbstractC8548t3.f32666a;
        if (range3.equals(range2) && range3.equals(range)) {
            return range3;
        }
        if (range3.equals(range2)) {
            return range;
        }
        if (range3.equals(range)) {
            return range2;
        }
        if (z10) {
            C12778g.m48590j(range == range2, "All targetFrameRate should be the same if strict fps is required");
            return range;
        }
        try {
            return range2.intersect(range);
        } catch (IllegalArgumentException unused) {
            return range2;
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m51316T(List<AbstractC8475g> list, List<InterfaceC8492i4<?>> list2) {
        Iterator<AbstractC8475g> it = list.iterator();
        Boolean boolValueOf = null;
        while (it.hasNext()) {
            boolValueOf = Boolean.valueOf(m51344v(it.next().mo34817j(), boolValueOf));
        }
        Iterator<InterfaceC8492i4<?>> it2 = list2.iterator();
        while (it2.hasNext()) {
            boolValueOf = Boolean.valueOf(m51344v(it2.next().m34916H(), boolValueOf));
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m51317V(d dVar, List<AbstractC8475g> list, Map<InterfaceC8492i4<?>, List<Size>> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC8475g> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo34815h());
        }
        C9823e c9823e = new C9823e();
        for (InterfaceC8492i4<?> interfaceC8492i4 : map.keySet()) {
            List<Size> list2 = map.get(interfaceC8492i4);
            C12778g.m48582b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + interfaceC8492i4 + ".");
            Size size = (Size) Collections.min(list2, c9823e);
            int iMo25495p = interfaceC8492i4.mo25495p();
            arrayList.add(SurfaceConfig.m35194l(iMo25495p, size, m51314P(iMo25495p), dVar.mo51226a(), SurfaceConfig.c.CAPTURE_SESSION_TABLES, interfaceC8492i4.m34920W()));
        }
        Map<SurfaceConfig, C5526k0> map2 = Collections.EMPTY_MAP;
        List<InterfaceC8492i4<?>> list3 = Collections.EMPTY_LIST;
        return m51328e(dVar, arrayList, map2, list3, list3);
    }

    /* JADX INFO: renamed from: W */
    public final void m51318W(d dVar, Range<Integer> range, Size size, int i10, EnumC8553u3 enumC8553u3, boolean z10, Map<SurfaceConfig.b, Set<Integer>> map, List<Size> list) {
        SurfaceConfig.b configSize = SurfaceConfig.m35194l(i10, size, m51314P(i10), dVar.mo51226a(), dVar.mo51235k() ? SurfaceConfig.c.FEATURE_COMBINATION_TABLE : SurfaceConfig.c.CAPTURE_SESSION_TABLES, enumC8553u3).getConfigSize();
        Range<Integer> range2 = AbstractC8548t3.f32666a;
        int iM51347y = (!range2.equals(range) || z10) ? m51347y(i10, size, dVar.mo51231f()) : Integer.MAX_VALUE;
        if (dVar.mo51230e()) {
            if (configSize == SurfaceConfig.b.f32737q) {
                return;
            }
            if (!range2.equals(range) && iM51347y < ((Integer) range.getUpper()).intValue()) {
                return;
            }
        }
        Set<Integer> hashSet = map.get(configSize);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            map.put(configSize, hashSet);
        }
        if (hashSet.contains(Integer.valueOf(iM51347y))) {
            return;
        }
        list.add(size);
        hashSet.add(Integer.valueOf(iM51347y));
    }

    /* JADX INFO: renamed from: X */
    public final void m51319X() {
        this.f49194y.m51585g();
        if (this.f49192w == null) {
            m51340r();
        } else {
            this.f49192w = AbstractC8568x3.m35222a(this.f49192w.mo35129b(), this.f49192w.mo35136n(), this.f49194y.m51584f(), this.f49192w.mo35135l(), this.f49192w.mo35134j(), this.f49192w.mo35132h(), this.f49192w.mo35131f(), this.f49192w.mo35130d(), this.f49192w.mo35137p());
        }
    }

    /* JADX INFO: renamed from: Y */
    public final SurfaceStreamSpecQueryResult m51320Y(c cVar, d dVar, List<AbstractC8475g> list, Map<InterfaceC8492i4<?>, List<Size>> map, List<InterfaceC8492i4<?>> list2, List<Integer> list3, Map<InterfaceC8492i4<?>, C5526k0> map2, boolean z10) {
        C5555r1.m25289a("SupportedSurfaceCombination", "resolveSpecsByCheckingMethod: checkingMethod = " + cVar);
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 1) {
            return m51321Z(m51330h(dVar.mo51226a(), dVar.mo51229d(), map2, dVar.mo51232g(), dVar.mo51234i(), dVar.mo51231f(), dVar.mo51230e(), true, dVar.mo51228c(), dVar.mo51233h()), list, map, list2, list3, map2, z10);
        }
        if (iOrdinal != 2) {
            return m51321Z(dVar, list, map, list2, list3, map2, z10);
        }
        try {
            return m51321Z(dVar, list, map, list2, list3, map2, z10);
        } catch (IllegalArgumentException e10) {
            C5555r1.m25290b("SupportedSurfaceCombination", "Failed to find a supported combination without feature combo, trying again with feature combo", e10);
            return m51321Z(m51330h(dVar.mo51226a(), dVar.mo51229d(), map2, dVar.mo51232g(), dVar.mo51234i(), dVar.mo51231f(), dVar.mo51230e(), true, dVar.mo51228c(), dVar.mo51233h()), list, map, list2, list3, map2, z10);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final SurfaceStreamSpecQueryResult m51321Z(d dVar, List<AbstractC8475g> list, Map<InterfaceC8492i4<?>, List<Size>> map, List<InterfaceC8492i4<?>> list2, List<Integer> list3, Map<InterfaceC8492i4<?>, C5526k0> map2, boolean z10) {
        HashMap map3;
        HashMap map4;
        int i10;
        List<AbstractC8475g> list4 = list;
        List<InterfaceC8492i4<?>> list5 = list2;
        C5555r1.m25289a("SupportedSurfaceCombination", "resolveSpecsBySettings: featureSettings = " + dVar);
        if (!dVar.mo51235k() && !m51317V(dVar, list, map)) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f49180k + ".  May be attempting to bind too many use cases. Existing surfaces: " + list4 + ". New configs: " + list5 + ". GroupableFeature settings: " + dVar);
        }
        Map<InterfaceC8492i4<?>, List<Size>> mapM51331i = m51331i(map, dVar, z10);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = list3.iterator();
        while (it.hasNext()) {
            InterfaceC8492i4<?> interfaceC8492i4 = list5.get(it.next().intValue());
            List<Size> list6 = mapM51331i.get(interfaceC8492i4);
            if (list6 == null) {
                list6 = Collections.EMPTY_LIST;
            }
            arrayList.add(m51324c(list6, interfaceC8492i4.mo25495p()));
        }
        List<List<Size>> listM51524j = dVar.mo51231f() ? this.f49168C.m51524j(arrayList) : m51343u(arrayList);
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        boolean zM51197d = C13457c5.m51197d(list4, list5);
        int iM51304B = m51304B(list4, dVar.mo51231f());
        List<SurfaceConfig> listM51305C = null;
        if (!this.f49188s || zM51197d) {
            map3 = map7;
            map4 = map8;
            i10 = iM51304B;
        } else {
            Iterator<List<Size>> it2 = listM51524j.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    map3 = map7;
                    map4 = map8;
                    i10 = iM51304B;
                    break;
                }
                Pair<List<SurfaceConfig>, Integer> pairM51311M = m51311M(dVar, list4, it2.next(), list5, list3, iM51304B, map7, map8);
                map3 = map7;
                map4 = map8;
                i10 = iM51304B;
                listM51305C = m51305C(dVar, (List) pairM51311M.first, map3, map4);
                if (listM51305C != null) {
                    break;
                }
                map3.clear();
                map4.clear();
                list5 = list2;
                map7 = map3;
                iM51304B = i10;
                list4 = list;
                map8 = map4;
            }
            C5555r1.m25289a("SupportedSurfaceCombination", "orderedSurfaceConfigListForStreamUseCase = " + listM51305C);
        }
        List<SurfaceConfig> list7 = listM51305C;
        HashMap map9 = map3;
        HashMap map10 = map4;
        b bVarM51332j = m51332j(dVar, list, list2, list3, listM51524j, list7, map2, i10, z10);
        C5555r1.m25289a("SupportedSurfaceCombination", "resolveSpecsBySettings: bestSizesAndFps = " + bVarM51332j);
        List<Size> listMo51220a = bVarM51332j.mo51220a();
        int iMo51223d = bVarM51332j.mo51223d();
        List<Size> listMo51221b = bVarM51332j.mo51221b();
        int iMo51224e = bVarM51332j.mo51224e();
        int iMo51222c = bVarM51332j.mo51222c();
        if (listMo51220a == null) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f49180k + " and Hardware level: " + this.f49184o + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
        }
        Range<Integer> rangeM51346x = AbstractC8548t3.f32666a;
        if (rangeM51346x.equals(dVar.mo51228c())) {
            iMo51222c = iMo51222c;
            if (dVar.mo51231f()) {
                rangeM51346x = m51346x(C13536m4.f49339f, iMo51223d, this.f49168C.m51520f(listMo51220a));
            }
        } else {
            Range<Integer>[] rangeArrM51520f = dVar.mo51231f() ? this.f49168C.m51520f(listMo51220a) : (Range[]) this.f49182m.m9a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            Range<Integer> rangeM51346x2 = m51346x(dVar.mo51228c(), iMo51223d, rangeArrM51520f);
            if (dVar.mo51230e() || dVar.mo51233h()) {
                C12778g.m48582b(rangeM51346x2.equals(dVar.mo51228c()), "Target FPS range " + dVar.mo51228c() + " is not supported. Max FPS supported by the calculated best combination: " + iMo51223d + ". Calculated best FPS range for device: " + rangeM51346x2 + ". Device supported FPS ranges: " + Arrays.toString(rangeArrM51520f));
            }
            rangeM51346x = rangeM51346x2;
        }
        Iterator<InterfaceC8492i4<?>> it3 = list2.iterator();
        while (it3.hasNext()) {
            InterfaceC8492i4<?> next = it3.next();
            Iterator<InterfaceC8492i4<?>> it4 = it3;
            AbstractC8548t3.a aVarMo35120h = AbstractC8548t3.m35138a(listMo51220a.get(list3.indexOf(Integer.valueOf(list2.indexOf(next))))).mo35119g(dVar.mo51231f() ? 1 : 0).mo35114b((C5526k0) C12778g.m48587g(map2.get(next))).mo35116d(C13457c5.m51198e(next)).mo35120h(dVar.mo51229d());
            if (!AbstractC8548t3.f32666a.equals(rangeM51346x)) {
                aVarMo35120h.mo35115c(rangeM51346x);
            }
            map6.put(next, aVarMo35120h.mo35113a());
            it3 = it4;
        }
        if (list7 != null && iMo51223d == iMo51224e && listMo51220a.size() == listMo51221b.size()) {
            for (int i11 = 0; i11 < listMo51220a.size(); i11++) {
                if (listMo51220a.get(i11).equals(listMo51221b.get(i11))) {
                }
            }
            if (!C13457c5.m51200k(this.f49182m, list, map6, map5)) {
                C13457c5.m51201l(map6, map5, map9, map10, list7);
            }
        }
        return new SurfaceStreamSpecQueryResult(map6, map5, iMo51222c);
    }

    /* JADX INFO: renamed from: a0 */
    public SurfaceConfig m51322a0(int i10, int i11, Size size, EnumC8553u3 enumC8553u3) {
        return SurfaceConfig.m35194l(i11, size, m51314P(i11), i10, SurfaceConfig.c.CAPTURE_SESSION_TABLES, enumC8553u3);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m51323b0(Map<Integer, Size> map, int i10, Rational rational) {
        Size sizeM51303A = m51303A(this.f49182m.m13e().m96h(), i10, true, rational);
        if (sizeM51303A != null) {
            map.put(Integer.valueOf(i10), sizeM51303A);
        }
    }

    /* JADX INFO: renamed from: c */
    public List<Size> m51324c(List<Size> list, int i10) {
        Rational rational;
        int iM18602a = this.f49195z.m18602a(this.f49180k, this.f49182m);
        if (iM18602a == 0) {
            rational = C9818a.f36961a;
        } else if (iM18602a != 1) {
            rational = null;
            if (iM18602a == 2) {
                Size sizeM35225g = m51314P(Barcode.FORMAT_QR_CODE).m35225g(Barcode.FORMAT_QR_CODE);
                if (sizeM35225g != null) {
                    rational = new Rational(sizeM35225g.getWidth(), sizeM35225g.getHeight());
                }
            } else if (iM18602a != 3) {
                throw new AssertionError("Undefined targetAspectRatio: " + iM18602a);
            }
        } else {
            rational = C9818a.f36963c;
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (C9818a.m39229a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.f49166A.m18598a(SurfaceConfig.m35192f(i10), list);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m51325c0(Map<Integer, Size> map, Size size, int i10) {
        if (this.f49187r) {
            Size sizeM51303A = m51303A(this.f49182m.m13e().m96h(), i10, false, null);
            Integer numValueOf = Integer.valueOf(i10);
            if (sizeM51303A != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeM51303A), new C9823e());
            }
            map.put(numValueOf, size);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m51326d() {
    }

    /* JADX INFO: renamed from: d0 */
    public final void m51327d0(Map<Integer, Size> map, int i10) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f49189t || (streamConfigurationMap = (StreamConfigurationMap) this.f49182m.m9a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i10), m51303A(streamConfigurationMap, i10, true, null));
    }

    /* JADX INFO: renamed from: e */
    public boolean m51328e(d dVar, List<SurfaceConfig> list, Map<SurfaceConfig, C5526k0> map, List<InterfaceC8492i4<?>> list2, List<Integer> list3) {
        Iterator<C8558v3> it = m51310L(dVar).iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 = it.next().m35183d(list) != null;
            if (z10) {
                break;
            }
        }
        if (!z10 || !dVar.mo51235k()) {
            return z10;
        }
        C8523o3 c8523o3M51329g = m51329g(dVar, list, map, list2, list3);
        boolean zMo28527b = this.f49169D.mo28527b(c8523o3M51329g);
        Iterator<AbstractC8551u1> it2 = c8523o3M51329g.m35024p().iterator();
        while (it2.hasNext()) {
            it2.next().mo35144d();
        }
        return zMo28527b;
    }

    /* JADX INFO: renamed from: g */
    public final C8523o3 m51329g(d dVar, List<SurfaceConfig> list, Map<SurfaceConfig, C5526k0> map, List<InterfaceC8492i4<?>> list2, List<Integer> list3) {
        Range<Integer> rangeMo51228c = dVar.mo51228c();
        C8523o3.h hVar = new C8523o3.h();
        for (int i10 = 0; i10 < list.size(); i10++) {
            SurfaceConfig surfaceConfig = list.get(i10);
            Size sizeM35197h = surfaceConfig.m35197h(m51314P(surfaceConfig.getImageFormat()));
            InterfaceC8492i4<?> interfaceC8492i4 = list2.get(list3.get(i10).intValue());
            C5526k0 c5526k0 = map.get(surfaceConfig);
            Objects.requireNonNull(c5526k0);
            C8523o3.b bVarM28526a = InterfaceC6709a.m28526a(interfaceC8492i4, sizeM35197h, c5526k0);
            bVarM28526a.m35050v(AbstractC8548t3.f32666a.equals(rangeMo51228c) ? FpsRangeFeature.f27375k : rangeMo51228c);
            if (dVar.mo51232g()) {
                bVarM28526a.m35054z(2);
            }
            hVar.m35072b(bVarM28526a.m35045p());
            C12778g.m48590j(hVar.m35077g(), "Cannot create a combined SessionConfig for feature combo after adding " + interfaceC8492i4 + " with " + surfaceConfig + " due to [" + hVar.m35075e() + "]; surfaceConfigList = " + list + ", featureSettings = " + dVar + ", newUseCaseConfigs = " + list2);
        }
        return hVar.m35073c();
    }

    /* JADX INFO: renamed from: h */
    public final d m51330h(int i10, boolean z10, Map<InterfaceC8492i4<?>, C5526k0> map, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range<Integer> range, boolean z16) {
        int iM51296J = m51296J(map);
        if (i10 != 0 && z12) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f49180k, C8530q0.m35087a(i10)));
        }
        if (i10 != 0 && iM51296J == 10) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f49180k, C8530q0.m35087a(i10)));
        }
        if (i10 != 0 && z14) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Feature combination query is not currently supported in %s camera mode.", this.f49180k, C8530q0.m35087a(i10)));
        }
        if (z13 && z14) {
            throw new IllegalArgumentException("High-speed session is not supported with feature combination");
        }
        if (z13 && !this.f49168C.m51526m()) {
            throw new IllegalArgumentException("High-speed session is not supported on this device.");
        }
        if (z14 && range == AbstractC8548t3.f32666a && z15) {
            range = FpsRangeFeature.f27375k;
        }
        return d.m51352j(i10, z10, iM51296J, z11, z12, z13, z14, z15, range, z16);
    }

    /* JADX INFO: renamed from: i */
    public Map<InterfaceC8492i4<?>, List<Size>> m51331i(Map<InterfaceC8492i4<?>, List<Size>> map, d dVar, boolean z10) {
        HashMap map2 = new HashMap();
        for (InterfaceC8492i4<?> interfaceC8492i4 : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            List<Size> list = map.get(interfaceC8492i4);
            Objects.requireNonNull(list);
            Iterator<Size> it = list.iterator();
            while (it.hasNext()) {
                m51318W(dVar, dVar.mo51228c(), it.next(), interfaceC8492i4.mo25495p(), interfaceC8492i4.m34920W(), z10, map3, arrayList);
            }
            map2.put(interfaceC8492i4, arrayList);
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0112 A[PHI: r6 r7 r10
      0x0112: PHI (r6v2 boolean) = (r6v1 boolean), (r6v1 boolean), (r6v1 boolean), (r6v3 boolean) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r7v3 int) = (r7v1 int), (r7v1 int), (r7v5 int), (r7v6 int) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r10v3 java.util.List<android.util.Size>) = 
      (r10v1 java.util.List<android.util.Size>)
      (r10v1 java.util.List<android.util.Size>)
      (r10v5 java.util.List<android.util.Size>)
      (r10v6 java.util.List<android.util.Size>)
     binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final b m51332j(final d dVar, List<AbstractC8475g> list, final List<InterfaceC8492i4<?>> list2, final List<Integer> list3, List<List<Size>> list4, List<SurfaceConfig> list5, Map<InterfaceC8492i4<?>, C5526k0> map, int i10, boolean z10) {
        d dVar2;
        Range<Integer> rangeMo51228c = dVar.mo51228c();
        Iterator<List<Size>> it = list4.iterator();
        int i11 = Integer.MAX_VALUE;
        boolean z11 = false;
        int i12 = Integer.MAX_VALUE;
        boolean z12 = false;
        int i13 = Integer.MAX_VALUE;
        List<Size> list6 = null;
        List<Size> list7 = null;
        while (true) {
            if (!it.hasNext()) {
                dVar2 = dVar;
                break;
            }
            List<Size> next = it.next();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            Pair<List<SurfaceConfig>, Integer> pairM51311M = m51311M(dVar, list, next, list2, list3, i10, map2, map3);
            final List<SurfaceConfig> list8 = (List) pairM51311M.first;
            int iIntValue = ((Integer) pairM51311M.second).intValue();
            boolean zM51298S = m51298S(i10, rangeMo51228c, iIntValue);
            final HashMap map4 = new HashMap();
            Iterator<List<Size>> it2 = it;
            int i14 = 0;
            while (i14 < list8.size()) {
                SurfaceConfig surfaceConfig = list8.get(i14);
                C5526k0 c5526k0Mo34810c = C5526k0.f21668c;
                int i15 = i14;
                if (map2.containsKey(Integer.valueOf(i15))) {
                    AbstractC8475g abstractC8475g = map2.get(Integer.valueOf(i15));
                    Objects.requireNonNull(abstractC8475g);
                    c5526k0Mo34810c = abstractC8475g.mo34810c();
                } else {
                    if (map3.containsKey(Integer.valueOf(i15))) {
                        InterfaceC8492i4<?> interfaceC8492i4 = map3.get(Integer.valueOf(i15));
                        Objects.requireNonNull(interfaceC8492i4);
                        c5526k0Mo34810c = map.get(interfaceC8492i4);
                    }
                    map4.put(surfaceConfig, c5526k0Mo34810c);
                    i14 = i15 + 1;
                }
                map4.put(surfaceConfig, c5526k0Mo34810c);
                i14 = i15 + 1;
            }
            C13936e0 c13936e0 = new C13936e0(new Function0() { // from class: z.f5
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(this.f49104a.m51328e(dVar, list8, map4, list2, list3));
                }
            });
            if (z10 && ((Boolean) c13936e0.getValue()).booleanValue() && (i11 == Integer.MAX_VALUE || i11 < iIntValue)) {
                i11 = iIntValue;
            }
            if (!z11 && ((Boolean) c13936e0.getValue()).booleanValue()) {
                if (i12 == Integer.MAX_VALUE || i12 < iIntValue) {
                    i12 = iIntValue;
                    list6 = next;
                }
                if (!zM51298S) {
                    if (list5 == null) {
                    }
                    it = it2;
                } else {
                    if (z12 && !z10) {
                        dVar2 = dVar;
                        i12 = iIntValue;
                        list6 = next;
                        break;
                    }
                    z11 = true;
                    i12 = iIntValue;
                    list6 = next;
                    if (list5 == null) {
                    }
                    it = it2;
                }
            } else {
                if (list5 == null && !z12) {
                    dVar2 = dVar;
                    if (m51305C(dVar2, list8, map2, map3) != null) {
                        if (i13 == Integer.MAX_VALUE || i13 < iIntValue) {
                            i13 = iIntValue;
                            list7 = next;
                        }
                        if (!zM51298S) {
                            continue;
                        } else {
                            if (z11 && !z10) {
                                i13 = iIntValue;
                                list7 = next;
                                break;
                            }
                            z12 = true;
                            i13 = iIntValue;
                            list7 = next;
                        }
                    } else {
                        continue;
                    }
                }
                it = it2;
            }
        }
        return (!dVar2.mo51230e() || AbstractC8548t3.f32666a.equals(rangeMo51228c) || (i12 != Integer.MAX_VALUE && i12 >= ((Integer) rangeMo51228c.getUpper()).intValue())) ? b.m51350f(list6, list7, i12, i13, i11) : b.m51350f(null, null, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: k */
    public final void m51333k() {
        this.f49177h.addAll(C13504i4.m51445e());
    }

    /* JADX INFO: renamed from: l */
    public final void m51334l() {
        this.f49172c.addAll(C13504i4.m51447g());
    }

    /* JADX INFO: renamed from: m */
    public final void m51335m() {
        this.f49175f.addAll(C13504i4.m51443c());
    }

    /* JADX INFO: renamed from: n */
    public final void m51336n() {
        if (this.f49168C.m51526m()) {
            this.f49174e.clear();
            Size sizeM51523i = this.f49168C.m51523i();
            if (sizeM51523i != null) {
                this.f49174e.addAll(C13504i4.m51442b(sizeM51523i, m51314P(34)));
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m51337o() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f49173d.addAll(C13504i4.m51452l());
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m51338p() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f49179j.addAll(C13504i4.m51454n());
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m51339q() {
        this.f49170a.addAll(C13504i4.m51444d(this.f49184o, this.f49185p, this.f49186q));
        this.f49170a.addAll(this.f49183n.m18567a(this.f49180k));
    }

    /* JADX INFO: renamed from: r */
    public final void m51340r() {
        this.f49192w = AbstractC8568x3.m35222a(C12393d.f45578c, new HashMap(), this.f49194y.m51584f(), new HashMap(), m51306G(), new HashMap(), new HashMap(), new HashMap(), new HashMap());
    }

    /* JADX INFO: renamed from: s */
    public final void m51341s() {
        this.f49178i.addAll(C13504i4.m51455o());
    }

    /* JADX INFO: renamed from: t */
    public final void m51342t() {
        this.f49171b.addAll(C13504i4.m51456p());
    }

    /* JADX INFO: renamed from: u */
    public final List<List<Size>> m51343u(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i11 = size;
        for (int i12 = 0; i12 < list.size(); i12++) {
            List<Size> list2 = list.get(i12);
            for (int i13 = 0; i13 < size; i13++) {
                ((List) arrayList.get(i13)).add(list2.get((i13 % i11) / size2));
            }
            if (i12 < list.size() - 1) {
                i11 = size2;
                size2 /= list.get(i12 + 1).size();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m51344v(boolean z10, Boolean bool) {
        if (bool == null || bool.booleanValue() == z10) {
            return z10;
        }
        throw new IllegalStateException("All isStrictFpsRequired should be the same");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX INFO: renamed from: w */
    public final c m51345w(Collection<C5526k0> collection, Range<Integer> range, boolean z10, boolean z11, boolean z12) {
        if (!z12) {
            return c.WITHOUT_FEATURE_COMBO;
        }
        ?? Contains = collection.contains(C5526k0.f21671f);
        int i10 = Contains;
        if (range != null) {
            i10 = Contains;
            if (((Integer) range.getUpper()).intValue() == 60) {
                i10 = Contains + 1;
            }
        }
        if (z10) {
            i10++;
        }
        if (z11) {
            i10++;
        }
        if (i10 > 1) {
            return c.WITH_FEATURE_COMBO;
        }
        return i10 == 1 ? c.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT : c.WITHOUT_FEATURE_COMBO;
    }

    /* JADX INFO: renamed from: x */
    public final Range<Integer> m51346x(Range<Integer> range, int i10, Range<Integer>[] rangeArr) {
        Range<Integer> rangeM51302f = AbstractC8548t3.f32666a;
        if (rangeM51302f.equals(range) || rangeArr == null) {
            return rangeM51302f;
        }
        Range<T> range2 = new Range<>(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i10)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i10)));
        int iM51295F = 0;
        for (Range<Integer> range3 : rangeArr) {
            Objects.requireNonNull(range3);
            if (i10 >= ((Integer) range3.getLower()).intValue()) {
                if (rangeM51302f.equals(AbstractC8548t3.f32666a)) {
                    rangeM51302f = range3;
                }
                if (range3.equals(range2)) {
                    return range3;
                }
                try {
                    int iM51295F2 = m51295F(range3.intersect(range2));
                    if (iM51295F == 0) {
                        iM51295F = iM51295F2;
                    } else {
                        if (iM51295F2 >= iM51295F) {
                            rangeM51302f = m51302f(range2, rangeM51302f, range3);
                            iM51295F = m51295F(range2.intersect(rangeM51302f));
                        }
                        range3 = rangeM51302f;
                    }
                } catch (IllegalArgumentException unused) {
                    if (iM51295F != 0 || (m51294E(range3, range2) >= m51294E(rangeM51302f, range2) && (m51294E(range3, range2) != m51294E(rangeM51302f, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeM51302f.getUpper()).intValue() && m51295F(range3) >= m51295F(rangeM51302f))))) {
                    }
                }
                rangeM51302f = range3;
            }
        }
        return rangeM51302f;
    }

    /* JADX INFO: renamed from: y */
    public final int m51347y(int i10, Size size, boolean z10) {
        C12778g.m48589i(!z10 || i10 == 34);
        return z10 ? this.f49168C.m51522h(size) : m51348z(this.f49182m, i10, size);
    }

    /* JADX INFO: renamed from: z */
    public final int m51348z(C0008c0 c0008c0, int i10, Size size) {
        C0044u0 c0044u0M13e = c0008c0.m13e();
        Objects.requireNonNull(c0044u0M13e);
        long jM94f = c0044u0M13e.m94f(i10, size);
        if (jM94f > 0) {
            return (int) (1.0E9d / jM94f);
        }
        if (!this.f49190u) {
            return Integer.MAX_VALUE;
        }
        C5555r1.m25300l("SupportedSurfaceCombination", "minFrameDuration: " + jM94f + " is invalid for imageFormat = " + i10 + ", size = " + size);
        return 0;
    }
}
