package p519w1;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p400qu.InterfaceC10549a;
import p548x1.C12771d;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: w1.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0003H$¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0003H$¢\u0006\u0004\b\u000b\u0010\u0006J\u0010\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Lw1/f;", "T", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "startingSize", "<init>", "(I)V", "index", "a", "(I)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", BuildConfig.FLAVOR, "hasNext", "()Z", "next", "()Ljava/lang/Object;", "remove", "()V", "I", "size", "c", "Z", "canRemove", "collection"}, m29993k = 1, m29994mv = {1, 9, 0}, m29996xi = 48)
public abstract class AbstractC12401f<T> implements Iterator<T>, InterfaceC10549a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int index;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean canRemove;

    public AbstractC12401f(int i10) {
        this.size = i10;
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo47860a(int index);

    /* JADX INFO: renamed from: b */
    public abstract void mo47861b(int index);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.size;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T tMo47860a = mo47860a(this.index);
        this.index++;
        this.canRemove = true;
        return tMo47860a;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.canRemove) {
            C12771d.m48571b("Call next() before removing an element.");
        }
        int i10 = this.index - 1;
        this.index = i10;
        mo47861b(i10);
        this.size--;
        this.canRemove = false;
    }
}
