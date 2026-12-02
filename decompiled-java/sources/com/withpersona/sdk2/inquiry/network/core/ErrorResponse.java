package com.withpersona.sdk2.inquiry.network.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import hn.InterfaceC6235i;
import in.C6622b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mv.AbstractC8403i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC6235i(generateAdapter = true)
public final class ErrorResponse {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private final List<Error> errors;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ErrorResponse create(@Nullable String str) {
            return new ErrorResponse(C7218o.m30201d(new Error.UnknownError(str, null)));
        }

        @NotNull
        public final AbstractC6234h.e getAdapter() {
            return ErrorJsonAdapterFactory.INSTANCE;
        }

        private Companion() {
        }
    }

    public static abstract class Error implements Parcelable {

        @InterfaceC6235i(generateAdapter = true)
        public static final class FieldNotFoundError extends Error {

            @NotNull
            public static final Parcelable.Creator<FieldNotFoundError> CREATOR = new Creator();

            @Nullable
            private final String details;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<FieldNotFoundError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final FieldNotFoundError createFromParcel(Parcel parcel) {
                    return new FieldNotFoundError(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final FieldNotFoundError[] newArray(int i10) {
                    return new FieldNotFoundError[i10];
                }
            }

            public FieldNotFoundError(@Nullable String str, @Nullable String str2) {
                super(null);
                this.title = str;
                this.details = str2;
            }

            public static /* synthetic */ FieldNotFoundError copy$default(FieldNotFoundError fieldNotFoundError, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = fieldNotFoundError.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = fieldNotFoundError.details;
                }
                return fieldNotFoundError.copy(str, str2);
            }

            @Nullable
            public final String component1() {
                return this.title;
            }

            @Nullable
            public final String component2() {
                return this.details;
            }

            @NotNull
            public final FieldNotFoundError copy(@Nullable String str, @Nullable String str2) {
                return new FieldNotFoundError(str, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FieldNotFoundError)) {
                    return false;
                }
                FieldNotFoundError fieldNotFoundError = (FieldNotFoundError) obj;
                return Intrinsics.m30301c(this.title, fieldNotFoundError.title) && Intrinsics.m30301c(this.details, fieldNotFoundError.details);
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getDescription() {
                return this.details;
            }

            @Nullable
            public final String getDetails() {
                return this.details;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.details;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "FieldNotFoundError(title=" + this.title + ", details=" + this.details + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                parcel.writeString(this.details);
            }
        }

        @InterfaceC6235i(generateAdapter = true)
        public static final class InactiveTemplateError extends Error {

            @NotNull
            public static final Parcelable.Creator<InactiveTemplateError> CREATOR = new Creator();

            @Nullable
            private final String details;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<InactiveTemplateError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InactiveTemplateError createFromParcel(Parcel parcel) {
                    return new InactiveTemplateError(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InactiveTemplateError[] newArray(int i10) {
                    return new InactiveTemplateError[i10];
                }
            }

            public InactiveTemplateError(@Nullable String str, @Nullable String str2) {
                super(null);
                this.title = str;
                this.details = str2;
            }

            public static /* synthetic */ InactiveTemplateError copy$default(InactiveTemplateError inactiveTemplateError, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = inactiveTemplateError.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = inactiveTemplateError.details;
                }
                return inactiveTemplateError.copy(str, str2);
            }

            @Nullable
            public final String component1() {
                return this.title;
            }

            @Nullable
            public final String component2() {
                return this.details;
            }

            @NotNull
            public final InactiveTemplateError copy(@Nullable String str, @Nullable String str2) {
                return new InactiveTemplateError(str, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof InactiveTemplateError)) {
                    return false;
                }
                InactiveTemplateError inactiveTemplateError = (InactiveTemplateError) obj;
                return Intrinsics.m30301c(this.title, inactiveTemplateError.title) && Intrinsics.m30301c(this.details, inactiveTemplateError.details);
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getDescription() {
                return this.details;
            }

            @Nullable
            public final String getDetails() {
                return this.details;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.details;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "InactiveTemplateError(title=" + this.title + ", details=" + this.details + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                parcel.writeString(this.details);
            }
        }

        @InterfaceC6235i(generateAdapter = true)
        public static final class InconsistentTransitionError extends Error {

            @NotNull
            public static final Parcelable.Creator<InconsistentTransitionError> CREATOR = new Creator();

            @Nullable
            private final String details;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<InconsistentTransitionError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InconsistentTransitionError createFromParcel(Parcel parcel) {
                    return new InconsistentTransitionError(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InconsistentTransitionError[] newArray(int i10) {
                    return new InconsistentTransitionError[i10];
                }
            }

            public InconsistentTransitionError(@Nullable String str, @Nullable String str2) {
                super(null);
                this.title = str;
                this.details = str2;
            }

            public static /* synthetic */ InconsistentTransitionError copy$default(InconsistentTransitionError inconsistentTransitionError, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = inconsistentTransitionError.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = inconsistentTransitionError.details;
                }
                return inconsistentTransitionError.copy(str, str2);
            }

            @Nullable
            public final String component1() {
                return this.title;
            }

            @Nullable
            public final String component2() {
                return this.details;
            }

            @NotNull
            public final InconsistentTransitionError copy(@Nullable String str, @Nullable String str2) {
                return new InconsistentTransitionError(str, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof InconsistentTransitionError)) {
                    return false;
                }
                InconsistentTransitionError inconsistentTransitionError = (InconsistentTransitionError) obj;
                return Intrinsics.m30301c(this.title, inconsistentTransitionError.title) && Intrinsics.m30301c(this.details, inconsistentTransitionError.details);
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getDescription() {
                return this.details;
            }

            @Nullable
            public final String getDetails() {
                return this.details;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.details;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "InconsistentTransitionError(title=" + this.title + ", details=" + this.details + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                parcel.writeString(this.details);
            }
        }

        @InterfaceC6235i(generateAdapter = true)
        public static final class InvalidConfigError extends Error {

            @NotNull
            public static final Parcelable.Creator<InvalidConfigError> CREATOR = new Creator();

            @Nullable
            private final String details;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<InvalidConfigError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InvalidConfigError createFromParcel(Parcel parcel) {
                    return new InvalidConfigError(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InvalidConfigError[] newArray(int i10) {
                    return new InvalidConfigError[i10];
                }
            }

            public InvalidConfigError(@Nullable String str, @Nullable String str2) {
                super(null);
                this.title = str;
                this.details = str2;
            }

            public static /* synthetic */ InvalidConfigError copy$default(InvalidConfigError invalidConfigError, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = invalidConfigError.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = invalidConfigError.details;
                }
                return invalidConfigError.copy(str, str2);
            }

            @Nullable
            public final String component1() {
                return this.title;
            }

            @Nullable
            public final String component2() {
                return this.details;
            }

            @NotNull
            public final InvalidConfigError copy(@Nullable String str, @Nullable String str2) {
                return new InvalidConfigError(str, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof InvalidConfigError)) {
                    return false;
                }
                InvalidConfigError invalidConfigError = (InvalidConfigError) obj;
                return Intrinsics.m30301c(this.title, invalidConfigError.title) && Intrinsics.m30301c(this.details, invalidConfigError.details);
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getDescription() {
                return this.details;
            }

            @Nullable
            public final String getDetails() {
                return this.details;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.details;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "InvalidConfigError(title=" + this.title + ", details=" + this.details + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                parcel.writeString(this.details);
            }
        }

        @InterfaceC6235i(generateAdapter = true)
        public static final class InvalidFieldValueError extends Error {

            @NotNull
            public static final Parcelable.Creator<InvalidFieldValueError> CREATOR = new Creator();

            @Nullable
            private final Map<String, UiComponentError> details;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<InvalidFieldValueError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InvalidFieldValueError createFromParcel(Parcel parcel) {
                    LinkedHashMap linkedHashMap;
                    String string = parcel.readString();
                    if (parcel.readInt() == 0) {
                        linkedHashMap = null;
                    } else {
                        int i10 = parcel.readInt();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(i10);
                        for (int i11 = 0; i11 != i10; i11++) {
                            linkedHashMap2.put(parcel.readString(), parcel.readParcelable(InvalidFieldValueError.class.getClassLoader()));
                        }
                        linkedHashMap = linkedHashMap2;
                    }
                    return new InvalidFieldValueError(string, linkedHashMap);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final InvalidFieldValueError[] newArray(int i10) {
                    return new InvalidFieldValueError[i10];
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public InvalidFieldValueError(@Nullable String str, @Nullable Map<String, ? extends UiComponentError> map) {
                super(null);
                this.title = str;
                this.details = map;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @NotNull
            public String getDescription() {
                Set<String> setKeySet;
                StringBuilder sb2 = new StringBuilder("Invalid value(s) on field(s) ");
                Map<String, UiComponentError> map = this.details;
                sb2.append((map == null || (setKeySet = map.keySet()) == null) ? null : CollectionsKt.m30042m0(setKeySet, null, null, null, 0, null, null, 63, null));
                sb2.append(".");
                return sb2.toString();
            }

            @Nullable
            public final Map<String, UiComponentError> getDetails() {
                return this.details;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                Map<String, UiComponentError> map = this.details;
                if (map == null) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(1);
                parcel.writeInt(map.size());
                for (Map.Entry<String, UiComponentError> entry : map.entrySet()) {
                    parcel.writeString(entry.getKey());
                    parcel.writeParcelable(entry.getValue(), i10);
                }
            }
        }

        @InterfaceC6235i(generateAdapter = true)
        public static final class RateLimitExceededError extends Error {

            @NotNull
            public static final Parcelable.Creator<RateLimitExceededError> CREATOR = new Creator();

            @Nullable
            private final String details;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<RateLimitExceededError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final RateLimitExceededError createFromParcel(Parcel parcel) {
                    return new RateLimitExceededError(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final RateLimitExceededError[] newArray(int i10) {
                    return new RateLimitExceededError[i10];
                }
            }

            public RateLimitExceededError(@Nullable String str, @Nullable String str2) {
                super(null);
                this.title = str;
                this.details = str2;
            }

            public static /* synthetic */ RateLimitExceededError copy$default(RateLimitExceededError rateLimitExceededError, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = rateLimitExceededError.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = rateLimitExceededError.details;
                }
                return rateLimitExceededError.copy(str, str2);
            }

            @Nullable
            public final String component1() {
                return this.title;
            }

            @Nullable
            public final String component2() {
                return this.details;
            }

            @NotNull
            public final RateLimitExceededError copy(@Nullable String str, @Nullable String str2) {
                return new RateLimitExceededError(str, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RateLimitExceededError)) {
                    return false;
                }
                RateLimitExceededError rateLimitExceededError = (RateLimitExceededError) obj;
                return Intrinsics.m30301c(this.title, rateLimitExceededError.title) && Intrinsics.m30301c(this.details, rateLimitExceededError.details);
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getDescription() {
                return this.details;
            }

            @Nullable
            public final String getDetails() {
                return this.details;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.details;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "RateLimitExceededError(title=" + this.title + ", details=" + this.details + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                parcel.writeString(this.details);
            }
        }

        @InterfaceC6235i(generateAdapter = true)
        public static final class TransitionFromTerminalStateError extends Error {

            @NotNull
            public static final Parcelable.Creator<TransitionFromTerminalStateError> CREATOR = new Creator();

            @Nullable
            private final String details;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<TransitionFromTerminalStateError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final TransitionFromTerminalStateError createFromParcel(Parcel parcel) {
                    return new TransitionFromTerminalStateError(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final TransitionFromTerminalStateError[] newArray(int i10) {
                    return new TransitionFromTerminalStateError[i10];
                }
            }

            public TransitionFromTerminalStateError(@Nullable String str, @Nullable String str2) {
                super(null);
                this.title = str;
                this.details = str2;
            }

            public static /* synthetic */ TransitionFromTerminalStateError copy$default(TransitionFromTerminalStateError transitionFromTerminalStateError, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = transitionFromTerminalStateError.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = transitionFromTerminalStateError.details;
                }
                return transitionFromTerminalStateError.copy(str, str2);
            }

            @Nullable
            public final String component1() {
                return this.title;
            }

            @Nullable
            public final String component2() {
                return this.details;
            }

            @NotNull
            public final TransitionFromTerminalStateError copy(@Nullable String str, @Nullable String str2) {
                return new TransitionFromTerminalStateError(str, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TransitionFromTerminalStateError)) {
                    return false;
                }
                TransitionFromTerminalStateError transitionFromTerminalStateError = (TransitionFromTerminalStateError) obj;
                return Intrinsics.m30301c(this.title, transitionFromTerminalStateError.title) && Intrinsics.m30301c(this.details, transitionFromTerminalStateError.details);
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getDescription() {
                return this.details;
            }

            @Nullable
            public final String getDetails() {
                return this.details;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.details;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "TransitionFromTerminalStateError(title=" + this.title + ", details=" + this.details + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                parcel.writeString(this.details);
            }
        }

        @InterfaceC6235i(generateAdapter = true)
        public static final class UnauthenticatedError extends Error {

            @NotNull
            public static final Parcelable.Creator<UnauthenticatedError> CREATOR = new Creator();

            @Nullable
            private final String details;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<UnauthenticatedError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final UnauthenticatedError createFromParcel(Parcel parcel) {
                    return new UnauthenticatedError(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final UnauthenticatedError[] newArray(int i10) {
                    return new UnauthenticatedError[i10];
                }
            }

            public UnauthenticatedError(@Nullable String str, @Nullable String str2) {
                super(null);
                this.title = str;
                this.details = str2;
            }

            public static /* synthetic */ UnauthenticatedError copy$default(UnauthenticatedError unauthenticatedError, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = unauthenticatedError.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = unauthenticatedError.details;
                }
                return unauthenticatedError.copy(str, str2);
            }

            @Nullable
            public final String component1() {
                return this.title;
            }

            @Nullable
            public final String component2() {
                return this.details;
            }

            @NotNull
            public final UnauthenticatedError copy(@Nullable String str, @Nullable String str2) {
                return new UnauthenticatedError(str, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UnauthenticatedError)) {
                    return false;
                }
                UnauthenticatedError unauthenticatedError = (UnauthenticatedError) obj;
                return Intrinsics.m30301c(this.title, unauthenticatedError.title) && Intrinsics.m30301c(this.details, unauthenticatedError.details);
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getDescription() {
                return this.details;
            }

            @Nullable
            public final String getDetails() {
                return this.details;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.details;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "UnauthenticatedError(title=" + this.title + ", details=" + this.details + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                parcel.writeString(this.details);
            }
        }

        @InterfaceC6235i(generateAdapter = true)
        public static final class UnknownError extends Error {

            @NotNull
            public static final Parcelable.Creator<UnknownError> CREATOR = new Creator();

            @Nullable
            private transient AbstractC8403i0 errorBody;

            @Nullable
            private final String originalCode;

            @Nullable
            private final String title;

            public static final class Creator implements Parcelable.Creator<UnknownError> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final UnknownError createFromParcel(Parcel parcel) {
                    return new UnknownError(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final UnknownError[] newArray(int i10) {
                    return new UnknownError[i10];
                }
            }

            public UnknownError(@Nullable String str, @Nullable String str2) {
                super(null);
                this.title = str;
                this.originalCode = str2;
            }

            public static /* synthetic */ UnknownError copy$default(UnknownError unknownError, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = unknownError.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = unknownError.originalCode;
                }
                return unknownError.copy(str, str2);
            }

            public static /* synthetic */ void getErrorBody$annotations() {
            }

            @Nullable
            public final String component1() {
                return this.title;
            }

            @Nullable
            public final String component2() {
                return this.originalCode;
            }

            @NotNull
            public final UnknownError copy(@Nullable String str, @Nullable String str2) {
                return new UnknownError(str, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UnknownError)) {
                    return false;
                }
                UnknownError unknownError = (UnknownError) obj;
                return Intrinsics.m30301c(this.title, unknownError.title) && Intrinsics.m30301c(this.originalCode, unknownError.originalCode);
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getDescription() {
                return getTitle();
            }

            @Nullable
            public final AbstractC8403i0 getErrorBody() {
                return this.errorBody;
            }

            @Nullable
            public final String getOriginalCode() {
                return this.originalCode;
            }

            @Override // com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error
            @Nullable
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.originalCode;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public final void setErrorBody(@Nullable AbstractC8403i0 abstractC8403i0) {
                this.errorBody = abstractC8403i0;
            }

            @NotNull
            public String toString() {
                return "UnknownError(title=" + this.title + ", originalCode=" + this.originalCode + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel parcel, int i10) {
                parcel.writeString(this.title);
                parcel.writeString(this.originalCode);
            }
        }

        public /* synthetic */ Error(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public abstract String getDescription();

        @Nullable
        public abstract String getTitle();

        private Error() {
        }
    }

    public static final class ErrorJsonAdapterFactory implements AbstractC6234h.e {

        @NotNull
        public static final ErrorJsonAdapterFactory INSTANCE = new ErrorJsonAdapterFactory();

        @NotNull
        private static final String LABEL_KEY = "code";
        private static final C6622b<Error> adapterFactory = C6622b.m28031b(Error.class, LABEL_KEY).m28035e(Error.InactiveTemplateError.class, "inactive_template_error").m28035e(Error.InvalidConfigError.class, "invalid_config").m28035e(Error.UnauthenticatedError.class, "unauthenticated").m28035e(Error.InconsistentTransitionError.class, "inconsistent_transition_error").m28035e(Error.TransitionFromTerminalStateError.class, "transition_from_terminal_state_error").m28035e(Error.FieldNotFoundError.class, "field_not_found_error").m28035e(Error.RateLimitExceededError.class, "rate_limit_exceeded").m28035e(Error.InvalidFieldValueError.class, "invalid_field_value_error").m28035e(Error.UnknownError.class, "unknown_error").m28034d(UnknownErrorAdapter.INSTANCE);

        private ErrorJsonAdapterFactory() {
        }

        @Override // hn.AbstractC6234h.e
        @Nullable
        public AbstractC6234h<?> create(@NotNull Type type, @NotNull Set<? extends Annotation> set, @NotNull C6249w c6249w) {
            final AbstractC6234h<?> abstractC6234hCreate = adapterFactory.create(type, set, c6249w);
            if (abstractC6234hCreate == null) {
                return null;
            }
            return new AbstractC6234h<Error>(abstractC6234hCreate) { // from class: com.withpersona.sdk2.inquiry.network.core.ErrorResponse$ErrorJsonAdapterFactory$create$1
                private final AbstractC6234h<ErrorResponse.Error> errorAdapter;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.errorAdapter = abstractC6234hCreate;
                }

                public static /* synthetic */ void getErrorAdapter$annotations() {
                }

                public final AbstractC6234h<ErrorResponse.Error> getErrorAdapter() {
                    return this.errorAdapter;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // hn.AbstractC6234h
                public ErrorResponse.Error fromJson(AbstractC6239m abstractC6239m) {
                    return ErrorResponse.ErrorJsonAdapterFactory.INSTANCE.hasLabel(abstractC6239m.mo26975y()) ? this.errorAdapter.fromJson(abstractC6239m) : ErrorResponse.UnknownErrorAdapter.INSTANCE.fromJson(abstractC6239m);
                }

                @Override // hn.AbstractC6234h
                public void toJson(AbstractC6246t abstractC6246t, ErrorResponse.Error error) {
                    this.errorAdapter.toJson(abstractC6246t, error);
                }
            }.nullSafe();
        }

        public final boolean hasLabel(@NotNull AbstractC6239m abstractC6239m) {
            abstractC6239m.mo26959b();
            while (abstractC6239m.mo26963f()) {
                if (Intrinsics.m30301c(abstractC6239m.mo26969o(), LABEL_KEY)) {
                    return true;
                }
                abstractC6239m.mo26955Q();
            }
            return false;
        }
    }

    public static final class UnknownErrorAdapter extends AbstractC6234h<Error.UnknownError> {

        @NotNull
        public static final UnknownErrorAdapter INSTANCE = new UnknownErrorAdapter();

        private UnknownErrorAdapter() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // hn.AbstractC6234h
        @NotNull
        public Error.UnknownError fromJson(@NotNull AbstractC6239m abstractC6239m) {
            abstractC6239m.mo26959b();
            String strNextStringOrNull = null;
            String strNextStringOrNull2 = null;
            while (abstractC6239m.mo26963f()) {
                String strMo26969o = abstractC6239m.mo26969o();
                if (Intrinsics.m30301c(strMo26969o, "code")) {
                    strNextStringOrNull2 = JsonReaderUtilsKt.nextStringOrNull(abstractC6239m);
                } else if (Intrinsics.m30301c(strMo26969o, Title.type)) {
                    strNextStringOrNull = JsonReaderUtilsKt.nextStringOrNull(abstractC6239m);
                } else {
                    abstractC6239m.mo26955Q();
                }
            }
            abstractC6239m.mo26961d();
            return new Error.UnknownError(strNextStringOrNull, strNextStringOrNull2);
        }

        @Override // hn.AbstractC6234h
        public void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable Error.UnknownError unknownError) {
            abstractC6246t.mo27005c();
            abstractC6246t.mo27014o("originalCode");
            abstractC6246t.mo27001Q(unknownError != null ? unknownError.getOriginalCode() : null);
            abstractC6246t.mo27014o(Title.type);
            abstractC6246t.mo27001Q(unknownError != null ? unknownError.getTitle() : null);
            abstractC6246t.mo27011g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ErrorResponse(@Nullable List<? extends Error> list) {
        this.errors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorResponse copy$default(ErrorResponse errorResponse, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = errorResponse.errors;
        }
        return errorResponse.copy(list);
    }

    @Nullable
    public final List<Error> component1() {
        return this.errors;
    }

    @NotNull
    public final ErrorResponse copy(@Nullable List<? extends Error> list) {
        return new ErrorResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ErrorResponse) && Intrinsics.m30301c(this.errors, ((ErrorResponse) obj).errors);
    }

    @Nullable
    public final List<Error> getErrors() {
        return this.errors;
    }

    public int hashCode() {
        List<Error> list = this.errors;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final /* synthetic */ <T extends Error> boolean isAnyError() {
        List<Error> errors = getErrors();
        if (errors == null || errors.isEmpty()) {
            return false;
        }
        for (Error error : errors) {
            Intrinsics.m30307i(3, "T");
            if (error != null) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        return "ErrorResponse(errors=" + this.errors + ")";
    }
}
