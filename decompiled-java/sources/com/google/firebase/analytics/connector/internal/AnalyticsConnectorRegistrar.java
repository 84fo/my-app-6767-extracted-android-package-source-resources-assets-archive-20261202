package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p173hf.C6187e;
import p220jg.C6882h;
import p247kf.C7163b;
import p247kf.InterfaceC7162a;
import p335of.C9643c;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;
import p560xf.InterfaceC12842d;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC7162a lambda$getComponents$0(InterfaceC9645d interfaceC9645d) {
        return C7163b.m29932c((C6187e) interfaceC9645d.mo38642a(C6187e.class), (Context) interfaceC9645d.mo38642a(Context.class), (InterfaceC12842d) interfaceC9645d.mo38642a(InterfaceC12842d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<C9643c<?>> getComponents() {
        return Arrays.asList(C9643c.m38612c(InterfaceC7162a.class).m38629b(C9662r.m38697j(C6187e.class)).m38629b(C9662r.m38697j(Context.class)).m38629b(C9662r.m38697j(InterfaceC12842d.class)).m38633f(new InterfaceC9651g() { // from class: lf.a
            @Override // p335of.InterfaceC9651g
            public final /* synthetic */ Object create(InterfaceC9645d interfaceC9645d) {
                return AnalyticsConnectorRegistrar.lambda$getComponents$0(interfaceC9645d);
            }
        }).m38632e().m38631d(), C6882h.m28932b("fire-analytics", "23.0.0"));
    }
}
