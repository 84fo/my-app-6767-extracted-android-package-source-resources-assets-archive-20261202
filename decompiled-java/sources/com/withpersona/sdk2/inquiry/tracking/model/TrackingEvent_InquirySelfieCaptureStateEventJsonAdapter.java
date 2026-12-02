package com.withpersona.sdk2.inquiry.tracking.model;

import com.github.luben.zstd.BuildConfig;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent_InquirySelfieCaptureStateEventJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfieCaptureStateEvent;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfieCaptureStateEvent;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingEvent$InquirySelfieCaptureStateEvent;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "stringAdapter", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureStateEventData;", "nullableSelfieCaptureStateEventDataAdapter", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class TrackingEvent_InquirySelfieCaptureStateEventJsonAdapter extends AbstractC6234h<TrackingEvent.InquirySelfieCaptureStateEvent> {

    @NotNull
    private final AbstractC6234h<SelfieCaptureStateEventData> nullableSelfieCaptureStateEventDataAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public TrackingEvent_InquirySelfieCaptureStateEventJsonAdapter(@NotNull C6249w c6249w) {
        c6249w.getClass();
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("id", "data", "created_at");
        bVarM26977a.getClass();
        this.options = bVarM26977a;
        this.stringAdapter = AbstractC3405b.m18138a(c6249w, String.class, "id");
        this.nullableSelfieCaptureStateEventDataAdapter = AbstractC3405b.m18138a(c6249w, SelfieCaptureStateEventData.class, "data");
    }

    @NotNull
    public String toString() {
        return AbstractC3404a.m18137a("GeneratedJsonAdapter(TrackingEvent.InquirySelfieCaptureStateEvent)", 66);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public TrackingEvent.InquirySelfieCaptureStateEvent fromJson(@NotNull AbstractC6239m reader) {
        reader.getClass();
        reader.mo26959b();
        String strFromJson = null;
        String strFromJson2 = null;
        SelfieCaptureStateEventData selfieCaptureStateEventDataFromJson = null;
        while (reader.mo26963f()) {
            int iMo26950I = reader.mo26950I(this.options);
            if (iMo26950I == -1) {
                reader.mo26954O();
                reader.mo26955Q();
            } else if (iMo26950I == 0) {
                strFromJson = this.stringAdapter.fromJson(reader);
                if (strFromJson == null) {
                    throw C6898c.m28994x("id", "id", reader);
                }
            } else if (iMo26950I == 1) {
                selfieCaptureStateEventDataFromJson = this.nullableSelfieCaptureStateEventDataAdapter.fromJson(reader);
            } else if (iMo26950I == 2 && (strFromJson2 = this.stringAdapter.fromJson(reader)) == null) {
                throw C6898c.m28994x("createdAt", "created_at", reader);
            }
        }
        reader.mo26961d();
        if (strFromJson == null) {
            throw C6898c.m28985o("id", "id", reader);
        }
        if (strFromJson2 != null) {
            return new TrackingEvent.InquirySelfieCaptureStateEvent(strFromJson, selfieCaptureStateEventDataFromJson, strFromJson2);
        }
        throw C6898c.m28985o("createdAt", "created_at", reader);
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable TrackingEvent.InquirySelfieCaptureStateEvent value_) {
        writer.getClass();
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("id");
        this.stringAdapter.toJson(writer, value_.getId());
        writer.mo27014o("data");
        this.nullableSelfieCaptureStateEventDataAdapter.toJson(writer, value_.getData());
        writer.mo27014o("created_at");
        this.stringAdapter.toJson(writer, value_.getCreatedAt());
        writer.mo27011g();
    }
}
