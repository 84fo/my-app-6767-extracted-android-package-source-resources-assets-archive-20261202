package p445sw;

import java.io.EOFException;
import java.util.regex.Pattern;
import mv.AbstractC8399g0;
import mv.C8389b0;
import mv.C8391c0;
import mv.C8397f0;
import mv.C8417t;
import mv.C8422y;
import mv.C8423z;
import p115ew.C4722e;
import p115ew.InterfaceC4724f;

/* JADX INFO: renamed from: sw.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C11155v {

    /* JADX INFO: renamed from: l */
    public static final char[] f41340l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m */
    public static final Pattern f41341m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a */
    public final String f41342a;

    /* JADX INFO: renamed from: b */
    public final C8423z f41343b;

    /* JADX INFO: renamed from: c */
    public String f41344c;

    /* JADX INFO: renamed from: d */
    public C8423z.a f41345d;

    /* JADX INFO: renamed from: e */
    public final C8397f0.a f41346e = new C8397f0.a();

    /* JADX INFO: renamed from: f */
    public final C8422y.a f41347f;

    /* JADX INFO: renamed from: g */
    public C8389b0 f41348g;

    /* JADX INFO: renamed from: h */
    public final boolean f41349h;

    /* JADX INFO: renamed from: i */
    public C8391c0.a f41350i;

    /* JADX INFO: renamed from: j */
    public C8417t.a f41351j;

    /* JADX INFO: renamed from: k */
    public AbstractC8399g0 f41352k;

    /* JADX INFO: renamed from: sw.v$a */
    public static class a extends AbstractC8399g0 {

        /* JADX INFO: renamed from: c */
        public final AbstractC8399g0 f41353c;

        /* JADX INFO: renamed from: d */
        public final C8389b0 f41354d;

        public a(AbstractC8399g0 abstractC8399g0, C8389b0 c8389b0) {
            this.f41353c = abstractC8399g0;
            this.f41354d = c8389b0;
        }

        @Override // mv.AbstractC8399g0
        /* JADX INFO: renamed from: a */
        public long mo34225a() {
            return this.f41353c.mo34225a();
        }

        @Override // mv.AbstractC8399g0
        /* JADX INFO: renamed from: b */
        public C8389b0 getF31932c() {
            return this.f41354d;
        }

        @Override // mv.AbstractC8399g0
        /* JADX INFO: renamed from: h */
        public void mo34228h(InterfaceC4724f interfaceC4724f) {
            this.f41353c.mo34228h(interfaceC4724f);
        }
    }

    public C11155v(String str, C8423z c8423z, String str2, C8422y c8422y, C8389b0 c8389b0, boolean z10, boolean z11, boolean z12) {
        this.f41342a = str;
        this.f41343b = c8423z;
        this.f41344c = str2;
        this.f41348g = c8389b0;
        this.f41349h = z10;
        if (c8422y != null) {
            this.f41347f = c8422y.m34576e();
        } else {
            this.f41347f = new C8422y.a();
        }
        if (z11) {
            this.f41351j = new C8417t.a();
        } else if (z12) {
            C8391c0.a aVar = new C8391c0.a();
            this.f41350i = aVar;
            aVar.m34236e(C8391c0.f31791m);
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m43894i(String str, boolean z10) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                C4722e c4722e = new C4722e();
                c4722e.mo22374L0(str, 0, iCharCount);
                m43895j(c4722e, str, iCharCount, length, z10);
                return c4722e.mo22381V2();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    /* JADX INFO: renamed from: j */
    public static void m43895j(C4722e c4722e, String str, int i10, int i11, boolean z10) throws EOFException {
        C4722e c4722e2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (c4722e2 == null) {
                        c4722e2 = new C4722e();
                    }
                    c4722e2.mo22382X(iCodePointAt);
                    long size = c4722e2.getSize();
                    for (long j10 = 0; j10 < size; j10++) {
                        byte bM22409o = c4722e2.m22409o(j10);
                        c4722e.writeByte(37);
                        char[] cArr = f41340l;
                        c4722e.writeByte(cArr[((bM22409o & 255) >> 4) & 15]);
                        c4722e.writeByte(cArr[bM22409o & 15]);
                    }
                    c4722e2.m22384a();
                } else {
                    c4722e.mo22382X(iCodePointAt);
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43896a(String str, String str2, boolean z10) {
        if (z10) {
            this.f41351j.m34556b(str, str2);
        } else {
            this.f41351j.m34555a(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m43897b(String str, String str2, boolean z10) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            if (z10) {
                this.f41347f.m34583e(str, str2);
                return;
            } else {
                this.f41347f.m34579a(str, str2);
                return;
            }
        }
        try {
            this.f41348g = C8389b0.m34183e(str2);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m43898c(C8422y c8422y) {
        this.f41347f.m34580b(c8422y);
    }

    /* JADX INFO: renamed from: d */
    public void m43899d(C8422y c8422y, AbstractC8399g0 abstractC8399g0) {
        this.f41350i.m34233b(c8422y, abstractC8399g0);
    }

    /* JADX INFO: renamed from: e */
    public void m43900e(C8391c0.c cVar) {
        this.f41350i.m34234c(cVar);
    }

    /* JADX INFO: renamed from: f */
    public void m43901f(String str, String str2, boolean z10) throws EOFException {
        if (this.f41344c == null) {
            throw new AssertionError();
        }
        String strM43894i = m43894i(str2, z10);
        String strReplace = this.f41344c.replace("{" + str + "}", strM43894i);
        if (!f41341m.matcher(strReplace).matches()) {
            this.f41344c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    /* JADX INFO: renamed from: g */
    public void m43902g(String str, String str2, boolean z10) {
        String str3 = this.f41344c;
        if (str3 != null) {
            C8423z.a aVarM34600k = this.f41343b.m34600k(str3);
            this.f41345d = aVarM34600k;
            if (aVarM34600k == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f41343b + ", Relative: " + this.f41344c);
            }
            this.f41344c = null;
        }
        if (z10) {
            this.f41345d.m34617a(str, str2);
        } else {
            this.f41345d.m34618b(str, str2);
        }
    }

    /* JADX INFO: renamed from: h */
    public <T> void m43903h(Class<T> cls, T t8) {
        this.f41346e.m34400r(cls, t8);
    }

    /* JADX INFO: renamed from: k */
    public C8397f0.a m43904k() {
        C8423z c8423zM34608s;
        C8423z.a aVar = this.f41345d;
        if (aVar != null) {
            c8423zM34608s = aVar.m34619c();
        } else {
            c8423zM34608s = this.f41343b.m34608s(this.f41344c);
            if (c8423zM34608s == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f41343b + ", Relative: " + this.f41344c);
            }
        }
        AbstractC8399g0 aVar2 = this.f41352k;
        if (aVar2 == null) {
            C8417t.a aVar3 = this.f41351j;
            if (aVar3 != null) {
                aVar2 = aVar3.m34557c();
            } else {
                C8391c0.a aVar4 = this.f41350i;
                if (aVar4 != null) {
                    aVar2 = aVar4.m34235d();
                } else if (this.f41349h) {
                    aVar2 = AbstractC8399g0.m34407e(null, new byte[0]);
                }
            }
        }
        C8389b0 c8389b0 = this.f41348g;
        if (c8389b0 != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, c8389b0);
            } else {
                this.f41347f.m34579a("Content-Type", c8389b0.getMediaType());
            }
        }
        return this.f41346e.m34404v(c8423zM34608s).m34396n(this.f41347f.m34584f()).m34397o(this.f41342a, aVar2);
    }

    /* JADX INFO: renamed from: l */
    public void m43905l(AbstractC8399g0 abstractC8399g0) {
        this.f41352k = abstractC8399g0;
    }

    /* JADX INFO: renamed from: m */
    public void m43906m(Object obj) {
        this.f41344c = obj.toString();
    }
}
