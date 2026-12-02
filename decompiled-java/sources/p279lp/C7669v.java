package p279lp;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.IntegrationEventData;
import com.withpersona.sdk2.inquiry.tracking.model.IntegrationState;
import hr.InquirySessionConfig;
import ir.C6664b;
import java.util.List;
import ls.AbstractC7682c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4728h;
import p137fq.C5415y1;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7641w;
import p277ln.C7644z;
import p277ln.Snapshot;
import p313nn.C8809r;
import p346or.C9768d;
import p346or.InterfaceC9767c;
import p397qr.InterfaceC10529x5;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: lp.v */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001:\u0005064.2B)\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00032\"\u0010\u001b\u001a\u001e0\u001aR\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010!\u001a\u00020 *\u001e0\u001aR\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"JC\u0010$\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020#2\"\u0010\u001b\u001a\u001e0\u001aR\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b$\u0010%JU\u0010,\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020)\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020 0*0(0'*\u00020&2\"\u0010\u001b\u001a\u001e0\u001aR\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m29992d2 = {"Llp/v;", "Lln/k;", "Llp/v$b;", "Llp/v$e;", "Llp/v$c;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lir/b;", "navigationStateManager", "Llp/c$a;", "integrationBrowserWorkerFactory", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Landroid/content/Context;Lir/b;Llp/c$a;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "props", "Lln/i;", "snapshot", "u", "(Llp/v$b;Lln/i;)Llp/v$e;", "state", "C", "(Llp/v$e;)Lln/i;", "renderProps", "renderState", "Lln/k$a;", "context", "z", "(Llp/v$b;Llp/v$e;Lln/k$a;)Ljava/lang/Object;", "Llp/v$a;", "event", BuildConfig.FLAVOR, "v", "(Lln/k$a;Llp/v$a;)V", "Llp/v$e$a;", "r", "(Llp/v$b;Llp/v$e$a;Lln/k$a;)V", "Llp/g;", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "Lkotlin/Function1;", "Lqr/x5;", "p", "(Llp/g;Lln/k$a;)Ljava/util/List;", "a", "Landroid/content/Context;", "b", "Lir/b;", "c", "Llp/c$a;", "d", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "e", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7669v extends AbstractC7629k<Input, e, c, Object> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C7650c.a integrationBrowserWorkerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: lp.v$a */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m29992d2 = {"Llp/v$a;", BuildConfig.FLAVOR, "a", "b", "c", "Llp/v$a$a;", "Llp/v$a$b;", "Llp/v$a$c;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {

        /* JADX INFO: renamed from: lp.v$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Llp/v$a$a;", "Llp/v$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class C14138a implements a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14138a f29207a = new C14138a();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C14138a);
            }

            public int hashCode() {
                return 224778200;
            }

            @NotNull
            public String toString() {
                return "Back";
            }
        }

        /* JADX INFO: renamed from: lp.v$a$b */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Llp/v$a$b;", "Llp/v$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class b implements a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f29208a = new b();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1292437803;
            }

            @NotNull
            public String toString() {
                return "Cancel";
            }
        }

        /* JADX INFO: renamed from: lp.v$a$c */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Llp/v$a$c;", "Llp/v$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class c implements a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final c f29209a = new c();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return 1979122029;
            }

            @NotNull
            public String toString() {
                return "OpenBrowser";
            }
        }
    }

    /* JADX INFO: renamed from: lp.v$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u001a\u0010'\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u00106\u001a\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b)\u0010;R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b7\u0010:\u001a\u0004\b4\u0010;R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b?\u0010IR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bJ\u0010:\u001a\u0004\bC\u0010;¨\u0006K"}, m29992d2 = {"Llp/v$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "inquiryId", "sessionToken", "stepName", Payload.TYPE, "flowUrl", "redirectPath", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;", "integrationStepBrowserType", BuildConfig.FLAVOR, "backStepEnabled", "cancelButtonEnabled", "Lhr/g;", "inquirySessionConfig", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$IntegrationStepStyle;", "styles", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "transitionError", "Llp/g;", "startPage", "isSubmitting", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;ZZLhr/g;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$IntegrationStepStyle;Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;Llp/g;Z)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getInquiryId", "b", "getSessionToken", "c", "getStepName", "d", "getType", "e", "g", "f", "j", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;", "i", "()Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Integration$IntegrationStepBrowserType;", "h", "Z", "()Z", "Lhr/g;", "getInquirySessionConfig", "()Lhr/g;", "k", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$IntegrationStepStyle;", "getStyles", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$IntegrationStepStyle;", "l", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "getTransitionError", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "m", "Llp/g;", "()Llp/g;", "n", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Input implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Input> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String inquiryId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sessionToken;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String type;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String flowUrl;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String redirectPath;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean backStepEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean cancelButtonEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final InquirySessionConfig inquirySessionConfig;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final StepStyles.IntegrationStepStyle styles;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final InternalErrorInfo transitionError;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final C7654g startPage;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean isSubmitting;

        /* JADX INFO: renamed from: lp.v$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<Input> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Input createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserTypeValueOf = NextStep.Integration.IntegrationStepBrowserType.valueOf(parcel.readString());
                boolean z10 = false;
                boolean z11 = true;
                if (parcel.readInt() != 0) {
                    z10 = true;
                }
                if (parcel.readInt() == 0) {
                    z11 = false;
                }
                return new Input(string, string2, string3, string4, string5, string6, integrationStepBrowserTypeValueOf, z10, z11, (InquirySessionConfig) parcel.readParcelable(Input.class.getClassLoader()), (StepStyles.IntegrationStepStyle) parcel.readParcelable(Input.class.getClassLoader()), (InternalErrorInfo) parcel.readParcelable(Input.class.getClassLoader()), parcel.readInt() == 0 ? null : C7654g.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Input[] newArray(int i10) {
                return new Input[i10];
            }
        }

        public Input(@NotNull String inquiryId, @NotNull String sessionToken, @NotNull String stepName, @NotNull String type, @NotNull String flowUrl, @NotNull String redirectPath, @NotNull NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType, boolean z10, boolean z11, @NotNull InquirySessionConfig inquirySessionConfig, @Nullable StepStyles.IntegrationStepStyle integrationStepStyle, @Nullable InternalErrorInfo internalErrorInfo, @Nullable C7654g c7654g, boolean z12) {
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(flowUrl, "flowUrl");
            Intrinsics.checkNotNullParameter(redirectPath, "redirectPath");
            Intrinsics.checkNotNullParameter(integrationStepBrowserType, "integrationStepBrowserType");
            Intrinsics.checkNotNullParameter(inquirySessionConfig, "inquirySessionConfig");
            this.inquiryId = inquiryId;
            this.sessionToken = sessionToken;
            this.stepName = stepName;
            this.type = type;
            this.flowUrl = flowUrl;
            this.redirectPath = redirectPath;
            this.integrationStepBrowserType = integrationStepBrowserType;
            this.backStepEnabled = z10;
            this.cancelButtonEnabled = z11;
            this.inquirySessionConfig = inquirySessionConfig;
            this.styles = integrationStepStyle;
            this.transitionError = internalErrorInfo;
            this.startPage = c7654g;
            this.isSubmitting = z12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getBackStepEnabled() {
            return this.backStepEnabled;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m30301c(this.inquiryId, input.inquiryId) && Intrinsics.m30301c(this.sessionToken, input.sessionToken) && Intrinsics.m30301c(this.stepName, input.stepName) && Intrinsics.m30301c(this.type, input.type) && Intrinsics.m30301c(this.flowUrl, input.flowUrl) && Intrinsics.m30301c(this.redirectPath, input.redirectPath) && this.integrationStepBrowserType == input.integrationStepBrowserType && this.backStepEnabled == input.backStepEnabled && this.cancelButtonEnabled == input.cancelButtonEnabled && Intrinsics.m30301c(this.inquirySessionConfig, input.inquirySessionConfig) && Intrinsics.m30301c(this.styles, input.styles) && Intrinsics.m30301c(this.transitionError, input.transitionError) && Intrinsics.m30301c(this.startPage, input.startPage) && this.isSubmitting == input.isSubmitting;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getCancelButtonEnabled() {
            return this.cancelButtonEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getFlowUrl() {
            return this.flowUrl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((this.inquiryId.hashCode() * 31) + this.sessionToken.hashCode()) * 31) + this.stepName.hashCode()) * 31) + this.type.hashCode()) * 31) + this.flowUrl.hashCode()) * 31) + this.redirectPath.hashCode()) * 31) + this.integrationStepBrowserType.hashCode()) * 31) + Boolean.hashCode(this.backStepEnabled)) * 31) + Boolean.hashCode(this.cancelButtonEnabled)) * 31) + this.inquirySessionConfig.hashCode()) * 31;
            StepStyles.IntegrationStepStyle integrationStepStyle = this.styles;
            int iHashCode2 = (iHashCode + (integrationStepStyle == null ? 0 : integrationStepStyle.hashCode())) * 31;
            InternalErrorInfo internalErrorInfo = this.transitionError;
            int iHashCode3 = (iHashCode2 + (internalErrorInfo == null ? 0 : internalErrorInfo.hashCode())) * 31;
            C7654g c7654g = this.startPage;
            return ((iHashCode3 + (c7654g != null ? c7654g.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSubmitting);
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final NextStep.Integration.IntegrationStepBrowserType getIntegrationStepBrowserType() {
            return this.integrationStepBrowserType;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getRedirectPath() {
            return this.redirectPath;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final C7654g getStartPage() {
            return this.startPage;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getIsSubmitting() {
            return this.isSubmitting;
        }

        @NotNull
        public String toString() {
            return "Input(inquiryId=" + this.inquiryId + ", sessionToken=" + this.sessionToken + ", stepName=" + this.stepName + ", type=" + this.type + ", flowUrl=" + this.flowUrl + ", redirectPath=" + this.redirectPath + ", integrationStepBrowserType=" + this.integrationStepBrowserType + ", backStepEnabled=" + this.backStepEnabled + ", cancelButtonEnabled=" + this.cancelButtonEnabled + ", inquirySessionConfig=" + this.inquirySessionConfig + ", styles=" + this.styles + ", transitionError=" + this.transitionError + ", startPage=" + this.startPage + ", isSubmitting=" + this.isSubmitting + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.inquiryId);
            dest.writeString(this.sessionToken);
            dest.writeString(this.stepName);
            dest.writeString(this.type);
            dest.writeString(this.flowUrl);
            dest.writeString(this.redirectPath);
            dest.writeString(this.integrationStepBrowserType.name());
            dest.writeInt(this.backStepEnabled ? 1 : 0);
            dest.writeInt(this.cancelButtonEnabled ? 1 : 0);
            dest.writeParcelable(this.inquirySessionConfig, flags);
            dest.writeParcelable(this.styles, flags);
            dest.writeParcelable(this.transitionError, flags);
            C7654g c7654g = this.startPage;
            if (c7654g == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                c7654g.writeToParcel(dest, flags);
            }
            dest.writeInt(this.isSubmitting ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: lp.v$c */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Llp/v$c;", BuildConfig.FLAVOR, "c", "d", "a", "b", "Llp/v$c$a;", "Llp/v$c$b;", "Llp/v$c$c;", "Llp/v$c$d;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface c {

        /* JADX INFO: renamed from: lp.v$c$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Llp/v$c$a;", "Llp/v$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f29224a = new a();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1494152841;
            }

            @NotNull
            public String toString() {
                return "Back";
            }
        }

        /* JADX INFO: renamed from: lp.v$c$b */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Llp/v$c$b;", "Llp/v$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class b implements c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f29225a = new b();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1332850934;
            }

            @NotNull
            public String toString() {
                return "Cancel";
            }
        }

        /* JADX INFO: renamed from: lp.v$c$c, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Llp/v$c$c;", "Llp/v$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class C14139c implements c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14139c f29226a = new C14139c();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C14139c);
            }

            public int hashCode() {
                return 929193848;
            }

            @NotNull
            public String toString() {
                return "Error";
            }
        }

        /* JADX INFO: renamed from: lp.v$c$d */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Llp/v$c$d;", "Llp/v$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class d implements c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final d f29227a = new d();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -1519977214;
            }

            @NotNull
            public String toString() {
                return "Finished";
            }
        }
    }

    /* JADX INFO: renamed from: lp.v$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, m29992d2 = {"Llp/v$d;", "Landroid/os/Parcelable;", "a", "Llp/v$d$a;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface d extends Parcelable {

        /* JADX INFO: renamed from: lp.v$d$a */
        @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0006J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Llp/v$d$a;", "Llp/v$d;", "<init>", "()V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements d {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f29228a = new a();

            @NotNull
            public static final Parcelable.Creator<a> CREATOR = new C14140a();

            /* JADX INFO: renamed from: lp.v$d$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14140a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final a createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return a.f29228a;
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 2035883520;
            }

            @NotNull
            public String toString() {
                return "OpenBrowser";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }
    }

    /* JADX INFO: renamed from: lp.v$e */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m29992d2 = {"Llp/v$e;", "Lls/c;", "<init>", "()V", "a", "Llp/v$e$a;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class e extends AbstractC7682c {

        /* JADX INFO: renamed from: lp.v$e$a, reason: from toString */
        @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m29992d2 = {"Llp/v$e$a;", "Llp/v$e;", "Llp/v$d;", "pendingAction", "<init>", "(Llp/v$d;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "u", "(Llp/v$d;)Llp/v$e$a;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Llp/v$d;", "v", "()Llp/v$d;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Starting extends e {

            @NotNull
            public static final Parcelable.Creator<Starting> CREATOR = new C14141a();

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final d pendingAction;

            /* JADX INFO: renamed from: lp.v$e$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14141a implements Parcelable.Creator<Starting> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Starting createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Starting((d) parcel.readParcelable(Starting.class.getClassLoader()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Starting[] newArray(int i10) {
                    return new Starting[i10];
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Starting() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Starting) && Intrinsics.m30301c(this.pendingAction, ((Starting) other).pendingAction);
            }

            public int hashCode() {
                d dVar = this.pendingAction;
                if (dVar == null) {
                    return 0;
                }
                return dVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "Starting(pendingAction=" + this.pendingAction + ")";
            }

            @NotNull
            /* JADX INFO: renamed from: u */
            public final Starting m31719u(@Nullable d pendingAction) {
                return new Starting(pendingAction);
            }

            @Nullable
            /* JADX INFO: renamed from: v, reason: from getter */
            public final d getPendingAction() {
                return this.pendingAction;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeParcelable(this.pendingAction, flags);
            }

            public Starting(@Nullable d dVar) {
                super(null);
                this.pendingAction = dVar;
            }

            public /* synthetic */ Starting(d dVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : dVar);
            }
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public e() {
        }
    }

    public C7669v(@NotNull Context applicationContext, @NotNull C6664b navigationStateManager, @NotNull C7650c.a integrationBrowserWorkerFactory, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(integrationBrowserWorkerFactory, "integrationBrowserWorkerFactory");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.applicationContext = applicationContext;
        this.navigationStateManager = navigationStateManager;
        this.integrationBrowserWorkerFactory = integrationBrowserWorkerFactory;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: A */
    public static final Unit m31686A(C7669v c7669v, AbstractC7629k.a aVar) {
        c7669v.m31706v(aVar, a.C14138a.f29207a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B */
    public static final Unit m31687B(C7669v c7669v, AbstractC7629k.a aVar) {
        c7669v.m31706v(aVar, a.b.f29208a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final Unit m31696q(C7669v c7669v, AbstractC7629k.a aVar, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c7669v.m31706v(aVar, a.c.f29209a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s */
    public static final AbstractC7636r m31697s(C7669v c7669v, Input input, BrowserSelection browserSelection, final e.Starting starting, C7650c.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof C7650c.b.a)) {
            throw new C13944l();
        }
        TrackingEventsLogger.logIntegrationEvent$default(c7669v.trackingEventsLogger, new IntegrationEventData(IntegrationState.Complete, input.getFlowUrl(), Boolean.valueOf(browserSelection.getSupportsAuthTab()), null, 8, null), false, 2, null);
        return C7644z.m31632d(c7669v, null, new Function1() { // from class: lp.u
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7669v.m31698t(starting, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: t */
    public static final Unit m31698t(e.Starting starting, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(starting.m31719u(null));
        action.m31588d(c.d.f29227a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m31699w(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(c.a.f29224a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public static final Unit m31700x(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(c.b.f29225a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y */
    public static final Unit m31701y(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        Intrinsics.m30302d(objM31587c, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.integration.IntegrationWorkflow.State.Starting");
        action.m31589e(((e.Starting) objM31587c).m31719u(d.a.f29228a));
        return Unit.f28062a;
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Snapshot mo22137g(@NotNull e state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return C8809r.m36191a(state);
    }

    /* JADX INFO: renamed from: p */
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> m31703p(C7654g c7654g, final AbstractC7629k<? super Input, e, ? extends c, ? extends Object>.a aVar) {
        return new InterfaceC9767c.a().m39126a(c7654g.getOpenBrowserButton(), new Function1() { // from class: lp.t
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7669v.m31696q(this.f29200a, aVar, (InterfaceC10529x5) obj);
            }
        }).m39127b();
    }

    /* JADX INFO: renamed from: r */
    public final void m31704r(final Input renderProps, final e.Starting renderState, AbstractC7629k<? super Input, e, ? extends c, ? extends Object>.a context) {
        d pendingAction = renderState.getPendingAction();
        if (!(pendingAction instanceof d.a)) {
            if (pendingAction != null) {
                throw new C13944l();
            }
            return;
        }
        final BrowserSelection browserSelectionM31670c = C7655h.f29170a.m31670c(this.applicationContext);
        TrackingEventsLogger.logIntegrationEvent$default(this.trackingEventsLogger, new IntegrationEventData(IntegrationState.ShowingIntegration, renderProps.getFlowUrl(), Boolean.valueOf(browserSelectionM31670c.getSupportsAuthTab()), null, 8, null), false, 2, null);
        C7641w.m31623l(context, this.integrationBrowserWorkerFactory.mo31656a(renderProps.getFlowUrl(), renderProps.getRedirectPath(), browserSelectionM31670c, renderProps.getIntegrationStepBrowserType()), C7252d0.m30332k(C7650c.class), BuildConfig.FLAVOR, new Function1() { // from class: lp.p
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7669v.m31697s(this.f29196a, renderProps, browserSelectionM31670c, renderState, (C7650c.b) obj);
            }
        });
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public e mo22135d(@NotNull Input props, @Nullable Snapshot snapshot) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (snapshot != null) {
            C4728h c4728hM31556b = snapshot.m31556b();
            Parcelable parcelable = null;
            if (c4728hM31556b.m22450I() <= 0) {
                c4728hM31556b = null;
            }
            if (c4728hM31556b != null) {
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
                byte[] bArrMo22455O = c4728hM31556b.mo22455O();
                parcelObtain.unmarshall(bArrMo22455O, 0, bArrMo22455O.length);
                parcelObtain.setDataPosition(0);
                parcelable = parcelObtain.readParcelable(Snapshot.class.getClassLoader());
                Intrinsics.checkNotNull(parcelable);
                Intrinsics.checkNotNullExpressionValue(parcelable, "parcel.readParcelable<T>…class.java.classLoader)!!");
                parcelObtain.recycle();
            }
            e eVar = (e) parcelable;
            if (eVar != null) {
                return eVar;
            }
        }
        return new e.Starting(d.a.f29228a);
    }

    /* JADX INFO: renamed from: v */
    public final void m31706v(AbstractC7629k<? super Input, e, ? extends c, ? extends Object>.a aVar, a aVar2) {
        if (aVar2 instanceof a.C14138a) {
            aVar.mo31523d().mo21498a(C7644z.m31632d(this, null, new Function1() { // from class: lp.q
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C7669v.m31699w((AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else if (aVar2 instanceof a.b) {
            aVar.mo31523d().mo21498a(C7644z.m31632d(this, null, new Function1() { // from class: lp.r
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C7669v.m31700x((AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else {
            if (!(aVar2 instanceof a.c)) {
                throw new C13944l();
            }
            aVar.mo31523d().mo21498a(C7644z.m31632d(this, null, new Function1() { // from class: lp.s
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C7669v.m31701y((AbstractC7636r.c) obj);
                }
            }, 1, null));
        }
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Object mo22136f(@NotNull Input renderProps, @NotNull e renderState, @NotNull final AbstractC7629k<? super Input, e, ? extends c, ? extends Object>.a context) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(renderState instanceof e.Starting)) {
            throw new C13944l();
        }
        e.Starting starting = (e.Starting) renderState;
        m31704r(renderProps, starting, context);
        C6664b.m28160d(this.navigationStateManager, renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), starting.getPendingAction() == null && !renderProps.getIsSubmitting(), false, 8, null);
        C7654g startPage = renderProps.getStartPage();
        Intrinsics.checkNotNull(startPage);
        C7660m c7660m = new C7660m(C9768d.m39128a(startPage), this.navigationStateManager.m28161b(), new Function0() { // from class: lp.n
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7669v.m31686A(this.f29192a, context);
            }
        }, new Function0() { // from class: lp.o
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7669v.m31687B(this.f29194a, context);
            }
        }, m31703p(renderProps.getStartPage(), context), starting.getPendingAction() != null || renderProps.getIsSubmitting());
        C5415y1.m24789c(c7660m);
        return c7660m;
    }
}
