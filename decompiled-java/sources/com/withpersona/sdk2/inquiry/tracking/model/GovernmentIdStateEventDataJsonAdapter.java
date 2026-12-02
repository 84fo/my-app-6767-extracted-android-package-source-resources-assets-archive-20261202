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
@Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventDataJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventData;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventData;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/tracking/model/GovernmentIdStateEventData;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovIdCaptureState;", "govIdCaptureStateAdapter", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovIdCaptureMethod;", "nullableGovIdCaptureMethodAdapter", "Lcom/withpersona/sdk2/inquiry/tracking/model/GovIdCaptureSide;", "nullableGovIdCaptureSideAdapter", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "nullableTrackingMetadataAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GovernmentIdStateEventDataJsonAdapter extends AbstractC6234h<GovernmentIdStateEventData> {

    @Nullable
    private volatile Constructor<GovernmentIdStateEventData> constructorRef;

    @NotNull
    private final AbstractC6234h<GovIdCaptureState> govIdCaptureStateAdapter;

    @NotNull
    private final AbstractC6234h<GovIdCaptureMethod> nullableGovIdCaptureMethodAdapter;

    @NotNull
    private final AbstractC6234h<GovIdCaptureSide> nullableGovIdCaptureSideAdapter;

    @NotNull
    private final AbstractC6234h<TrackingMetadata> nullableTrackingMetadataAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    public GovernmentIdStateEventDataJsonAdapter(@NotNull C6249w c6249w) {
        c6249w.getClass();
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("state", "capture_method", "side", "metadata");
        bVarM26977a.getClass();
        this.options = bVarM26977a;
        this.govIdCaptureStateAdapter = AbstractC3405b.m18138a(c6249w, GovIdCaptureState.class, "govIdCaptureState");
        this.nullableGovIdCaptureMethodAdapter = AbstractC3405b.m18138a(c6249w, GovIdCaptureMethod.class, "captureMethod");
        this.nullableGovIdCaptureSideAdapter = AbstractC3405b.m18138a(c6249w, GovIdCaptureSide.class, "side");
        this.nullableTrackingMetadataAdapter = AbstractC3405b.m18138a(c6249w, TrackingMetadata.class, "metadata");
    }

    @NotNull
    public String toString() {
        return AbstractC3404a.m18137a("GeneratedJsonAdapter(GovernmentIdStateEventData)", 48);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public GovernmentIdStateEventData fromJson(@NotNull AbstractC6239m reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        reader.getClass();
        reader.mo26959b();
        GovIdCaptureState govIdCaptureStateFromJson = null;
        GovIdCaptureMethod govIdCaptureMethodFromJson = null;
        GovIdCaptureSide govIdCaptureSideFromJson = null;
        TrackingMetadata trackingMetadataFromJson = null;
        int i10 = -1;
        while (reader.mo26963f()) {
            int iMo26950I = reader.mo26950I(this.options);
            if (iMo26950I == -1) {
                reader.mo26954O();
                reader.mo26955Q();
            } else if (iMo26950I == 0) {
                govIdCaptureStateFromJson = this.govIdCaptureStateAdapter.fromJson(reader);
                if (govIdCaptureStateFromJson == null) {
                    throw C6898c.m28994x("govIdCaptureState", "state", reader);
                }
            } else if (iMo26950I == 1) {
                govIdCaptureMethodFromJson = this.nullableGovIdCaptureMethodAdapter.fromJson(reader);
            } else if (iMo26950I == 2) {
                govIdCaptureSideFromJson = this.nullableGovIdCaptureSideAdapter.fromJson(reader);
                i10 &= -5;
            } else if (iMo26950I == 3) {
                trackingMetadataFromJson = this.nullableTrackingMetadataAdapter.fromJson(reader);
                i10 &= -9;
            }
        }
        reader.mo26961d();
        if (i10 == -13) {
            if (govIdCaptureStateFromJson != null) {
                return new GovernmentIdStateEventData(govIdCaptureStateFromJson, govIdCaptureMethodFromJson, govIdCaptureSideFromJson, trackingMetadataFromJson);
            }
            throw C6898c.m28985o("govIdCaptureState", "state", reader);
        }
        Constructor<GovernmentIdStateEventData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = GovernmentIdStateEventData.class.getDeclaredConstructor(GovIdCaptureState.class, GovIdCaptureMethod.class, GovIdCaptureSide.class, TrackingMetadata.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (govIdCaptureStateFromJson == null) {
            throw C6898c.m28985o("govIdCaptureState", "state", reader);
        }
        GovernmentIdStateEventData governmentIdStateEventDataNewInstance = declaredConstructor.newInstance(govIdCaptureStateFromJson, govIdCaptureMethodFromJson, govIdCaptureSideFromJson, trackingMetadataFromJson, Integer.valueOf(i10), null);
        governmentIdStateEventDataNewInstance.getClass();
        return governmentIdStateEventDataNewInstance;
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable GovernmentIdStateEventData value_) {
        writer.getClass();
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("state");
        this.govIdCaptureStateAdapter.toJson(writer, value_.getGovIdCaptureState());
        writer.mo27014o("capture_method");
        this.nullableGovIdCaptureMethodAdapter.toJson(writer, value_.getCaptureMethod());
        writer.mo27014o("side");
        this.nullableGovIdCaptureSideAdapter.toJson(writer, value_.getSide());
        writer.mo27014o("metadata");
        this.nullableTrackingMetadataAdapter.toJson(writer, value_.getMetadata());
        writer.mo27011g();
    }
}
