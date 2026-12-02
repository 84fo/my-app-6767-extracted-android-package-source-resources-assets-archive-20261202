package com.withpersona.sdk2.inquiry.network.core.dto;

import com.appsflyer.sdk_base.referrer.Payload;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6227a0;
import hn.C6249w;
import java.lang.reflect.Constructor;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.collections.C7223q0;

/* JADX INFO: loaded from: classes3.dex */
public final class UiComponentError_UiGovernmentIdNfcScanComponentErrorJsonAdapter extends AbstractC6234h<UiComponentError.UiGovernmentIdNfcScanComponentError> {

    @Nullable
    private volatile Constructor<UiComponentError.UiGovernmentIdNfcScanComponentError> constructorRef;

    @NotNull
    private final AbstractC6234h<Map<String, String>> mapOfStringStringAdapter;

    @NotNull
    private final AbstractC6239m.b options = AbstractC6239m.b.m26977a("name", Payload.TYPE, "message");

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public UiComponentError_UiGovernmentIdNfcScanComponentErrorJsonAdapter(@NotNull C6249w c6249w) {
        this.stringAdapter = c6249w.m27074f(String.class, C7223q0.m30231d(), "name");
        this.mapOfStringStringAdapter = c6249w.m27074f(C6227a0.m26931j(Map.class, String.class, String.class), C7223q0.m30231d(), "message");
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(74);
        sb2.append("GeneratedJsonAdapter(UiComponentError.UiGovernmentIdNfcScanComponentError)");
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public UiComponentError.UiGovernmentIdNfcScanComponentError fromJson(@NotNull AbstractC6239m abstractC6239m) throws NoSuchMethodException {
        abstractC6239m.mo26959b();
        String strFromJson = null;
        Map<String, String> mapFromJson = null;
        String strFromJson2 = null;
        int i10 = -1;
        while (abstractC6239m.mo26963f()) {
            int iMo26950I = abstractC6239m.mo26950I(this.options);
            if (iMo26950I == -1) {
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.stringAdapter.fromJson(abstractC6239m);
                if (strFromJson == null) {
                    throw C6898c.m28994x("name", "name", abstractC6239m);
                }
            } else if (iMo26950I == 1) {
                strFromJson2 = this.stringAdapter.fromJson(abstractC6239m);
                if (strFromJson2 == null) {
                    throw C6898c.m28994x(Payload.TYPE, Payload.TYPE, abstractC6239m);
                }
                i10 = -3;
            } else if (iMo26950I == 2 && (mapFromJson = this.mapOfStringStringAdapter.fromJson(abstractC6239m)) == null) {
                throw C6898c.m28994x("message", "message", abstractC6239m);
            }
        }
        abstractC6239m.mo26961d();
        if (i10 == -3) {
            if (strFromJson == null) {
                throw C6898c.m28985o("name", "name", abstractC6239m);
            }
            if (mapFromJson != null) {
                return new UiComponentError.UiGovernmentIdNfcScanComponentError(strFromJson, strFromJson2, mapFromJson);
            }
            throw C6898c.m28985o("message", "message", abstractC6239m);
        }
        Constructor<UiComponentError.UiGovernmentIdNfcScanComponentError> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = UiComponentError.UiGovernmentIdNfcScanComponentError.class.getDeclaredConstructor(String.class, String.class, Map.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
        }
        if (strFromJson == null) {
            throw C6898c.m28985o("name", "name", abstractC6239m);
        }
        if (mapFromJson != null) {
            return declaredConstructor.newInstance(strFromJson, strFromJson2, mapFromJson, Integer.valueOf(i10), null);
        }
        throw C6898c.m28985o("message", "message", abstractC6239m);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable UiComponentError.UiGovernmentIdNfcScanComponentError uiGovernmentIdNfcScanComponentError) {
        if (uiGovernmentIdNfcScanComponentError == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        abstractC6246t.mo27005c();
        abstractC6246t.mo27014o("name");
        this.stringAdapter.toJson(abstractC6246t, uiGovernmentIdNfcScanComponentError.getName());
        abstractC6246t.mo27014o(Payload.TYPE);
        this.stringAdapter.toJson(abstractC6246t, uiGovernmentIdNfcScanComponentError.getType());
        abstractC6246t.mo27014o("message");
        this.mapOfStringStringAdapter.toJson(abstractC6246t, uiGovernmentIdNfcScanComponentError.getMessage());
        abstractC6246t.mo27011g();
    }
}
