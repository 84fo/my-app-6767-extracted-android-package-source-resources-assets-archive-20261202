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
public final class InternalErrorInfo_NoDiskSpaceErrorInfoJsonAdapter extends AbstractC6234h<InternalErrorInfo.NoDiskSpaceErrorInfo> {

    @Nullable
    private volatile Constructor<InternalErrorInfo.NoDiskSpaceErrorInfo> constructorRef;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("message");

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public InternalErrorInfo_NoDiskSpaceErrorInfoJsonAdapter(@NotNull C6249w c6249w) {
        this.stringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), "message");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("GeneratedJsonAdapter(InternalErrorInfo.NoDiskSpaceErrorInfo)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public InternalErrorInfo.NoDiskSpaceErrorInfo fromJson(@NotNull AbstractC6239m abstractC6239m) throws NoSuchMethodException {
        abstractC6239m.mo26959b();
        String strFromJson = null;
        int i10 = -1;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.stringAdapter.fromJson(abstractC6239m);
                if (strFromJson == null) {
                    throw C6898c.m28994x("message", "message", abstractC6239m);
                }
                i10 = -2;
            } else {
                continue;
            }
        }
        abstractC6239m.mo26961d();
        if (i10 == -2) {
            return new InternalErrorInfo.NoDiskSpaceErrorInfo(strFromJson);
        }
        Constructor<InternalErrorInfo.NoDiskSpaceErrorInfo> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = InternalErrorInfo.NoDiskSpaceErrorInfo.class.getDeclaredConstructor(String.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
        }
        return declaredConstructor.newInstance(strFromJson, Integer.valueOf(i10), null);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable InternalErrorInfo.NoDiskSpaceErrorInfo noDiskSpaceErrorInfo) {
        if (noDiskSpaceErrorInfo == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("message");
        this.stringAdapter.toJson(abstractC6246t, noDiskSpaceErrorInfo.getMessage());
        abstractC6246t.mo27011g();
    }
}
