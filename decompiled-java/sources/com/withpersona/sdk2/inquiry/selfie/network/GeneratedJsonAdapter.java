package com.withpersona.sdk2.inquiry.selfie.network;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.selfie.network.SelfiePoseStateResponse_SelfiePoseStateJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018¨\u0006\u001f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse_SelfiePoseStateJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse$SelfiePoseState;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "a", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse$SelfiePoseState;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "b", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse$SelfiePoseState;)V", "Lhn/m$b;", "Lhn/m$b;", "options", BuildConfig.FLAVOR, "Lhn/h;", "nullableIntAdapter", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Selfie$SelfiePose;", "c", "nullableSelfiePoseAdapter", "d", "nullableStringAdapter", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GeneratedJsonAdapter extends AbstractC6234h<SelfiePoseStateResponse.SelfiePoseState> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC6239m.b options;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC6234h<Integer> nullableIntAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC6234h<NextStep.Selfie.SelfiePose> nullableSelfiePoseAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC6234h<String> nullableStringAdapter;

    public GeneratedJsonAdapter(@NotNull C6249w moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("index", "pose", "token");
        Intrinsics.checkNotNullExpressionValue(bVarM26977a, "of(...)");
        this.options = bVarM26977a;
        AbstractC6234h<Integer> abstractC6234hM27074f = moshi.m27074f(Integer.class, C7223q0.m30231d(), "index");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f, "adapter(...)");
        this.nullableIntAdapter = abstractC6234hM27074f;
        AbstractC6234h<NextStep.Selfie.SelfiePose> abstractC6234hM27074f2 = moshi.m27074f(NextStep.Selfie.SelfiePose.class, C7223q0.m30231d(), "pose");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f2, "adapter(...)");
        this.nullableSelfiePoseAdapter = abstractC6234hM27074f2;
        AbstractC6234h<String> abstractC6234hM27074f3 = moshi.m27074f(String.class, C7223q0.m30231d(), "token");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f3, "adapter(...)");
        this.nullableStringAdapter = abstractC6234hM27074f3;
    }

    @Override // hn.AbstractC6234h
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SelfiePoseStateResponse.SelfiePoseState fromJson(@NotNull AbstractC6239m reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.mo26959b();
        Integer numFromJson = null;
        NextStep.Selfie.SelfiePose selfiePoseFromJson = null;
        String strFromJson = null;
        while (reader.mo26963f()) {
            int iMo26950I = reader.mo26950I(this.options);
            if (iMo26950I == -1) {
                reader.mo26954O();
                reader.mo26955Q();
            } else if (iMo26950I == 0) {
                numFromJson = this.nullableIntAdapter.fromJson(reader);
            } else if (iMo26950I == 1) {
                selfiePoseFromJson = this.nullableSelfiePoseAdapter.fromJson(reader);
            } else if (iMo26950I == 2) {
                strFromJson = this.nullableStringAdapter.fromJson(reader);
            }
        }
        reader.mo26961d();
        return new SelfiePoseStateResponse.SelfiePoseState(numFromJson, selfiePoseFromJson, strFromJson);
    }

    @Override // hn.AbstractC6234h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull AbstractC6246t writer, @Nullable SelfiePoseStateResponse.SelfiePoseState value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("index");
        this.nullableIntAdapter.toJson(writer, value_.getIndex());
        writer.mo27014o("pose");
        this.nullableSelfiePoseAdapter.toJson(writer, value_.getPose());
        writer.mo27014o("token");
        this.nullableStringAdapter.toJson(writer, value_.getToken());
        writer.mo27011g();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(61);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("SelfiePoseStateResponse.SelfiePoseState");
        sb2.append(')');
        return sb2.toString();
    }
}
