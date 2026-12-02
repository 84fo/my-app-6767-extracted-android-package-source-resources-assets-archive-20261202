package com.withpersona.sdk2.inquiry.governmentid.network;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.List;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12367i;
import p516vw.InterfaceC12369k;
import p516vw.InterfaceC12370l;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12375q;
import p516vw.InterfaceC12377s;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.governmentid.network.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0004\b\t\u0010\nJD\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/network/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "inquiryId", BuildConfig.FLAVOR, "Lmv/c0$c;", "body", "Lsw/x;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Leu/b;)Ljava/lang/Object;", "Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$SupplementaryData;", "supplementaryData", "Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/governmentid/network/AutoClassifyWorker$SupplementaryData;Leu/b;)Ljava/lang/Object;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC3224b {
    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/government-id-classification")
    @InterfaceC12370l
    @InterfaceC12369k({"Accept: multipart/form-data"})
    /* JADX INFO: renamed from: a */
    Object m16799a(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("inquiryId") String str2, @InterfaceC12375q @NotNull List<C8391c0.c> list, @InterfaceC12375q("data[attributes][files][][supplementary_data]") @NotNull AutoClassifyWorker.SupplementaryData supplementaryData, @NotNull InterfaceC4681b<? super C11157x<AutoClassifyResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/transition")
    @InterfaceC12370l
    @InterfaceC12369k({"Accept: multipart/form-data"})
    /* JADX INFO: renamed from: b */
    Object m16800b(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("inquiryId") String str2, @InterfaceC12375q @NotNull List<C8391c0.c> list, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b);
}
