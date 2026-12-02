package com.withpersona.sdk2.inquiry.network.core;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.collections.C7223q0;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse_DocumentErrorResponse_GovernmentIdDimensionSizeErrorJsonAdapter */
/* JADX INFO: loaded from: classes3.dex */
public final class C3290x265b83df extends AbstractC6234h<GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError> {

    @NotNull
    private final AbstractC6234h<GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError.Details> detailsAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a(Title.type, "code", "details");

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public C3290x265b83df(@NotNull C6249w c6249w) {
        this.stringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), Title.type);
        this.detailsAdapter = c6249w.m27074f(GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError.Details.class, C7223q0.m30231d(), "details");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(105);
        sb2.append("GeneratedJsonAdapter(GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        String strFromJson = null;
        String strFromJson2 = null;
        GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError.Details detailsFromJson = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.stringAdapter.fromJson(abstractC6239m);
                if (strFromJson == null) {
                    throw C6898c.m28994x(Title.type, Title.type, abstractC6239m);
                }
            } else if (iMo26950I == 1) {
                strFromJson2 = this.stringAdapter.fromJson(abstractC6239m);
                if (strFromJson2 == null) {
                    throw C6898c.m28994x("code", "code", abstractC6239m);
                }
            } else if (iMo26950I == 2 && (detailsFromJson = this.detailsAdapter.fromJson(abstractC6239m)) == null) {
                throw C6898c.m28994x("details", "details", abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        if (strFromJson == null) {
            throw C6898c.m28985o(Title.type, Title.type, abstractC6239m);
        }
        if (strFromJson2 == null) {
            throw C6898c.m28985o("code", "code", abstractC6239m);
        }
        if (detailsFromJson != null) {
            return new GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError(strFromJson, strFromJson2, detailsFromJson);
        }
        throw C6898c.m28985o("details", "details", abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError governmentIdDimensionSizeError) {
        if (governmentIdDimensionSizeError == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o(Title.type);
        this.stringAdapter.toJson(abstractC6246t, governmentIdDimensionSizeError.getTitle());
        abstractC6246t.mo27014o("code");
        this.stringAdapter.toJson(abstractC6246t, governmentIdDimensionSizeError.getCode());
        abstractC6246t.mo27014o("details");
        this.detailsAdapter.toJson(abstractC6246t, governmentIdDimensionSizeError.getDetails());
        abstractC6246t.mo27011g();
    }
}
