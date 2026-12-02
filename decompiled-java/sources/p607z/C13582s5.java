package p607z;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p001a0.C0005b;
import p001a0.C0009d;

/* JADX INFO: renamed from: z.s5 */
/* JADX INFO: loaded from: classes.dex */
public final class C13582s5 extends InterfaceC13497h5.c {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC13497h5.c> f49483a;

    public C13582s5(List<InterfaceC13497h5.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f49483a = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: renamed from: x */
    public static InterfaceC13497h5.c m51613x(InterfaceC13497h5.c... cVarArr) {
        return new C13582s5(Arrays.asList(cVarArr));
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: p */
    public void mo51430p(InterfaceC13497h5 interfaceC13497h5) {
        Iterator<InterfaceC13497h5.c> it = this.f49483a.iterator();
        while (it.hasNext()) {
            it.next().mo51430p(interfaceC13497h5);
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: q */
    public void mo51431q(InterfaceC13497h5 interfaceC13497h5) {
        Iterator<InterfaceC13497h5.c> it = this.f49483a.iterator();
        while (it.hasNext()) {
            it.next().mo51431q(interfaceC13497h5);
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: r */
    public void mo51432r(InterfaceC13497h5 interfaceC13497h5) {
        Iterator<InterfaceC13497h5.c> it = this.f49483a.iterator();
        while (it.hasNext()) {
            it.next().mo51432r(interfaceC13497h5);
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: s */
    public void mo51433s(InterfaceC13497h5 interfaceC13497h5) {
        Iterator<InterfaceC13497h5.c> it = this.f49483a.iterator();
        while (it.hasNext()) {
            it.next().mo51433s(interfaceC13497h5);
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: t */
    public void mo51434t(InterfaceC13497h5 interfaceC13497h5) {
        Iterator<InterfaceC13497h5.c> it = this.f49483a.iterator();
        while (it.hasNext()) {
            it.next().mo51434t(interfaceC13497h5);
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: u */
    public void mo51435u(InterfaceC13497h5 interfaceC13497h5) {
        Iterator<InterfaceC13497h5.c> it = this.f49483a.iterator();
        while (it.hasNext()) {
            it.next().mo51435u(interfaceC13497h5);
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: v */
    public void mo51436v(InterfaceC13497h5 interfaceC13497h5) {
        Iterator<InterfaceC13497h5.c> it = this.f49483a.iterator();
        while (it.hasNext()) {
            it.next().mo51436v(interfaceC13497h5);
        }
    }

    @Override // p607z.InterfaceC13497h5.c
    /* JADX INFO: renamed from: w */
    public void mo51437w(InterfaceC13497h5 interfaceC13497h5, Surface surface) {
        Iterator<InterfaceC13497h5.c> it = this.f49483a.iterator();
        while (it.hasNext()) {
            it.next().mo51437w(interfaceC13497h5, surface);
        }
    }

    /* JADX INFO: renamed from: z.s5$a */
    public static class a extends InterfaceC13497h5.c {

        /* JADX INFO: renamed from: a */
        public final CameraCaptureSession.StateCallback f49484a;

        public a(CameraCaptureSession.StateCallback stateCallback) {
            this.f49484a = stateCallback;
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: p */
        public void mo51430p(InterfaceC13497h5 interfaceC13497h5) {
            this.f49484a.onActive(interfaceC13497h5.mo51424n().m39d());
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: q */
        public void mo51431q(InterfaceC13497h5 interfaceC13497h5) {
            C0009d.m21a(this.f49484a, interfaceC13497h5.mo51424n().m39d());
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: r */
        public void mo51432r(InterfaceC13497h5 interfaceC13497h5) {
            this.f49484a.onClosed(interfaceC13497h5.mo51424n().m39d());
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: s */
        public void mo51433s(InterfaceC13497h5 interfaceC13497h5) {
            this.f49484a.onConfigureFailed(interfaceC13497h5.mo51424n().m39d());
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: t */
        public void mo51434t(InterfaceC13497h5 interfaceC13497h5) {
            this.f49484a.onConfigured(interfaceC13497h5.mo51424n().m39d());
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: u */
        public void mo51435u(InterfaceC13497h5 interfaceC13497h5) {
            this.f49484a.onReady(interfaceC13497h5.mo51424n().m39d());
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: v */
        public void mo51436v(InterfaceC13497h5 interfaceC13497h5) {
        }

        @Override // p607z.InterfaceC13497h5.c
        /* JADX INFO: renamed from: w */
        public void mo51437w(InterfaceC13497h5 interfaceC13497h5, Surface surface) {
            C0005b.m5a(this.f49484a, interfaceC13497h5.mo51424n().m39d(), surface);
        }

        public a(List<CameraCaptureSession.StateCallback> list) {
            this(C13600v2.m51736a(list));
        }
    }
}
