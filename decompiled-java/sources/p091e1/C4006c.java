package p091e1;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.Image;
import android.util.Size;
import androidx.camera.core.InterfaceC0298d;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.interfaces.Detector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p144g0.C5555r1;
import p144g0.C5566u0;
import p329o9.C9177s;
import p353p0.C9819a0;
import p448t1.C11165a;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: e1.c */
/* JADX INFO: loaded from: classes.dex */
public class C4006c implements C5566u0.a {

    /* JADX INFO: renamed from: g */
    public static final Size f16912g = new Size(480, 360);

    /* JADX INFO: renamed from: a */
    public final List<Detector<?>> f16913a;

    /* JADX INFO: renamed from: b */
    public final int f16914b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12772a<a> f16915c;

    /* JADX INFO: renamed from: d */
    public final C11165a f16916d;

    /* JADX INFO: renamed from: e */
    public final Executor f16917e;

    /* JADX INFO: renamed from: f */
    public Matrix f16918f;

    /* JADX INFO: renamed from: e1.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Map<Detector<?>, Object> f16919a;

        /* JADX INFO: renamed from: b */
        public final Map<Detector<?>, Throwable> f16920b;

        /* JADX INFO: renamed from: c */
        public final long f16921c;

        public a(Map<Detector<?>, Object> map, long j10, Map<Detector<?>, Throwable> map2) {
            this.f16919a = map;
            this.f16920b = map2;
            this.f16921c = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m20267a(Detector<?> detector) {
            C9177s.m37497b(this.f16919a.containsKey(detector) || this.f16920b.containsKey(detector), "The detector does not exist");
        }

        /* JADX INFO: renamed from: b */
        public Throwable m20268b(Detector<?> detector) {
            m20267a(detector);
            return this.f16920b.get(detector);
        }

        /* JADX INFO: renamed from: c */
        public <T> T m20269c(Detector<T> detector) {
            m20267a(detector);
            return (T) this.f16919a.get(detector);
        }
    }

    public C4006c(List<Detector<?>> list, int i10, Executor executor, InterfaceC12772a<a> interfaceC12772a) {
        if (i10 != 0) {
            Iterator<Detector<?>> it = list.iterator();
            while (it.hasNext()) {
                C9177s.m37497b(it.next().getDetectorType() != 7, "Segmentation only works with COORDINATE_SYSTEM_ORIGINAL");
            }
        }
        this.f16913a = new ArrayList(list);
        this.f16914b = i10;
        this.f16915c = interfaceC12772a;
        this.f16917e = executor;
        C11165a c11165a = new C11165a();
        this.f16916d = c11165a;
        c11165a.m43960a(true);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m20259a(C4006c c4006c, Map map, Detector detector, Map map2, InterfaceC0298d interfaceC0298d, int i10, Matrix matrix, Task task) {
        c4006c.getClass();
        if (task.mo12268l()) {
            map.put(detector, new CancellationException("The task is canceled."));
        } else if (task.isSuccessful()) {
            map2.put(detector, task.getResult());
        } else {
            map.put(detector, task.getException());
        }
        c4006c.m20264f(interfaceC0298d, i10 + 1, matrix, map2, map);
    }

    @Override // p144g0.C5566u0.a
    /* JADX INFO: renamed from: c */
    public final Size mo20261c() {
        Size size = f16912g;
        Iterator<Detector<?>> it = this.f16913a.iterator();
        while (it.hasNext()) {
            Size sizeM20265g = m20265g(it.next().getDetectorType());
            if (sizeM20265g.getHeight() * sizeM20265g.getWidth() > size.getWidth() * size.getHeight()) {
                size = sizeM20265g;
            }
        }
        return size;
    }

    @Override // p144g0.C5566u0.a
    /* JADX INFO: renamed from: d */
    public final int mo20262d() {
        return this.f16914b;
    }

    @Override // p144g0.C5566u0.a
    /* JADX INFO: renamed from: e */
    public final void mo20263e(Matrix matrix) {
        if (matrix == null) {
            this.f16918f = null;
        } else {
            this.f16918f = new Matrix(matrix);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m20264f(final InterfaceC0298d interfaceC0298d, final int i10, final Matrix matrix, final Map<Detector<?>, Object> map, final Map<Detector<?>, Throwable> map2) {
        Image imageMo1440q = interfaceC0298d.mo1440q();
        if (imageMo1440q == null) {
            C5555r1.m25291c("MlKitAnalyzer", "Image is null.");
            interfaceC0298d.close();
            return;
        }
        if (i10 > this.f16913a.size() - 1) {
            interfaceC0298d.close();
            this.f16917e.execute(new Runnable() { // from class: e1.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16901a.f16915c.accept(new C4006c.a(map, interfaceC0298d.mo1438L2().getTimestamp(), map2));
                }
            });
            return;
        }
        final Detector<?> detector = this.f16913a.get(i10);
        try {
            detector.process(imageMo1440q, interfaceC0298d.mo1438L2().mo25170d(), matrix).mo12259c(this.f16917e, new OnCompleteListener() { // from class: e1.b
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    C4006c.m20259a(this.f16905a, map2, detector, map, interfaceC0298d, i10, matrix, task);
                }
            });
        } catch (Exception e10) {
            map2.put(detector, new RuntimeException("Failed to process the image.", e10));
            m20264f(interfaceC0298d, i10 + 1, matrix, map, map2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final Size m20265g(int i10) {
        return (i10 == 1 || i10 == 4) ? new Size(1280, 720) : f16912g;
    }

    @Override // p144g0.C5566u0.a
    /* JADX INFO: renamed from: j */
    public final void mo20266j(InterfaceC0298d interfaceC0298d) {
        Matrix matrix = new Matrix();
        int i10 = this.f16914b;
        if (i10 != 0) {
            Matrix matrix2 = this.f16918f;
            if (i10 != 2 && matrix2 == null) {
                C5555r1.m25289a("MlKitAnalyzer", "Sensor-to-target transformation is null.");
                interfaceC0298d.close();
                return;
            }
            Matrix matrix3 = new Matrix(interfaceC0298d.mo1438L2().mo25171e());
            RectF rectF = new RectF(0.0f, 0.0f, interfaceC0298d.getWidth(), interfaceC0298d.getHeight());
            matrix3.postConcat(C9819a0.m39241d(rectF, C9819a0.m39253p(rectF, interfaceC0298d.mo1438L2().mo25170d()), interfaceC0298d.mo1438L2().mo25170d()));
            matrix3.invert(matrix);
            if (this.f16914b != 2) {
                matrix.postConcat(matrix2);
            }
        }
        m20264f(interfaceC0298d, 0, matrix, new HashMap(), new HashMap());
    }
}
