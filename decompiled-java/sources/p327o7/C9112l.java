package p327o7;

import android.graphics.PointF;
import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6442o;
import p191i7.InterfaceC6430c;
import p304n7.C8635b;
import p304n7.InterfaceC8648o;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.l */
/* JADX INFO: loaded from: classes3.dex */
public class C9112l implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34761a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8648o<PointF, PointF> f34762b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8648o<PointF, PointF> f34763c;

    /* JADX INFO: renamed from: d */
    public final C8635b f34764d;

    /* JADX INFO: renamed from: e */
    public final boolean f34765e;

    public C9112l(String str, InterfaceC8648o<PointF, PointF> interfaceC8648o, InterfaceC8648o<PointF, PointF> interfaceC8648o2, C8635b c8635b, boolean z10) {
        this.f34761a = str;
        this.f34762b = interfaceC8648o;
        this.f34763c = interfaceC8648o2;
        this.f34764d = c8635b;
        this.f34765e = z10;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6442o(c5731h0, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public C8635b m37341b() {
        return this.f34764d;
    }

    /* JADX INFO: renamed from: c */
    public String m37342c() {
        return this.f34761a;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC8648o<PointF, PointF> m37343d() {
        return this.f34762b;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC8648o<PointF, PointF> m37344e() {
        return this.f34763c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m37345f() {
        return this.f34765e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f34762b + ", size=" + this.f34763c + '}';
    }
}
