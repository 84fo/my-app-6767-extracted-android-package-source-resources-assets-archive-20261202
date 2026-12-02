package p366po;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.document.network.CreateDocumentRequest;
import com.withpersona.sdk2.inquiry.document.network.CreateDocumentResponse;
import com.withpersona.sdk2.inquiry.document.network.DocumentFileUploadResponse;
import com.withpersona.sdk2.inquiry.document.network.SubmitDocumentRequest;
import eu.InterfaceC4681b;
import java.util.List;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12360b;
import p516vw.InterfaceC12364f;
import p516vw.InterfaceC12367i;
import p516vw.InterfaceC12369k;
import p516vw.InterfaceC12370l;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12375q;
import p516vw.InterfaceC12377s;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: po.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH§@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\fJ2\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, m29992d2 = {"Lpo/c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "Lcom/withpersona/sdk2/inquiry/document/network/CreateDocumentRequest;", "request", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/document/network/CreateDocumentResponse;", "c", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/document/network/CreateDocumentRequest;Leu/b;)Ljava/lang/Object;", "documentId", "d", "(Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lmv/c0$c;", "document", "Lcom/withpersona/sdk2/inquiry/document/network/DocumentFileUploadResponse;", "e", "(Ljava/lang/String;Ljava/util/List;Leu/b;)Ljava/lang/Object;", "fileId", "b", "inquiryId", "Lcom/withpersona/sdk2/inquiry/document/network/SubmitDocumentRequest;", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/document/network/SubmitDocumentRequest;Leu/b;)Ljava/lang/Object;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC10092c {
    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/transition")
    /* JADX INFO: renamed from: a */
    Object m40266a(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("inquiryId") String str2, @InterfaceC12359a @NotNull SubmitDocumentRequest submitDocumentRequest, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b);

    @InterfaceC12360b("/api/internal/verify/v1/document-files/{fileId}")
    @Nullable
    /* JADX INFO: renamed from: b */
    Object m40267b(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("fileId") String str2, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/documents")
    /* JADX INFO: renamed from: c */
    Object m40268c(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12359a @NotNull CreateDocumentRequest createDocumentRequest, @NotNull InterfaceC4681b<? super C11157x<CreateDocumentResponse>> interfaceC4681b);

    @InterfaceC12364f("/api/internal/verify/v1/documents/{documentId}")
    @Nullable
    /* JADX INFO: renamed from: d */
    Object m40269d(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("documentId") String str2, @NotNull InterfaceC4681b<? super C11157x<CreateDocumentResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/document-files")
    @InterfaceC12370l
    @InterfaceC12369k({"Accept: multipart/form-data"})
    /* JADX INFO: renamed from: e */
    Object m40270e(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12375q @NotNull List<C8391c0.c> list, @NotNull InterfaceC4681b<? super C11157x<DocumentFileUploadResponse>> interfaceC4681b);
}
