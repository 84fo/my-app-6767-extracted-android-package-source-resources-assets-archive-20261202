package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6227a0;
import hn.C6249w;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.collections.C7223q0;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorResponseJsonAdapter extends AbstractC6234h<ErrorResponse> {

    @NotNull
    private final AbstractC6234h<List<ErrorResponse.Error>> nullableListOfErrorAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("errors");

    public ErrorResponseJsonAdapter(@NotNull C6249w c6249w) {
        this.nullableListOfErrorAdapter = c6249w.m27074f(C6227a0.m26931j(List.class, ErrorResponse.Error.class), C7223q0.m30231d(), "errors");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append("GeneratedJsonAdapter(ErrorResponse)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public ErrorResponse fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        List<ErrorResponse.Error> listFromJson = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                listFromJson = this.nullableListOfErrorAdapter.fromJson(abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        return new ErrorResponse(listFromJson);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable ErrorResponse errorResponse) {
        if (errorResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("errors");
        this.nullableListOfErrorAdapter.toJson(abstractC6246t, errorResponse.getErrors());
        abstractC6246t.mo27011g();
    }
}
