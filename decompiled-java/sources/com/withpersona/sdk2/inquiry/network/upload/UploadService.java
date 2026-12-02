package com.withpersona.sdk2.inquiry.network.upload;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12369k;
import p516vw.InterfaceC12370l;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12375q;
import p516vw.InterfaceC12383y;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/upload/UploadService;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "url", "Lmv/c0$c;", "image", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/network/upload/UploadResponse;", "upload", "(Ljava/lang/String;Lmv/c0$c;Leu/b;)Ljava/lang/Object;", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface UploadService {
    @Nullable
    @InterfaceC12373o
    @InterfaceC12370l
    @InterfaceC12369k({"Accept: multipart/form-data"})
    Object upload(@InterfaceC12383y @NotNull String str, @InterfaceC12375q @NotNull C8391c0.c cVar, @NotNull InterfaceC4681b<? super C11157x<UploadResponse>> interfaceC4681b);
}
