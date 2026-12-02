package p013ah;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p531wg.C12582a;
import p531wg.C12585d;
import p622zg.C13853c;
import p622zg.EnumC13851a;
import p622zg.EnumC13852b;
import vg.C12105c;

/* JADX INFO: renamed from: ah.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C0183f {

    /* JADX INFO: renamed from: a */
    public final String f539a;

    /* JADX INFO: renamed from: b */
    public final boolean f540b;

    /* JADX INFO: renamed from: c */
    public final C12585d f541c;

    /* JADX INFO: renamed from: d */
    public final EnumC13851a f542d;

    /* JADX INFO: renamed from: ah.f$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f543a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f544b;

        static {
            int[] iArr = new int[EnumC13852b.values().length];
            f544b = iArr;
            try {
                iArr[EnumC13852b.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f544b[EnumC13852b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f544b[EnumC13852b.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f544b[EnumC13852b.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f544b[EnumC13852b.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[d.values().length];
            f543a = iArr2;
            try {
                iArr2[d.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f543a[d.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f543a[d.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: ah.f$b */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final EnumC13852b f545a;

        /* JADX INFO: renamed from: b */
        public final int f546b;

        /* JADX INFO: renamed from: c */
        public final int f547c;

        /* JADX INFO: renamed from: d */
        public final int f548d;

        /* JADX INFO: renamed from: e */
        public final b f549e;

        /* JADX INFO: renamed from: f */
        public final int f550f;

        public /* synthetic */ b(C0183f c0183f, EnumC13852b enumC13852b, int i10, int i11, int i12, b bVar, C13853c c13853c, a aVar) {
            this(enumC13852b, i10, i11, i12, bVar, c13853c);
        }

        public b(EnumC13852b enumC13852b, int i10, int i11, int i12, b bVar, C13853c c13853c) {
            this.f545a = enumC13852b;
            this.f546b = i10;
            EnumC13852b enumC13852b2 = EnumC13852b.BYTE;
            int i13 = (enumC13852b == enumC13852b2 || bVar == null) ? i11 : bVar.f547c;
            this.f547c = i13;
            this.f548d = i12;
            this.f549e = bVar;
            boolean z10 = false;
            int iM52428b = bVar != null ? bVar.f550f : 0;
            if ((enumC13852b == enumC13852b2 && bVar == null && i13 != 0) || (bVar != null && i13 != bVar.f547c)) {
                z10 = true;
            }
            iM52428b = (bVar == null || enumC13852b != bVar.f545a || z10) ? iM52428b + enumC13852b.m52428b(c13853c) + 4 : iM52428b;
            int i14 = a.f544b[enumC13852b.ordinal()];
            if (i14 == 1) {
                iM52428b += 13;
            } else if (i14 == 2) {
                iM52428b += i12 == 1 ? 6 : 11;
            } else if (i14 == 3) {
                iM52428b += i12 != 1 ? i12 == 2 ? 7 : 10 : 4;
            } else if (i14 == 4) {
                iM52428b += C0183f.this.f541c.m48178b(C0183f.this.f539a.substring(i10, i12 + i10), i11).length * 8;
                if (z10) {
                    iM52428b += 12;
                }
            }
            this.f550f = iM52428b;
        }
    }

    /* JADX INFO: renamed from: ah.f$c */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final List<a> f552a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final C13853c f553b;

        /* JADX INFO: renamed from: ah.f$c$a */
        public final class a {

            /* JADX INFO: renamed from: a */
            public final EnumC13852b f555a;

            /* JADX INFO: renamed from: b */
            public final int f556b;

            /* JADX INFO: renamed from: c */
            public final int f557c;

            /* JADX INFO: renamed from: d */
            public final int f558d;

            public a(EnumC13852b enumC13852b, int i10, int i11, int i12) {
                this.f555a = enumC13852b;
                this.f556b = i10;
                this.f557c = i11;
                this.f558d = i12;
            }

            /* JADX INFO: renamed from: d */
            public final void m594d(C12582a c12582a) {
                c12582a.m48161c(this.f555a.m52427a(), 4);
                if (this.f558d > 0) {
                    c12582a.m48161c(m595e(), this.f555a.m52428b(c.this.f553b));
                }
                if (this.f555a == EnumC13852b.ECI) {
                    c12582a.m48161c(C0183f.this.f541c.m48180d(this.f557c), 8);
                } else if (this.f558d > 0) {
                    String str = C0183f.this.f539a;
                    int i10 = this.f556b;
                    C0180c.m517c(str.substring(i10, this.f558d + i10), this.f555a, c12582a, C0183f.this.f541c.m48179c(this.f557c));
                }
            }

            /* JADX INFO: renamed from: e */
            public final int m595e() {
                if (this.f555a != EnumC13852b.BYTE) {
                    return this.f558d;
                }
                C12585d c12585d = C0183f.this.f541c;
                String str = C0183f.this.f539a;
                int i10 = this.f556b;
                return c12585d.m48178b(str.substring(i10, this.f558d + i10), this.f557c).length;
            }

            /* JADX INFO: renamed from: f */
            public final int m596f(C13853c c13853c) {
                int iM595e;
                int iM52428b = this.f555a.m52428b(c13853c);
                int i10 = iM52428b + 4;
                int i11 = a.f544b[this.f555a.ordinal()];
                if (i11 != 1) {
                    int i12 = 0;
                    if (i11 == 2) {
                        int i13 = this.f558d;
                        return i10 + ((i13 / 2) * 11) + (i13 % 2 == 1 ? 6 : 0);
                    }
                    if (i11 == 3) {
                        int i14 = this.f558d;
                        int i15 = i10 + ((i14 / 3) * 10);
                        int i16 = i14 % 3;
                        if (i16 == 1) {
                            i12 = 4;
                        } else if (i16 == 2) {
                            i12 = 7;
                        }
                        return i15 + i12;
                    }
                    if (i11 != 4) {
                        return i11 != 5 ? i10 : iM52428b + 12;
                    }
                    iM595e = m595e() * 8;
                } else {
                    iM595e = this.f558d * 13;
                }
                return i10 + iM595e;
            }

            /* JADX INFO: renamed from: g */
            public final String m597g(String str) {
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 0; i10 < str.length(); i10++) {
                    if (str.charAt(i10) < ' ' || str.charAt(i10) > '~') {
                        sb2.append('.');
                    } else {
                        sb2.append(str.charAt(i10));
                    }
                }
                return sb2.toString();
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f555a);
                sb2.append('(');
                if (this.f555a == EnumC13852b.ECI) {
                    sb2.append(C0183f.this.f541c.m48179c(this.f557c).displayName());
                } else {
                    String str = C0183f.this.f539a;
                    int i10 = this.f556b;
                    sb2.append(m597g(str.substring(i10, this.f558d + i10)));
                }
                sb2.append(')');
                return sb2.toString();
            }
        }

        public c(C13853c c13853c, b bVar) {
            int i10;
            int i11;
            int i12;
            b bVar2 = bVar;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                i10 = 1;
                if (bVar2 == null) {
                    break;
                }
                int i15 = i13 + bVar2.f548d;
                b bVar3 = bVar2.f549e;
                boolean z10 = (bVar2.f545a == EnumC13852b.BYTE && bVar3 == null && bVar2.f547c != 0) || !(bVar3 == null || bVar2.f547c == bVar3.f547c);
                i10 = z10 ? 1 : i14;
                if (bVar3 == null || bVar3.f545a != bVar2.f545a || z10) {
                    this.f552a.add(0, new a(bVar2.f545a, bVar2.f546b, bVar2.f547c, i15));
                    i12 = 0;
                } else {
                    i12 = i15;
                }
                if (z10) {
                    this.f552a.add(0, new a(EnumC13852b.ECI, bVar2.f546b, bVar2.f547c, 0));
                }
                i14 = i10;
                bVar2 = bVar3;
                i13 = i12;
            }
            if (C0183f.this.f540b) {
                a aVar = this.f552a.get(0);
                if (aVar != null) {
                    EnumC13852b enumC13852b = aVar.f555a;
                    int i16 = i14;
                    EnumC13852b enumC13852b2 = EnumC13852b.ECI;
                    if (enumC13852b != enumC13852b2 && i16 != 0) {
                        this.f552a.add(0, new a(enumC13852b2, 0, 0, 0));
                    }
                }
                this.f552a.add(this.f552a.get(0).f555a == EnumC13852b.ECI ? 1 : 0, new a(EnumC13852b.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iM52434f = c13853c.m52434f();
            int i17 = a.f543a[C0183f.m571m(c13853c).ordinal()];
            if (i17 == 1) {
                i11 = 9;
            } else if (i17 != 2) {
                i10 = 27;
                i11 = 40;
            } else {
                i10 = 10;
                i11 = 26;
            }
            int iM589d = m589d(c13853c);
            while (iM52434f < i11 && !C0180c.m536v(iM589d, C13853c.m52430e(iM52434f), C0183f.this.f542d)) {
                iM52434f++;
            }
            while (iM52434f > i10 && C0180c.m536v(iM589d, C13853c.m52430e(iM52434f - 1), C0183f.this.f542d)) {
                iM52434f--;
            }
            this.f553b = C13853c.m52430e(iM52434f);
        }

        /* JADX INFO: renamed from: b */
        public void m587b(C12582a c12582a) {
            Iterator<a> it = this.f552a.iterator();
            while (it.hasNext()) {
                it.next().m594d(c12582a);
            }
        }

        /* JADX INFO: renamed from: c */
        public int m588c() {
            return m589d(this.f553b);
        }

        /* JADX INFO: renamed from: d */
        public final int m589d(C13853c c13853c) {
            Iterator<a> it = this.f552a.iterator();
            int iM596f = 0;
            while (it.hasNext()) {
                iM596f += it.next().m596f(c13853c);
            }
            return iM596f;
        }

        /* JADX INFO: renamed from: e */
        public C13853c m590e() {
            return this.f553b;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.f552a) {
                if (aVar != null) {
                    sb2.append(",");
                }
                sb2.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: ah.f$d */
    public enum d {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");


        /* JADX INFO: renamed from: a */
        public final String f564a;

        d(String str) {
            this.f564a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f564a;
        }
    }

    public C0183f(String str, Charset charset, boolean z10, EnumC13851a enumC13851a) {
        this.f539a = str;
        this.f540b = z10;
        this.f541c = new C12585d(str, charset, -1);
        this.f542d = enumC13851a;
    }

    /* JADX INFO: renamed from: h */
    public static c m568h(String str, C13853c c13853c, Charset charset, boolean z10, EnumC13851a enumC13851a) {
        return new C0183f(str, charset, z10, enumC13851a).m578i(c13853c);
    }

    /* JADX INFO: renamed from: k */
    public static int m569k(EnumC13852b enumC13852b) {
        int i10;
        if (enumC13852b == null || (i10 = a.f544b[enumC13852b.ordinal()]) == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + enumC13852b);
    }

    /* JADX INFO: renamed from: l */
    public static C13853c m570l(d dVar) {
        int i10 = a.f543a[dVar.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? C13853c.m52430e(40) : C13853c.m52430e(26);
        }
        return C13853c.m52430e(9);
    }

    /* JADX INFO: renamed from: m */
    public static d m571m(C13853c c13853c) {
        if (c13853c.m52434f() <= 9) {
            return d.SMALL;
        }
        return c13853c.m52434f() <= 26 ? d.MEDIUM : d.LARGE;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m572n(char c10) {
        return C0180c.m530p(c10) != -1;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m573o(char c10) {
        return C0180c.m533s(String.valueOf(c10));
    }

    /* JADX INFO: renamed from: p */
    public static boolean m574p(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    /* JADX INFO: renamed from: e */
    public void m575e(b[][][] bVarArr, int i10, b bVar) {
        b[] bVarArr2 = bVarArr[i10 + bVar.f548d][bVar.f547c];
        int iM569k = m569k(bVar.f545a);
        b bVar2 = bVarArr2[iM569k];
        if (bVar2 == null || bVar2.f550f > bVar.f550f) {
            bVarArr2[iM569k] = bVar;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m576f(C13853c c13853c, b[][][] bVarArr, int i10, b bVar) {
        int i11;
        int iM48182f = this.f541c.m48182f();
        int iM48181e = this.f541c.m48181e();
        if (iM48181e < 0 || !this.f541c.m48177a(this.f539a.charAt(i10), iM48181e)) {
            iM48181e = 0;
        } else {
            iM48182f = iM48181e + 1;
        }
        int i12 = iM48182f;
        for (int i13 = iM48181e; i13 < i12; i13++) {
            if (this.f541c.m48177a(this.f539a.charAt(i10), i13)) {
                m575e(bVarArr, i10, new b(this, EnumC13852b.BYTE, i10, i13, 1, bVar, c13853c, null));
            }
        }
        EnumC13852b enumC13852b = EnumC13852b.KANJI;
        if (m577g(enumC13852b, this.f539a.charAt(i10))) {
            m575e(bVarArr, i10, new b(this, enumC13852b, i10, 0, 1, bVar, c13853c, null));
        }
        int length = this.f539a.length();
        EnumC13852b enumC13852b2 = EnumC13852b.ALPHANUMERIC;
        int i14 = 2;
        if (m577g(enumC13852b2, this.f539a.charAt(i10))) {
            int i15 = i10 + 1;
            m575e(bVarArr, i10, new b(this, enumC13852b2, i10, 0, (i15 >= length || !m577g(enumC13852b2, this.f539a.charAt(i15))) ? 1 : 2, bVar, c13853c, null));
        }
        EnumC13852b enumC13852b3 = EnumC13852b.NUMERIC;
        if (m577g(enumC13852b3, this.f539a.charAt(i10))) {
            int i16 = i10 + 1;
            if (i16 >= length || !m577g(enumC13852b3, this.f539a.charAt(i16))) {
                i11 = 1;
            } else {
                int i17 = i10 + 2;
                if (i17 < length && m577g(enumC13852b3, this.f539a.charAt(i17))) {
                    i14 = 3;
                }
                i11 = i14;
            }
            m575e(bVarArr, i10, new b(this, enumC13852b3, i10, 0, i11, bVar, c13853c, null));
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m577g(EnumC13852b enumC13852b, char c10) {
        int i10 = a.f544b[enumC13852b.ordinal()];
        if (i10 == 1) {
            return m573o(c10);
        }
        if (i10 == 2) {
            return m572n(c10);
        }
        if (i10 != 3) {
            return i10 == 4;
        }
        return m574p(c10);
    }

    /* JADX INFO: renamed from: i */
    public c m578i(C13853c c13853c) throws C12105c {
        if (c13853c != null) {
            c cVarM579j = m579j(c13853c);
            if (C0180c.m536v(cVarM579j.m588c(), m570l(m571m(cVarM579j.m590e())), this.f542d)) {
                return cVarM579j;
            }
            throw new C12105c("Data too big for version" + c13853c);
        }
        C13853c[] c13853cArr = {m570l(d.SMALL), m570l(d.MEDIUM), m570l(d.LARGE)};
        c[] cVarArr = {m579j(c13853cArr[0]), m579j(c13853cArr[1]), m579j(c13853cArr[2])};
        int i10 = Integer.MAX_VALUE;
        int i11 = -1;
        for (int i12 = 0; i12 < 3; i12++) {
            int iM588c = cVarArr[i12].m588c();
            if (C0180c.m536v(iM588c, c13853cArr[i12], this.f542d) && iM588c < i10) {
                i11 = i12;
                i10 = iM588c;
            }
        }
        if (i11 >= 0) {
            return cVarArr[i11];
        }
        throw new C12105c("Data too big for any version");
    }

    /* JADX INFO: renamed from: j */
    public c m579j(C13853c c13853c) throws C12105c {
        int length = this.f539a.length();
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, this.f541c.m48182f(), 4);
        m576f(c13853c, bVarArr, 0, null);
        for (int i10 = 1; i10 <= length; i10++) {
            for (int i11 = 0; i11 < this.f541c.m48182f(); i11++) {
                for (int i12 = 0; i12 < 4; i12++) {
                    b bVar = bVarArr[i10][i11][i12];
                    if (bVar != null && i10 < length) {
                        m576f(c13853c, bVarArr, i10, bVar);
                    }
                }
            }
        }
        int i13 = -1;
        int i14 = Integer.MAX_VALUE;
        int i15 = -1;
        for (int i16 = 0; i16 < this.f541c.m48182f(); i16++) {
            for (int i17 = 0; i17 < 4; i17++) {
                b bVar2 = bVarArr[length][i16][i17];
                if (bVar2 != null && bVar2.f550f < i14) {
                    i14 = bVar2.f550f;
                    i13 = i16;
                    i15 = i17;
                }
            }
        }
        if (i13 >= 0) {
            return new c(c13853c, bVarArr[length][i13][i15]);
        }
        throw new C12105c("Internal error: failed to encode \"" + this.f539a + "\"");
    }
}
