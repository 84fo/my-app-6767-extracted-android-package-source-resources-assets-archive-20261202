package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.Arrays;
import java.util.List;
import p009a8.C0108a;
import p044c8.C1514t;
import p220jg.C6882h;
import p335of.C9643c;
import p335of.C9648e0;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;
import p418rf.InterfaceC10712a;
import p418rf.InterfaceC10713b;
import p615z7.InterfaceC13751i;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC13751i m14761a(InterfaceC9645d interfaceC9645d) {
        C1514t.m8230f((Context) interfaceC9645d.mo38642a(Context.class));
        return C1514t.m8228c().m8233g(C0108a.f380g);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC13751i m14762b(InterfaceC9645d interfaceC9645d) {
        C1514t.m8230f((Context) interfaceC9645d.mo38642a(Context.class));
        return C1514t.m8228c().m8233g(C0108a.f381h);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC13751i m14763c(InterfaceC9645d interfaceC9645d) {
        C1514t.m8230f((Context) interfaceC9645d.mo38642a(Context.class));
        return C1514t.m8228c().m8233g(C0108a.f381h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<C9643c<?>> getComponents() {
        return Arrays.asList(C9643c.m38612c(InterfaceC13751i.class).m38635h(LIBRARY_NAME).m38629b(C9662r.m38697j(Context.class)).m38633f(new InterfaceC9651g() { // from class: rf.c
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return TransportRegistrar.m14763c(interfaceC9645d);
            }
        }).m38631d(), C9643c.m38614e(C9648e0.m38653a(InterfaceC10712a.class, InterfaceC13751i.class)).m38629b(C9662r.m38697j(Context.class)).m38633f(new InterfaceC9651g() { // from class: rf.d
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return TransportRegistrar.m14762b(interfaceC9645d);
            }
        }).m38631d(), C9643c.m38614e(C9648e0.m38653a(InterfaceC10713b.class, InterfaceC13751i.class)).m38629b(C9662r.m38697j(Context.class)).m38633f(new InterfaceC9651g() { // from class: rf.e
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return TransportRegistrar.m14761a(interfaceC9645d);
            }
        }).m38631d(), C6882h.m28932b(LIBRARY_NAME, "18.2.0"));
    }
}
