package p249kk;

/* JADX INFO: renamed from: kk.d */
/* JADX INFO: loaded from: classes2.dex */
public class C7177d {

    /* JADX INFO: renamed from: a */
    public String f28010a;

    /* JADX INFO: renamed from: b */
    public int f28011b;

    /* JADX INFO: renamed from: c */
    public String f28012c = null;

    /* JADX INFO: renamed from: d */
    public boolean f28013d = true;

    /* JADX INFO: renamed from: e */
    public int f28014e;

    public C7177d(String str, int i10) {
        this.f28010a = str;
        this.f28011b = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m29955a(String str) {
        this.f28012c = str;
    }

    /* JADX INFO: renamed from: b */
    public void m29956b(boolean z10) {
        this.f28013d = z10;
    }

    public String toString() {
        return String.format("TCP Response for Address:Port -> %s:%s\nSuccessful: %s\nResponse Code: %s\nResponse Message: %s", this.f28010a, Integer.valueOf(this.f28011b), Boolean.valueOf(this.f28013d), Integer.valueOf(this.f28014e), this.f28012c);
    }
}
