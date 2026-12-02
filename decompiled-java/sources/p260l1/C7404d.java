package p260l1;

import android.util.Range;
import p118f1.AbstractC4770a;
import p144g0.C5555r1;
import p185i1.AbstractC6378a;
import p283m1.AbstractC7792a;
import p297n0.EnumC8444a4;
import p549x2.InterfaceC12779h;

/* JADX INFO: renamed from: l1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7404d implements InterfaceC12779h<AbstractC7792a> {

    /* JADX INFO: renamed from: a */
    public final String f28491a;

    /* JADX INFO: renamed from: b */
    public final int f28492b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4770a f28493c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6378a f28494d;

    /* JADX INFO: renamed from: e */
    public final EnumC8444a4 f28495e;

    public C7404d(String str, int i10, EnumC8444a4 enumC8444a4, AbstractC4770a abstractC4770a, AbstractC6378a abstractC6378a) {
        this.f28491a = str;
        this.f28492b = i10;
        this.f28495e = enumC8444a4;
        this.f28493c = abstractC4770a;
        this.f28494d = abstractC6378a;
    }

    @Override // p549x2.InterfaceC12779h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC7792a get() {
        Range<Integer> rangeMo22618b = this.f28493c.mo22618b();
        C5555r1.m25289a("AudioEncCfgDefaultRslvr", "Using fallback AUDIO bitrate");
        return AbstractC7792a.m32124d().mo32140h(this.f28491a).mo32141i(this.f28492b).mo32139g(this.f28495e).mo32137e(this.f28494d.mo27399f()).mo32136d(this.f28494d.mo27398e()).mo32138f(this.f28494d.mo27400g()).mo32135c(C7402b.m30945h(156000, this.f28494d.mo27399f(), 2, this.f28494d.mo27400g(), 48000, rangeMo22618b)).m32134b();
    }
}
