package p327o7;

import android.graphics.PointF;
import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6441n;
import p191i7.InterfaceC6430c;
import p304n7.C8635b;
import p304n7.InterfaceC8648o;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.k */
/* JADX INFO: loaded from: classes3.dex */
public class C9111k implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34746a;

    /* JADX INFO: renamed from: b */
    public final a f34747b;

    /* JADX INFO: renamed from: c */
    public final C8635b f34748c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8648o<PointF, PointF> f34749d;

    /* JADX INFO: renamed from: e */
    public final C8635b f34750e;

    /* JADX INFO: renamed from: f */
    public final C8635b f34751f;

    /* JADX INFO: renamed from: g */
    public final C8635b f34752g;

    /* JADX INFO: renamed from: h */
    public final C8635b f34753h;

    /* JADX INFO: renamed from: i */
    public final C8635b f34754i;

    /* JADX INFO: renamed from: j */
    public final boolean f34755j;

    /* JADX INFO: renamed from: k */
    public final boolean f34756k;

    /* JADX INFO: renamed from: o7.k$a */
    public enum a {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: a */
        public final int f34760a;

        a(int i10) {
            this.f34760a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static a m37340b(int i10) {
            for (a aVar : values()) {
                if (aVar.f34760a == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public C9111k(String str, a aVar, C8635b c8635b, InterfaceC8648o<PointF, PointF> interfaceC8648o, C8635b c8635b2, C8635b c8635b3, C8635b c8635b4, C8635b c8635b5, C8635b c8635b6, boolean z10, boolean z11) {
        this.f34746a = str;
        this.f34747b = aVar;
        this.f34748c = c8635b;
        this.f34749d = interfaceC8648o;
        this.f34750e = c8635b2;
        this.f34751f = c8635b3;
        this.f34752g = c8635b4;
        this.f34753h = c8635b5;
        this.f34754i = c8635b6;
        this.f34755j = z10;
        this.f34756k = z11;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6441n(c5731h0, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public C8635b m37328b() {
        return this.f34751f;
    }

    /* JADX INFO: renamed from: c */
    public C8635b m37329c() {
        return this.f34753h;
    }

    /* JADX INFO: renamed from: d */
    public String m37330d() {
        return this.f34746a;
    }

    /* JADX INFO: renamed from: e */
    public C8635b m37331e() {
        return this.f34752g;
    }

    /* JADX INFO: renamed from: f */
    public C8635b m37332f() {
        return this.f34754i;
    }

    /* JADX INFO: renamed from: g */
    public C8635b m37333g() {
        return this.f34748c;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC8648o<PointF, PointF> m37334h() {
        return this.f34749d;
    }

    /* JADX INFO: renamed from: i */
    public C8635b m37335i() {
        return this.f34750e;
    }

    /* JADX INFO: renamed from: j */
    public a m37336j() {
        return this.f34747b;
    }

    /* JADX INFO: renamed from: k */
    public boolean m37337k() {
        return this.f34755j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m37338l() {
        return this.f34756k;
    }
}
