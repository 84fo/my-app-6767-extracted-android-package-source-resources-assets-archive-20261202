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
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventDataJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationState;", "nullableIntegrationStateAdapter", "Lhn/h;", "nullableStringAdapter", BuildConfig.FLAVOR, "nullableBooleanAdapter", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "nullableTrackingMetadataAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class IntegrationEventDataJsonAdapter extends AbstractC6234h<IntegrationEventData> {

    @Nullable
    private volatile Constructor<IntegrationEventData> constructorRef;

    @NotNull
    private final AbstractC6234h<Boolean> nullableBooleanAdapter;

    @NotNull
    private final AbstractC6234h<IntegrationState> nullableIntegrationStateAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6234h<TrackingMetadata> nullableTrackingMetadataAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    public IntegrationEventDataJsonAdapter(@NotNull C6249w c6249w) {
        c6249w.getClass();
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("state", "url", "isAuthTabEnabled", "metadata");
        bVarM26977a.getClass();
        this.options = bVarM26977a;
        this.nullableIntegrationStateAdapter = AbstractC3405b.m18138a(c6249w, IntegrationState.class, "state");
        this.nullableStringAdapter = AbstractC3405b.m18138a(c6249w, String.class, "url");
        this.nullableBooleanAdapter = AbstractC3405b.m18138a(c6249w, Boolean.class, "isAuthTabEnabled");
        this.nullableTrackingMetadataAdapter = AbstractC3405b.m18138a(c6249w, TrackingMetadata.class, "metadata");
    }

    @NotNull
    public String toString() {
        return AbstractC3404a.m18137a("GeneratedJsonAdapter(IntegrationEventData)", 42);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public IntegrationEventData fromJson(@NotNull AbstractC6239m reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        reader.getClass();
        reader.mo26959b();
        IntegrationState integrationStateFromJson = null;
        String strFromJson = null;
        Boolean boolFromJson = null;
        TrackingMetadata trackingMetadataFromJson = null;
        int i10 = -1;
        while (reader.mo26963f()) {
            int iMo26950I = reader.mo26950I(this.options);
            if (iMo26950I == -1) {
                reader.mo26954O();
                reader.mo26955Q();
            } else if (iMo26950I == 0) {
                integrationStateFromJson = this.nullableIntegrationStateAdapter.fromJson(reader);
                i10 &= -2;
            } else if (iMo26950I == 1) {
                strFromJson = this.nullableStringAdapter.fromJson(reader);
                i10 &= -3;
            } else if (iMo26950I == 2) {
                boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                i10 &= -5;
            } else if (iMo26950I == 3) {
                trackingMetadataFromJson = this.nullableTrackingMetadataAdapter.fromJson(reader);
                i10 &= -9;
            }
        }
        reader.mo26961d();
        if (i10 == -16) {
            return new IntegrationEventData(integrationStateFromJson, strFromJson, boolFromJson, trackingMetadataFromJson);
        }
        Constructor<IntegrationEventData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = IntegrationEventData.class.getDeclaredConstructor(IntegrationState.class, String.class, Boolean.class, TrackingMetadata.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        IntegrationEventData integrationEventDataNewInstance = declaredConstructor.newInstance(integrationStateFromJson, strFromJson, boolFromJson, trackingMetadataFromJson, Integer.valueOf(i10), null);
        integrationEventDataNewInstance.getClass();
        return integrationEventDataNewInstance;
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable IntegrationEventData value_) {
        writer.getClass();
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("state");
        this.nullableIntegrationStateAdapter.toJson(writer, value_.getState());
        writer.mo27014o("url");
        this.nullableStringAdapter.toJson(writer, value_.getUrl());
        writer.mo27014o("isAuthTabEnabled");
        this.nullableBooleanAdapter.toJson(writer, value_.isAuthTabEnabled());
        writer.mo27014o("metadata");
        this.nullableTrackingMetadataAdapter.toJson(writer, value_.getMetadata());
        writer.mo27011g();
    }
}
