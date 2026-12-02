package np;

import com.withpersona.sdk2.inquiry.internal.C3230a;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import com.withpersona.sdk2.inquiry.network.dto.InquirySessionDataWrapper;
import org.jetbrains.annotations.Nullable;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8932c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C3266e> f34067a;

    public C8932c(InterfaceC12702i<C3266e> interfaceC12702i) {
        this.f34067a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8932c m36622a(InterfaceC12702i<C3266e> interfaceC12702i) {
        return new C8932c(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3230a m36623c(String str, @Nullable InquirySessionDataWrapper inquirySessionDataWrapper, C3266e c3266e) {
        return new C3230a(str, inquirySessionDataWrapper, c3266e);
    }

    /* JADX INFO: renamed from: b */
    public C3230a m36624b(String str, @Nullable InquirySessionDataWrapper inquirySessionDataWrapper) {
        return m36623c(str, inquirySessionDataWrapper, this.f34067a.get());
    }
}
