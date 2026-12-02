package p260l1;

import p118f1.AbstractC4770a;
import p144g0.C5555r1;
import p185i1.AbstractC6378a;
import p283m1.AbstractC7792a;
import p297n0.EnumC8444a4;
import p297n0.InterfaceC8442a2;
import p549x2.InterfaceC12779h;

/* JADX INFO: renamed from: l1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7403c implements InterfaceC12779h<AbstractC7792a> {

    /* JADX INFO: renamed from: a */
    public final String f28485a;

    /* JADX INFO: renamed from: b */
    public final EnumC8444a4 f28486b;

    /* JADX INFO: renamed from: c */
    public final int f28487c;

    /* JADX INFO: renamed from: d */
    public final AbstractC4770a f28488d;

    /* JADX INFO: renamed from: e */
    public final AbstractC6378a f28489e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8442a2.a f28490f;

    public C7403c(String str, int i10, EnumC8444a4 enumC8444a4, AbstractC4770a abstractC4770a, AbstractC6378a abstractC6378a, InterfaceC8442a2.a aVar) {
        this.f28485a = str;
        this.f28487c = i10;
        this.f28486b = enumC8444a4;
        this.f28488d = abstractC4770a;
        this.f28489e = abstractC6378a;
        this.f28490f = aVar;
    }

    @Override // p549x2.InterfaceC12779h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC7792a get() {
        C5555r1.m25289a("AudioEncAdPrflRslvr", "Using resolved AUDIO bitrate from AudioProfile");
        return AbstractC7792a.m32124d().mo32140h(this.f28485a).mo32141i(this.f28487c).mo32139g(this.f28486b).mo32137e(this.f28489e.mo27399f()).mo32136d(this.f28489e.mo27398e()).mo32138f(this.f28489e.mo27400g()).mo32135c(C7402b.m30945h(this.f28490f.mo34694b(), this.f28489e.mo27399f(), this.f28490f.mo34695c(), this.f28489e.mo27400g(), this.f28490f.mo34699g(), this.f28488d.mo22618b())).m32134b();
    }
}
