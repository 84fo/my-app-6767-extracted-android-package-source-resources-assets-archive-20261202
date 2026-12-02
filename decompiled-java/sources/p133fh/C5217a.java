package p133fh;

import androidx.annotation.NonNull;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.roblox.engine.jni.NativeGLInterface;
import p340ok.C9721q;
import p535wk.C12612a;

/* JADX INFO: renamed from: fh.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5217a implements InterfaceC0690f {

    /* JADX INFO: renamed from: a */
    public final String f20699a = "rbx.datamodel";

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NonNull InterfaceC0716s interfaceC0716s) {
        C9721q.m38942b("rbx.datamodel", "onMenuOptionActivated");
        C12612a c12612a = new C12612a(false);
        NativeGLInterface.nativeBroadcastEventWithNamespace(c12612a.f46094a, c12612a.f46095b, c12612a.f46096c);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NonNull InterfaceC0716s interfaceC0716s) {
        C9721q.m38942b("rbx.datamodel", "onMenuOptionClosed");
        C12612a c12612a = new C12612a(true);
        NativeGLInterface.nativeBroadcastEventWithNamespace(c12612a.f46094a, c12612a.f46095b, c12612a.f46096c);
    }
}
