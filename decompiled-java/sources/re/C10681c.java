package re;

import cf.C1588a0;
import cf.C1610j0;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: re.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10681c implements InterfaceC10704s {

    /* JADX INFO: renamed from: a */
    public final OutputStream f39699a;

    public C10681c(OutputStream outputStream) {
        this.f39699a = outputStream;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10704s m42095c(OutputStream outputStream) {
        return new C10681c(outputStream);
    }

    @Override // re.InterfaceC10704s
    /* JADX INFO: renamed from: a */
    public void mo42096a(C1610j0 c1610j0) throws IOException {
        try {
            c1610j0.m13733o(this.f39699a);
        } finally {
            this.f39699a.close();
        }
    }

    @Override // re.InterfaceC10704s
    /* JADX INFO: renamed from: b */
    public void mo42097b(C1588a0 c1588a0) throws IOException {
        try {
            c1588a0.mo8351a().m8376D().build().m13733o(this.f39699a);
        } finally {
            this.f39699a.close();
        }
    }
}
