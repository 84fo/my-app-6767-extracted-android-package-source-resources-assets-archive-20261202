package ao;

import fo.InterfaceC5269c;
import io.InterfaceC6623a;
import java.util.List;
import java.util.Set;
import p156go.InterfaceC5967b;
import p156go.InterfaceC5970e;

/* JADX INFO: renamed from: ao.q */
/* JADX INFO: loaded from: classes3.dex */
public class C0867q implements InterfaceC5269c {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC5967b> f3995a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC6623a> f3996b;

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC5970e> f3997c;

    /* JADX INFO: renamed from: d */
    public final Set<Character> f3998d;

    /* JADX INFO: renamed from: e */
    public final C0856f f3999e;

    public C0867q(List<InterfaceC5967b> list, List<InterfaceC6623a> list2, List<InterfaceC5970e> list3, Set<Character> set, C0856f c0856f) {
        this.f3995a = list;
        this.f3996b = list2;
        this.f3997c = list3;
        this.f3998d = set;
        this.f3999e = c0856f;
    }

    @Override // fo.InterfaceC5269c
    /* JADX INFO: renamed from: a */
    public <D> D mo5239a(Class<D> cls, String str) {
        return (D) this.f3999e.m5180b(cls, str);
    }

    @Override // fo.InterfaceC5269c
    /* JADX INFO: renamed from: b */
    public List<InterfaceC5970e> mo5240b() {
        return this.f3997c;
    }

    @Override // fo.InterfaceC5269c
    /* JADX INFO: renamed from: c */
    public List<InterfaceC6623a> mo5241c() {
        return this.f3996b;
    }

    @Override // fo.InterfaceC5269c
    /* JADX INFO: renamed from: d */
    public Set<Character> mo5242d() {
        return this.f3998d;
    }

    @Override // fo.InterfaceC5269c
    /* JADX INFO: renamed from: e */
    public List<InterfaceC5967b> mo5243e() {
        return this.f3995a;
    }
}
