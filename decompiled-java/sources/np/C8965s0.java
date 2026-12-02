package np;

import com.withpersona.sdk2.inquiry.internal.C3231a0;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import hr.InquirySessionConfig;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.s0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8965s0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C3266e> f34223a;

    public C8965s0(InterfaceC12702i<C3266e> interfaceC12702i) {
        this.f34223a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8965s0 m36712a(InterfaceC12702i<C3266e> interfaceC12702i) {
        return new C8965s0(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C3231a0 m36713c(String str, String str2, InquirySessionConfig inquirySessionConfig, C3266e c3266e) {
        return new C3231a0(str, str2, inquirySessionConfig, c3266e);
    }

    /* JADX INFO: renamed from: b */
    public C3231a0 m36714b(String str, String str2, InquirySessionConfig inquirySessionConfig) {
        return m36713c(str, str2, inquirySessionConfig, this.f34223a.get());
    }
}
