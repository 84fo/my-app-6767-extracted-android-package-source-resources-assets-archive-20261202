package p151g7;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: g7.k0 */
/* JADX INFO: loaded from: classes3.dex */
public class C5737k0 {

    /* JADX INFO: renamed from: a */
    public final int f22687a;

    /* JADX INFO: renamed from: b */
    public final int f22688b;

    /* JADX INFO: renamed from: c */
    public final String f22689c;

    /* JADX INFO: renamed from: d */
    public final String f22690d;

    /* JADX INFO: renamed from: e */
    public final String f22691e;

    /* JADX INFO: renamed from: f */
    public Bitmap f22692f;

    public C5737k0(int i10, int i11, String str, String str2, String str3) {
        this.f22687a = i10;
        this.f22688b = i11;
        this.f22689c = str;
        this.f22690d = str2;
        this.f22691e = str3;
    }

    /* JADX INFO: renamed from: a */
    public C5737k0 m25880a(float f10) {
        C5737k0 c5737k0 = new C5737k0((int) (this.f22687a * f10), (int) (this.f22688b * f10), this.f22689c, this.f22690d, this.f22691e);
        Bitmap bitmap = this.f22692f;
        if (bitmap != null) {
            c5737k0.m25886g(Bitmap.createScaledBitmap(bitmap, c5737k0.f22687a, c5737k0.f22688b, true));
        }
        return c5737k0;
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m25881b() {
        return this.f22692f;
    }

    /* JADX INFO: renamed from: c */
    public String m25882c() {
        return this.f22690d;
    }

    /* JADX INFO: renamed from: d */
    public int m25883d() {
        return this.f22688b;
    }

    /* JADX INFO: renamed from: e */
    public String m25884e() {
        return this.f22689c;
    }

    /* JADX INFO: renamed from: f */
    public int m25885f() {
        return this.f22687a;
    }

    /* JADX INFO: renamed from: g */
    public void m25886g(Bitmap bitmap) {
        this.f22692f = bitmap;
    }
}
