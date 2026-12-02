package p509vo;

import com.withpersona.sdk2.inquiry.governmentid.RawExtraction;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11025g;

/* JADX INFO: renamed from: vo.q3 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lsn/g;", "Lcom/withpersona/sdk2/inquiry/governmentid/RawExtraction;", "a", "(Lsn/g;)Lcom/withpersona/sdk2/inquiry/governmentid/RawExtraction;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12227q3 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final RawExtraction m47372a(@NotNull AbstractC11025g abstractC11025g) {
        Intrinsics.checkNotNullParameter(abstractC11025g, "<this>");
        if (abstractC11025g instanceof AbstractC11025g.MrzBarcodeInfo) {
            return new RawExtraction("mrz", ((AbstractC11025g.MrzBarcodeInfo) abstractC11025g).getExtractionRawPayload());
        }
        if (abstractC11025g instanceof AbstractC11025g.Pdf417BarcodeInfo) {
            return new RawExtraction("pdf417", ((AbstractC11025g.Pdf417BarcodeInfo) abstractC11025g).getExtractionRawPayload());
        }
        throw new C13944l();
    }
}
