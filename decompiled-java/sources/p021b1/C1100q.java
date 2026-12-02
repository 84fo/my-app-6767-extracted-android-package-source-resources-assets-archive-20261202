package p021b1;

import java.util.UUID;
import p297n0.C8460d2;
import p297n0.InterfaceC8520o0;
import p353p0.C9819a0;

/* JADX INFO: renamed from: b1.q */
/* JADX INFO: loaded from: classes.dex */
public class C1100q extends C8460d2 {

    /* JADX INFO: renamed from: b */
    public final String f4555b;

    /* JADX INFO: renamed from: c */
    public int f4556c;

    public C1100q(InterfaceC8520o0 interfaceC8520o0) {
        super(interfaceC8520o0);
        this.f4555b = "virtual-" + interfaceC8520o0.mo6202e() + "-" + UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: B */
    public void m6200B(int i10) {
        this.f4556c = i10;
    }

    @Override // p297n0.C8460d2, p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: d */
    public int mo6201d() {
        return mo6203w(0);
    }

    @Override // p297n0.C8460d2, p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: e */
    public String mo6202e() {
        return this.f4555b;
    }

    @Override // p297n0.C8460d2, p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: w */
    public int mo6203w(int i10) {
        return C9819a0.m39260w(super.mo6203w(i10) - this.f4556c);
    }
}
