package com.withpersona.sdk2.inquiry.network.core;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.collections.C7223q0;

/* JADX INFO: loaded from: classes3.dex */
public final class ErrorResponse_Error_TransitionFromTerminalStateErrorJsonAdapter extends AbstractC6234h<ErrorResponse.Error.TransitionFromTerminalStateError> {

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a(Title.type, "details");

    public ErrorResponse_Error_TransitionFromTerminalStateErrorJsonAdapter(@NotNull C6249w c6249w) {
        this.nullableStringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), Title.type);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(74);
        sb2.append("GeneratedJsonAdapter(ErrorResponse.Error.TransitionFromTerminalStateError)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public ErrorResponse.Error.TransitionFromTerminalStateError fromJson(@NotNull AbstractC6239m abstractC6239m) {
        abstractC6239m.mo26959b();
        String strFromJson = null;
        String strFromJson2 = null;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.nullableStringAdapter.fromJson(abstractC6239m);
            } else if (iMo26950I == 1) {
                strFromJson2 = this.nullableStringAdapter.fromJson(abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        return new ErrorResponse.Error.TransitionFromTerminalStateError(strFromJson, strFromJson2);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable ErrorResponse.Error.TransitionFromTerminalStateError transitionFromTerminalStateError) {
        if (transitionFromTerminalStateError == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o(Title.type);
        this.nullableStringAdapter.toJson(abstractC6246t, transitionFromTerminalStateError.getTitle());
        abstractC6246t.mo27014o("details");
        this.nullableStringAdapter.toJson(abstractC6246t, transitionFromTerminalStateError.getDetails());
        abstractC6246t.mo27011g();
    }
}
