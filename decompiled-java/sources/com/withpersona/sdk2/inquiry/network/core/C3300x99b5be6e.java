package com.withpersona.sdk2.inquiry.network.core;

import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.collections.C7223q0;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse_DocumentErrorResponse_UnknownErrorJsonAdapter */
/* JADX INFO: loaded from: classes3.dex */
public final class C3300x99b5be6e extends AbstractC6234h<GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError> {

    @Nullable
    private volatile Constructor<GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError> constructorRef;

    @NotNull
    private final AbstractC6234h<ErrorDetails> nullableErrorDetailsAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a(Title.type, "code", "details");

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public C3300x99b5be6e(@NotNull C6249w c6249w) {
        this.stringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), Title.type);
        this.nullableStringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), "code");
        this.nullableErrorDetailsAdapter = c6249w.m27074f(ErrorDetails.class, C7223q0.m30231d(), "details");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(87);
        sb2.append("GeneratedJsonAdapter(GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError fromJson(@NotNull AbstractC6239m abstractC6239m) throws NoSuchMethodException {
        abstractC6239m.mo26959b();
        String strFromJson = null;
        String strFromJson2 = null;
        ErrorDetails errorDetailsFromJson = null;
        int i10 = -1;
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
                i10 &= -2;
            } else if (iMo26950I == 1) {
                strFromJson2 = this.nullableStringAdapter.fromJson(abstractC6239m);
                i10 &= -3;
            } else if (iMo26950I == 2) {
                errorDetailsFromJson = this.nullableErrorDetailsAdapter.fromJson(abstractC6239m);
                i10 &= -5;
            }
        }
        abstractC6239m.mo26961d();
        if (i10 == -8) {
            return new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(strFromJson, strFromJson2, errorDetailsFromJson);
        }
        Constructor<GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError.class.getDeclaredConstructor(String.class, String.class, ErrorDetails.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
        }
        return declaredConstructor.newInstance(strFromJson, strFromJson2, errorDetailsFromJson, Integer.valueOf(i10), null);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError unknownError) {
        if (unknownError == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o(Title.type);
        this.stringAdapter.toJson(abstractC6246t, unknownError.getTitle());
        abstractC6246t.mo27014o("code");
        this.nullableStringAdapter.toJson(abstractC6246t, unknownError.getCode());
        abstractC6246t.mo27014o("details");
        this.nullableErrorDetailsAdapter.toJson(abstractC6246t, unknownError.getDetails());
        abstractC6246t.mo27011g();
    }
}
