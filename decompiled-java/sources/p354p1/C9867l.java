package p354p1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.p637lifecycle.InterfaceC0716s;
import p144g0.C5580x2;
import p144g0.InterfaceC5529l;
import p353p0.C9844z;

/* JADX INFO: renamed from: p1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C9867l extends AbstractC9861i {

    /* JADX INFO: renamed from: R */
    public InterfaceC0716s f37130R;

    public C9867l(Context context) {
        super(context);
    }

    @Override // p354p1.AbstractC9861i
    /* JADX INFO: renamed from: K */
    public InterfaceC5529l mo39403K() {
        if (this.f37130R == null) {
            Log.d("CamLifecycleController", "Lifecycle is not set.");
            return null;
        }
        if (this.f37115v == null) {
            Log.d("CamLifecycleController", "CameraProvider is not ready.");
            return null;
        }
        C5580x2 c5580x2M39423j = m39423j();
        if (c5580x2M39423j == null) {
            return null;
        }
        try {
            return this.f37115v.mo39454b(this.f37130R, this.f37094a, c5580x2M39423j);
        } catch (IllegalArgumentException e10) {
            throw new IllegalStateException("The selected camera does not support the enabled use cases. Please disable use case and/or select a different camera. e.g. #setVideoCaptureEnabled(false)", e10);
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: X */
    public void m39445X(InterfaceC0716s interfaceC0716s) {
        C9844z.m39373b();
        this.f37130R = interfaceC0716s;
        m39404L();
    }
}
