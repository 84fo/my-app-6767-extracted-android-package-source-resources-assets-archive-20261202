package p483un;

import com.withpersona.sdk2.camera.camera2.Camera2PreviewView;
import org.jetbrains.annotations.Nullable;
import p254ks.InterfaceC7375a;
import p543wt.C12698e;
import p543wt.InterfaceC12702i;
import p628zn.EnumC13875a;

/* JADX INFO: renamed from: un.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C11804d0 implements C11800b0.a {

    /* JADX INFO: renamed from: a */
    public final C11802c0 f43227a;

    public C11804d0(C11802c0 c11802c0) {
        this.f43227a = c11802c0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12702i<C11800b0.a> m45664b(C11802c0 c11802c0) {
        return C12698e.m48403a(new C11804d0(c11802c0));
    }

    @Override // p483un.C11800b0.a
    /* JADX INFO: renamed from: a */
    public C11800b0 mo45639a(CameraChoices cameraChoices, Camera2PreviewView camera2PreviewView, InterfaceC11809g interfaceC11809g, EnumC13875a enumC13875a, @Nullable InterfaceC7375a interfaceC7375a, boolean z10) {
        return this.f43227a.m45663b(cameraChoices, camera2PreviewView, interfaceC11809g, enumC13875a, interfaceC7375a, z10);
    }
}
