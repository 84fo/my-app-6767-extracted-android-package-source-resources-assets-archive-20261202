package p457tb;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p291m9.C7930i;
import p291m9.InterfaceC7933j;

/* JADX INFO: renamed from: tb.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11297m0 extends C7930i {

    /* JADX INFO: renamed from: b */
    public final List f41655b;

    public C11297m0(InterfaceC7933j interfaceC7933j) {
        super(interfaceC7933j);
        this.f41655b = new ArrayList();
        this.f29940a.mo32425f("TaskOnStopCallback", this);
    }

    /* JADX INFO: renamed from: l */
    public static C11297m0 m44277l(Activity activity) {
        C11297m0 c11297m0;
        InterfaceC7933j interfaceC7933jM32487c = C7930i.m32487c(activity);
        synchronized (interfaceC7933jM32487c) {
            try {
                c11297m0 = (C11297m0) interfaceC7933jM32487c.mo32424d("TaskOnStopCallback", C11297m0.class);
                if (c11297m0 == null) {
                    c11297m0 = new C11297m0(interfaceC7933jM32487c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c11297m0;
    }

    @Override // p291m9.C7930i
    /* JADX INFO: renamed from: k */
    public final void mo32418k() {
        synchronized (this.f41655b) {
            try {
                Iterator it = this.f41655b.iterator();
                while (it.hasNext()) {
                    InterfaceC11287h0 interfaceC11287h0 = (InterfaceC11287h0) ((WeakReference) it.next()).get();
                    if (interfaceC11287h0 != null) {
                        interfaceC11287h0.zzc();
                    }
                }
                this.f41655b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m44278m(InterfaceC11287h0 interfaceC11287h0) {
        synchronized (this.f41655b) {
            this.f41655b.add(new WeakReference(interfaceC11287h0));
        }
    }
}
