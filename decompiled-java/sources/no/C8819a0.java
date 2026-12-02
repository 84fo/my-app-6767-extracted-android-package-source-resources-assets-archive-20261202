package no;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p083dr.AbstractC3894i;
import p083dr.C3888c;
import p083dr.InterfaceC3887b;
import p226jq.C6910g;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: no.a0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b*\b\u0012\u0004\u0012\u00020\u00050\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;", "Landroid/content/Context;", "context", "Lno/u2$b;", "renderProps", BuildConfig.FLAVOR, "c", "(Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;Landroid/content/Context;Lno/u2$b;)Ljava/lang/String;", BuildConfig.FLAVOR, "Lno/e;", "b", "(Ljava/util/List;)Ljava/util/List;", "Ldr/c;", "externalEventLogger", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lno/u2$f;", "renderState", BuildConfig.FLAVOR, "a", "(Ldr/c;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lno/u2$b;Lno/u2$f;)V", "document_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8819a0 {
    /* JADX INFO: renamed from: a */
    public static final void m36213a(@NotNull C3888c externalEventLogger, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull C8907u2.Input renderProps, @NotNull C8907u2.f renderState) {
        InterfaceC3887b interfaceC3887b;
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        if (renderState.getCaptureState() == C8907u2.f.a.CameraRunning) {
            interfaceC3887b = InterfaceC3887b.d.f16385a;
        } else if (renderState instanceof C8907u2.f.Start) {
            interfaceC3887b = InterfaceC3887b.b.f16383a;
        } else if ((renderState instanceof C8907u2.f.ReviewCaptures) || (renderState instanceof C8907u2.f.ReviewCapturesWithoutDocumentId)) {
            interfaceC3887b = InterfaceC3887b.c.f16384a;
        } else {
            if (!(renderState instanceof C8907u2.f.UploadDocument)) {
                throw new C13944l();
            }
            interfaceC3887b = InterfaceC3887b.a.f16382a;
        }
        externalEventLogger.m19866c(new AbstractC3894i.b(renderProps.getFromStep(), interfaceC3887b));
        TrackingEventsLogger.logInquiryPageViewEvent$default(trackingEventsLogger, renderProps.getFromStep(), interfaceC3887b.toString(), false, 4, null);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final List<AbstractC8838e> m36214b(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new AbstractC8838e.Local((String) it.next(), EnumC8818a.UPLOAD, 0, 4, null));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m36215c(@NotNull GenericFileUploadErrorResponse.DocumentErrorResponse documentErrorResponse, @NotNull Context context, @NotNull C8907u2.Input renderProps) {
        Intrinsics.checkNotNullParameter(documentErrorResponse, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        if (documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.DisabledFileTypeError) {
            GenericFileUploadErrorResponse.DocumentErrorResponse.DisabledFileTypeError disabledFileTypeError = (GenericFileUploadErrorResponse.DocumentErrorResponse.DisabledFileTypeError) documentErrorResponse;
            String string = context.getString(C6910g.f27265g, disabledFileTypeError.getDetails().getUploadedFileType(), CollectionsKt.m30042m0(disabledFileTypeError.getDetails().getEnabledFileTypes(), ", ", null, null, 0, null, null, 62, null));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.FileLimitExceededError) {
            String string2 = context.getString(C6910g.f27266h);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.PageLimitExceededError) {
            String string3 = context.getString(C6910g.f27270l, Integer.valueOf(((GenericFileUploadErrorResponse.DocumentErrorResponse.PageLimitExceededError) documentErrorResponse).getDetails().getPageLimit()));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.MalformedFileError) {
            String string4 = context.getString(C6910g.f27268j);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.MalformedImageError) {
            String string5 = context.getString(C6910g.f27268j);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        }
        if (documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.MalformedPdfError) {
            String string6 = context.getString(C6910g.f27269k);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return string6;
        }
        if (documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError) {
            String string7 = context.getString(C6910g.f27267i, Integer.valueOf(((GenericFileUploadErrorResponse.DocumentErrorResponse.GovernmentIdDimensionSizeError) documentErrorResponse).getDetails().getMinDimensionSize()));
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            return string7;
        }
        if (!(documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.FileSizeExceededError)) {
            if (!(documentErrorResponse instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError)) {
                throw new C13944l();
            }
            String string8 = context.getString(C6910g.f27271m);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            return string8;
        }
        String largeFileErrorPrompt = renderProps.getLargeFileErrorPrompt();
        if (largeFileErrorPrompt != null) {
            return largeFileErrorPrompt;
        }
        String string9 = context.getString(C6910g.f27271m);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        return string9;
    }
}
