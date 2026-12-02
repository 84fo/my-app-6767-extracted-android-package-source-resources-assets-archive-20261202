package p289m7;

import java.util.List;
import p327o7.C9117q;

/* JADX INFO: renamed from: m7.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7893d {

    /* JADX INFO: renamed from: a */
    public final List<C9117q> f29868a;

    /* JADX INFO: renamed from: b */
    public final char f29869b;

    /* JADX INFO: renamed from: c */
    public final double f29870c;

    /* JADX INFO: renamed from: d */
    public final double f29871d;

    /* JADX INFO: renamed from: e */
    public final String f29872e;

    /* JADX INFO: renamed from: f */
    public final String f29873f;

    public C7893d(List<C9117q> list, char c10, double d10, double d11, String str, String str2) {
        this.f29868a = list;
        this.f29869b = c10;
        this.f29870c = d10;
        this.f29871d = d11;
        this.f29872e = str;
        this.f29873f = str2;
    }

    /* JADX INFO: renamed from: c */
    public static int m32385c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public List<C9117q> m32386a() {
        return this.f29868a;
    }

    /* JADX INFO: renamed from: b */
    public double m32387b() {
        return this.f29871d;
    }

    public int hashCode() {
        return m32385c(this.f29869b, this.f29873f, this.f29872e);
    }
}
