package p306n9;

import androidx.annotation.NonNull;
import com.google.android.gms.common.data.DataHolder;
import java.util.Iterator;

/* JADX INFO: renamed from: n9.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8651a<T> implements InterfaceC8652b<T> {

    /* JADX INFO: renamed from: a */
    public final DataHolder f33089a;

    public AbstractC8651a(DataHolder dataHolder) {
        this.f33089a = dataHolder;
    }

    @Override // p268l9.InterfaceC7492m
    /* JADX INFO: renamed from: a */
    public void mo31233a() {
        DataHolder dataHolder = this.f33089a;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        mo31233a();
    }

    @Override // p306n9.InterfaceC8652b
    public int getCount() {
        DataHolder dataHolder = this.f33089a;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.getCount();
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<T> iterator() {
        return new C8653c(this);
    }
}
