package no;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.document.network.C3204a;
import com.withpersona.sdk2.inquiry.document.network.C3206c;
import com.withpersona.sdk2.inquiry.document.network.C3208e;
import com.withpersona.sdk2.inquiry.document.network.C3210g;
import com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Title;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import ir.C6663a;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ls.InterfaceC7687h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p058cq.C3438c;
import p058cq.C3439d;
import p083dr.C3888c;
import p115ew.C4728h;
import p137fq.C5382n1;
import p137fq.C5415y1;
import p137fq.EnumC5381n0;
import p137fq.EnumC5397s1;
import p140fu.C5447c;
import p226jq.C6910g;
import p265l6.InterfaceC7468s;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7641w;
import p277ln.C7644z;
import p277ln.InterfaceC7626h;
import p277ln.Snapshot;
import p313nn.C8809r;
import p346or.C9766b;
import p346or.C9768d;
import p346or.C9786v;
import p346or.InterfaceC9767c;
import p346or.UiComponentScreen;
import p346or.UiStepBottomSheet;
import p366po.C10090a;
import p397qr.InterfaceC10529x5;
import p571xq.C12928g;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: no.u2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001:\u0006FHNJPLBq\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J7\u0010&\u001a\u00020%*\u001e0\"R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'JU\u0010/\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020%0-0+0**\u00020(2\"\u0010)\u001a\u001e0\"R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b/\u00100JU\u00102\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020%0-0+0**\u0002012\"\u0010)\u001a\u001e0\"R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b2\u00103JG\u00107\u001a\u00020%*\u0002042\u0006\u00105\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u00032\"\u0010)\u001a\u001e0\"R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b7\u00108JG\u0010:\u001a\u00020%*\u0002092\u0006\u00105\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u00032\"\u0010)\u001a\u001e0\"R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b:\u0010;J!\u0010?\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00022\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020=2\u0006\u0010A\u001a\u00020\u0003H\u0016¢\u0006\u0004\bB\u0010CJC\u0010D\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u00032\"\u0010)\u001a\u001e0\"R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0016¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006`"}, m29992d2 = {"Lno/u2;", "Lln/k;", "Lno/u2$b;", "Lno/u2$f;", "Lno/u2$c;", BuildConfig.FLAVOR, "Ll6/s;", "imageLoader", "Landroid/content/Context;", "applicationContext", "Lfq/n1;", "permissionRequestWorkflow", "Lno/c;", "documentCameraWorker", "Lno/y2$b;", "documentsSelectWorkerFactory", "Lcom/withpersona/sdk2/inquiry/document/network/a$a;", "documentCreateWorker", "Lcom/withpersona/sdk2/inquiry/document/network/e$a;", "documentLoadWorker", "Lcom/withpersona/sdk2/inquiry/document/network/c$a;", "documentFileUploadWorker", "Lpo/a$a;", "documentFileDeleteWorker", "Lcom/withpersona/sdk2/inquiry/document/network/g$a;", "documentSubmitWorker", "Lir/b;", "navigationStateManager", "Ldr/c;", "externalEventLogger", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Ll6/s;Landroid/content/Context;Lfq/n1;Lno/c;Lno/y2$b;Lcom/withpersona/sdk2/inquiry/document/network/a$a;Lcom/withpersona/sdk2/inquiry/document/network/e$a;Lcom/withpersona/sdk2/inquiry/document/network/c$a;Lpo/a$a;Lcom/withpersona/sdk2/inquiry/document/network/g$a;Lir/b;Ldr/c;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "Lln/k$a;", "Lno/u2$a;", "event", BuildConfig.FLAVOR, "K0", "(Lln/k$a;Lno/u2$a;)V", "Lno/w;", "context", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "Lkotlin/Function1;", "Lqr/x5;", "A0", "(Lno/w;Lln/k$a;)Ljava/util/List;", "Lno/f3;", "B0", "(Lno/f3;Lln/k$a;)Ljava/util/List;", "Lno/u2$f$a;", "renderProps", "renderState", "H1", "(Lno/u2$f$a;Lno/u2$b;Lno/u2$f;Lln/k$a;)V", "Lno/u2$f$f;", "I1", "(Lno/u2$f$f;Lno/u2$b;Lno/u2$f;Lln/k$a;)V", "props", "Lln/i;", "snapshot", "J0", "(Lno/u2$b;Lln/i;)Lno/u2$f;", "state", "a2", "(Lno/u2$f;)Lln/i;", "V0", "(Lno/u2$b;Lno/u2$f;Lln/k$a;)Ljava/lang/Object;", "a", "Ll6/s;", "b", "Landroid/content/Context;", "c", "Lfq/n1;", "d", "Lno/c;", "e", "Lno/y2$b;", "f", "Lcom/withpersona/sdk2/inquiry/document/network/a$a;", "g", "Lcom/withpersona/sdk2/inquiry/document/network/e$a;", "h", "Lcom/withpersona/sdk2/inquiry/document/network/c$a;", "i", "Lpo/a$a;", "j", "Lcom/withpersona/sdk2/inquiry/document/network/g$a;", "k", "Lir/b;", "l", "Ldr/c;", "m", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8907u2 extends AbstractC7629k<Input, f, c, Object> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C5382n1 permissionRequestWorkflow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C8828c documentCameraWorker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C8923y2.b documentsSelectWorkerFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C3204a.a documentCreateWorker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C3208e.a documentLoadWorker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C3206c.a documentFileUploadWorker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C10090a.a documentFileDeleteWorker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C3210g.a documentSubmitWorker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: no.u2$a */
    @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m29992d2 = {"Lno/u2$a;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "g", "h", "j", "e", "c", "f", "d", "i", "Lno/u2$a$a;", "Lno/u2$a$b;", "Lno/u2$a$c;", "Lno/u2$a$d;", "Lno/u2$a$e;", "Lno/u2$a$f;", "Lno/u2$a$g;", "Lno/u2$a$h;", "Lno/u2$a$i;", "Lno/u2$a$j;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: no.u2$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$a$a;", "Lno/u2$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class C14184a extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14184a f33839a = new C14184a();

            public C14184a() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C14184a);
            }

            public int hashCode() {
                return 1245705540;
            }

            @NotNull
            public String toString() {
                return "Back";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$b */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$a$b;", "Lno/u2$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class b extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f33840a = new b();

            public b() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1143899241;
            }

            @NotNull
            public String toString() {
                return "Cancel";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$c */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$a$c;", "Lno/u2$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class c extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final c f33841a = new c();

            public c() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -1422406686;
            }

            @NotNull
            public String toString() {
                return "CloseUploadOptions";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$d */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$a$d;", "Lno/u2$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class d extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final d f33842a = new d();

            public d() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -967280389;
            }

            @NotNull
            public String toString() {
                return "DismissError";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$e */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$a$e;", "Lno/u2$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class e extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final e f33843a = new e();

            public e() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof e);
            }

            public int hashCode() {
                return -1532240394;
            }

            @NotNull
            public String toString() {
                return "OpenUploadOptions";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$f, reason: from toString */
        @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lno/u2$a$f;", "Lno/u2$a;", BuildConfig.FLAVOR, "documentId", "Lno/e$b;", "document", "<init>", "(Ljava/lang/String;Lno/e$b;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lno/e$b;", "()Lno/e$b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class RemoveDocument extends a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String documentId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final AbstractC8838e.Remote document;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RemoveDocument(@NotNull String documentId, @NotNull AbstractC8838e.Remote document) {
                super(null);
                Intrinsics.checkNotNullParameter(documentId, "documentId");
                Intrinsics.checkNotNullParameter(document, "document");
                this.documentId = documentId;
                this.document = document;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final AbstractC8838e.Remote getDocument() {
                return this.document;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getDocumentId() {
                return this.documentId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RemoveDocument)) {
                    return false;
                }
                RemoveDocument removeDocument = (RemoveDocument) other;
                return Intrinsics.m30301c(this.documentId, removeDocument.documentId) && Intrinsics.m30301c(this.document, removeDocument.document);
            }

            public int hashCode() {
                return (this.documentId.hashCode() * 31) + this.document.hashCode();
            }

            @NotNull
            public String toString() {
                return "RemoveDocument(documentId=" + this.documentId + ", document=" + this.document + ")";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$g */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$a$g;", "Lno/u2$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class g extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final g f33846a = new g();

            public g() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof g);
            }

            public int hashCode() {
                return -1818587564;
            }

            @NotNull
            public String toString() {
                return "SelectDocument";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$h */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$a$h;", "Lno/u2$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class h extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final h f33847a = new h();

            public h() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof h);
            }

            public int hashCode() {
                return 1457257560;
            }

            @NotNull
            public String toString() {
                return "SelectPhotoFromLibrary";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$i, reason: from toString */
        @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m29992d2 = {"Lno/u2$a$i;", "Lno/u2$a;", BuildConfig.FLAVOR, "documentId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Submit extends a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String documentId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Submit(@NotNull String documentId) {
                super(null);
                Intrinsics.checkNotNullParameter(documentId, "documentId");
                this.documentId = documentId;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDocumentId() {
                return this.documentId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Submit) && Intrinsics.m30301c(this.documentId, ((Submit) other).documentId);
            }

            public int hashCode() {
                return this.documentId.hashCode();
            }

            @NotNull
            public String toString() {
                return "Submit(documentId=" + this.documentId + ")";
            }
        }

        /* JADX INFO: renamed from: no.u2$a$j */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$a$j;", "Lno/u2$a;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class j extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final j f33849a = new j();

            public j() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof j);
            }

            public int hashCode() {
                return -623405138;
            }

            @NotNull
            public String toString() {
                return "TakePhoto";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: no.u2$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0014¢\u0006\u0004\b+\u0010,J\u001d\u00101\u001a\u0002002\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0014¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b5\u0010,J\u001a\u00108\u001a\u00020\u00162\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u00104R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010;\u001a\u0004\b>\u00104R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u00104R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010;\u001a\u0004\bB\u00104R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010;\u001a\u0004\bD\u00104R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u00104R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bG\u0010;\u001a\u0004\bH\u00104R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010;\u001a\u0004\bJ\u00104R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u0010;\u001a\u0004\bL\u00104R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bM\u0010;\u001a\u0004\bN\u00104R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010;\u001a\u0004\bO\u00104R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010;\u001a\u0004\bQ\u00104R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bR\u0010;\u001a\u0004\bS\u00104R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bO\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bB\u0010Z\u001a\u0004\bP\u0010,R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b@\u0010[\u001a\u0004\bE\u0010\\R\u0017\u0010\u0018\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b>\u0010[\u001a\u0004\bG\u0010\\R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010;\u001a\u0004\b]\u00104R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b^\u0010;\u001a\u0004\b_\u00104R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bX\u0010;\u001a\u0004\b`\u00104R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bN\u0010;\u001a\u0004\ba\u00104R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010;\u001a\u0004\b^\u00104R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bL\u0010g\u001a\u0004\b:\u0010hR\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\ba\u0010i\u001a\u0004\bc\u0010jR\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010;\u001a\u0004\bk\u00104R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b`\u0010;\u001a\u0004\bK\u00104R\u0019\u0010&\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b_\u0010;\u001a\u0004\bb\u00104R\u0019\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b]\u0010l\u001a\u0004\bM\u0010m¨\u0006n"}, m29992d2 = {"Lno/u2$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "sessionToken", "inquiryId", "fromStep", "fromComponent", "promptTitle", "promptDescription", "disclaimer", "submitButtonText", "pendingTitle", "pendingDescription", "fieldKeyDocument", "kind", "documentId", "Lno/u2$e;", "startPage", "Lno/n;", "pages", BuildConfig.FLAVOR, "documentFileLimit", BuildConfig.FLAVOR, "backStepEnabled", "cancelButtonEnabled", "permissionsTitle", "permissionsRationale", "permissionsModalPositiveButton", "permissionsModalNegativeButton", "largeFileErrorPrompt", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "styles", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Document$AssetConfig;", "assetConfig", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "pendingPageTextVerticalPosition", "promptPageNavBarTitle", "checkPageNavBarTitle", "pendingPageNavBarTitle", "Lor/b;", "customPendingPage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lno/u2$e;Lno/n;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Document$AssetConfig;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lor/b;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "A", "b", "r", "c", "q", "d", "p", "e", "H", "f", "F", "g", "k", "h", "M", "i", "y", "j", "v", "o", "l", "s", "m", "n", "Lno/u2$e;", "J", "()Lno/u2$e;", "Lno/n;", "u", "()Lno/n;", "I", "Z", "()Z", "D", "t", "C", "B", "z", "w", "x", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "L", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Document$AssetConfig;", "()Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Document$AssetConfig;", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "()Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "G", "Lor/b;", "()Lor/b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Input implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Input> CREATOR = new a();

        /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
        @Nullable
        public final String promptPageNavBarTitle;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
        @Nullable
        public final String checkPageNavBarTitle;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        @Nullable
        public final String pendingPageNavBarTitle;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
        @Nullable
        public final C9766b customPendingPage;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sessionToken;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String inquiryId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fromStep;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fromComponent;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String promptTitle;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final String promptDescription;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String disclaimer;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final String submitButtonText;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final String pendingTitle;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final String pendingDescription;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fieldKeyDocument;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final String kind;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final String documentId;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final e startPage;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final C8876n pages;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final int documentFileLimit;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final boolean backStepEnabled;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final boolean cancelButtonEnabled;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        @Nullable
        public final String permissionsTitle;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
        @Nullable
        public final String permissionsRationale;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
        @Nullable
        public final String permissionsModalPositiveButton;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
        @Nullable
        public final String permissionsModalNegativeButton;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
        @Nullable
        public final String largeFileErrorPrompt;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
        @Nullable
        public final StepStyles.DocumentStepStyle styles;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
        @NotNull
        public final NextStep.Document.AssetConfig assetConfig;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingPageTextPosition pendingPageTextVerticalPosition;

        /* JADX INFO: renamed from: no.u2$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<Input> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Input createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Input(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (e) parcel.readParcelable(Input.class.getClassLoader()), C8876n.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (StepStyles.DocumentStepStyle) parcel.readParcelable(Input.class.getClassLoader()), (NextStep.Document.AssetConfig) parcel.readParcelable(Input.class.getClassLoader()), PendingPageTextPosition.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), (C9766b) parcel.readParcelable(Input.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Input[] newArray(int i10) {
                return new Input[i10];
            }
        }

        public Input(@NotNull String sessionToken, @NotNull String inquiryId, @NotNull String fromStep, @NotNull String fromComponent, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @NotNull String fieldKeyDocument, @NotNull String kind, @Nullable String str7, @NotNull e startPage, @NotNull C8876n pages, int i10, boolean z10, boolean z11, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable StepStyles.DocumentStepStyle documentStepStyle, @NotNull NextStep.Document.AssetConfig assetConfig, @NotNull PendingPageTextPosition pendingPageTextVerticalPosition, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable C9766b c9766b) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(fromStep, "fromStep");
            Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
            Intrinsics.checkNotNullParameter(fieldKeyDocument, "fieldKeyDocument");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(startPage, "startPage");
            Intrinsics.checkNotNullParameter(pages, "pages");
            Intrinsics.checkNotNullParameter(assetConfig, "assetConfig");
            Intrinsics.checkNotNullParameter(pendingPageTextVerticalPosition, "pendingPageTextVerticalPosition");
            this.sessionToken = sessionToken;
            this.inquiryId = inquiryId;
            this.fromStep = fromStep;
            this.fromComponent = fromComponent;
            this.promptTitle = str;
            this.promptDescription = str2;
            this.disclaimer = str3;
            this.submitButtonText = str4;
            this.pendingTitle = str5;
            this.pendingDescription = str6;
            this.fieldKeyDocument = fieldKeyDocument;
            this.kind = kind;
            this.documentId = str7;
            this.startPage = startPage;
            this.pages = pages;
            this.documentFileLimit = i10;
            this.backStepEnabled = z10;
            this.cancelButtonEnabled = z11;
            this.permissionsTitle = str8;
            this.permissionsRationale = str9;
            this.permissionsModalPositiveButton = str10;
            this.permissionsModalNegativeButton = str11;
            this.largeFileErrorPrompt = str12;
            this.styles = documentStepStyle;
            this.assetConfig = assetConfig;
            this.pendingPageTextVerticalPosition = pendingPageTextVerticalPosition;
            this.promptPageNavBarTitle = str13;
            this.checkPageNavBarTitle = str14;
            this.pendingPageNavBarTitle = str15;
            this.customPendingPage = c9766b;
        }

        @NotNull
        /* JADX INFO: renamed from: A, reason: from getter */
        public final String getSessionToken() {
            return this.sessionToken;
        }

        @Nullable
        /* JADX INFO: renamed from: B, reason: from getter */
        public final String getPermissionsModalPositiveButton() {
            return this.permissionsModalPositiveButton;
        }

        @Nullable
        /* JADX INFO: renamed from: C, reason: from getter */
        public final String getPermissionsRationale() {
            return this.permissionsRationale;
        }

        @Nullable
        /* JADX INFO: renamed from: D, reason: from getter */
        public final String getPermissionsTitle() {
            return this.permissionsTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: F, reason: from getter */
        public final String getPromptDescription() {
            return this.promptDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: G, reason: from getter */
        public final String getPromptPageNavBarTitle() {
            return this.promptPageNavBarTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: H, reason: from getter */
        public final String getPromptTitle() {
            return this.promptTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: J, reason: from getter */
        public final e getStartPage() {
            return this.startPage;
        }

        @Nullable
        /* JADX INFO: renamed from: L, reason: from getter */
        public final StepStyles.DocumentStepStyle getStyles() {
            return this.styles;
        }

        @Nullable
        /* JADX INFO: renamed from: M, reason: from getter */
        public final String getSubmitButtonText() {
            return this.submitButtonText;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final NextStep.Document.AssetConfig getAssetConfig() {
            return this.assetConfig;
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
            return Intrinsics.m30301c(this.sessionToken, input.sessionToken) && Intrinsics.m30301c(this.inquiryId, input.inquiryId) && Intrinsics.m30301c(this.fromStep, input.fromStep) && Intrinsics.m30301c(this.fromComponent, input.fromComponent) && Intrinsics.m30301c(this.promptTitle, input.promptTitle) && Intrinsics.m30301c(this.promptDescription, input.promptDescription) && Intrinsics.m30301c(this.disclaimer, input.disclaimer) && Intrinsics.m30301c(this.submitButtonText, input.submitButtonText) && Intrinsics.m30301c(this.pendingTitle, input.pendingTitle) && Intrinsics.m30301c(this.pendingDescription, input.pendingDescription) && Intrinsics.m30301c(this.fieldKeyDocument, input.fieldKeyDocument) && Intrinsics.m30301c(this.kind, input.kind) && Intrinsics.m30301c(this.documentId, input.documentId) && Intrinsics.m30301c(this.startPage, input.startPage) && Intrinsics.m30301c(this.pages, input.pages) && this.documentFileLimit == input.documentFileLimit && this.backStepEnabled == input.backStepEnabled && this.cancelButtonEnabled == input.cancelButtonEnabled && Intrinsics.m30301c(this.permissionsTitle, input.permissionsTitle) && Intrinsics.m30301c(this.permissionsRationale, input.permissionsRationale) && Intrinsics.m30301c(this.permissionsModalPositiveButton, input.permissionsModalPositiveButton) && Intrinsics.m30301c(this.permissionsModalNegativeButton, input.permissionsModalNegativeButton) && Intrinsics.m30301c(this.largeFileErrorPrompt, input.largeFileErrorPrompt) && Intrinsics.m30301c(this.styles, input.styles) && Intrinsics.m30301c(this.assetConfig, input.assetConfig) && this.pendingPageTextVerticalPosition == input.pendingPageTextVerticalPosition && Intrinsics.m30301c(this.promptPageNavBarTitle, input.promptPageNavBarTitle) && Intrinsics.m30301c(this.checkPageNavBarTitle, input.checkPageNavBarTitle) && Intrinsics.m30301c(this.pendingPageNavBarTitle, input.pendingPageNavBarTitle) && Intrinsics.m30301c(this.customPendingPage, input.customPendingPage);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getBackStepEnabled() {
            return this.backStepEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getCancelButtonEnabled() {
            return this.cancelButtonEnabled;
        }

        public int hashCode() {
            int iHashCode = ((((((this.sessionToken.hashCode() * 31) + this.inquiryId.hashCode()) * 31) + this.fromStep.hashCode()) * 31) + this.fromComponent.hashCode()) * 31;
            String str = this.promptTitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.promptDescription;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.disclaimer;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.submitButtonText;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.pendingTitle;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.pendingDescription;
            int iHashCode7 = (((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.fieldKeyDocument.hashCode()) * 31) + this.kind.hashCode()) * 31;
            String str7 = this.documentId;
            int iHashCode8 = (((((((((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.startPage.hashCode()) * 31) + this.pages.hashCode()) * 31) + Integer.hashCode(this.documentFileLimit)) * 31) + Boolean.hashCode(this.backStepEnabled)) * 31) + Boolean.hashCode(this.cancelButtonEnabled)) * 31;
            String str8 = this.permissionsTitle;
            int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.permissionsRationale;
            int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.permissionsModalPositiveButton;
            int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.permissionsModalNegativeButton;
            int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.largeFileErrorPrompt;
            int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
            StepStyles.DocumentStepStyle documentStepStyle = this.styles;
            int iHashCode14 = (((((iHashCode13 + (documentStepStyle == null ? 0 : documentStepStyle.hashCode())) * 31) + this.assetConfig.hashCode()) * 31) + this.pendingPageTextVerticalPosition.hashCode()) * 31;
            String str13 = this.promptPageNavBarTitle;
            int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.checkPageNavBarTitle;
            int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.pendingPageNavBarTitle;
            int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
            C9766b c9766b = this.customPendingPage;
            return iHashCode17 + (c9766b != null ? c9766b.hashCode() : 0);
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getCheckPageNavBarTitle() {
            return this.checkPageNavBarTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final C9766b getCustomPendingPage() {
            return this.customPendingPage;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getDocumentFileLimit() {
            return this.documentFileLimit;
        }

        @Nullable
        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getDocumentId() {
            return this.documentId;
        }

        @NotNull
        /* JADX INFO: renamed from: o, reason: from getter */
        public final String getFieldKeyDocument() {
            return this.fieldKeyDocument;
        }

        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getFromComponent() {
            return this.fromComponent;
        }

        @NotNull
        /* JADX INFO: renamed from: q, reason: from getter */
        public final String getFromStep() {
            return this.fromStep;
        }

        @NotNull
        /* JADX INFO: renamed from: r, reason: from getter */
        public final String getInquiryId() {
            return this.inquiryId;
        }

        @NotNull
        /* JADX INFO: renamed from: s, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        @Nullable
        /* JADX INFO: renamed from: t, reason: from getter */
        public final String getLargeFileErrorPrompt() {
            return this.largeFileErrorPrompt;
        }

        @NotNull
        public String toString() {
            return "Input(sessionToken=" + this.sessionToken + ", inquiryId=" + this.inquiryId + ", fromStep=" + this.fromStep + ", fromComponent=" + this.fromComponent + ", promptTitle=" + this.promptTitle + ", promptDescription=" + this.promptDescription + ", disclaimer=" + this.disclaimer + ", submitButtonText=" + this.submitButtonText + ", pendingTitle=" + this.pendingTitle + ", pendingDescription=" + this.pendingDescription + ", fieldKeyDocument=" + this.fieldKeyDocument + ", kind=" + this.kind + ", documentId=" + this.documentId + ", startPage=" + this.startPage + ", pages=" + this.pages + ", documentFileLimit=" + this.documentFileLimit + ", backStepEnabled=" + this.backStepEnabled + ", cancelButtonEnabled=" + this.cancelButtonEnabled + ", permissionsTitle=" + this.permissionsTitle + ", permissionsRationale=" + this.permissionsRationale + ", permissionsModalPositiveButton=" + this.permissionsModalPositiveButton + ", permissionsModalNegativeButton=" + this.permissionsModalNegativeButton + ", largeFileErrorPrompt=" + this.largeFileErrorPrompt + ", styles=" + this.styles + ", assetConfig=" + this.assetConfig + ", pendingPageTextVerticalPosition=" + this.pendingPageTextVerticalPosition + ", promptPageNavBarTitle=" + this.promptPageNavBarTitle + ", checkPageNavBarTitle=" + this.checkPageNavBarTitle + ", pendingPageNavBarTitle=" + this.pendingPageNavBarTitle + ", customPendingPage=" + this.customPendingPage + ")";
        }

        @NotNull
        /* JADX INFO: renamed from: u, reason: from getter */
        public final C8876n getPages() {
            return this.pages;
        }

        @Nullable
        /* JADX INFO: renamed from: v, reason: from getter */
        public final String getPendingDescription() {
            return this.pendingDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: w, reason: from getter */
        public final String getPendingPageNavBarTitle() {
            return this.pendingPageNavBarTitle;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionToken);
            dest.writeString(this.inquiryId);
            dest.writeString(this.fromStep);
            dest.writeString(this.fromComponent);
            dest.writeString(this.promptTitle);
            dest.writeString(this.promptDescription);
            dest.writeString(this.disclaimer);
            dest.writeString(this.submitButtonText);
            dest.writeString(this.pendingTitle);
            dest.writeString(this.pendingDescription);
            dest.writeString(this.fieldKeyDocument);
            dest.writeString(this.kind);
            dest.writeString(this.documentId);
            dest.writeParcelable(this.startPage, flags);
            this.pages.writeToParcel(dest, flags);
            dest.writeInt(this.documentFileLimit);
            dest.writeInt(this.backStepEnabled ? 1 : 0);
            dest.writeInt(this.cancelButtonEnabled ? 1 : 0);
            dest.writeString(this.permissionsTitle);
            dest.writeString(this.permissionsRationale);
            dest.writeString(this.permissionsModalPositiveButton);
            dest.writeString(this.permissionsModalNegativeButton);
            dest.writeString(this.largeFileErrorPrompt);
            dest.writeParcelable(this.styles, flags);
            dest.writeParcelable(this.assetConfig, flags);
            dest.writeString(this.pendingPageTextVerticalPosition.name());
            dest.writeString(this.promptPageNavBarTitle);
            dest.writeString(this.checkPageNavBarTitle);
            dest.writeString(this.pendingPageNavBarTitle);
            dest.writeParcelable(this.customPendingPage, flags);
        }

        @NotNull
        /* JADX INFO: renamed from: x, reason: from getter */
        public final PendingPageTextPosition getPendingPageTextVerticalPosition() {
            return this.pendingPageTextVerticalPosition;
        }

        @Nullable
        /* JADX INFO: renamed from: y, reason: from getter */
        public final String getPendingTitle() {
            return this.pendingTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: z, reason: from getter */
        public final String getPermissionsModalNegativeButton() {
            return this.permissionsModalNegativeButton;
        }
    }

    /* JADX INFO: renamed from: no.u2$c */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m29992d2 = {"Lno/u2$c;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "c", "d", "Lno/u2$c$a;", "Lno/u2$c$b;", "Lno/u2$c$c;", "Lno/u2$c$d;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: no.u2$c$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$c$a;", "Lno/u2$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a extends c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f33880a = new a();

            public a() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 89823627;
            }

            @NotNull
            public String toString() {
                return "Back";
            }
        }

        /* JADX INFO: renamed from: no.u2$c$b */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$c$b;", "Lno/u2$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class b extends c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f33881a = new b();

            public b() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1234032835;
            }

            @NotNull
            public String toString() {
                return "Canceled";
            }
        }

        /* JADX INFO: renamed from: no.u2$c$c, reason: collision with other inner class name and from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lno/u2$c$c;", "Lno/u2$c;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Errored extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Errored(@NotNull InternalErrorInfo cause) {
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
                return (other instanceof Errored) && Intrinsics.m30301c(this.cause, ((Errored) other).cause);
            }

            public int hashCode() {
                return this.cause.hashCode();
            }

            @NotNull
            public String toString() {
                return "Errored(cause=" + this.cause + ")";
            }
        }

        /* JADX INFO: renamed from: no.u2$c$d */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lno/u2$c$d;", "Lno/u2$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class d extends c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final d f33883a = new d();

            public d() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -1784519914;
            }

            @NotNull
            public String toString() {
                return "Finished";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: no.u2$e */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m29992d2 = {"Lno/u2$e;", "Landroid/os/Parcelable;", "a", "b", "Lno/u2$e$a;", "Lno/u2$e$b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface e extends Parcelable {

        /* JADX INFO: renamed from: no.u2$e$a */
        @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0006J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lno/u2$e$a;", "Lno/u2$e;", "<init>", "()V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements e {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f33924a = new a();

            @NotNull
            public static final Parcelable.Creator<a> CREATOR = new C14186a();

            /* JADX INFO: renamed from: no.u2$e$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14186a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final a createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return a.f33924a;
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
                return 813153962;
            }

            @NotNull
            public String toString() {
                return "Prompt";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        /* JADX INFO: renamed from: no.u2$e$b, reason: from toString */
        @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0019"}, m29992d2 = {"Lno/u2$e$b;", "Lno/u2$e;", BuildConfig.FLAVOR, "documentId", "<init>", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Review implements e {

            @NotNull
            public static final Parcelable.Creator<Review> CREATOR = new a();

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String documentId;

            /* JADX INFO: renamed from: no.u2$e$b$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a implements Parcelable.Creator<Review> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Review createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Review(parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Review[] newArray(int i10) {
                    return new Review[i10];
                }
            }

            public Review(@NotNull String documentId) {
                Intrinsics.checkNotNullParameter(documentId, "documentId");
                this.documentId = documentId;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDocumentId() {
                return this.documentId;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Review) && Intrinsics.m30301c(this.documentId, ((Review) other).documentId);
            }

            public int hashCode() {
                return this.documentId.hashCode();
            }

            @NotNull
            public String toString() {
                return "Review(documentId=" + this.documentId + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.documentId);
            }
        }
    }

    /* JADX INFO: renamed from: no.u2$f */
    @Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0014\u0012$ \u001c(B1\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\u0082\u0001\u0004)*+,¨\u0006-"}, m29992d2 = {"Lno/u2$f;", "Lls/h;", "Lno/u2$f$a;", "captureState", "Lno/u2$f$f;", "uploadState", BuildConfig.FLAVOR, "documentId", BuildConfig.FLAVOR, "Lno/e;", "documents", "<init>", "(Lno/u2$f$a;Lno/u2$f$f;Ljava/lang/String;Ljava/util/List;)V", "other", BuildConfig.FLAVOR, "N2", "(Lls/h;)Z", "shouldShowUploadOptionsDialog", "f", "(Z)Lno/u2$f;", "a", "(Lno/u2$f$a;)Lno/u2$f;", "documentFileToDelete", "g", "(Lno/u2$f$f;Ljava/lang/String;Ljava/util/List;Lno/e;)Lno/u2$f;", "Lno/u2$f$a;", "j", "()Lno/u2$f$a;", "b", "Lno/u2$f$f;", "n", "()Lno/u2$f$f;", "c", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "d", "Ljava/util/List;", "l", "()Ljava/util/List;", "e", "Lno/u2$f$b;", "Lno/u2$f$c;", "Lno/u2$f$d;", "Lno/u2$f$e;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class f implements InterfaceC7687h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final a captureState;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC14187f uploadState;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final String documentId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<AbstractC8838e> documents;

        /* JADX INFO: renamed from: no.u2$f$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m29992d2 = {"Lno/u2$f$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public enum a {
            None,
            CheckCameraPermissions,
            CameraRunning,
            SelectFileFromDocuments,
            SelectImageFromPhotoLibrary;


            /* JADX INFO: renamed from: g */
            public static final /* synthetic */ InterfaceC6361a f33936g = C6362b.m27375a(m36514a());
        }

        /* JADX INFO: renamed from: no.u2$f$f, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Lno/u2$f$f;", "Landroid/os/Parcelable;", "a", "d", "b", "c", "Lno/u2$f$f$a;", "Lno/u2$f$f$b;", "Lno/u2$f$f$c;", "Lno/u2$f$f$d;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public interface InterfaceC14187f extends Parcelable {

            /* JADX INFO: renamed from: no.u2$f$f$a */
            @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0006J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lno/u2$f$f$a;", "Lno/u2$f$f;", "<init>", "()V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class a implements InterfaceC14187f {

                /* JADX INFO: renamed from: a */
                @NotNull
                public static final a f33961a = new a();

                @NotNull
                public static final Parcelable.Creator<a> CREATOR = new C14188a();

                /* JADX INFO: renamed from: no.u2$f$f$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class C14188a implements Parcelable.Creator<a> {
                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final a createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        parcel.readInt();
                        return a.f33961a;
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
                    return 1079141691;
                }

                @NotNull
                public String toString() {
                    return "CreateDocument";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeInt(1);
                }
            }

            /* JADX INFO: renamed from: no.u2$f$f$b, reason: from toString */
            @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0019"}, m29992d2 = {"Lno/u2$f$f$b;", "Lno/u2$f$f;", BuildConfig.FLAVOR, "documentId", "<init>", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class DeleteFiles implements InterfaceC14187f {

                @NotNull
                public static final Parcelable.Creator<DeleteFiles> CREATOR = new a();

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                @NotNull
                public final String documentId;

                /* JADX INFO: renamed from: no.u2$f$f$b$a */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class a implements Parcelable.Creator<DeleteFiles> {
                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final DeleteFiles createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new DeleteFiles(parcel.readString());
                    }

                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DeleteFiles[] newArray(int i10) {
                        return new DeleteFiles[i10];
                    }
                }

                public DeleteFiles(@NotNull String documentId) {
                    Intrinsics.checkNotNullParameter(documentId, "documentId");
                    this.documentId = documentId;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getDocumentId() {
                    return this.documentId;
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof DeleteFiles) && Intrinsics.m30301c(this.documentId, ((DeleteFiles) other).documentId);
                }

                public int hashCode() {
                    return this.documentId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "DeleteFiles(documentId=" + this.documentId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.documentId);
                }
            }

            /* JADX INFO: renamed from: no.u2$f$f$c, reason: from toString */
            @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, m29992d2 = {"Lno/u2$f$f$c;", "Lno/u2$f$f;", BuildConfig.FLAVOR, "documentId", "<init>", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getDocumentId", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class ReadyToSubmit implements InterfaceC14187f {

                @NotNull
                public static final Parcelable.Creator<ReadyToSubmit> CREATOR = new a();

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                @NotNull
                public final String documentId;

                /* JADX INFO: renamed from: no.u2$f$f$c$a */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class a implements Parcelable.Creator<ReadyToSubmit> {
                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final ReadyToSubmit createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new ReadyToSubmit(parcel.readString());
                    }

                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ReadyToSubmit[] newArray(int i10) {
                        return new ReadyToSubmit[i10];
                    }
                }

                public ReadyToSubmit(@NotNull String documentId) {
                    Intrinsics.checkNotNullParameter(documentId, "documentId");
                    this.documentId = documentId;
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof ReadyToSubmit) && Intrinsics.m30301c(this.documentId, ((ReadyToSubmit) other).documentId);
                }

                public int hashCode() {
                    return this.documentId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ReadyToSubmit(documentId=" + this.documentId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.documentId);
                }
            }

            /* JADX INFO: renamed from: no.u2$f$f$d, reason: from toString */
            @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0019"}, m29992d2 = {"Lno/u2$f$f$d;", "Lno/u2$f$f;", BuildConfig.FLAVOR, "documentId", "<init>", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class UploadFiles implements InterfaceC14187f {

                @NotNull
                public static final Parcelable.Creator<UploadFiles> CREATOR = new a();

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                @NotNull
                public final String documentId;

                /* JADX INFO: renamed from: no.u2$f$f$d$a */
                @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
                public static final class a implements Parcelable.Creator<UploadFiles> {
                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final UploadFiles createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new UploadFiles(parcel.readString());
                    }

                    @Override // android.os.Parcelable.Creator
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final UploadFiles[] newArray(int i10) {
                        return new UploadFiles[i10];
                    }
                }

                public UploadFiles(@NotNull String documentId) {
                    Intrinsics.checkNotNullParameter(documentId, "documentId");
                    this.documentId = documentId;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getDocumentId() {
                    return this.documentId;
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof UploadFiles) && Intrinsics.m30301c(this.documentId, ((UploadFiles) other).documentId);
                }

                public int hashCode() {
                    return this.documentId.hashCode();
                }

                @NotNull
                public String toString() {
                    return "UploadFiles(documentId=" + this.documentId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(@NotNull Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.documentId);
                }
            }
        }

        public /* synthetic */ f(a aVar, InterfaceC14187f interfaceC14187f, String str, List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar, interfaceC14187f, str, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: i */
        public static /* synthetic */ f m36506i(f fVar, InterfaceC14187f interfaceC14187f, String str, List list, AbstractC8838e abstractC8838e, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyWithUploadState");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            if ((i10 & 4) != 0) {
                list = null;
            }
            if ((i10 & 8) != 0) {
                abstractC8838e = null;
            }
            return fVar.m36509g(interfaceC14187f, str, list, abstractC8838e);
        }

        @Override // ls.InterfaceC7687h
        /* JADX INFO: renamed from: N2 */
        public boolean mo17078N2(@NotNull InterfaceC7687h other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return getClass() == other.getClass() && getCaptureState() == ((f) other).getCaptureState();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final f m36507a(@NotNull a captureState) {
            Intrinsics.checkNotNullParameter(captureState, "captureState");
            if (this instanceof Start) {
                return Start.m36530p((Start) this, captureState, null, null, false, 14, null);
            }
            if (this instanceof ReviewCaptures) {
                return ReviewCaptures.m36515p((ReviewCaptures) this, null, null, captureState, null, null, false, false, null, 251, null);
            }
            if (this instanceof ReviewCapturesWithoutDocumentId) {
                return ReviewCapturesWithoutDocumentId.m36523p((ReviewCapturesWithoutDocumentId) this, null, null, captureState, null, null, false, false, null, 251, null);
            }
            if (this instanceof UploadDocument) {
                return this;
            }
            throw new C13944l();
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final f m36508f(boolean shouldShowUploadOptionsDialog) {
            if (this instanceof Start) {
                return Start.m36530p((Start) this, null, null, null, shouldShowUploadOptionsDialog, 7, null);
            }
            if (this instanceof ReviewCaptures) {
                return ReviewCaptures.m36515p((ReviewCaptures) this, null, null, null, null, null, false, shouldShowUploadOptionsDialog, null, 191, null);
            }
            if (this instanceof ReviewCapturesWithoutDocumentId) {
                return ReviewCapturesWithoutDocumentId.m36523p((ReviewCapturesWithoutDocumentId) this, null, null, null, null, null, false, shouldShowUploadOptionsDialog, null, 191, null);
            }
            if (this instanceof UploadDocument) {
                return this;
            }
            throw new C13944l();
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final f m36509g(@NotNull InterfaceC14187f uploadState, @Nullable String documentId, @Nullable List<? extends AbstractC8838e> documents, @Nullable AbstractC8838e documentFileToDelete) {
            Intrinsics.checkNotNullParameter(uploadState, "uploadState");
            if (this instanceof Start) {
                Start start = (Start) this;
                if (documentId == null) {
                    documentId = start.getDocumentId();
                }
                return Start.m36530p(start, null, uploadState, documentId, false, 9, null);
            }
            if (this instanceof ReviewCaptures) {
                ReviewCaptures reviewCaptures = (ReviewCaptures) this;
                if (documents == null) {
                    documents = reviewCaptures.mo36512l();
                }
                return ReviewCaptures.m36515p(reviewCaptures, documents, null, null, uploadState, documentFileToDelete, false, false, null, 230, null);
            }
            if (!(this instanceof ReviewCapturesWithoutDocumentId)) {
                if (this instanceof UploadDocument) {
                    return UploadDocument.m36535p((UploadDocument) this, null, null, uploadState, null, 11, null);
                }
                throw new C13944l();
            }
            ReviewCapturesWithoutDocumentId reviewCapturesWithoutDocumentId = (ReviewCapturesWithoutDocumentId) this;
            if (documentId == null) {
                documentId = reviewCapturesWithoutDocumentId.getDocumentId();
            }
            String str = documentId;
            if (documents == null) {
                documents = reviewCapturesWithoutDocumentId.mo36512l();
            }
            return ReviewCapturesWithoutDocumentId.m36523p(reviewCapturesWithoutDocumentId, documents, str, null, uploadState, documentFileToDelete, false, false, null, 228, null);
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public a getCaptureState() {
            return this.captureState;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public String getDocumentId() {
            return this.documentId;
        }

        @NotNull
        /* JADX INFO: renamed from: l */
        public List<AbstractC8838e> mo36512l() {
            return this.documents;
        }

        @NotNull
        /* JADX INFO: renamed from: n, reason: from getter */
        public InterfaceC14187f getUploadState() {
            return this.uploadState;
        }

        /* JADX INFO: renamed from: no.u2$f$e, reason: from toString */
        @Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J@\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010\u0018¨\u0006,"}, m29992d2 = {"Lno/u2$f$e;", "Lno/u2$f;", BuildConfig.FLAVOR, "Lno/e;", "documents", BuildConfig.FLAVOR, "documentId", "Lno/u2$f$f;", "uploadState", "error", "<init>", "(Ljava/util/List;Ljava/lang/String;Lno/u2$f$f;Ljava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "o", "(Ljava/util/List;Ljava/lang/String;Lno/u2$f$f;Ljava/lang/String;)Lno/u2$f$e;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "l", "()Ljava/util/List;", "f", "Ljava/lang/String;", "k", "g", "Lno/u2$f$f;", "n", "()Lno/u2$f$f;", "h", "getError", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class UploadDocument extends f {

            @NotNull
            public static final Parcelable.Creator<UploadDocument> CREATOR = new a();

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<AbstractC8838e> documents;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @NotNull
            public final String documentId;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @NotNull
            public final InterfaceC14187f uploadState;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            @Nullable
            public final String error;

            /* JADX INFO: renamed from: no.u2$f$e$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a implements Parcelable.Creator<UploadDocument> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final UploadDocument createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    int i10 = parcel.readInt();
                    ArrayList arrayList = new ArrayList(i10);
                    for (int i11 = 0; i11 != i10; i11++) {
                        arrayList.add(parcel.readParcelable(UploadDocument.class.getClassLoader()));
                    }
                    return new UploadDocument(arrayList, parcel.readString(), (InterfaceC14187f) parcel.readParcelable(UploadDocument.class.getClassLoader()), parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final UploadDocument[] newArray(int i10) {
                    return new UploadDocument[i10];
                }
            }

            public /* synthetic */ UploadDocument(List list, String str, InterfaceC14187f interfaceC14187f, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, str, (i10 & 4) != 0 ? InterfaceC14187f.a.f33961a : interfaceC14187f, (i10 & 8) != 0 ? null : str2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: p */
            public static /* synthetic */ UploadDocument m36535p(UploadDocument uploadDocument, List list, String str, InterfaceC14187f interfaceC14187f, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = uploadDocument.documents;
                }
                if ((i10 & 2) != 0) {
                    str = uploadDocument.documentId;
                }
                if ((i10 & 4) != 0) {
                    interfaceC14187f = uploadDocument.uploadState;
                }
                if ((i10 & 8) != 0) {
                    str2 = uploadDocument.error;
                }
                return uploadDocument.m36536o(list, str, interfaceC14187f, str2);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UploadDocument)) {
                    return false;
                }
                UploadDocument uploadDocument = (UploadDocument) other;
                return Intrinsics.m30301c(this.documents, uploadDocument.documents) && Intrinsics.m30301c(this.documentId, uploadDocument.documentId) && Intrinsics.m30301c(this.uploadState, uploadDocument.uploadState) && Intrinsics.m30301c(this.error, uploadDocument.error);
            }

            public int hashCode() {
                int iHashCode = ((((this.documents.hashCode() * 31) + this.documentId.hashCode()) * 31) + this.uploadState.hashCode()) * 31;
                String str = this.error;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: k, reason: from getter */
            public String getDocumentId() {
                return this.documentId;
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: l */
            public List<AbstractC8838e> mo36512l() {
                return this.documents;
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: n, reason: from getter */
            public InterfaceC14187f getUploadState() {
                return this.uploadState;
            }

            @NotNull
            /* JADX INFO: renamed from: o */
            public final UploadDocument m36536o(@NotNull List<? extends AbstractC8838e> documents, @NotNull String documentId, @NotNull InterfaceC14187f uploadState, @Nullable String error) {
                Intrinsics.checkNotNullParameter(documents, "documents");
                Intrinsics.checkNotNullParameter(documentId, "documentId");
                Intrinsics.checkNotNullParameter(uploadState, "uploadState");
                return new UploadDocument(documents, documentId, uploadState, error);
            }

            @NotNull
            public String toString() {
                return "UploadDocument(documents=" + this.documents + ", documentId=" + this.documentId + ", uploadState=" + this.uploadState + ", error=" + this.error + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                List<AbstractC8838e> list = this.documents;
                dest.writeInt(list.size());
                Iterator<AbstractC8838e> it = list.iterator();
                while (it.hasNext()) {
                    dest.writeParcelable(it.next(), flags);
                }
                dest.writeString(this.documentId);
                dest.writeParcelable(this.uploadState, flags);
                dest.writeString(this.error);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public UploadDocument(@NotNull List<? extends AbstractC8838e> documents, @NotNull String documentId, @NotNull InterfaceC14187f uploadState, @Nullable String str) {
                super(a.None, uploadState, documentId, documents, null);
                Intrinsics.checkNotNullParameter(documents, "documents");
                Intrinsics.checkNotNullParameter(documentId, "documentId");
                Intrinsics.checkNotNullParameter(uploadState, "uploadState");
                this.documents = documents;
                this.documentId = documentId;
                this.uploadState = uploadState;
                this.error = str;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(a aVar, InterfaceC14187f interfaceC14187f, String str, List<? extends AbstractC8838e> list) {
            this.captureState = aVar;
            this.uploadState = interfaceC14187f;
            this.documentId = str;
            this.documents = list;
        }

        /* JADX INFO: renamed from: no.u2$f$b, reason: from toString */
        @Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJj\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u001a\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u00107\u001a\u0004\b:\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b;\u0010\u001e¨\u0006<"}, m29992d2 = {"Lno/u2$f$b;", "Lno/u2$f;", BuildConfig.FLAVOR, "Lno/e;", "documents", BuildConfig.FLAVOR, "documentId", "Lno/u2$f$a;", "captureState", "Lno/u2$f$f;", "uploadState", "documentFileToDelete", BuildConfig.FLAVOR, "shouldLoadDocuments", "shouldShowUploadOptionsDialog", "error", "<init>", "(Ljava/util/List;Ljava/lang/String;Lno/u2$f$a;Lno/u2$f$f;Lno/e;ZZLjava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "o", "(Ljava/util/List;Ljava/lang/String;Lno/u2$f$a;Lno/u2$f$f;Lno/e;ZZLjava/lang/String;)Lno/u2$f$b;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "l", "()Ljava/util/List;", "f", "Ljava/lang/String;", "k", "g", "Lno/u2$f$a;", "j", "()Lno/u2$f$a;", "h", "Lno/u2$f$f;", "n", "()Lno/u2$f$f;", "i", "Lno/e;", "q", "()Lno/e;", "Z", "s", "()Z", "t", "r", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class ReviewCaptures extends f {

            @NotNull
            public static final Parcelable.Creator<ReviewCaptures> CREATOR = new a();

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<AbstractC8838e> documents;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @NotNull
            public final String documentId;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @NotNull
            public final a captureState;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            @NotNull
            public final InterfaceC14187f uploadState;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            @Nullable
            public final AbstractC8838e documentFileToDelete;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            public final boolean shouldLoadDocuments;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
            public final boolean shouldShowUploadOptionsDialog;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
            @Nullable
            public final String error;

            /* JADX INFO: renamed from: no.u2$f$b$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a implements Parcelable.Creator<ReviewCaptures> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ReviewCaptures createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    int i10 = parcel.readInt();
                    ArrayList arrayList = new ArrayList(i10);
                    for (int i11 = 0; i11 != i10; i11++) {
                        arrayList.add(parcel.readParcelable(ReviewCaptures.class.getClassLoader()));
                    }
                    String string = parcel.readString();
                    a aVarValueOf = a.valueOf(parcel.readString());
                    InterfaceC14187f interfaceC14187f = (InterfaceC14187f) parcel.readParcelable(ReviewCaptures.class.getClassLoader());
                    AbstractC8838e abstractC8838e = (AbstractC8838e) parcel.readParcelable(ReviewCaptures.class.getClassLoader());
                    boolean z10 = true;
                    if (parcel.readInt() == 0) {
                        z10 = false;
                    }
                    return new ReviewCaptures(arrayList, string, aVarValueOf, interfaceC14187f, abstractC8838e, z10, parcel.readInt() != 0, parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ReviewCaptures[] newArray(int i10) {
                    return new ReviewCaptures[i10];
                }
            }

            public /* synthetic */ ReviewCaptures(List list, String str, a aVar, InterfaceC14187f interfaceC14187f, AbstractC8838e abstractC8838e, boolean z10, boolean z11, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, str, (i10 & 4) != 0 ? a.None : aVar, (i10 & 8) != 0 ? InterfaceC14187f.a.f33961a : interfaceC14187f, (i10 & 16) != 0 ? null : abstractC8838e, (i10 & 32) != 0 ? false : z10, (i10 & 64) != 0 ? false : z11, (i10 & Barcode.FORMAT_ITF) != 0 ? null : str2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: p */
            public static /* synthetic */ ReviewCaptures m36515p(ReviewCaptures reviewCaptures, List list, String str, a aVar, InterfaceC14187f interfaceC14187f, AbstractC8838e abstractC8838e, boolean z10, boolean z11, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = reviewCaptures.documents;
                }
                if ((i10 & 2) != 0) {
                    str = reviewCaptures.documentId;
                }
                if ((i10 & 4) != 0) {
                    aVar = reviewCaptures.captureState;
                }
                if ((i10 & 8) != 0) {
                    interfaceC14187f = reviewCaptures.uploadState;
                }
                if ((i10 & 16) != 0) {
                    abstractC8838e = reviewCaptures.documentFileToDelete;
                }
                if ((i10 & 32) != 0) {
                    z10 = reviewCaptures.shouldLoadDocuments;
                }
                if ((i10 & 64) != 0) {
                    z11 = reviewCaptures.shouldShowUploadOptionsDialog;
                }
                if ((i10 & Barcode.FORMAT_ITF) != 0) {
                    str2 = reviewCaptures.error;
                }
                boolean z12 = z11;
                String str3 = str2;
                AbstractC8838e abstractC8838e2 = abstractC8838e;
                boolean z13 = z10;
                return reviewCaptures.m36516o(list, str, aVar, interfaceC14187f, abstractC8838e2, z13, z12, str3);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ReviewCaptures)) {
                    return false;
                }
                ReviewCaptures reviewCaptures = (ReviewCaptures) other;
                return Intrinsics.m30301c(this.documents, reviewCaptures.documents) && Intrinsics.m30301c(this.documentId, reviewCaptures.documentId) && this.captureState == reviewCaptures.captureState && Intrinsics.m30301c(this.uploadState, reviewCaptures.uploadState) && Intrinsics.m30301c(this.documentFileToDelete, reviewCaptures.documentFileToDelete) && this.shouldLoadDocuments == reviewCaptures.shouldLoadDocuments && this.shouldShowUploadOptionsDialog == reviewCaptures.shouldShowUploadOptionsDialog && Intrinsics.m30301c(this.error, reviewCaptures.error);
            }

            public int hashCode() {
                int iHashCode = ((((((this.documents.hashCode() * 31) + this.documentId.hashCode()) * 31) + this.captureState.hashCode()) * 31) + this.uploadState.hashCode()) * 31;
                AbstractC8838e abstractC8838e = this.documentFileToDelete;
                int iHashCode2 = (((((iHashCode + (abstractC8838e == null ? 0 : abstractC8838e.hashCode())) * 31) + Boolean.hashCode(this.shouldLoadDocuments)) * 31) + Boolean.hashCode(this.shouldShowUploadOptionsDialog)) * 31;
                String str = this.error;
                return iHashCode2 + (str != null ? str.hashCode() : 0);
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: j, reason: from getter */
            public a getCaptureState() {
                return this.captureState;
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: k, reason: from getter */
            public String getDocumentId() {
                return this.documentId;
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: l */
            public List<AbstractC8838e> mo36512l() {
                return this.documents;
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: n, reason: from getter */
            public InterfaceC14187f getUploadState() {
                return this.uploadState;
            }

            @NotNull
            /* JADX INFO: renamed from: o */
            public final ReviewCaptures m36516o(@NotNull List<? extends AbstractC8838e> documents, @NotNull String documentId, @NotNull a captureState, @NotNull InterfaceC14187f uploadState, @Nullable AbstractC8838e documentFileToDelete, boolean shouldLoadDocuments, boolean shouldShowUploadOptionsDialog, @Nullable String error) {
                Intrinsics.checkNotNullParameter(documents, "documents");
                Intrinsics.checkNotNullParameter(documentId, "documentId");
                Intrinsics.checkNotNullParameter(captureState, "captureState");
                Intrinsics.checkNotNullParameter(uploadState, "uploadState");
                return new ReviewCaptures(documents, documentId, captureState, uploadState, documentFileToDelete, shouldLoadDocuments, shouldShowUploadOptionsDialog, error);
            }

            @Nullable
            /* JADX INFO: renamed from: q, reason: from getter */
            public final AbstractC8838e getDocumentFileToDelete() {
                return this.documentFileToDelete;
            }

            @Nullable
            /* JADX INFO: renamed from: r, reason: from getter */
            public final String getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: s, reason: from getter */
            public final boolean getShouldLoadDocuments() {
                return this.shouldLoadDocuments;
            }

            /* JADX INFO: renamed from: t, reason: from getter */
            public final boolean getShouldShowUploadOptionsDialog() {
                return this.shouldShowUploadOptionsDialog;
            }

            @NotNull
            public String toString() {
                return "ReviewCaptures(documents=" + this.documents + ", documentId=" + this.documentId + ", captureState=" + this.captureState + ", uploadState=" + this.uploadState + ", documentFileToDelete=" + this.documentFileToDelete + ", shouldLoadDocuments=" + this.shouldLoadDocuments + ", shouldShowUploadOptionsDialog=" + this.shouldShowUploadOptionsDialog + ", error=" + this.error + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                List<AbstractC8838e> list = this.documents;
                dest.writeInt(list.size());
                Iterator<AbstractC8838e> it = list.iterator();
                while (it.hasNext()) {
                    dest.writeParcelable(it.next(), flags);
                }
                dest.writeString(this.documentId);
                dest.writeString(this.captureState.name());
                dest.writeParcelable(this.uploadState, flags);
                dest.writeParcelable(this.documentFileToDelete, flags);
                dest.writeInt(this.shouldLoadDocuments ? 1 : 0);
                dest.writeInt(this.shouldShowUploadOptionsDialog ? 1 : 0);
                dest.writeString(this.error);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ReviewCaptures(@NotNull List<? extends AbstractC8838e> documents, @NotNull String documentId, @NotNull a captureState, @NotNull InterfaceC14187f uploadState, @Nullable AbstractC8838e abstractC8838e, boolean z10, boolean z11, @Nullable String str) {
                super(captureState, uploadState, documentId, documents, null);
                Intrinsics.checkNotNullParameter(documents, "documents");
                Intrinsics.checkNotNullParameter(documentId, "documentId");
                Intrinsics.checkNotNullParameter(captureState, "captureState");
                Intrinsics.checkNotNullParameter(uploadState, "uploadState");
                this.documents = documents;
                this.documentId = documentId;
                this.captureState = captureState;
                this.uploadState = uploadState;
                this.documentFileToDelete = abstractC8838e;
                this.shouldLoadDocuments = z10;
                this.shouldShowUploadOptionsDialog = z11;
                this.error = str;
            }
        }

        /* JADX INFO: renamed from: no.u2$f$c, reason: from toString */
        @Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJl\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u001a\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u00107\u001a\u0004\b:\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b;\u0010\u001e¨\u0006<"}, m29992d2 = {"Lno/u2$f$c;", "Lno/u2$f;", BuildConfig.FLAVOR, "Lno/e;", "documents", BuildConfig.FLAVOR, "documentId", "Lno/u2$f$a;", "captureState", "Lno/u2$f$f;", "uploadState", "documentFileToDelete", BuildConfig.FLAVOR, "reloadingFromPreviousSession", "shouldShowUploadOptionsDialog", "error", "<init>", "(Ljava/util/List;Ljava/lang/String;Lno/u2$f$a;Lno/u2$f$f;Lno/e;ZZLjava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "o", "(Ljava/util/List;Ljava/lang/String;Lno/u2$f$a;Lno/u2$f$f;Lno/e;ZZLjava/lang/String;)Lno/u2$f$c;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/List;", "l", "()Ljava/util/List;", "f", "Ljava/lang/String;", "k", "g", "Lno/u2$f$a;", "j", "()Lno/u2$f$a;", "h", "Lno/u2$f$f;", "n", "()Lno/u2$f$f;", "i", "Lno/e;", "getDocumentFileToDelete", "()Lno/e;", "Z", "r", "()Z", "s", "q", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class ReviewCapturesWithoutDocumentId extends f {

            @NotNull
            public static final Parcelable.Creator<ReviewCapturesWithoutDocumentId> CREATOR = new a();

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<AbstractC8838e> documents;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @Nullable
            public final String documentId;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @NotNull
            public final a captureState;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            @NotNull
            public final InterfaceC14187f uploadState;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            @Nullable
            public final AbstractC8838e documentFileToDelete;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            public final boolean reloadingFromPreviousSession;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
            public final boolean shouldShowUploadOptionsDialog;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
            @Nullable
            public final String error;

            /* JADX INFO: renamed from: no.u2$f$c$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a implements Parcelable.Creator<ReviewCapturesWithoutDocumentId> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ReviewCapturesWithoutDocumentId createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    int i10 = parcel.readInt();
                    ArrayList arrayList = new ArrayList(i10);
                    for (int i11 = 0; i11 != i10; i11++) {
                        arrayList.add(parcel.readParcelable(ReviewCapturesWithoutDocumentId.class.getClassLoader()));
                    }
                    String string = parcel.readString();
                    a aVarValueOf = a.valueOf(parcel.readString());
                    InterfaceC14187f interfaceC14187f = (InterfaceC14187f) parcel.readParcelable(ReviewCapturesWithoutDocumentId.class.getClassLoader());
                    AbstractC8838e abstractC8838e = (AbstractC8838e) parcel.readParcelable(ReviewCapturesWithoutDocumentId.class.getClassLoader());
                    boolean z10 = true;
                    if (parcel.readInt() == 0) {
                        z10 = false;
                    }
                    return new ReviewCapturesWithoutDocumentId(arrayList, string, aVarValueOf, interfaceC14187f, abstractC8838e, z10, parcel.readInt() != 0, parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ReviewCapturesWithoutDocumentId[] newArray(int i10) {
                    return new ReviewCapturesWithoutDocumentId[i10];
                }
            }

            public /* synthetic */ ReviewCapturesWithoutDocumentId(List list, String str, a aVar, InterfaceC14187f interfaceC14187f, AbstractC8838e abstractC8838e, boolean z10, boolean z11, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, str, (i10 & 4) != 0 ? a.None : aVar, (i10 & 8) != 0 ? InterfaceC14187f.a.f33961a : interfaceC14187f, (i10 & 16) != 0 ? null : abstractC8838e, (i10 & 32) != 0 ? false : z10, (i10 & 64) != 0 ? false : z11, (i10 & Barcode.FORMAT_ITF) != 0 ? null : str2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: p */
            public static /* synthetic */ ReviewCapturesWithoutDocumentId m36523p(ReviewCapturesWithoutDocumentId reviewCapturesWithoutDocumentId, List list, String str, a aVar, InterfaceC14187f interfaceC14187f, AbstractC8838e abstractC8838e, boolean z10, boolean z11, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    list = reviewCapturesWithoutDocumentId.documents;
                }
                if ((i10 & 2) != 0) {
                    str = reviewCapturesWithoutDocumentId.documentId;
                }
                if ((i10 & 4) != 0) {
                    aVar = reviewCapturesWithoutDocumentId.captureState;
                }
                if ((i10 & 8) != 0) {
                    interfaceC14187f = reviewCapturesWithoutDocumentId.uploadState;
                }
                if ((i10 & 16) != 0) {
                    abstractC8838e = reviewCapturesWithoutDocumentId.documentFileToDelete;
                }
                if ((i10 & 32) != 0) {
                    z10 = reviewCapturesWithoutDocumentId.reloadingFromPreviousSession;
                }
                if ((i10 & 64) != 0) {
                    z11 = reviewCapturesWithoutDocumentId.shouldShowUploadOptionsDialog;
                }
                if ((i10 & Barcode.FORMAT_ITF) != 0) {
                    str2 = reviewCapturesWithoutDocumentId.error;
                }
                boolean z12 = z11;
                String str3 = str2;
                AbstractC8838e abstractC8838e2 = abstractC8838e;
                boolean z13 = z10;
                return reviewCapturesWithoutDocumentId.m36524o(list, str, aVar, interfaceC14187f, abstractC8838e2, z13, z12, str3);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ReviewCapturesWithoutDocumentId)) {
                    return false;
                }
                ReviewCapturesWithoutDocumentId reviewCapturesWithoutDocumentId = (ReviewCapturesWithoutDocumentId) other;
                return Intrinsics.m30301c(this.documents, reviewCapturesWithoutDocumentId.documents) && Intrinsics.m30301c(this.documentId, reviewCapturesWithoutDocumentId.documentId) && this.captureState == reviewCapturesWithoutDocumentId.captureState && Intrinsics.m30301c(this.uploadState, reviewCapturesWithoutDocumentId.uploadState) && Intrinsics.m30301c(this.documentFileToDelete, reviewCapturesWithoutDocumentId.documentFileToDelete) && this.reloadingFromPreviousSession == reviewCapturesWithoutDocumentId.reloadingFromPreviousSession && this.shouldShowUploadOptionsDialog == reviewCapturesWithoutDocumentId.shouldShowUploadOptionsDialog && Intrinsics.m30301c(this.error, reviewCapturesWithoutDocumentId.error);
            }

            public int hashCode() {
                int iHashCode = this.documents.hashCode() * 31;
                String str = this.documentId;
                int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.captureState.hashCode()) * 31) + this.uploadState.hashCode()) * 31;
                AbstractC8838e abstractC8838e = this.documentFileToDelete;
                int iHashCode3 = (((((iHashCode2 + (abstractC8838e == null ? 0 : abstractC8838e.hashCode())) * 31) + Boolean.hashCode(this.reloadingFromPreviousSession)) * 31) + Boolean.hashCode(this.shouldShowUploadOptionsDialog)) * 31;
                String str2 = this.error;
                return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: j, reason: from getter */
            public a getCaptureState() {
                return this.captureState;
            }

            @Override // no.C8907u2.f
            @Nullable
            /* JADX INFO: renamed from: k, reason: from getter */
            public String getDocumentId() {
                return this.documentId;
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: l */
            public List<AbstractC8838e> mo36512l() {
                return this.documents;
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: n, reason: from getter */
            public InterfaceC14187f getUploadState() {
                return this.uploadState;
            }

            @NotNull
            /* JADX INFO: renamed from: o */
            public final ReviewCapturesWithoutDocumentId m36524o(@NotNull List<? extends AbstractC8838e> documents, @Nullable String documentId, @NotNull a captureState, @NotNull InterfaceC14187f uploadState, @Nullable AbstractC8838e documentFileToDelete, boolean reloadingFromPreviousSession, boolean shouldShowUploadOptionsDialog, @Nullable String error) {
                Intrinsics.checkNotNullParameter(documents, "documents");
                Intrinsics.checkNotNullParameter(captureState, "captureState");
                Intrinsics.checkNotNullParameter(uploadState, "uploadState");
                return new ReviewCapturesWithoutDocumentId(documents, documentId, captureState, uploadState, documentFileToDelete, reloadingFromPreviousSession, shouldShowUploadOptionsDialog, error);
            }

            @Nullable
            /* JADX INFO: renamed from: q, reason: from getter */
            public final String getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: r, reason: from getter */
            public final boolean getReloadingFromPreviousSession() {
                return this.reloadingFromPreviousSession;
            }

            /* JADX INFO: renamed from: s, reason: from getter */
            public final boolean getShouldShowUploadOptionsDialog() {
                return this.shouldShowUploadOptionsDialog;
            }

            @NotNull
            public String toString() {
                return "ReviewCapturesWithoutDocumentId(documents=" + this.documents + ", documentId=" + this.documentId + ", captureState=" + this.captureState + ", uploadState=" + this.uploadState + ", documentFileToDelete=" + this.documentFileToDelete + ", reloadingFromPreviousSession=" + this.reloadingFromPreviousSession + ", shouldShowUploadOptionsDialog=" + this.shouldShowUploadOptionsDialog + ", error=" + this.error + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                List<AbstractC8838e> list = this.documents;
                dest.writeInt(list.size());
                Iterator<AbstractC8838e> it = list.iterator();
                while (it.hasNext()) {
                    dest.writeParcelable(it.next(), flags);
                }
                dest.writeString(this.documentId);
                dest.writeString(this.captureState.name());
                dest.writeParcelable(this.uploadState, flags);
                dest.writeParcelable(this.documentFileToDelete, flags);
                dest.writeInt(this.reloadingFromPreviousSession ? 1 : 0);
                dest.writeInt(this.shouldShowUploadOptionsDialog ? 1 : 0);
                dest.writeString(this.error);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ReviewCapturesWithoutDocumentId(@NotNull List<? extends AbstractC8838e> documents, @Nullable String str, @NotNull a captureState, @NotNull InterfaceC14187f uploadState, @Nullable AbstractC8838e abstractC8838e, boolean z10, boolean z11, @Nullable String str2) {
                super(captureState, uploadState, str, documents, null);
                Intrinsics.checkNotNullParameter(documents, "documents");
                Intrinsics.checkNotNullParameter(captureState, "captureState");
                Intrinsics.checkNotNullParameter(uploadState, "uploadState");
                this.documents = documents;
                this.documentId = str;
                this.captureState = captureState;
                this.uploadState = uploadState;
                this.documentFileToDelete = abstractC8838e;
                this.reloadingFromPreviousSession = z10;
                this.shouldShowUploadOptionsDialog = z11;
                this.error = str2;
            }
        }

        /* JADX INFO: renamed from: no.u2$f$d, reason: from toString */
        @Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J:\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u001a\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m29992d2 = {"Lno/u2$f$d;", "Lno/u2$f;", "Lno/u2$f$a;", "captureState", "Lno/u2$f$f;", "uploadState", BuildConfig.FLAVOR, "documentId", BuildConfig.FLAVOR, "shouldShowUploadOptionsDialog", "<init>", "(Lno/u2$f$a;Lno/u2$f$f;Ljava/lang/String;Z)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "o", "(Lno/u2$f$a;Lno/u2$f$f;Ljava/lang/String;Z)Lno/u2$f$d;", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "e", "Lno/u2$f$a;", "j", "()Lno/u2$f$a;", "f", "Lno/u2$f$f;", "n", "()Lno/u2$f$f;", "g", "Ljava/lang/String;", "k", "h", "Z", "q", "()Z", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Start extends f {

            @NotNull
            public static final Parcelable.Creator<Start> CREATOR = new a();

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final a captureState;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @NotNull
            public final InterfaceC14187f uploadState;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @Nullable
            public final String documentId;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            public final boolean shouldShowUploadOptionsDialog;

            /* JADX INFO: renamed from: no.u2$f$d$a */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class a implements Parcelable.Creator<Start> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Start createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Start(a.valueOf(parcel.readString()), (InterfaceC14187f) parcel.readParcelable(Start.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Start[] newArray(int i10) {
                    return new Start[i10];
                }
            }

            public /* synthetic */ Start(a aVar, InterfaceC14187f interfaceC14187f, String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? a.None : aVar, (i10 & 2) != 0 ? InterfaceC14187f.a.f33961a : interfaceC14187f, str, (i10 & 8) != 0 ? false : z10);
            }

            /* JADX INFO: renamed from: p */
            public static /* synthetic */ Start m36530p(Start start, a aVar, InterfaceC14187f interfaceC14187f, String str, boolean z10, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    aVar = start.captureState;
                }
                if ((i10 & 2) != 0) {
                    interfaceC14187f = start.uploadState;
                }
                if ((i10 & 4) != 0) {
                    str = start.documentId;
                }
                if ((i10 & 8) != 0) {
                    z10 = start.shouldShowUploadOptionsDialog;
                }
                return start.m36531o(aVar, interfaceC14187f, str, z10);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Start)) {
                    return false;
                }
                Start start = (Start) other;
                return this.captureState == start.captureState && Intrinsics.m30301c(this.uploadState, start.uploadState) && Intrinsics.m30301c(this.documentId, start.documentId) && this.shouldShowUploadOptionsDialog == start.shouldShowUploadOptionsDialog;
            }

            public int hashCode() {
                int iHashCode = ((this.captureState.hashCode() * 31) + this.uploadState.hashCode()) * 31;
                String str = this.documentId;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.shouldShowUploadOptionsDialog);
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: j, reason: from getter */
            public a getCaptureState() {
                return this.captureState;
            }

            @Override // no.C8907u2.f
            @Nullable
            /* JADX INFO: renamed from: k, reason: from getter */
            public String getDocumentId() {
                return this.documentId;
            }

            @Override // no.C8907u2.f
            @NotNull
            /* JADX INFO: renamed from: n, reason: from getter */
            public InterfaceC14187f getUploadState() {
                return this.uploadState;
            }

            @NotNull
            /* JADX INFO: renamed from: o */
            public final Start m36531o(@NotNull a captureState, @NotNull InterfaceC14187f uploadState, @Nullable String documentId, boolean shouldShowUploadOptionsDialog) {
                Intrinsics.checkNotNullParameter(captureState, "captureState");
                Intrinsics.checkNotNullParameter(uploadState, "uploadState");
                return new Start(captureState, uploadState, documentId, shouldShowUploadOptionsDialog);
            }

            /* JADX INFO: renamed from: q, reason: from getter */
            public final boolean getShouldShowUploadOptionsDialog() {
                return this.shouldShowUploadOptionsDialog;
            }

            @NotNull
            public String toString() {
                return "Start(captureState=" + this.captureState + ", uploadState=" + this.uploadState + ", documentId=" + this.documentId + ", shouldShowUploadOptionsDialog=" + this.shouldShowUploadOptionsDialog + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.captureState.name());
                dest.writeParcelable(this.uploadState, flags);
                dest.writeString(this.documentId);
                dest.writeInt(this.shouldShowUploadOptionsDialog ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Start(@NotNull a captureState, @NotNull InterfaceC14187f uploadState, @Nullable String str, boolean z10) {
                super(captureState, uploadState, str, C7220p.m30215k(), null);
                Intrinsics.checkNotNullParameter(captureState, "captureState");
                Intrinsics.checkNotNullParameter(uploadState, "uploadState");
                this.captureState = captureState;
                this.uploadState = uploadState;
                this.documentId = str;
                this.shouldShowUploadOptionsDialog = z10;
            }
        }
    }

    /* JADX INFO: renamed from: no.u2$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33965a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f33966b;

        static {
            int[] iArr = new int[EnumC5397s1.values().length];
            try {
                iArr[EnumC5397s1.PermissionGranted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5397s1.PermissionRejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5397s1.SettingsLaunched.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33965a = iArr;
            int[] iArr2 = new int[f.a.values().length];
            try {
                iArr2[f.a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[f.a.CheckCameraPermissions.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[f.a.CameraRunning.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[f.a.SelectFileFromDocuments.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[f.a.SelectImageFromPhotoLibrary.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            f33966b = iArr2;
        }
    }

    /* JADX INFO: renamed from: no.u2$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.DocumentWorkflow$render$4", m26366f = "DocumentWorkflow.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f33967t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, f, c, Object>.a f33968u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8907u2 f33969v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f33970w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(AbstractC7629k<? super Input, f, ? extends c, ? extends Object>.a aVar, C8907u2 c8907u2, String str, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f33968u = aVar;
            this.f33969v = c8907u2;
            this.f33970w = str;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m36550p(String str, AbstractC7636r.c cVar) {
            Object objM31587c = cVar.m31587c();
            f.ReviewCapturesWithoutDocumentId reviewCapturesWithoutDocumentId = objM31587c instanceof f.ReviewCapturesWithoutDocumentId ? (f.ReviewCapturesWithoutDocumentId) objM31587c : null;
            if (reviewCapturesWithoutDocumentId == null) {
                return Unit.f28062a;
            }
            cVar.m31589e(new f.ReviewCaptures(reviewCapturesWithoutDocumentId.mo36512l(), str, null, new f.InterfaceC14187f.UploadFiles(str), null, false, false, reviewCapturesWithoutDocumentId.getError(), 116, null));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new h(this.f33968u, this.f33969v, this.f33970w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f33967t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC7626h<AbstractC7636r<? super Input, f, ? extends c>> interfaceC7626hMo31523d = this.f33968u.mo31523d();
            C8907u2 c8907u2 = this.f33969v;
            final String str = this.f33970w;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.v2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8907u2.h.m36550p(str, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: no.u2$i */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.DocumentWorkflow$run$4", m26366f = "DocumentWorkflow.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f33971t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, f, c, Object>.a f33972u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8907u2 f33973v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ f.InterfaceC14187f f33974w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(AbstractC7629k<? super Input, f, ? extends c, ? extends Object>.a aVar, C8907u2 c8907u2, f.InterfaceC14187f interfaceC14187f, InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f33972u = aVar;
            this.f33973v = c8907u2;
            this.f33974w = interfaceC14187f;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m36552p(f.InterfaceC14187f interfaceC14187f, AbstractC7636r.c cVar) {
            cVar.m31589e(f.m36506i((f) cVar.m31587c(), new f.InterfaceC14187f.ReadyToSubmit(((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId()), null, null, null, 14, null));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new i(this.f33972u, this.f33973v, this.f33974w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f33971t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC7626h<AbstractC7636r<? super Input, f, ? extends c>> interfaceC7626hMo31523d = this.f33972u.mo31523d();
            C8907u2 c8907u2 = this.f33973v;
            final f.InterfaceC14187f interfaceC14187f = this.f33974w;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.w2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8907u2.i.m36552p(interfaceC14187f, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    public C8907u2(@NotNull InterfaceC7468s imageLoader, @NotNull Context applicationContext, @NotNull C5382n1 permissionRequestWorkflow, @NotNull C8828c documentCameraWorker, @NotNull C8923y2.b documentsSelectWorkerFactory, @NotNull C3204a.a documentCreateWorker, @NotNull C3208e.a documentLoadWorker, @NotNull C3206c.a documentFileUploadWorker, @NotNull C10090a.a documentFileDeleteWorker, @NotNull C3210g.a documentSubmitWorker, @NotNull C6664b navigationStateManager, @NotNull C3888c externalEventLogger, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(permissionRequestWorkflow, "permissionRequestWorkflow");
        Intrinsics.checkNotNullParameter(documentCameraWorker, "documentCameraWorker");
        Intrinsics.checkNotNullParameter(documentsSelectWorkerFactory, "documentsSelectWorkerFactory");
        Intrinsics.checkNotNullParameter(documentCreateWorker, "documentCreateWorker");
        Intrinsics.checkNotNullParameter(documentLoadWorker, "documentLoadWorker");
        Intrinsics.checkNotNullParameter(documentFileUploadWorker, "documentFileUploadWorker");
        Intrinsics.checkNotNullParameter(documentFileDeleteWorker, "documentFileDeleteWorker");
        Intrinsics.checkNotNullParameter(documentSubmitWorker, "documentSubmitWorker");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.imageLoader = imageLoader;
        this.applicationContext = applicationContext;
        this.permissionRequestWorkflow = permissionRequestWorkflow;
        this.documentCameraWorker = documentCameraWorker;
        this.documentsSelectWorkerFactory = documentsSelectWorkerFactory;
        this.documentCreateWorker = documentCreateWorker;
        this.documentLoadWorker = documentLoadWorker;
        this.documentFileUploadWorker = documentFileUploadWorker;
        this.documentFileDeleteWorker = documentFileDeleteWorker;
        this.documentSubmitWorker = documentSubmitWorker;
        this.navigationStateManager = navigationStateManager;
        this.externalEventLogger = externalEventLogger;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: A1 */
    public static final AbstractC7636r m36283A1(final C8907u2 c8907u2, final f fVar, final C5382n1.Output it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.c1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36285B1(it, c8907u2, fVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: B1 */
    public static final Unit m36285B1(C5382n1.Output output, C8907u2 c8907u2, f fVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        int i10 = g.f33965a[output.getPermissionState().getResult().ordinal()];
        if (i10 == 1) {
            C8828c c8828c = c8907u2.documentCameraWorker;
            String string = c8907u2.applicationContext.getString(C6910g.f27258b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            action.m31589e(c8828c.m36222e(string) ? fVar.m36507a(f.a.CameraRunning) : fVar.m36507a(f.a.None));
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new C13944l();
            }
            action.m31589e(fVar.m36507a(f.a.None));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C0 */
    public static final Unit m36287C0(C8907u2 c8907u2, AbstractC7629k.a aVar, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8907u2.m36429K0(aVar, a.g.f33846a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C1 */
    public static final AbstractC7636r m36288C1(C8907u2 c8907u2, final C3208e.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C3208e.b.C14016b) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.p1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36291D1(it, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C3208e.b.a) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.q1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36294E1(it, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: D0 */
    public static final Unit m36290D0(C8907u2 c8907u2, AbstractC7629k.a aVar, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8907u2.m36429K0(aVar, a.h.f33847a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D1 */
    public static final Unit m36291D1(C3208e.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        f.ReviewCaptures reviewCaptures = objM31587c instanceof f.ReviewCaptures ? (f.ReviewCaptures) objM31587c : null;
        if (reviewCaptures == null) {
            return Unit.f28062a;
        }
        f.InterfaceC14187f.ReadyToSubmit readyToSubmit = new f.InterfaceC14187f.ReadyToSubmit(reviewCaptures.getDocumentId());
        List<AbstractC8838e> listM16709a = ((C3208e.b.C14016b) bVar).m16709a();
        List<AbstractC8838e> listMo36512l = reviewCaptures.mo36512l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo36512l) {
            if (obj instanceof AbstractC8838e.Local) {
                arrayList.add(obj);
            }
        }
        action.m31589e(f.ReviewCaptures.m36515p(reviewCaptures, CollectionsKt.m30052w0(listM16709a, arrayList), null, null, readyToSubmit, null, false, false, null, 214, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E0 */
    public static final Unit m36293E0(C8907u2 c8907u2, AbstractC7629k.a aVar, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8907u2.m36429K0(aVar, a.j.f33849a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E1 */
    public static final Unit m36294E1(C3208e.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new c.Errored(((C3208e.b.a) bVar).getCause()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m36296F0(C8907u2 c8907u2, AbstractC7629k.a aVar, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8907u2.m36429K0(aVar, a.e.f33843a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F1 */
    public static final Unit m36297F1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.g.f33846a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G0 */
    public static final Unit m36299G0(C8907u2 c8907u2, AbstractC7629k.a aVar, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8907u2.m36429K0(aVar, a.g.f33846a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G1 */
    public static final Unit m36300G1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.h.f33847a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H0 */
    public static final Unit m36302H0(C8907u2 c8907u2, AbstractC7629k.a aVar, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8907u2.m36429K0(aVar, a.h.f33847a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I0 */
    public static final Unit m36304I0(C8907u2 c8907u2, AbstractC7629k.a aVar, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c8907u2.m36429K0(aVar, a.j.f33849a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J1 */
    public static final AbstractC7636r m36306J1(C8907u2 c8907u2, final Input input, final C8828c.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C8828c.b.C14180b) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.k2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36308K1(it, input, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (Intrinsics.m30301c(it, C8828c.b.a.f33624a)) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.l2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36311L1((AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: K1 */
    public static final Unit m36308K1(C8828c.b bVar, Input input, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        f.InterfaceC14187f uploadState = ((f) action.m31587c()).getUploadState();
        f.a aVar = null;
        AbstractC8838e abstractC8838e = null;
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        action.m31589e(new f.ReviewCapturesWithoutDocumentId(CollectionsKt.m30009H0(CollectionsKt.m30053x0(((f) action.m31587c()).mo36512l(), new AbstractC8838e.Local(((C8828c.b.C14180b) bVar).getAbsoluteFilePath(), EnumC8818a.MANUAL, 0, 4, null)), input.getDocumentFileLimit()), ((f) action.m31587c()).getDocumentId(), aVar, uploadState, abstractC8838e, z10, z11, str, 244, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L0 */
    public static final Unit m36310L0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(c.b.f33881a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L1 */
    public static final Unit m36311L1(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(((f) action.m31587c()).m36507a(f.a.None));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M0 */
    public static final Unit m36313M0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(c.a.f33880a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M1 */
    public static final AbstractC7636r m36314M1(final C8907u2 c8907u2, final Input input, final f fVar, final C8923y2.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C8923y2.c.Success) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.m2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36317N1(it, input, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C8923y2.c.Failure) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.n2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36320O1(it, input, c8907u2, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (Intrinsics.m30301c(it, C8923y2.c.a.f34027a)) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.o2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36323P1(fVar, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: N0 */
    public static final Unit m36316N0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(((f) action.m31587c()).m36507a(f.a.SelectFileFromDocuments).m36508f(false));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N1 */
    public static final Unit m36317N1(C8923y2.c cVar, Input input, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        f.a aVar = null;
        action.m31589e(new f.ReviewCapturesWithoutDocumentId(CollectionsKt.m30009H0(CollectionsKt.m30052w0(((f) action.m31587c()).mo36512l(), C8819a0.m36214b(((C8923y2.c.Success) cVar).m36588a())), input.getDocumentFileLimit()), ((f) action.m31587c()).getDocumentId(), aVar, ((f) action.m31587c()).getUploadState(), null, false, false, null, 244, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O0 */
    public static final Unit m36319O0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(((f) action.m31587c()).m36507a(f.a.SelectImageFromPhotoLibrary).m36508f(false));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O1 */
    public static final Unit m36320O1(C8923y2.c cVar, Input input, C8907u2 c8907u2, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        f.a aVar = null;
        action.m31589e(new f.ReviewCapturesWithoutDocumentId(CollectionsKt.m30009H0(CollectionsKt.m30052w0(((f) action.m31587c()).mo36512l(), C8819a0.m36214b(((C8923y2.c.Failure) cVar).m36587a())), input.getDocumentFileLimit()), ((f) action.m31587c()).getDocumentId(), aVar, ((f) action.m31587c()).getUploadState(), null, false, false, c8907u2.applicationContext.getString(C6910g.f27271m), 116, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P0 */
    public static final Unit m36322P0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(((f) action.m31587c()).m36507a(f.a.CheckCameraPermissions).m36508f(false));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P1 */
    public static final Unit m36323P1(f fVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(fVar.m36507a(f.a.None));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q0 */
    public static final Unit m36325Q0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(((f) action.m31587c()).m36508f(true));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q1 */
    public static final AbstractC7636r m36326Q1(C8907u2 c8907u2, final C3204a.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C3204a.b.C14012b) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.d2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36329R1(it, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C3204a.b.Error) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.f2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36332S1(it, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: R0 */
    public static final Unit m36328R0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(((f) action.m31587c()).m36508f(false));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R1 */
    public static final Unit m36329R1(C3204a.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        C3204a.b.C14012b c14012b = (C3204a.b.C14012b) bVar;
        action.m31589e(f.m36506i((f) action.m31587c(), new f.InterfaceC14187f.ReadyToSubmit(c14012b.getDocumentId()), c14012b.getDocumentId(), null, null, 12, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S0 */
    public static final Unit m36331S0(a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (action.m31587c() instanceof f.ReviewCaptures) {
            a.RemoveDocument removeDocument = (a.RemoveDocument) aVar;
            action.m31589e(f.m36506i((f) action.m31587c(), new f.InterfaceC14187f.DeleteFiles(removeDocument.getDocumentId()), null, null, removeDocument.getDocument(), 6, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S1 */
    public static final Unit m36332S1(C3204a.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        C3204a.b.Error error = (C3204a.b.Error) bVar;
        if (!error.getCause().isRecoverable()) {
            action.m31588d(new c.Errored(error.getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T0 */
    public static final Unit m36334T0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        f fVar = (f) action.m31587c();
        if (fVar instanceof f.ReviewCaptures) {
            action.m31589e(f.ReviewCaptures.m36515p((f.ReviewCaptures) fVar, null, null, null, null, null, false, false, null, 127, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T1 */
    public static final AbstractC7636r m36335T1(final C8907u2 c8907u2, final f.InterfaceC14187f interfaceC14187f, final AbstractC8838e.Local local, final Input input, final C3206c.b response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof C3206c.b.d) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.g2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36338U1(interfaceC14187f, response, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (response instanceof C3206c.b.c) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.h2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36340V1(local, response, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (response instanceof C3206c.b.a) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.i2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36343W1(local, interfaceC14187f, response, c8907u2, input, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (response instanceof C3206c.b.C14013b) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.j2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36346X1(response, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: U0 */
    public static final Unit m36337U0(a aVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        a.Submit submit = (a.Submit) aVar;
        action.m31589e(new f.UploadDocument(((f) action.m31587c()).mo36512l(), submit.getDocumentId(), new f.InterfaceC14187f.ReadyToSubmit(submit.getDocumentId()), null, 8, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U1 */
    public static final Unit m36338U1(f.InterfaceC14187f interfaceC14187f, C3206c.b bVar, AbstractC7636r.c action) {
        f.InterfaceC14187f readyToSubmit;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        List<AbstractC8838e> listMo36512l = ((f) action.m31587c()).mo36512l();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listMo36512l, 10));
        for (Parcelable parcelableM16690a : listMo36512l) {
            C3206c.b.d dVar = (C3206c.b.d) bVar;
            if (Intrinsics.m30301c(parcelableM16690a, dVar.getOldLocalDocument())) {
                parcelableM16690a = dVar.getNewRemoteDocument();
            }
            arrayList.add(parcelableM16690a);
        }
        if (arrayList.isEmpty()) {
            readyToSubmit = new f.InterfaceC14187f.ReadyToSubmit(((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
            break;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                readyToSubmit = new f.InterfaceC14187f.ReadyToSubmit(((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                break;
            }
            Object obj = arrayList.get(i10);
            i10++;
            if (((AbstractC8838e) obj) instanceof AbstractC8838e.Local) {
                readyToSubmit = new f.InterfaceC14187f.UploadFiles(((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                break;
            }
        }
        action.m31589e(f.m36506i((f) action.m31587c(), readyToSubmit, null, arrayList, null, 10, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V1 */
    public static final Unit m36340V1(AbstractC8838e.Local local, C3206c.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        List<AbstractC8838e> listMo36512l = ((f) action.m31587c()).mo36512l();
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listMo36512l, 10));
        for (Parcelable parcelableM36227f : listMo36512l) {
            if ((parcelableM36227f instanceof AbstractC8838e.Local) && Intrinsics.m30301c(parcelableM36227f, local)) {
                parcelableM36227f = AbstractC8838e.Local.m36227f((AbstractC8838e.Local) parcelableM36227f, null, null, ((C3206c.b.c) bVar).getProgressPercentage(), 3, null);
            }
            arrayList.add(parcelableM36227f);
        }
        action.m31589e(f.m36506i((f) action.m31587c(), ((f) action.m31587c()).getUploadState(), null, arrayList, null, 10, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W0 */
    public static final Unit m36342W0(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.C14184a.f33839a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W1 */
    public static final Unit m36343W1(AbstractC8838e.Local local, f.InterfaceC14187f interfaceC14187f, C3206c.b bVar, C8907u2 c8907u2, Input input, AbstractC7636r.c action) {
        f.InterfaceC14187f uploadFiles;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        List listV0 = CollectionsKt.m30051v0(((f) action.m31587c()).mo36512l(), local);
        List list = listV0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    uploadFiles = new f.InterfaceC14187f.ReadyToSubmit(((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                    break;
                }
                if (((AbstractC8838e) it.next()) instanceof AbstractC8838e.Local) {
                    uploadFiles = new f.InterfaceC14187f.UploadFiles(((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                    break;
                }
            }
        } else {
            uploadFiles = new f.InterfaceC14187f.ReadyToSubmit(((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
            break;
        }
        f.InterfaceC14187f interfaceC14187f2 = uploadFiles;
        C3206c.b.a aVar = (C3206c.b.a) bVar;
        AbstractC8838e abstractC8838e = null;
        action.m31589e(new f.ReviewCaptures(listV0, ((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId(), f.a.None, interfaceC14187f2, abstractC8838e, aVar.getCause() instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.FileLimitExceededError, false, C8819a0.m36215c(aVar.getCause(), c8907u2.applicationContext, input), 80, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X0 */
    public static final Unit m36345X0(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X1 */
    public static final Unit m36346X1(C3206c.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new c.Errored(((C3206c.b.C14013b) bVar).getCause()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y0 */
    public static final Unit m36348Y0(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.j.f33849a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y1 */
    public static final AbstractC7636r m36349Y1(C8907u2 c8907u2, final AbstractC8838e.Remote remote, final f.InterfaceC14187f interfaceC14187f, final C10090a.b response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.q2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36352Z1(remote, interfaceC14187f, response, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: Z0 */
    public static final Unit m36351Z0(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.e.f33843a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z1 */
    public static final Unit m36352Z1(AbstractC8838e.Remote remote, f.InterfaceC14187f interfaceC14187f, C10090a.b bVar, AbstractC7636r.c action) {
        f.InterfaceC14187f uploadFiles;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        f.ReviewCaptures reviewCaptures = objM31587c instanceof f.ReviewCaptures ? (f.ReviewCaptures) objM31587c : null;
        if (reviewCaptures == null) {
            return Unit.f28062a;
        }
        List listV0 = CollectionsKt.m30051v0(reviewCaptures.mo36512l(), remote);
        List list = listV0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    uploadFiles = new f.InterfaceC14187f.ReadyToSubmit(((f.InterfaceC14187f.DeleteFiles) interfaceC14187f).getDocumentId());
                    break;
                }
                if (((AbstractC8838e) it.next()) instanceof AbstractC8838e.Local) {
                    uploadFiles = new f.InterfaceC14187f.UploadFiles(((f.InterfaceC14187f.DeleteFiles) interfaceC14187f).getDocumentId());
                    break;
                }
            }
        } else {
            uploadFiles = new f.InterfaceC14187f.ReadyToSubmit(((f.InterfaceC14187f.DeleteFiles) interfaceC14187f).getDocumentId());
            break;
        }
        f.InterfaceC14187f interfaceC14187f2 = uploadFiles;
        if (bVar instanceof C10090a.b.C14205b) {
            action.m31589e(f.ReviewCaptures.m36515p(reviewCaptures, listV0, null, null, interfaceC14187f2, null, false, false, null, 230, null));
        } else {
            if (!(bVar instanceof C10090a.b.Error)) {
                throw new C13944l();
            }
            action.m31588d(new c.Errored(((C10090a.b.Error) bVar).getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a1 */
    public static final Unit m36354a1(C8907u2 c8907u2, AbstractC7629k.a aVar, f fVar, AbstractC8838e.Remote document) {
        Intrinsics.checkNotNullParameter(document, "document");
        c8907u2.m36429K0(aVar, new a.RemoveDocument(((f.ReviewCaptures) fVar).getDocumentId(), document));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b1 */
    public static final Unit m36356b1(C8907u2 c8907u2, AbstractC7629k.a aVar, f fVar) {
        c8907u2.m36429K0(aVar, new a.Submit(((f.ReviewCaptures) fVar).getDocumentId()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c1 */
    public static final Unit m36358c1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d1 */
    public static final Unit m36360d1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.C14184a.f33839a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e1 */
    public static final Unit m36362e1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.d.f33842a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f1 */
    public static final AbstractC7636r m36364f1(final C8907u2 c8907u2, final f fVar, final C5382n1.Output it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.j1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36366g1(it, c8907u2, fVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: g1 */
    public static final Unit m36366g1(C5382n1.Output output, C8907u2 c8907u2, f fVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        int i10 = g.f33965a[output.getPermissionState().getResult().ordinal()];
        if (i10 == 1) {
            C8828c c8828c = c8907u2.documentCameraWorker;
            String string = c8907u2.applicationContext.getString(C6910g.f27258b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            action.m31589e(c8828c.m36222e(string) ? fVar.m36507a(f.a.CameraRunning) : fVar.m36507a(f.a.None));
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new C13944l();
            }
            action.m31589e(fVar.m36507a(f.a.None));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h1 */
    public static final Unit m36369h1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.c.f33841a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i1 */
    public static final Unit m36372i1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.c.f33841a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j1 */
    public static final Unit m36375j1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.g.f33846a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k1 */
    public static final Unit m36378k1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.h.f33847a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l1 */
    public static final Unit m36381l1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.j.f33849a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m1 */
    public static final Unit m36384m1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.e.f33843a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n1 */
    public static final Unit m36387n1(AbstractC8838e.Remote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o1 */
    public static final Unit m36390o1() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p1 */
    public static final Unit m36393p1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q1 */
    public static final Unit m36396q1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.C14184a.f33839a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r1 */
    public static final Unit m36399r1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.d.f33842a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s1 */
    public static final AbstractC7636r m36402s1(final C8907u2 c8907u2, final f fVar, final C5382n1.Output it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.r1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36405t1(it, c8907u2, fVar, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: t1 */
    public static final Unit m36405t1(C5382n1.Output output, C8907u2 c8907u2, f fVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        int i10 = g.f33965a[output.getPermissionState().getResult().ordinal()];
        if (i10 == 1) {
            C8828c c8828c = c8907u2.documentCameraWorker;
            String string = c8907u2.applicationContext.getString(C6910g.f27258b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            action.m31589e(c8828c.m36222e(string) ? fVar.m36507a(f.a.CameraRunning) : fVar.m36507a(f.a.None));
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new C13944l();
            }
            action.m31589e(fVar.m36507a(f.a.None));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u1 */
    public static final Unit m36408u1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.c.f33841a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v1 */
    public static final AbstractC7636r m36411v1(C8907u2 c8907u2, final C3210g.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C3210g.b.C14017b.f13099a)) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.n1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36414w1((AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C3210g.b.Error) {
            return C7644z.m31632d(c8907u2, null, new Function1() { // from class: no.o1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36417x1(it, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: w1 */
    public static final Unit m36414w1(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(c.d.f33883a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x1 */
    public static final Unit m36417x1(C3210g.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(new c.Errored(((C3210g.b.Error) bVar).getCause()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y1 */
    public static final Unit m36420y1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z1 */
    public static final Unit m36423z1(C8907u2 c8907u2, AbstractC7629k.a aVar) {
        c8907u2.m36429K0(aVar, a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: A0 */
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> m36424A0(C8912w c8912w, final AbstractC7629k<? super Input, f, ? extends c, ? extends Object>.a aVar) {
        return new InterfaceC9767c.a().m39126a(c8912w.getSelectDocumentButton(), new Function1() { // from class: no.y0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36287C0(this.f34013a, aVar, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8912w.getSelectPhotoButton(), new Function1() { // from class: no.z0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36290D0(this.f34055a, aVar, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8912w.getTakePhotoButton(), new Function1() { // from class: no.a1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36293E0(this.f33608a, aVar, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8912w.getLaunchUploadOptionsButton(), new Function1() { // from class: no.b1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36296F0(this.f33614a, aVar, (InterfaceC10529x5) obj);
            }
        }).m39127b();
    }

    /* JADX INFO: renamed from: B0 */
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> m36425B0(C8847f3 c8847f3, final AbstractC7629k<? super Input, f, ? extends c, ? extends Object>.a aVar) {
        return new InterfaceC9767c.a().m39126a(c8847f3.getSelectDocumentButton(), new Function1() { // from class: no.d1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36299G0(this.f33670a, aVar, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8847f3.getSelectPhotoButton(), new Function1() { // from class: no.e1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36302H0(this.f33685a, aVar, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8847f3.getTakePhotoButton(), new Function1() { // from class: no.f1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36304I0(this.f33693a, aVar, (InterfaceC10529x5) obj);
            }
        }).m39127b();
    }

    /* JADX INFO: renamed from: H1 */
    public final void m36426H1(f.a aVar, final Input input, final f fVar, AbstractC7629k<? super Input, f, ? extends c, ? extends Object>.a aVar2) {
        int i10 = g.f33966b[aVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return;
        }
        if (i10 == 3) {
            C7641w.m31623l(aVar2, this.documentCameraWorker, C7252d0.m30332k(C8828c.class), BuildConfig.FLAVOR, new Function1() { // from class: no.g1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36306J1(this.f33707a, input, (C8828c.b) obj);
                }
            });
        } else {
            if (i10 != 4 && i10 != 5) {
                throw new C13944l();
            }
            C7641w.m31623l(aVar2, fVar.getCaptureState() == f.a.SelectFileFromDocuments ? this.documentsSelectWorkerFactory.m36585c() : this.documentsSelectWorkerFactory.m36586e(), C7252d0.m30332k(C8923y2.class), BuildConfig.FLAVOR, new Function1() { // from class: no.h1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36314M1(this.f33714a, input, fVar, (C8923y2.c) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: I1 */
    public final void m36427I1(final f.InterfaceC14187f interfaceC14187f, final Input input, f fVar, AbstractC7629k<? super Input, f, ? extends c, ? extends Object>.a aVar) {
        if (Intrinsics.m30301c(interfaceC14187f, f.InterfaceC14187f.a.f33961a)) {
            if (fVar.getDocumentId() != null) {
                return;
            }
            C7641w.m31623l(aVar, this.documentCreateWorker.m16668a(input.getSessionToken(), input.getKind(), input.getFieldKeyDocument(), input.getDocumentFileLimit()), C7252d0.m30332k(C3204a.class), BuildConfig.FLAVOR, new Function1() { // from class: no.k1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36326Q1(this.f33756a, (C3204a.b) obj);
                }
            });
            return;
        }
        if (!(interfaceC14187f instanceof f.InterfaceC14187f.UploadFiles)) {
            if (!(interfaceC14187f instanceof f.InterfaceC14187f.DeleteFiles)) {
                if (!(interfaceC14187f instanceof f.InterfaceC14187f.ReadyToSubmit)) {
                    throw new C13944l();
                }
                return;
            } else {
                if (fVar instanceof f.ReviewCaptures) {
                    f.ReviewCaptures reviewCaptures = (f.ReviewCaptures) fVar;
                    AbstractC8838e documentFileToDelete = reviewCaptures.getDocumentFileToDelete();
                    final AbstractC8838e.Remote remote = documentFileToDelete instanceof AbstractC8838e.Remote ? (AbstractC8838e.Remote) documentFileToDelete : null;
                    if (remote == null) {
                        return;
                    }
                    C7641w.m31623l(aVar, this.documentFileDeleteWorker.m40259a(input.getSessionToken(), reviewCaptures.getDocumentId(), remote), C7252d0.m30332k(C10090a.class), BuildConfig.FLAVOR, new Function1() { // from class: no.m1
                        @Override // p638kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8907u2.m36349Y1(this.f33768a, remote, interfaceC14187f, (C10090a.b) obj);
                        }
                    });
                    return;
                }
                return;
            }
        }
        List<AbstractC8838e> listMo36512l = fVar.mo36512l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo36512l) {
            if (obj instanceof AbstractC8838e.Local) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            aVar.mo31521b("upload_complete", new i(aVar, this, interfaceC14187f, null));
            return;
        }
        for (final AbstractC8838e.Local local : CollectionsKt.m30009H0(arrayList, 3)) {
            C3206c.a aVar2 = this.documentFileUploadWorker;
            String sessionToken = input.getSessionToken();
            String documentId = ((f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId();
            boolean z10 = true;
            if (input.getDocumentFileLimit() != 1) {
                z10 = false;
            }
            C7641w.m31623l(aVar, aVar2.m16686a(sessionToken, documentId, local, z10), C7252d0.m30332k(C3206c.class), local.getAbsoluteFilePath(), new Function1() { // from class: no.l1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C8907u2.m36335T1(this.f33760a, interfaceC14187f, local, input, (C3206c.b) obj2);
                }
            });
        }
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public f mo22135d(@NotNull Input props, @Nullable Snapshot snapshot) {
        f fVarM36508f;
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
                Parcelable parcelable2 = parcelObtain.readParcelable(Snapshot.class.getClassLoader());
                Intrinsics.checkNotNull(parcelable2);
                Intrinsics.checkNotNullExpressionValue(parcelable2, "parcel.readParcelable<T>…class.java.classLoader)!!");
                parcelObtain.recycle();
                parcelable = parcelable2;
            }
            f fVar = (f) parcelable;
            if (fVar != null && (fVarM36508f = fVar.m36508f(false)) != null) {
                return fVarM36508f;
            }
        }
        e startPage = props.getStartPage();
        if (Intrinsics.m30301c(startPage, e.a.f33924a)) {
            return new f.Start(null, null, props.getDocumentId(), false, 11, null);
        }
        if (startPage instanceof e.Review) {
            return new f.ReviewCaptures(C7220p.m30215k(), ((e.Review) props.getStartPage()).getDocumentId(), null, null, null, true, false, null, 220, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: K0 */
    public final void m36429K0(AbstractC7629k<? super Input, f, ? extends c, ? extends Object>.a aVar, final a aVar2) {
        AbstractC7636r<? super Object, f, ? extends Object> abstractC7636rM31632d;
        if (Intrinsics.m30301c(aVar2, a.b.f33840a)) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.s1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36310L0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else if (Intrinsics.m30301c(aVar2, a.C14184a.f33839a)) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.u1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36313M0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else if (Intrinsics.m30301c(aVar2, a.g.f33846a)) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.v1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36316N0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else if (Intrinsics.m30301c(aVar2, a.h.f33847a)) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.w1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36319O0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else if (Intrinsics.m30301c(aVar2, a.j.f33849a)) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.x1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36322P0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else if (Intrinsics.m30301c(aVar2, a.e.f33843a)) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.y1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36325Q0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else if (Intrinsics.m30301c(aVar2, a.c.f33841a)) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.z1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36328R0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else if (aVar2 instanceof a.RemoveDocument) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.a2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36331S0(aVar2, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else if (Intrinsics.m30301c(aVar2, a.d.f33842a)) {
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.b2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36334T0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        } else {
            if (!(aVar2 instanceof a.Submit)) {
                throw new C13944l();
            }
            abstractC7636rM31632d = C7644z.m31632d(this, null, new Function1() { // from class: no.c2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36337U0(aVar2, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        aVar.mo31523d().mo21498a(abstractC7636rM31632d);
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public Object mo22136f(@NotNull Input renderProps, @NotNull final f renderState, @NotNull final AbstractC7629k<? super Input, f, ? extends c, ? extends Object>.a context) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        C6664b.m28160d(this.navigationStateManager, renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), !(renderState instanceof f.UploadDocument), false, 8, null);
        m36426H1(renderState.getCaptureState(), renderProps, renderState, context);
        m36427I1(renderState.getUploadState(), renderProps, renderState, context);
        C8819a0.m36213a(this.externalEventLogger, this.trackingEventsLogger, renderProps, renderState);
        boolean z10 = renderState instanceof f.Start;
        String str = BuildConfig.FLAVOR;
        if (z10) {
            Object c8860j = new C8860j(C9768d.m39128a(renderProps.getPages().getDocumentStartPage()), m36424A0(renderProps.getPages().getDocumentStartPage(), context), this.navigationStateManager.m28161b(), new Function0() { // from class: no.b0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36342W0(this.f33612a, context);
                }
            }, new Function0() { // from class: no.d0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36345X0(this.f33668a, context);
                }
            }, null, renderProps.getPromptPageNavBarTitle(), renderProps.getStyles(), 32, null);
            f.Start start = (f.Start) renderState;
            if (start.getShouldShowUploadOptionsDialog()) {
                c8860j = C3439d.m18289a(C9786v.f36872a.m39172j(C9768d.m39128a(renderProps.getPages().getUploadOptionsDialog()), m36425B0(renderProps.getPages().getUploadOptionsDialog(), context), new Function0() { // from class: no.p0
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8907u2.m36372i1(this.f33786a, context);
                    }
                }, renderProps.getPages().getUploadOptionsDialog().getCancelButton()), c8860j, "document_upload_options_dialog");
            }
            boolean z11 = start.getCaptureState() == f.a.CheckCameraPermissions;
            EnumC5381n0 enumC5381n0 = EnumC5381n0.Camera;
            String permissionsTitle = renderProps.getPermissionsTitle();
            if (permissionsTitle != null) {
                str = permissionsTitle;
            }
            String permissionsRationale = renderProps.getPermissionsRationale();
            if (permissionsRationale == null) {
                permissionsRationale = this.applicationContext.getString(C6910g.f27264f);
                Intrinsics.checkNotNullExpressionValue(permissionsRationale, "getString(...)");
            }
            Context context2 = this.applicationContext;
            String string = context2.getString(C6910g.f27263e, C12928g.m49497b(context2));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return C5415y1.m24790d(c8860j, context, z11, enumC5381n0, (3592 & 8) != 0 ? false : false, str, permissionsRationale, string, renderProps.getPermissionsModalPositiveButton(), renderProps.getPermissionsModalNegativeButton(), (3592 & Barcode.FORMAT_UPC_A) != 0 ? null : null, (3592 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3592 & Barcode.FORMAT_PDF417) != 0 ? null : null, this.permissionRequestWorkflow, renderProps.getStyles(), (3592 & 16384) != 0 ? BuildConfig.FLAVOR : null, new Function1() { // from class: no.q0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36283A1(this.f33798a, renderState, (C5382n1.Output) obj);
                }
            });
        }
        if (renderState instanceof f.ReviewCaptures) {
            f.ReviewCaptures reviewCaptures = (f.ReviewCaptures) renderState;
            if (reviewCaptures.getShouldLoadDocuments()) {
                C7641w.m31623l(context, this.documentLoadWorker.m16707a(renderProps.getSessionToken(), reviewCaptures.getDocumentId()), C7252d0.m30332k(C3208e.class), BuildConfig.FLAVOR, new Function1() { // from class: no.r0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8907u2.m36288C1(this.f33805a, (C3208e.b) obj);
                    }
                });
            }
            d.ReviewCaptures reviewCaptures2 = new d.ReviewCaptures(this.imageLoader, renderProps.getPromptTitle(), renderProps.getPromptDescription(), renderProps.getDisclaimer(), renderProps.getSubmitButtonText(), reviewCaptures.mo36512l(), this.navigationStateManager.m28161b(), new Function0() { // from class: no.s0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36297F1(this.f33812a, context);
                }
            }, new Function0() { // from class: no.t0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36300G1(this.f33817a, context);
                }
            }, new Function0() { // from class: no.u0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36348Y0(this.f33824a, context);
                }
            }, new Function0() { // from class: no.v0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36351Z0(this.f33980a, context);
                }
            }, new Function1() { // from class: no.w0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36354a1(this.f33991a, context, renderState, (AbstractC8838e.Remote) obj);
                }
            }, new Function0() { // from class: no.m0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36356b1(this.f33765a, context, renderState);
                }
            }, new Function0() { // from class: no.x0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36358c1(this.f33996a, context);
                }
            }, new Function0() { // from class: no.i1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36360d1(this.f33721a, context);
                }
            }, reviewCaptures.getShouldLoadDocuments(), reviewCaptures.mo36512l().size() < renderProps.getDocumentFileLimit(), !reviewCaptures.mo36512l().isEmpty() && Intrinsics.m30301c(reviewCaptures.getUploadState(), new f.InterfaceC14187f.ReadyToSubmit(reviewCaptures.getDocumentId())), reviewCaptures.getError(), new Function0() { // from class: no.t1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36362e1(this.f33819a, context);
                }
            }, renderProps.getStyles(), renderProps.getCheckPageNavBarTitle(), null, 4194304, null);
            boolean z12 = reviewCaptures.getCaptureState() == f.a.CheckCameraPermissions;
            EnumC5381n0 enumC5381n1 = EnumC5381n0.Camera;
            String permissionsTitle2 = renderProps.getPermissionsTitle();
            if (permissionsTitle2 == null) {
                permissionsTitle2 = BuildConfig.FLAVOR;
            }
            String permissionsRationale2 = renderProps.getPermissionsRationale();
            if (permissionsRationale2 == null) {
                permissionsRationale2 = this.applicationContext.getString(C6910g.f27264f);
                Intrinsics.checkNotNullExpressionValue(permissionsRationale2, "getString(...)");
            }
            Context context3 = this.applicationContext;
            String string2 = context3.getString(C6910g.f27263e, C12928g.m49497b(context3));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            C3438c c3438cM24790d = C5415y1.m24790d(reviewCaptures2, context, z12, enumC5381n1, (3592 & 8) != 0 ? false : false, permissionsTitle2, permissionsRationale2, string2, renderProps.getPermissionsModalPositiveButton(), renderProps.getPermissionsModalNegativeButton(), (3592 & Barcode.FORMAT_UPC_A) != 0 ? null : null, (3592 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3592 & Barcode.FORMAT_PDF417) != 0 ? null : null, this.permissionRequestWorkflow, renderProps.getStyles(), (3592 & 16384) != 0 ? BuildConfig.FLAVOR : null, new Function1() { // from class: no.e2
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36364f1(this.f33687a, renderState, (C5382n1.Output) obj);
                }
            });
            return reviewCaptures.getShouldShowUploadOptionsDialog() ? C3439d.m18289a(C9786v.f36872a.m39172j(C9768d.m39128a(renderProps.getPages().getUploadOptionsDialog()), m36425B0(renderProps.getPages().getUploadOptionsDialog(), context), new Function0() { // from class: no.p2
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36369h1(this.f33789a, context);
                }
            }, renderProps.getPages().getUploadOptionsDialog().getCancelButton()), c3438cM24790d, "document_upload_screen") : new C3438c(c3438cM24790d, C7220p.m30215k(), "document_upload_screen");
        }
        if (!(renderState instanceof f.ReviewCapturesWithoutDocumentId)) {
            if (!(renderState instanceof f.UploadDocument)) {
                throw new C13944l();
            }
            C7641w.m31623l(context, this.documentSubmitWorker.m16723a(renderProps.getSessionToken(), renderProps.getInquiryId(), renderProps.getFromStep(), renderProps.getFromComponent(), ((f.UploadDocument) renderState).mo36512l()), C7252d0.m30332k(C3210g.class), BuildConfig.FLAVOR, new Function1() { // from class: no.l0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8907u2.m36411v1(this.f33759a, (C3210g.b) obj);
                }
            });
            C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
            return new d.LoadingAnimation(renderProps.getPendingTitle(), renderProps.getPendingDescription(), this.navigationStateManager.m28161b(), new Function0() { // from class: no.n0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36420y1(this.f33775a, context);
                }
            }, new Function0() { // from class: no.o0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8907u2.m36423z1(this.f33781a, context);
                }
            }, renderProps.getStyles(), renderProps.getAssetConfig().getPendingPage(), renderProps.getPendingPageTextVerticalPosition(), renderProps.getPendingPageNavBarTitle(), null, Barcode.FORMAT_UPC_A, null);
        }
        f.ReviewCapturesWithoutDocumentId reviewCapturesWithoutDocumentId = (f.ReviewCapturesWithoutDocumentId) renderState;
        String documentId = reviewCapturesWithoutDocumentId.getDocumentId();
        if (documentId != null) {
            context.mo31521b(documentId, new h(context, this, documentId, null));
        }
        d.ReviewCaptures reviewCaptures3 = new d.ReviewCaptures(this.imageLoader, renderProps.getPromptTitle(), renderProps.getPromptDescription(), renderProps.getDisclaimer(), renderProps.getSubmitButtonText(), reviewCapturesWithoutDocumentId.mo36512l(), this.navigationStateManager.m28161b(), new Function0() { // from class: no.r2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36375j1(this.f33809a, context);
            }
        }, new Function0() { // from class: no.s2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36378k1(this.f33814a, context);
            }
        }, new Function0() { // from class: no.t2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36381l1(this.f33821a, context);
            }
        }, new Function0() { // from class: no.c0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36384m1(this.f33638a, context);
            }
        }, new Function1() { // from class: no.e0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36387n1((AbstractC8838e.Remote) obj);
            }
        }, new Function0() { // from class: no.f0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36390o1();
            }
        }, new Function0() { // from class: no.g0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36393p1(this.f33705a, context);
            }
        }, new Function0() { // from class: no.h0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36396q1(this.f33712a, context);
            }
        }, reviewCapturesWithoutDocumentId.getReloadingFromPreviousSession(), reviewCapturesWithoutDocumentId.mo36512l().size() < renderProps.getDocumentFileLimit(), false, reviewCapturesWithoutDocumentId.getError(), new Function0() { // from class: no.i0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36399r1(this.f33719a, context);
            }
        }, renderProps.getStyles(), renderProps.getCheckPageNavBarTitle(), null, 4194304, null);
        boolean z13 = reviewCapturesWithoutDocumentId.getCaptureState() == f.a.CheckCameraPermissions;
        EnumC5381n0 enumC5381n2 = EnumC5381n0.Camera;
        String permissionsTitle3 = renderProps.getPermissionsTitle();
        if (permissionsTitle3 == null) {
            permissionsTitle3 = BuildConfig.FLAVOR;
        }
        String permissionsRationale3 = renderProps.getPermissionsRationale();
        if (permissionsRationale3 == null) {
            permissionsRationale3 = this.applicationContext.getString(C6910g.f27264f);
            Intrinsics.checkNotNullExpressionValue(permissionsRationale3, "getString(...)");
        }
        String str2 = permissionsRationale3;
        Context context4 = this.applicationContext;
        String string3 = context4.getString(C6910g.f27263e, C12928g.m49497b(context4));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        C3438c c3438cM24790d2 = C5415y1.m24790d(reviewCaptures3, context, z13, enumC5381n2, (3592 & 8) != 0 ? false : false, permissionsTitle3, str2, string3, renderProps.getPermissionsModalPositiveButton(), renderProps.getPermissionsModalNegativeButton(), (3592 & Barcode.FORMAT_UPC_A) != 0 ? null : null, (3592 & Barcode.FORMAT_UPC_E) != 0 ? null : null, (3592 & Barcode.FORMAT_PDF417) != 0 ? null : null, this.permissionRequestWorkflow, renderProps.getStyles(), (3592 & 16384) != 0 ? BuildConfig.FLAVOR : null, new Function1() { // from class: no.j0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8907u2.m36402s1(this.f33746a, renderState, (C5382n1.Output) obj);
            }
        });
        return reviewCapturesWithoutDocumentId.getShouldShowUploadOptionsDialog() ? C3439d.m18289a(C9786v.f36872a.m39172j(C9768d.m39128a(renderProps.getPages().getUploadOptionsDialog()), m36425B0(renderProps.getPages().getUploadOptionsDialog(), context), new Function0() { // from class: no.k0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8907u2.m36408u1(this.f33754a, context);
            }
        }, renderProps.getPages().getUploadOptionsDialog().getCancelButton()), c3438cM24790d2, "document_upload_screen") : new C3438c(c3438cM24790d2, C7220p.m30215k(), "document_upload_screen");
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: a2, reason: merged with bridge method [inline-methods] */
    public Snapshot mo22137g(@NotNull f state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return C8809r.m36191a(state);
    }

    /* JADX INFO: renamed from: no.u2$d */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\u0003R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0004\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, m29992d2 = {"Lno/u2$d;", BuildConfig.FLAVOR, "Lor/s;", "b", "()Lor/s;", "bottomSheet", "c", "a", "Lno/j;", "Lno/u2$d$a;", "Lno/u2$d$b;", "Lno/u2$d$c;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface d {
        @Nullable
        /* JADX INFO: renamed from: b */
        UiStepBottomSheet getBottomSheet();

        /* JADX INFO: renamed from: no.u2$d$b */
        @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b \u0010\u001fR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u0012\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b\u0016\u0010$¨\u0006%"}, m29992d2 = {"Lno/u2$d$b;", "Lno/u2$d;", "Lor/i;", "uiScreen", "Lir/a;", "navigationState", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "styles", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "onCancel", BuildConfig.FLAVOR, "navBarTitle", "Lor/s;", "bottomSheet", "<init>", "(Lor/i;Lir/a;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lor/s;)V", "a", "Lor/i;", "g", "()Lor/i;", "b", "Lir/a;", "c", "()Lir/a;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "f", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "d", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "Lor/s;", "()Lor/s;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final UiComponentScreen uiScreen;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @Nullable
            public final StepStyles.DocumentStepStyle styles;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @Nullable
            public final UiStepBottomSheet bottomSheet;

            public b(@NotNull UiComponentScreen uiScreen, @NotNull C6663a navigationState, @Nullable StepStyles.DocumentStepStyle documentStepStyle, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @Nullable String str, @Nullable UiStepBottomSheet uiStepBottomSheet) {
                Intrinsics.checkNotNullParameter(uiScreen, "uiScreen");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                this.uiScreen = uiScreen;
                this.navigationState = navigationState;
                this.styles = documentStepStyle;
                this.onBack = onBack;
                this.onCancel = onCancel;
                this.navBarTitle = str;
                this.bottomSheet = uiStepBottomSheet;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            @Override // no.C8907u2.d
            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public UiStepBottomSheet getBottomSheet() {
                return this.bottomSheet;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: d */
            public final Function0<Unit> m36478d() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: e */
            public final Function0<Unit> m36479e() {
                return this.onCancel;
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: from getter */
            public final StepStyles.DocumentStepStyle getStyles() {
                return this.styles;
            }

            @NotNull
            /* JADX INFO: renamed from: g, reason: from getter */
            public final UiComponentScreen getUiScreen() {
                return this.uiScreen;
            }

            public /* synthetic */ b(UiComponentScreen uiComponentScreen, C6663a c6663a, StepStyles.DocumentStepStyle documentStepStyle, Function0 function0, Function0 function1, String str, UiStepBottomSheet uiStepBottomSheet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(uiComponentScreen, c6663a, documentStepStyle, function0, function1, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : uiStepBottomSheet);
            }
        }

        /* JADX INFO: renamed from: no.u2$d$a, reason: from toString */
        @Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b+\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b$\u00100\u001a\u0004\b \u00101R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b.\u00102\u001a\u0004\b,\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b4\u0010\u0017R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b#\u00107¨\u00068"}, m29992d2 = {"Lno/u2$d$a;", "Lno/u2$d;", BuildConfig.FLAVOR, Title.type, "prompt", "Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "onCancel", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "styles", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Document$AssetConfig$PendingPage;", "assetConfig", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "pendingPageTextVerticalPosition", "navBarTitle", "Lor/s;", "bottomSheet", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Document$AssetConfig$PendingPage;Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;Ljava/lang/String;Lor/s;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "i", "b", "g", "c", "Lir/a;", "()Lir/a;", "d", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "e", "f", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "h", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Document$AssetConfig$PendingPage;", "()Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Document$AssetConfig$PendingPage;", "Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "()Lcom/withpersona/sdk2/inquiry/network/dto/PendingPageTextPosition;", "getNavBarTitle", "j", "Lor/s;", "()Lor/s;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class LoadingAnimation implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String title;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final String prompt;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @Nullable
            public final StepStyles.DocumentStepStyle styles;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @Nullable
            public final NextStep.Document.AssetConfig.PendingPage assetConfig;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            @NotNull
            public final PendingPageTextPosition pendingPageTextVerticalPosition;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            @Nullable
            public final UiStepBottomSheet bottomSheet;

            public LoadingAnimation(@Nullable String str, @Nullable String str2, @NotNull C6663a navigationState, @NotNull Function0<Unit> onBack, @NotNull Function0<Unit> onCancel, @Nullable StepStyles.DocumentStepStyle documentStepStyle, @Nullable NextStep.Document.AssetConfig.PendingPage pendingPage, @NotNull PendingPageTextPosition pendingPageTextVerticalPosition, @Nullable String str3, @Nullable UiStepBottomSheet uiStepBottomSheet) {
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                Intrinsics.checkNotNullParameter(pendingPageTextVerticalPosition, "pendingPageTextVerticalPosition");
                this.title = str;
                this.prompt = str2;
                this.navigationState = navigationState;
                this.onBack = onBack;
                this.onCancel = onCancel;
                this.styles = documentStepStyle;
                this.assetConfig = pendingPage;
                this.pendingPageTextVerticalPosition = pendingPageTextVerticalPosition;
                this.navBarTitle = str3;
                this.bottomSheet = uiStepBottomSheet;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final NextStep.Document.AssetConfig.PendingPage getAssetConfig() {
                return this.assetConfig;
            }

            @Override // no.C8907u2.d
            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public UiStepBottomSheet getBottomSheet() {
                return this.bottomSheet;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: d */
            public final Function0<Unit> m36470d() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: e */
            public final Function0<Unit> m36471e() {
                return this.onCancel;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadingAnimation)) {
                    return false;
                }
                LoadingAnimation loadingAnimation = (LoadingAnimation) other;
                return Intrinsics.m30301c(this.title, loadingAnimation.title) && Intrinsics.m30301c(this.prompt, loadingAnimation.prompt) && Intrinsics.m30301c(this.navigationState, loadingAnimation.navigationState) && Intrinsics.m30301c(this.onBack, loadingAnimation.onBack) && Intrinsics.m30301c(this.onCancel, loadingAnimation.onCancel) && Intrinsics.m30301c(this.styles, loadingAnimation.styles) && Intrinsics.m30301c(this.assetConfig, loadingAnimation.assetConfig) && this.pendingPageTextVerticalPosition == loadingAnimation.pendingPageTextVerticalPosition && Intrinsics.m30301c(this.navBarTitle, loadingAnimation.navBarTitle) && Intrinsics.m30301c(this.bottomSheet, loadingAnimation.bottomSheet);
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final PendingPageTextPosition getPendingPageTextVerticalPosition() {
                return this.pendingPageTextVerticalPosition;
            }

            @Nullable
            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getPrompt() {
                return this.prompt;
            }

            @Nullable
            /* JADX INFO: renamed from: h, reason: from getter */
            public final StepStyles.DocumentStepStyle getStyles() {
                return this.styles;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.prompt;
                int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.navigationState.hashCode()) * 31) + this.onBack.hashCode()) * 31) + this.onCancel.hashCode()) * 31;
                StepStyles.DocumentStepStyle documentStepStyle = this.styles;
                int iHashCode3 = (iHashCode2 + (documentStepStyle == null ? 0 : documentStepStyle.hashCode())) * 31;
                NextStep.Document.AssetConfig.PendingPage pendingPage = this.assetConfig;
                int iHashCode4 = (((iHashCode3 + (pendingPage == null ? 0 : pendingPage.hashCode())) * 31) + this.pendingPageTextVerticalPosition.hashCode()) * 31;
                String str3 = this.navBarTitle;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                UiStepBottomSheet uiStepBottomSheet = this.bottomSheet;
                return iHashCode5 + (uiStepBottomSheet != null ? uiStepBottomSheet.hashCode() : 0);
            }

            @Nullable
            /* JADX INFO: renamed from: i, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            public String toString() {
                return "LoadingAnimation(title=" + this.title + ", prompt=" + this.prompt + ", navigationState=" + this.navigationState + ", onBack=" + this.onBack + ", onCancel=" + this.onCancel + ", styles=" + this.styles + ", assetConfig=" + this.assetConfig + ", pendingPageTextVerticalPosition=" + this.pendingPageTextVerticalPosition + ", navBarTitle=" + this.navBarTitle + ", bottomSheet=" + this.bottomSheet + ")";
            }

            public /* synthetic */ LoadingAnimation(String str, String str2, C6663a c6663a, Function0 function0, Function0 function1, StepStyles.DocumentStepStyle documentStepStyle, NextStep.Document.AssetConfig.PendingPage pendingPage, PendingPageTextPosition pendingPageTextPosition, String str3, UiStepBottomSheet uiStepBottomSheet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, c6663a, function0, function1, documentStepStyle, pendingPage, pendingPageTextPosition, (i10 & Barcode.FORMAT_QR_CODE) != 0 ? null : str3, (i10 & Barcode.FORMAT_UPC_A) != 0 ? null : uiStepBottomSheet);
            }
        }

        /* JADX INFO: renamed from: no.u2$d$c, reason: from toString */
        @Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u0014\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010(R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b8\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b9\u0010(R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010(R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b:\u0010>R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b2\u0010?\u001a\u0004\b@\u0010AR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b@\u0010C\u001a\u0004\bF\u0010ER\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010ER\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010ER#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u00148\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\bM\u0010C\u001a\u0004\bO\u0010ER\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\bO\u0010C\u001a\u0004\bI\u0010ER\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bG\u0010ER\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b8\u0010P\u001a\u0004\b7\u0010QR\u0017\u0010\u001c\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bR\u0010P\u001a\u0004\b0\u0010QR\u0017\u0010\u001d\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bS\u0010QR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b<\u0010(R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b6\u0010C\u001a\u0004\bK\u0010ER\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bR\u0010VR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bW\u00105\u001a\u0004\bB\u0010(R\u001c\u0010$\u001a\u0004\u0018\u00010#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\b4\u0010Z¨\u0006["}, m29992d2 = {"Lno/u2$d$c;", "Lno/u2$d;", "Ll6/s;", "imageLoader", BuildConfig.FLAVOR, Title.type, "prompt", "disclaimer", "submitButtonText", BuildConfig.FLAVOR, "Lno/e;", "documents", "Lir/a;", "navigationState", "Lkotlin/Function0;", BuildConfig.FLAVOR, "openSelectFile", "selectFromPhotoLibrary", "openCamera", "openUploadOptions", "Lkotlin/Function1;", "Lno/e$b;", "onRemove", "onSubmit", "onCancel", "onBack", BuildConfig.FLAVOR, "disabled", "addButtonEnabled", "submitButtonEnabled", "error", "onErrorDismissed", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "styles", "navBarTitle", "Lor/s;", "bottomSheet", "<init>", "(Ll6/s;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lir/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;Ljava/lang/String;Lor/s;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ll6/s;", "g", "()Ll6/s;", "b", "Ljava/lang/String;", "t", "c", "p", "d", "e", "s", "f", "Ljava/util/List;", "()Ljava/util/List;", "Lir/a;", "i", "()Lir/a;", "h", "Lkotlin/jvm/functions/Function0;", "getOpenSelectFile", "()Lkotlin/jvm/functions/Function0;", "getSelectFromPhotoLibrary", "j", "getOpenCamera", "k", "o", "l", "Lkotlin/jvm/functions/Function1;", "m", "()Lkotlin/jvm/functions/Function1;", "n", "Z", "()Z", "q", "r", "u", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "v", "w", "Lor/s;", "()Lor/s;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class ReviewCaptures implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final InterfaceC7468s imageLoader;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final String title;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @Nullable
            public final String prompt;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @Nullable
            public final String disclaimer;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            @Nullable
            public final String submitButtonText;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<AbstractC8838e> documents;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> openSelectFile;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> selectFromPhotoLibrary;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> openCamera;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> openUploadOptions;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function1<AbstractC8838e.Remote, Unit> onRemove;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> onSubmit;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
            public final boolean disabled;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
            public final boolean addButtonEnabled;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
            public final boolean submitButtonEnabled;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
            @Nullable
            public final String error;

            /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
            @NotNull
            public final Function0<Unit> onErrorDismissed;

            /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
            @Nullable
            public final StepStyles.DocumentStepStyle styles;

            /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
            @Nullable
            public final UiStepBottomSheet bottomSheet;

            /* JADX WARN: Multi-variable type inference failed */
            public ReviewCaptures(@NotNull InterfaceC7468s imageLoader, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull List<? extends AbstractC8838e> documents, @NotNull C6663a navigationState, @NotNull Function0<Unit> openSelectFile, @NotNull Function0<Unit> selectFromPhotoLibrary, @NotNull Function0<Unit> openCamera, @NotNull Function0<Unit> openUploadOptions, @NotNull Function1<? super AbstractC8838e.Remote, Unit> onRemove, @NotNull Function0<Unit> onSubmit, @NotNull Function0<Unit> onCancel, @NotNull Function0<Unit> onBack, boolean z10, boolean z11, boolean z12, @Nullable String str5, @NotNull Function0<Unit> onErrorDismissed, @Nullable StepStyles.DocumentStepStyle documentStepStyle, @Nullable String str6, @Nullable UiStepBottomSheet uiStepBottomSheet) {
                Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
                Intrinsics.checkNotNullParameter(documents, "documents");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(openSelectFile, "openSelectFile");
                Intrinsics.checkNotNullParameter(selectFromPhotoLibrary, "selectFromPhotoLibrary");
                Intrinsics.checkNotNullParameter(openCamera, "openCamera");
                Intrinsics.checkNotNullParameter(openUploadOptions, "openUploadOptions");
                Intrinsics.checkNotNullParameter(onRemove, "onRemove");
                Intrinsics.checkNotNullParameter(onSubmit, "onSubmit");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onErrorDismissed, "onErrorDismissed");
                this.imageLoader = imageLoader;
                this.title = str;
                this.prompt = str2;
                this.disclaimer = str3;
                this.submitButtonText = str4;
                this.documents = documents;
                this.navigationState = navigationState;
                this.openSelectFile = openSelectFile;
                this.selectFromPhotoLibrary = selectFromPhotoLibrary;
                this.openCamera = openCamera;
                this.openUploadOptions = openUploadOptions;
                this.onRemove = onRemove;
                this.onSubmit = onSubmit;
                this.onCancel = onCancel;
                this.onBack = onBack;
                this.disabled = z10;
                this.addButtonEnabled = z11;
                this.submitButtonEnabled = z12;
                this.error = str5;
                this.onErrorDismissed = onErrorDismissed;
                this.styles = documentStepStyle;
                this.navBarTitle = str6;
                this.bottomSheet = uiStepBottomSheet;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getAddButtonEnabled() {
                return this.addButtonEnabled;
            }

            @Override // no.C8907u2.d
            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public UiStepBottomSheet getBottomSheet() {
                return this.bottomSheet;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getDisabled() {
                return this.disabled;
            }

            @Nullable
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getDisclaimer() {
                return this.disclaimer;
            }

            @NotNull
            /* JADX INFO: renamed from: e */
            public final List<AbstractC8838e> m36485e() {
                return this.documents;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ReviewCaptures)) {
                    return false;
                }
                ReviewCaptures reviewCaptures = (ReviewCaptures) other;
                return Intrinsics.m30301c(this.imageLoader, reviewCaptures.imageLoader) && Intrinsics.m30301c(this.title, reviewCaptures.title) && Intrinsics.m30301c(this.prompt, reviewCaptures.prompt) && Intrinsics.m30301c(this.disclaimer, reviewCaptures.disclaimer) && Intrinsics.m30301c(this.submitButtonText, reviewCaptures.submitButtonText) && Intrinsics.m30301c(this.documents, reviewCaptures.documents) && Intrinsics.m30301c(this.navigationState, reviewCaptures.navigationState) && Intrinsics.m30301c(this.openSelectFile, reviewCaptures.openSelectFile) && Intrinsics.m30301c(this.selectFromPhotoLibrary, reviewCaptures.selectFromPhotoLibrary) && Intrinsics.m30301c(this.openCamera, reviewCaptures.openCamera) && Intrinsics.m30301c(this.openUploadOptions, reviewCaptures.openUploadOptions) && Intrinsics.m30301c(this.onRemove, reviewCaptures.onRemove) && Intrinsics.m30301c(this.onSubmit, reviewCaptures.onSubmit) && Intrinsics.m30301c(this.onCancel, reviewCaptures.onCancel) && Intrinsics.m30301c(this.onBack, reviewCaptures.onBack) && this.disabled == reviewCaptures.disabled && this.addButtonEnabled == reviewCaptures.addButtonEnabled && this.submitButtonEnabled == reviewCaptures.submitButtonEnabled && Intrinsics.m30301c(this.error, reviewCaptures.error) && Intrinsics.m30301c(this.onErrorDismissed, reviewCaptures.onErrorDismissed) && Intrinsics.m30301c(this.styles, reviewCaptures.styles) && Intrinsics.m30301c(this.navBarTitle, reviewCaptures.navBarTitle) && Intrinsics.m30301c(this.bottomSheet, reviewCaptures.bottomSheet);
            }

            @Nullable
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getError() {
                return this.error;
            }

            @NotNull
            /* JADX INFO: renamed from: g, reason: from getter */
            public final InterfaceC7468s getImageLoader() {
                return this.imageLoader;
            }

            @Nullable
            /* JADX INFO: renamed from: h, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            public int hashCode() {
                int iHashCode = this.imageLoader.hashCode() * 31;
                String str = this.title;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.prompt;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.disclaimer;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.submitButtonText;
                int iHashCode5 = (((((((((((((((((((((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.documents.hashCode()) * 31) + this.navigationState.hashCode()) * 31) + this.openSelectFile.hashCode()) * 31) + this.selectFromPhotoLibrary.hashCode()) * 31) + this.openCamera.hashCode()) * 31) + this.openUploadOptions.hashCode()) * 31) + this.onRemove.hashCode()) * 31) + this.onSubmit.hashCode()) * 31) + this.onCancel.hashCode()) * 31) + this.onBack.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31) + Boolean.hashCode(this.addButtonEnabled)) * 31) + Boolean.hashCode(this.submitButtonEnabled)) * 31;
                String str5 = this.error;
                int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.onErrorDismissed.hashCode()) * 31;
                StepStyles.DocumentStepStyle documentStepStyle = this.styles;
                int iHashCode7 = (iHashCode6 + (documentStepStyle == null ? 0 : documentStepStyle.hashCode())) * 31;
                String str6 = this.navBarTitle;
                int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
                UiStepBottomSheet uiStepBottomSheet = this.bottomSheet;
                return iHashCode8 + (uiStepBottomSheet != null ? uiStepBottomSheet.hashCode() : 0);
            }

            @NotNull
            /* JADX INFO: renamed from: i, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: j */
            public final Function0<Unit> m36490j() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: k */
            public final Function0<Unit> m36491k() {
                return this.onCancel;
            }

            @NotNull
            /* JADX INFO: renamed from: l */
            public final Function0<Unit> m36492l() {
                return this.onErrorDismissed;
            }

            @NotNull
            /* JADX INFO: renamed from: m */
            public final Function1<AbstractC8838e.Remote, Unit> m36493m() {
                return this.onRemove;
            }

            @NotNull
            /* JADX INFO: renamed from: n */
            public final Function0<Unit> m36494n() {
                return this.onSubmit;
            }

            @NotNull
            /* JADX INFO: renamed from: o */
            public final Function0<Unit> m36495o() {
                return this.openUploadOptions;
            }

            @Nullable
            /* JADX INFO: renamed from: p, reason: from getter */
            public final String getPrompt() {
                return this.prompt;
            }

            @Nullable
            /* JADX INFO: renamed from: q, reason: from getter */
            public final StepStyles.DocumentStepStyle getStyles() {
                return this.styles;
            }

            /* JADX INFO: renamed from: r, reason: from getter */
            public final boolean getSubmitButtonEnabled() {
                return this.submitButtonEnabled;
            }

            @Nullable
            /* JADX INFO: renamed from: s, reason: from getter */
            public final String getSubmitButtonText() {
                return this.submitButtonText;
            }

            @Nullable
            /* JADX INFO: renamed from: t, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            public String toString() {
                return "ReviewCaptures(imageLoader=" + this.imageLoader + ", title=" + this.title + ", prompt=" + this.prompt + ", disclaimer=" + this.disclaimer + ", submitButtonText=" + this.submitButtonText + ", documents=" + this.documents + ", navigationState=" + this.navigationState + ", openSelectFile=" + this.openSelectFile + ", selectFromPhotoLibrary=" + this.selectFromPhotoLibrary + ", openCamera=" + this.openCamera + ", openUploadOptions=" + this.openUploadOptions + ", onRemove=" + this.onRemove + ", onSubmit=" + this.onSubmit + ", onCancel=" + this.onCancel + ", onBack=" + this.onBack + ", disabled=" + this.disabled + ", addButtonEnabled=" + this.addButtonEnabled + ", submitButtonEnabled=" + this.submitButtonEnabled + ", error=" + this.error + ", onErrorDismissed=" + this.onErrorDismissed + ", styles=" + this.styles + ", navBarTitle=" + this.navBarTitle + ", bottomSheet=" + this.bottomSheet + ")";
            }

            public /* synthetic */ ReviewCaptures(InterfaceC7468s interfaceC7468s, String str, String str2, String str3, String str4, List list, C6663a c6663a, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function0 function5, Function0 function6, Function0 function7, boolean z10, boolean z11, boolean z12, String str5, Function0 function8, StepStyles.DocumentStepStyle documentStepStyle, String str6, UiStepBottomSheet uiStepBottomSheet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(interfaceC7468s, str, str2, str3, str4, list, c6663a, function0, function1, function2, function3, function4, function5, function6, function7, z10, z11, z12, str5, function8, documentStepStyle, (i10 & 2097152) != 0 ? null : str6, (i10 & 4194304) != 0 ? null : uiStepBottomSheet);
            }
        }
    }
}
