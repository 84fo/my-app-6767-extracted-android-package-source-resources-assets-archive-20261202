package p144g0;

import androidx.camera.core.AbstractC0296b;
import androidx.camera.core.InterfaceC0298d;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: g0.i2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5520i2 extends AbstractC0296b {

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f21653d;

    public C5520i2(InterfaceC0298d interfaceC0298d) {
        super(interfaceC0298d);
        this.f21653d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.AbstractC0296b, androidx.camera.core.InterfaceC0298d, java.lang.AutoCloseable
    public void close() {
        if (this.f21653d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
