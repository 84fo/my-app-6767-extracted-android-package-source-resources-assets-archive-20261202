package p360p7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import p151g7.C5731h0;
import p151g7.C5732i;
import p151g7.InterfaceC5745o0;
import p191i7.C6431d;
import p191i7.InterfaceC6430c;
import p212j7.C6737c;
import p289m7.C7894e;
import p327o7.C9101a;
import p327o7.C9117q;
import p454t7.C11193b;
import p472u7.C11672c;

/* JADX INFO: renamed from: p7.g */
/* JADX INFO: loaded from: classes3.dex */
public class C9972g extends AbstractC9967b {

    /* JADX INFO: renamed from: E */
    public final C6431d f37583E;

    /* JADX INFO: renamed from: F */
    public final C9968c f37584F;

    /* JADX INFO: renamed from: G */
    public C6737c f37585G;

    public C9972g(C5731h0 c5731h0, C9970e c9970e, C9968c c9968c, C5732i c5732i) {
        super(c5731h0, c9970e);
        this.f37584F = c9968c;
        C6431d c6431d = new C6431d(c5731h0, this, new C9117q("__container", c9970e.m39841o(), false), c5732i);
        this.f37583E = c6431d;
        List<InterfaceC6430c> list = Collections.EMPTY_LIST;
        c6431d.mo27547b(list, list);
        if (m39793A() != null) {
            this.f37585G = new C6737c(this, this, m39793A());
        }
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: J */
    public void mo39802J(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
        this.f37583E.mo27548c(c7894e, i10, list, c7894e2);
    }

    @Override // p360p7.AbstractC9967b, p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        C6737c c6737c;
        C6737c c6737c2;
        C6737c c6737c3;
        C6737c c6737c4;
        C6737c c6737c5;
        super.mo27550e(t8, c11672c);
        if (t8 == InterfaceC5745o0.f22721e && (c6737c5 = this.f37585G) != null) {
            c6737c5.m28629c(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22707G && (c6737c4 = this.f37585G) != null) {
            c6737c4.m28632f(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22708H && (c6737c3 = this.f37585G) != null) {
            c6737c3.m28630d(c11672c);
            return;
        }
        if (t8 == InterfaceC5745o0.f22709I && (c6737c2 = this.f37585G) != null) {
            c6737c2.m28631e(c11672c);
        } else {
            if (t8 != InterfaceC5745o0.f22710J || (c6737c = this.f37585G) == null) {
                return;
            }
            c6737c.m28633g(c11672c);
        }
    }

    @Override // p360p7.AbstractC9967b, p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo27551g(rectF, matrix, z10);
        this.f37583E.mo27551g(rectF, this.f37508o, z10);
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: u */
    public void mo39820u(@NonNull Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        C6737c c6737c = this.f37585G;
        if (c6737c != null) {
            c11193b = c6737c.m28628b(matrix, i10);
        }
        this.f37583E.mo27549d(canvas, matrix, i10, c11193b);
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: y */
    public C9101a mo39822y() {
        C9101a c9101aMo39822y = super.mo39822y();
        return c9101aMo39822y != null ? c9101aMo39822y : this.f37584F.mo39822y();
    }
}
