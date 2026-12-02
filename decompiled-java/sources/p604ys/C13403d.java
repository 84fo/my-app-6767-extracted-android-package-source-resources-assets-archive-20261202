package p604ys;

import at.SingleNestedValue;
import com.github.luben.zstd.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.C7256f0;

/* JADX INFO: renamed from: ys.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0086\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\t\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005*\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005*\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005*\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0011R*\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00050\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018¨\u0006\u001a"}, m29992d2 = {"Lys/d;", BuildConfig.FLAVOR, "<init>", "()V", "key", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;)Ljava/util/List;", BuildConfig.FLAVOR, "value", BuildConfig.FLAVOR, "c", "(I)[Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(D)[Ljava/lang/Object;", "f", "(Ljava/util/List;)Ljava/util/List;", BuildConfig.FLAVOR, "d", "e", "Ljava/io/Serializable;", "g", BuildConfig.FLAVOR, "Ljava/util/Map;", "tableOfTruth", "core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13403d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13403d f48941a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<Object, List<Object>> tableOfTruth;

    static {
        C13403d c13403d = new C13403d();
        f48941a = c13403d;
        Boolean bool = Boolean.TRUE;
        C7256f0 c7256f0 = new C7256f0(2);
        c7256f0.m30354a(bool);
        c7256f0.m30355b(c13403d.m51080c(1));
        Pair pairM52708a = C13951s.m52708a(bool, C7220p.m30218n(c7256f0.m30357d(new Object[c7256f0.m30356c()])));
        Boolean bool2 = Boolean.FALSE;
        C7256f0 c7256f1 = new C7256f0(7);
        c7256f1.m30354a(bool2);
        c7256f1.m30355b(c13403d.m51080c(0));
        c7256f1.m30354a(BuildConfig.FLAVOR);
        c7256f1.m30354a(C7220p.m30215k());
        c7256f1.m30354a(new SingleNestedValue(C7220p.m30215k()));
        c7256f1.m30354a(new SingleNestedValue(BuildConfig.FLAVOR));
        c7256f1.m30354a(new SingleNestedValue(null));
        Pair pairM52708a2 = C13951s.m52708a(bool2, C7220p.m30218n(c7256f1.m30357d(new Object[c7256f1.m30356c()])));
        C7256f0 c7256f2 = new C7256f0(2);
        c7256f2.m30354a(bool);
        c7256f2.m30355b(c13403d.m51080c(1));
        Pair pairM52708a3 = C13951s.m52708a(1, C7220p.m30218n(c7256f2.m30357d(new Object[c7256f2.m30356c()])));
        C7256f0 c7256f3 = new C7256f0(7);
        c7256f3.m30354a(bool2);
        c7256f3.m30355b(c13403d.m51080c(0));
        c7256f3.m30354a(BuildConfig.FLAVOR);
        c7256f3.m30354a(C7220p.m30215k());
        c7256f3.m30354a(new SingleNestedValue(C7220p.m30215k()));
        c7256f3.m30354a(new SingleNestedValue(BuildConfig.FLAVOR));
        c7256f3.m30354a(new SingleNestedValue(null));
        Pair pairM52708a4 = C13951s.m52708a(0, C7220p.m30218n(c7256f3.m30357d(new Object[c7256f3.m30356c()])));
        Pair pairM52708a5 = C13951s.m52708a("true", C7218o.m30201d("true"));
        Pair pairM52708a6 = C13951s.m52708a("false", C7218o.m30201d("false"));
        Double dValueOf = Double.valueOf(1.0d);
        Pair pairM52708a7 = C13951s.m52708a("1", C7220p.m30218n(bool, 1, dValueOf, "1", new SingleNestedValue(1), new SingleNestedValue(dValueOf), new SingleNestedValue("1")));
        Double dValueOf2 = Double.valueOf(0.0d);
        Pair pairM52708a8 = C13951s.m52708a("0", C7220p.m30218n(bool2, 0, dValueOf2, "0", new SingleNestedValue(0), new SingleNestedValue(dValueOf2), new SingleNestedValue("0")));
        Pair pairM52708a9 = C13951s.m52708a(BuildConfig.FLAVOR, C7220p.m30218n(bool2, 0, BuildConfig.FLAVOR, C7220p.m30215k(), new SingleNestedValue(C7220p.m30215k()), new SingleNestedValue(BuildConfig.FLAVOR), new SingleNestedValue(null)));
        Pair pairM52708a10 = C13951s.m52708a(null, C7218o.m30201d(null));
        Pair pairM52708a11 = C13951s.m52708a(C7220p.m30215k(), C7220p.m30218n(bool2, 0, dValueOf2, BuildConfig.FLAVOR));
        Pair pairM52708a12 = C13951s.m52708a(new SingleNestedValue(null), C7220p.m30218n(bool2, 0, dValueOf2, BuildConfig.FLAVOR));
        Pair pairM52708a13 = C13951s.m52708a(new SingleNestedValue(BuildConfig.FLAVOR), C7220p.m30218n(bool2, 0, dValueOf2, BuildConfig.FLAVOR));
        Pair pairM52708a14 = C13951s.m52708a(new SingleNestedValue(C7220p.m30215k()), C7220p.m30218n(bool2, 0, dValueOf2, BuildConfig.FLAVOR));
        Pair pairM52708a15 = C13951s.m52708a(new SingleNestedValue(0), C7220p.m30218n(bool2, 0, dValueOf2, "0"));
        Pair pairM52708a16 = C13951s.m52708a(new SingleNestedValue(1), C7220p.m30218n(bool, 1, dValueOf, "1"));
        Pair pairM52708a17 = C13951s.m52708a(new SingleNestedValue("1"), C7220p.m30218n(bool, 1, dValueOf, "1"));
        Pair pairM52708a18 = C13951s.m52708a(new SingleNestedValue("0"), C7220p.m30218n(bool2, 0, dValueOf2, "0"));
        Pair pairM52708a19 = C13951s.m52708a(new SingleNestedValue(dValueOf2), C7220p.m30218n(bool2, 0, dValueOf2, "0"));
        Pair pairM52708a20 = C13951s.m52708a(new SingleNestedValue(dValueOf), C7220p.m30218n(bool, 1, dValueOf, "1"));
        Pair pairM52708a21 = C13951s.m52708a(new SingleNestedValue("1.0"), C7220p.m30218n(bool, 1, dValueOf));
        Pair pairM52708a22 = C13951s.m52708a(new SingleNestedValue("0.0"), C7220p.m30218n(bool2, 0, dValueOf2));
        Pair pairM52708a23 = C13951s.m52708a(dValueOf, C7220p.m30218n(dValueOf, new SingleNestedValue(dValueOf), new SingleNestedValue(1), new SingleNestedValue("1.0"), "1", 1, bool, "1.0"));
        Pair pairM52708a24 = C13951s.m52708a("1.0", C7220p.m30218n("1.0", dValueOf, 1, bool));
        C7256f0 c7256f4 = new C7256f0(4);
        c7256f4.m30355b(c13403d.m51079b(0.0d));
        c7256f4.m30354a(bool2);
        c7256f4.m30354a(C7220p.m30215k());
        c7256f4.m30354a(new SingleNestedValue(C7220p.m30215k()));
        tableOfTruth = C7211k0.m30120m(pairM52708a, pairM52708a2, pairM52708a3, pairM52708a4, pairM52708a5, pairM52708a6, pairM52708a7, pairM52708a8, pairM52708a9, pairM52708a10, pairM52708a11, pairM52708a12, pairM52708a13, pairM52708a14, pairM52708a15, pairM52708a16, pairM52708a17, pairM52708a18, pairM52708a19, pairM52708a20, pairM52708a21, pairM52708a22, pairM52708a23, pairM52708a24, C13951s.m52708a(dValueOf2, C7220p.m30218n(c7256f4.m30357d(new Object[c7256f4.m30356c()]))), C13951s.m52708a("0.0", C7220p.m30218n("0.0", dValueOf2, 0, bool2)));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final List<Object> m51078a(@Nullable Object key) {
        return tableOfTruth.get(key);
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m51079b(double value) {
        return m51083f(m51084g(m51082e(C7218o.m30201d(Double.valueOf(value))))).toArray(new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public final Object[] m51080c(int value) {
        return m51083f(m51084g(m51081d(C7218o.m30201d(Integer.valueOf(value))))).toArray(new Object[0]);
    }

    /* JADX INFO: renamed from: d */
    public final List<Number> m51081d(List<? extends Number> list) {
        List<? extends Number> list2 = list;
        List<? extends Number> list3 = list;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Number) it.next()).doubleValue()));
        }
        return CollectionsKt.m30052w0(list2, arrayList);
    }

    /* JADX INFO: renamed from: e */
    public final List<Number> m51082e(List<? extends Number> list) {
        List<? extends Number> list2 = list;
        List<? extends Number> list3 = list;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) it.next()).intValue()));
        }
        return CollectionsKt.m30052w0(list2, arrayList);
    }

    /* JADX INFO: renamed from: f */
    public final List<Object> m51083f(List<? extends Object> list) {
        List<? extends Object> list2 = list;
        List<? extends Object> list3 = list;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(new SingleNestedValue(it.next()));
        }
        return CollectionsKt.m30052w0(list2, arrayList);
    }

    /* JADX INFO: renamed from: g */
    public final List<Serializable> m51084g(List<? extends Number> list) {
        List<? extends Number> list2 = list;
        List<? extends Number> list3 = list;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((Number) it.next()).toString());
        }
        return CollectionsKt.m30052w0(list2, arrayList);
    }
}
