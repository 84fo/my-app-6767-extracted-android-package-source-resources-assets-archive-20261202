package p495v2;

import android.util.Base64;
import java.util.List;
import p549x2.C12778g;

/* JADX INFO: renamed from: v2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C11969e {

    /* JADX INFO: renamed from: a */
    public final String f43909a;

    /* JADX INFO: renamed from: b */
    public final String f43910b;

    /* JADX INFO: renamed from: c */
    public final String f43911c;

    /* JADX INFO: renamed from: d */
    public final List<List<byte[]>> f43912d;

    /* JADX INFO: renamed from: e */
    public final int f43913e;

    /* JADX INFO: renamed from: f */
    public final String f43914f;

    /* JADX INFO: renamed from: g */
    public final String f43915g;

    /* JADX INFO: renamed from: h */
    public final String f43916h;

    public C11969e(String str, String str2, String str3, List<List<byte[]>> list) {
        this(str, str2, str3, list, null, null);
    }

    /* JADX INFO: renamed from: a */
    public final String m46405a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    /* JADX INFO: renamed from: b */
    public List<List<byte[]>> m46406b() {
        return this.f43912d;
    }

    /* JADX INFO: renamed from: c */
    public int m46407c() {
        return this.f43913e;
    }

    /* JADX INFO: renamed from: d */
    public String m46408d() {
        return this.f43916h;
    }

    /* JADX INFO: renamed from: e */
    public String m46409e() {
        return this.f43909a;
    }

    /* JADX INFO: renamed from: f */
    public String m46410f() {
        return this.f43910b;
    }

    /* JADX INFO: renamed from: g */
    public String m46411g() {
        return this.f43911c;
    }

    /* JADX INFO: renamed from: h */
    public String m46412h() {
        return this.f43914f;
    }

    /* JADX INFO: renamed from: i */
    public String m46413i() {
        return this.f43915g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f43909a + ", mProviderPackage: " + this.f43910b + ", mQuery: " + this.f43911c + ", mSystemFont: " + this.f43914f + ", mVariationSettings: " + this.f43915g + ", mCertificates:");
        for (int i10 = 0; i10 < this.f43912d.size(); i10++) {
            sb2.append(" [");
            List<byte[]> list = this.f43912d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f43913e);
        return sb2.toString();
    }

    public C11969e(String str, String str2, String str3, List<List<byte[]>> list, String str4, String str5) {
        this.f43909a = (String) C12778g.m48587g(str);
        this.f43910b = (String) C12778g.m48587g(str2);
        this.f43911c = (String) C12778g.m48587g(str3);
        this.f43912d = (List) C12778g.m48587g(list);
        this.f43913e = 0;
        this.f43914f = str4;
        this.f43915g = str5;
        this.f43916h = m46405a(str, str2, str3, str4, str5);
    }
}
