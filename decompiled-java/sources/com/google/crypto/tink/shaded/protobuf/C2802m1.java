package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m1 */
/* JADX INFO: loaded from: classes2.dex */
public class C2802m1 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final List<String> f11020a;

    public C2802m1(InterfaceC2819s0 interfaceC2819s0) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f11020a = null;
    }

    /* JADX INFO: renamed from: a */
    public C2768b0 m14340a() {
        return new C2768b0(getMessage());
    }
}
