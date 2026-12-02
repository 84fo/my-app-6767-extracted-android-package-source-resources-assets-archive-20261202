package com.withpersona.sdk2.inquiry.document.network;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.ErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkCallResult;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import hn.C6249w;
import java.io.File;
import java.util.List;
import ls.InterfaceC7689j;
import mv.AbstractC8403i0;
import mv.C8389b0;
import mv.C8391c0;
import no.AbstractC8838e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0985h2;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1049w0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p366po.C10094e;
import p366po.InterfaceC10092c;
import p445sw.C11157x;
import p571xq.InterfaceC12936k;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002!\u0012B9\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\r2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\r2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/c;", "Lln/o;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b;", "Lls/j;", BuildConfig.FLAVOR, "sessionToken", "Lpo/c;", "service", "documentId", "Lno/e$a;", "localDocument", "Lxq/k;", "fileHelper", BuildConfig.FLAVOR, "isSingleFileLimit", "<init>", "(Ljava/lang/String;Lpo/c;Ljava/lang/String;Lno/e$a;Lxq/k;Z)V", "otherWorker", "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "Ldv/h;", "run", "()Ldv/h;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/document/network/DocumentFileData;", "n", "(Leu/b;)Ljava/lang/Object;", "documentFileId", BuildConfig.FLAVOR, "m", "(Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "b", "Ljava/lang/String;", "Lpo/c;", "d", "e", "Lno/e$a;", "f", "Lxq/k;", "g", "Z", "Lav/p0;", "h", "Lav/p0;", "serviceCoroutineScope", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3206c implements InterfaceC7633o<b>, InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String sessionToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10092c service;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String documentId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC8838e.Local localDocument;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC12936k fileHelper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean isSingleFileLimit;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 serviceCoroutineScope;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$a */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/c$a;", BuildConfig.FLAVOR, "Lpo/c;", "service", "Lxq/k;", "fileHelper", "<init>", "(Lpo/c;Lxq/k;)V", BuildConfig.FLAVOR, "sessionToken", "documentId", "Lno/e$a;", "localDocument", BuildConfig.FLAVOR, "isSingleFileLimit", "Lcom/withpersona/sdk2/inquiry/document/network/c;", "a", "(Ljava/lang/String;Ljava/lang/String;Lno/e$a;Z)Lcom/withpersona/sdk2/inquiry/document/network/c;", "Lpo/c;", "b", "Lxq/k;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC10092c service;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC12936k fileHelper;

        public a(@NotNull InterfaceC10092c service, @NotNull InterfaceC12936k fileHelper) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(fileHelper, "fileHelper");
            this.service = service;
            this.fileHelper = fileHelper;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C3206c m16686a(@NotNull String sessionToken, @NotNull String documentId, @NotNull AbstractC8838e.Local localDocument, boolean isSingleFileLimit) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            Intrinsics.checkNotNullParameter(localDocument, "localDocument");
            return new C3206c(sessionToken, this.service, documentId, localDocument, this.fileHelper, isSingleFileLimit, null);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$b */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/c$b;", BuildConfig.FLAVOR, "<init>", "()V", "d", "c", "a", "b", "Lcom/withpersona/sdk2/inquiry/document/network/c$b$a;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b$b;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b$c;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b$d;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$b$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/c$b$a;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b;", "Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;)V", "a", "Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;", "()Lcom/withpersona/sdk2/inquiry/network/core/GenericFileUploadErrorResponse$DocumentErrorResponse;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final GenericFileUploadErrorResponse.DocumentErrorResponse cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull GenericFileUploadErrorResponse.DocumentErrorResponse cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final GenericFileUploadErrorResponse.DocumentErrorResponse getCause() {
                return this.cause;
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/c$b$b;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14013b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14013b(@NotNull InternalErrorInfo cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$b$c */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/c$b$c;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b;", BuildConfig.FLAVOR, "progressPercentage", "<init>", "(I)V", "a", "I", "()I", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int progressPercentage;

            public c(int i10) {
                super(null);
                this.progressPercentage = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getProgressPercentage() {
                return this.progressPercentage;
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$b$d */
        @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/c$b$d;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b;", "Lno/e$a;", "oldLocalDocument", "Lno/e$b;", "newRemoteDocument", "<init>", "(Lno/e$a;Lno/e$b;)V", "a", "Lno/e$a;", "b", "()Lno/e$a;", "Lno/e$b;", "()Lno/e$b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class d extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final AbstractC8838e.Local oldLocalDocument;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final AbstractC8838e.Remote newRemoteDocument;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@NotNull AbstractC8838e.Local oldLocalDocument, @NotNull AbstractC8838e.Remote newRemoteDocument) {
                super(null);
                Intrinsics.checkNotNullParameter(oldLocalDocument, "oldLocalDocument");
                Intrinsics.checkNotNullParameter(newRemoteDocument, "newRemoteDocument");
                this.oldLocalDocument = oldLocalDocument;
                this.newRemoteDocument = newRemoteDocument;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final AbstractC8838e.Remote getNewRemoteDocument() {
                return this.newRemoteDocument;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final AbstractC8838e.Local getOldLocalDocument() {
                return this.oldLocalDocument;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$c */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {"Lsw/x;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$deleteFile$2", m26366f = "DocumentFileUploadWorker.kt", m26367l = {208}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<?>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f13026t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f13028v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, InterfaceC4681b<? super c> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f13028v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C3206c.this.new c(this.f13028v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13026t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC10092c interfaceC10092c = C3206c.this.service;
            String str = C3206c.this.sessionToken;
            String str2 = this.f13028v;
            this.f13026t = 1;
            Object objM40267b = interfaceC10092c.m40267b(str, str2, this);
            return objM40267b == objM24843e ? objM24843e : objM40267b;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super C11157x<?>> interfaceC4681b) {
            return ((c) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker", m26366f = "DocumentFileUploadWorker.kt", m26367l = {191}, m26368m = "fetchCurrentDocuments")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f13029t;

        /* JADX INFO: renamed from: v */
        public int f13031v;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f13029t = obj;
            this.f13031v |= Integer.MIN_VALUE;
            return C3206c.this.m16685n(this);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/document/network/CreateDocumentResponse;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$fetchCurrentDocuments$result$1", m26366f = "DocumentFileUploadWorker.kt", m26367l = {192}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<CreateDocumentResponse>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f13032t;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C3206c.this.new e(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13032t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC10092c interfaceC10092c = C3206c.this.service;
            String str = C3206c.this.sessionToken;
            String str2 = C3206c.this.documentId;
            this.f13032t = 1;
            Object objM40269d = interfaceC10092c.m40269d(str, str2, this);
            return objM40269d == objM24843e ? objM24843e : objM40269d;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super C11157x<CreateDocumentResponse>> interfaceC4681b) {
            return ((e) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$run$1", m26366f = "DocumentFileUploadWorker.kt", m26367l = {66, 69, 177}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f13035t;

        /* JADX INFO: renamed from: u */
        public Object f13036u;

        /* JADX INFO: renamed from: v */
        public Object f13037v;

        /* JADX INFO: renamed from: w */
        public Object f13038w;

        /* JADX INFO: renamed from: x */
        public Object f13039x;

        /* JADX INFO: renamed from: y */
        public int f13040y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f13041z;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i<b> f13042a;

            /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$run$1$1", m26366f = "DocumentFileUploadWorker.kt", m26367l = {178}, m26368m = "emit")
            public static final class C14014a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public Object f13043t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ Object f13044u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ a<T> f13045v;

                /* JADX INFO: renamed from: w */
                public int f13046w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C14014a(a<? super T> aVar, InterfaceC4681b<? super C14014a> interfaceC4681b) {
                    super(interfaceC4681b);
                    this.f13045v = aVar;
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f13044u = obj;
                    this.f13046w |= Integer.MIN_VALUE;
                    return this.f13045v.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC3922i<? super b> interfaceC3922i) {
                this.f13042a = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(b bVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C14014a c14014a;
                if (interfaceC4681b instanceof C14014a) {
                    c14014a = (C14014a) interfaceC4681b;
                    int i10 = c14014a.f13046w;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14014a.f13046w = i10 - Integer.MIN_VALUE;
                    } else {
                        c14014a = new C14014a(this, interfaceC4681b);
                    }
                } else {
                    c14014a = new C14014a(this, interfaceC4681b);
                }
                Object obj = c14014a.f13044u;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14014a.f13046w;
                if (i11 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3922i<b> interfaceC3922i = this.f13042a;
                    c14014a.f13043t = bVar;
                    c14014a.f13046w = 1;
                    if (interfaceC3922i.emit(bVar, c14014a) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (b) c14014a.f13043t;
                    C13947o.m52701b(obj);
                }
                if ((bVar instanceof b.a) || (bVar instanceof b.C14013b)) {
                    C0985h2.m5689d(c14014a.getContext(), null, 1, null);
                }
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f$b */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b$c;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$run$1$progressFlow$1", m26366f = "DocumentFileUploadWorker.kt", m26367l = {169, 173}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC3922i<? super b.c>, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f13047t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f13048u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C10094e f13049v;

            /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f$b$a */
            @Metadata(m29991d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$run$1$progressFlow$1$1", m26366f = "DocumentFileUploadWorker.kt", m26367l = {}, m26368m = "invokeSuspend")
            public static final class a extends AbstractC6016m implements Function2<Integer, InterfaceC4681b<? super Boolean>, Object> {

                /* JADX INFO: renamed from: t */
                public int f13050t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ int f13051u;

                public a(InterfaceC4681b<? super a> interfaceC4681b) {
                    super(2, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    a aVar = new a(interfaceC4681b);
                    aVar.f13051u = ((Number) obj).intValue();
                    return aVar;
                }

                @Override // p638kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                    return m16697m(num.intValue(), interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    int i10 = this.f13051u;
                    C5447c.m24843e();
                    if (this.f13050t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return C6005b.m26361a(i10 < 100);
                }

                /* JADX INFO: renamed from: m */
                public final Object m16697m(int i10, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                    return ((a) create(Integer.valueOf(i10), interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f$b$b, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14015b<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3922i<b.c> f13052a;

                /* JADX WARN: Multi-variable type inference failed */
                public C14015b(InterfaceC3922i<? super b.c> interfaceC3922i) {
                    this.f13052a = interfaceC3922i;
                }

                /* JADX INFO: renamed from: b */
                public final Object m16698b(int i10, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    Object objEmit = this.f13052a.emit(new b.c(i10), interfaceC4681b);
                    return objEmit == C5447c.m24843e() ? objEmit : Unit.f28062a;
                }

                @Override // p087dv.InterfaceC3922i
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                    return m16698b(((Number) obj).intValue(), interfaceC4681b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C10094e c10094e, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f13049v = c10094e;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                b bVar = new b(this.f13049v, interfaceC4681b);
                bVar.f13048u = obj;
                return bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
            
                if (r0.emit(r7, r6) == r1) goto L15;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f13048u;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f13047t;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C13947o.m52701b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    return Unit.f28062a;
                }
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM19993O = C3924j.m19993O(this.f13049v.m40275i(), new a(null));
                C14015b c14015b = new C14015b(interfaceC3922i);
                this.f13048u = interfaceC3922i;
                this.f13047t = 1;
                if (interfaceC3920hM19993O.collect(c14015b, this) != objM24843e) {
                }
                return objM24843e;
                b.c cVar = new b.c(100);
                this.f13048u = C6015l.m26378a(interfaceC3922i);
                this.f13047t = 2;
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC3922i<? super b.c> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f$c */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;", "Lcom/withpersona/sdk2/inquiry/document/network/DocumentFileUploadResponse;", "<anonymous>", "(Lav/p0;)Lcom/withpersona/sdk2/inquiry/network/core/NetworkCallResult;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$run$1$result$1", m26366f = "DocumentFileUploadWorker.kt", m26367l = {80}, m26368m = "invokeSuspend")
        public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<DocumentFileUploadResponse>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f13053t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C3206c f13054u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C10094e f13055v;

            /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f$c$a */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/document/network/DocumentFileUploadResponse;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$run$1$result$1$1", m26366f = "DocumentFileUploadWorker.kt", m26367l = {81}, m26368m = "invokeSuspend")
            public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<DocumentFileUploadResponse>>, Object> {

                /* JADX INFO: renamed from: t */
                public int f13056t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ C3206c f13057u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ C10094e f13058v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C3206c c3206c, C10094e c10094e, InterfaceC4681b<? super a> interfaceC4681b) {
                    super(1, interfaceC4681b);
                    this.f13057u = c3206c;
                    this.f13058v = c10094e;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                    return new a(this.f13057u, this.f13058v, interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    Object objM24843e = C5447c.m24843e();
                    int i10 = this.f13056t;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                        return obj;
                    }
                    C13947o.m52701b(obj);
                    InterfaceC10092c interfaceC10092c = this.f13057u.service;
                    String str = this.f13057u.sessionToken;
                    C8391c0.c.Companion companion = C8391c0.c.INSTANCE;
                    C8391c0.c cVarM34241b = companion.m34241b("data[type]", "document-file");
                    C8391c0.c cVarM34241b2 = companion.m34241b("data[attributes][document-id]", this.f13057u.documentId);
                    C8391c0.c cVarM34241b3 = companion.m34241b("data[attributes][capture-method]", this.f13057u.localDocument.getCaptureMethod().getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String());
                    C8391c0.c cVarM34242c = companion.m34242c("data[attributes][originals][]", this.f13057u.localDocument.getAbsoluteFilePath(), this.f13058v);
                    String name = new File(this.f13057u.localDocument.getAbsoluteFilePath()).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    List<C8391c0.c> listM30218n = C7220p.m30218n(cVarM34241b, cVarM34241b2, cVarM34241b3, cVarM34242c, companion.m34241b("data[attributes][name]", name));
                    this.f13056t = 1;
                    Object objM40270e = interfaceC10092c.m40270e(str, listM30218n, this);
                    return objM40270e == objM24843e ? objM24843e : objM40270e;
                }

                @Override // p638kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC4681b<? super C11157x<DocumentFileUploadResponse>> interfaceC4681b) {
                    return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3206c c3206c, C10094e c10094e, InterfaceC4681b<? super c> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f13054u = c3206c;
                this.f13055v = c10094e;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new c(this.f13054u, this.f13055v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super NetworkCallResult<DocumentFileUploadResponse>> interfaceC4681b) {
                return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f13053t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                a aVar = new a(this.f13054u, this.f13055v, null);
                this.f13053t = 1;
                Object objEnqueueVerificationRequestWithRetry = NetworkUtilsKt.enqueueVerificationRequestWithRetry(aVar, this);
                return objEnqueueVerificationRequestWithRetry == objM24843e ? objM24843e : objEnqueueVerificationRequestWithRetry;
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.c$f$d */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcom/withpersona/sdk2/inquiry/document/network/c$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadWorker$run$1$resultFlow$1", m26366f = "DocumentFileUploadWorker.kt", m26367l = {106, 110, 122, 147, 149, 156, 162}, m26368m = "invokeSuspend")
        public static final class d extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: A */
            public final /* synthetic */ InterfaceC1049w0<NetworkCallResult<DocumentFileUploadResponse>> f13059A;

            /* JADX INFO: renamed from: B */
            public final /* synthetic */ C3206c f13060B;

            /* JADX INFO: renamed from: t */
            public Object f13061t;

            /* JADX INFO: renamed from: u */
            public Object f13062u;

            /* JADX INFO: renamed from: v */
            public Object f13063v;

            /* JADX INFO: renamed from: w */
            public int f13064w;

            /* JADX INFO: renamed from: x */
            public int f13065x;

            /* JADX INFO: renamed from: y */
            public int f13066y;

            /* JADX INFO: renamed from: z */
            public /* synthetic */ Object f13067z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(InterfaceC1049w0<? extends NetworkCallResult<DocumentFileUploadResponse>> interfaceC1049w0, C3206c c3206c, InterfaceC4681b<? super d> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f13059A = interfaceC1049w0;
                this.f13060B = c3206c;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                d dVar = new d(this.f13059A, this.f13060B, interfaceC4681b);
                dVar.f13067z = obj;
                return dVar;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x0058  */
            /* JADX WARN: Code duplicated, block: B:24:0x007c  */
            /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
            /* JADX WARN: Code duplicated, block: B:37:0x0105  */
            /* JADX WARN: Code duplicated, block: B:52:0x01ad  */
            /* JADX WARN: Code duplicated, block: B:55:0x01da  */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x0172, code lost:
            
                if (r0.emit(r5, r13) == r1) goto L57;
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x01a4, code lost:
            
                if (r0.emit(r5, r13) == r1) goto L57;
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x01d7, code lost:
            
                if (r0.emit(r5, r13) == r1) goto L57;
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x01fa, code lost:
            
                if (r0.emit(r5, r13) == r1) goto L57;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                NetworkCallResult networkCallResult;
                DocumentFileUploadResponse documentFileUploadResponse;
                DocumentFileData.RemoteDocumentFile remoteDocumentFile;
                b.a aVar;
                DocumentFileData data;
                DocumentFileData.Attributes attributes;
                List<DocumentFileData.RemoteDocumentFile> listM16636a;
                InternalErrorInfo.NetworkErrorInfo networkErrorInfo;
                InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f13067z;
                Object objM24843e = C5447c.m24843e();
                GenericFileUploadErrorResponse genericFileUploadErrorResponse = null;
                switch (this.f13066y) {
                    case 0:
                        C13947o.m52701b(obj);
                        InterfaceC1049w0<NetworkCallResult<DocumentFileUploadResponse>> interfaceC1049w0 = this.f13059A;
                        this.f13067z = interfaceC3922i;
                        this.f13066y = 1;
                        obj = interfaceC1049w0.mo5954y(this);
                        if (obj != objM24843e) {
                            networkCallResult = (NetworkCallResult) obj;
                            C3206c c3206c = this.f13060B;
                            if (networkCallResult instanceof NetworkCallResult.Success) {
                                documentFileUploadResponse = (DocumentFileUploadResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
                                if (documentFileUploadResponse != null || (data = documentFileUploadResponse.getData()) == null || (attributes = data.getAttributes()) == null || (listM16636a = attributes.m16636a()) == null) {
                                    remoteDocumentFile = null;
                                } else {
                                    remoteDocumentFile = (DocumentFileData.RemoteDocumentFile) CollectionsKt.firstOrNull(listM16636a);
                                }
                                if (documentFileUploadResponse != null || remoteDocumentFile == null) {
                                    aVar = new b.a(new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(null, null, null, 7, null));
                                    this.f13067z = interfaceC3922i;
                                    this.f13061t = networkCallResult;
                                    this.f13062u = C6015l.m26378a(documentFileUploadResponse);
                                    this.f13063v = C6015l.m26378a(remoteDocumentFile);
                                    this.f13064w = 0;
                                    this.f13065x = 0;
                                    this.f13066y = 3;
                                    if (interfaceC3922i.emit(aVar, this) != objM24843e) {
                                    }
                                } else {
                                    b.d dVar = new b.d(c3206c.localDocument, new AbstractC8838e.Remote(c3206c.localDocument.getAbsoluteFilePath(), remoteDocumentFile.getFilename(), remoteDocumentFile.getUrl(), documentFileUploadResponse.getData().getId()));
                                    this.f13067z = interfaceC3922i;
                                    this.f13061t = networkCallResult;
                                    this.f13062u = C6015l.m26378a(documentFileUploadResponse);
                                    this.f13063v = C6015l.m26378a(remoteDocumentFile);
                                    this.f13064w = 0;
                                    this.f13065x = 0;
                                    this.f13066y = 2;
                                    if (interfaceC3922i.emit(dVar, this) != objM24843e) {
                                    }
                                }
                            }
                            if (networkCallResult instanceof NetworkCallResult.Failure) {
                                networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                                if (!networkErrorInfo.isRecoverable() && (networkErrorInfo.getResponseError() instanceof ErrorResponse.Error.UnknownError)) {
                                    ErrorResponse.Error responseError = networkErrorInfo.getResponseError();
                                    Intrinsics.m30302d(responseError, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.core.ErrorResponse.Error.UnknownError");
                                    AbstractC8403i0 errorBody = ((ErrorResponse.Error.UnknownError) responseError).getErrorBody();
                                    if (errorBody != null) {
                                        try {
                                            genericFileUploadErrorResponse = (GenericFileUploadErrorResponse) new C6249w.b().m27077a(GenericFileUploadErrorResponse.Companion.getAdapter()).m27080d().m27071c(GenericFileUploadErrorResponse.class).fromJson(errorBody.getSource());
                                        } catch (Exception unused) {
                                        }
                                    }
                                    if (genericFileUploadErrorResponse == null) {
                                        b.a aVar2 = new b.a(new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(null, null, null, 7, null));
                                        this.f13067z = C6015l.m26378a(interfaceC3922i);
                                        this.f13061t = networkCallResult;
                                        this.f13062u = C6015l.m26378a(networkErrorInfo);
                                        this.f13063v = C6015l.m26378a(genericFileUploadErrorResponse);
                                        this.f13064w = 0;
                                        this.f13065x = 0;
                                        this.f13066y = 5;
                                    } else {
                                        b.a aVar3 = new b.a(genericFileUploadErrorResponse.getErrors().get(0));
                                        this.f13067z = C6015l.m26378a(interfaceC3922i);
                                        this.f13061t = networkCallResult;
                                        this.f13062u = C6015l.m26378a(networkErrorInfo);
                                        this.f13063v = C6015l.m26378a(genericFileUploadErrorResponse);
                                        this.f13064w = 0;
                                        this.f13065x = 0;
                                        this.f13066y = 4;
                                    }
                                } else if (!networkErrorInfo.isRecoverable()) {
                                    b.C14013b c14013b = new b.C14013b(networkErrorInfo);
                                    this.f13067z = C6015l.m26378a(interfaceC3922i);
                                    this.f13061t = networkCallResult;
                                    this.f13062u = C6015l.m26378a(networkErrorInfo);
                                    this.f13063v = null;
                                    this.f13064w = 0;
                                    this.f13065x = 0;
                                    this.f13066y = 7;
                                } else {
                                    b.a aVar4 = new b.a(new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(null, null, null, 7, null));
                                    this.f13067z = C6015l.m26378a(interfaceC3922i);
                                    this.f13061t = networkCallResult;
                                    this.f13062u = C6015l.m26378a(networkErrorInfo);
                                    this.f13063v = null;
                                    this.f13064w = 0;
                                    this.f13065x = 0;
                                    this.f13066y = 6;
                                }
                                break;
                            }
                            return Unit.f28062a;
                        }
                        return objM24843e;
                    case 1:
                        C13947o.m52701b(obj);
                        networkCallResult = (NetworkCallResult) obj;
                        C3206c c3206c2 = this.f13060B;
                        if (networkCallResult instanceof NetworkCallResult.Success) {
                            documentFileUploadResponse = (DocumentFileUploadResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
                            if (documentFileUploadResponse != null) {
                                remoteDocumentFile = null;
                            } else {
                                remoteDocumentFile = null;
                            }
                            if (documentFileUploadResponse != null) {
                                aVar = new b.a(new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(null, null, null, 7, null));
                                this.f13067z = interfaceC3922i;
                                this.f13061t = networkCallResult;
                                this.f13062u = C6015l.m26378a(documentFileUploadResponse);
                                this.f13063v = C6015l.m26378a(remoteDocumentFile);
                                this.f13064w = 0;
                                this.f13065x = 0;
                                this.f13066y = 3;
                                if (interfaceC3922i.emit(aVar, this) != objM24843e) {
                                }
                            } else {
                                aVar = new b.a(new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(null, null, null, 7, null));
                                this.f13067z = interfaceC3922i;
                                this.f13061t = networkCallResult;
                                this.f13062u = C6015l.m26378a(documentFileUploadResponse);
                                this.f13063v = C6015l.m26378a(remoteDocumentFile);
                                this.f13064w = 0;
                                this.f13065x = 0;
                                this.f13066y = 3;
                                if (interfaceC3922i.emit(aVar, this) != objM24843e) {
                                }
                            }
                            return objM24843e;
                        }
                        if (networkCallResult instanceof NetworkCallResult.Failure) {
                            networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                            if (!networkErrorInfo.isRecoverable()) {
                            }
                            if (!networkErrorInfo.isRecoverable()) {
                                b.C14013b c14013b2 = new b.C14013b(networkErrorInfo);
                                this.f13067z = C6015l.m26378a(interfaceC3922i);
                                this.f13061t = networkCallResult;
                                this.f13062u = C6015l.m26378a(networkErrorInfo);
                                this.f13063v = null;
                                this.f13064w = 0;
                                this.f13065x = 0;
                                this.f13066y = 7;
                            } else {
                                b.a aVar5 = new b.a(new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(null, null, null, 7, null));
                                this.f13067z = C6015l.m26378a(interfaceC3922i);
                                this.f13061t = networkCallResult;
                                this.f13062u = C6015l.m26378a(networkErrorInfo);
                                this.f13063v = null;
                                this.f13064w = 0;
                                this.f13065x = 0;
                                this.f13066y = 6;
                            }
                            break;
                        }
                        return Unit.f28062a;
                    case 2:
                    case 3:
                        networkCallResult = (NetworkCallResult) this.f13061t;
                        C13947o.m52701b(obj);
                        if (networkCallResult instanceof NetworkCallResult.Failure) {
                            networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                            if (!networkErrorInfo.isRecoverable()) {
                            }
                            if (!networkErrorInfo.isRecoverable()) {
                                b.C14013b c14013b3 = new b.C14013b(networkErrorInfo);
                                this.f13067z = C6015l.m26378a(interfaceC3922i);
                                this.f13061t = networkCallResult;
                                this.f13062u = C6015l.m26378a(networkErrorInfo);
                                this.f13063v = null;
                                this.f13064w = 0;
                                this.f13065x = 0;
                                this.f13066y = 7;
                            } else {
                                b.a aVar6 = new b.a(new GenericFileUploadErrorResponse.DocumentErrorResponse.UnknownError(null, null, null, 7, null));
                                this.f13067z = C6015l.m26378a(interfaceC3922i);
                                this.f13061t = networkCallResult;
                                this.f13062u = C6015l.m26378a(networkErrorInfo);
                                this.f13063v = null;
                                this.f13064w = 0;
                                this.f13065x = 0;
                                this.f13066y = 6;
                            }
                            break;
                        }
                        return Unit.f28062a;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        C13947o.m52701b(obj);
                        return Unit.f28062a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((d) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            f fVar = C3206c.this.new f(interfaceC4681b);
            fVar.f13041z = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00ab A[PHI: r3
          0x00ab: PHI (r3v5 java.lang.String) = 
          (r3v3 java.lang.String)
          (r3v4 java.lang.String)
          (r3v4 java.lang.String)
          (r3v4 java.lang.String)
          (r3v11 java.lang.String)
         binds: [B:13:0x006b, B:18:0x0082, B:20:0x0088, B:23:0x00a7, B:10:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x012c, code lost:
        
            if (r5.collect(r6, r16) == r2) goto L27;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String strMo49522a;
            Object objM16685n;
            List list;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f13041z;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13040y;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                strMo49522a = C3206c.this.fileHelper.mo49522a(C3206c.this.localDocument.getAbsoluteFilePath());
                if (C3206c.this.isSingleFileLimit) {
                    C3206c c3206c = C3206c.this;
                    this.f13041z = interfaceC3922i;
                    this.f13035t = strMo49522a;
                    this.f13040y = 1;
                    objM16685n = c3206c.m16685n(this);
                    if (objM16685n != objM24843e) {
                        List list2 = (List) objM16685n;
                        list = list2;
                        if (list != null) {
                            C10094e c10094e = new C10094e(new File(C3206c.this.localDocument.getAbsoluteFilePath()), C8389b0.INSTANCE.m34190b(strMo49522a));
                            InterfaceC1049w0 interfaceC1049w0M5802b = C0997k.m5802b(C3206c.this.serviceCoroutineScope, C0979g1.m5662b(), null, new c(C3206c.this, c10094e, null), 2, null);
                            InterfaceC3920h interfaceC3920hM20022w = C3924j.m20022w(new d(interfaceC1049w0M5802b, C3206c.this, null));
                            InterfaceC3920h interfaceC3920hM20022w2 = C3924j.m20022w(new b(c10094e, null));
                            InterfaceC3920h interfaceC3920hM19981C = C3924j.m19981C(interfaceC3920hM20022w, interfaceC3920hM20022w2);
                            a aVar = new a(interfaceC3922i);
                            this.f13041z = C6015l.m26378a(interfaceC3922i);
                            this.f13035t = C6015l.m26378a(strMo49522a);
                            this.f13036u = C6015l.m26378a(c10094e);
                            this.f13037v = C6015l.m26378a(interfaceC1049w0M5802b);
                            this.f13038w = C6015l.m26378a(interfaceC3920hM20022w);
                            this.f13039x = C6015l.m26378a(interfaceC3920hM20022w2);
                            this.f13040y = 3;
                        } else {
                            C10094e c10094e2 = new C10094e(new File(C3206c.this.localDocument.getAbsoluteFilePath()), C8389b0.INSTANCE.m34190b(strMo49522a));
                            InterfaceC1049w0 interfaceC1049w0M5802b2 = C0997k.m5802b(C3206c.this.serviceCoroutineScope, C0979g1.m5662b(), null, new c(C3206c.this, c10094e2, null), 2, null);
                            InterfaceC3920h interfaceC3920hM20022w3 = C3924j.m20022w(new d(interfaceC1049w0M5802b2, C3206c.this, null));
                            InterfaceC3920h interfaceC3920hM20022w4 = C3924j.m20022w(new b(c10094e2, null));
                            InterfaceC3920h interfaceC3920hM19981C2 = C3924j.m19981C(interfaceC3920hM20022w3, interfaceC3920hM20022w4);
                            a aVar2 = new a(interfaceC3922i);
                            this.f13041z = C6015l.m26378a(interfaceC3922i);
                            this.f13035t = C6015l.m26378a(strMo49522a);
                            this.f13036u = C6015l.m26378a(c10094e2);
                            this.f13037v = C6015l.m26378a(interfaceC1049w0M5802b2);
                            this.f13038w = C6015l.m26378a(interfaceC3920hM20022w3);
                            this.f13039x = C6015l.m26378a(interfaceC3920hM20022w4);
                            this.f13040y = 3;
                        }
                    }
                } else {
                    C10094e c10094e3 = new C10094e(new File(C3206c.this.localDocument.getAbsoluteFilePath()), C8389b0.INSTANCE.m34190b(strMo49522a));
                    InterfaceC1049w0 interfaceC1049w0M5802b3 = C0997k.m5802b(C3206c.this.serviceCoroutineScope, C0979g1.m5662b(), null, new c(C3206c.this, c10094e3, null), 2, null);
                    InterfaceC3920h interfaceC3920hM20022w5 = C3924j.m20022w(new d(interfaceC1049w0M5802b3, C3206c.this, null));
                    InterfaceC3920h interfaceC3920hM20022w6 = C3924j.m20022w(new b(c10094e3, null));
                    InterfaceC3920h interfaceC3920hM19981C3 = C3924j.m19981C(interfaceC3920hM20022w5, interfaceC3920hM20022w6);
                    a aVar3 = new a(interfaceC3922i);
                    this.f13041z = C6015l.m26378a(interfaceC3922i);
                    this.f13035t = C6015l.m26378a(strMo49522a);
                    this.f13036u = C6015l.m26378a(c10094e3);
                    this.f13037v = C6015l.m26378a(interfaceC1049w0M5802b3);
                    this.f13038w = C6015l.m26378a(interfaceC3920hM20022w5);
                    this.f13039x = C6015l.m26378a(interfaceC3920hM20022w6);
                    this.f13040y = 3;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                strMo49522a = (String) this.f13035t;
                C13947o.m52701b(obj);
                objM16685n = obj;
                List list3 = (List) objM16685n;
                list = list3;
                if (list != null || list.isEmpty()) {
                    C10094e c10094e4 = new C10094e(new File(C3206c.this.localDocument.getAbsoluteFilePath()), C8389b0.INSTANCE.m34190b(strMo49522a));
                    InterfaceC1049w0 interfaceC1049w0M5802b4 = C0997k.m5802b(C3206c.this.serviceCoroutineScope, C0979g1.m5662b(), null, new c(C3206c.this, c10094e4, null), 2, null);
                    InterfaceC3920h interfaceC3920hM20022w7 = C3924j.m20022w(new d(interfaceC1049w0M5802b4, C3206c.this, null));
                    InterfaceC3920h interfaceC3920hM20022w8 = C3924j.m20022w(new b(c10094e4, null));
                    InterfaceC3920h interfaceC3920hM19981C4 = C3924j.m19981C(interfaceC3920hM20022w7, interfaceC3920hM20022w8);
                    a aVar4 = new a(interfaceC3922i);
                    this.f13041z = C6015l.m26378a(interfaceC3922i);
                    this.f13035t = C6015l.m26378a(strMo49522a);
                    this.f13036u = C6015l.m26378a(c10094e4);
                    this.f13037v = C6015l.m26378a(interfaceC1049w0M5802b4);
                    this.f13038w = C6015l.m26378a(interfaceC3920hM20022w7);
                    this.f13039x = C6015l.m26378a(interfaceC3920hM20022w8);
                    this.f13040y = 3;
                } else {
                    C3206c c3206c2 = C3206c.this;
                    String id2 = ((DocumentFileData) CollectionsKt.m30033d0(list3)).getId();
                    this.f13041z = interfaceC3922i;
                    this.f13035t = strMo49522a;
                    this.f13036u = C6015l.m26378a(list3);
                    this.f13040y = 2;
                    if (c3206c2.m16684m(id2, this) != objM24843e) {
                        C10094e c10094e5 = new C10094e(new File(C3206c.this.localDocument.getAbsoluteFilePath()), C8389b0.INSTANCE.m34190b(strMo49522a));
                        InterfaceC1049w0 interfaceC1049w0M5802b5 = C0997k.m5802b(C3206c.this.serviceCoroutineScope, C0979g1.m5662b(), null, new c(C3206c.this, c10094e5, null), 2, null);
                        InterfaceC3920h interfaceC3920hM20022w9 = C3924j.m20022w(new d(interfaceC1049w0M5802b5, C3206c.this, null));
                        InterfaceC3920h interfaceC3920hM20022w10 = C3924j.m20022w(new b(c10094e5, null));
                        InterfaceC3920h interfaceC3920hM19981C5 = C3924j.m19981C(interfaceC3920hM20022w9, interfaceC3920hM20022w10);
                        a aVar5 = new a(interfaceC3922i);
                        this.f13041z = C6015l.m26378a(interfaceC3922i);
                        this.f13035t = C6015l.m26378a(strMo49522a);
                        this.f13036u = C6015l.m26378a(c10094e5);
                        this.f13037v = C6015l.m26378a(interfaceC1049w0M5802b5);
                        this.f13038w = C6015l.m26378a(interfaceC3920hM20022w9);
                        this.f13039x = C6015l.m26378a(interfaceC3920hM20022w10);
                        this.f13040y = 3;
                    }
                }
                return objM24843e;
            }
            if (i10 == 2) {
                strMo49522a = (String) this.f13035t;
                C13947o.m52701b(obj);
                C10094e c10094e6 = new C10094e(new File(C3206c.this.localDocument.getAbsoluteFilePath()), C8389b0.INSTANCE.m34190b(strMo49522a));
                InterfaceC1049w0 interfaceC1049w0M5802b6 = C0997k.m5802b(C3206c.this.serviceCoroutineScope, C0979g1.m5662b(), null, new c(C3206c.this, c10094e6, null), 2, null);
                InterfaceC3920h interfaceC3920hM20022w11 = C3924j.m20022w(new d(interfaceC1049w0M5802b6, C3206c.this, null));
                InterfaceC3920h interfaceC3920hM20022w12 = C3924j.m20022w(new b(c10094e6, null));
                InterfaceC3920h interfaceC3920hM19981C6 = C3924j.m19981C(interfaceC3920hM20022w11, interfaceC3920hM20022w12);
                a aVar6 = new a(interfaceC3922i);
                this.f13041z = C6015l.m26378a(interfaceC3922i);
                this.f13035t = C6015l.m26378a(strMo49522a);
                this.f13036u = C6015l.m26378a(c10094e6);
                this.f13037v = C6015l.m26378a(interfaceC1049w0M5802b6);
                this.f13038w = C6015l.m26378a(interfaceC3920hM20022w11);
                this.f13039x = C6015l.m26378a(interfaceC3920hM20022w12);
                this.f13040y = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public /* synthetic */ C3206c(String str, InterfaceC10092c interfaceC10092c, String str2, AbstractC8838e.Local local, InterfaceC12936k interfaceC12936k, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC10092c, str2, local, interfaceC12936k, z10);
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (!(otherWorker instanceof C3206c)) {
            return false;
        }
        C3206c c3206c = (C3206c) otherWorker;
        return Intrinsics.m30301c(this.sessionToken, c3206c.sessionToken) && Intrinsics.m30301c(this.localDocument, c3206c.localDocument);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (!(otherWorker instanceof C3206c)) {
            return false;
        }
        C3206c c3206c = (C3206c) otherWorker;
        return Intrinsics.m30301c(this.sessionToken, c3206c.sessionToken) && Intrinsics.m30301c(this.localDocument, c3206c.localDocument);
    }

    /* JADX INFO: renamed from: m */
    public final Object m16684m(String str, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(new c(str, null), interfaceC4681b);
        return objEnqueueRetriableRequestWithRetry == C5447c.m24843e() ? objEnqueueRetriableRequestWithRetry : Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m16685n(InterfaceC4681b<? super List<DocumentFileData>> interfaceC4681b) {
        d dVar;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f13031v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f13031v = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object objEnqueueRetriableRequestWithRetry = dVar.f13029t;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f13031v;
        if (i11 == 0) {
            C13947o.m52701b(objEnqueueRetriableRequestWithRetry);
            e eVar = new e(null);
            dVar.f13031v = 1;
            objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(eVar, dVar);
            if (objEnqueueRetriableRequestWithRetry == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objEnqueueRetriableRequestWithRetry);
        }
        NetworkCallResult networkCallResult = (NetworkCallResult) objEnqueueRetriableRequestWithRetry;
        if (networkCallResult instanceof NetworkCallResult.Failure) {
            return null;
        }
        if (!(networkCallResult instanceof NetworkCallResult.Success)) {
            throw new C13944l();
        }
        CreateDocumentResponse createDocumentResponse = (CreateDocumentResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
        if (createDocumentResponse != null) {
            return createDocumentResponse.m16628b();
        }
        return null;
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20022w(new f(null));
    }

    public C3206c(String str, InterfaceC10092c interfaceC10092c, String str2, AbstractC8838e.Local local, InterfaceC12936k interfaceC12936k, boolean z10) {
        this.sessionToken = str;
        this.service = interfaceC10092c;
        this.documentId = str2;
        this.localDocument = local;
        this.fileHelper = interfaceC12936k;
        this.isSingleFileLimit = z10;
        this.serviceCoroutineScope = C1025q0.m5911a(C0979g1.m5661a().plus(C0985h2.m5687b(null, 1, null)));
    }
}
