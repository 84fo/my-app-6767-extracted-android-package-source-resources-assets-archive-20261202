package p118f1;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p353p0.C9818a;
import p518w0.C12393d;

/* JADX INFO: renamed from: f1.z */
/* JADX INFO: loaded from: classes.dex */
public class C4848z {

    /* JADX INFO: renamed from: b */
    public static final Map<C4842x, Range<Integer>> f19478b;

    /* JADX INFO: renamed from: c */
    public static final Map<Integer, Rational> f19479c;

    /* JADX INFO: renamed from: a */
    public final Map<a, List<Size>> f19480a = new HashMap();

    /* JADX INFO: renamed from: f1.z$a */
    public static abstract class a {
        /* JADX INFO: renamed from: c */
        public static a m23003c(C4842x c4842x, int i10) {
            return new C4797i(c4842x, i10);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo22720a();

        /* JADX INFO: renamed from: b */
        public abstract C4842x mo22721b();
    }

    static {
        HashMap map = new HashMap();
        f19478b = map;
        map.put(C4842x.f19462d, Range.create(2160, 4319));
        map.put(C4842x.f19461c, Range.create(1080, 1439));
        map.put(C4842x.f19460b, Range.create(720, 1079));
        map.put(C4842x.f19459a, Range.create(241, 719));
        HashMap map2 = new HashMap();
        f19479c = map2;
        map2.put(0, C9818a.f36961a);
        map2.put(1, C9818a.f36963c);
    }

    public C4848z(List<Size> list, Map<C4842x, Size> map) {
        for (C4842x c4842x : f19478b.keySet()) {
            this.f19480a.put(a.m23003c(c4842x, -1), new ArrayList());
            Iterator<Integer> it = f19479c.keySet().iterator();
            while (it.hasNext()) {
                this.f19480a.put(a.m23003c(c4842x, it.next().intValue()), new ArrayList());
            }
        }
        m22998b(map);
        m22999c(list);
        m23002h(map);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m22995a(int i10, Size size, Size size2) {
        return Math.abs(C12393d.m47851c(size) - i10) - Math.abs(C12393d.m47851c(size2) - i10);
    }

    /* JADX INFO: renamed from: d */
    public static Integer m22996d(Size size) {
        for (Map.Entry<Integer, Rational> entry : f19479c.entrySet()) {
            if (C9818a.m39230b(size, entry.getValue(), C12393d.f45577b)) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static C4842x m22997e(Size size) {
        for (Map.Entry<C4842x, Range<Integer>> entry : f19478b.entrySet()) {
            if (entry.getValue().contains(Integer.valueOf(size.getHeight()))) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m22998b(Map<C4842x, Size> map) {
        for (Map.Entry<C4842x, Size> entry : map.entrySet()) {
            List<Size> listM23000f = m23000f(entry.getKey(), -1);
            Objects.requireNonNull(listM23000f);
            listM23000f.add(entry.getValue());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m22999c(List<Size> list) {
        Integer numM22996d;
        for (Size size : list) {
            C4842x c4842xM22997e = m22997e(size);
            if (c4842xM22997e != null && (numM22996d = m22996d(size)) != null) {
                List<Size> listM23000f = m23000f(c4842xM22997e, numM22996d.intValue());
                Objects.requireNonNull(listM23000f);
                listM23000f.add(size);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final List<Size> m23000f(C4842x c4842x, int i10) {
        return this.f19480a.get(a.m23003c(c4842x, i10));
    }

    /* JADX INFO: renamed from: g */
    public List<Size> m23001g(C4842x c4842x, int i10) {
        List<Size> listM23000f = m23000f(c4842x, i10);
        return listM23000f != null ? new ArrayList(listM23000f) : new ArrayList(0);
    }

    /* JADX INFO: renamed from: h */
    public final void m23002h(Map<C4842x, Size> map) {
        for (Map.Entry<a, List<Size>> entry : this.f19480a.entrySet()) {
            Size size = map.get(entry.getKey().mo22721b());
            if (size != null) {
                final int iM47851c = C12393d.m47851c(size);
                Collections.sort(entry.getValue(), new Comparator() { // from class: f1.y
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return C4848z.m22995a(iM47851c, (Size) obj, (Size) obj2);
                    }
                });
            }
        }
    }
}
