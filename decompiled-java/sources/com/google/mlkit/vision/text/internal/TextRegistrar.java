package com.google.mlkit.vision.text.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import java.util.List;
import p335of.C9643c;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;

/* JADX INFO: loaded from: classes2.dex */
public class TextRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return zzbk.zzi(C9643c.m38612c(zzp.class).m38629b(C9662r.m38697j(MlKitContext.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.vision.text.internal.zzs
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new zzp((MlKitContext) interfaceC9645d.mo38642a(MlKitContext.class));
            }
        }).m38631d(), C9643c.m38612c(zzo.class).m38629b(C9662r.m38697j(zzp.class)).m38629b(C9662r.m38697j(ExecutorSelector.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.vision.text.internal.zzt
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new zzo((zzp) interfaceC9645d.mo38642a(zzp.class), (ExecutorSelector) interfaceC9645d.mo38642a(ExecutorSelector.class));
            }
        }).m38631d());
    }
}
