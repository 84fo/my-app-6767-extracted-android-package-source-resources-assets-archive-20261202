package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.collections.C7223q0;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse_DocumentErrorResponse_FileSizeExceededError_DetailsJsonAdapter */
/* JADX INFO: loaded from: classes3.dex */
public final class C3289xd4867e47 extends AbstractC6234h<GenericFileUploadErrorResponse.DocumentErrorResponse.FileSizeExceededError.Details> {

    @NotNull
    private final AbstractC6234h<Long> nullableLongAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("file_size_limit");

    public C3289xd4867e47(@NotNull C6249w c6249w) {
        this.nullableLongAdapter = c6249w.m27074f(Long.class, C7223q0.m30231d(), "fileSizeLimit");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(104);
        sb2.append("GeneratedJsonAdapter(GenericFileUploadErrorResponse.DocumentErrorResponse.FileSizeExceededError.Details)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GenericFileUploadErrorResponse.DocumentErrorResponse.FileSizeExceededError.Details fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        Long lFromJson = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                lFromJson = this.nullableLongAdapter.fromJson(abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        return new GenericFileUploadErrorResponse.DocumentErrorResponse.FileSizeExceededError.Details(lFromJson);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable GenericFileUploadErrorResponse.DocumentErrorResponse.FileSizeExceededError.Details details) {
        if (details == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("file_size_limit");
        this.nullableLongAdapter.toJson(abstractC6246t, details.getFileSizeLimit());
        abstractC6246t.mo27011g();
    }
}
