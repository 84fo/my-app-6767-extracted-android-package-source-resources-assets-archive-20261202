package p294mi;

import android.content.Context;
import cl.C1672g;
import mv.AbstractC8403i0;
import p250kl.C7178a;
import p422rj.C10758r;
import p422rj.C10764x;
import p445sw.C11157x;
import p445sw.InterfaceC11137d;
import p445sw.InterfaceC11139f;

/* JADX INFO: renamed from: mi.p */
/* JADX INFO: loaded from: classes2.dex */
public class C8081p {

    /* JADX INFO: renamed from: mi.p$a */
    public class a implements InterfaceC11139f<AbstractC8403i0> {
        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: a */
        public void mo654a(InterfaceC11137d<AbstractC8403i0> interfaceC11137d, Throwable th2) {
        }

        @Override // p445sw.InterfaceC11139f
        /* JADX INFO: renamed from: b */
        public void mo655b(InterfaceC11137d<AbstractC8403i0> interfaceC11137d, C11157x<AbstractC8403i0> c11157x) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m32901a(Context context, String str) {
        C1672g.m9085d().mo9080g().pushMarkAsRead(new C7178a(new C10764x().m42357a(context, C10758r.m42311k().m42325n(context)), str)).mo21261L(new a());
    }
}
