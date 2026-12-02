package com.withpersona.sdk2.inquiry.network.core;

import com.google.mlkit.common.MlKitException;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse_DocumentErrorResponse_MalformedImageError_DetailsJsonAdapter */
/* JADX INFO: loaded from: classes3.dex */
public final class C3295x1e110557 extends AbstractC6234h<GenericFileUploadErrorResponse.DocumentErrorResponse.MalformedImageError.Details> {

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a(new String[0]);

    public C3295x1e110557(@NotNull C6249w c6249w) {
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(MlKitException.MODEL_HASH_MISMATCH);
        sb2.append("GeneratedJsonAdapter(GenericFileUploadErrorResponse.DocumentErrorResponse.MalformedImageError.Details)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GenericFileUploadErrorResponse.DocumentErrorResponse.MalformedImageError.Details fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        while (abstractC6239m.mo26963f()) {
            if (abstractC6239m.mo26950I(this.options) == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            }
        }
        abstractC6239m.mo26961d();
        return new GenericFileUploadErrorResponse.DocumentErrorResponse.MalformedImageError.Details();
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable GenericFileUploadErrorResponse.DocumentErrorResponse.MalformedImageError.Details details) {
        if (details == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27011g();
    }
}
