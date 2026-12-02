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
@Metadata(m29991d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0019R\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventDataJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventData;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventData;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorEventData;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "Lcom/withpersona/sdk2/inquiry/tracking/model/NfcScanPhase;", "nfcScanPhaseAdapter", "Lhn/h;", "nullableStringAdapter", "Lcom/withpersona/sdk2/inquiry/tracking/model/NfcErrorType;", "nullableNfcErrorTypeAdapter", BuildConfig.FLAVOR, "nullableLongAdapter", BuildConfig.FLAVOR, "nullableIntAdapter", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "nullableTrackingMetadataAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class NfcErrorEventDataJsonAdapter extends AbstractC6234h<NfcErrorEventData> {

    @Nullable
    private volatile Constructor<NfcErrorEventData> constructorRef;

    @NotNull
    private final AbstractC6234h<NfcScanPhase> nfcScanPhaseAdapter;

    @NotNull
    private final AbstractC6234h<Integer> nullableIntAdapter;

    @NotNull
    private final AbstractC6234h<Long> nullableLongAdapter;

    @NotNull
    private final AbstractC6234h<NfcErrorType> nullableNfcErrorTypeAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6234h<TrackingMetadata> nullableTrackingMetadataAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    public NfcErrorEventDataJsonAdapter(@NotNull C6249w c6249w) {
        c6249w.getClass();
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("phase", "category", "error_message", "error_type", "duration_ms", "auth_method", "data_group_type", "card_status_word", "metadata");
        bVarM26977a.getClass();
        this.options = bVarM26977a;
        this.nfcScanPhaseAdapter = AbstractC3405b.m18138a(c6249w, NfcScanPhase.class, "phase");
        this.nullableStringAdapter = AbstractC3405b.m18138a(c6249w, String.class, "category");
        this.nullableNfcErrorTypeAdapter = AbstractC3405b.m18138a(c6249w, NfcErrorType.class, "errorType");
        this.nullableLongAdapter = AbstractC3405b.m18138a(c6249w, Long.class, "durationMs");
        this.nullableIntAdapter = AbstractC3405b.m18138a(c6249w, Integer.class, "cardStatusWord");
        this.nullableTrackingMetadataAdapter = AbstractC3405b.m18138a(c6249w, TrackingMetadata.class, "metadata");
    }

    @NotNull
    public String toString() {
        return AbstractC3404a.m18137a("GeneratedJsonAdapter(NfcErrorEventData)", 39);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public NfcErrorEventData fromJson(@NotNull AbstractC6239m reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        reader.getClass();
        reader.mo26959b();
        int i10 = -1;
        NfcScanPhase nfcScanPhaseFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        NfcErrorType nfcErrorTypeFromJson = null;
        Long lFromJson = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        Integer numFromJson = null;
        TrackingMetadata trackingMetadataFromJson = null;
        while (reader.mo26963f()) {
            switch (reader.mo26950I(this.options)) {
                case -1:
                    reader.mo26954O();
                    reader.mo26955Q();
                    break;
                case 0:
                    nfcScanPhaseFromJson = this.nfcScanPhaseAdapter.fromJson(reader);
                    if (nfcScanPhaseFromJson == null) {
                        throw C6898c.m28994x("phase", "phase", reader);
                    }
                    break;
                    break;
                case 1:
                    strFromJson = this.nullableStringAdapter.fromJson(reader);
                    i10 &= -3;
                    break;
                case 2:
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    i10 &= -5;
                    break;
                case 3:
                    nfcErrorTypeFromJson = this.nullableNfcErrorTypeAdapter.fromJson(reader);
                    i10 &= -9;
                    break;
                case 4:
                    lFromJson = this.nullableLongAdapter.fromJson(reader);
                    i10 &= -17;
                    break;
                case 5:
                    strFromJson3 = this.nullableStringAdapter.fromJson(reader);
                    i10 &= -33;
                    break;
                case 6:
                    strFromJson4 = this.nullableStringAdapter.fromJson(reader);
                    i10 &= -65;
                    break;
                case 7:
                    numFromJson = this.nullableIntAdapter.fromJson(reader);
                    i10 &= -129;
                    break;
                case 8:
                    trackingMetadataFromJson = this.nullableTrackingMetadataAdapter.fromJson(reader);
                    i10 &= -257;
                    break;
            }
        }
        reader.mo26961d();
        if (i10 == -511) {
            TrackingMetadata trackingMetadata = trackingMetadataFromJson;
            Integer num = numFromJson;
            String str = strFromJson4;
            String str2 = strFromJson3;
            Long l10 = lFromJson;
            NfcErrorType nfcErrorType = nfcErrorTypeFromJson;
            String str3 = strFromJson2;
            String str4 = strFromJson;
            NfcScanPhase nfcScanPhase = nfcScanPhaseFromJson;
            if (nfcScanPhase != null) {
                return new NfcErrorEventData(nfcScanPhase, str4, str3, nfcErrorType, l10, str2, str, num, trackingMetadata);
            }
            throw C6898c.m28985o("phase", "phase", reader);
        }
        TrackingMetadata trackingMetadata2 = trackingMetadataFromJson;
        Integer num2 = numFromJson;
        String str5 = strFromJson4;
        String str6 = strFromJson3;
        Long l11 = lFromJson;
        NfcErrorType nfcErrorType2 = nfcErrorTypeFromJson;
        String str7 = strFromJson2;
        String str8 = strFromJson;
        NfcScanPhase nfcScanPhase2 = nfcScanPhaseFromJson;
        Constructor<NfcErrorEventData> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = NfcErrorEventData.class.getDeclaredConstructor(NfcScanPhase.class, String.class, String.class, NfcErrorType.class, Long.class, String.class, String.class, Integer.class, TrackingMetadata.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (nfcScanPhase2 == null) {
            throw C6898c.m28985o("phase", "phase", reader);
        }
        NfcErrorEventData nfcErrorEventDataNewInstance = declaredConstructor.newInstance(nfcScanPhase2, str8, str7, nfcErrorType2, l11, str6, str5, num2, trackingMetadata2, Integer.valueOf(i10), null);
        nfcErrorEventDataNewInstance.getClass();
        return nfcErrorEventDataNewInstance;
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable NfcErrorEventData value_) {
        writer.getClass();
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("phase");
        this.nfcScanPhaseAdapter.toJson(writer, value_.getPhase());
        writer.mo27014o("category");
        this.nullableStringAdapter.toJson(writer, value_.getCategory());
        writer.mo27014o("error_message");
        this.nullableStringAdapter.toJson(writer, value_.getErrorMessage());
        writer.mo27014o("error_type");
        this.nullableNfcErrorTypeAdapter.toJson(writer, value_.getErrorType());
        writer.mo27014o("duration_ms");
        this.nullableLongAdapter.toJson(writer, value_.getDurationMs());
        writer.mo27014o("auth_method");
        this.nullableStringAdapter.toJson(writer, value_.getAuthMethod());
        writer.mo27014o("data_group_type");
        this.nullableStringAdapter.toJson(writer, value_.getDataGroupType());
        writer.mo27014o("card_status_word");
        this.nullableIntAdapter.toJson(writer, value_.getCardStatusWord());
        writer.mo27014o("metadata");
        this.nullableTrackingMetadataAdapter.toJson(writer, value_.getMetadata());
        writer.mo27011g();
    }
}
