package ao;

import io.InterfaceC6624b;
import java.util.List;
import p111eo.C4358b0;

/* JADX INFO: renamed from: ao.g */
/* JADX INFO: loaded from: classes3.dex */
public class C0857g implements InterfaceC6624b {

    /* JADX INFO: renamed from: a */
    public final List<C4358b0> f3947a;

    /* JADX INFO: renamed from: b */
    public final char f3948b;

    /* JADX INFO: renamed from: c */
    public final int f3949c;

    /* JADX INFO: renamed from: d */
    public final boolean f3950d;

    /* JADX INFO: renamed from: e */
    public final boolean f3951e;

    /* JADX INFO: renamed from: f */
    public C0857g f3952f;

    /* JADX INFO: renamed from: g */
    public C0857g f3953g;

    public C0857g(List<C4358b0> list, char c10, boolean z10, boolean z11, C0857g c0857g) {
        this.f3947a = list;
        this.f3948b = c10;
        this.f3950d = z10;
        this.f3951e = z11;
        this.f3952f = c0857g;
        this.f3949c = list.size();
    }

    @Override // io.InterfaceC6624b
    /* JADX INFO: renamed from: a */
    public Iterable<C4358b0> mo5182a(int i10) {
        if (i10 >= 1 && i10 <= length()) {
            List<C4358b0> list = this.f3947a;
            return list.subList(list.size() - i10, this.f3947a.size());
        }
        throw new IllegalArgumentException("length must be between 1 and " + length() + ", was " + i10);
    }

    @Override // io.InterfaceC6624b
    /* JADX INFO: renamed from: b */
    public C4358b0 mo5183b() {
        return this.f3947a.get(0);
    }

    @Override // io.InterfaceC6624b
    /* JADX INFO: renamed from: c */
    public boolean mo5184c() {
        return this.f3951e;
    }

    @Override // io.InterfaceC6624b
    /* JADX INFO: renamed from: d */
    public C4358b0 mo5185d() {
        List<C4358b0> list = this.f3947a;
        return list.get(list.size() - 1);
    }

    @Override // io.InterfaceC6624b
    /* JADX INFO: renamed from: e */
    public Iterable<C4358b0> mo5186e(int i10) {
        if (i10 >= 1 && i10 <= length()) {
            return this.f3947a.subList(0, i10);
        }
        throw new IllegalArgumentException("length must be between 1 and " + length() + ", was " + i10);
    }

    @Override // io.InterfaceC6624b
    /* JADX INFO: renamed from: f */
    public int mo5187f() {
        return this.f3949c;
    }

    @Override // io.InterfaceC6624b
    /* JADX INFO: renamed from: g */
    public boolean mo5188g() {
        return this.f3950d;
    }

    @Override // io.InterfaceC6624b
    public int length() {
        return this.f3947a.size();
    }
}
