package com.withpersona.sdk2.inquiry.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.FieldMapping;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.network.dto.CheckInquiryResponse;
import com.withpersona.sdk2.inquiry.p056ui.network.ComponentParam;
import com.withpersona.sdk2.inquiry.p056ui.network.TransitionInquiryRequest;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import hr.InquirySessionConfig;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ls.InterfaceC7689j;
import mv.C8391c0;
import np.C8961q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p397qr.InterfaceC10529x5;
import p445sw.C11157x;
import p485up.C11846a;
import p485up.InterfaceC11868w;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import so.InterfaceC11070a;
import to.C11430e;
import to.C11445t;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003 $<B\u0081\u0001\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010!R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006="}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/x;", "Lls/j;", "Lcom/withpersona/sdk2/inquiry/internal/x$b;", BuildConfig.FLAVOR, "sessionToken", "trackingEventsUrl", "inquiryId", "shareToken", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/FieldMapping;", "fieldMappings", "Lhr/g;", "inquirySessionConfig", "Lcom/withpersona/sdk2/inquiry/internal/x$c;", "transitionData", "Lup/w;", "service", "Lso/a;", "fallbackModeManager", "Lnp/q0;", "uiStepSavedStateHelper", "Lto/e;", "featureFlagManager", "Landroid/content/Context;", "applicationContext", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lhr/g;Lcom/withpersona/sdk2/inquiry/internal/x$c;Lup/w;Lso/a;Lnp/q0;Lto/e;Landroid/content/Context;)V", "Ldv/h;", "run", "()Ldv/h;", "s", "r", "b", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "c", "d", "o", "e", "f", "Ljava/util/List;", "g", "Lhr/g;", "h", "Lcom/withpersona/sdk2/inquiry/internal/x$c;", "i", "Lup/w;", "j", "Lso/a;", "k", "Lnp/q0;", "l", "Lto/e;", "m", "Landroid/content/Context;", BuildConfig.FLAVOR, "q", "()Z", "useMultipartTransition", "a", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3281x implements InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String sessionToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String trackingEventsUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String inquiryId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final String shareToken;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<FieldMapping> fieldMappings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InquirySessionConfig inquirySessionConfig;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final TransitionData transitionData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11868w service;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11070a fallbackModeManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C8961q0 uiStepSavedStateHelper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$a */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JY\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/x$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "trackingEventsUrl", "inquiryId", "shareToken", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/FieldMapping;", "fieldMappings", "Lhr/g;", "inquirySessionConfig", "Lcom/withpersona/sdk2/inquiry/internal/x$c;", "transitionData", "Lcom/withpersona/sdk2/inquiry/internal/x;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lhr/g;Lcom/withpersona/sdk2/inquiry/internal/x$c;)Lcom/withpersona/sdk2/inquiry/internal/x;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C3281x mo17538a(@NotNull String sessionToken, @Nullable String trackingEventsUrl, @NotNull String inquiryId, @Nullable String shareToken, @NotNull List<FieldMapping> fieldMappings, @NotNull InquirySessionConfig inquirySessionConfig, @NotNull TransitionData transitionData);
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/x$b;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "Lcom/withpersona/sdk2/inquiry/internal/x$b$a;", "Lcom/withpersona/sdk2/inquiry/internal/x$b$b;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$b$a, reason: from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/x$b$a;", "Lcom/withpersona/sdk2/inquiry/internal/x$b;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Error extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull InternalErrorInfo cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m30301c(this.cause, ((Error) other).cause);
            }

            public int hashCode() {
                return this.cause.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(cause=" + this.cause + ")";
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$b$b, reason: collision with other inner class name and from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/x$b$b;", "Lcom/withpersona/sdk2/inquiry/internal/x$b;", "Lcom/withpersona/sdk2/inquiry/internal/j;", "nextState", "<init>", "(Lcom/withpersona/sdk2/inquiry/internal/j;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/withpersona/sdk2/inquiry/internal/j;", "()Lcom/withpersona/sdk2/inquiry/internal/j;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Success extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final AbstractC3251j nextState;

            public Success(@Nullable AbstractC3251j abstractC3251j) {
                super(null);
                this.nextState = abstractC3251j;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final AbstractC3251j getNextState() {
                return this.nextState;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.m30301c(this.nextState, ((Success) other).nextState);
            }

            public int hashCode() {
                AbstractC3251j abstractC3251j = this.nextState;
                if (abstractC3251j == null) {
                    return 0;
                }
                return abstractC3251j.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(nextState=" + this.nextState + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$c, reason: from toString */
    @Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\"R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0015¨\u0006&"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/x$c;", "Landroid/os/Parcelable;", "Lqr/x5;", "fromComponent", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "componentParams", "fromStep", "<init>", "(Lqr/x5;Ljava/util/Map;Ljava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lqr/x5;", "f", "()Lqr/x5;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "c", "Ljava/lang/String;", "g", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class TransitionData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<TransitionData> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC10529x5 fromComponent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, ComponentParam> componentParams;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fromStep;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<TransitionData> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TransitionData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                InterfaceC10529x5 interfaceC10529x5 = (InterfaceC10529x5) parcel.readParcelable(TransitionData.class.getClassLoader());
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    linkedHashMap.put(parcel.readString(), parcel.readParcelable(TransitionData.class.getClassLoader()));
                }
                return new TransitionData(interfaceC10529x5, linkedHashMap, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TransitionData[] newArray(int i10) {
                return new TransitionData[i10];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TransitionData(@NotNull InterfaceC10529x5 fromComponent, @NotNull Map<String, ? extends ComponentParam> componentParams, @NotNull String fromStep) {
            Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
            Intrinsics.checkNotNullParameter(componentParams, "componentParams");
            Intrinsics.checkNotNullParameter(fromStep, "fromStep");
            this.fromComponent = fromComponent;
            this.componentParams = componentParams;
            this.fromStep = fromStep;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Map<String, ComponentParam> m17541a() {
            return this.componentParams;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransitionData)) {
                return false;
            }
            TransitionData transitionData = (TransitionData) other;
            return Intrinsics.m30301c(this.fromComponent, transitionData.fromComponent) && Intrinsics.m30301c(this.componentParams, transitionData.componentParams) && Intrinsics.m30301c(this.fromStep, transitionData.fromStep);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final InterfaceC10529x5 getFromComponent() {
            return this.fromComponent;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getFromStep() {
            return this.fromStep;
        }

        public int hashCode() {
            return (((this.fromComponent.hashCode() * 31) + this.componentParams.hashCode()) * 31) + this.fromStep.hashCode();
        }

        @NotNull
        public String toString() {
            return "TransitionData(fromComponent=" + this.fromComponent + ", componentParams=" + this.componentParams + ", fromStep=" + this.fromStep + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.fromComponent, flags);
            Map<String, ComponentParam> map = this.componentParams;
            dest.writeInt(map.size());
            for (Map.Entry<String, ComponentParam> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeParcelable(entry.getValue(), flags);
            }
            dest.writeString(this.fromStep);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcom/withpersona/sdk2/inquiry/internal/x$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.TransitionWorker$run$1", m26366f = "TransitionWorker.kt", m26367l = {46, 48}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f14296t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f14297u;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = C3281x.this.new d(interfaceC4681b);
            dVar.f14297u = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
        
            if (p087dv.C3924j.m20016q(r0, r6, r5) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        
            if (p087dv.C3924j.m20016q(r0, r6, r5) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
        
            return r1;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f14297u;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f14296t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                if (C3281x.this.fallbackModeManager.mo42453b()) {
                    InterfaceC3920h interfaceC3920hM17536r = C3281x.this.m17536r();
                    this.f14297u = C6015l.m26378a(interfaceC3922i);
                    this.f14296t = 1;
                } else {
                    InterfaceC3920h interfaceC3920hM17537s = C3281x.this.m17537s();
                    this.f14297u = C6015l.m26378a(interfaceC3922i);
                    this.f14296t = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$e */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcom/withpersona/sdk2/inquiry/internal/x$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.TransitionWorker$runFallbackTransition$1", m26366f = "TransitionWorker.kt", m26367l = {117, 122, 124}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f14299t;

        /* JADX INFO: renamed from: u */
        public Object f14300u;

        /* JADX INFO: renamed from: v */
        public Object f14301v;

        /* JADX INFO: renamed from: w */
        public int f14302w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f14303x;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = C3281x.this.new e(interfaceC4681b);
            eVar.f14303x = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0111, code lost:
        
            if (r1.emit(r4, r17) == r2) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0138, code lost:
        
            if (r1.emit(r5, r17) == r2) goto L31;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo42452a;
            TransitionInquiryRequest transitionInquiryRequest;
            Object obj2;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f14303x;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f14302w;
            if (i10 != 0) {
                if (i10 == 1) {
                    obj2 = this.f14300u;
                    TransitionInquiryRequest transitionInquiryRequest2 = (TransitionInquiryRequest) this.f14299t;
                    C13947o.m52701b(obj);
                    transitionInquiryRequest = transitionInquiryRequest2;
                    objMo42452a = obj;
                } else {
                    if (i10 != 2 && i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            TransitionInquiryRequest.Companion companion = TransitionInquiryRequest.INSTANCE;
            InterfaceC10529x5 fromComponent = C3281x.this.transitionData.getFromComponent();
            Map<String, ComponentParam> mapM17541a = C3281x.this.transitionData.m17541a();
            String fromStep = C3281x.this.transitionData.getFromStep();
            String str = C3281x.this.shareToken;
            List<FieldMapping> list = C3281x.this.fieldMappings;
            ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
            for (FieldMapping fieldMapping : list) {
                arrayList.add(new TransitionInquiryRequest.FieldMapping(fieldMapping.getSourceFieldName(), fieldMapping.getDestinationFieldName()));
            }
            TransitionInquiryRequest transitionInquiryRequestM18236a = companion.m18236a(fromComponent, mapM17541a, fromStep, str, arrayList);
            List<C8391c0.c> listM18227c = C3281x.this.m17535q() ? transitionInquiryRequestM18236a.m18227c(C3281x.this.getInquiryId(), C3281x.this.applicationContext.getContentResolver()) : transitionInquiryRequestM18236a;
            InterfaceC11070a interfaceC11070a = C3281x.this.fallbackModeManager;
            String sessionToken = C3281x.this.getSessionToken();
            this.f14303x = interfaceC3922i;
            this.f14299t = C6015l.m26378a(transitionInquiryRequestM18236a);
            this.f14300u = C6015l.m26378a(listM18227c);
            this.f14302w = 1;
            objMo42452a = interfaceC11070a.mo42452a(sessionToken, listM18227c, this);
            if (objMo42452a != objM24843e) {
                List<C8391c0.c> list2 = listM18227c;
                transitionInquiryRequest = transitionInquiryRequestM18236a;
                obj2 = list2;
            }
            return objM24843e;
            C11157x c11157x = (C11157x) objMo42452a;
            if (c11157x.m43927g()) {
                b.Success success = new b.Success(null);
                this.f14303x = C6015l.m26378a(interfaceC3922i);
                this.f14299t = C6015l.m26378a(transitionInquiryRequest);
                this.f14300u = C6015l.m26378a(obj2);
                this.f14301v = C6015l.m26378a(c11157x);
                this.f14302w = 3;
            } else {
                b.Error error = new b.Error(NetworkUtilsKt.toErrorInfo(c11157x));
                this.f14303x = C6015l.m26378a(interfaceC3922i);
                this.f14299t = C6015l.m26378a(transitionInquiryRequest);
                this.f14300u = C6015l.m26378a(obj2);
                this.f14301v = C6015l.m26378a(c11157x);
                this.f14302w = 2;
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.x$f */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcom/withpersona/sdk2/inquiry/internal/x$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.TransitionWorker$runTransition$1", m26366f = "TransitionWorker.kt", m26367l = {Barcode.FORMAT_EAN_8, 70, 77, 80, 96}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f14305A;

        /* JADX INFO: renamed from: t */
        public Object f14307t;

        /* JADX INFO: renamed from: u */
        public Object f14308u;

        /* JADX INFO: renamed from: v */
        public Object f14309v;

        /* JADX INFO: renamed from: w */
        public Object f14310w;

        /* JADX INFO: renamed from: x */
        public Object f14311x;

        /* JADX INFO: renamed from: y */
        public Object f14312y;

        /* JADX INFO: renamed from: z */
        public int f14313z;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            f fVar = C3281x.this.new f(interfaceC4681b);
            fVar.f14305A = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0180  */
        /* JADX WARN: Code duplicated, block: B:43:0x0196  */
        /* JADX WARN: Code duplicated, block: B:44:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:50:0x01ea  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0105, code lost:
        
            if (r4 == r2) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x012e, code lost:
        
            if (r4 == r2) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x015c, code lost:
        
            if (r1.emit(r4, r16) == r2) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x01e4, code lost:
        
            if (r1.emit(r9, r16) == r2) goto L47;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            TransitionInquiryRequest transitionInquiryRequestM18236a;
            Object objM45950i;
            Object objM45948g;
            C11157x c11157x;
            TransitionInquiryRequest transitionInquiryRequest;
            C11157x c11157x2;
            Object objM43923a;
            CheckInquiryResponse checkInquiryResponse;
            CheckInquiryResponse.PollingMode pollingMode;
            AbstractC3251j abstractC3251jM45871w;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f14305A;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f14313z;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                TransitionInquiryRequest.Companion companion = TransitionInquiryRequest.INSTANCE;
                InterfaceC10529x5 fromComponent = C3281x.this.transitionData.getFromComponent();
                Map<String, ComponentParam> mapM17541a = C3281x.this.transitionData.m17541a();
                String fromStep = C3281x.this.transitionData.getFromStep();
                String str = C3281x.this.shareToken;
                List<FieldMapping> list = C3281x.this.fieldMappings;
                ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
                for (FieldMapping fieldMapping : list) {
                    arrayList.add(new TransitionInquiryRequest.FieldMapping(fieldMapping.getSourceFieldName(), fieldMapping.getDestinationFieldName()));
                }
                transitionInquiryRequestM18236a = companion.m18236a(fromComponent, mapM17541a, fromStep, str, arrayList);
                if (C3281x.this.m17535q()) {
                    InterfaceC11868w interfaceC11868w = C3281x.this.service;
                    String sessionToken = C3281x.this.getSessionToken();
                    String inquiryId = C3281x.this.getInquiryId();
                    List<C8391c0.c> listM18227c = transitionInquiryRequestM18236a.m18227c(C3281x.this.getInquiryId(), C3281x.this.applicationContext.getContentResolver());
                    this.f14305A = interfaceC3922i;
                    this.f14307t = C6015l.m26378a(transitionInquiryRequestM18236a);
                    this.f14313z = 1;
                    objM45948g = interfaceC11868w.m45948g(sessionToken, inquiryId, listM18227c, this);
                } else {
                    InterfaceC11868w interfaceC11868w2 = C3281x.this.service;
                    String sessionToken2 = C3281x.this.getSessionToken();
                    String inquiryId2 = C3281x.this.getInquiryId();
                    this.f14305A = interfaceC3922i;
                    this.f14307t = C6015l.m26378a(transitionInquiryRequestM18236a);
                    this.f14313z = 2;
                    objM45950i = interfaceC11868w2.m45950i(sessionToken2, inquiryId2, transitionInquiryRequestM18236a, this);
                }
                return objM24843e;
            }
            if (i10 == 1) {
                transitionInquiryRequestM18236a = (TransitionInquiryRequest) this.f14307t;
                C13947o.m52701b(obj);
                objM45948g = obj;
                c11157x = (C11157x) objM45948g;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        c11157x2 = (C11157x) this.f14308u;
                        transitionInquiryRequest = (TransitionInquiryRequest) this.f14307t;
                        C13947o.m52701b(obj);
                        objM43923a = c11157x2.m43923a();
                        if (objM43923a != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        checkInquiryResponse = (CheckInquiryResponse) objM43923a;
                        CheckInquiryResponse.WaitForTransitionConfig waitForTransitionConfig = checkInquiryResponse.getData().getAttributes().getWaitForTransitionConfig();
                        pollingMode = waitForTransitionConfig.getPollingMode();
                        if (pollingMode == CheckInquiryResponse.PollingMode.None) {
                            abstractC3251jM45871w = C11846a.m45871w(checkInquiryResponse, C3281x.this.getSessionToken(), C3281x.this.inquirySessionConfig, C3281x.this.trackingEventsUrl);
                        } else {
                            abstractC3251jM45871w = null;
                        }
                        b.Success success = new b.Success(abstractC3251jM45871w);
                        this.f14305A = C6015l.m26378a(interfaceC3922i);
                        this.f14307t = C6015l.m26378a(transitionInquiryRequest);
                        this.f14308u = C6015l.m26378a(c11157x2);
                        this.f14309v = C6015l.m26378a(checkInquiryResponse);
                        this.f14310w = C6015l.m26378a(waitForTransitionConfig);
                        this.f14311x = C6015l.m26378a(pollingMode);
                        this.f14312y = C6015l.m26378a(abstractC3251jM45871w);
                        this.f14313z = 5;
                    } else {
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }
                C13947o.m52701b(obj);
            } else {
                transitionInquiryRequestM18236a = (TransitionInquiryRequest) this.f14307t;
                C13947o.m52701b(obj);
                objM45950i = obj;
                c11157x = (C11157x) objM45950i;
            }
            return Unit.f28062a;
            transitionInquiryRequest = transitionInquiryRequestM18236a;
            c11157x2 = c11157x;
            if (c11157x2.m43927g()) {
                C8961q0 c8961q0 = C3281x.this.uiStepSavedStateHelper;
                this.f14305A = interfaceC3922i;
                this.f14307t = C6015l.m26378a(transitionInquiryRequest);
                this.f14308u = c11157x2;
                this.f14313z = 4;
                if (c8961q0.m36697c(this) != objM24843e) {
                    objM43923a = c11157x2.m43923a();
                    if (objM43923a != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    checkInquiryResponse = (CheckInquiryResponse) objM43923a;
                    CheckInquiryResponse.WaitForTransitionConfig waitForTransitionConfig2 = checkInquiryResponse.getData().getAttributes().getWaitForTransitionConfig();
                    pollingMode = waitForTransitionConfig2.getPollingMode();
                    if (pollingMode == CheckInquiryResponse.PollingMode.None) {
                        abstractC3251jM45871w = C11846a.m45871w(checkInquiryResponse, C3281x.this.getSessionToken(), C3281x.this.inquirySessionConfig, C3281x.this.trackingEventsUrl);
                    } else {
                        abstractC3251jM45871w = null;
                    }
                    b.Success success2 = new b.Success(abstractC3251jM45871w);
                    this.f14305A = C6015l.m26378a(interfaceC3922i);
                    this.f14307t = C6015l.m26378a(transitionInquiryRequest);
                    this.f14308u = C6015l.m26378a(c11157x2);
                    this.f14309v = C6015l.m26378a(checkInquiryResponse);
                    this.f14310w = C6015l.m26378a(waitForTransitionConfig2);
                    this.f14311x = C6015l.m26378a(pollingMode);
                    this.f14312y = C6015l.m26378a(abstractC3251jM45871w);
                    this.f14313z = 5;
                }
            } else {
                b.Error error = new b.Error(NetworkUtilsKt.toErrorInfo(c11157x2));
                this.f14305A = C6015l.m26378a(interfaceC3922i);
                this.f14307t = C6015l.m26378a(transitionInquiryRequest);
                this.f14308u = C6015l.m26378a(c11157x2);
                this.f14313z = 3;
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C3281x(@NotNull String sessionToken, @Nullable String str, @NotNull String inquiryId, @Nullable String str2, @NotNull List<FieldMapping> fieldMappings, @NotNull InquirySessionConfig inquirySessionConfig, @NotNull TransitionData transitionData, @NotNull InterfaceC11868w service, @NotNull InterfaceC11070a fallbackModeManager, @NotNull C8961q0 uiStepSavedStateHelper, @NotNull C11430e featureFlagManager, @NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(fieldMappings, "fieldMappings");
        Intrinsics.checkNotNullParameter(inquirySessionConfig, "inquirySessionConfig");
        Intrinsics.checkNotNullParameter(transitionData, "transitionData");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(fallbackModeManager, "fallbackModeManager");
        Intrinsics.checkNotNullParameter(uiStepSavedStateHelper, "uiStepSavedStateHelper");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.sessionToken = sessionToken;
        this.trackingEventsUrl = str;
        this.inquiryId = inquiryId;
        this.shareToken = str2;
        this.fieldMappings = fieldMappings;
        this.inquirySessionConfig = inquirySessionConfig;
        this.transitionData = transitionData;
        this.service = service;
        this.fallbackModeManager = fallbackModeManager;
        this.uiStepSavedStateHelper = uiStepSavedStateHelper;
        this.featureFlagManager = featureFlagManager;
        this.applicationContext = applicationContext;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16664c(interfaceC7689j);
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getInquiryId() {
        return this.inquiryId;
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m17535q() {
        return this.featureFlagManager.m44600a(C11445t.f42060a);
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC3920h<b> m17536r() {
        return C3924j.m20022w(new e(null));
    }

    @Override // ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20022w(new d(null));
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC3920h<b> m17537s() {
        return C3924j.m20022w(new f(null));
    }
}
