package p144g0;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.AbstractC0296b;
import androidx.camera.core.InterfaceC0298d;

/* JADX INFO: renamed from: g0.h2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5516h2 extends AbstractC0296b {

    /* JADX INFO: renamed from: d */
    public final Object f21639d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC5519i1 f21640e;

    /* JADX INFO: renamed from: f */
    public Rect f21641f;

    /* JADX INFO: renamed from: g */
    public final int f21642g;

    /* JADX INFO: renamed from: h */
    public final int f21643h;

    public C5516h2(InterfaceC0298d interfaceC0298d, InterfaceC5519i1 interfaceC5519i1) {
        this(interfaceC0298d, null, interfaceC5519i1);
    }

    @Override // androidx.camera.core.AbstractC0296b, androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: L2 */
    public InterfaceC5519i1 mo1438L2() {
        return this.f21640e;
    }

    @Override // androidx.camera.core.AbstractC0296b, androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: N0 */
    public void mo1439N0(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, getWidth(), getHeight())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f21639d) {
            this.f21641f = rect;
        }
    }

    @Override // androidx.camera.core.AbstractC0296b, androidx.camera.core.InterfaceC0298d
    public int getHeight() {
        return this.f21643h;
    }

    @Override // androidx.camera.core.AbstractC0296b, androidx.camera.core.InterfaceC0298d
    public int getWidth() {
        return this.f21642g;
    }

    public C5516h2(InterfaceC0298d interfaceC0298d, Size size, InterfaceC5519i1 interfaceC5519i1) {
        super(interfaceC0298d);
        this.f21639d = new Object();
        if (size == null) {
            this.f21642g = super.getWidth();
            this.f21643h = super.getHeight();
        } else {
            this.f21642g = size.getWidth();
            this.f21643h = size.getHeight();
        }
        this.f21640e = interfaceC5519i1;
    }
}
