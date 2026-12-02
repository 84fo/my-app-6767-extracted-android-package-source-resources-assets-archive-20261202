package p368pq;

import androidx.p637lifecycle.C0703l0;
import com.withpersona.sdk2.inquiry.network.upload.UploadService;
import p019av.InterfaceC1021p0;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: pq.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C10103b implements InterfaceC12697d<C10102a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C0703l0> f37978a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<UploadService> f37979b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<InterfaceC1021p0> f37980c;

    public C10103b(InterfaceC12702i<C0703l0> interfaceC12702i, InterfaceC12702i<UploadService> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3) {
        this.f37978a = interfaceC12702i;
        this.f37979b = interfaceC12702i2;
        this.f37980c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C10103b m40341a(InterfaceC12702i<C0703l0> interfaceC12702i, InterfaceC12702i<UploadService> interfaceC12702i2, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i3) {
        return new C10103b(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C10102a m40342c(C0703l0 c0703l0, UploadService uploadService, InterfaceC1021p0 interfaceC1021p0) {
        return new C10102a(c0703l0, uploadService, interfaceC1021p0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C10102a get() {
        return m40342c(this.f37978a.get(), this.f37979b.get(), this.f37980c.get());
    }
}
