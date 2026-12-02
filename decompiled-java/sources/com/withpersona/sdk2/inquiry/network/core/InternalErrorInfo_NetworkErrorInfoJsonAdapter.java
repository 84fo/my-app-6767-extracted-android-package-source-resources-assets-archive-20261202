package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.collections.C7223q0;

/* JADX INFO: loaded from: classes3.dex */
public final class InternalErrorInfo_NetworkErrorInfoJsonAdapter extends AbstractC6234h<InternalErrorInfo.NetworkErrorInfo> {

    @NotNull
    private final AbstractC6234h<Boolean> booleanAdapter;

    @Nullable
    private volatile Constructor<InternalErrorInfo.NetworkErrorInfo> constructorRef;

    @NotNull
    private final AbstractC6234h<Integer> intAdapter;

    @NotNull
    private final AbstractC6234h<ErrorResponse.Error> nullableErrorAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("code", "message", "isRecoverable", "responseError");

    public InternalErrorInfo_NetworkErrorInfoJsonAdapter(@NotNull C6249w c6249w) {
        this.intAdapter = c6249w.m27074f(Integer.TYPE, C7223q0.m30231d(), "code");
        this.nullableStringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), "message");
        this.booleanAdapter = c6249w.m27074f(Boolean.TYPE, C7223q0.m30231d(), "isRecoverable");
        this.nullableErrorAdapter = c6249w.m27074f(ErrorResponse.Error.class, C7223q0.m30231d(), "responseError");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(56);
        sb2.append("GeneratedJsonAdapter(InternalErrorInfo.NetworkErrorInfo)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public InternalErrorInfo.NetworkErrorInfo fromJson(@NotNull AbstractC6239m abstractC6239m) throws NoSuchMethodException {
        abstractC6239m.mo26959b();
        Integer numFromJson = null;
        String strFromJson = null;
        Boolean boolFromJson = null;
        ErrorResponse.Error errorFromJson = null;
        int i10 = -1;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                numFromJson = this.intAdapter.fromJson(abstractC6239m);
                if (numFromJson == null) {
                    throw C6898c.m28994x("code", "code", abstractC6239m);
                }
            } else if (iMo26950I == 1) {
                strFromJson = this.nullableStringAdapter.fromJson(abstractC6239m);
            } else if (iMo26950I == 2) {
                boolFromJson = this.booleanAdapter.fromJson(abstractC6239m);
                if (boolFromJson == null) {
                    throw C6898c.m28994x("isRecoverable", "isRecoverable", abstractC6239m);
                }
            } else if (iMo26950I == 3) {
                errorFromJson = this.nullableErrorAdapter.fromJson(abstractC6239m);
                i10 = -9;
            }
        }
        abstractC6239m.mo26961d();
        if (i10 == -9) {
            if (numFromJson == null) {
                throw C6898c.m28985o("code", "code", abstractC6239m);
            }
            int iIntValue = numFromJson.intValue();
            if (boolFromJson != null) {
                return new InternalErrorInfo.NetworkErrorInfo(iIntValue, strFromJson, boolFromJson.booleanValue(), errorFromJson);
            }
            throw C6898c.m28985o("isRecoverable", "isRecoverable", abstractC6239m);
        }
        Constructor<InternalErrorInfo.NetworkErrorInfo> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class<?> cls = C6898c.f27170c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = InternalErrorInfo.NetworkErrorInfo.class.getDeclaredConstructor(cls2, String.class, Boolean.TYPE, ErrorResponse.Error.class, cls2, cls);
            this.constructorRef = declaredConstructor;
        }
        if (numFromJson == null) {
            throw C6898c.m28985o("code", "code", abstractC6239m);
        }
        if (boolFromJson != null) {
            return declaredConstructor.newInstance(numFromJson, strFromJson, boolFromJson, errorFromJson, Integer.valueOf(i10), null);
        }
        throw C6898c.m28985o("isRecoverable", "isRecoverable", abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable InternalErrorInfo.NetworkErrorInfo networkErrorInfo) {
        if (networkErrorInfo == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("code");
        this.intAdapter.toJson(abstractC6246t, Integer.valueOf(networkErrorInfo.getCode()));
        abstractC6246t.mo27014o("message");
        this.nullableStringAdapter.toJson(abstractC6246t, networkErrorInfo.getMessage());
        abstractC6246t.mo27014o("isRecoverable");
        this.booleanAdapter.toJson(abstractC6246t, Boolean.valueOf(networkErrorInfo.isRecoverable()));
        abstractC6246t.mo27014o("responseError");
        this.nullableErrorAdapter.toJson(abstractC6246t, networkErrorInfo.getResponseError());
        abstractC6246t.mo27011g();
    }
}
