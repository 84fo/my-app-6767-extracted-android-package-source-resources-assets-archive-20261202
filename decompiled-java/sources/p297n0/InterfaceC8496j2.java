package p297n0;

import android.view.Surface;
import androidx.camera.core.InterfaceC0298d;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: n0.j2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8496j2 {

    /* JADX INFO: renamed from: n0.j2$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo25052a(InterfaceC8496j2 interfaceC8496j2);
    }

    /* JADX INFO: renamed from: b */
    InterfaceC0298d mo1454b();

    /* JADX INFO: renamed from: c */
    int mo1455c();

    void close();

    /* JADX INFO: renamed from: d */
    void mo1456d();

    /* JADX INFO: renamed from: e */
    int mo1457e();

    /* JADX INFO: renamed from: f */
    void mo1458f(a aVar, Executor executor);

    /* JADX INFO: renamed from: g */
    InterfaceC0298d mo1459g();

    int getHeight();

    Surface getSurface();

    int getWidth();
}
