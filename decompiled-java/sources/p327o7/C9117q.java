package p327o7;

import java.util.Arrays;
import java.util.List;
import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6431d;
import p191i7.InterfaceC6430c;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.q */
/* JADX INFO: loaded from: classes3.dex */
public class C9117q implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34782a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC9103c> f34783b;

    /* JADX INFO: renamed from: c */
    public final boolean f34784c;

    public C9117q(String str, List<InterfaceC9103c> list, boolean z10) {
        this.f34782a = str;
        this.f34783b = list;
        this.f34784c = z10;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6431d(c5731h0, abstractC9967b, this, c5732i);
    }

    /* JADX INFO: renamed from: b */
    public List<InterfaceC9103c> m37364b() {
        return this.f34783b;
    }

    /* JADX INFO: renamed from: c */
    public String m37365c() {
        return this.f34782a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m37366d() {
        return this.f34784c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f34782a + "' Shapes: " + Arrays.toString(this.f34783b.toArray()) + '}';
    }
}
