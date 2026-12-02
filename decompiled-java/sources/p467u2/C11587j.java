package p467u2;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: u2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C11587j {

    /* JADX INFO: renamed from: b */
    public static final C11587j f42402b = m44989a(new Locale[0]);

    /* JADX INFO: renamed from: a */
    public final InterfaceC11588k f42403a;

    /* JADX INFO: renamed from: u2.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final Locale[] f42404a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        /* JADX INFO: renamed from: a */
        public static Locale m44997a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: renamed from: u2.j$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static LocaleList m44998a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    public C11587j(InterfaceC11588k interfaceC11588k) {
        this.f42403a = interfaceC11588k;
    }

    /* JADX INFO: renamed from: a */
    public static C11587j m44989a(Locale... localeArr) {
        return m44992h(b.m44998a(localeArr));
    }

    /* JADX INFO: renamed from: b */
    public static C11587j m44990b(String str) {
        if (str == null || str.isEmpty()) {
            return m44991d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.m44997a(strArrSplit[i10]);
        }
        return m44989a(localeArr);
    }

    /* JADX INFO: renamed from: d */
    public static C11587j m44991d() {
        return f42402b;
    }

    /* JADX INFO: renamed from: h */
    public static C11587j m44992h(LocaleList localeList) {
        return new C11587j(new C11589l(localeList));
    }

    /* JADX INFO: renamed from: c */
    public Locale m44993c(int i10) {
        return this.f42403a.get(i10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m44994e() {
        return this.f42403a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C11587j) && this.f42403a.equals(((C11587j) obj).f42403a);
    }

    /* JADX INFO: renamed from: f */
    public int m44995f() {
        return this.f42403a.size();
    }

    /* JADX INFO: renamed from: g */
    public String m44996g() {
        return this.f42403a.mo44999a();
    }

    public int hashCode() {
        return this.f42403a.hashCode();
    }

    public String toString() {
        return this.f42403a.toString();
    }
}
