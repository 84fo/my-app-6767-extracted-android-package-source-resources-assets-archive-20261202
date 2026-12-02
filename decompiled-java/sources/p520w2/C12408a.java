package p520w2;

import android.text.SpannableStringBuilder;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import java.util.Locale;

/* JADX INFO: renamed from: w2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12408a {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC12413f f45627d;

    /* JADX INFO: renamed from: e */
    public static final String f45628e;

    /* JADX INFO: renamed from: f */
    public static final String f45629f;

    /* JADX INFO: renamed from: g */
    public static final C12408a f45630g;

    /* JADX INFO: renamed from: h */
    public static final C12408a f45631h;

    /* JADX INFO: renamed from: a */
    public final boolean f45632a;

    /* JADX INFO: renamed from: b */
    public final int f45633b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12413f f45634c;

    /* JADX INFO: renamed from: w2.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f45635a;

        /* JADX INFO: renamed from: b */
        public int f45636b;

        /* JADX INFO: renamed from: c */
        public InterfaceC12413f f45637c;

        public a() {
            m47935c(C12408a.m47925e(Locale.getDefault()));
        }

        /* JADX INFO: renamed from: b */
        public static C12408a m47933b(boolean z10) {
            return z10 ? C12408a.f45631h : C12408a.f45630g;
        }

        /* JADX INFO: renamed from: a */
        public C12408a m47934a() {
            return (this.f45636b == 2 && this.f45637c == C12408a.f45627d) ? m47933b(this.f45635a) : new C12408a(this.f45635a, this.f45636b, this.f45637c);
        }

        /* JADX INFO: renamed from: c */
        public final void m47935c(boolean z10) {
            this.f45635a = z10;
            this.f45637c = C12408a.f45627d;
            this.f45636b = 2;
        }
    }

    /* JADX INFO: renamed from: w2.a$b */
    public static class b {

        /* JADX INFO: renamed from: f */
        public static final byte[] f45638f = new byte[1792];

        /* JADX INFO: renamed from: a */
        public final CharSequence f45639a;

        /* JADX INFO: renamed from: b */
        public final boolean f45640b;

        /* JADX INFO: renamed from: c */
        public final int f45641c;

        /* JADX INFO: renamed from: d */
        public int f45642d;

        /* JADX INFO: renamed from: e */
        public char f45643e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f45638f[i10] = Character.getDirectionality(i10);
            }
        }

        public b(CharSequence charSequence, boolean z10) {
            this.f45639a = charSequence;
            this.f45640b = z10;
            this.f45641c = charSequence.length();
        }

        /* JADX INFO: renamed from: c */
        public static byte m47936c(char c10) {
            return c10 < 1792 ? f45638f[c10] : Character.getDirectionality(c10);
        }

        /* JADX INFO: renamed from: a */
        public byte m47937a() {
            char cCharAt = this.f45639a.charAt(this.f45642d - 1);
            this.f45643e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f45639a, this.f45642d);
                this.f45642d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f45642d--;
            byte bM47936c = m47936c(this.f45643e);
            if (!this.f45640b) {
                return bM47936c;
            }
            char c10 = this.f45643e;
            if (c10 == '>') {
                return m47943h();
            }
            return c10 == ';' ? m47941f() : bM47936c;
        }

        /* JADX INFO: renamed from: b */
        public byte m47938b() {
            char cCharAt = this.f45639a.charAt(this.f45642d);
            this.f45643e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f45639a, this.f45642d);
                this.f45642d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f45642d++;
            byte bM47936c = m47936c(this.f45643e);
            if (!this.f45640b) {
                return bM47936c;
            }
            char c10 = this.f45643e;
            if (c10 == '<') {
                return m47944i();
            }
            return c10 == '&' ? m47942g() : bM47936c;
        }

        /* JADX INFO: renamed from: d */
        public int m47939d() {
            this.f45642d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f45642d < this.f45641c && i10 == 0) {
                byte bM47938b = m47938b();
                if (bM47938b != 0) {
                    if (bM47938b == 1 || bM47938b == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (bM47938b != 9) {
                        switch (bM47938b) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case MlKitException.UNSUPPORTED /* 18 */:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f45642d > 0) {
                switch (m47937a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case MlKitException.UNSUPPORTED /* 18 */:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public int m47940e() {
            this.f45642d = this.f45641c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f45642d > 0) {
                    byte bM47937a = m47937a();
                    if (bM47937a == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bM47937a == 1 || bM47937a == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bM47937a != 9) {
                        switch (bM47937a) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case MlKitException.UNSUPPORTED /* 18 */:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }

        /* JADX INFO: renamed from: f */
        public final byte m47941f() {
            char cCharAt;
            int i10 = this.f45642d;
            do {
                int i11 = this.f45642d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f45639a;
                int i12 = i11 - 1;
                this.f45642d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f45643e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f45642d = i10;
            this.f45643e = ';';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: g */
        public final byte m47942g() {
            char cCharAt;
            do {
                int i10 = this.f45642d;
                if (i10 >= this.f45641c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f45639a;
                this.f45642d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f45643e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* JADX INFO: renamed from: h */
        public final byte m47943h() {
            char cCharAt;
            int i10 = this.f45642d;
            while (true) {
                int i11 = this.f45642d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f45639a;
                int i12 = i11 - 1;
                this.f45642d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f45643e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f45642d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f45639a;
                        int i14 = i13 - 1;
                        this.f45642d = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.f45643e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f45642d = i10;
            this.f45643e = '>';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: i */
        public final byte m47944i() {
            char cCharAt;
            int i10 = this.f45642d;
            while (true) {
                int i11 = this.f45642d;
                if (i11 >= this.f45641c) {
                    this.f45642d = i10;
                    this.f45643e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f45639a;
                this.f45642d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f45643e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f45642d;
                        if (i12 >= this.f45641c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f45639a;
                        this.f45642d = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.f45643e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }
    }

    static {
        InterfaceC12413f interfaceC12413f = C12414g.f45659c;
        f45627d = interfaceC12413f;
        f45628e = Character.toString((char) 8206);
        f45629f = Character.toString((char) 8207);
        f45630g = new C12408a(false, 2, interfaceC12413f);
        f45631h = new C12408a(true, 2, interfaceC12413f);
    }

    public C12408a(boolean z10, int i10, InterfaceC12413f interfaceC12413f) {
        this.f45632a = z10;
        this.f45633b = i10;
        this.f45634c = interfaceC12413f;
    }

    /* JADX INFO: renamed from: a */
    public static int m47922a(CharSequence charSequence) {
        return new b(charSequence, false).m47939d();
    }

    /* JADX INFO: renamed from: b */
    public static int m47923b(CharSequence charSequence) {
        return new b(charSequence, false).m47940e();
    }

    /* JADX INFO: renamed from: c */
    public static C12408a m47924c() {
        return new a().m47934a();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m47925e(Locale locale) {
        return C12415h.m47964a(locale) == 1;
    }

    /* JADX INFO: renamed from: d */
    public boolean m47926d() {
        return (this.f45633b & 2) != 0;
    }

    /* JADX INFO: renamed from: f */
    public final String m47927f(CharSequence charSequence, InterfaceC12413f interfaceC12413f) {
        boolean zIsRtl = interfaceC12413f.isRtl(charSequence, 0, charSequence.length());
        if (!this.f45632a && (zIsRtl || m47923b(charSequence) == 1)) {
            return f45628e;
        }
        if (this.f45632a) {
            return (!zIsRtl || m47923b(charSequence) == -1) ? f45629f : BuildConfig.FLAVOR;
        }
        return BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: g */
    public final String m47928g(CharSequence charSequence, InterfaceC12413f interfaceC12413f) {
        boolean zIsRtl = interfaceC12413f.isRtl(charSequence, 0, charSequence.length());
        if (!this.f45632a && (zIsRtl || m47922a(charSequence) == 1)) {
            return f45628e;
        }
        if (this.f45632a) {
            return (!zIsRtl || m47922a(charSequence) == -1) ? f45629f : BuildConfig.FLAVOR;
        }
        return BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m47929h(CharSequence charSequence) {
        return m47930i(charSequence, this.f45634c, true);
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m47930i(CharSequence charSequence, InterfaceC12413f interfaceC12413f, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = interfaceC12413f.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m47926d() && z10) {
            spannableStringBuilder.append((CharSequence) m47928g(charSequence, zIsRtl ? C12414g.f45658b : C12414g.f45657a));
        }
        if (zIsRtl != this.f45632a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) m47927f(charSequence, zIsRtl ? C12414g.f45658b : C12414g.f45657a));
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: j */
    public String m47931j(String str) {
        return m47932k(str, this.f45634c, true);
    }

    /* JADX INFO: renamed from: k */
    public String m47932k(String str, InterfaceC12413f interfaceC12413f, boolean z10) {
        if (str == null) {
            return null;
        }
        return m47930i(str, interfaceC12413f, z10).toString();
    }
}
