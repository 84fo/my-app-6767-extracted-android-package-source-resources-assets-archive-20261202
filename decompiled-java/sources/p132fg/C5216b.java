package p132fg;

/* JADX INFO: renamed from: fg.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5216b implements InterfaceC5215a {

    /* JADX INFO: renamed from: a */
    public static C5216b f20698a;

    /* JADX INFO: renamed from: b */
    public static C5216b m24229b() {
        if (f20698a == null) {
            f20698a = new C5216b();
        }
        return f20698a;
    }

    @Override // p132fg.InterfaceC5215a
    /* JADX INFO: renamed from: a */
    public long mo24228a() {
        return System.currentTimeMillis();
    }
}
