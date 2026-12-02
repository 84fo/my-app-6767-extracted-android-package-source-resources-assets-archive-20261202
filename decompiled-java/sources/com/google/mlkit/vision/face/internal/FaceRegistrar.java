package com.google.mlkit.vision.face.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_face.zzbn;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.List;
import p335of.C9643c;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;

/* JADX INFO: loaded from: classes2.dex */
public class FaceRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return zzbn.zzi(C9643c.m38612c(zze.class).m38629b(C9662r.m38697j(MlKitContext.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.vision.face.internal.zzk
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new zze((MlKitContext) interfaceC9645d.mo38642a(MlKitContext.class));
            }
        }).m38631d(), C9643c.m38612c(zzc.class).m38629b(C9662r.m38697j(zze.class)).m38629b(C9662r.m38697j(ExecutorSelector.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.vision.face.internal.zzl
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new zzc((zze) interfaceC9645d.mo38642a(zze.class), (ExecutorSelector) interfaceC9645d.mo38642a(ExecutorSelector.class));
            }
        }).m38631d());
    }
}
