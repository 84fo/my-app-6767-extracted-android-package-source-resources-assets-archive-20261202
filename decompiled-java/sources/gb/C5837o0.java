package gb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import p100ea.C4127b;
import p100ea.InterfaceC4125a;
import p127fa.C4996b;
import p169ha.C6151c;
import p268l9.AbstractC7486g;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p457tb.C11292k;

/* JADX INFO: renamed from: gb.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5837o0 implements InterfaceC4125a {

    /* JADX INFO: renamed from: a */
    public final C5813i f22903a;

    public C5837o0(C5813i c5813i) {
        this.f22903a = c5813i;
    }

    @Override // p100ea.InterfaceC4125a
    /* JADX INFO: renamed from: a */
    public final Task<C4127b<C4996b>> mo20501a(final boolean z10) {
        return this.f22903a.m26017b(new InterfaceC5809h() { // from class: gb.j0
            @Override // gb.InterfaceC5809h
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Task mo26007a(AbstractC7486g abstractC7486g) {
                AbstractC7966u.a aVarM32592c = AbstractC7966u.m32592c();
                final boolean z11 = z10;
                return abstractC7486g.m31222z(aVarM32592c.m32598b(new InterfaceC7954q() { // from class: gb.n0
                    @Override // p291m9.InterfaceC7954q
                    public final /* synthetic */ void accept(Object obj, Object obj2) {
                        ((C6151c) obj).m26742g((C11292k) obj2, z11);
                    }
                }).m32601e(6693).m32597a());
            }
        });
    }

    @Override // p100ea.InterfaceC4125a
    /* JADX INFO: renamed from: b */
    public final Task<Void> mo20502b(@NonNull final String str) {
        return this.f22903a.m26017b(new InterfaceC5809h() { // from class: gb.k0
            @Override // gb.InterfaceC5809h
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Task mo26007a(AbstractC7486g abstractC7486g) {
                AbstractC7966u.a aVarM32592c = AbstractC7966u.m32592c();
                final String str2 = str;
                return abstractC7486g.m31207D(aVarM32592c.m32598b(new InterfaceC7954q() { // from class: gb.m0
                    @Override // p291m9.InterfaceC7954q
                    public final /* synthetic */ void accept(Object obj, Object obj2) {
                        ((C6151c) obj).m26743h((C11292k) obj2, str2);
                    }
                }).m32601e(6695).m32597a());
            }
        });
    }
}
