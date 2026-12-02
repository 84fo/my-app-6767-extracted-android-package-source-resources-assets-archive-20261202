package p327o7;

import android.graphics.PointF;
import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6433f;
import p191i7.InterfaceC6430c;
import p304n7.C8639f;
import p304n7.InterfaceC8648o;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C9102b implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34676a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8648o<PointF, PointF> f34677b;

    /* JADX INFO: renamed from: c */
    public final C8639f f34678c;

    /* JADX INFO: renamed from: d */
    public final boolean f34679d;

    /* JADX INFO: renamed from: e */
    public final boolean f34680e;

    public C9102b(String str, InterfaceC8648o<PointF, PointF> interfaceC8648o, C8639f c8639f, boolean z10, boolean z11) {
        this.f34676a = str;
        this.f34677b = interfaceC8648o;
        this.f34678c = c8639f;
        this.f34679d = z10;
        this.f34680e = z11;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6433f(c5731h0, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public String m37282b() {
        return this.f34676a;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC8648o<PointF, PointF> m37283c() {
        return this.f34677b;
    }

    /* JADX INFO: renamed from: d */
    public C8639f m37284d() {
        return this.f34678c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m37285e() {
        return this.f34680e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m37286f() {
        return this.f34679d;
    }
}
