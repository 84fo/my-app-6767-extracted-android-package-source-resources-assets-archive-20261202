package p282m0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.InterfaceC0298d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p297n0.InterfaceC8501k1;
import p297n0.InterfaceC8511m1;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m0.v0 */
/* JADX INFO: loaded from: classes.dex */
public class C7783v0 {

    /* JADX INFO: renamed from: a */
    public final int f29497a;

    /* JADX INFO: renamed from: b */
    public AbstractC7763l1 f29498b;

    /* JADX INFO: renamed from: c */
    public final C5507f1.h f29499c;

    /* JADX INFO: renamed from: d */
    public final C5507f1.h f29500d;

    /* JADX INFO: renamed from: e */
    public final Rect f29501e;

    /* JADX INFO: renamed from: f */
    public final int f29502f;

    /* JADX INFO: renamed from: g */
    public final int f29503g;

    /* JADX INFO: renamed from: h */
    public final Matrix f29504h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC7730a1 f29505i;

    /* JADX INFO: renamed from: j */
    public final String f29506j;

    /* JADX INFO: renamed from: l */
    public final InterfaceFutureC10017x<Void> f29508l;

    /* JADX INFO: renamed from: m */
    public int f29509m = -1;

    /* JADX INFO: renamed from: k */
    public final List<Integer> f29507k = new ArrayList();

    public C7783v0(InterfaceC8501k1 interfaceC8501k1, AbstractC7763l1 abstractC7763l1, InterfaceC7730a1 interfaceC7730a1, InterfaceFutureC10017x<Void> interfaceFutureC10017x, int i10) {
        this.f29497a = i10;
        this.f29498b = abstractC7763l1;
        this.f29499c = abstractC7763l1.mo31977m();
        this.f29500d = abstractC7763l1.mo31979o();
        this.f29503g = abstractC7763l1.mo31975k();
        this.f29502f = abstractC7763l1.mo31978n();
        this.f29501e = abstractC7763l1.mo31973i();
        this.f29504h = abstractC7763l1.mo31980p();
        this.f29505i = interfaceC7730a1;
        this.f29506j = String.valueOf(interfaceC8501k1.hashCode());
        List<InterfaceC8511m1> listMo25216a = interfaceC8501k1.mo25216a();
        Objects.requireNonNull(listMo25216a);
        Iterator<InterfaceC8511m1> it = listMo25216a.iterator();
        while (it.hasNext()) {
            this.f29507k.add(Integer.valueOf(it.next().getId()));
        }
        this.f29508l = interfaceFutureC10017x;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceFutureC10017x<Void> m32039a() {
        return this.f29508l;
    }

    /* JADX INFO: renamed from: b */
    public Rect m32040b() {
        return this.f29501e;
    }

    /* JADX INFO: renamed from: c */
    public int m32041c() {
        return this.f29503g;
    }

    /* JADX INFO: renamed from: d */
    public C5507f1.h m32042d() {
        return this.f29499c;
    }

    /* JADX INFO: renamed from: e */
    public int m32043e() {
        return this.f29497a;
    }

    /* JADX INFO: renamed from: f */
    public int m32044f() {
        return this.f29502f;
    }

    /* JADX INFO: renamed from: g */
    public C5507f1.h m32045g() {
        return this.f29500d;
    }

    /* JADX INFO: renamed from: h */
    public Matrix m32046h() {
        return this.f29504h;
    }

    /* JADX INFO: renamed from: i */
    public List<Integer> m32047i() {
        return this.f29507k;
    }

    /* JADX INFO: renamed from: j */
    public String m32048j() {
        return this.f29506j;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC7763l1 m32049k() {
        return this.f29498b;
    }

    /* JADX INFO: renamed from: l */
    public boolean m32050l() {
        return this.f29505i.mo31905h();
    }

    /* JADX INFO: renamed from: m */
    public boolean m32051m() {
        return m32042d() == null && m32045g() == null;
    }

    /* JADX INFO: renamed from: n */
    public void m32052n(C5515h1 c5515h1) {
        this.f29505i.mo31903f(c5515h1);
    }

    /* JADX INFO: renamed from: o */
    public void m32053o(int i10) {
        if (this.f29509m != i10) {
            this.f29509m = i10;
            this.f29505i.mo31898a(i10);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m32054p() {
        this.f29505i.mo31900c();
    }

    /* JADX INFO: renamed from: q */
    public void m32055q(InterfaceC0298d interfaceC0298d) {
        this.f29505i.mo31904g(interfaceC0298d);
    }

    /* JADX INFO: renamed from: r */
    public void m32056r(C5507f1.i iVar) {
        this.f29505i.mo31901d(iVar);
    }

    /* JADX INFO: renamed from: s */
    public void m32057s() {
        if (this.f29509m != -1) {
            m32053o(100);
        }
        this.f29505i.mo31906i();
    }

    /* JADX INFO: renamed from: t */
    public void m32058t(Bitmap bitmap) {
        this.f29505i.mo31899b(bitmap);
    }

    /* JADX INFO: renamed from: u */
    public void m32059u(C5515h1 c5515h1) {
        this.f29505i.mo31902e(c5515h1);
    }
}
