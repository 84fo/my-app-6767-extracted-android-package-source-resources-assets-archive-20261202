package p289m7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: m7.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7894e {

    /* JADX INFO: renamed from: c */
    public static final C7894e f29874c = new C7894e("COMPOSITION");

    /* JADX INFO: renamed from: a */
    public final List<String> f29875a;

    /* JADX INFO: renamed from: b */
    public InterfaceC7895f f29876b;

    public C7894e(String... strArr) {
        this.f29875a = Arrays.asList(strArr);
    }

    /* JADX INFO: renamed from: a */
    public C7894e m32388a(String str) {
        C7894e c7894e = new C7894e(this);
        c7894e.f29875a.add(str);
        return c7894e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m32389b() {
        List<String> list = this.f29875a;
        return list.get(list.size() - 1).equals("**");
    }

    /* JADX INFO: renamed from: c */
    public boolean m32390c(String str, int i10) {
        if (i10 >= this.f29875a.size()) {
            return false;
        }
        boolean z10 = i10 == this.f29875a.size() - 1;
        String str2 = this.f29875a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.f29875a.size() + (-2) && m32389b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && this.f29875a.get(i10 + 1).equals(str)) {
            return i10 == this.f29875a.size() + (-2) || (i10 == this.f29875a.size() + (-3) && m32389b());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f29875a.size() - 1) {
            return false;
        }
        return this.f29875a.get(i11).equals(str);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC7895f m32391d() {
        return this.f29876b;
    }

    /* JADX INFO: renamed from: e */
    public int m32392e(String str, int i10) {
        if (m32393f(str)) {
            return 0;
        }
        if (this.f29875a.get(i10).equals("**")) {
            return (i10 != this.f29875a.size() - 1 && this.f29875a.get(i10 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C7894e c7894e = (C7894e) obj;
            if (!this.f29875a.equals(c7894e.f29875a)) {
                return false;
            }
            InterfaceC7895f interfaceC7895f = this.f29876b;
            InterfaceC7895f interfaceC7895f2 = c7894e.f29876b;
            if (interfaceC7895f != null) {
                return interfaceC7895f.equals(interfaceC7895f2);
            }
            if (interfaceC7895f2 == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m32393f(String str) {
        return "__container".equals(str);
    }

    /* JADX INFO: renamed from: g */
    public boolean m32394g(String str, int i10) {
        if (m32393f(str)) {
            return true;
        }
        if (i10 >= this.f29875a.size()) {
            return false;
        }
        return this.f29875a.get(i10).equals(str) || this.f29875a.get(i10).equals("**") || this.f29875a.get(i10).equals("*");
    }

    /* JADX INFO: renamed from: h */
    public boolean m32395h(String str, int i10) {
        return "__container".equals(str) || i10 < this.f29875a.size() - 1 || this.f29875a.get(i10).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f29875a.hashCode() * 31;
        InterfaceC7895f interfaceC7895f = this.f29876b;
        return iHashCode + (interfaceC7895f != null ? interfaceC7895f.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public C7894e m32396i(InterfaceC7895f interfaceC7895f) {
        C7894e c7894e = new C7894e(this);
        c7894e.f29876b = interfaceC7895f;
        return c7894e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f29875a);
        sb2.append(",resolved=");
        sb2.append(this.f29876b != null);
        sb2.append('}');
        return sb2.toString();
    }

    public C7894e(C7894e c7894e) {
        this.f29875a = new ArrayList(c7894e.f29875a);
        this.f29876b = c7894e.f29876b;
    }
}
