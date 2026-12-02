package com.withpersona.sdk2.inquiry.network.core.dto;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.sdk_base.referrer.Payload;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputAddress;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputInternationalDb;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import hn.InterfaceC6232f;
import hn.InterfaceC6235i;
import hn.InterfaceC6252z;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13944l;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UiComponentError implements Parcelable {

    @NotNull
    public static final Companion Companion = new Companion(null);

    public static final class Companion extends AbstractC6234h<UiComponentError> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String getJsonType(AbstractC6239m abstractC6239m) {
            AbstractC6239m abstractC6239mMo26975y = abstractC6239m.mo26975y();
            abstractC6239mMo26975y.mo26959b();
            while (abstractC6239mMo26975y.mo26963f()) {
                if (Intrinsics.m30301c(abstractC6239mMo26975y.mo26969o(), Payload.TYPE)) {
                    return abstractC6239mMo26975y.mo26972s();
                }
                abstractC6239mMo26975y.mo26955Q();
            }
            return null;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // hn.AbstractC6234h
        @InterfaceC6232f
        @Nullable
        public UiComponentError fromJson(@NotNull AbstractC6239m abstractC6239m) {
            C6249w c6249wM27080d = new C6249w.b().m27080d();
            String jsonType = getJsonType(abstractC6239m);
            if (jsonType == null) {
                return null;
            }
            int iHashCode = jsonType.hashCode();
            if (iHashCode != -816959144) {
                if (iHashCode != -212588636) {
                    if (iHashCode == 1658531967 && jsonType.equals(InputAddress.type)) {
                        return (UiComponentError) c6249wM27080d.m27071c(UiInputAddressComponentError.class).fromJson(abstractC6239m);
                    }
                } else if (jsonType.equals(InputInternationalDb.type)) {
                    return (UiComponentError) c6249wM27080d.m27071c(UiInputInternationalDbComponentError.class).fromJson(abstractC6239m);
                }
            } else if (jsonType.equals("gov_id_nfc")) {
                return (UiComponentError) c6249wM27080d.m27071c(UiGovernmentIdNfcScanComponentError.class).fromJson(abstractC6239m);
            }
            return (UiComponentError) c6249wM27080d.m27071c(UiInputComponentError.class).fromJson(abstractC6239m);
        }

        @Override // hn.AbstractC6234h
        @InterfaceC6252z
        public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable UiComponentError uiComponentError) {
            C6249w c6249wM27080d = new C6249w.b().m27080d();
            if (uiComponentError instanceof UiGovernmentIdNfcScanComponentError) {
                c6249wM27080d.m27071c(UiGovernmentIdNfcScanComponentError.class).toJson(abstractC6246t, uiComponentError);
                return;
            }
            if (uiComponentError instanceof UiInputAddressComponentError) {
                c6249wM27080d.m27071c(UiInputAddressComponentError.class).toJson(abstractC6246t, uiComponentError);
                return;
            }
            if (uiComponentError instanceof UiInputComponentError) {
                c6249wM27080d.m27071c(UiInputComponentError.class).toJson(abstractC6246t, uiComponentError);
            } else if (uiComponentError instanceof UiInputInternationalDbComponentError) {
                c6249wM27080d.m27071c(UiInputInternationalDbComponentError.class).toJson(abstractC6246t, uiComponentError);
            } else {
                if (uiComponentError != null) {
                    throw new C13944l();
                }
                abstractC6246t.mo27015p();
            }
        }
    }

    @InterfaceC6235i(generateAdapter = true)
    public static final class UiInputAddressComponentError extends UiComponentError implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<UiInputAddressComponentError> CREATOR = new Creator();

        @NotNull
        private Map<String, String> message;

        @NotNull
        private final String name;

        @NotNull
        private final String type;

        public static final class Creator implements Parcelable.Creator<UiInputAddressComponentError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UiInputAddressComponentError createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new UiInputAddressComponentError(string, string2, linkedHashMap);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UiInputAddressComponentError[] newArray(int i10) {
                return new UiInputAddressComponentError[i10];
            }
        }

        public UiInputAddressComponentError(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
            super(null);
            this.name = str;
            this.type = str2;
            this.message = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiInputAddressComponentError copy$default(UiInputAddressComponentError uiInputAddressComponentError, String str, String str2, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uiInputAddressComponentError.name;
            }
            if ((i10 & 2) != 0) {
                str2 = uiInputAddressComponentError.type;
            }
            if ((i10 & 4) != 0) {
                map = uiInputAddressComponentError.message;
            }
            return uiInputAddressComponentError.copy(str, str2, map);
        }

        @NotNull
        public final String component1() {
            return this.name;
        }

        @NotNull
        public final String component2() {
            return this.type;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.message;
        }

        @NotNull
        public final UiInputAddressComponentError copy(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
            return new UiInputAddressComponentError(str, str2, map);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiInputAddressComponentError)) {
                return false;
            }
            UiInputAddressComponentError uiInputAddressComponentError = (UiInputAddressComponentError) obj;
            return Intrinsics.m30301c(this.name, uiInputAddressComponentError.name) && Intrinsics.m30301c(this.type, uiInputAddressComponentError.type) && Intrinsics.m30301c(this.message, uiInputAddressComponentError.message);
        }

        @NotNull
        public final Map<String, String> getMessage() {
            return this.message;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        @NotNull
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode();
        }

        public final void setMessage(@NotNull Map<String, String> map) {
            this.message = map;
        }

        @NotNull
        public String toString() {
            return "UiInputAddressComponentError(name=" + this.name + ", type=" + this.type + ", message=" + this.message + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.name);
            parcel.writeString(this.type);
            Map<String, String> map = this.message;
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeString(entry.getValue());
            }
        }
    }

    @InterfaceC6235i(generateAdapter = true)
    public static final class UiInputComponentError extends UiComponentError implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<UiInputComponentError> CREATOR = new Creator();

        @NotNull
        private final String message;

        @NotNull
        private final String name;

        @NotNull
        private final String type;

        public static final class Creator implements Parcelable.Creator<UiInputComponentError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UiInputComponentError createFromParcel(Parcel parcel) {
                return new UiInputComponentError(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UiInputComponentError[] newArray(int i10) {
                return new UiInputComponentError[i10];
            }
        }

        public UiInputComponentError(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(null);
            this.name = str;
            this.type = str2;
            this.message = str3;
        }

        public static /* synthetic */ UiInputComponentError copy$default(UiInputComponentError uiInputComponentError, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uiInputComponentError.name;
            }
            if ((i10 & 2) != 0) {
                str2 = uiInputComponentError.type;
            }
            if ((i10 & 4) != 0) {
                str3 = uiInputComponentError.message;
            }
            return uiInputComponentError.copy(str, str2, str3);
        }

        @NotNull
        public final String component1() {
            return this.name;
        }

        @NotNull
        public final String component2() {
            return this.type;
        }

        @NotNull
        public final String component3() {
            return this.message;
        }

        @NotNull
        public final UiInputComponentError copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            return new UiInputComponentError(str, str2, str3);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiInputComponentError)) {
                return false;
            }
            UiInputComponentError uiInputComponentError = (UiInputComponentError) obj;
            return Intrinsics.m30301c(this.name, uiInputComponentError.name) && Intrinsics.m30301c(this.type, uiInputComponentError.type) && Intrinsics.m30301c(this.message, uiInputComponentError.message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        @NotNull
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "UiInputComponentError(name=" + this.name + ", type=" + this.type + ", message=" + this.message + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.name);
            parcel.writeString(this.type);
            parcel.writeString(this.message);
        }
    }

    @InterfaceC6235i(generateAdapter = true)
    public static final class UiInputInternationalDbComponentError extends UiComponentError implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<UiInputInternationalDbComponentError> CREATOR = new Creator();

        @NotNull
        private Map<String, String> message;

        @NotNull
        private final String name;

        @NotNull
        private final String type;

        public static final class Creator implements Parcelable.Creator<UiInputInternationalDbComponentError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UiInputInternationalDbComponentError createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new UiInputInternationalDbComponentError(string, string2, linkedHashMap);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UiInputInternationalDbComponentError[] newArray(int i10) {
                return new UiInputInternationalDbComponentError[i10];
            }
        }

        public UiInputInternationalDbComponentError(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
            super(null);
            this.name = str;
            this.type = str2;
            this.message = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiInputInternationalDbComponentError copy$default(UiInputInternationalDbComponentError uiInputInternationalDbComponentError, String str, String str2, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uiInputInternationalDbComponentError.name;
            }
            if ((i10 & 2) != 0) {
                str2 = uiInputInternationalDbComponentError.type;
            }
            if ((i10 & 4) != 0) {
                map = uiInputInternationalDbComponentError.message;
            }
            return uiInputInternationalDbComponentError.copy(str, str2, map);
        }

        @NotNull
        public final String component1() {
            return this.name;
        }

        @NotNull
        public final String component2() {
            return this.type;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.message;
        }

        @NotNull
        public final UiInputInternationalDbComponentError copy(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
            return new UiInputInternationalDbComponentError(str, str2, map);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiInputInternationalDbComponentError)) {
                return false;
            }
            UiInputInternationalDbComponentError uiInputInternationalDbComponentError = (UiInputInternationalDbComponentError) obj;
            return Intrinsics.m30301c(this.name, uiInputInternationalDbComponentError.name) && Intrinsics.m30301c(this.type, uiInputInternationalDbComponentError.type) && Intrinsics.m30301c(this.message, uiInputInternationalDbComponentError.message);
        }

        @NotNull
        public final Map<String, String> getMessage() {
            return this.message;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        @NotNull
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode();
        }

        public final void setMessage(@NotNull Map<String, String> map) {
            this.message = map;
        }

        @NotNull
        public String toString() {
            return "UiInputInternationalDbComponentError(name=" + this.name + ", type=" + this.type + ", message=" + this.message + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.name);
            parcel.writeString(this.type);
            Map<String, String> map = this.message;
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeString(entry.getValue());
            }
        }
    }

    public /* synthetic */ UiComponentError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getName();

    @NotNull
    public abstract String getType();

    @InterfaceC6235i(generateAdapter = true)
    public static final class UiGovernmentIdNfcScanComponentError extends UiComponentError implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<UiGovernmentIdNfcScanComponentError> CREATOR = new Creator();

        @NotNull
        private Map<String, String> message;

        @NotNull
        private final String name;

        @NotNull
        private final String type;

        public static final class Creator implements Parcelable.Creator<UiGovernmentIdNfcScanComponentError> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UiGovernmentIdNfcScanComponentError createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new UiGovernmentIdNfcScanComponentError(string, string2, linkedHashMap);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UiGovernmentIdNfcScanComponentError[] newArray(int i10) {
                return new UiGovernmentIdNfcScanComponentError[i10];
            }
        }

        public /* synthetic */ UiGovernmentIdNfcScanComponentError(String str, String str2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? "gov_id_nfc" : str2, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiGovernmentIdNfcScanComponentError copy$default(UiGovernmentIdNfcScanComponentError uiGovernmentIdNfcScanComponentError, String str, String str2, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uiGovernmentIdNfcScanComponentError.name;
            }
            if ((i10 & 2) != 0) {
                str2 = uiGovernmentIdNfcScanComponentError.type;
            }
            if ((i10 & 4) != 0) {
                map = uiGovernmentIdNfcScanComponentError.message;
            }
            return uiGovernmentIdNfcScanComponentError.copy(str, str2, map);
        }

        @NotNull
        public final String component1() {
            return this.name;
        }

        @NotNull
        public final String component2() {
            return this.type;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.message;
        }

        @NotNull
        public final UiGovernmentIdNfcScanComponentError copy(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
            return new UiGovernmentIdNfcScanComponentError(str, str2, map);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiGovernmentIdNfcScanComponentError)) {
                return false;
            }
            UiGovernmentIdNfcScanComponentError uiGovernmentIdNfcScanComponentError = (UiGovernmentIdNfcScanComponentError) obj;
            return Intrinsics.m30301c(this.name, uiGovernmentIdNfcScanComponentError.name) && Intrinsics.m30301c(this.type, uiGovernmentIdNfcScanComponentError.type) && Intrinsics.m30301c(this.message, uiGovernmentIdNfcScanComponentError.message);
        }

        @NotNull
        public final Map<String, String> getMessage() {
            return this.message;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError
        @NotNull
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + this.message.hashCode();
        }

        public final void setMessage(@NotNull Map<String, String> map) {
            this.message = map;
        }

        @NotNull
        public String toString() {
            return "UiGovernmentIdNfcScanComponentError(name=" + this.name + ", type=" + this.type + ", message=" + this.message + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.name);
            parcel.writeString(this.type);
            Map<String, String> map = this.message;
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeString(entry.getValue());
            }
        }

        public UiGovernmentIdNfcScanComponentError(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
            super(null);
            this.name = str;
            this.type = str2;
            this.message = map;
        }
    }

    private UiComponentError() {
    }
}
