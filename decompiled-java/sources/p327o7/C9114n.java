package p327o7;

import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6444q;
import p191i7.InterfaceC6430c;
import p304n7.InterfaceC8648o;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.n */
/* JADX INFO: loaded from: classes3.dex */
public class C9114n implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34771a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8648o<Float, Float> f34772b;

    public C9114n(String str, InterfaceC8648o<Float, Float> interfaceC8648o) {
        this.f34771a = str;
        this.f34772b = interfaceC8648o;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6444q(c5731h0, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC8648o<Float, Float> m37351b() {
        return this.f34772b;
    }

    /* JADX INFO: renamed from: c */
    public String m37352c() {
        return this.f34771a;
    }
}
