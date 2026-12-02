package p316nt;

import androidx.annotation.NonNull;
import lt.C7696g;
import lt.InterfaceC7707r;
import lt.InterfaceC7709t;
import mt.AbstractC8382b;
import p348ot.C9796b;
import p348ot.C9803i;

/* JADX INFO: renamed from: nt.g */
/* JADX INFO: loaded from: classes3.dex */
public class C9039g implements InterfaceC7709t {
    @Override // lt.InterfaceC7709t
    /* JADX INFO: renamed from: a */
    public Object mo31833a(@NonNull C7696g c7696g, @NonNull InterfaceC7707r interfaceC7707r) {
        if (AbstractC8382b.a.BULLET == AbstractC8382b.f31671a.m31827c(interfaceC7707r)) {
            return new C9796b(c7696g.m31791e(), AbstractC8382b.f31672b.m31827c(interfaceC7707r).intValue());
        }
        return new C9803i(c7696g.m31791e(), String.valueOf(AbstractC8382b.f31673c.m31827c(interfaceC7707r)) + ". ");
    }
}
