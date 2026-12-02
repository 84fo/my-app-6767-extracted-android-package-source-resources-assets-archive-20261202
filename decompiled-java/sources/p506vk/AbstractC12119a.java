package p506vk;

import android.content.Context;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.platform.util.DeviceUtils;
import p340ok.C9721q;

/* JADX INFO: renamed from: vk.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12119a {

    /* JADX INFO: renamed from: a */
    public Context f44213a;

    /* JADX INFO: renamed from: b */
    public C12120b f44214b;

    /* JADX INFO: renamed from: c */
    public a f44215c;

    /* JADX INFO: renamed from: vk.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f44216a;
    }

    public AbstractC12119a(Context context, a aVar) {
        this.f44213a = context;
        this.f44215c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m46726a(int i10, int i11, int i12, int i13, int i14) {
        C9721q.m38949i("rbx.glview.layout", "doUpdateAppUISizes() vw:" + i10 + " status:" + i11 + " tbh:" + i12 + " bm:" + i13 + " rm:" + i14);
        NativeGLInterface.updateAppUISizes(i10, i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: b */
    public abstract C12120b mo21052b();

    /* JADX INFO: renamed from: c */
    public void m46727c(C12120b c12120b, boolean z10) {
        AbstractC12119a abstractC12119a;
        C12120b c12120b2;
        if (c12120b != null && (z10 || (c12120b2 = this.f44214b) == null || !c12120b2.equals(c12120b))) {
            this.f44214b = c12120b;
            try {
                float screenDensity = DeviceUtils.getScreenDensity(this.f44213a);
                int iM46730f = m46730f(c12120b.f44218a.right, screenDensity);
                int iM46730f2 = m46730f(c12120b.f44223f, screenDensity);
                int i10 = c12120b.f44222e;
                if (i10 > 0) {
                    abstractC12119a = this;
                    abstractC12119a.m46729e(true, 0, iM46730f2, iM46730f, m46730f(i10, screenDensity));
                } else {
                    abstractC12119a = this;
                    abstractC12119a.m46729e(false, 0, iM46730f2, iM46730f, 0);
                }
                if (m46731g()) {
                    return;
                }
                int iM46730f3 = m46730f(c12120b.f44220c, screenDensity);
                int iM46730f4 = m46730f(c12120b.f44224g, screenDensity);
                int iM46730f5 = m46730f(c12120b.f44221d, screenDensity);
                a aVar = abstractC12119a.f44215c;
                abstractC12119a.m46726a(iM46730f, iM46730f4, aVar != null ? aVar.f44216a : 0, iM46730f3, iM46730f5);
            } catch (Exception e10) {
                C9721q.m38945e("rbx.glview.layout", "onGlobalLayout() exception:" + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m46728d(boolean z10) {
        m46727c(mo21052b(), z10);
    }

    /* JADX INFO: renamed from: e */
    public void m46729e(boolean z10, int i10, int i11, int i12, int i13) {
        C9721q.m38949i("rbx.glview.layout", "onUpdateKeyboardSize() v:" + z10 + " x:" + i10 + " y:" + i11 + " w:" + i12 + " h:" + i13);
        NativeGLInterface.updateKeyboardSize(z10, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: f */
    public final int m46730f(int i10, float f10) {
        return (int) (((double) (i10 / f10)) + 0.5d);
    }

    /* JADX INFO: renamed from: g */
    public boolean m46731g() {
        return false;
    }
}
