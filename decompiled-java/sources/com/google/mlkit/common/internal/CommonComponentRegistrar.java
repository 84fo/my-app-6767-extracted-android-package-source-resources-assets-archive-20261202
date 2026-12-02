package com.google.mlkit.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.common.sdkinternal.Cleaner;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.MlKitThreadPool;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import java.util.List;
import p335of.C9643c;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;

/* JADX INFO: loaded from: classes2.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int zza = 0;

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return zzaf.zzi(SharedPrefManager.COMPONENT, C9643c.m38612c(ModelFileHelper.class).m38629b(C9662r.m38697j(MlKitContext.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.common.internal.zza
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new ModelFileHelper((MlKitContext) interfaceC9645d.mo38642a(MlKitContext.class));
            }
        }).m38631d(), C9643c.m38612c(MlKitThreadPool.class).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.common.internal.zzb
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new MlKitThreadPool();
            }
        }).m38631d(), C9643c.m38612c(RemoteModelManager.class).m38629b(C9662r.m38700m(RemoteModelManager.RemoteModelManagerRegistration.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.common.internal.zzc
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new RemoteModelManager(interfaceC9645d.m38644c(RemoteModelManager.RemoteModelManagerRegistration.class));
            }
        }).m38631d(), C9643c.m38612c(ExecutorSelector.class).m38629b(C9662r.m38699l(MlKitThreadPool.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.common.internal.zzd
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new ExecutorSelector(interfaceC9645d.mo38645d(MlKitThreadPool.class));
            }
        }).m38631d(), C9643c.m38612c(Cleaner.class).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.common.internal.zze
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return Cleaner.create();
            }
        }).m38631d(), C9643c.m38612c(CloseGuard.Factory.class).m38629b(C9662r.m38697j(Cleaner.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.common.internal.zzf
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new CloseGuard.Factory((Cleaner) interfaceC9645d.mo38642a(Cleaner.class));
            }
        }).m38631d(), C9643c.m38612c(com.google.mlkit.common.internal.model.zzg.class).m38629b(C9662r.m38697j(MlKitContext.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.common.internal.zzg
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new com.google.mlkit.common.internal.model.zzg((MlKitContext) interfaceC9645d.mo38642a(MlKitContext.class));
            }
        }).m38631d(), C9643c.m38617m(RemoteModelManager.RemoteModelManagerRegistration.class).m38629b(C9662r.m38699l(com.google.mlkit.common.internal.model.zzg.class)).m38633f(new InterfaceC9651g() { // from class: com.google.mlkit.common.internal.zzh
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return new RemoteModelManager.RemoteModelManagerRegistration(CustomRemoteModel.class, interfaceC9645d.mo38645d(com.google.mlkit.common.internal.model.zzg.class));
            }
        }).m38631d());
    }
}
