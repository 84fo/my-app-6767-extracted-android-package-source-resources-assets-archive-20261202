package hn;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.C4755z;
import p115ew.InterfaceC4726g;

/* JADX INFO: renamed from: hn.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6239m implements Closeable {

    /* JADX INFO: renamed from: a */
    public int f23756a;

    /* JADX INFO: renamed from: b */
    public int[] f23757b;

    /* JADX INFO: renamed from: c */
    public String[] f23758c;

    /* JADX INFO: renamed from: d */
    public int[] f23759d;

    /* JADX INFO: renamed from: e */
    public boolean f23760e;

    /* JADX INFO: renamed from: f */
    public boolean f23761f;

    /* JADX INFO: renamed from: hn.m$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23762a;

        static {
            int[] iArr = new int[c.values().length];
            f23762a = iArr;
            try {
                iArr[c.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23762a[c.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23762a[c.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23762a[c.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23762a[c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23762a[c.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: hn.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String[] f23763a;

        /* JADX INFO: renamed from: b */
        public final C4755z f23764b;

        public b(String[] strArr, C4755z c4755z) {
            this.f23763a = strArr;
            this.f23764b = c4755z;
        }

        /* JADX INFO: renamed from: a */
        public static b m26977a(String... strArr) {
            try {
                C4728h[] c4728hArr = new C4728h[strArr.length];
                C4722e c4722e = new C4722e();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    C6242p.m26996i0(c4722e, strArr[i10]);
                    c4722e.readByte();
                    c4728hArr[i10] = c4722e.mo22371J2();
                }
                return new b((String[]) strArr.clone(), C4755z.m22574j(c4728hArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: renamed from: hn.m$c */
    public enum c {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public AbstractC6239m() {
        this.f23757b = new int[32];
        this.f23758c = new String[32];
        this.f23759d = new int[32];
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC6239m m26947u(InterfaceC4726g interfaceC4726g) {
        return new C6241o(interfaceC4726g);
    }

    /* JADX INFO: renamed from: A */
    public final void m26948A(int i10) {
        int i11 = this.f23756a;
        int[] iArr = this.f23757b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new C6236j("Nesting too deep at " + m26974x());
            }
            this.f23757b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f23758c;
            this.f23758c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f23759d;
            this.f23759d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f23757b;
        int i12 = this.f23756a;
        this.f23756a = i12 + 1;
        iArr3[i12] = i10;
    }

    /* JADX INFO: renamed from: E */
    public final Object m26949E() {
        switch (a.f23762a[mo26973w().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                mo26958a();
                while (mo26963f()) {
                    arrayList.add(m26949E());
                }
                mo26960c();
                return arrayList;
            case 2:
                C6247u c6247u = new C6247u();
                mo26959b();
                while (mo26963f()) {
                    String strMo26969o = mo26969o();
                    Object objM26949E = m26949E();
                    Object objPut = c6247u.put(strMo26969o, objM26949E);
                    if (objPut != null) {
                        throw new C6236j("Map key '" + strMo26969o + "' has multiple values at path " + m26974x() + ": " + objPut + " and " + objM26949E);
                    }
                }
                mo26961d();
                return c6247u;
            case 3:
                return mo26972s();
            case 4:
                return Double.valueOf(mo26966k());
            case 5:
                return Boolean.valueOf(mo26965h());
            case 6:
                return mo26970p();
            default:
                throw new IllegalStateException("Expected a value but was " + mo26973w() + " at path " + m26974x());
        }
    }

    /* JADX INFO: renamed from: I */
    public abstract int mo26950I(b bVar);

    /* JADX INFO: renamed from: K */
    public abstract int mo26951K(b bVar);

    /* JADX INFO: renamed from: L */
    public final void m26952L(boolean z10) {
        this.f23761f = z10;
    }

    /* JADX INFO: renamed from: N */
    public final void m26953N(boolean z10) {
        this.f23760e = z10;
    }

    /* JADX INFO: renamed from: O */
    public abstract void mo26954O();

    /* JADX INFO: renamed from: Q */
    public abstract void mo26955Q();

    /* JADX INFO: renamed from: T */
    public final C6237k m26956T(String str) throws C6237k {
        throw new C6237k(str + " at path " + m26974x());
    }

    /* JADX INFO: renamed from: Y */
    public final C6236j m26957Y(Object obj, Object obj2) {
        if (obj == null) {
            return new C6236j("Expected " + obj2 + " but was null at path " + m26974x());
        }
        return new C6236j("Expected " + obj2 + " but was " + obj + ", a " + obj.getClass().getName() + ", at path " + m26974x());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo26958a();

    /* JADX INFO: renamed from: b */
    public abstract void mo26959b();

    /* JADX INFO: renamed from: c */
    public abstract void mo26960c();

    /* JADX INFO: renamed from: d */
    public abstract void mo26961d();

    /* JADX INFO: renamed from: e */
    public final boolean m26962e() {
        return this.f23761f;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo26963f();

    /* JADX INFO: renamed from: g */
    public final boolean m26964g() {
        return this.f23760e;
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo26965h();

    /* JADX INFO: renamed from: k */
    public abstract double mo26966k();

    /* JADX INFO: renamed from: m */
    public abstract int mo26967m();

    /* JADX INFO: renamed from: n */
    public abstract long mo26968n();

    /* JADX INFO: renamed from: o */
    public abstract String mo26969o();

    /* JADX INFO: renamed from: p */
    public abstract <T> T mo26970p();

    /* JADX INFO: renamed from: r */
    public abstract InterfaceC4726g mo26971r();

    /* JADX INFO: renamed from: s */
    public abstract String mo26972s();

    /* JADX INFO: renamed from: w */
    public abstract c mo26973w();

    /* JADX INFO: renamed from: x */
    public final String m26974x() {
        return C6240n.m26979a(this.f23756a, this.f23757b, this.f23758c, this.f23759d);
    }

    /* JADX INFO: renamed from: y */
    public abstract AbstractC6239m mo26975y();

    /* JADX INFO: renamed from: z */
    public abstract void mo26976z();

    public AbstractC6239m(AbstractC6239m abstractC6239m) {
        this.f23756a = abstractC6239m.f23756a;
        this.f23757b = (int[]) abstractC6239m.f23757b.clone();
        this.f23758c = (String[]) abstractC6239m.f23758c.clone();
        this.f23759d = (int[]) abstractC6239m.f23759d.clone();
        this.f23760e = abstractC6239m.f23760e;
        this.f23761f = abstractC6239m.f23761f;
    }
}
