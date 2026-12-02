package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.collections.C7223q0;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse_DocumentErrorResponse_PageLimitExceededError_DetailsJsonAdapter */
/* JADX INFO: loaded from: classes3.dex */
public final class C3299xba91eb00 extends AbstractC6234h<GenericFileUploadErrorResponse.DocumentErrorResponse.PageLimitExceededError.Details> {

    @NotNull
    private final AbstractC6234h<Integer> intAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("page_limit");

    public C3299xba91eb00(@NotNull C6249w c6249w) {
        this.intAdapter = c6249w.m27074f(Integer.TYPE, C7223q0.m30231d(), "pageLimit");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(105);
        sb2.append("GeneratedJsonAdapter(GenericFileUploadErrorResponse.DocumentErrorResponse.PageLimitExceededError.Details)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GenericFileUploadErrorResponse.DocumentErrorResponse.PageLimitExceededError.Details fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        Integer numFromJson = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0 && (numFromJson = this.intAdapter.fromJson(abstractC6239m)) == null) {
                throw C6898c.m28994x("pageLimit", "page_limit", abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        if (numFromJson != null) {
            return new GenericFileUploadErrorResponse.DocumentErrorResponse.PageLimitExceededError.Details(numFromJson.intValue());
        }
        throw C6898c.m28985o("pageLimit", "page_limit", abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable GenericFileUploadErrorResponse.DocumentErrorResponse.PageLimitExceededError.Details details) {
        if (details == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("page_limit");
        this.intAdapter.toJson(abstractC6246t, Integer.valueOf(details.getPageLimit()));
        abstractC6246t.mo27011g();
    }
}
