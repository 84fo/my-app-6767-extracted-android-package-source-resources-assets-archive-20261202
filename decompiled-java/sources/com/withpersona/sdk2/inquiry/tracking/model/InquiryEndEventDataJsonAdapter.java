package com.withpersona.sdk2.inquiry.tracking.model;

import com.github.luben.zstd.BuildConfig;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventDataJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventData;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventData;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventData;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndReason;", "nullableInquiryEndReasonAdapter", "Lhn/h;", BuildConfig.FLAVOR, "nullableLongAdapter", "nullableStringAdapter", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "nullableTrackingMetadataAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class InquiryEndEventDataJsonAdapter extends AbstractC6234h<InquiryEndEventData> {

    @Nullable
    private volatile Constructor<InquiryEndEventData> constructorRef;

    @NotNull
    private final AbstractC6234h<InquiryEndReason> nullableInquiryEndReasonAdapter;

    @NotNull
    private final AbstractC6234h<Long> nullableLongAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6234h<TrackingMetadata> nullableTrackingMetadataAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    public InquiryEndEventDataJsonAdapter(@NotNull C6249w c6249w) {
        c6249w.getClass();
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("reason", "duration_ms", "error_description", "metadata");
        bVarM26977a.getClass();
        this.options = bVarM26977a;
        this.nullableInquiryEndReasonAdapter = AbstractC3405b.m18138a(c6249w, InquiryEndReason.class, "reason");
        this.nullableLongAdapter = AbstractC3405b.m18138a(c6249w, Long.class, "durationMs");
        this.nullableStringAdapter = AbstractC3405b.m18138a(c6249w, String.class, "errorDescription");
        this.nullableTrackingMetadataAdapter = AbstractC3405b.m18138a(c6249w, TrackingMetadata.class, "metadata");
    }

    @NotNull
    public String toString() {
        return AbstractC3404a.m18137a("GeneratedJsonAdapter(InquiryEndEventData)", 41);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public InquiryEndEventData fromJson(@NotNull AbstractC6239m reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        reader.getClass();
        reader.mo26959b();
        InquiryEndReason inquiryEndReasonFromJson = null;
        Long lFromJson = null;
        String strFromJson = null;
        TrackingMetadata trackingMetadataFromJson = null;
        int i10 = -1;
        while (reader.mo26963f()) {
            int iMo26950I = reader.mo26950I(this.options);
            if (iMo26950I == -1) {
                reader.mo26954O();
                reader.mo26955Q();
            } else if (iMo26950I == 0) {
                inquiryEndReasonFromJson = this.nullableInquiryEndReasonAdapter.fromJson(reader);
                i10 &= -2;
            } else if (iMo26950I == 1) {
                lFromJson = this.nullableLongAdapter.fromJson(reader);
                i10 &= -3;
            } else if (iMo26950I == 2) {
                strFromJson = this.nullableStringAdapter.fromJson(reader);
                i10 &= -5;
            } else if (iMo26950I == 3) {
                trackingMetadataFromJson = this.nullableTrackingMetadataAdapter.fromJson(reader);
                i10 &= -9;
            }
        }
        reader.mo26961d();
        if (i10 == -16) {
            return new InquiryEndEventData(inquiryEndReasonFromJson, lFromJson, strFromJson, trackingMetadataFromJson);
        }
        Constructor<InquiryEndEventData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = InquiryEndEventData.class.getDeclaredConstructor(InquiryEndReason.class, Long.class, String.class, TrackingMetadata.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        InquiryEndEventData inquiryEndEventDataNewInstance = declaredConstructor.newInstance(inquiryEndReasonFromJson, lFromJson, strFromJson, trackingMetadataFromJson, Integer.valueOf(i10), null);
        inquiryEndEventDataNewInstance.getClass();
        return inquiryEndEventDataNewInstance;
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable InquiryEndEventData value_) {
        writer.getClass();
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("reason");
        this.nullableInquiryEndReasonAdapter.toJson(writer, value_.getReason());
        writer.mo27014o("duration_ms");
        this.nullableLongAdapter.toJson(writer, value_.getDurationMs());
        writer.mo27014o("error_description");
        this.nullableStringAdapter.toJson(writer, value_.getErrorDescription());
        writer.mo27014o("metadata");
        this.nullableTrackingMetadataAdapter.toJson(writer, value_.getMetadata());
        writer.mo27011g();
    }
}
