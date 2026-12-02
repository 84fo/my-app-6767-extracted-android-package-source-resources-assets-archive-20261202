package p064d2;

import com.github.luben.zstd.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import p038c2.C1443b;
import p038c2.C1446e;
import p038c2.C1447f;
import p609z1.C13642d;

/* JADX INFO: renamed from: d2.o */
/* JADX INFO: loaded from: classes.dex */
public class C3542o {

    /* JADX INFO: renamed from: g */
    public static int f15276g;

    /* JADX INFO: renamed from: b */
    public int f15278b;

    /* JADX INFO: renamed from: d */
    public int f15280d;

    /* JADX INFO: renamed from: a */
    public ArrayList<C1446e> f15277a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public boolean f15279c = false;

    /* JADX INFO: renamed from: e */
    public ArrayList<a> f15281e = null;

    /* JADX INFO: renamed from: f */
    public int f15282f = -1;

    /* JADX INFO: renamed from: d2.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public WeakReference<C1446e> f15283a;

        /* JADX INFO: renamed from: b */
        public int f15284b;

        /* JADX INFO: renamed from: c */
        public int f15285c;

        /* JADX INFO: renamed from: d */
        public int f15286d;

        /* JADX INFO: renamed from: e */
        public int f15287e;

        /* JADX INFO: renamed from: f */
        public int f15288f;

        /* JADX INFO: renamed from: g */
        public int f15289g;

        public a(C1446e c1446e, C13642d c13642d, int i10) {
            this.f15283a = new WeakReference<>(c1446e);
            this.f15284b = c13642d.m51982y(c1446e.f6016O);
            this.f15285c = c13642d.m51982y(c1446e.f6017P);
            this.f15286d = c13642d.m51982y(c1446e.f6018Q);
            this.f15287e = c13642d.m51982y(c1446e.f6019R);
            this.f15288f = c13642d.m51982y(c1446e.f6020S);
            this.f15289g = i10;
        }
    }

    public C3542o(int i10) {
        int i11 = f15276g;
        f15276g = i11 + 1;
        this.f15278b = i11;
        this.f15280d = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m18739a(C1446e c1446e) {
        if (this.f15277a.contains(c1446e)) {
            return false;
        }
        this.f15277a.add(c1446e);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m18740b(ArrayList<C3542o> arrayList) {
        int size = this.f15277a.size();
        if (this.f15282f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                C3542o c3542o = arrayList.get(i10);
                if (this.f15282f == c3542o.f15278b) {
                    m18745g(this.f15280d, c3542o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m18741c() {
        return this.f15278b;
    }

    /* JADX INFO: renamed from: d */
    public int m18742d() {
        return this.f15280d;
    }

    /* JADX INFO: renamed from: e */
    public final String m18743e() {
        int i10 = this.f15280d;
        if (i10 == 0) {
            return "Horizontal";
        }
        if (i10 == 1) {
            return "Vertical";
        }
        return i10 == 2 ? "Both" : "Unknown";
    }

    /* JADX INFO: renamed from: f */
    public int m18744f(C13642d c13642d, int i10) {
        if (this.f15277a.size() == 0) {
            return 0;
        }
        return m18748j(c13642d, this.f15277a, i10);
    }

    /* JADX INFO: renamed from: g */
    public void m18745g(int i10, C3542o c3542o) {
        ArrayList<C1446e> arrayList = this.f15277a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            C1446e c1446e = arrayList.get(i11);
            i11++;
            C1446e c1446e2 = c1446e;
            c3542o.m18739a(c1446e2);
            if (i10 == 0) {
                c1446e2.f6009I0 = c3542o.m18741c();
            } else {
                c1446e2.f6011J0 = c3542o.m18741c();
            }
        }
        this.f15282f = c3542o.f15278b;
    }

    /* JADX INFO: renamed from: h */
    public void m18746h(boolean z10) {
        this.f15279c = z10;
    }

    /* JADX INFO: renamed from: i */
    public void m18747i(int i10) {
        this.f15280d = i10;
    }

    /* JADX INFO: renamed from: j */
    public final int m18748j(C13642d c13642d, ArrayList<C1446e> arrayList, int i10) {
        int iM51982y;
        int iM51982y2;
        C1447f c1447f = (C1447f) arrayList.get(0).m7781K();
        c13642d.m51959E();
        c1447f.mo7724g(c13642d, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).mo7724g(c13642d, false);
        }
        if (i10 == 0 && c1447f.f6096W0 > 0) {
            C1443b.m7735b(c1447f, c13642d, arrayList, 0);
        }
        if (i10 == 1 && c1447f.f6097X0 > 0) {
            C1443b.m7735b(c1447f, c13642d, arrayList, 1);
        }
        try {
            c13642d.m51955A();
        } catch (Exception e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", BuildConfig.FLAVOR));
        }
        this.f15281e = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f15281e.add(new a(arrayList.get(i12), c13642d, i10));
        }
        if (i10 == 0) {
            iM51982y = c13642d.m51982y(c1447f.f6016O);
            iM51982y2 = c13642d.m51982y(c1447f.f6018Q);
            c13642d.m51959E();
        } else {
            iM51982y = c13642d.m51982y(c1447f.f6017P);
            iM51982y2 = c13642d.m51982y(c1447f.f6019R);
            c13642d.m51959E();
        }
        return iM51982y2 - iM51982y;
    }

    public String toString() {
        String str = m18743e() + " [" + this.f15278b + "] <";
        ArrayList<C1446e> arrayList = this.f15277a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            C1446e c1446e = arrayList.get(i10);
            i10++;
            str = str + " " + c1446e.m7862t();
        }
        return str + " >";
    }
}
