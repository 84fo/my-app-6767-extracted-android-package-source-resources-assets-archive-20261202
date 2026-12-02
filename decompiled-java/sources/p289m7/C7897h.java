package p289m7;

/* JADX INFO: renamed from: m7.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7897h {

    /* JADX INFO: renamed from: a */
    public final String f29879a;

    /* JADX INFO: renamed from: b */
    public final float f29880b;

    /* JADX INFO: renamed from: c */
    public final float f29881c;

    public C7897h(String str, float f10, float f11) {
        this.f29879a = str;
        this.f29881c = f11;
        this.f29880b = f10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32400a(String str) {
        if (this.f29879a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f29879a.endsWith("\r")) {
            String str2 = this.f29879a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
