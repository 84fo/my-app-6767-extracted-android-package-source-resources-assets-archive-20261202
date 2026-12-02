package p483un;

import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p254ks.InterfaceC7375a;
import p543wt.InterfaceC12702i;
import p628zn.EnumC13875a;

/* JADX INFO: renamed from: un.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C11805e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C11800b0.a> f43228a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11814i0> f43229b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC1021p0> f43230c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<TrackingEventsLogger> f43231d;

    public C11805e(InterfaceC12702i<C11800b0.a> interfaceC12702i, InterfaceC12702i<C11814i0> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        this.f43228a = interfaceC12702i;
        this.f43229b = interfaceC12702i2;
        this.f43230c = interfaceC12702i3;
        this.f43231d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C11805e m45665a(InterfaceC12702i<C11800b0.a> interfaceC12702i, InterfaceC12702i<C11814i0> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        return new C11805e(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C11801c m45666c(C11800b0.a aVar, C11814i0 c11814i0, InterfaceC1021p0 interfaceC1021p0, TrackingEventsLogger trackingEventsLogger, CameraChoices cameraChoices, Camera2PreviewView camera2PreviewView, InterfaceC11809g interfaceC11809g, EnumC13875a enumC13875a, @Nullable InterfaceC7375a interfaceC7375a, boolean z10) {
        return new C11801c(aVar, c11814i0, interfaceC1021p0, trackingEventsLogger, cameraChoices, camera2PreviewView, interfaceC11809g, enumC13875a, interfaceC7375a, z10);
    }

    /* JADX INFO: renamed from: b */
    public C11801c m45667b(CameraChoices cameraChoices, Camera2PreviewView camera2PreviewView, InterfaceC11809g interfaceC11809g, EnumC13875a enumC13875a, @Nullable InterfaceC7375a interfaceC7375a, boolean z10) {
        return m45666c(this.f43228a.get(), this.f43229b.get(), this.f43230c.get(), this.f43231d.get(), cameraChoices, camera2PreviewView, interfaceC11809g, enumC13875a, interfaceC7375a, z10);
    }
}
