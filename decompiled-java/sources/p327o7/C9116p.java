package p327o7;

import android.graphics.Path;
import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6434g;
import p191i7.InterfaceC6430c;
import p304n7.C8634a;
import p304n7.C8637d;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.p */
/* JADX INFO: loaded from: classes3.dex */
public class C9116p implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final boolean f34776a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f34777b;

    /* JADX INFO: renamed from: c */
    public final String f34778c;

    /* JADX INFO: renamed from: d */
    public final C8634a f34779d;

    /* JADX INFO: renamed from: e */
    public final C8637d f34780e;

    /* JADX INFO: renamed from: f */
    public final boolean f34781f;

    public C9116p(String str, boolean z10, Path.FillType fillType, C8634a c8634a, C8637d c8637d, boolean z11) {
        this.f34778c = str;
        this.f34776a = z10;
        this.f34777b = fillType;
        this.f34779d = c8634a;
        this.f34780e = c8637d;
        this.f34781f = z11;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6434g(c5731h0, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public C8634a m37359b() {
        return this.f34779d;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m37360c() {
        return this.f34777b;
    }

    /* JADX INFO: renamed from: d */
    public String m37361d() {
        return this.f34778c;
    }

    /* JADX INFO: renamed from: e */
    public C8637d m37362e() {
        return this.f34780e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m37363f() {
        return this.f34781f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f34776a + '}';
    }
}
