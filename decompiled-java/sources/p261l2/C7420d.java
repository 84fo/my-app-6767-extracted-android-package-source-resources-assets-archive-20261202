package p261l2;

import android.content.LocusId;
import android.os.Build;
import p549x2.C12778g;

/* JADX INFO: renamed from: l2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7420d {

    /* JADX INFO: renamed from: a */
    public final String f28531a;

    /* JADX INFO: renamed from: b */
    public final LocusId f28532b;

    /* JADX INFO: renamed from: l2.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static LocusId m31014a(String str) {
            return new LocusId(str);
        }

        /* JADX INFO: renamed from: b */
        public static String m31015b(LocusId locusId) {
            return locusId.getId();
        }
    }

    public C7420d(String str) {
        this.f28531a = (String) C12778g.m48591k(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f28532b = a.m31014a(str);
        } else {
            this.f28532b = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C7420d m31010d(LocusId locusId) {
        C12778g.m48588h(locusId, "locusId cannot be null");
        return new C7420d((String) C12778g.m48591k(a.m31015b(locusId), "id cannot be empty"));
    }

    /* JADX INFO: renamed from: a */
    public String m31011a() {
        return this.f28531a;
    }

    /* JADX INFO: renamed from: b */
    public final String m31012b() {
        return this.f28531a.length() + "_chars";
    }

    /* JADX INFO: renamed from: c */
    public LocusId m31013c() {
        return this.f28532b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7420d.class != obj.getClass()) {
            return false;
        }
        C7420d c7420d = (C7420d) obj;
        String str = this.f28531a;
        if (str == null) {
            return c7420d.f28531a == null;
        }
        return str.equals(c7420d.f28531a);
    }

    public int hashCode() {
        String str = this.f28531a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocusIdCompat[" + m31012b() + "]";
    }
}
