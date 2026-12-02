package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_common.zzp;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p335of.C9643c;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;

/* JADX INFO: loaded from: classes2.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return zzp.zzi(C9643c.m38612c(MultiFlavorDetectorCreator.class).m38629b(C9662r.m38700m(MultiFlavorDetectorCreator.Registration.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.vision.common.internal.zzf
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new MultiFlavorDetectorCreator(interfaceC9645d.m38644c(MultiFlavorDetectorCreator.Registration.class));
            }
        }).m38631d());
    }
}
