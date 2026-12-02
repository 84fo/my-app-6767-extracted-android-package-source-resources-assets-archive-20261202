package p144g0;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import p297n0.InterfaceC8525p0;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: g0.j2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5524j2 extends Closeable {

    /* JADX INFO: renamed from: g0.j2$a */
    public static abstract class a {
        /* JADX INFO: renamed from: f */
        public static a m25235f(Size size, Rect rect, InterfaceC8525p0 interfaceC8525p0, int i10, boolean z10) {
            return new C5513h(size, rect, interfaceC8525p0, i10, z10);
        }

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC8525p0 mo25209a();

        /* JADX INFO: renamed from: b */
        public abstract Rect mo25210b();

        /* JADX INFO: renamed from: c */
        public abstract Size mo25211c();

        /* JADX INFO: renamed from: d */
        public abstract boolean mo25212d();

        /* JADX INFO: renamed from: e */
        public abstract int mo25213e();
    }

    /* JADX INFO: renamed from: g0.j2$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m25236c(int i10, InterfaceC5524j2 interfaceC5524j2) {
            return new C5517i(i10, interfaceC5524j2);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo25217a();

        /* JADX INFO: renamed from: b */
        public abstract InterfaceC5524j2 mo25218b();
    }

    /* JADX INFO: renamed from: P1 */
    void mo25231P1(float[] fArr, float[] fArr2);

    /* JADX INFO: renamed from: W */
    default void mo25232W(float[] fArr, float[] fArr2, boolean z10) {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    default int getFormat() {
        return 34;
    }

    /* JADX INFO: renamed from: i */
    Size mo25233i();

    /* JADX INFO: renamed from: t2 */
    Surface mo25234t2(Executor executor, InterfaceC12772a<b> interfaceC12772a);
}
