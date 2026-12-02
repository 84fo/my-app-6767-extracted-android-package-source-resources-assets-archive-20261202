package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.collections.C7223q0;

/* JADX INFO: loaded from: classes3.dex */
public final class InternalErrorInfo_WebRtcIntegrationErrorInfoJsonAdapter extends AbstractC6234h<InternalErrorInfo.WebRtcIntegrationErrorInfo> {

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("message");

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public InternalErrorInfo_WebRtcIntegrationErrorInfoJsonAdapter(@NotNull C6249w c6249w) {
        this.stringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), "message");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(66);
        sb2.append("GeneratedJsonAdapter(InternalErrorInfo.WebRtcIntegrationErrorInfo)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public InternalErrorInfo.WebRtcIntegrationErrorInfo fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        String strFromJson = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0 && (strFromJson = this.stringAdapter.fromJson(abstractC6239m)) == null) {
                throw C6898c.m28994x("message", "message", abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        if (strFromJson != null) {
            return new InternalErrorInfo.WebRtcIntegrationErrorInfo(strFromJson);
        }
        throw C6898c.m28985o("message", "message", abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable InternalErrorInfo.WebRtcIntegrationErrorInfo webRtcIntegrationErrorInfo) {
        if (webRtcIntegrationErrorInfo == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("message");
        this.stringAdapter.toJson(abstractC6246t, webRtcIntegrationErrorInfo.getMessage());
        abstractC6246t.mo27011g();
    }
}
