package com.withpersona.sdk2.inquiry.document.network;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkCallResult;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.List;
import ls.InterfaceC7689j;
import no.AbstractC8838e;
import org.jetbrains.annotations.NotNull;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p366po.InterfaceC10092c;
import p445sw.C11157x;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\u0014\rB!\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\f2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/e;", "Lln/o;", "Lcom/withpersona/sdk2/inquiry/document/network/e$b;", "Lls/j;", BuildConfig.FLAVOR, "sessionToken", "Lpo/c;", "service", "documentId", "<init>", "(Ljava/lang/String;Lpo/c;Ljava/lang/String;)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "Ldv/h;", "run", "()Ldv/h;", "b", "Ljava/lang/String;", "Lpo/c;", "d", "f", "()Ljava/lang/String;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3208e implements InterfaceC7633o<b>, InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String sessionToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10092c service;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String documentId;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.e$a */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/e$a;", BuildConfig.FLAVOR, "Lpo/c;", "service", "<init>", "(Lpo/c;)V", BuildConfig.FLAVOR, "sessionToken", "documentId", "Lcom/withpersona/sdk2/inquiry/document/network/e;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/document/network/e;", "Lpo/c;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC10092c service;

        public a(@NotNull InterfaceC10092c service) {
            Intrinsics.checkNotNullParameter(service, "service");
            this.service = service;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C3208e m16707a(@NotNull String sessionToken, @NotNull String documentId) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(documentId, "documentId");
            return new C3208e(sessionToken, this.service, documentId, null);
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.e$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/e$b;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "Lcom/withpersona/sdk2/inquiry/document/network/e$b$a;", "Lcom/withpersona/sdk2/inquiry/document/network/e$b$b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.e$b$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/e$b$a;", "Lcom/withpersona/sdk2/inquiry/document/network/e$b;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull InternalErrorInfo cause) {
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

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.e$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/document/network/e$b$b;", "Lcom/withpersona/sdk2/inquiry/document/network/e$b;", BuildConfig.FLAVOR, "Lno/e;", "documents", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14016b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final List<AbstractC8838e> documents;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14016b(@NotNull List<? extends AbstractC8838e> documents) {
                super(null);
                Intrinsics.checkNotNullParameter(documents, "documents");
                this.documents = documents;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final List<AbstractC8838e> m16709a() {
                return this.documents;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.e$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcom/withpersona/sdk2/inquiry/document/network/e$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentLoadWorker$run$1", m26366f = "DocumentLoadWorker.kt", m26367l = {Barcode.FORMAT_EAN_13, 49, 51, 62}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f13077t;

        /* JADX INFO: renamed from: u */
        public Object f13078u;

        /* JADX INFO: renamed from: v */
        public Object f13079v;

        /* JADX INFO: renamed from: w */
        public int f13080w;

        /* JADX INFO: renamed from: x */
        public int f13081x;

        /* JADX INFO: renamed from: y */
        public int f13082y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f13083z;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.document.network.e$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/document/network/CreateDocumentResponse;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.network.DocumentLoadWorker$run$1$1", m26366f = "DocumentLoadWorker.kt", m26367l = {33}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<CreateDocumentResponse>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f13084t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C3208e f13085u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3208e c3208e, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f13085u = c3208e;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f13085u, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f13084t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                InterfaceC10092c interfaceC10092c = this.f13085u.service;
                String str = this.f13085u.sessionToken;
                String documentId = this.f13085u.getDocumentId();
                this.f13084t = 1;
                Object objM40269d = interfaceC10092c.m40269d(str, documentId, this);
                return objM40269d == objM24843e ? objM24843e : objM40269d;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<CreateDocumentResponse>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C3208e.this.new c(interfaceC4681b);
            cVar.f13083z = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x010d  */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0133, code lost:
        
            if (r1.emit(r6, r17) == r2) goto L47;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objEnqueueRetriableRequestWithRetry;
            NetworkCallResult networkCallResult;
            List listM30215k;
            List<DocumentFileData.RemoteDocumentFile> listM16636a;
            DocumentFileData.RemoteDocumentFile remoteDocumentFile;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f13083z;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13082y;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                a aVar = new a(C3208e.this, null);
                this.f13083z = interfaceC3922i;
                this.f13082y = 1;
                objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
                if (objEnqueueRetriableRequestWithRetry != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                networkCallResult = (NetworkCallResult) this.f13077t;
                C13947o.m52701b(obj);
                if (networkCallResult instanceof NetworkCallResult.Failure) {
                    InternalErrorInfo.NetworkErrorInfo networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                    b.a aVar2 = new b.a(networkErrorInfo);
                    this.f13083z = C6015l.m26378a(interfaceC3922i);
                    this.f13077t = networkCallResult;
                    this.f13078u = C6015l.m26378a(networkErrorInfo);
                    this.f13079v = null;
                    this.f13080w = 0;
                    this.f13081x = 0;
                    this.f13082y = 4;
                }
            } else {
                C13947o.m52701b(obj);
                objEnqueueRetriableRequestWithRetry = obj;
            }
            return Unit.f28062a;
            networkCallResult = (NetworkCallResult) objEnqueueRetriableRequestWithRetry;
            if (networkCallResult instanceof NetworkCallResult.Success) {
                CreateDocumentResponse createDocumentResponse = (CreateDocumentResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
                if (createDocumentResponse != null) {
                    List<DocumentFileData> listM16628b = createDocumentResponse.m16628b();
                    if (listM16628b != null) {
                        listM30215k = new ArrayList();
                        for (DocumentFileData documentFileData : listM16628b) {
                            DocumentFileData.Attributes attributes = documentFileData.getAttributes();
                            AbstractC8838e.Remote remote = (attributes == null || (listM16636a = attributes.m16636a()) == null || (remoteDocumentFile = (DocumentFileData.RemoteDocumentFile) CollectionsKt.m30033d0(listM16636a)) == null) ? null : new AbstractC8838e.Remote(null, remoteDocumentFile.getFilename(), remoteDocumentFile.getUrl(), documentFileData.getId());
                            if (remote != null) {
                                listM30215k.add(remote);
                            }
                        }
                    } else {
                        listM30215k = C7220p.m30215k();
                    }
                    b.C14016b c14016b = new b.C14016b(listM30215k);
                    this.f13083z = interfaceC3922i;
                    this.f13077t = networkCallResult;
                    this.f13078u = C6015l.m26378a(createDocumentResponse);
                    this.f13079v = C6015l.m26378a(listM30215k);
                    this.f13080w = 0;
                    this.f13081x = 0;
                    this.f13082y = 2;
                    if (interfaceC3922i.emit(c14016b, this) != objM24843e) {
                    }
                } else {
                    b.a aVar3 = new b.a(new InternalErrorInfo.NetworkErrorInfo(0, "Expected body to be non-null", false, null, 8, null));
                    this.f13083z = interfaceC3922i;
                    this.f13077t = networkCallResult;
                    this.f13078u = C6015l.m26378a(createDocumentResponse);
                    this.f13080w = 0;
                    this.f13081x = 0;
                    this.f13082y = 3;
                    if (interfaceC3922i.emit(aVar3, this) != objM24843e) {
                    }
                }
                return objM24843e;
            }
            if (networkCallResult instanceof NetworkCallResult.Failure) {
                InternalErrorInfo.NetworkErrorInfo networkErrorInfo2 = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                b.a aVar4 = new b.a(networkErrorInfo2);
                this.f13083z = C6015l.m26378a(interfaceC3922i);
                this.f13077t = networkCallResult;
                this.f13078u = C6015l.m26378a(networkErrorInfo2);
                this.f13079v = null;
                this.f13080w = 0;
                this.f13081x = 0;
                this.f13082y = 4;
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public /* synthetic */ C3208e(String str, InterfaceC10092c interfaceC10092c, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC10092c, str2);
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (!(otherWorker instanceof C3208e)) {
            return false;
        }
        C3208e c3208e = (C3208e) otherWorker;
        return Intrinsics.m30301c(this.sessionToken, c3208e.sessionToken) && Intrinsics.m30301c(this.documentId, c3208e.documentId);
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
        if (!(otherWorker instanceof C3208e)) {
            return false;
        }
        C3208e c3208e = (C3208e) otherWorker;
        return Intrinsics.m30301c(this.sessionToken, c3208e.sessionToken) && Intrinsics.m30301c(this.documentId, c3208e.documentId);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20022w(new c(null));
    }

    public C3208e(String str, InterfaceC10092c interfaceC10092c, String str2) {
        this.sessionToken = str;
        this.service = interfaceC10092c;
        this.documentId = str2;
    }
}
