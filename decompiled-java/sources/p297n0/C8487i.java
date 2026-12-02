package p297n0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: n0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C8487i extends AbstractC8483h1 {

    /* JADX INFO: renamed from: a */
    public final Executor f32442a;

    /* JADX INFO: renamed from: b */
    public final Handler f32443b;

    public C8487i(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f32442a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f32443b = handler;
    }

    @Override // p297n0.AbstractC8483h1
    /* JADX INFO: renamed from: b */
    public Executor mo34855b() {
        return this.f32442a;
    }

    @Override // p297n0.AbstractC8483h1
    /* JADX INFO: renamed from: c */
    public Handler mo34856c() {
        return this.f32443b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8483h1) {
            AbstractC8483h1 abstractC8483h1 = (AbstractC8483h1) obj;
            if (this.f32442a.equals(abstractC8483h1.mo34855b()) && this.f32443b.equals(abstractC8483h1.mo34856c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f32442a.hashCode() ^ 1000003) * 1000003) ^ this.f32443b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f32442a + ", schedulerHandler=" + this.f32443b + "}";
    }
}
