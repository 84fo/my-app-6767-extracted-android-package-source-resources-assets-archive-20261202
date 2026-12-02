package com.withpersona.sdk2.inquiry.network.core;

import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.util.List;
import mv.AbstractC8416s;
import mv.C8421x;
import mv.InterfaceC8394e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.text.C7299e;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C3305b extends AbstractC8416s {

    /* JADX INFO: renamed from: a */
    @NotNull
    public final Function1<String, Unit> f14325a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3305b(@NotNull Function1<? super String, Unit> function1) {
        this.f14325a = function1;
    }

    @Override // mv.AbstractC8416s
    public void secureConnectEnd(@NotNull InterfaceC8394e interfaceC8394e, @Nullable C8421x c8421x) {
        List<Certificate> listM34563e;
        Certificate certificate;
        if (c8421x == null || (listM34563e = c8421x.m34563e()) == null || (certificate = (Certificate) CollectionsKt.firstOrNull(listM34563e)) == null) {
            return;
        }
        this.f14325a.invoke(C7299e.m30554i(MessageDigest.getInstance("SHA-256").digest(certificate.getEncoded()), null, 1, null));
    }
}
