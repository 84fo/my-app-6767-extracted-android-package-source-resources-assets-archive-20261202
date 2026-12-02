package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6227a0;
import hn.C6249w;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.collections.C7223q0;

/* JADX INFO: loaded from: classes3.dex */
public final class GenericFileUploadErrorResponseJsonAdapter extends AbstractC6234h<GenericFileUploadErrorResponse> {

    @NotNull
    private final AbstractC6234h<List<GenericFileUploadErrorResponse.DocumentErrorResponse>> listOfDocumentErrorResponseAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("errors");

    public GenericFileUploadErrorResponseJsonAdapter(@NotNull C6249w c6249w) {
        this.listOfDocumentErrorResponseAdapter = c6249w.m27074f(C6227a0.m26931j(List.class, GenericFileUploadErrorResponse.DocumentErrorResponse.class), C7223q0.m30231d(), "errors");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(52);
        sb2.append("GeneratedJsonAdapter(GenericFileUploadErrorResponse)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GenericFileUploadErrorResponse fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        List<GenericFileUploadErrorResponse.DocumentErrorResponse> listFromJson = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0 && (listFromJson = this.listOfDocumentErrorResponseAdapter.fromJson(abstractC6239m)) == null) {
                throw C6898c.m28994x("errors", "errors", abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        if (listFromJson != null) {
            return new GenericFileUploadErrorResponse(listFromJson);
        }
        throw C6898c.m28985o("errors", "errors", abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable GenericFileUploadErrorResponse genericFileUploadErrorResponse) {
        if (genericFileUploadErrorResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("errors");
        this.listOfDocumentErrorResponseAdapter.toJson(abstractC6246t, genericFileUploadErrorResponse.getErrors());
        abstractC6246t.mo27011g();
    }
}
