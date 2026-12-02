package p298n1;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p144g0.C5526k0;
import p297n0.InterfaceC8442a2;
import p549x2.C12778g;

/* JADX INFO: renamed from: n1.b */
/* JADX INFO: loaded from: classes.dex */
public class C8580b {

    /* JADX INFO: renamed from: a */
    public static final Map<Integer, Set<Integer>> f32807a;

    /* JADX INFO: renamed from: b */
    public static final Map<Integer, Set<Integer>> f32808b;

    /* JADX INFO: renamed from: c */
    public static final Map<Integer, Integer> f32809c;

    /* JADX INFO: renamed from: d */
    public static final Map<Integer, Integer> f32810d;

    /* JADX INFO: renamed from: e */
    public static final Map<String, Map<C5526k0, Integer>> f32811e;

    static {
        HashMap map = new HashMap();
        f32807a = map;
        HashMap map2 = new HashMap();
        f32808b = map2;
        HashMap map3 = new HashMap();
        f32809c = map3;
        HashMap map4 = new HashMap();
        f32810d = map4;
        HashMap map5 = new HashMap();
        f32811e = map5;
        map.put(8, new HashSet(Collections.singletonList(8)));
        map.put(10, new HashSet(Collections.singletonList(10)));
        map.put(0, new HashSet(Arrays.asList(8, 10)));
        map2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        map2.put(1, new HashSet(Collections.singletonList(0)));
        map2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        map2.put(3, new HashSet(Collections.singletonList(1)));
        map2.put(4, new HashSet(Collections.singletonList(2)));
        map2.put(5, new HashSet(Collections.singletonList(3)));
        map2.put(6, new HashSet(Collections.singletonList(4)));
        map3.put(8, 8);
        map3.put(10, 10);
        map4.put(0, 1);
        map4.put(1, 3);
        map4.put(2, 4);
        map4.put(3, 5);
        map4.put(4, 6);
        HashMap map6 = new HashMap();
        C5526k0 c5526k0 = C5526k0.f21669d;
        map6.put(c5526k0, 1);
        C5526k0 c5526k1 = C5526k0.f21671f;
        map6.put(c5526k1, 2);
        C5526k0 c5526k2 = C5526k0.f21672g;
        Integer numValueOf = Integer.valueOf(Barcode.FORMAT_AZTEC);
        map6.put(c5526k2, numValueOf);
        C5526k0 c5526k3 = C5526k0.f21673h;
        map6.put(c5526k3, 8192);
        HashMap map7 = new HashMap();
        map7.put(c5526k0, 1);
        map7.put(c5526k1, 2);
        map7.put(c5526k2, numValueOf);
        map7.put(c5526k3, 8192);
        HashMap map8 = new HashMap();
        map8.put(c5526k0, 1);
        map8.put(c5526k1, 4);
        map8.put(c5526k2, numValueOf);
        map8.put(c5526k3, 16384);
        HashMap map9 = new HashMap();
        map9.put(C5526k0.f21674i, Integer.valueOf(Barcode.FORMAT_QR_CODE));
        map9.put(C5526k0.f21675j, Integer.valueOf(Barcode.FORMAT_UPC_A));
        map5.put("video/hevc", map6);
        map5.put("video/av01", map7);
        map5.put("video/x-vnd.on2.vp9", map8);
        map5.put("video/dolby-vision", map9);
    }

    /* JADX INFO: renamed from: a */
    public static int m35283a(String str, C5526k0 c5526k0) {
        Integer num;
        Map<C5526k0, Integer> map = f32811e.get(str);
        if (map == null || (num = map.get(c5526k0)) == null) {
            return -1;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: b */
    public static Set<Integer> m35284b(C5526k0 c5526k0) {
        Set<Integer> set = f32807a.get(Integer.valueOf(c5526k0.m25244a()));
        return set == null ? Collections.EMPTY_SET : set;
    }

    /* JADX INFO: renamed from: c */
    public static Set<Integer> m35285c(C5526k0 c5526k0) {
        Set<Integer> set = f32808b.get(Integer.valueOf(c5526k0.m25245b()));
        return set == null ? Collections.EMPTY_SET : set;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m35286d(int i10, C5526k0 c5526k0) {
        Set<Integer> set = f32807a.get(Integer.valueOf(c5526k0.m25244a()));
        return set != null && set.contains(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m35287e(int i10, C5526k0 c5526k0) {
        Set<Integer> set = f32808b.get(Integer.valueOf(c5526k0.m25245b()));
        return set != null && set.contains(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m35288f(InterfaceC8442a2.c cVar, C5526k0 c5526k0) {
        return m35286d(cVar.mo34702b(), c5526k0) && m35287e(cVar.mo34707g(), c5526k0);
    }

    /* JADX INFO: renamed from: g */
    public static int m35289g(int i10) {
        Map<Integer, Integer> map = f32809c;
        C12778g.m48581a(map.containsKey(Integer.valueOf(i10)));
        Integer num = map.get(Integer.valueOf(i10));
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: h */
    public static int m35290h(int i10) {
        Map<Integer, Integer> map = f32810d;
        C12778g.m48581a(map.containsKey(Integer.valueOf(i10)));
        Integer num = map.get(Integer.valueOf(i10));
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
