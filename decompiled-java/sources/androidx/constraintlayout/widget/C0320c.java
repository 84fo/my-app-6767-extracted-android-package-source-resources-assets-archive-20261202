package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p003a2.C0057b;
import p119f2.C4851a;
import p119f2.C4860j;
import p146g2.C5592c;
import p146g2.C5593d;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.c */
/* JADX INFO: loaded from: classes.dex */
public class C0320c {

    /* JADX INFO: renamed from: g */
    public static final int[] f1763g = {0, 4, 8};

    /* JADX INFO: renamed from: h */
    public static SparseIntArray f1764h = new SparseIntArray();

    /* JADX INFO: renamed from: i */
    public static SparseIntArray f1765i = new SparseIntArray();

    /* JADX INFO: renamed from: a */
    public String f1766a = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: b */
    public String[] f1767b = new String[0];

    /* JADX INFO: renamed from: c */
    public int f1768c = 0;

    /* JADX INFO: renamed from: d */
    public HashMap<String, C0318a> f1769d = new HashMap<>();

    /* JADX INFO: renamed from: e */
    public boolean f1770e = true;

    /* JADX INFO: renamed from: f */
    public HashMap<Integer, a> f1771f = new HashMap<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f1772a;

        /* JADX INFO: renamed from: b */
        public String f1773b;

        /* JADX INFO: renamed from: c */
        public final d f1774c = new d();

        /* JADX INFO: renamed from: d */
        public final c f1775d = new c();

        /* JADX INFO: renamed from: e */
        public final b f1776e = new b();

        /* JADX INFO: renamed from: f */
        public final e f1777f = new e();

        /* JADX INFO: renamed from: g */
        public HashMap<String, C0318a> f1778g = new HashMap<>();

