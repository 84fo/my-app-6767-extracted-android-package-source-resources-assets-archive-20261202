package com.withpersona.sdk2.inquiry.network.upload;

import com.github.luben.zstd.BuildConfig;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.upload.UploadResponseJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/upload/UploadResponseJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/network/upload/UploadResponse;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/network/upload/UploadResponse;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/network/upload/UploadResponse;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "nullableStringAdapter", "Lhn/h;", BuildConfig.FLAVOR, "nullableBooleanAdapter", BuildConfig.FLAVOR, "nullableLongAdapter", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GeneratedJsonAdapter extends AbstractC6234h<UploadResponse> {

    @NotNull
    private final AbstractC6234h<Boolean> nullableBooleanAdapter;

    @NotNull
    private final AbstractC6234h<Long> nullableLongAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    public GeneratedJsonAdapter(@NotNull C6249w moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("fileKey", "fileName", "fileEncrypted", "fileContentType", "fileByteSize");
        Intrinsics.checkNotNullExpressionValue(bVarM26977a, "of(...)");
        this.options = bVarM26977a;
        AbstractC6234h<String> abstractC6234hM27074f = moshi.m27074f(String.class, C7223q0.m30231d(), "fileKey");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f, "adapter(...)");
        this.nullableStringAdapter = abstractC6234hM27074f;
        AbstractC6234h<Boolean> abstractC6234hM27074f2 = moshi.m27074f(Boolean.class, C7223q0.m30231d(), "fileEncrypted");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f2, "adapter(...)");
        this.nullableBooleanAdapter = abstractC6234hM27074f2;
        AbstractC6234h<Long> abstractC6234hM27074f3 = moshi.m27074f(Long.class, C7223q0.m30231d(), "fileByteSize");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f3, "adapter(...)");
        this.nullableLongAdapter = abstractC6234hM27074f3;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(36);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("UploadResponse");
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public UploadResponse fromJson(@NotNull AbstractC6239m reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.mo26959b();
        String strFromJson = null;
        String strFromJson2 = null;
        Boolean boolFromJson = null;
        String strFromJson3 = null;
        Long lFromJson = null;
        while (reader.mo26963f()) {
            int iMo26950I = reader.mo26950I(this.options);
            if (iMo26950I == -1) {
                reader.mo26954O();
                reader.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.nullableStringAdapter.fromJson(reader);
            } else if (iMo26950I == 1) {
                strFromJson2 = this.nullableStringAdapter.fromJson(reader);
            } else if (iMo26950I == 2) {
                boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
            } else if (iMo26950I == 3) {
                strFromJson3 = this.nullableStringAdapter.fromJson(reader);
            } else if (iMo26950I == 4) {
                lFromJson = this.nullableLongAdapter.fromJson(reader);
            }
        }
        reader.mo26961d();
        return new UploadResponse(strFromJson, strFromJson2, boolFromJson, strFromJson3, lFromJson);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable UploadResponse value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("fileKey");
        this.nullableStringAdapter.toJson(writer, value_.getFileKey());
        writer.mo27014o("fileName");
        this.nullableStringAdapter.toJson(writer, value_.getFileName());
        writer.mo27014o("fileEncrypted");
        this.nullableBooleanAdapter.toJson(writer, value_.getFileEncrypted());
        writer.mo27014o("fileContentType");
        this.nullableStringAdapter.toJson(writer, value_.getFileContentType());
        writer.mo27014o("fileByteSize");
        this.nullableLongAdapter.toJson(writer, value_.getFileByteSize());
        writer.mo27011g();
    }
}
