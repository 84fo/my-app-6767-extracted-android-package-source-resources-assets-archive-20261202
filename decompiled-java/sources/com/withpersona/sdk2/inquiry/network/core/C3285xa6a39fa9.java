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

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse_DocumentErrorResponse_DisabledFileTypeError_DetailsJsonAdapter */
/* JADX INFO: loaded from: classes3.dex */
public final class C3285xa6a39fa9 extends AbstractC6234h<GenericFileUploadErrorResponse.DocumentErrorResponse.DisabledFileTypeError.Details> {

    @NotNull
    private final AbstractC6234h<List<String>> listOfStringAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("uploaded_file_type", "enabled_file_types");

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public C3285xa6a39fa9(@NotNull C6249w c6249w) {
        this.stringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), "uploadedFileType");
        this.listOfStringAdapter = c6249w.m27074f(C6227a0.m26931j(List.class, String.class), C7223q0.m30231d(), "enabledFileTypes");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(104);
        sb2.append("GeneratedJsonAdapter(GenericFileUploadErrorResponse.DocumentErrorResponse.DisabledFileTypeError.Details)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GenericFileUploadErrorResponse.DocumentErrorResponse.DisabledFileTypeError.Details fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        String strFromJson = null;
        List<String> listFromJson = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.stringAdapter.fromJson(abstractC6239m);
                if (strFromJson == null) {
                    throw C6898c.m28994x("uploadedFileType", "uploaded_file_type", abstractC6239m);
                }
            } else if (iMo26950I == 1 && (listFromJson = this.listOfStringAdapter.fromJson(abstractC6239m)) == null) {
                throw C6898c.m28994x("enabledFileTypes", "enabled_file_types", abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        if (strFromJson == null) {
            throw C6898c.m28985o("uploadedFileType", "uploaded_file_type", abstractC6239m);
        }
        if (listFromJson != null) {
            return new GenericFileUploadErrorResponse.DocumentErrorResponse.DisabledFileTypeError.Details(strFromJson, listFromJson);
        }
        throw C6898c.m28985o("enabledFileTypes", "enabled_file_types", abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable GenericFileUploadErrorResponse.DocumentErrorResponse.DisabledFileTypeError.Details details) {
        if (details == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("uploaded_file_type");
        this.stringAdapter.toJson(abstractC6246t, details.getUploadedFileType());
        abstractC6246t.mo27014o("enabled_file_types");
        this.listOfStringAdapter.toJson(abstractC6246t, details.getEnabledFileTypes());
        abstractC6246t.mo27011g();
    }
}
