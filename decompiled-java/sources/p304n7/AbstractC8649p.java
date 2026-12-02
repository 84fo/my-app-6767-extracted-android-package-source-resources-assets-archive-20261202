package p304n7;

import java.util.Arrays;
import java.util.List;
import p472u7.C11670a;

/* JADX INFO: renamed from: n7.p */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8649p<V, O> implements InterfaceC8648o<V, O> {

    /* JADX INFO: renamed from: a */
    public final List<C11670a<V>> f33086a;

    public AbstractC8649p(List<C11670a<V>> list) {
        this.f33086a = list;
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: b */
    public List<C11670a<V>> mo35563b() {
        return this.f33086a;
    }

    @Override // p304n7.InterfaceC8648o
    /* JADX INFO: renamed from: c */
    public boolean mo35564c() {
        return this.f33086a.isEmpty() || (this.f33086a.size() == 1 && this.f33086a.get(0).m45239i());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f33086a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f33086a.toArray()));
        }
        return sb2.toString();
    }
}
