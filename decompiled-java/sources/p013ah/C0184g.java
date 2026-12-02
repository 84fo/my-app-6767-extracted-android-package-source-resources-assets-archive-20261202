package p013ah;

import com.google.mlkit.common.MlKitException;
import p622zg.C13853c;
import p622zg.EnumC13851a;
import p622zg.EnumC13852b;

/* JADX INFO: renamed from: ah.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C0184g {

    /* JADX INFO: renamed from: a */
    public EnumC13852b f565a;

    /* JADX INFO: renamed from: b */
    public EnumC13851a f566b;

    /* JADX INFO: renamed from: c */
    public C13853c f567c;

    /* JADX INFO: renamed from: d */
    public int f568d = -1;

    /* JADX INFO: renamed from: e */
    public C0179b f569e;

    /* JADX INFO: renamed from: b */
    public static boolean m598b(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    /* JADX INFO: renamed from: a */
    public C0179b m599a() {
        return this.f569e;
    }

    /* JADX INFO: renamed from: c */
    public void m600c(EnumC13851a enumC13851a) {
        this.f566b = enumC13851a;
    }

    /* JADX INFO: renamed from: d */
    public void m601d(int i10) {
        this.f568d = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m602e(C0179b c0179b) {
        this.f569e = c0179b;
    }

    /* JADX INFO: renamed from: f */
    public void m603f(EnumC13852b enumC13852b) {
        this.f565a = enumC13852b;
    }

    /* JADX INFO: renamed from: g */
    public void m604g(C13853c c13853c) {
        this.f567c = c13853c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(MlKitException.CODE_SCANNER_UNAVAILABLE);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f565a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f566b);
        sb2.append("\n version: ");
        sb2.append(this.f567c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f568d);
        if (this.f569e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f569e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
