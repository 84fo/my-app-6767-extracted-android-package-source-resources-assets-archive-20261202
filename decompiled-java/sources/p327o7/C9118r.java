package p327o7;

import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6445r;
import p191i7.InterfaceC6430c;
import p304n7.C8641h;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.r */
/* JADX INFO: loaded from: classes3.dex */
public class C9118r implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34785a;

    /* JADX INFO: renamed from: b */
    public final int f34786b;

    /* JADX INFO: renamed from: c */
    public final C8641h f34787c;

    /* JADX INFO: renamed from: d */
    public final boolean f34788d;

    public C9118r(String str, int i10, C8641h c8641h, boolean z10) {
        this.f34785a = str;
        this.f34786b = i10;
        this.f34787c = c8641h;
        this.f34788d = z10;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6445r(c5731h0, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public String m37367b() {
        return this.f34785a;
    }

    /* JADX INFO: renamed from: c */
    public C8641h m37368c() {
        return this.f34787c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m37369d() {
        return this.f34788d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f34785a + ", index=" + this.f34786b + '}';
    }
}
