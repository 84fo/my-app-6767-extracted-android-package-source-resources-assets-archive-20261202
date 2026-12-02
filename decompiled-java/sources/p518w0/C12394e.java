package p518w0;

import android.util.Size;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p353p0.C9821c;

/* JADX INFO: renamed from: w0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C12394e {
    /* JADX INFO: renamed from: a */
    public static void m47853a(InterfaceC8492i4.b<?, ?, ?> bVar, int i10) {
        Size sizeM34902V;
        InterfaceC8490i2 interfaceC8490i2 = (InterfaceC8490i2) bVar.mo6140e();
        int iM34899J = interfaceC8490i2.m34899J(-1);
        if (iM34899J == -1 || iM34899J != i10) {
            ((InterfaceC8490i2.a) bVar).mo22811c(i10);
        }
        if (iM34899J == -1 || i10 == -1 || iM34899J == i10) {
            return;
        }
        if (Math.abs(C9821c.m39268b(i10) - C9821c.m39268b(iM34899J)) % 180 != 90 || (sizeM34902V = interfaceC8490i2.m34902V(null)) == null) {
            return;
        }
        ((InterfaceC8490i2.a) bVar).mo22812d(new Size(sizeM34902V.getHeight(), sizeM34902V.getWidth()));
    }
}
