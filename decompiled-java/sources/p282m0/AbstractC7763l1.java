package p282m0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.InterfaceC0298d;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p144g0.C5507f1;
import p144g0.C5515h1;
import p144g0.C5555r1;
import p297n0.AbstractC8549u;
import p353p0.C9844z;
import p493v0.C11953a;
import p549x2.C12778g;

/* JADX INFO: renamed from: m0.l1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7763l1 {

    /* JADX INFO: renamed from: a */
    public int f29455a = new C11953a().m46355a();

    /* JADX INFO: renamed from: b */
    public final Map<Integer, Boolean> f29456b = new HashMap();

    /* JADX INFO: renamed from: m0.l1$a */
    public interface a {
        /* JADX INFO: renamed from: f */
        void mo31957f(AbstractC7763l1 abstractC7763l1);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m32000a(AbstractC7763l1 abstractC7763l1, C5515h1 c5515h1) {
        abstractC7763l1.mo31974j();
        if (!(abstractC7763l1.mo31976l() != null)) {
            throw new IllegalStateException("One and only one callback is allowed.");
        }
        C5507f1.g gVarMo31976l = abstractC7763l1.mo31976l();
        Objects.requireNonNull(gVarMo31976l);
        gVarMo31976l.mo25158e(c5515h1);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m32001b(AbstractC7763l1 abstractC7763l1, C5507f1.i iVar) {
        C5507f1.g gVarMo31976l = abstractC7763l1.mo31976l();
        Objects.requireNonNull(gVarMo31976l);
        Objects.requireNonNull(iVar);
        gVarMo31976l.mo25157d(iVar);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m32002c(AbstractC7763l1 abstractC7763l1, InterfaceC0298d interfaceC0298d) {
        C5507f1.f fVarMo31974j = abstractC7763l1.mo31974j();
        Objects.requireNonNull(fVarMo31974j);
        Objects.requireNonNull(interfaceC0298d);
        fVarMo31974j.m25151c(interfaceC0298d);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m32003d(AbstractC7763l1 abstractC7763l1, Bitmap bitmap) {
        if (abstractC7763l1.mo31976l() != null) {
            abstractC7763l1.mo31976l().m25155b(bitmap);
        } else {
            abstractC7763l1.mo31974j();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m32004e(AbstractC7763l1 abstractC7763l1, int i10) {
        if (abstractC7763l1.mo31976l() != null) {
            abstractC7763l1.mo31976l().m25154a(i10);
        } else {
            abstractC7763l1.mo31974j();
        }
    }

    /* JADX INFO: renamed from: v */
    public static AbstractC7763l1 m32005v(Executor executor, C5507f1.f fVar, C5507f1.g gVar, C5507f1.h hVar, C5507f1.h hVar2, Rect rect, Matrix matrix, int i10, int i11, int i12, boolean z10, List<AbstractC8549u> list) {
        C12778g.m48582b((gVar == null) == (hVar == null), "onDiskCallback and outputFileOptions should be both null or both non-null.");
        C12778g.m48582b(!(gVar == null), "One and only one on-disk or in-memory callback should be present.");
        C7755j c7755j = new C7755j(executor, fVar, gVar, hVar, hVar2, rect, matrix, i10, i11, i12, z10, list);
        if (z10) {
            c7755j.m32008r();
        }
        return c7755j;
    }

    /* JADX INFO: renamed from: A */
    public void m32006A(final C5507f1.i iVar) {
        mo31971g().execute(new Runnable() { // from class: m0.j1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC7763l1.m32001b(this.f29450a, iVar);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public boolean m32007f() {
        C9844z.m39373b();
        int i10 = this.f29455a;
        if (i10 <= 0) {
            return false;
        }
        this.f29455a = i10 - 1;
        return true;
    }

    /* JADX INFO: renamed from: g */
    public abstract Executor mo31971g();

    /* JADX INFO: renamed from: h */
    public abstract int mo31972h();

    /* JADX INFO: renamed from: i */
    public abstract Rect mo31973i();

    /* JADX INFO: renamed from: j */
    public abstract C5507f1.f mo31974j();

    /* JADX INFO: renamed from: k */
    public abstract int mo31975k();

    /* JADX INFO: renamed from: l */
    public abstract C5507f1.g mo31976l();

    /* JADX INFO: renamed from: m */
    public abstract C5507f1.h mo31977m();

    /* JADX INFO: renamed from: n */
    public abstract int mo31978n();

    /* JADX INFO: renamed from: o */
    public abstract C5507f1.h mo31979o();

    /* JADX INFO: renamed from: p */
    public abstract Matrix mo31980p();

    /* JADX INFO: renamed from: q */
    public abstract List<AbstractC8549u> mo31981q();

    /* JADX INFO: renamed from: r */
    public void m32008r() {
        Map<Integer, Boolean> map = this.f29456b;
        Boolean bool = Boolean.FALSE;
        map.put(32, bool);
        this.f29456b.put(Integer.valueOf(Barcode.FORMAT_QR_CODE), bool);
    }

    /* JADX INFO: renamed from: s */
    public boolean m32009s() {
        Iterator<Map.Entry<Integer, Boolean>> it = this.f29456b.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public abstract boolean mo31982t();

    /* JADX INFO: renamed from: u */
    public void m32010u(int i10, boolean z10) {
        if (this.f29456b.containsKey(Integer.valueOf(i10))) {
            this.f29456b.put(Integer.valueOf(i10), Boolean.valueOf(z10));
        } else {
            C5555r1.m25291c("TakePictureRequest", "The format is not supported in simultaneous capture");
        }
    }

    /* JADX INFO: renamed from: w */
    public void m32011w(final int i10) {
        mo31971g().execute(new Runnable() { // from class: m0.k1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC7763l1.m32004e(this.f29452a, i10);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public void m32012x(final C5515h1 c5515h1) {
        mo31971g().execute(new Runnable() { // from class: m0.g1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC7763l1.m32000a(this.f29424a, c5515h1);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public void m32013y(final Bitmap bitmap) {
        mo31971g().execute(new Runnable() { // from class: m0.i1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC7763l1.m32003d(this.f29434a, bitmap);
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public void m32014z(final InterfaceC0298d interfaceC0298d) {
        mo31971g().execute(new Runnable() { // from class: m0.h1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC7763l1.m32002c(this.f29428a, interfaceC0298d);
            }
        });
    }
}
