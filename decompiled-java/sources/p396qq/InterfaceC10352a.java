package p396qq;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.selfie.network.SelfiePoseStateRequest;
import com.withpersona.sdk2.inquiry.selfie.network.SelfiePoseStateResponse;
import eu.InterfaceC4681b;
import java.util.List;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p445sw.C11157x;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12367i;
import p516vw.InterfaceC12369k;
import p516vw.InterfaceC12370l;
import p516vw.InterfaceC12373o;
import p516vw.InterfaceC12375q;
import p516vw.InterfaceC12377s;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: qq.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ8\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH§@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, m29992d2 = {"Lqq/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateRequest;", "request", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse;", "a", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateRequest;Leu/b;)Ljava/lang/Object;", "inquiryId", BuildConfig.FLAVOR, "Lmv/c0$c;", "body", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Leu/b;)Ljava/lang/Object;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC10352a {
    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/selfie-pose")
    /* JADX INFO: renamed from: a */
    Object m41360a(@InterfaceC12367i("Authorization") @NotNull String str, @InterfaceC12359a @NotNull SelfiePoseStateRequest selfiePoseStateRequest, @NotNull InterfaceC4681b<? super C11157x<SelfiePoseStateResponse>> interfaceC4681b);

    @Nullable
    @InterfaceC12373o("/api/internal/verify/v1/inquiries/{inquiryId}/transition")
    @InterfaceC12370l
    @InterfaceC12369k({"Accept: multipart/form-data"})
    /* JADX INFO: renamed from: b */
    Object m41361b(@InterfaceC12367i("Authorization") @NotNull String str, @NotNull @InterfaceC12377s("inquiryId") String str2, @InterfaceC12375q @NotNull List<C8391c0.c> list, @NotNull InterfaceC4681b<? super C11157x<?>> interfaceC4681b);
}
