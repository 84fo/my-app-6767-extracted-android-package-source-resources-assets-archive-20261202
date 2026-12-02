package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p144g0.InterfaceC5519i1;

/* JADX INFO: renamed from: androidx.camera.core.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0298d extends AutoCloseable {

    /* JADX INFO: renamed from: androidx.camera.core.d$a */
    public interface a {
        /* JADX INFO: renamed from: l */
        ByteBuffer mo1434l();

        /* JADX INFO: renamed from: m */
        int mo1435m();

        /* JADX INFO: renamed from: n */
        int mo1436n();
    }

    @SuppressLint({"ArrayReturn"})
    /* JADX INFO: renamed from: H1 */
    a[] mo1432H1();

    /* JADX INFO: renamed from: L2 */
    InterfaceC5519i1 mo1438L2();

    /* JADX INFO: renamed from: N0 */
    void mo1439N0(Rect rect);

    @Override // java.lang.AutoCloseable
    void close();

    int getFormat();

    int getHeight();

    int getWidth();

    /* JADX INFO: renamed from: q */
    Image mo1440q();
}
