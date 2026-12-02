package p518w0;

import java.util.ArrayDeque;

/* JADX INFO: renamed from: w0.a */
/* JADX INFO: loaded from: classes.dex */
public class C12390a<T> implements InterfaceC12392c<T> {

    /* JADX INFO: renamed from: a */
    public final int f45567a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<T> f45568b;

    /* JADX INFO: renamed from: c */
    public final Object f45569c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12392c.a<T> f45570d;

    public C12390a(int i10) {
        this(i10, null);
    }

    @Override // p518w0.InterfaceC12392c
    /* JADX INFO: renamed from: a */
    public T mo47830a() {
        T tRemoveLast;
        synchronized (this.f45569c) {
            tRemoveLast = this.f45568b.removeLast();
        }
        return tRemoveLast;
    }

    @Override // p518w0.InterfaceC12392c
    /* JADX INFO: renamed from: b */
    public void mo47831b(T t8) {
        T tMo47830a;
        synchronized (this.f45569c) {
            try {
                tMo47830a = this.f45568b.size() >= this.f45567a ? mo47830a() : null;
                this.f45568b.addFirst(t8);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        InterfaceC12392c.a<T> aVar = this.f45570d;
        if (aVar == null || tMo47830a == null) {
            return;
        }
        aVar.mo47848a(tMo47830a);
    }

    @Override // p518w0.InterfaceC12392c
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f45569c) {
            zIsEmpty = this.f45568b.isEmpty();
        }
        return zIsEmpty;
    }

    public C12390a(int i10, InterfaceC12392c.a<T> aVar) {
        this.f45569c = new Object();
        this.f45567a = i10;
        this.f45568b = new ArrayDeque<>(i10);
        this.f45570d = aVar;
    }
}
