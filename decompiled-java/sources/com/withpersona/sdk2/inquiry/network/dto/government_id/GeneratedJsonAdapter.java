package com.withpersona.sdk2.inquiry.network.dto.government_id;

import com.github.luben.zstd.BuildConfig;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6227a0;
import hn.C6249w;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.dto.government_id.IdJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\"\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/government_id/IdJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/Id;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/network/dto/government_id/Id;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/network/dto/government_id/Id;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "stringAdapter", "Lhn/h;", BuildConfig.FLAVOR, "listOfStringAdapter", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/Id$IdIcon;", "nullableIdIconAdapter", "Lcom/withpersona/sdk2/inquiry/network/dto/government_id/CapturePageConfig;", "nullableListOfCapturePageConfigAdapter", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GeneratedJsonAdapter extends AbstractC6234h<Id> {

    @NotNull
    private final AbstractC6234h<List<String>> listOfStringAdapter;

    @NotNull
    private final AbstractC6234h<Id.IdIcon> nullableIdIconAdapter;

    @NotNull
    private final AbstractC6234h<List<CapturePageConfig>> nullableListOfCapturePageConfigAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull C6249w moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("class", "requiresSides", "icon", "capturePageConfigs");
        Intrinsics.checkNotNullExpressionValue(bVarM26977a, "of(...)");
        this.options = bVarM26977a;
        AbstractC6234h<String> abstractC6234hM27074f = moshi.m27074f(String.class, C7223q0.m30231d(), "class");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f, "adapter(...)");
        this.stringAdapter = abstractC6234hM27074f;
        AbstractC6234h<List<String>> abstractC6234hM27074f2 = moshi.m27074f(C6227a0.m26931j(List.class, String.class), C7223q0.m30231d(), "requiresSides");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f2, "adapter(...)");
        this.listOfStringAdapter = abstractC6234hM27074f2;
        AbstractC6234h<Id.IdIcon> abstractC6234hM27074f3 = moshi.m27074f(Id.IdIcon.class, C7223q0.m30231d(), "icon");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f3, "adapter(...)");
        this.nullableIdIconAdapter = abstractC6234hM27074f3;
        AbstractC6234h<List<CapturePageConfig>> abstractC6234hM27074f4 = moshi.m27074f(C6227a0.m26931j(List.class, CapturePageConfig.class), C7223q0.m30231d(), "capturePageConfigs");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f4, "adapter(...)");
        this.nullableListOfCapturePageConfigAdapter = abstractC6234hM27074f4;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("Id");
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public Id fromJson(@NotNull AbstractC6239m reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.mo26959b();
        String strFromJson = null;
        List<String> listFromJson = null;
        Id.IdIcon idIconFromJson = null;
        List<CapturePageConfig> listFromJson2 = null;
        while (reader.mo26963f()) {
            int iMo26950I = reader.mo26950I(this.options);
            if (iMo26950I == -1) {
                reader.mo26954O();
                reader.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.stringAdapter.fromJson(reader);
                if (strFromJson == null) {
                    throw C6898c.m28994x("class_", "class", reader);
                }
            } else if (iMo26950I == 1) {
                listFromJson = this.listOfStringAdapter.fromJson(reader);
                if (listFromJson == null) {
                    throw C6898c.m28994x("requiresSides", "requiresSides", reader);
                }
            } else if (iMo26950I == 2) {
                idIconFromJson = this.nullableIdIconAdapter.fromJson(reader);
            } else if (iMo26950I == 3) {
                listFromJson2 = this.nullableListOfCapturePageConfigAdapter.fromJson(reader);
            }
        }
        reader.mo26961d();
        if (strFromJson == null) {
            throw C6898c.m28985o("class_", "class", reader);
        }
        if (listFromJson != null) {
            return new Id(strFromJson, listFromJson, idIconFromJson, listFromJson2);
        }
        throw C6898c.m28985o("requiresSides", "requiresSides", reader);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable Id value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("class");
        this.stringAdapter.toJson(writer, value_.getClass());
        writer.mo27014o("requiresSides");
        this.listOfStringAdapter.toJson(writer, value_.getRequiresSides());
        writer.mo27014o("icon");
        this.nullableIdIconAdapter.toJson(writer, value_.getIcon());
        writer.mo27014o("capturePageConfigs");
        this.nullableListOfCapturePageConfigAdapter.toJson(writer, value_.getCapturePageConfigs());
        writer.mo27011g();
    }
}
