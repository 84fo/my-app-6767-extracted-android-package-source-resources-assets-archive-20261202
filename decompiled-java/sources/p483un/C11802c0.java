package p483un;

import android.content.Context;
import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import er.C4468c;
import org.jetbrains.annotations.Nullable;
import p083dr.C3888c;
import p254ks.InterfaceC7375a;
import p543wt.InterfaceC12702i;
import p599yn.InterfaceC13301a;
import p628zn.EnumC13875a;
import p631zq.C13909a;
import to.C11430e;

/* JADX INFO: renamed from: un.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C11802c0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f43218a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC13301a> f43219b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C4468c> f43220c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C11814i0> f43221d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<C13909a> f43222e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12702i<TrackingEventsLogger> f43223f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC12702i<C3888c> f43224g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC12702i<C11430e> f43225h;

    public C11802c0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC13301a> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3, InterfaceC12702i<C11814i0> interfaceC12702i4, InterfaceC12702i<C13909a> interfaceC12702i5, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i6, InterfaceC12702i<C3888c> interfaceC12702i7, InterfaceC12702i<C11430e> interfaceC12702i8) {
        this.f43218a = interfaceC12702i;
        this.f43219b = interfaceC12702i2;
        this.f43220c = interfaceC12702i3;
        this.f43221d = interfaceC12702i4;
        this.f43222e = interfaceC12702i5;
        this.f43223f = interfaceC12702i6;
        this.f43224g = interfaceC12702i7;
        this.f43225h = interfaceC12702i8;
    }

    /* JADX INFO: renamed from: a */
    public static C11802c0 m45661a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<InterfaceC13301a> interfaceC12702i2, InterfaceC12702i<C4468c> interfaceC12702i3, InterfaceC12702i<C11814i0> interfaceC12702i4, InterfaceC12702i<C13909a> interfaceC12702i5, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i6, InterfaceC12702i<C3888c> interfaceC12702i7, InterfaceC12702i<C11430e> interfaceC12702i8) {
        return new C11802c0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7, interfaceC12702i8);
    }

    /* JADX INFO: renamed from: c */
    public static C11800b0 m45662c(Context context, InterfaceC13301a interfaceC13301a, C4468c c4468c, C11814i0 c11814i0, C13909a c13909a, TrackingEventsLogger trackingEventsLogger, C3888c c3888c, C11430e c11430e, CameraChoices cameraChoices, Camera2PreviewView camera2PreviewView, InterfaceC11809g interfaceC11809g, EnumC13875a enumC13875a, @Nullable InterfaceC7375a interfaceC7375a, boolean z10) {
        return new C11800b0(context, interfaceC13301a, c4468c, c11814i0, c13909a, trackingEventsLogger, c3888c, c11430e, cameraChoices, camera2PreviewView, interfaceC11809g, enumC13875a, interfaceC7375a, z10);
    }

    /* JADX INFO: renamed from: b */
    public C11800b0 m45663b(CameraChoices cameraChoices, Camera2PreviewView camera2PreviewView, InterfaceC11809g interfaceC11809g, EnumC13875a enumC13875a, @Nullable InterfaceC7375a interfaceC7375a, boolean z10) {
        return m45662c(this.f43218a.get(), this.f43219b.get(), this.f43220c.get(), this.f43221d.get(), this.f43222e.get(), this.f43223f.get(), this.f43224g.get(), this.f43225h.get(), cameraChoices, camera2PreviewView, interfaceC11809g, enumC13875a, interfaceC7375a, z10);
    }
}