        /* JADX INFO: renamed from: h */
        public C13976a f1779h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        public static class C13976a {

            /* JADX INFO: renamed from: a */
            public int[] f1780a = new int[10];

            /* JADX INFO: renamed from: b */
            public int[] f1781b = new int[10];

            /* JADX INFO: renamed from: c */
            public int f1782c = 0;

            /* JADX INFO: renamed from: d */
            public int[] f1783d = new int[10];

            /* JADX INFO: renamed from: e */
            public float[] f1784e = new float[10];

            /* JADX INFO: renamed from: f */
            public int f1785f = 0;

            /* JADX INFO: renamed from: g */
            public int[] f1786g = new int[5];

            /* JADX INFO: renamed from: h */
            public String[] f1787h = new String[5];

            /* JADX INFO: renamed from: i */
            public int f1788i = 0;

            /* JADX INFO: renamed from: j */
            public int[] f1789j = new int[4];

            /* JADX INFO: renamed from: k */
            public boolean[] f1790k = new boolean[4];

            /* JADX INFO: renamed from: l */
            public int f1791l = 0;

            /* JADX INFO: renamed from: a */
            public void m1778a(int i10, float f10) {
                int i11 = this.f1785f;
                int[] iArr = this.f1783d;
                if (i11 >= iArr.length) {
                    this.f1783d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f1784e;
                    this.f1784e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f1783d;
                int i12 = this.f1785f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f1784e;
                this.f1785f = i12 + 1;
                fArr2[i12] = f10;
            }

            /* JADX INFO: renamed from: b */
            public void m1779b(int i10, int i11) {
                int i12 = this.f1782c;
                int[] iArr = this.f1780a;
                if (i12 >= iArr.length) {
                    this.f1780a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f1781b;
                    this.f1781b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f1780a;
                int i13 = this.f1782c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f1781b;
                this.f1782c = i13 + 1;
                iArr4[i13] = i11;
            }

            /* JADX INFO: renamed from: c */
            public void m1780c(int i10, String str) {
                int i11 = this.f1788i;
                int[] iArr = this.f1786g;
                if (i11 >= iArr.length) {
                    this.f1786g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f1787h;
                    this.f1787h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f1786g;
                int i12 = this.f1788i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f1787h;
                this.f1788i = i12 + 1;
                strArr2[i12] = str;
            }

            /* JADX INFO: renamed from: d */
            public void m1781d(int i10, boolean z10) {
                int i11 = this.f1791l;
                int[] iArr = this.f1789j;
                if (i11 >= iArr.length) {
                    this.f1789j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f1790k;
                    this.f1790k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f1789j;
                int i12 = this.f1791l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f1790k;
                this.f1791l = i12 + 1;
                zArr2[i12] = z10;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m1773d(ConstraintLayout.C0315b c0315b) {
            b bVar = this.f1776e;
            c0315b.f1686e = bVar.f1837j;
            c0315b.f1688f = bVar.f1839k;
            c0315b.f1690g = bVar.f1841l;
            c0315b.f1692h = bVar.f1843m;
            c0315b.f1694i = bVar.f1845n;
            c0315b.f1696j = bVar.f1847o;
            c0315b.f1698k = bVar.f1849p;
            c0315b.f1700l = bVar.f1851q;
            c0315b.f1702m = bVar.f1853r;
            c0315b.f1704n = bVar.f1854s;
            c0315b.f1706o = bVar.f1855t;
            c0315b.f1714s = bVar.f1856u;
            c0315b.f1716t = bVar.f1857v;
            c0315b.f1718u = bVar.f1858w;
            c0315b.f1720v = bVar.f1859x;
            ((ViewGroup.MarginLayoutParams) c0315b).leftMargin = bVar.f1800H;
            ((ViewGroup.MarginLayoutParams) c0315b).rightMargin = bVar.f1801I;
            ((ViewGroup.MarginLayoutParams) c0315b).topMargin = bVar.f1802J;
            ((ViewGroup.MarginLayoutParams) c0315b).bottomMargin = bVar.f1803K;
            c0315b.f1652A = bVar.f1812T;
            c0315b.f1653B = bVar.f1811S;
            c0315b.f1724x = bVar.f1808P;
            c0315b.f1726z = bVar.f1810R;
            c0315b.f1658G = bVar.f1860y;
            c0315b.f1659H = bVar.f1861z;
            c0315b.f1708p = bVar.f1794B;
            c0315b.f1710q = bVar.f1795C;
            c0315b.f1712r = bVar.f1796D;
            c0315b.f1660I = bVar.f1793A;
            c0315b.f1675X = bVar.f1797E;
            c0315b.f1676Y = bVar.f1798F;
            c0315b.f1664M = bVar.f1814V;
            c0315b.f1663L = bVar.f1815W;
            c0315b.f1666O = bVar.f1817Y;
            c0315b.f1665N = bVar.f1816X;
            c0315b.f1679a0 = bVar.f1846n0;
            c0315b.f1681b0 = bVar.f1848o0;
            c0315b.f1667P = bVar.f1818Z;
            c0315b.f1668Q = bVar.f1820a0;
            c0315b.f1671T = bVar.f1822b0;
            c0315b.f1672U = bVar.f1824c0;
            c0315b.f1669R = bVar.f1826d0;
            c0315b.f1670S = bVar.f1828e0;
            c0315b.f1673V = bVar.f1830f0;
            c0315b.f1674W = bVar.f1832g0;
            c0315b.f1677Z = bVar.f1799G;
            c0315b.f1682c = bVar.f1833h;
            c0315b.f1678a = bVar.f1829f;
            c0315b.f1680b = bVar.f1831g;
            ((ViewGroup.MarginLayoutParams) c0315b).width = bVar.f1825d;
            ((ViewGroup.MarginLayoutParams) c0315b).height = bVar.f1827e;
            String str = bVar.f1844m0;
            if (str != null) {
                c0315b.f1683c0 = str;
            }
            c0315b.f1685d0 = bVar.f1852q0;
            c0315b.setMarginStart(bVar.f1805M);
            c0315b.setMarginEnd(this.f1776e.f1804L);
            c0315b.m1709a();
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f1776e.m1782a(this.f1776e);
            aVar.f1775d.m1784a(this.f1775d);
            aVar.f1774c.m1786a(this.f1774c);
            aVar.f1777f.m1788a(this.f1777f);
            aVar.f1772a = this.f1772a;
            aVar.f1779h = this.f1779h;
            return aVar;
        }

        /* JADX INFO: renamed from: f */
        public final void m1775f(int i10, ConstraintLayout.C0315b c0315b) {
            this.f1772a = i10;
            b bVar = this.f1776e;
            bVar.f1837j = c0315b.f1686e;
            bVar.f1839k = c0315b.f1688f;
            bVar.f1841l = c0315b.f1690g;
            bVar.f1843m = c0315b.f1692h;
            bVar.f1845n = c0315b.f1694i;
            bVar.f1847o = c0315b.f1696j;
            bVar.f1849p = c0315b.f1698k;
            bVar.f1851q = c0315b.f1700l;
            bVar.f1853r = c0315b.f1702m;
            bVar.f1854s = c0315b.f1704n;
            bVar.f1855t = c0315b.f1706o;
            bVar.f1856u = c0315b.f1714s;
            bVar.f1857v = c0315b.f1716t;
            bVar.f1858w = c0315b.f1718u;
            bVar.f1859x = c0315b.f1720v;
            bVar.f1860y = c0315b.f1658G;
            bVar.f1861z = c0315b.f1659H;
            bVar.f1793A = c0315b.f1660I;
            bVar.f1794B = c0315b.f1708p;
            bVar.f1795C = c0315b.f1710q;
            bVar.f1796D = c0315b.f1712r;
            bVar.f1797E = c0315b.f1675X;
            bVar.f1798F = c0315b.f1676Y;
            bVar.f1799G = c0315b.f1677Z;
            bVar.f1833h = c0315b.f1682c;
            bVar.f1829f = c0315b.f1678a;
            bVar.f1831g = c0315b.f1680b;
            bVar.f1825d = ((ViewGroup.MarginLayoutParams) c0315b).width;
            bVar.f1827e = ((ViewGroup.MarginLayoutParams) c0315b).height;
            bVar.f1800H = ((ViewGroup.MarginLayoutParams) c0315b).leftMargin;
            bVar.f1801I = ((ViewGroup.MarginLayoutParams) c0315b).rightMargin;
            bVar.f1802J = ((ViewGroup.MarginLayoutParams) c0315b).topMargin;
            bVar.f1803K = ((ViewGroup.MarginLayoutParams) c0315b).bottomMargin;
            bVar.f1806N = c0315b.f1655D;
            bVar.f1814V = c0315b.f1664M;
            bVar.f1815W = c0315b.f1663L;
            bVar.f1817Y = c0315b.f1666O;
            bVar.f1816X = c0315b.f1665N;
            bVar.f1846n0 = c0315b.f1679a0;
            bVar.f1848o0 = c0315b.f1681b0;
            bVar.f1818Z = c0315b.f1667P;
            bVar.f1820a0 = c0315b.f1668Q;
            bVar.f1822b0 = c0315b.f1671T;
            bVar.f1824c0 = c0315b.f1672U;
            bVar.f1826d0 = c0315b.f1669R;
            bVar.f1828e0 = c0315b.f1670S;
            bVar.f1830f0 = c0315b.f1673V;
            bVar.f1832g0 = c0315b.f1674W;
            bVar.f1844m0 = c0315b.f1683c0;
            bVar.f1808P = c0315b.f1724x;
            bVar.f1810R = c0315b.f1726z;
            bVar.f1807O = c0315b.f1722w;
            bVar.f1809Q = c0315b.f1725y;
            bVar.f1812T = c0315b.f1652A;
            bVar.f1811S = c0315b.f1653B;
            bVar.f1813U = c0315b.f1654C;
            bVar.f1852q0 = c0315b.f1685d0;
            bVar.f1804L = c0315b.getMarginEnd();
            this.f1776e.f1805M = c0315b.getMarginStart();
        }

        /* JADX INFO: renamed from: g */
        public final void m1776g(int i10, C0321d.a aVar) {
            m1775f(i10, aVar);
            this.f1774c.f1880d = aVar.f1908x0;
            e eVar = this.f1777f;
            eVar.f1884b = aVar.f1898A0;
            eVar.f1885c = aVar.f1899B0;
            eVar.f1886d = aVar.f1900C0;
            eVar.f1887e = aVar.f1901D0;
            eVar.f1888f = aVar.f1902E0;
            eVar.f1889g = aVar.f1903F0;
            eVar.f1890h = aVar.f1904G0;
            eVar.f1892j = aVar.f1905H0;
            eVar.f1893k = aVar.f1906I0;
            eVar.f1894l = aVar.f1907J0;
            eVar.f1896n = aVar.f1910z0;
            eVar.f1895m = aVar.f1909y0;
        }

        /* JADX INFO: renamed from: h */
        public final void m1777h(AbstractC0319b abstractC0319b, int i10, C0321d.a aVar) {
            m1776g(i10, aVar);
            if (abstractC0319b instanceof Barrier) {
                b bVar = this.f1776e;
                bVar.f1838j0 = 1;
                Barrier barrier = (Barrier) abstractC0319b;
                bVar.f1834h0 = barrier.getType();
                this.f1776e.f1840k0 = barrier.getReferencedIds();
                this.f1776e.f1836i0 = barrier.getMargin();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$b */
    public static class b {

        /* JADX INFO: renamed from: r0 */
        public static SparseIntArray f1792r0;

        /* JADX INFO: renamed from: d */
        public int f1825d;

        /* JADX INFO: renamed from: e */
        public int f1827e;

        /* JADX INFO: renamed from: k0 */
        public int[] f1840k0;

        /* JADX INFO: renamed from: l0 */
        public String f1842l0;

        /* JADX INFO: renamed from: m0 */
        public String f1844m0;

        /* JADX INFO: renamed from: a */
        public boolean f1819a = false;

        /* JADX INFO: renamed from: b */
        public boolean f1821b = false;

        /* JADX INFO: renamed from: c */
        public boolean f1823c = false;

        /* JADX INFO: renamed from: f */
        public int f1829f = -1;

        /* JADX INFO: renamed from: g */
        public int f1831g = -1;

        /* JADX INFO: renamed from: h */
        public float f1833h = -1.0f;

        /* JADX INFO: renamed from: i */
        public boolean f1835i = true;

        /* JADX INFO: renamed from: j */
        public int f1837j = -1;

        /* JADX INFO: renamed from: k */
        public int f1839k = -1;

        /* JADX INFO: renamed from: l */
        public int f1841l = -1;

        /* JADX INFO: renamed from: m */
        public int f1843m = -1;

        /* JADX INFO: renamed from: n */
        public int f1845n = -1;

        /* JADX INFO: renamed from: o */
        public int f1847o = -1;

        /* JADX INFO: renamed from: p */
        public int f1849p = -1;

        /* JADX INFO: renamed from: q */
        public int f1851q = -1;

        /* JADX INFO: renamed from: r */
        public int f1853r = -1;

        /* JADX INFO: renamed from: s */
        public int f1854s = -1;

        /* JADX INFO: renamed from: t */
        public int f1855t = -1;

        /* JADX INFO: renamed from: u */
        public int f1856u = -1;

        /* JADX INFO: renamed from: v */
        public int f1857v = -1;

        /* JADX INFO: renamed from: w */
        public int f1858w = -1;

        /* JADX INFO: renamed from: x */
        public int f1859x = -1;

        /* JADX INFO: renamed from: y */
        public float f1860y = 0.5f;

        /* JADX INFO: renamed from: z */
        public float f1861z = 0.5f;

        /* JADX INFO: renamed from: A */
        public String f1793A = null;

        /* JADX INFO: renamed from: B */
        public int f1794B = -1;

        /* JADX INFO: renamed from: C */
        public int f1795C = 0;

        /* JADX INFO: renamed from: D */
        public float f1796D = 0.0f;

        /* JADX INFO: renamed from: E */
        public int f1797E = -1;

        /* JADX INFO: renamed from: F */
        public int f1798F = -1;

        /* JADX INFO: renamed from: G */
        public int f1799G = -1;

        /* JADX INFO: renamed from: H */
        public int f1800H = 0;

        /* JADX INFO: renamed from: I */
        public int f1801I = 0;

        /* JADX INFO: renamed from: J */
        public int f1802J = 0;

        /* JADX INFO: renamed from: K */
        public int f1803K = 0;

        /* JADX INFO: renamed from: L */
        public int f1804L = 0;

        /* JADX INFO: renamed from: M */
        public int f1805M = 0;

        /* JADX INFO: renamed from: N */
        public int f1806N = 0;

        /* JADX INFO: renamed from: O */
        public int f1807O = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: P */
        public int f1808P = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: Q */
        public int f1809Q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: R */
        public int f1810R = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: S */
        public int f1811S = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: T */
        public int f1812T = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: U */
        public int f1813U = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: V */
        public float f1814V = -1.0f;

        /* JADX INFO: renamed from: W */
        public float f1815W = -1.0f;

        /* JADX INFO: renamed from: X */
        public int f1816X = 0;

        /* JADX INFO: renamed from: Y */
        public int f1817Y = 0;

        /* JADX INFO: renamed from: Z */
        public int f1818Z = 0;

        /* JADX INFO: renamed from: a0 */
        public int f1820a0 = 0;

        /* JADX INFO: renamed from: b0 */
        public int f1822b0 = 0;

        /* JADX INFO: renamed from: c0 */
        public int f1824c0 = 0;

        /* JADX INFO: renamed from: d0 */
        public int f1826d0 = 0;

        /* JADX INFO: renamed from: e0 */
        public int f1828e0 = 0;

        /* JADX INFO: renamed from: f0 */
        public float f1830f0 = 1.0f;

        /* JADX INFO: renamed from: g0 */
        public float f1832g0 = 1.0f;

        /* JADX INFO: renamed from: h0 */
        public int f1834h0 = -1;

        /* JADX INFO: renamed from: i0 */
        public int f1836i0 = 0;

        /* JADX INFO: renamed from: j0 */
        public int f1838j0 = -1;

        /* JADX INFO: renamed from: n0 */
        public boolean f1846n0 = false;

        /* JADX INFO: renamed from: o0 */
        public boolean f1848o0 = false;

        /* JADX INFO: renamed from: p0 */
        public boolean f1850p0 = true;

        /* JADX INFO: renamed from: q0 */
        public int f1852q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1792r0 = sparseIntArray;
            sparseIntArray.append(C5593d.f22023O5, 24);
            f1792r0.append(C5593d.f22031P5, 25);
            f1792r0.append(C5593d.f22047R5, 28);
            f1792r0.append(C5593d.f22055S5, 29);
            f1792r0.append(C5593d.f22095X5, 35);
            f1792r0.append(C5593d.f22087W5, 34);
            f1792r0.append(C5593d.f22319x5, 4);
            f1792r0.append(C5593d.f22311w5, 3);
            f1792r0.append(C5593d.f22295u5, 1);
            f1792r0.append(C5593d.f22165f6, 6);
            f1792r0.append(C5593d.f22174g6, 7);
            f1792r0.append(C5593d.f21943E5, 17);
            f1792r0.append(C5593d.f21951F5, 18);
            f1792r0.append(C5593d.f21959G5, 19);
            f1792r0.append(C5593d.f22263q5, 90);
            f1792r0.append(C5593d.f22137c5, 26);
            f1792r0.append(C5593d.f22063T5, 31);
            f1792r0.append(C5593d.f22071U5, 32);
            f1792r0.append(C5593d.f21935D5, 10);
            f1792r0.append(C5593d.f21927C5, 9);
            f1792r0.append(C5593d.f22201j6, 13);
            f1792r0.append(C5593d.f22228m6, 16);
            f1792r0.append(C5593d.f22210k6, 14);
            f1792r0.append(C5593d.f22183h6, 11);
            f1792r0.append(C5593d.f22219l6, 15);
            f1792r0.append(C5593d.f22192i6, 12);
            f1792r0.append(C5593d.f22120a6, 38);
            f1792r0.append(C5593d.f22007M5, 37);
            f1792r0.append(C5593d.f21999L5, 39);
            f1792r0.append(C5593d.f22111Z5, 40);
            f1792r0.append(C5593d.f21991K5, 20);
            f1792r0.append(C5593d.f22103Y5, 36);
            f1792r0.append(C5593d.f21919B5, 5);
            f1792r0.append(C5593d.f22015N5, 91);
            f1792r0.append(C5593d.f22079V5, 91);
            f1792r0.append(C5593d.f22039Q5, 91);
            f1792r0.append(C5593d.f22303v5, 91);
            f1792r0.append(C5593d.f22287t5, 91);
            f1792r0.append(C5593d.f22164f5, 23);
            f1792r0.append(C5593d.f22182h5, 27);
            f1792r0.append(C5593d.f22200j5, 30);
            f1792r0.append(C5593d.f22209k5, 8);
            f1792r0.append(C5593d.f22173g5, 33);
            f1792r0.append(C5593d.f22191i5, 2);
            f1792r0.append(C5593d.f22146d5, 22);
            f1792r0.append(C5593d.f22155e5, 21);
            f1792r0.append(C5593d.f22129b6, 41);
            f1792r0.append(C5593d.f21967H5, 42);
            f1792r0.append(C5593d.f22279s5, 87);
            f1792r0.append(C5593d.f22271r5, 88);
            f1792r0.append(C5593d.f22237n6, 76);
            f1792r0.append(C5593d.f22327y5, 61);
            f1792r0.append(C5593d.f21911A5, 62);
            f1792r0.append(C5593d.f22335z5, 63);
            f1792r0.append(C5593d.f22156e6, 69);
            f1792r0.append(C5593d.f21983J5, 70);
            f1792r0.append(C5593d.f22245o5, 71);
            f1792r0.append(C5593d.f22227m5, 72);
            f1792r0.append(C5593d.f22236n5, 73);
            f1792r0.append(C5593d.f22254p5, 74);
            f1792r0.append(C5593d.f22218l5, 75);
            f1792r0.append(C5593d.f22138c6, 84);
            f1792r0.append(C5593d.f22147d6, 86);
            f1792r0.append(C5593d.f22138c6, 83);
            f1792r0.append(C5593d.f21975I5, 85);
            f1792r0.append(C5593d.f22129b6, 87);
            f1792r0.append(C5593d.f21967H5, 88);
            f1792r0.append(C5593d.f22276s2, 89);
            f1792r0.append(C5593d.f22263q5, 90);
        }

        /* JADX INFO: renamed from: a */
        public void m1782a(b bVar) {
            this.f1819a = bVar.f1819a;
            this.f1825d = bVar.f1825d;
            this.f1821b = bVar.f1821b;
            this.f1827e = bVar.f1827e;
            this.f1829f = bVar.f1829f;
            this.f1831g = bVar.f1831g;
            this.f1833h = bVar.f1833h;
            this.f1835i = bVar.f1835i;
            this.f1837j = bVar.f1837j;
            this.f1839k = bVar.f1839k;
            this.f1841l = bVar.f1841l;
            this.f1843m = bVar.f1843m;
            this.f1845n = bVar.f1845n;
            this.f1847o = bVar.f1847o;
            this.f1849p = bVar.f1849p;
            this.f1851q = bVar.f1851q;
            this.f1853r = bVar.f1853r;
            this.f1854s = bVar.f1854s;
            this.f1855t = bVar.f1855t;
            this.f1856u = bVar.f1856u;
            this.f1857v = bVar.f1857v;
            this.f1858w = bVar.f1858w;
            this.f1859x = bVar.f1859x;
            this.f1860y = bVar.f1860y;
            this.f1861z = bVar.f1861z;
            this.f1793A = bVar.f1793A;
            this.f1794B = bVar.f1794B;
            this.f1795C = bVar.f1795C;
            this.f1796D = bVar.f1796D;
            this.f1797E = bVar.f1797E;
            this.f1798F = bVar.f1798F;
            this.f1799G = bVar.f1799G;
            this.f1800H = bVar.f1800H;
            this.f1801I = bVar.f1801I;
            this.f1802J = bVar.f1802J;
            this.f1803K = bVar.f1803K;
            this.f1804L = bVar.f1804L;
            this.f1805M = bVar.f1805M;
            this.f1806N = bVar.f1806N;
            this.f1807O = bVar.f1807O;
            this.f1808P = bVar.f1808P;
            this.f1809Q = bVar.f1809Q;
            this.f1810R = bVar.f1810R;
            this.f1811S = bVar.f1811S;
            this.f1812T = bVar.f1812T;
            this.f1813U = bVar.f1813U;
            this.f1814V = bVar.f1814V;
            this.f1815W = bVar.f1815W;
            this.f1816X = bVar.f1816X;
            this.f1817Y = bVar.f1817Y;
            this.f1818Z = bVar.f1818Z;
            this.f1820a0 = bVar.f1820a0;
            this.f1822b0 = bVar.f1822b0;
            this.f1824c0 = bVar.f1824c0;
            this.f1826d0 = bVar.f1826d0;
            this.f1828e0 = bVar.f1828e0;
            this.f1830f0 = bVar.f1830f0;
            this.f1832g0 = bVar.f1832g0;
            this.f1834h0 = bVar.f1834h0;
            this.f1836i0 = bVar.f1836i0;
            this.f1838j0 = bVar.f1838j0;
            this.f1844m0 = bVar.f1844m0;
            int[] iArr = bVar.f1840k0;
            if (iArr == null || bVar.f1842l0 != null) {
                this.f1840k0 = null;
            } else {
                this.f1840k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f1842l0 = bVar.f1842l0;
            this.f1846n0 = bVar.f1846n0;
            this.f1848o0 = bVar.f1848o0;
            this.f1850p0 = bVar.f1850p0;
            this.f1852q0 = bVar.f1852q0;
        }

        /* JADX INFO: renamed from: b */
        public void m1783b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5593d.f22128b5);
            this.f1821b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = f1792r0.get(index);
                switch (i11) {
                    case 1:
                        this.f1853r = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1853r);
                        break;
                    case 2:
                        this.f1803K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1803K);
                        break;
                    case 3:
                        this.f1851q = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1851q);
                        break;
                    case 4:
                        this.f1849p = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1849p);
                        break;
                    case 5:
                        this.f1793A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f1797E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1797E);
                        break;
                    case 7:
                        this.f1798F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1798F);
                        break;
                    case 8:
                        this.f1804L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1804L);
                        break;
                    case 9:
                        this.f1859x = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1859x);
                        break;
                    case 10:
                        this.f1858w = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1858w);
                        break;
                    case 11:
                        this.f1810R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1810R);
                        break;
                    case 12:
                        this.f1811S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1811S);
                        break;
                    case 13:
                        this.f1807O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1807O);
                        break;
                    case 14:
                        this.f1809Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1809Q);
                        break;
                    case 15:
                        this.f1812T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1812T);
                        break;
                    case 16:
                        this.f1808P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1808P);
                        break;
                    case 17:
                        this.f1829f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1829f);
                        break;
                    case MlKitException.UNSUPPORTED /* 18 */:
                        this.f1831g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1831g);
                        break;
                    case 19:
                        this.f1833h = typedArrayObtainStyledAttributes.getFloat(index, this.f1833h);
                        break;
                    case 20:
                        this.f1860y = typedArrayObtainStyledAttributes.getFloat(index, this.f1860y);
                        break;
                    case 21:
                        this.f1827e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1827e);
                        break;
                    case 22:
                        this.f1825d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1825d);
                        break;
                    case 23:
                        this.f1800H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1800H);
                        break;
                    case 24:
                        this.f1837j = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1837j);
                        break;
                    case 25:
                        this.f1839k = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1839k);
                        break;
                    case 26:
                        this.f1799G = typedArrayObtainStyledAttributes.getInt(index, this.f1799G);
                        break;
                    case 27:
                        this.f1801I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1801I);
                        break;
                    case 28:
                        this.f1841l = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1841l);
                        break;
                    case 29:
                        this.f1843m = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1843m);
                        break;
                    case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                        this.f1805M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1805M);
                        break;
                    case 31:
                        this.f1856u = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1856u);
                        break;
                    case Barcode.FORMAT_EAN_13 /* 32 */:
                        this.f1857v = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1857v);
                        break;
                    case 33:
                        this.f1802J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1802J);
                        break;
                    case 34:
                        this.f1847o = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1847o);
                        break;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        this.f1845n = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1845n);
                        break;
                    case 36:
                        this.f1861z = typedArrayObtainStyledAttributes.getFloat(index, this.f1861z);
                        break;
                    case 37:
                        this.f1815W = typedArrayObtainStyledAttributes.getFloat(index, this.f1815W);
                        break;
                    case 38:
                        this.f1814V = typedArrayObtainStyledAttributes.getFloat(index, this.f1814V);
                        break;
                    case 39:
                        this.f1816X = typedArrayObtainStyledAttributes.getInt(index, this.f1816X);
                        break;
                    case RequestError.NETWORK_FAILURE /* 40 */:
                        this.f1817Y = typedArrayObtainStyledAttributes.getInt(index, this.f1817Y);
                        break;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        C0320c.m1740w(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        C0320c.m1740w(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.f1794B = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1794B);
                                break;
                            case 62:
                                this.f1795C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1795C);
                                break;
                            case 63:
                                this.f1796D = typedArrayObtainStyledAttributes.getFloat(index, this.f1796D);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f1830f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f1832g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f1834h0 = typedArrayObtainStyledAttributes.getInt(index, this.f1834h0);
                                        break;
                                    case 73:
                                        this.f1836i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1836i0);
                                        break;
                                    case 74:
                                        this.f1842l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f1850p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1850p0);
                                        break;
                                    case 76:
                                        this.f1852q0 = typedArrayObtainStyledAttributes.getInt(index, this.f1852q0);
                                        break;
                                    case 77:
                                        this.f1854s = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1854s);
                                        break;
                                    case 78:
                                        this.f1855t = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1855t);
                                        break;
                                    case 79:
                                        this.f1813U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1813U);
                                        break;
                                    case 80:
                                        this.f1806N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1806N);
                                        break;
                                    case 81:
                                        this.f1818Z = typedArrayObtainStyledAttributes.getInt(index, this.f1818Z);
                                        break;
                                    case 82:
                                        this.f1820a0 = typedArrayObtainStyledAttributes.getInt(index, this.f1820a0);
                                        break;
                                    case 83:
                                        this.f1824c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1824c0);
                                        break;
                                    case 84:
                                        this.f1822b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1822b0);
                                        break;
                                    case 85:
                                        this.f1828e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1828e0);
                                        break;
                                    case 86:
                                        this.f1826d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1826d0);
                                        break;
                                    case 87:
                                        this.f1846n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1846n0);
                                        break;
                                    case 88:
                                        this.f1848o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1848o0);
                                        break;
                                    case 89:
                                        this.f1844m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f1835i = typedArrayObtainStyledAttributes.getBoolean(index, this.f1835i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1792r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f1792r0.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$c */
    public static class c {

        /* JADX INFO: renamed from: o */
        public static SparseIntArray f1862o;

        /* JADX INFO: renamed from: a */
        public boolean f1863a = false;

        /* JADX INFO: renamed from: b */
        public int f1864b = -1;

        /* JADX INFO: renamed from: c */
        public int f1865c = 0;

        /* JADX INFO: renamed from: d */
        public String f1866d = null;

        /* JADX INFO: renamed from: e */
        public int f1867e = -1;

        /* JADX INFO: renamed from: f */
        public int f1868f = 0;

        /* JADX INFO: renamed from: g */
        public float f1869g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public int f1870h = -1;

        /* JADX INFO: renamed from: i */
        public float f1871i = Float.NaN;

        /* JADX INFO: renamed from: j */
        public float f1872j = Float.NaN;

        /* JADX INFO: renamed from: k */
        public int f1873k = -1;

        /* JADX INFO: renamed from: l */
        public String f1874l = null;

        /* JADX INFO: renamed from: m */
        public int f1875m = -3;

        /* JADX INFO: renamed from: n */
        public int f1876n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1862o = sparseIntArray;
            sparseIntArray.append(C5593d.f22288t6, 1);
            f1862o.append(C5593d.f22304v6, 2);
            f1862o.append(C5593d.f22336z6, 3);
            f1862o.append(C5593d.f22280s6, 4);
            f1862o.append(C5593d.f22272r6, 5);
            f1862o.append(C5593d.f22264q6, 6);
            f1862o.append(C5593d.f22296u6, 7);
            f1862o.append(C5593d.f22328y6, 8);
            f1862o.append(C5593d.f22320x6, 9);
            f1862o.append(C5593d.f22312w6, 10);
        }

        /* JADX INFO: renamed from: a */
        public void m1784a(c cVar) {
            this.f1863a = cVar.f1863a;
            this.f1864b = cVar.f1864b;
            this.f1866d = cVar.f1866d;
            this.f1867e = cVar.f1867e;
            this.f1868f = cVar.f1868f;
            this.f1871i = cVar.f1871i;
            this.f1869g = cVar.f1869g;
            this.f1870h = cVar.f1870h;
        }

        /* JADX INFO: renamed from: b */
        public void m1785b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5593d.f22255p6);
            this.f1863a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f1862o.get(index)) {
                    case 1:
                        this.f1871i = typedArrayObtainStyledAttributes.getFloat(index, this.f1871i);
                        break;
                    case 2:
                        this.f1867e = typedArrayObtainStyledAttributes.getInt(index, this.f1867e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f1866d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f1866d = C0057b.f114c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f1868f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f1864b = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1864b);
                        break;
                    case 6:
                        this.f1865c = typedArrayObtainStyledAttributes.getInteger(index, this.f1865c);
                        break;
                    case 7:
                        this.f1869g = typedArrayObtainStyledAttributes.getFloat(index, this.f1869g);
                        break;
                    case 8:
                        this.f1873k = typedArrayObtainStyledAttributes.getInteger(index, this.f1873k);
                        break;
                    case 9:
                        this.f1872j = typedArrayObtainStyledAttributes.getFloat(index, this.f1872j);
                        break;
                    case 10:
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i11 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f1876n = resourceId;
                            if (resourceId != -1) {
                                this.f1875m = -2;
                            }
                        } else if (i11 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f1874l = string;
                            if (string.indexOf("/") > 0) {
                                this.f1876n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f1875m = -2;
                            } else {
                                this.f1875m = -1;
                            }
                        } else {
                            this.f1875m = typedArrayObtainStyledAttributes.getInteger(index, this.f1876n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public boolean f1877a = false;

        /* JADX INFO: renamed from: b */
        public int f1878b = 0;

        /* JADX INFO: renamed from: c */
        public int f1879c = 0;

        /* JADX INFO: renamed from: d */
        public float f1880d = 1.0f;

        /* JADX INFO: renamed from: e */
        public float f1881e = Float.NaN;

        /* JADX INFO: renamed from: a */
        public void m1786a(d dVar) {
            this.f1877a = dVar.f1877a;
            this.f1878b = dVar.f1878b;
            this.f1880d = dVar.f1880d;
            this.f1881e = dVar.f1881e;
            this.f1879c = dVar.f1879c;
        }

        /* JADX INFO: renamed from: b */
        public void m1787b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5593d.f21992K6);
            this.f1877a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f22008M6) {
                    this.f1880d = typedArrayObtainStyledAttributes.getFloat(index, this.f1880d);
                } else if (index == C5593d.f22000L6) {
                    this.f1878b = typedArrayObtainStyledAttributes.getInt(index, this.f1878b);
                    this.f1878b = C0320c.f1763g[this.f1878b];
                } else if (index == C5593d.f22024O6) {
                    this.f1879c = typedArrayObtainStyledAttributes.getInt(index, this.f1879c);
                } else if (index == C5593d.f22016N6) {
                    this.f1881e = typedArrayObtainStyledAttributes.getFloat(index, this.f1881e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$e */
    public static class e {

        /* JADX INFO: renamed from: o */
        public static SparseIntArray f1882o;

        /* JADX INFO: renamed from: a */
        public boolean f1883a = false;

        /* JADX INFO: renamed from: b */
        public float f1884b = 0.0f;

        /* JADX INFO: renamed from: c */
        public float f1885c = 0.0f;

        /* JADX INFO: renamed from: d */
        public float f1886d = 0.0f;

        /* JADX INFO: renamed from: e */
        public float f1887e = 1.0f;

        /* JADX INFO: renamed from: f */
        public float f1888f = 1.0f;

        /* JADX INFO: renamed from: g */
        public float f1889g = Float.NaN;

        /* JADX INFO: renamed from: h */
        public float f1890h = Float.NaN;

        /* JADX INFO: renamed from: i */
        public int f1891i = -1;

        /* JADX INFO: renamed from: j */
        public float f1892j = 0.0f;

        /* JADX INFO: renamed from: k */
        public float f1893k = 0.0f;

        /* JADX INFO: renamed from: l */
        public float f1894l = 0.0f;

        /* JADX INFO: renamed from: m */
        public boolean f1895m = false;

        /* JADX INFO: renamed from: n */
        public float f1896n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1882o = sparseIntArray;
            sparseIntArray.append(C5593d.f22130b7, 1);
            f1882o.append(C5593d.f22139c7, 2);
            f1882o.append(C5593d.f22148d7, 3);
            f1882o.append(C5593d.f22112Z6, 4);
            f1882o.append(C5593d.f22121a7, 5);
            f1882o.append(C5593d.f22080V6, 6);
            f1882o.append(C5593d.f22088W6, 7);
            f1882o.append(C5593d.f22096X6, 8);
            f1882o.append(C5593d.f22104Y6, 9);
            f1882o.append(C5593d.f22157e7, 10);
            f1882o.append(C5593d.f22166f7, 11);
            f1882o.append(C5593d.f22175g7, 12);
        }

        /* JADX INFO: renamed from: a */
        public void m1788a(e eVar) {
            this.f1883a = eVar.f1883a;
            this.f1884b = eVar.f1884b;
            this.f1885c = eVar.f1885c;
            this.f1886d = eVar.f1886d;
            this.f1887e = eVar.f1887e;
            this.f1888f = eVar.f1888f;
            this.f1889g = eVar.f1889g;
            this.f1890h = eVar.f1890h;
            this.f1891i = eVar.f1891i;
            this.f1892j = eVar.f1892j;
            this.f1893k = eVar.f1893k;
            this.f1894l = eVar.f1894l;
            this.f1895m = eVar.f1895m;
            this.f1896n = eVar.f1896n;
        }

        /* JADX INFO: renamed from: b */
        public void m1789b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5593d.f22072U6);
            this.f1883a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f1882o.get(index)) {
                    case 1:
                        this.f1884b = typedArrayObtainStyledAttributes.getFloat(index, this.f1884b);
                        break;
                    case 2:
                        this.f1885c = typedArrayObtainStyledAttributes.getFloat(index, this.f1885c);
                        break;
                    case 3:
                        this.f1886d = typedArrayObtainStyledAttributes.getFloat(index, this.f1886d);
                        break;
                    case 4:
                        this.f1887e = typedArrayObtainStyledAttributes.getFloat(index, this.f1887e);
                        break;
                    case 5:
                        this.f1888f = typedArrayObtainStyledAttributes.getFloat(index, this.f1888f);
                        break;
                    case 6:
                        this.f1889g = typedArrayObtainStyledAttributes.getDimension(index, this.f1889g);
                        break;
                    case 7:
                        this.f1890h = typedArrayObtainStyledAttributes.getDimension(index, this.f1890h);
                        break;
                    case 8:
                        this.f1892j = typedArrayObtainStyledAttributes.getDimension(index, this.f1892j);
                        break;
                    case 9:
                        this.f1893k = typedArrayObtainStyledAttributes.getDimension(index, this.f1893k);
                        break;
                    case 10:
                        this.f1894l = typedArrayObtainStyledAttributes.getDimension(index, this.f1894l);
                        break;
                    case 11:
                        this.f1895m = true;
                        this.f1896n = typedArrayObtainStyledAttributes.getDimension(index, this.f1896n);
                        break;
                    case 12:
                        this.f1891i = C0320c.m1739v(typedArrayObtainStyledAttributes, index, this.f1891i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f1764h.append(C5593d.f22186i0, 25);
        f1764h.append(C5593d.f22195j0, 26);
        f1764h.append(C5593d.f22213l0, 29);
        f1764h.append(C5593d.f22222m0, 30);
        f1764h.append(C5593d.f22274s0, 36);
        f1764h.append(C5593d.f22266r0, 35);
        f1764h.append(C5593d.f22025P, 4);
        f1764h.append(C5593d.f22017O, 3);
        f1764h.append(C5593d.f21985K, 1);
        f1764h.append(C5593d.f22001M, 91);
        f1764h.append(C5593d.f21993L, 92);
        f1764h.append(C5593d.f21914B0, 6);
        f1764h.append(C5593d.f21922C0, 7);
        f1764h.append(C5593d.f22081W, 17);
        f1764h.append(C5593d.f22089X, 18);
        f1764h.append(C5593d.f22097Y, 19);
        f1764h.append(C5593d.f21953G, 99);
        f1764h.append(C5593d.f22131c, 27);
        f1764h.append(C5593d.f22231n0, 32);
        f1764h.append(C5593d.f22240o0, 33);
        f1764h.append(C5593d.f22073V, 10);
        f1764h.append(C5593d.f22065U, 9);
        f1764h.append(C5593d.f21946F0, 13);
        f1764h.append(C5593d.f21970I0, 16);
        f1764h.append(C5593d.f21954G0, 14);
        f1764h.append(C5593d.f21930D0, 11);
        f1764h.append(C5593d.f21962H0, 15);
        f1764h.append(C5593d.f21938E0, 12);
        f1764h.append(C5593d.f22298v0, 40);
        f1764h.append(C5593d.f22168g0, 39);
        f1764h.append(C5593d.f22159f0, 41);
        f1764h.append(C5593d.f22290u0, 42);
        f1764h.append(C5593d.f22150e0, 20);
        f1764h.append(C5593d.f22282t0, 37);
        f1764h.append(C5593d.f22057T, 5);
        f1764h.append(C5593d.f22177h0, 87);
        f1764h.append(C5593d.f22258q0, 87);
        f1764h.append(C5593d.f22204k0, 87);
        f1764h.append(C5593d.f22009N, 87);
        f1764h.append(C5593d.f21977J, 87);
        f1764h.append(C5593d.f22176h, 24);
        f1764h.append(C5593d.f22194j, 28);
        f1764h.append(C5593d.f22297v, 31);
        f1764h.append(C5593d.f22305w, 8);
        f1764h.append(C5593d.f22185i, 34);
        f1764h.append(C5593d.f22203k, 2);
        f1764h.append(C5593d.f22158f, 23);
        f1764h.append(C5593d.f22167g, 21);
        f1764h.append(C5593d.f22306w0, 95);
        f1764h.append(C5593d.f22105Z, 96);
        f1764h.append(C5593d.f22149e, 22);
        f1764h.append(C5593d.f22212l, 43);
        f1764h.append(C5593d.f22321y, 44);
        f1764h.append(C5593d.f22281t, 45);
        f1764h.append(C5593d.f22289u, 46);
        f1764h.append(C5593d.f22273s, 60);
        f1764h.append(C5593d.f22257q, 47);
        f1764h.append(C5593d.f22265r, 48);
        f1764h.append(C5593d.f22221m, 49);
        f1764h.append(C5593d.f22230n, 50);
        f1764h.append(C5593d.f22239o, 51);
        f1764h.append(C5593d.f22248p, 52);
        f1764h.append(C5593d.f22313x, 53);
        f1764h.append(C5593d.f22314x0, 54);
        f1764h.append(C5593d.f22114a0, 55);
        f1764h.append(C5593d.f22322y0, 56);
        f1764h.append(C5593d.f22123b0, 57);
        f1764h.append(C5593d.f22330z0, 58);
        f1764h.append(C5593d.f22132c0, 59);
        f1764h.append(C5593d.f22033Q, 61);
        f1764h.append(C5593d.f22049S, 62);
        f1764h.append(C5593d.f22041R, 63);
        f1764h.append(C5593d.f22329z, 64);
        f1764h.append(C5593d.f22050S0, 65);
        f1764h.append(C5593d.f21945F, 66);
        f1764h.append(C5593d.f22058T0, 67);
        f1764h.append(C5593d.f21994L0, 79);
        f1764h.append(C5593d.f22140d, 38);
        f1764h.append(C5593d.f21986K0, 68);
        f1764h.append(C5593d.f21906A0, 69);
        f1764h.append(C5593d.f22141d0, 70);
        f1764h.append(C5593d.f21978J0, 97);
        f1764h.append(C5593d.f21929D, 71);
        f1764h.append(C5593d.f21913B, 72);
        f1764h.append(C5593d.f21921C, 73);
        f1764h.append(C5593d.f21937E, 74);
        f1764h.append(C5593d.f21905A, 75);
        f1764h.append(C5593d.f22002M0, 76);
        f1764h.append(C5593d.f22249p0, 77);
        f1764h.append(C5593d.f22066U0, 78);
        f1764h.append(C5593d.f21969I, 80);
        f1764h.append(C5593d.f21961H, 81);
        f1764h.append(C5593d.f22010N0, 82);
        f1764h.append(C5593d.f22042R0, 83);
        f1764h.append(C5593d.f22034Q0, 84);
        f1764h.append(C5593d.f22026P0, 85);
        f1764h.append(C5593d.f22018O0, 86);
        f1765i.append(C5593d.f22101Y3, 6);
        f1765i.append(C5593d.f22101Y3, 7);
        f1765i.append(C5593d.f22060T2, 27);
        f1765i.append(C5593d.f22127b4, 13);
        f1765i.append(C5593d.f22154e4, 16);
        f1765i.append(C5593d.f22136c4, 14);
        f1765i.append(C5593d.f22109Z3, 11);
        f1765i.append(C5593d.f22145d4, 15);
        f1765i.append(C5593d.f22118a4, 12);
        f1765i.append(C5593d.f22053S3, 40);
        f1765i.append(C5593d.f21997L3, 39);
        f1765i.append(C5593d.f21989K3, 41);
        f1765i.append(C5593d.f22045R3, 42);
        f1765i.append(C5593d.f21981J3, 20);
        f1765i.append(C5593d.f22037Q3, 37);
        f1765i.append(C5593d.f21933D3, 5);
        f1765i.append(C5593d.f22005M3, 87);
        f1765i.append(C5593d.f22029P3, 87);
        f1765i.append(C5593d.f22013N3, 87);
        f1765i.append(C5593d.f21909A3, 87);
        f1765i.append(C5593d.f22333z3, 87);
        f1765i.append(C5593d.f22100Y2, 24);
        f1765i.append(C5593d.f22117a3, 28);
        f1765i.append(C5593d.f22225m3, 31);
        f1765i.append(C5593d.f22234n3, 8);
        f1765i.append(C5593d.f22108Z2, 34);
        f1765i.append(C5593d.f22126b3, 2);
        f1765i.append(C5593d.f22084W2, 23);
        f1765i.append(C5593d.f22092X2, 21);
        f1765i.append(C5593d.f22061T3, 95);
        f1765i.append(C5593d.f21941E3, 96);
        f1765i.append(C5593d.f22076V2, 22);
        f1765i.append(C5593d.f22135c3, 43);
        f1765i.append(C5593d.f22252p3, 44);
        f1765i.append(C5593d.f22207k3, 45);
        f1765i.append(C5593d.f22216l3, 46);
        f1765i.append(C5593d.f22198j3, 60);
        f1765i.append(C5593d.f22180h3, 47);
        f1765i.append(C5593d.f22189i3, 48);
        f1765i.append(C5593d.f22144d3, 49);
        f1765i.append(C5593d.f22153e3, 50);
        f1765i.append(C5593d.f22162f3, 51);
        f1765i.append(C5593d.f22171g3, 52);
        f1765i.append(C5593d.f22243o3, 53);
        f1765i.append(C5593d.f22069U3, 54);
        f1765i.append(C5593d.f21949F3, 55);
        f1765i.append(C5593d.f22077V3, 56);
        f1765i.append(C5593d.f21957G3, 57);
        f1765i.append(C5593d.f22085W3, 58);
        f1765i.append(C5593d.f21965H3, 59);
        f1765i.append(C5593d.f21925C3, 62);
        f1765i.append(C5593d.f21917B3, 63);
        f1765i.append(C5593d.f22261q3, 64);
        f1765i.append(C5593d.f22253p4, 65);
        f1765i.append(C5593d.f22309w3, 66);
        f1765i.append(C5593d.f22262q4, 67);
        f1765i.append(C5593d.f22181h4, 79);
        f1765i.append(C5593d.f22068U2, 38);
        f1765i.append(C5593d.f22190i4, 98);
        f1765i.append(C5593d.f22172g4, 68);
        f1765i.append(C5593d.f22093X3, 69);
        f1765i.append(C5593d.f21973I3, 70);
        f1765i.append(C5593d.f22293u3, 71);
        f1765i.append(C5593d.f22277s3, 72);
        f1765i.append(C5593d.f22285t3, 73);
        f1765i.append(C5593d.f22301v3, 74);
        f1765i.append(C5593d.f22269r3, 75);
        f1765i.append(C5593d.f22199j4, 76);
        f1765i.append(C5593d.f22021O3, 77);
        f1765i.append(C5593d.f22270r4, 78);
        f1765i.append(C5593d.f22325y3, 80);
        f1765i.append(C5593d.f22317x3, 81);
        f1765i.append(C5593d.f22208k4, 82);
        f1765i.append(C5593d.f22244o4, 83);
        f1765i.append(C5593d.f22235n4, 84);
        f1765i.append(C5593d.f22226m4, 85);
        f1765i.append(C5593d.f22217l4, 86);
        f1765i.append(C5593d.f22163f4, 97);
    }

    /* JADX INFO: renamed from: A */
    public static void m1736A(a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C13976a c13976a = new a.C13976a();
        aVar.f1779h = c13976a;
        aVar.f1775d.f1863a = false;
        aVar.f1776e.f1821b = false;
        aVar.f1774c.f1877a = false;
        aVar.f1777f.f1883a = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            switch (f1765i.get(index)) {
                case 2:
                    c13976a.m1779b(2, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1803K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                case Barcode.FORMAT_EAN_13 /* 32 */:
                case 33:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f1764h.get(index));
                    break;
                case 5:
                    c13976a.m1780c(5, typedArray.getString(index));
                    break;
                case 6:
                    c13976a.m1779b(6, typedArray.getDimensionPixelOffset(index, aVar.f1776e.f1797E));
                    break;
                case 7:
                    c13976a.m1779b(7, typedArray.getDimensionPixelOffset(index, aVar.f1776e.f1798F));
                    break;
                case 8:
                    c13976a.m1779b(8, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1804L));
                    break;
                case 11:
                    c13976a.m1779b(11, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1810R));
                    break;
                case 12:
                    c13976a.m1779b(12, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1811S));
                    break;
                case 13:
                    c13976a.m1779b(13, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1807O));
                    break;
                case 14:
                    c13976a.m1779b(14, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1809Q));
                    break;
                case 15:
                    c13976a.m1779b(15, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1812T));
                    break;
                case 16:
                    c13976a.m1779b(16, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1808P));
                    break;
                case 17:
                    c13976a.m1779b(17, typedArray.getDimensionPixelOffset(index, aVar.f1776e.f1829f));
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    c13976a.m1779b(18, typedArray.getDimensionPixelOffset(index, aVar.f1776e.f1831g));
                    break;
                case 19:
                    c13976a.m1778a(19, typedArray.getFloat(index, aVar.f1776e.f1833h));
                    break;
                case 20:
                    c13976a.m1778a(20, typedArray.getFloat(index, aVar.f1776e.f1860y));
                    break;
                case 21:
                    c13976a.m1779b(21, typedArray.getLayoutDimension(index, aVar.f1776e.f1827e));
                    break;
                case 22:
                    c13976a.m1779b(22, f1763g[typedArray.getInt(index, aVar.f1774c.f1878b)]);
                    break;
                case 23:
                    c13976a.m1779b(23, typedArray.getLayoutDimension(index, aVar.f1776e.f1825d));
                    break;
                case 24:
                    c13976a.m1779b(24, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1800H));
                    break;
                case 27:
                    c13976a.m1779b(27, typedArray.getInt(index, aVar.f1776e.f1799G));
                    break;
                case 28:
                    c13976a.m1779b(28, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1801I));
                    break;
                case 31:
                    c13976a.m1779b(31, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1805M));
                    break;
                case 34:
                    c13976a.m1779b(34, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1802J));
                    break;
                case 37:
                    c13976a.m1778a(37, typedArray.getFloat(index, aVar.f1776e.f1861z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f1772a);
                    aVar.f1772a = resourceId;
                    c13976a.m1779b(38, resourceId);
                    break;
                case 39:
                    c13976a.m1778a(39, typedArray.getFloat(index, aVar.f1776e.f1815W));
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    c13976a.m1778a(40, typedArray.getFloat(index, aVar.f1776e.f1814V));
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    c13976a.m1779b(41, typedArray.getInt(index, aVar.f1776e.f1816X));
                    break;
                case 42:
                    c13976a.m1779b(42, typedArray.getInt(index, aVar.f1776e.f1817Y));
                    break;
                case 43:
                    c13976a.m1778a(43, typedArray.getFloat(index, aVar.f1774c.f1880d));
                    break;
                case 44:
                    c13976a.m1781d(44, true);
                    c13976a.m1778a(44, typedArray.getDimension(index, aVar.f1777f.f1896n));
                    break;
                case 45:
                    c13976a.m1778a(45, typedArray.getFloat(index, aVar.f1777f.f1885c));
                    break;
                case 46:
                    c13976a.m1778a(46, typedArray.getFloat(index, aVar.f1777f.f1886d));
                    break;
                case 47:
                    c13976a.m1778a(47, typedArray.getFloat(index, aVar.f1777f.f1887e));
                    break;
                case 48:
                    c13976a.m1778a(48, typedArray.getFloat(index, aVar.f1777f.f1888f));
                    break;
                case 49:
                    c13976a.m1778a(49, typedArray.getDimension(index, aVar.f1777f.f1889g));
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    c13976a.m1778a(50, typedArray.getDimension(index, aVar.f1777f.f1890h));
                    break;
                case 51:
                    c13976a.m1778a(51, typedArray.getDimension(index, aVar.f1777f.f1892j));
                    break;
                case 52:
                    c13976a.m1778a(52, typedArray.getDimension(index, aVar.f1777f.f1893k));
                    break;
                case 53:
                    c13976a.m1778a(53, typedArray.getDimension(index, aVar.f1777f.f1894l));
                    break;
                case 54:
                    c13976a.m1779b(54, typedArray.getInt(index, aVar.f1776e.f1818Z));
                    break;
                case 55:
                    c13976a.m1779b(55, typedArray.getInt(index, aVar.f1776e.f1820a0));
                    break;
                case 56:
                    c13976a.m1779b(56, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1822b0));
                    break;
                case 57:
                    c13976a.m1779b(57, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1824c0));
                    break;
                case 58:
                    c13976a.m1779b(58, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1826d0));
                    break;
                case 59:
                    c13976a.m1779b(59, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1828e0));
                    break;
                case 60:
                    c13976a.m1778a(60, typedArray.getFloat(index, aVar.f1777f.f1884b));
                    break;
                case 62:
                    c13976a.m1779b(62, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1795C));
                    break;
                case 63:
                    c13976a.m1778a(63, typedArray.getFloat(index, aVar.f1776e.f1796D));
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    c13976a.m1779b(64, m1739v(typedArray, index, aVar.f1775d.f1864b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        c13976a.m1780c(65, typedArray.getString(index));
                    } else {
                        c13976a.m1780c(65, C0057b.f114c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c13976a.m1779b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c13976a.m1778a(67, typedArray.getFloat(index, aVar.f1775d.f1871i));
                    break;
                case 68:
                    c13976a.m1778a(68, typedArray.getFloat(index, aVar.f1774c.f1881e));
                    break;
                case 69:
                    c13976a.m1778a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    c13976a.m1778a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c13976a.m1779b(72, typedArray.getInt(index, aVar.f1776e.f1834h0));
                    break;
                case 73:
                    c13976a.m1779b(73, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1836i0));
                    break;
                case 74:
                    c13976a.m1780c(74, typedArray.getString(index));
                    break;
                case 75:
                    c13976a.m1781d(75, typedArray.getBoolean(index, aVar.f1776e.f1850p0));
                    break;
                case 76:
                    c13976a.m1779b(76, typedArray.getInt(index, aVar.f1775d.f1867e));
                    break;
                case 77:
                    c13976a.m1780c(77, typedArray.getString(index));
                    break;
                case 78:
                    c13976a.m1779b(78, typedArray.getInt(index, aVar.f1774c.f1879c));
                    break;
                case 79:
                    c13976a.m1778a(79, typedArray.getFloat(index, aVar.f1775d.f1869g));
                    break;
                case 80:
                    c13976a.m1781d(80, typedArray.getBoolean(index, aVar.f1776e.f1846n0));
                    break;
                case 81:
                    c13976a.m1781d(81, typedArray.getBoolean(index, aVar.f1776e.f1848o0));
                    break;
                case 82:
                    c13976a.m1779b(82, typedArray.getInteger(index, aVar.f1775d.f1865c));
                    break;
                case 83:
                    c13976a.m1779b(83, m1739v(typedArray, index, aVar.f1777f.f1891i));
                    break;
                case 84:
                    c13976a.m1779b(84, typedArray.getInteger(index, aVar.f1775d.f1873k));
                    break;
                case 85:
                    c13976a.m1778a(85, typedArray.getFloat(index, aVar.f1775d.f1872j));
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f1775d.f1876n = typedArray.getResourceId(index, -1);
                        c13976a.m1779b(89, aVar.f1775d.f1876n);
                        c cVar = aVar.f1775d;
                        if (cVar.f1876n != -1) {
                            cVar.f1875m = -2;
                            c13976a.m1779b(88, -2);
                        }
                    } else if (i11 == 3) {
                        aVar.f1775d.f1874l = typedArray.getString(index);
                        c13976a.m1780c(90, aVar.f1775d.f1874l);
                        if (aVar.f1775d.f1874l.indexOf("/") > 0) {
                            aVar.f1775d.f1876n = typedArray.getResourceId(index, -1);
                            c13976a.m1779b(89, aVar.f1775d.f1876n);
                            aVar.f1775d.f1875m = -2;
                            c13976a.m1779b(88, -2);
                        } else {
                            aVar.f1775d.f1875m = -1;
                            c13976a.m1779b(88, -1);
                        }
                    } else {
                        c cVar2 = aVar.f1775d;
                        cVar2.f1875m = typedArray.getInteger(index, cVar2.f1876n);
                        c13976a.m1779b(88, aVar.f1775d.f1875m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1764h.get(index));
                    break;
                case 93:
                    c13976a.m1779b(93, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1806N));
                    break;
                case 94:
                    c13976a.m1779b(94, typedArray.getDimensionPixelSize(index, aVar.f1776e.f1813U));
                    break;
                case 95:
                    m1740w(c13976a, typedArray, index, 0);
                    break;
                case 96:
                    m1740w(c13976a, typedArray, index, 1);
                    break;
                case 97:
                    c13976a.m1779b(97, typedArray.getInt(index, aVar.f1776e.f1852q0));
                    break;
                case 98:
                    if (C4860j.f19540v0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f1772a);
                        aVar.f1772a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f1773b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f1773b = typedArray.getString(index);
                    } else {
                        aVar.f1772a = typedArray.getResourceId(index, aVar.f1772a);
                    }
                    break;
                case 99:
                    c13976a.m1781d(99, typedArray.getBoolean(index, aVar.f1776e.f1835i));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static int m1739v(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    public static void m1740w(Object obj, TypedArray typedArray, int i10, int i11) {
        int dimensionPixelSize;
        boolean z10;
        a.C13976a c13976a;
        b bVar;
        ConstraintLayout.C0315b c0315b;
        if (obj == null) {
            return;
        }
        int i12 = typedArray.peekValue(i10).type;
        if (i12 == 3) {
            m1741x(obj, typedArray.getString(i10), i11);
            return;
        }
        int i13 = 0;
        if (i12 != 5) {
            dimensionPixelSize = typedArray.getInt(i10, 0);
            if (dimensionPixelSize == -4) {
                z10 = true;
                i13 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z10 = false;
            }
            if (obj instanceof ConstraintLayout.C0315b) {
                c0315b = (ConstraintLayout.C0315b) obj;
                if (i11 == 0) {
                    ((ViewGroup.MarginLayoutParams) c0315b).width = i13;
                    c0315b.f1679a0 = z10;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) c0315b).height = i13;
                    c0315b.f1681b0 = z10;
                    return;
                }
            }
            if (obj instanceof b) {
                bVar = (b) obj;
                if (i11 == 0) {
                    bVar.f1825d = i13;
                    bVar.f1846n0 = z10;
                    return;
                } else {
                    bVar.f1827e = i13;
                    bVar.f1848o0 = z10;
                    return;
                }
            }
            if (obj instanceof a.C13976a) {
                c13976a = (a.C13976a) obj;
                if (i11 == 0) {
                    c13976a.m1779b(23, i13);
                    c13976a.m1781d(80, z10);
                } else {
                    c13976a.m1779b(21, i13);
                    c13976a.m1781d(81, z10);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i10, 0);
        i13 = dimensionPixelSize;
        z10 = false;
        if (obj instanceof ConstraintLayout.C0315b) {
            c0315b = (ConstraintLayout.C0315b) obj;
            if (i11 == 0) {
                ((ViewGroup.MarginLayoutParams) c0315b).width = i13;
                c0315b.f1679a0 = z10;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) c0315b).height = i13;
                c0315b.f1681b0 = z10;
                return;
            }
        }
        if (obj instanceof b) {
            bVar = (b) obj;
            if (i11 == 0) {
                bVar.f1825d = i13;
                bVar.f1846n0 = z10;
                return;
            } else {
                bVar.f1827e = i13;
                bVar.f1848o0 = z10;
                return;
            }
        }
        if (obj instanceof a.C13976a) {
            c13976a = (a.C13976a) obj;
            if (i11 == 0) {
                c13976a.m1779b(23, i13);
                c13976a.m1781d(80, z10);
            } else {
                c13976a.m1779b(21, i13);
                c13976a.m1781d(81, z10);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m1741x(Object obj, String str, int i10) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.C0315b) {
                    ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) obj;
                    if (i10 == 0) {
                        ((ViewGroup.MarginLayoutParams) c0315b).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0315b).height = 0;
                    }
                    m1742y(c0315b, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f1793A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C13976a) {
                        ((a.C13976a) obj).m1780c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f10 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.C0315b) {
                        ConstraintLayout.C0315b c0315b2 = (ConstraintLayout.C0315b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) c0315b2).width = 0;
                            c0315b2.f1663L = f10;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c0315b2).height = 0;
                            c0315b2.f1664M = f10;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar = (b) obj;
                        if (i10 == 0) {
                            bVar.f1825d = 0;
                            bVar.f1815W = f10;
                            return;
                        } else {
                            bVar.f1827e = 0;
                            bVar.f1814V = f10;
                            return;
                        }
                    }
                    if (obj instanceof a.C13976a) {
                        a.C13976a c13976a = (a.C13976a) obj;
                        if (i10 == 0) {
                            c13976a.m1779b(23, 0);
                            c13976a.m1778a(39, f10);
                            return;
                        } else {
                            c13976a.m1779b(21, 0);
                            c13976a.m1778a(40, f10);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.C0315b) {
                        ConstraintLayout.C0315b c0315b3 = (ConstraintLayout.C0315b) obj;
                        if (i10 == 0) {
                            ((ViewGroup.MarginLayoutParams) c0315b3).width = 0;
                            c0315b3.f1673V = fMax;
                            c0315b3.f1667P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c0315b3).height = 0;
                            c0315b3.f1674W = fMax;
                            c0315b3.f1668Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i10 == 0) {
                            bVar2.f1825d = 0;
                            bVar2.f1830f0 = fMax;
                            bVar2.f1818Z = 2;
                            return;
                        } else {
                            bVar2.f1827e = 0;
                            bVar2.f1832g0 = fMax;
                            bVar2.f1820a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C13976a) {
                        a.C13976a c13976a2 = (a.C13976a) obj;
                        if (i10 == 0) {
                            c13976a2.m1779b(23, 0);
                            c13976a2.m1779b(54, 2);
                        } else {
                            c13976a2.m1779b(21, 0);
                            c13976a2.m1779b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m1742y(ConstraintLayout.C0315b c0315b, String str) {
        float fAbs = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i10 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f10 = Float.parseFloat(strSubstring3);
                        float f11 = Float.parseFloat(strSubstring4);
                        if (f10 > 0.0f && f11 > 0.0f) {
                            fAbs = i10 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c0315b.f1660I = str;
        c0315b.f1661J = fAbs;
        c0315b.f1662K = i10;
    }

    /* JADX INFO: renamed from: B */
    public void m1743B(int i10, float f10) {
        m1766s(i10).f1776e.f1860y = f10;
    }

    /* JADX INFO: renamed from: C */
    public void m1744C(int i10, int i11) {
        m1766s(i10).f1776e.f1816X = i11;
    }

    /* JADX INFO: renamed from: D */
    public void m1745D(int i10, float f10) {
        m1766s(i10).f1776e.f1815W = f10;
    }

    /* JADX INFO: renamed from: E */
    public void m1746E(int i10, int i11, int i12) {
        a aVarM1766s = m1766s(i10);
        switch (i11) {
            case 1:
                aVarM1766s.f1776e.f1800H = i12;
                return;
            case 2:
                aVarM1766s.f1776e.f1801I = i12;
                return;
            case 3:
                aVarM1766s.f1776e.f1802J = i12;
                return;
            case 4:
                aVarM1766s.f1776e.f1803K = i12;
                return;
            case 5:
                aVarM1766s.f1776e.f1806N = i12;
                return;
            case 6:
                aVarM1766s.f1776e.f1805M = i12;
                return;
            case 7:
                aVarM1766s.f1776e.f1804L = i12;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* JADX INFO: renamed from: F */
    public void m1747F(int i10, float f10) {
        m1766s(i10).f1776e.f1861z = f10;
    }

    /* JADX INFO: renamed from: G */
    public void m1748G(int i10, int i11) {
        m1766s(i10).f1776e.f1817Y = i11;
    }

    /* JADX INFO: renamed from: H */
    public final String m1749H(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    /* JADX INFO: renamed from: c */
    public void m1750c(ConstraintLayout constraintLayout) {
        m1751d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: renamed from: d */
    public void m1751d(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f1771f.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f1771f.containsKey(Integer.valueOf(id2))) {
                Log.w("ConstraintSet", "id unknown " + C4851a.m23025b(childAt));
            } else {
                if (this.f1770e && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (this.f1771f.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = this.f1771f.get(Integer.valueOf(id2));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f1776e.f1838j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id2);
                                barrier.setType(aVar.f1776e.f1834h0);
                                barrier.setMargin(aVar.f1776e.f1836i0);
                                barrier.setAllowsGoneWidget(aVar.f1776e.f1850p0);
                                b bVar = aVar.f1776e;
                                int[] iArr = bVar.f1840k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f1842l0;
                                    if (str != null) {
                                        bVar.f1840k0 = m1763p(barrier, str);
                                        barrier.setReferencedIds(aVar.f1776e.f1840k0);
                                    }
                                }
                            }
                            ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) childAt.getLayoutParams();
                            c0315b.m1709a();
                            aVar.m1773d(c0315b);
                            if (z10) {
                                C0318a.m1717e(childAt, aVar.f1778g);
                            }
                            childAt.setLayoutParams(c0315b);
                            d dVar = aVar.f1774c;
                            if (dVar.f1879c == 0) {
                                childAt.setVisibility(dVar.f1878b);
                            }
                            childAt.setAlpha(aVar.f1774c.f1880d);
                            childAt.setRotation(aVar.f1777f.f1884b);
                            childAt.setRotationX(aVar.f1777f.f1885c);
                            childAt.setRotationY(aVar.f1777f.f1886d);
                            childAt.setScaleX(aVar.f1777f.f1887e);
                            childAt.setScaleY(aVar.f1777f.f1888f);
                            e eVar = aVar.f1777f;
                            if (eVar.f1891i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f1777f.f1891i);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f1889g)) {
                                    childAt.setPivotX(aVar.f1777f.f1889g);
                                }
                                if (!Float.isNaN(aVar.f1777f.f1890h)) {
                                    childAt.setPivotY(aVar.f1777f.f1890h);
                                }
                            }
                            childAt.setTranslationX(aVar.f1777f.f1892j);
                            childAt.setTranslationY(aVar.f1777f.f1893k);
                            childAt.setTranslationZ(aVar.f1777f.f1894l);
                            e eVar2 = aVar.f1777f;
                            if (eVar2.f1895m) {
                                childAt.setElevation(eVar2.f1896n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.f1771f.get(num);
            if (aVar2 != null) {
                if (aVar2.f1776e.f1838j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar2 = aVar2.f1776e;
                    int[] iArr2 = bVar2.f1840k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar2.f1842l0;
                        if (str2 != null) {
                            bVar2.f1840k0 = m1763p(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f1776e.f1840k0);
                        }
                    }
                    barrier2.setType(aVar2.f1776e.f1834h0);
                    barrier2.setMargin(aVar2.f1776e.f1836i0);
                    ConstraintLayout.C0315b c0315bGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.m1735s();
                    aVar2.m1773d(c0315bGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, c0315bGenerateDefaultLayoutParams);
                }
                if (aVar2.f1776e.f1819a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.C0315b c0315bGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.m1773d(c0315bGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, c0315bGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof AbstractC0319b) {
                ((AbstractC0319b) childAt2).mo1727i(constraintLayout);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m1752e(Context context, int i10) {
        m1753f((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    /* JADX INFO: renamed from: f */
    public void m1753f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f1771f.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f1770e && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f1771f.containsKey(Integer.valueOf(id2))) {
                this.f1771f.put(Integer.valueOf(id2), new a());
            }
            a aVar = this.f1771f.get(Integer.valueOf(id2));
            if (aVar != null) {
                aVar.f1778g = C0318a.m1715a(this.f1769d, childAt);
                aVar.m1775f(id2, c0315b);
                aVar.f1774c.f1878b = childAt.getVisibility();
                aVar.f1774c.f1880d = childAt.getAlpha();
                aVar.f1777f.f1884b = childAt.getRotation();
                aVar.f1777f.f1885c = childAt.getRotationX();
                aVar.f1777f.f1886d = childAt.getRotationY();
                aVar.f1777f.f1887e = childAt.getScaleX();
                aVar.f1777f.f1888f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f1777f;
                    eVar.f1889g = pivotX;
                    eVar.f1890h = pivotY;
                }
                aVar.f1777f.f1892j = childAt.getTranslationX();
                aVar.f1777f.f1893k = childAt.getTranslationY();
                aVar.f1777f.f1894l = childAt.getTranslationZ();
                e eVar2 = aVar.f1777f;
                if (eVar2.f1895m) {
                    eVar2.f1896n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f1776e.f1850p0 = barrier.getAllowsGoneWidget();
                    aVar.f1776e.f1840k0 = barrier.getReferencedIds();
                    aVar.f1776e.f1834h0 = barrier.getType();
                    aVar.f1776e.f1836i0 = barrier.getMargin();
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m1754g(C0321d c0321d) {
        int childCount = c0321d.getChildCount();
        this.f1771f.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = c0321d.getChildAt(i10);
            C0321d.a aVar = (C0321d.a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (this.f1770e && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f1771f.containsKey(Integer.valueOf(id2))) {
                this.f1771f.put(Integer.valueOf(id2), new a());
            }
            a aVar2 = this.f1771f.get(Integer.valueOf(id2));
            if (aVar2 != null) {
                if (childAt instanceof AbstractC0319b) {
                    aVar2.m1777h((AbstractC0319b) childAt, id2, aVar);
                }
                aVar2.m1776g(id2, aVar);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m1755h(int i10, int i11, int i12, int i13) {
        if (!this.f1771f.containsKey(Integer.valueOf(i10))) {
            this.f1771f.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f1771f.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    b bVar = aVar.f1776e;
                    bVar.f1837j = i12;
                    bVar.f1839k = -1;
                    return;
                } else if (i13 == 2) {
                    b bVar2 = aVar.f1776e;
                    bVar2.f1839k = i12;
                    bVar2.f1837j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + m1749H(i13) + " undefined");
                }
            case 2:
                if (i13 == 1) {
                    b bVar3 = aVar.f1776e;
                    bVar3.f1841l = i12;
                    bVar3.f1843m = -1;
                    return;
                } else if (i13 == 2) {
                    b bVar4 = aVar.f1776e;
                    bVar4.f1843m = i12;
                    bVar4.f1841l = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                }
            case 3:
                if (i13 == 3) {
                    b bVar5 = aVar.f1776e;
                    bVar5.f1845n = i12;
                    bVar5.f1847o = -1;
                    bVar5.f1853r = -1;
                    bVar5.f1854s = -1;
                    bVar5.f1855t = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                }
                b bVar6 = aVar.f1776e;
                bVar6.f1847o = i12;
                bVar6.f1845n = -1;
                bVar6.f1853r = -1;
                bVar6.f1854s = -1;
                bVar6.f1855t = -1;
                return;
            case 4:
                if (i13 == 4) {
                    b bVar7 = aVar.f1776e;
                    bVar7.f1851q = i12;
                    bVar7.f1849p = -1;
                    bVar7.f1853r = -1;
                    bVar7.f1854s = -1;
                    bVar7.f1855t = -1;
                    return;
                }
                if (i13 != 3) {
                    throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                }
                b bVar8 = aVar.f1776e;
                bVar8.f1849p = i12;
                bVar8.f1851q = -1;
                bVar8.f1853r = -1;
                bVar8.f1854s = -1;
                bVar8.f1855t = -1;
                return;
            case 5:
                if (i13 == 5) {
                    b bVar9 = aVar.f1776e;
                    bVar9.f1853r = i12;
                    bVar9.f1851q = -1;
                    bVar9.f1849p = -1;
                    bVar9.f1845n = -1;
                    bVar9.f1847o = -1;
                    return;
                }
                if (i13 == 3) {
                    b bVar10 = aVar.f1776e;
                    bVar10.f1854s = i12;
                    bVar10.f1851q = -1;
                    bVar10.f1849p = -1;
                    bVar10.f1845n = -1;
                    bVar10.f1847o = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                }
                b bVar11 = aVar.f1776e;
                bVar11.f1855t = i12;
                bVar11.f1851q = -1;
                bVar11.f1849p = -1;
                bVar11.f1845n = -1;
                bVar11.f1847o = -1;
                return;
            case 6:
                if (i13 == 6) {
                    b bVar12 = aVar.f1776e;
                    bVar12.f1857v = i12;
                    bVar12.f1856u = -1;
                    return;
                } else if (i13 == 7) {
                    b bVar13 = aVar.f1776e;
                    bVar13.f1856u = i12;
                    bVar13.f1857v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                }
            case 7:
                if (i13 == 7) {
                    b bVar14 = aVar.f1776e;
                    bVar14.f1859x = i12;
                    bVar14.f1858w = -1;
                    return;
                } else if (i13 == 6) {
                    b bVar15 = aVar.f1776e;
                    bVar15.f1858w = i12;
                    bVar15.f1859x = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                }
            default:
                throw new IllegalArgumentException(m1749H(i11) + " to " + m1749H(i13) + " unknown");
        }
    }

    /* JADX INFO: renamed from: i */
    public void m1756i(int i10, int i11, int i12, int i13, int i14) {
        if (!this.f1771f.containsKey(Integer.valueOf(i10))) {
            this.f1771f.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f1771f.get(Integer.valueOf(i10));
        if (aVar == null) {
            return;
        }
        switch (i11) {
            case 1:
                if (i13 == 1) {
                    b bVar = aVar.f1776e;
                    bVar.f1837j = i12;
                    bVar.f1839k = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("Left to " + m1749H(i13) + " undefined");
                    }
                    b bVar2 = aVar.f1776e;
                    bVar2.f1839k = i12;
                    bVar2.f1837j = -1;
                }
                aVar.f1776e.f1800H = i14;
                return;
            case 2:
                if (i13 == 1) {
                    b bVar3 = aVar.f1776e;
                    bVar3.f1841l = i12;
                    bVar3.f1843m = -1;
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                    }
                    b bVar4 = aVar.f1776e;
                    bVar4.f1843m = i12;
                    bVar4.f1841l = -1;
                }
                aVar.f1776e.f1801I = i14;
                return;
            case 3:
                if (i13 == 3) {
                    b bVar5 = aVar.f1776e;
                    bVar5.f1845n = i12;
                    bVar5.f1847o = -1;
                    bVar5.f1853r = -1;
                    bVar5.f1854s = -1;
                    bVar5.f1855t = -1;
                } else {
                    if (i13 != 4) {
                        throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                    }
                    b bVar6 = aVar.f1776e;
                    bVar6.f1847o = i12;
                    bVar6.f1845n = -1;
                    bVar6.f1853r = -1;
                    bVar6.f1854s = -1;
                    bVar6.f1855t = -1;
                }
                aVar.f1776e.f1802J = i14;
                return;
            case 4:
                if (i13 == 4) {
                    b bVar7 = aVar.f1776e;
                    bVar7.f1851q = i12;
                    bVar7.f1849p = -1;
                    bVar7.f1853r = -1;
                    bVar7.f1854s = -1;
                    bVar7.f1855t = -1;
                } else {
                    if (i13 != 3) {
                        throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                    }
                    b bVar8 = aVar.f1776e;
                    bVar8.f1849p = i12;
                    bVar8.f1851q = -1;
                    bVar8.f1853r = -1;
                    bVar8.f1854s = -1;
                    bVar8.f1855t = -1;
                }
                aVar.f1776e.f1803K = i14;
                return;
            case 5:
                if (i13 == 5) {
                    b bVar9 = aVar.f1776e;
                    bVar9.f1853r = i12;
                    bVar9.f1851q = -1;
                    bVar9.f1849p = -1;
                    bVar9.f1845n = -1;
                    bVar9.f1847o = -1;
                    return;
                }
                if (i13 == 3) {
                    b bVar10 = aVar.f1776e;
                    bVar10.f1854s = i12;
                    bVar10.f1851q = -1;
                    bVar10.f1849p = -1;
                    bVar10.f1845n = -1;
                    bVar10.f1847o = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                }
                b bVar11 = aVar.f1776e;
                bVar11.f1855t = i12;
                bVar11.f1851q = -1;
                bVar11.f1849p = -1;
                bVar11.f1845n = -1;
                bVar11.f1847o = -1;
                return;
            case 6:
                if (i13 == 6) {
                    b bVar12 = aVar.f1776e;
                    bVar12.f1857v = i12;
                    bVar12.f1856u = -1;
                } else {
                    if (i13 != 7) {
                        throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                    }
                    b bVar13 = aVar.f1776e;
                    bVar13.f1856u = i12;
                    bVar13.f1857v = -1;
                }
                aVar.f1776e.f1805M = i14;
                return;
            case 7:
                if (i13 == 7) {
                    b bVar14 = aVar.f1776e;
                    bVar14.f1859x = i12;
                    bVar14.f1858w = -1;
                } else {
                    if (i13 != 6) {
                        throw new IllegalArgumentException("right to " + m1749H(i13) + " undefined");
                    }
                    b bVar15 = aVar.f1776e;
                    bVar15.f1858w = i12;
                    bVar15.f1859x = -1;
                }
                aVar.f1776e.f1804L = i14;
                return;
            default:
                throw new IllegalArgumentException(m1749H(i11) + " to " + m1749H(i13) + " unknown");
        }
    }

    /* JADX INFO: renamed from: j */
    public void m1757j(int i10, int i11, int i12, float f10) {
        b bVar = m1766s(i10).f1776e;
        bVar.f1794B = i11;
        bVar.f1795C = i12;
        bVar.f1796D = f10;
    }

    /* JADX INFO: renamed from: k */
    public void m1758k(int i10, int i11) {
        m1766s(i10).f1776e.f1818Z = i11;
    }

    /* JADX INFO: renamed from: l */
    public void m1759l(int i10, int i11) {
        m1766s(i10).f1776e.f1827e = i11;
    }

    /* JADX INFO: renamed from: m */
    public void m1760m(int i10, int i11) {
        m1766s(i10).f1776e.f1825d = i11;
    }

    /* JADX INFO: renamed from: n */
    public void m1761n(int i10, boolean z10) {
        m1766s(i10).f1776e.f1848o0 = z10;
    }

    /* JADX INFO: renamed from: o */
    public void m1762o(int i10, boolean z10) {
        m1766s(i10).f1776e.f1846n0 = z10;
    }

    /* JADX INFO: renamed from: p */
    public final int[] m1763p(View view, String str) {
        int iIntValue;
        Object objM1698l;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            try {
                iIntValue = C5592c.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objM1698l = ((ConstraintLayout) view.getParent()).m1698l(0, strTrim)) != null && (objM1698l instanceof Integer)) {
                iIntValue = ((Integer) objM1698l).intValue();
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    /* JADX INFO: renamed from: q */
    public void m1764q(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            m1766s(iArr[0]).f1776e.f1814V = fArr[0];
        }
        m1766s(iArr[0]).f1776e.f1817Y = i14;
        m1756i(iArr[0], 3, i10, i11, 0);
        for (int i15 = 1; i15 < iArr.length; i15++) {
            int i16 = i15 - 1;
            m1756i(iArr[i15], 3, iArr[i16], 4, 0);
            m1756i(iArr[i16], 4, iArr[i15], 3, 0);
            if (fArr != null) {
                m1766s(iArr[i15]).f1776e.f1814V = fArr[i15];
            }
        }
        m1756i(iArr[iArr.length - 1], 4, i12, i13, 0);
    }

    /* JADX INFO: renamed from: r */
    public final a m1765r(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? C5593d.f22052S2 : C5593d.f22122b);
        m1769z(aVar, typedArrayObtainStyledAttributes, z10);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* JADX INFO: renamed from: s */
    public final a m1766s(int i10) {
        if (!this.f1771f.containsKey(Integer.valueOf(i10))) {
            this.f1771f.put(Integer.valueOf(i10), new a());
        }
        return this.f1771f.get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: t */
    public void m1767t(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM1765r = m1765r(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM1765r.f1776e.f1819a = true;
                    }
                    this.f1771f.put(Integer.valueOf(aVarM1765r.f1772a), aVarM1765r);
                }
            }
        } catch (IOException e10) {
            Log.e("ConstraintSet", "Error parsing resource: " + i10, e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintSet", "Error parsing resource: " + i10, e11);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: u */
    public void m1768u(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            a aVarM1765r = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (aVarM1765r == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM1765r.f1776e.m1783b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (aVarM1765r == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM1765r.f1775d.m1785b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                aVarM1765r = m1765r(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (aVarM1765r == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM1765r.f1774c.m1787b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (aVarM1765r == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVarM1765r.f1777f.m1789b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                aVarM1765r = m1765r(context, Xml.asAttributeSet(xmlPullParser), false);
                                b bVar = aVarM1765r.f1776e;
                                bVar.f1819a = true;
                                bVar.f1821b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                aVarM1765r = m1765r(context, Xml.asAttributeSet(xmlPullParser), false);
                                aVarM1765r.f1776e.f1838j0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                aVarM1765r = m1765r(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (aVarM1765r == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    C0318a.m1716d(context, xmlPullParser, aVarM1765r.f1778g);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f1771f.put(Integer.valueOf(aVarM1765r.f1772a), aVarM1765r);
                    aVarM1765r = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            Log.e("ConstraintSet", "Error parsing XML resource", e10);
        } catch (XmlPullParserException e11) {
            Log.e("ConstraintSet", "Error parsing XML resource", e11);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m1769z(a aVar, TypedArray typedArray, boolean z10) {
        if (z10) {
            m1736A(aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != C5593d.f22140d && C5593d.f22297v != index && C5593d.f22305w != index) {
                aVar.f1775d.f1863a = true;
                aVar.f1776e.f1821b = true;
                aVar.f1774c.f1877a = true;
                aVar.f1777f.f1883a = true;
            }
            switch (f1764h.get(index)) {
                case 1:
                    b bVar = aVar.f1776e;
                    bVar.f1853r = m1739v(typedArray, index, bVar.f1853r);
                    break;
                case 2:
                    b bVar2 = aVar.f1776e;
                    bVar2.f1803K = typedArray.getDimensionPixelSize(index, bVar2.f1803K);
                    break;
                case 3:
                    b bVar3 = aVar.f1776e;
                    bVar3.f1851q = m1739v(typedArray, index, bVar3.f1851q);
                    break;
                case 4:
                    b bVar4 = aVar.f1776e;
                    bVar4.f1849p = m1739v(typedArray, index, bVar4.f1849p);
                    break;
                case 5:
                    aVar.f1776e.f1793A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f1776e;
                    bVar5.f1797E = typedArray.getDimensionPixelOffset(index, bVar5.f1797E);
                    break;
                case 7:
                    b bVar6 = aVar.f1776e;
                    bVar6.f1798F = typedArray.getDimensionPixelOffset(index, bVar6.f1798F);
                    break;
                case 8:
                    b bVar7 = aVar.f1776e;
                    bVar7.f1804L = typedArray.getDimensionPixelSize(index, bVar7.f1804L);
                    break;
                case 9:
                    b bVar8 = aVar.f1776e;
                    bVar8.f1859x = m1739v(typedArray, index, bVar8.f1859x);
                    break;
                case 10:
                    b bVar9 = aVar.f1776e;
                    bVar9.f1858w = m1739v(typedArray, index, bVar9.f1858w);
                    break;
                case 11:
                    b bVar10 = aVar.f1776e;
                    bVar10.f1810R = typedArray.getDimensionPixelSize(index, bVar10.f1810R);
                    break;
                case 12:
                    b bVar11 = aVar.f1776e;
                    bVar11.f1811S = typedArray.getDimensionPixelSize(index, bVar11.f1811S);
                    break;
                case 13:
                    b bVar12 = aVar.f1776e;
                    bVar12.f1807O = typedArray.getDimensionPixelSize(index, bVar12.f1807O);
                    break;
                case 14:
                    b bVar13 = aVar.f1776e;
                    bVar13.f1809Q = typedArray.getDimensionPixelSize(index, bVar13.f1809Q);
                    break;
                case 15:
                    b bVar14 = aVar.f1776e;
                    bVar14.f1812T = typedArray.getDimensionPixelSize(index, bVar14.f1812T);
                    break;
                case 16:
                    b bVar15 = aVar.f1776e;
                    bVar15.f1808P = typedArray.getDimensionPixelSize(index, bVar15.f1808P);
                    break;
                case 17:
                    b bVar16 = aVar.f1776e;
                    bVar16.f1829f = typedArray.getDimensionPixelOffset(index, bVar16.f1829f);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    b bVar17 = aVar.f1776e;
                    bVar17.f1831g = typedArray.getDimensionPixelOffset(index, bVar17.f1831g);
                    break;
                case 19:
                    b bVar18 = aVar.f1776e;
                    bVar18.f1833h = typedArray.getFloat(index, bVar18.f1833h);
                    break;
                case 20:
                    b bVar19 = aVar.f1776e;
                    bVar19.f1860y = typedArray.getFloat(index, bVar19.f1860y);
                    break;
                case 21:
                    b bVar20 = aVar.f1776e;
                    bVar20.f1827e = typedArray.getLayoutDimension(index, bVar20.f1827e);
                    break;
                case 22:
                    d dVar = aVar.f1774c;
                    dVar.f1878b = typedArray.getInt(index, dVar.f1878b);
                    d dVar2 = aVar.f1774c;
                    dVar2.f1878b = f1763g[dVar2.f1878b];
                    break;
                case 23:
                    b bVar21 = aVar.f1776e;
                    bVar21.f1825d = typedArray.getLayoutDimension(index, bVar21.f1825d);
                    break;
                case 24:
                    b bVar22 = aVar.f1776e;
                    bVar22.f1800H = typedArray.getDimensionPixelSize(index, bVar22.f1800H);
                    break;
                case 25:
                    b bVar23 = aVar.f1776e;
                    bVar23.f1837j = m1739v(typedArray, index, bVar23.f1837j);
                    break;
                case 26:
                    b bVar24 = aVar.f1776e;
                    bVar24.f1839k = m1739v(typedArray, index, bVar24.f1839k);
                    break;
                case 27:
                    b bVar25 = aVar.f1776e;
                    bVar25.f1799G = typedArray.getInt(index, bVar25.f1799G);
                    break;
                case 28:
                    b bVar26 = aVar.f1776e;
                    bVar26.f1801I = typedArray.getDimensionPixelSize(index, bVar26.f1801I);
                    break;
                case 29:
                    b bVar27 = aVar.f1776e;
                    bVar27.f1841l = m1739v(typedArray, index, bVar27.f1841l);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    b bVar28 = aVar.f1776e;
                    bVar28.f1843m = m1739v(typedArray, index, bVar28.f1843m);
                    break;
                case 31:
                    b bVar29 = aVar.f1776e;
                    bVar29.f1805M = typedArray.getDimensionPixelSize(index, bVar29.f1805M);
                    break;
                case Barcode.FORMAT_EAN_13 /* 32 */:
                    b bVar30 = aVar.f1776e;
                    bVar30.f1856u = m1739v(typedArray, index, bVar30.f1856u);
                    break;
                case 33:
                    b bVar31 = aVar.f1776e;
                    bVar31.f1857v = m1739v(typedArray, index, bVar31.f1857v);
                    break;
                case 34:
                    b bVar32 = aVar.f1776e;
                    bVar32.f1802J = typedArray.getDimensionPixelSize(index, bVar32.f1802J);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    b bVar33 = aVar.f1776e;
                    bVar33.f1847o = m1739v(typedArray, index, bVar33.f1847o);
                    break;
                case 36:
                    b bVar34 = aVar.f1776e;
                    bVar34.f1845n = m1739v(typedArray, index, bVar34.f1845n);
                    break;
                case 37:
                    b bVar35 = aVar.f1776e;
                    bVar35.f1861z = typedArray.getFloat(index, bVar35.f1861z);
                    break;
                case 38:
                    aVar.f1772a = typedArray.getResourceId(index, aVar.f1772a);
                    break;
                case 39:
                    b bVar36 = aVar.f1776e;
                    bVar36.f1815W = typedArray.getFloat(index, bVar36.f1815W);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    b bVar37 = aVar.f1776e;
                    bVar37.f1814V = typedArray.getFloat(index, bVar37.f1814V);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    b bVar38 = aVar.f1776e;
                    bVar38.f1816X = typedArray.getInt(index, bVar38.f1816X);
                    break;
                case 42:
                    b bVar39 = aVar.f1776e;
                    bVar39.f1817Y = typedArray.getInt(index, bVar39.f1817Y);
                    break;
                case 43:
                    d dVar3 = aVar.f1774c;
                    dVar3.f1880d = typedArray.getFloat(index, dVar3.f1880d);
                    break;
                case 44:
                    e eVar = aVar.f1777f;
                    eVar.f1895m = true;
                    eVar.f1896n = typedArray.getDimension(index, eVar.f1896n);
                    break;
                case 45:
                    e eVar2 = aVar.f1777f;
                    eVar2.f1885c = typedArray.getFloat(index, eVar2.f1885c);
                    break;
                case 46:
                    e eVar3 = aVar.f1777f;
                    eVar3.f1886d = typedArray.getFloat(index, eVar3.f1886d);
                    break;
                case 47:
                    e eVar4 = aVar.f1777f;
                    eVar4.f1887e = typedArray.getFloat(index, eVar4.f1887e);
                    break;
                case 48:
                    e eVar5 = aVar.f1777f;
                    eVar5.f1888f = typedArray.getFloat(index, eVar5.f1888f);
                    break;
                case 49:
                    e eVar6 = aVar.f1777f;
                    eVar6.f1889g = typedArray.getDimension(index, eVar6.f1889g);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    e eVar7 = aVar.f1777f;
                    eVar7.f1890h = typedArray.getDimension(index, eVar7.f1890h);
                    break;
                case 51:
                    e eVar8 = aVar.f1777f;
                    eVar8.f1892j = typedArray.getDimension(index, eVar8.f1892j);
                    break;
                case 52:
                    e eVar9 = aVar.f1777f;
                    eVar9.f1893k = typedArray.getDimension(index, eVar9.f1893k);
                    break;
                case 53:
                    e eVar10 = aVar.f1777f;
                    eVar10.f1894l = typedArray.getDimension(index, eVar10.f1894l);
                    break;
                case 54:
                    b bVar40 = aVar.f1776e;
                    bVar40.f1818Z = typedArray.getInt(index, bVar40.f1818Z);
                    break;
                case 55:
                    b bVar41 = aVar.f1776e;
                    bVar41.f1820a0 = typedArray.getInt(index, bVar41.f1820a0);
                    break;
                case 56:
                    b bVar42 = aVar.f1776e;
                    bVar42.f1822b0 = typedArray.getDimensionPixelSize(index, bVar42.f1822b0);
                    break;
                case 57:
                    b bVar43 = aVar.f1776e;
                    bVar43.f1824c0 = typedArray.getDimensionPixelSize(index, bVar43.f1824c0);
                    break;
                case 58:
                    b bVar44 = aVar.f1776e;
                    bVar44.f1826d0 = typedArray.getDimensionPixelSize(index, bVar44.f1826d0);
                    break;
                case 59:
                    b bVar45 = aVar.f1776e;
                    bVar45.f1828e0 = typedArray.getDimensionPixelSize(index, bVar45.f1828e0);
                    break;
                case 60:
                    e eVar11 = aVar.f1777f;
                    eVar11.f1884b = typedArray.getFloat(index, eVar11.f1884b);
                    break;
                case 61:
                    b bVar46 = aVar.f1776e;
                    bVar46.f1794B = m1739v(typedArray, index, bVar46.f1794B);
                    break;
                case 62:
                    b bVar47 = aVar.f1776e;
                    bVar47.f1795C = typedArray.getDimensionPixelSize(index, bVar47.f1795C);
                    break;
                case 63:
                    b bVar48 = aVar.f1776e;
                    bVar48.f1796D = typedArray.getFloat(index, bVar48.f1796D);
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    c cVar = aVar.f1775d;
                    cVar.f1864b = m1739v(typedArray, index, cVar.f1864b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f1775d.f1866d = typedArray.getString(index);
                    } else {
                        aVar.f1775d.f1866d = C0057b.f114c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    aVar.f1775d.f1868f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f1775d;
                    cVar2.f1871i = typedArray.getFloat(index, cVar2.f1871i);
                    break;
                case 68:
                    d dVar4 = aVar.f1774c;
                    dVar4.f1881e = typedArray.getFloat(index, dVar4.f1881e);
                    break;
                case 69:
                    aVar.f1776e.f1830f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    aVar.f1776e.f1832g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f1776e;
                    bVar49.f1834h0 = typedArray.getInt(index, bVar49.f1834h0);
                    break;
                case 73:
                    b bVar50 = aVar.f1776e;
                    bVar50.f1836i0 = typedArray.getDimensionPixelSize(index, bVar50.f1836i0);
                    break;
                case 74:
                    aVar.f1776e.f1842l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f1776e;
                    bVar51.f1850p0 = typedArray.getBoolean(index, bVar51.f1850p0);
                    break;
                case 76:
                    c cVar3 = aVar.f1775d;
                    cVar3.f1867e = typedArray.getInt(index, cVar3.f1867e);
                    break;
                case 77:
                    aVar.f1776e.f1844m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f1774c;
                    dVar5.f1879c = typedArray.getInt(index, dVar5.f1879c);
                    break;
                case 79:
                    c cVar4 = aVar.f1775d;
                    cVar4.f1869g = typedArray.getFloat(index, cVar4.f1869g);
                    break;
                case 80:
                    b bVar52 = aVar.f1776e;
                    bVar52.f1846n0 = typedArray.getBoolean(index, bVar52.f1846n0);
                    break;
                case 81:
                    b bVar53 = aVar.f1776e;
                    bVar53.f1848o0 = typedArray.getBoolean(index, bVar53.f1848o0);
                    break;
                case 82:
                    c cVar5 = aVar.f1775d;
                    cVar5.f1865c = typedArray.getInteger(index, cVar5.f1865c);
                    break;
                case 83:
                    e eVar12 = aVar.f1777f;
                    eVar12.f1891i = m1739v(typedArray, index, eVar12.f1891i);
                    break;
                case 84:
                    c cVar6 = aVar.f1775d;
                    cVar6.f1873k = typedArray.getInteger(index, cVar6.f1873k);
                    break;
                case 85:
                    c cVar7 = aVar.f1775d;
                    cVar7.f1872j = typedArray.getFloat(index, cVar7.f1872j);
                    break;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 == 1) {
                        aVar.f1775d.f1876n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f1775d;
                        if (cVar8.f1876n != -1) {
                            cVar8.f1875m = -2;
                        }
                    } else if (i11 == 3) {
                        aVar.f1775d.f1874l = typedArray.getString(index);
                        if (aVar.f1775d.f1874l.indexOf("/") > 0) {
                            aVar.f1775d.f1876n = typedArray.getResourceId(index, -1);
                            aVar.f1775d.f1875m = -2;
                        } else {
                            aVar.f1775d.f1875m = -1;
                        }
                    } else {
                        c cVar9 = aVar.f1775d;
                        cVar9.f1875m = typedArray.getInteger(index, cVar9.f1876n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f1764h.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f1764h.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f1776e;
                    bVar54.f1854s = m1739v(typedArray, index, bVar54.f1854s);
                    break;
                case 92:
                    b bVar55 = aVar.f1776e;
                    bVar55.f1855t = m1739v(typedArray, index, bVar55.f1855t);
                    break;
                case 93:
                    b bVar56 = aVar.f1776e;
                    bVar56.f1806N = typedArray.getDimensionPixelSize(index, bVar56.f1806N);
                    break;
                case 94:
                    b bVar57 = aVar.f1776e;
                    bVar57.f1813U = typedArray.getDimensionPixelSize(index, bVar57.f1813U);
                    break;
                case 95:
                    m1740w(aVar.f1776e, typedArray, index, 0);
                    break;
                case 96:
                    m1740w(aVar.f1776e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f1776e;
                    bVar58.f1852q0 = typedArray.getInt(index, bVar58.f1852q0);
                    break;
            }
        }
        b bVar59 = aVar.f1776e;
        if (bVar59.f1842l0 != null) {
            bVar59.f1840k0 = null;
        }
    }
}
