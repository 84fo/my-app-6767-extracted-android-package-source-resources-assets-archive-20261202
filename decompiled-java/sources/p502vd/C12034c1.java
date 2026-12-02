package p502vd;

import android.os.Bundle;
import p268l9.C7481b;

/* JADX INFO: renamed from: vd.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12034c1 implements InterfaceC12037d1 {
    @Override // p502vd.InterfaceC12037d1
    /* JADX INFO: renamed from: a */
    public final C7481b mo46602a(Bundle bundle) {
        int i10 = bundle.getInt("error");
        if (i10 == 0) {
            return null;
        }
        return new C12029b(i10, null);
    }
}
