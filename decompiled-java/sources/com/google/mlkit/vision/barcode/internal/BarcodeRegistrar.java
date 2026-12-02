package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.List;
import p335of.C9643c;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return zzcs.zzh(C9643c.m38612c(zzi.class).m38629b(C9662r.m38697j(MlKitContext.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.vision.barcode.internal.zzc
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new zzi((MlKitContext) interfaceC9645d.mo38642a(MlKitContext.class));
            }
        }).m38631d(), C9643c.m38612c(zzg.class).m38629b(C9662r.m38697j(zzi.class)).m38629b(C9662r.m38697j(ExecutorSelector.class)).m38629b(C9662r.m38697j(MlKitContext.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.vision.barcode.internal.zzd
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new zzg((zzi) interfaceC9645d.mo38642a(zzi.class), (ExecutorSelector) interfaceC9645d.mo38642a(ExecutorSelector.class), (MlKitContext) interfaceC9645d.mo38642a(MlKitContext.class));
            }
        }).m38631d());
    }
}
