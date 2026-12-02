package com.google.firebase.installations;

import androidx.annotation.Keep;
import bg.C1234g;
import bg.InterfaceC1235h;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p173hf.C6187e;
import p220jg.C6882h;
import p293mf.InterfaceC8055a;
import p293mf.InterfaceC8056b;
import p335of.C9643c;
import p335of.C9648e0;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;
import p591yf.C13251h;
import p591yf.InterfaceC13252i;
import pf.C10045y;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC1235h m14767a(InterfaceC9645d interfaceC9645d) {
        return new C1234g((C6187e) interfaceC9645d.mo38642a(C6187e.class), interfaceC9645d.mo38645d(InterfaceC13252i.class), (ExecutorService) interfaceC9645d.mo38647f(C9648e0.m38653a(InterfaceC8055a.class, ExecutorService.class)), C10045y.m40102a((Executor) interfaceC9645d.mo38647f(C9648e0.m38653a(InterfaceC8056b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C9643c<?>> getComponents() {
        return Arrays.asList(C9643c.m38612c(InterfaceC1235h.class).m38635h(LIBRARY_NAME).m38629b(C9662r.m38697j(C6187e.class)).m38629b(C9662r.m38695h(InterfaceC13252i.class)).m38629b(C9662r.m38698k(C9648e0.m38653a(InterfaceC8055a.class, ExecutorService.class))).m38629b(C9662r.m38698k(C9648e0.m38653a(InterfaceC8056b.class, Executor.class))).m38633f(new InterfaceC9651g() { // from class: bg.j
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return FirebaseInstallationsRegistrar.m14767a(interfaceC9645d);
            }
        }).m38631d(), C13251h.m50668a(), C6882h.m28932b(LIBRARY_NAME, "19.0.1"));
    }
}
