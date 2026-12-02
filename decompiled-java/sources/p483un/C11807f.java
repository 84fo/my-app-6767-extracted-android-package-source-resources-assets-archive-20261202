package p483un;

import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import org.jetbrains.annotations.Nullable;
import p254ks.InterfaceC7375a;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;
import p628zn.EnumC13875a;

/* JADX INFO: renamed from: un.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C11807f implements C11801c.a {

    /* JADX INFO: renamed from: a */
    public final C11805e f43232a;

    public C11807f(C11805e c11805e) {
        this.f43232a = c11805e;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C11801c.a> m45670b(C11805e c11805e) {
        return C12698e.m48403a(new C11807f(c11805e));
    }

    @Override // p483un.C11801c.a
    /* JADX INFO: renamed from: a */
    public C11801c mo45656a(CameraChoices cameraChoices, Camera2PreviewView camera2PreviewView, InterfaceC11809g interfaceC11809g, EnumC13875a enumC13875a, @Nullable InterfaceC7375a interfaceC7375a, boolean z10) {
        return this.f43232a.m45667b(cameraChoices, camera2PreviewView, interfaceC11809g, enumC13875a, interfaceC7375a, z10);
    }
}
