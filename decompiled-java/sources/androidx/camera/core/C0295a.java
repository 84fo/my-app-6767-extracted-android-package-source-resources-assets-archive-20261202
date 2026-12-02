package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p144g0.AbstractC5543o1;
import p144g0.InterfaceC5519i1;
import p297n0.C8578z3;

/* JADX INFO: renamed from: androidx.camera.core.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0295a implements InterfaceC0298d {

    /* JADX INFO: renamed from: a */
    public final Image f1472a;

    /* JADX INFO: renamed from: b */
    public final a[] f1473b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC5519i1 f1474c;

    /* JADX INFO: renamed from: androidx.camera.core.a$a */
    public static final class a implements InterfaceC0298d.a {

        /* JADX INFO: renamed from: a */
        public final Image.Plane f1475a;

        public a(Image.Plane plane) {
            this.f1475a = plane;
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: l */
        public ByteBuffer mo1434l() {
            return this.f1475a.getBuffer();
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: m */
        public int mo1435m() {
            return this.f1475a.getRowStride();
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: n */
        public int mo1436n() {
            return this.f1475a.getPixelStride();
        }
    }

    public C0295a(Image image) {
        this.f1472a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f1473b = new a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f1473b[i10] = new a(planes[i10]);
            }
        } else {
            this.f1473b = new a[0];
        }
        this.f1474c = AbstractC5543o1.m25280f(C8578z3.m35276b(), image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: H1 */
    public InterfaceC0298d.a[] mo1432H1() {
        return this.f1473b;
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: L2 */
    public InterfaceC5519i1 mo1438L2() {
        return this.f1474c;
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: N0 */
    public void mo1439N0(Rect rect) {
        this.f1472a.setCropRect(rect);
    }

    @Override // androidx.camera.core.InterfaceC0298d, java.lang.AutoCloseable
    public void close() {
        this.f1472a.close();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getFormat() {
        return this.f1472a.getFormat();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getHeight() {
        return this.f1472a.getHeight();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getWidth() {
        return this.f1472a.getWidth();
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: q */
    public Image mo1440q() {
        return this.f1472a;
    }
}
