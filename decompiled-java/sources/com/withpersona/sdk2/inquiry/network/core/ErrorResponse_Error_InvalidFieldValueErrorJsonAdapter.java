package com.withpersona.sdk2.inquiry.network.core;

import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6227a0;
import hn.C6249w;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.collections.C7223q0;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorResponse_Error_InvalidFieldValueErrorJsonAdapter extends AbstractC6234h<ErrorResponse.Error.InvalidFieldValueError> {

    @NotNull
    private final AbstractC6234h<Map<String, UiComponentError>> nullableMapOfStringUiComponentErrorAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a(Title.type, "details");

    public ErrorResponse_Error_InvalidFieldValueErrorJsonAdapter(@NotNull C6249w c6249w) {
        this.nullableStringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), Title.type);
        this.nullableMapOfStringUiComponentErrorAdapter = c6249w.m27074f(C6227a0.m26931j(Map.class, String.class, UiComponentError.class), C7223q0.m30231d(), "details");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("GeneratedJsonAdapter(ErrorResponse.Error.InvalidFieldValueError)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public ErrorResponse.Error.InvalidFieldValueError fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        String strFromJson = null;
        Map<String, UiComponentError> mapFromJson = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.nullableStringAdapter.fromJson(abstractC6239m);
            } else if (iMo26950I == 1) {
                mapFromJson = this.nullableMapOfStringUiComponentErrorAdapter.fromJson(abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        return new ErrorResponse.Error.InvalidFieldValueError(strFromJson, mapFromJson);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable ErrorResponse.Error.InvalidFieldValueError invalidFieldValueError) {
        if (invalidFieldValueError == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o(Title.type);
        this.nullableStringAdapter.toJson(abstractC6246t, invalidFieldValueError.getTitle());
        abstractC6246t.mo27014o("details");
        this.nullableMapOfStringUiComponentErrorAdapter.toJson(abstractC6246t, invalidFieldValueError.getDetails());
        abstractC6246t.mo27011g();
    }
}
