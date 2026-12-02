package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.collections.C7223q0;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse_DocumentErrorResponse_GovernmentIdDimensionSizeError_DetailsJsonAdapter */
/* JADX INFO: loaded from: classes3.dex */
public final class C3291xa14fbf1c extends AbstractC6234h<GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError.Details> {

    @NotNull
    private final AbstractC6234h<Integer> intAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("min_dimension_size", "max_dimension_size");

    public C3291xa14fbf1c(@NotNull C6249w c6249w) {
        this.intAdapter = c6249w.m27074f(Integer.TYPE, C7223q0.m30231d(), "minDimensionSize");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(113);
        sb2.append("GeneratedJsonAdapter(GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError.Details)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError.Details fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                numFromJson = this.intAdapter.fromJson(abstractC6239m);
                if (numFromJson == null) {
                    throw C6898c.m28994x("minDimensionSize", "min_dimension_size", abstractC6239m);
                }
            } else if (iMo26950I == 1 && (numFromJson2 = this.intAdapter.fromJson(abstractC6239m)) == null) {
                throw C6898c.m28994x("maxDimensionSize", "max_dimension_size", abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        if (numFromJson == null) {
            throw C6898c.m28985o("minDimensionSize", "min_dimension_size", abstractC6239m);
        }
        int iIntValue = numFromJson.intValue();
        if (numFromJson2 != null) {
            return new GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError.Details(iIntValue, numFromJson2.intValue());
        }
        throw C6898c.m28985o("maxDimensionSize", "max_dimension_size", abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError.Details details) {
        if (details == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("min_dimension_size");
        this.intAdapter.toJson(abstractC6246t, Integer.valueOf(details.getMinDimensionSize()));
        abstractC6246t.mo27014o("max_dimension_size");
        this.intAdapter.toJson(abstractC6246t, Integer.valueOf(details.getMaxDimensionSize()));
        abstractC6246t.mo27011g();
    }
}
