package je;

/* JADX INFO: renamed from: je.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6856d {

    /* JADX INFO: renamed from: je.d$a */
    public static abstract class a extends AbstractC6856d {
    }

    /* JADX INFO: renamed from: je.d$b */
    public static final class b extends a {

        /* JADX INFO: renamed from: a */
        public final char f27042a;

        public b(char c10) {
            this.f27042a = c10;
        }

        @Override // je.AbstractC6856d
        /* JADX INFO: renamed from: d */
        public boolean mo28835d(char c10) {
            return c10 == this.f27042a;
        }

        public String toString() {
            String strM28833f = AbstractC6856d.m28833f(this.f27042a);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM28833f).length() + 18);
            sb2.append("CharMatcher.is('");
            sb2.append(strM28833f);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: je.d$c */
    public static abstract class c extends a {

        /* JADX INFO: renamed from: a */
        public final String f27043a;

        public c(String str) {
            this.f27043a = (String) C6866n.m28866l(str);
        }

        public final String toString() {
            return this.f27043a;
        }
    }

    /* JADX INFO: renamed from: je.d$d */
    public static final class d extends c {

        /* JADX INFO: renamed from: b */
        public static final d f27044b = new d();

        public d() {
            super("CharMatcher.none()");
        }

        @Override // je.AbstractC6856d
        /* JADX INFO: renamed from: b */
        public int mo28834b(CharSequence charSequence, int i10) {
            C6866n.m28869o(i10, charSequence.length());
            return -1;
        }

        @Override // je.AbstractC6856d
        /* JADX INFO: renamed from: d */
        public boolean mo28835d(char c10) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC6856d m28831c(char c10) {
        return new b(c10);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC6856d m28832e() {
        return d.f27044b;
    }

    /* JADX INFO: renamed from: f */
    public static String m28833f(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* JADX INFO: renamed from: b */
    public int mo28834b(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        C6866n.m28869o(i10, length);
        while (i10 < length) {
            if (mo28835d(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo28835d(char c10);
}
