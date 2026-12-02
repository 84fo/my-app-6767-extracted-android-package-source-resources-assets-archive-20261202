package com.google.firebase.messaging;

import androidx.annotation.Keep;
import bg.InterfaceC1235h;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p173hf.C6187e;
import p220jg.C6882h;
import p220jg.InterfaceC6883i;
import p335of.C9643c;
import p335of.C9648e0;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;
import p418rf.InterfaceC10713b;
import p560xf.InterfaceC12842d;
import p591yf.InterfaceC13253j;
import p615z7.InterfaceC13751i;
import p621zf.InterfaceC13850a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ FirebaseMessaging m14802a(C9648e0 c9648e0, InterfaceC9645d interfaceC9645d) {
        return new FirebaseMessaging((C6187e) interfaceC9645d.mo38642a(C6187e.class), (InterfaceC13850a) interfaceC9645d.mo38642a(InterfaceC13850a.class), interfaceC9645d.mo38645d(InterfaceC6883i.class), interfaceC9645d.mo38645d(InterfaceC13253j.class), (InterfaceC1235h) interfaceC9645d.mo38642a(InterfaceC1235h.class), interfaceC9645d.mo38648g(c9648e0), (InterfaceC12842d) interfaceC9645d.mo38642a(InterfaceC12842d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C9643c<?>> getComponents() {
        final C9648e0 c9648e0M38653a = C9648e0.m38653a(InterfaceC10713b.class, InterfaceC13751i.class);
        return Arrays.asList(C9643c.m38612c(FirebaseMessaging.class).m38635h(LIBRARY_NAME).m38629b(C9662r.m38697j(C6187e.class)).m38629b(C9662r.m38694g(InterfaceC13850a.class)).m38629b(C9662r.m38695h(InterfaceC6883i.class)).m38629b(C9662r.m38695h(InterfaceC13253j.class)).m38629b(C9662r.m38697j(InterfaceC1235h.class)).m38629b(C9662r.m38696i(c9648e0M38653a)).m38629b(C9662r.m38697j(InterfaceC12842d.class)).m38633f(new InterfaceC9651g() { // from class: com.google.firebase.messaging.z
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return FirebaseMessagingRegistrar.m14802a(c9648e0M38653a, interfaceC9645d);
            }
        }).m38630c().m38631d(), C6882h.m28932b(LIBRARY_NAME, "25.0.1"));
    }
}
