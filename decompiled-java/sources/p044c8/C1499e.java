package p044c8;

import android.content.Context;
import java.util.concurrent.Executor;
import p070d8.C3596j;
import p070d8.C3598l;
import p098e8.C4096a;
import p098e8.C4098c;
import p098e8.C4099d;
import p098e8.InterfaceC4097b;
import p192i8.C6451c;
import p192i8.C6452d;
import p192i8.C6455g;
import p192i8.C6457i;
import p213j8.AbstractC6757f;
import p213j8.C6769r;
import p213j8.C6770s;
import p213j8.C6773v;
import p213j8.C6774w;
import p213j8.InterfaceC6775x;
import p241k8.C7001g;
import p241k8.C7003h;
import p241k8.C7005i;
import p241k8.C7007j;
import p241k8.C7014m0;
import p241k8.C7016n0;
import p241k8.C7030u0;
import p241k8.InterfaceC6995d;
import p290m8.C7901c;
import p290m8.C7902d;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: c8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1499e extends AbstractC1515u {

    /* JADX INFO: renamed from: a */
    public InterfaceC13406a<Executor> f6368a;

    /* JADX INFO: renamed from: b */
    public InterfaceC13406a<Context> f6369b;

    /* JADX INFO: renamed from: c */
    public InterfaceC13406a f6370c;

    /* JADX INFO: renamed from: d */
    public InterfaceC13406a f6371d;

    /* JADX INFO: renamed from: e */
    public InterfaceC13406a f6372e;

    /* JADX INFO: renamed from: f */
    public InterfaceC13406a<String> f6373f;

    /* JADX INFO: renamed from: g */
    public InterfaceC13406a<C7014m0> f6374g;

    /* JADX INFO: renamed from: h */
    public InterfaceC13406a<AbstractC6757f> f6375h;

    /* JADX INFO: renamed from: i */
    public InterfaceC13406a<InterfaceC6775x> f6376i;

    /* JADX INFO: renamed from: j */
    public InterfaceC13406a<C6451c> f6377j;

    /* JADX INFO: renamed from: k */
    public InterfaceC13406a<C6769r> f6378k;

    /* JADX INFO: renamed from: l */
    public InterfaceC13406a<C6773v> f6379l;

    /* JADX INFO: renamed from: m */
    public InterfaceC13406a<C1514t> f6380m;

    /* JADX INFO: renamed from: c8.e$b */
    public static final class b implements AbstractC1515u.a {

        /* JADX INFO: renamed from: a */
        public Context f6381a;

        public b() {
        }

        @Override // p044c8.AbstractC1515u.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b mo8197a(Context context) {
            this.f6381a = (Context) C4099d.m20464b(context);
            return this;
        }

        @Override // p044c8.AbstractC1515u.a
        public AbstractC1515u build() {
            C4099d.m20463a(this.f6381a, Context.class);
            return new C1499e(this.f6381a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1515u.a m8193c() {
        return new b();
    }

    @Override // p044c8.AbstractC1515u
    /* JADX INFO: renamed from: a */
    public InterfaceC6995d mo8194a() {
        return this.f6374g.get();
    }

    @Override // p044c8.AbstractC1515u
    /* JADX INFO: renamed from: b */
    public C1514t mo8195b() {
        return this.f6380m.get();
    }

    /* JADX INFO: renamed from: d */
    public final void m8196d(Context context) {
        this.f6368a = C4096a.m20460a(C1505k.m8211a());
        InterfaceC4097b interfaceC4097bM20462a = C4098c.m20462a(context);
        this.f6369b = interfaceC4097bM20462a;
        C3596j c3596jM19092a = C3596j.m19092a(interfaceC4097bM20462a, C7901c.m32406a(), C7902d.m32410a());
        this.f6370c = c3596jM19092a;
        this.f6371d = C4096a.m20460a(C3598l.m19099a(this.f6369b, c3596jM19092a));
        this.f6372e = C7030u0.m29519a(this.f6369b, C7001g.m29443a(), C7005i.m29450a());
        this.f6373f = C4096a.m20460a(C7003h.m29447a(this.f6369b));
        this.f6374g = C4096a.m20460a(C7016n0.m29507a(C7901c.m32406a(), C7902d.m32410a(), C7007j.m29454a(), this.f6372e, this.f6373f));
        C6455g c6455gM27603b = C6455g.m27603b(C7901c.m32406a());
        this.f6375h = c6455gM27603b;
        C6457i c6457iM27606a = C6457i.m27606a(this.f6369b, this.f6374g, c6455gM27603b, C7902d.m32410a());
        this.f6376i = c6457iM27606a;
        InterfaceC13406a<Executor> interfaceC13406a = this.f6368a;
        InterfaceC13406a interfaceC13406a2 = this.f6371d;
        InterfaceC13406a<C7014m0> interfaceC13406a3 = this.f6374g;
        this.f6377j = C6452d.m27598a(interfaceC13406a, interfaceC13406a2, c6457iM27606a, interfaceC13406a3, interfaceC13406a3);
        InterfaceC13406a<Context> interfaceC13406a4 = this.f6369b;
        InterfaceC13406a interfaceC13406a5 = this.f6371d;
        InterfaceC13406a<C7014m0> interfaceC13406a6 = this.f6374g;
        this.f6378k = C6770s.m28707a(interfaceC13406a4, interfaceC13406a5, interfaceC13406a6, this.f6376i, this.f6368a, interfaceC13406a6, C7901c.m32406a(), C7902d.m32410a(), this.f6374g);
        InterfaceC13406a<Executor> interfaceC13406a7 = this.f6368a;
        InterfaceC13406a<C7014m0> interfaceC13406a8 = this.f6374g;
        this.f6379l = C6774w.m28713a(interfaceC13406a7, interfaceC13406a8, this.f6376i, interfaceC13406a8);
        this.f6380m = C4096a.m20460a(C1516v.m8234a(C7901c.m32406a(), C7902d.m32410a(), this.f6377j, this.f6378k, this.f6379l));
    }

    public C1499e(Context context) {
        m8196d(context);
    }
}
